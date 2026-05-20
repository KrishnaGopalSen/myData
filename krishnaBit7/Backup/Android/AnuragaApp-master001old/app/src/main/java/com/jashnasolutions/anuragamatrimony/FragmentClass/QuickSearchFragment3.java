package com.jashnasolutions.anuragamatrimony.FragmentClass;

import android.annotation.SuppressLint;
import android.app.ProgressDialog;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.AsyncTask;
import android.os.Bundle;
import androidx.annotation.Nullable;
import com.google.android.material.snackbar.Snackbar;
import androidx.fragment.app.Fragment;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import com.jashnasolutions.anuragamatrimony.HelperClass.Api;
import com.jashnasolutions.anuragamatrimony.HelperClass.ApiClass;
import com.jashnasolutions.anuragamatrimony.HelperClass.HttpHandler;
import com.jashnasolutions.anuragamatrimony.HelperClass.JSONParser;
import com.jashnasolutions.anuragamatrimony.HelperClass.USERDATALogOut;
import com.jashnasolutions.anuragamatrimony.HomePackage.ViewProfile;
import com.jashnasolutions.anuragamatrimony.LoginPackage.LoginActivity;
import com.jashnasolutions.anuragamatrimony.R;

import org.apache.http.NameValuePair;
import org.apache.http.message.BasicNameValuePair;
import org.json.JSONArray;
import org.json.JSONObject;
import org.json.JSONTokener;

import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.List;

import static android.content.ContentValues.TAG;

public class QuickSearchFragment3 extends Fragment {


    private Context context;
    private Snackbar snackbar;
    private ProgressDialog pDialog;
    SharedPreferences pref;
    SharedPreferences.Editor editor;
    JSONParser jsonParserc = new JSONParser();
    private String uniqID,userdataID,name,age,sex,sub_Caste,mtongue,sub_Sect,photo,photo1,photo2,dob,lastlogin,membertype,dop,
                   profileIdSerach,userdataviewID,useruniqID;
    private EditText txtserachByID;
    private TextView button_searchbyid;



    public QuickSearchFragment3() {
    }

    @Override
    public void onAttach(Context context) {
        super.onAttach(context);
        this.context = context;
    }

    @Nullable
    @Override
    public View onCreateView(LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        return inflater.inflate(R.layout.quicksearchfragment3, container, false);
    }

    @Override
    public void onViewCreated(View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
        loadListView(view);
    }

