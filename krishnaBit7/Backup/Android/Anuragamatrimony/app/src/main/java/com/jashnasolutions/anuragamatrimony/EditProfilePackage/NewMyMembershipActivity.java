package com.jashnasolutions.anuragamatrimony.EditProfilePackage;

import static android.content.ContentValues.TAG;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.annotation.SuppressLint;
import android.app.ProgressDialog;
import android.content.Context;
import android.content.SharedPreferences;
import android.os.AsyncTask;
import android.os.Bundle;
import android.util.Log;

import com.jashnasolutions.anuragamatrimony.Adpterpackage.MembershipAdapter;
import com.jashnasolutions.anuragamatrimony.Adpterpackage.SerachResultAdpter;
import com.jashnasolutions.anuragamatrimony.HelperClass.HttpHandler;
import com.jashnasolutions.anuragamatrimony.HelperClass.JSONParser;
import com.jashnasolutions.anuragamatrimony.HomePackage.MatchingProfileActivity;
import com.jashnasolutions.anuragamatrimony.R;

import org.apache.http.NameValuePair;
import org.apache.http.message.BasicNameValuePair;
import org.json.JSONArray;
import org.json.JSONObject;
import org.json.JSONTokener;

import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.List;

public class NewMyMembershipActivity extends AppCompatActivity {
    private RecyclerView mrecyclerViewMembership;
    private ProgressDialog pDialog;
    SharedPreferences pref;
    SharedPreferences.Editor editor;
    JSONParser jsonParserc = new JSONParser();
    String  uniqID,mobile,name,emailID,userdataID,membership_amt;
    String numcouunt = "";
    private ArrayList<String> sR_mshipid= new ArrayList<String>();
    private ArrayList<String> sR_mname= new ArrayList<String>();
    private ArrayList<String> sR_pmonth= new ArrayList<String>();
    private ArrayList<String> sR_pdays= new ArrayList<String>();
    private ArrayList<String> sR_amount= new ArrayList<String>();
    private ArrayList<String> sR_contact= new ArrayList<String>();
    private ArrayList<String> sR_features= new ArrayList<String>();
    private ArrayList<String> sR_discount= new ArrayList<String>();
    private ArrayList<String> sR_mimage= new ArrayList<String>();
    private MembershipAdapter mAdapterviewResult;