    private void loadListView(final View view_layout) {
        try {
            pref = getActivity().getSharedPreferences("LoginDetails", Context.MODE_PRIVATE);
            editor = pref.edit();
            uniqID = pref.getString("uniq_ID", null);
            if(uniqID != null && !uniqID.isEmpty()){
                new Profile_View().execute();
            }else{
                getActivity().getSupportFragmentManager().popBackStack();
            }
            button_searchbyid =(TextView)view_layout.findViewById(R.id.button_searchbyid);
            txtserachByID =(EditText)view_layout.findViewById(R.id.txtserachByID);


            button_searchbyid.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {

                    profileIdSerach = txtserachByID.getText().toString().trim();
                    if(profileIdSerach != null && !profileIdSerach.isEmpty()){
                        new CreateSearchResult().execute();
                    }else{snackbar = Snackbar.make(v, "Plese enter search by: Profile Id ..!", Snackbar.LENGTH_LONG);
                        snackbar.show();
                    }
                }
            });


        }catch (Exception ex){
            ex.printStackTrace();
        }

    }

    private class CreateSearchResult extends AsyncTask<Void, Void, Void> {
        @Override
        protected void onPreExecute() {
            super.onPreExecute();
            showProgressDialog();
        }
        @Override
        protected Void doInBackground(Void... voids) {
            try{
//                Added By VN 25Aug23 new API for showing blocked profile also ==>Comment start

//                String url_01 = Api.App_URL+ ApiClass.url_searchByidResult;
//                List<NameValuePair> params = new ArrayList<NameValuePair>();
//                params.add(new BasicNameValuePair("uniqID", profileIdSerach.toString().trim()));
//                params.add(new BasicNameValuePair("sex", sex.toString().trim()));
////                Added new param as myprofileid By VN 23Aug23
//                params.add(new BasicNameValuePair("myprofileid", uniqID.toString().trim()));
//                Ends..==>comment end
//                ===>New code starts
                String url_01 = Api.App_URL+ ApiClass.url_searchByidNewResult;
                List<NameValuePair> params = new ArrayList<NameValuePair>();
                params.add(new BasicNameValuePair("uniqID", profileIdSerach.toString().trim()));
                params.add(new BasicNameValuePair("sex", sex.toString().trim()));
//                Added new param as myprofileid By VN 23Aug23
                params.add(new BasicNameValuePair("myuniqid", uniqID.toString().trim()));
//                ====>New code Ends..
                JSONObject json = jsonParserc.makeHttpRequest( url_01,"POST", params);
                Log.d("Create Response", json.toString());
                if (json != null) {
                    String addcont =json.getString("Searchbyid");
                    Object jsonResult = new JSONTokener(addcont).nextValue();
                    if(jsonResult instanceof JSONObject){
                        JSONObject jsonObj5 = new JSONObject(addcont);

                        if (jsonObj5.has("userdataID")) {
                            if (!jsonObj5.isNull("userdataID")) {
                                userdataviewID = jsonObj5.getString("userdataID");
                            }
                        }
                        if (jsonObj5.has("uniqID")) {
                            if (!jsonObj5.isNull("uniqID")) {
                                useruniqID = jsonObj5.getString("uniqID");
                            }
                        }

                    }else {
                        JSONArray rel = json.getJSONArray("Searchbyid");
                        for (int i = 0; i < rel.length(); i++) {
                            JSONObject jsonObj5 = rel.getJSONObject(i);

                            if (jsonObj5.has("userdataID")) {
                                if (!jsonObj5.isNull("userdataID")) {
                                    userdataviewID = jsonObj5.getString("userdataID");
                                }
                            }
                            if (jsonObj5.has("uniqID")) {
                                if (!jsonObj5.isNull("uniqID")) {
                                    useruniqID = jsonObj5.getString("uniqID");
                                }
                            }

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
            if (getActivity().isDestroyed()) {
                return;
            }
            dismissProgressDialog();
            if(userdataviewID != null && !userdataviewID.isEmpty() && useruniqID != null && !useruniqID.isEmpty()){
                try{
                    Intent intView = new Intent(getActivity(), ViewProfile.class);
                    intView.putExtra("profileID",useruniqID.toString());
                    intView.putExtra("calledFrom", "SID");
                    startActivity(intView);
                }catch(Exception e){
                    e.printStackTrace();
                }
            }else{
                Toast.makeText(getActivity(),"Profile Not Found.",Toast.LENGTH_LONG).show();
            }


        }
    }





    private void showProgressDialog() {
        if (pDialog == null) {
            pDialog = new ProgressDialog(getActivity());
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
    public void onDestroy() {
        dismissProgressDialog();
        super.onDestroy();
    }
    private class Profile_View extends AsyncTask<Void, Void, Void> {
        @Override
        protected Void doInBackground(Void... voids) {
            try{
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
                        if (data.has("name")) {
                            if (!data.isNull("name")) {
                                name = data.getString("name");
                            }else{
                                name="";
                            }
                        }else{
                            name="";
                        }
                        if (data.has("age")) {
                            if (!data.isNull("age")) {
                                age = data.getString("age");
                            }else{
                                age="";
                            }
                        }else{
                            age="";
                        }
                        if (data.has("sex")) {
                            if (!data.isNull("sex")) {
                                sex = data.getString("sex");
                            }else{
                                sex="";
                            }
                        }else{
                            sex="";
                        }
                        if (data.has("religion")) {
                            if (!data.isNull("religion")) {
                                sub_Caste = data.getString("religion");
                            }else{
                                sub_Caste="";
                            }
                        }else{
                            sub_Caste="";
                        }
                        if (data.has("mtongue")) {
                            if (!data.isNull("mtongue")) {
                                mtongue = data.getString("mtongue");
                            }else{
                                mtongue="Hindi";
                            }
                        }else{
                            mtongue="Hindi";
                        }
                        if (data.has("caste")) {
                            if (!data.isNull("caste")) {
                                sub_Sect = data.getString("caste");
                            }else{
                                sub_Sect="";
                            }
                        }else{
                            sub_Sect="";
                        }
                        if (data.has("photo")) {
                            if (!data.isNull("photo")) {
                                photo = data.getString("photo");
                            }else{
                                photo="";
                            }
                        }else{
                            photo="";
                        }
                        if (data.has("photo1")) {
                            if (!data.isNull("photo1")) {
                                photo1 = data.getString("photo1");
                            }else{
                                photo1="";
                            }
                        }else{
                            photo1="";
                        }
                        if (data.has("photo2")) {
                            if (!data.isNull("photo2")) {
                                photo2 = data.getString("photo2");
                            }else{
                                photo2="";
                            }
                        }else{
                            photo2="";
                        }
                        if (data.has("dob")) {
                            if (!data.isNull("dob")) {
                                dob = data.getString("dob");
                            }else{
                                dob="";
                            }
                        }else{
                            dob="";
                        }

                        if (data.has("lastlogin")) {
                            if (!data.isNull("lastlogin")) {
                                lastlogin = data.getString("lastlogin");
                            }else{
                                lastlogin="";
                            }
                        }else{
                            lastlogin="";
                        }
                        if (data.has("membertype")) {
                            if (!data.isNull("membertype")) {
                                membertype = data.getString("membertype");
                            }else{
                                membertype="";
                            }
                        }else{
                            membertype="";
                        }
                        if (data.has("dop")) {
                            if (!data.isNull("dop")) {
                                dop = data.getString("dop");
                            }else{
                                dop="";
                            }
                        }else{
                            dop="";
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

            if(userdataID != null && !uniqID.isEmpty()){


            }else{
                try {
                    USERDATALogOut.logout(getActivity(), "Logout Successfully");
                    Intent intent = new Intent(getActivity(), LoginActivity.class);
                    startActivity(intent);
                    getActivity().finishAffinity();
                } catch (Exception ex) {
                    ex.printStackTrace();
                }
            }

        }
    }


}