    @SuppressLint("MissingInflatedId")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_new_my_membership);
        try {
            new Profile_View().execute();
            mrecyclerViewMembership = (RecyclerView) findViewById(R.id.recyclerViewMembership);
            mrecyclerViewMembership.setLayoutManager(new LinearLayoutManager(this,
                    LinearLayoutManager.VERTICAL, false));

            new Membership_View().execute();
        }catch (Exception ex){
            ex.printStackTrace();
        }

    }
    private class Profile_View extends AsyncTask<Void, Void, Void> {
        @Override
        protected void onPreExecute() {
            super.onPreExecute();
            showProgressDialog();
        }
        @Override
        protected Void doInBackground(Void... voids) {
            try{
                pref = NewMyMembershipActivity.this.getSharedPreferences("LoginDetails", Context.MODE_PRIVATE);
                editor = pref.edit();
                uniqID = pref.getString("uniq_ID", null);
                HttpHandler sh = new HttpHandler();
                uniqID = URLEncoder.encode(uniqID, "utf-8");
                String url_01 ="https://www.anuragamatrimony.com/json/pages/profile.php?uniqID="+uniqID;
                String  jsonStr = sh.makeServiceCall(url_01);
                Log.d("Create Response", jsonStr.toString());
                JSONObject jsonObj = new JSONObject(jsonStr);
                if (jsonObj != null) {
                    JSONArray view_Profile = jsonObj.getJSONArray("Details");
                    for (int i = 0; i < view_Profile.length(); i++) {
                        JSONObject data = view_Profile.getJSONObject(i);

                        if (data.has("userdataID")) {
                            if (!data.isNull("userdataID")) {
                                userdataID = data.getString("userdataID");
                            }else{
                                userdataID="";
                            }
                        }else{
                            userdataID="";
                        }
                        if (data.has("uniqID")) {
                            if (!data.isNull("uniqID")) {
                                uniqID = data.getString("uniqID");
                            }else{
                                uniqID="";
                            }
                        }else{
                            uniqID="";
                        }
                        if (data.has("emailID")) {
                            if (!data.isNull("emailID")) {
                                emailID = data.getString("emailID");
                            }else{
                                emailID="";
                            }
                        }else{
                            emailID="";
                        }
                        if (data.has("name")) {
                            if (!data.isNull("name")) {
                                name = data.getString("name");
                            }else{
                                name="";
                            }
                        }else{
                            name="";
                        }

                        if (data.has("mobile")) {
                            if (!data.isNull("mobile")) {
                                mobile = data.getString("mobile");
                            }else{
                                mobile="";
                            }
                        }else{
                            mobile="";
                        }


                    }
                }
            }catch (Exception e){
                e.printStackTrace();
            }
            return null;
        }
        @SuppressLint("NewApi")
        protected void onPostExecute(Void aVoid) {
            super.onPostExecute(aVoid);
            if (NewMyMembershipActivity.this.isDestroyed()) {
                return;
            }
            dismissProgressDialog();



        }
    }
    private void showProgressDialog() {
        if (pDialog == null) {
            pDialog = new ProgressDialog(NewMyMembershipActivity.this);
            pDialog.setMessage("Loading. Please wait...");
            pDialog.setIndeterminate(false);
            pDialog.setCancelable(false);
        }
        pDialog.show();
    }

    private void dismissProgressDialog() {
        if (pDialog != null && pDialog.isShowing()) {
            pDialog.dismiss();
        }
    }

    @Override
    protected void onDestroy() {
        dismissProgressDialog();
        super.onDestroy();
    }
    private class Membership_View extends AsyncTask<Void, Void, Void> {
        @Override
        protected void onPreExecute() {
            super.onPreExecute();
            showProgressDialog();
        }
        @Override
        protected Void doInBackground(Void... voids) {
            try{
                sR_mshipid.clear();
                sR_mname.clear();
                sR_pmonth.clear();
                sR_pdays.clear();
                sR_amount.clear();
                sR_contact.clear();
                sR_features.clear();
                sR_discount.clear();
                sR_mimage.clear();

//
                HttpHandler sh = new HttpHandler();
                String url_01 ="https://www.anuragamatrimony.com/json/pages/membershiplist.php";
                String  jsonStr = sh.makeServiceCall(url_01);
                Log.d("Membership_Response", jsonStr.toString());
                JSONObject jsonObj = new JSONObject(jsonStr);

                if (jsonObj != null) {
                    String addcont =jsonObj.getString("membershiplist");
                    Object jsonResult = new JSONTokener(addcont).nextValue();
                    if(jsonResult instanceof JSONObject){
                        JSONObject jsonObj5 = new JSONObject(addcont);

                        if (jsonObj5.has("num")) {
                            if (!jsonObj5.isNull("num")) {
                                numcouunt = jsonObj5.getString("num");
                            }
                        }
                        String mshipid = "";
                        if (jsonObj5.has("mshipid")) {
                            if (!jsonObj5.isNull("mshipid")) {
                                mshipid = jsonObj5.getString("mshipid");
                            }
                        }
                        String mname = "";
                        if (jsonObj5.has("mname")) {
                            if (!jsonObj5.isNull("mname")) {
                                mname = jsonObj5.getString("mname");
                            }
                        }
                        String pmonth = "";
                        if (jsonObj5.has("pmonth")) {
                            if (!jsonObj5.isNull("pmonth")) {
                                pmonth = jsonObj5.getString("pmonth");
                            }
                        }
                        String pdays = "";
                        if (jsonObj5.has("pdays")) {
                            if (!jsonObj5.isNull("pdays")) {
                                pdays = jsonObj5.getString("pdays");
                            }
                        }
                        String amount = "";
                        if (jsonObj5.has("amount")) {
                            if (!jsonObj5.isNull("amount")) {
                                amount = jsonObj5.getString("amount");
                            }
                        }
                        String contact = "";
                        if (jsonObj5.has("contact")) {
                            if (!jsonObj5.isNull("contact")) {
                                contact = jsonObj5.getString("contact");
                            }
                        }
                        String features = "";
                        if (jsonObj5.has("features")) {
                            if (!jsonObj5.isNull("features")) {
                                features = jsonObj5.getString("features");
                            }
                        }
                        String discount = "";
                        if (jsonObj5.has("discount")) {
                            if (!jsonObj5.isNull("discount")) {
                                discount = jsonObj5.getString("discount");
                            }
                        }
                        String mimage = "";
                        if (jsonObj5.has("mimage")) {
                            if (!jsonObj5.isNull("mimage")) {
                                mimage = jsonObj5.getString("mimage");
                            }
                        }

                        sR_mshipid.add(mshipid);
                        sR_mname.add(mname);
                        sR_pmonth.add(pmonth);
                        sR_pdays.add(pdays);
                        sR_amount.add(amount);
                        sR_contact.add(contact);
                        sR_features.add(features);
                        sR_discount.add(discount);
                        sR_mimage.add(mimage);


                    }
                    else {
                        JSONArray rel = jsonObj.getJSONArray("membershiplist");
                        for (int i = 0; i < rel.length(); i++) {
                            JSONObject jsonObj5 = rel.getJSONObject(i);

                            if (jsonObj5.has("num")) {
                                if (!jsonObj5.isNull("num")) {
                                    numcouunt = jsonObj5.getString("num");
                                }
                            }
                            String mshipid = "";
                            if (jsonObj5.has("mshipid")) {
                                if (!jsonObj5.isNull("mshipid")) {
                                    mshipid = jsonObj5.getString("mshipid");
                                }
                            }
                            String mname = "";
                            if (jsonObj5.has("mname")) {
                                if (!jsonObj5.isNull("mname")) {
                                    mname = jsonObj5.getString("mname");
                                }
                            }
                            String pmonth = "";
                            if (jsonObj5.has("pmonth")) {
                                if (!jsonObj5.isNull("pmonth")) {
                                    pmonth = jsonObj5.getString("pmonth");
                                }
                            }
                            String pdays = "";
                            if (jsonObj5.has("pdays")) {
                                if (!jsonObj5.isNull("pdays")) {
                                    pdays = jsonObj5.getString("pdays");
                                }
                            }
                            String amount = "";
                            if (jsonObj5.has("amount")) {
                                if (!jsonObj5.isNull("amount")) {
                                    amount = jsonObj5.getString("amount");
                                }
                            }
                            String contact = "";
                            if (jsonObj5.has("contact")) {
                                if (!jsonObj5.isNull("contact")) {
                                    contact = jsonObj5.getString("contact");
                                }
                            }
                            String features = "";
                            if (jsonObj5.has("features")) {
                                if (!jsonObj5.isNull("features")) {
                                    features = jsonObj5.getString("features");
                                }
                            }
                            String discount = "";
                            if (jsonObj5.has("discount")) {
                                if (!jsonObj5.isNull("discount")) {
                                    discount = jsonObj5.getString("discount");
                                }
                            }
                            String mimage = "";
                            if (jsonObj5.has("mimage")) {
                                if (!jsonObj5.isNull("mimage")) {
                                    mimage = jsonObj5.getString("mimage");
                                }
                            }
                            sR_mshipid.add(mshipid);
                            sR_mname.add(mname);
                            sR_pmonth.add(pmonth);
                            sR_pdays.add(pdays);
                            sR_amount.add(amount);
                            sR_contact.add(contact);
                            sR_features.add(features);
                            sR_discount.add(discount);
                            sR_mimage.add(mimage);
                        }
                    }

                } else {
                    Log.e(TAG, "server. busy");
                }
            }catch (Exception e){
                e.printStackTrace();
            }
            return null;
        }
        @SuppressLint("NewApi")
        protected void onPostExecute(Void aVoid) {
            super.onPostExecute(aVoid);
            if (NewMyMembershipActivity.this.isDestroyed()) {
                return;
            }
            dismissProgressDialog();
            Log.e("MemPmonth", "sR_pmonth");
                mAdapterviewResult = new MembershipAdapter(NewMyMembershipActivity.this,sR_mshipid,sR_mname,sR_pmonth,
                        sR_pdays,sR_amount,sR_contact,sR_features,sR_discount,sR_mimage,
                        userdataID,uniqID,name,emailID,mobile);//Added uSpage to return the view profile back to same page no.
            mrecyclerViewMembership.setAdapter(mAdapterviewResult);

        }
    }
}