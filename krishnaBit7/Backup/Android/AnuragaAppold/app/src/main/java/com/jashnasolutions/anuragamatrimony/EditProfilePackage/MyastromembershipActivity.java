package com.jashnasolutions.anuragamatrimony.EditProfilePackage;

import android.annotation.SuppressLint;
import android.app.ProgressDialog;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.AsyncTask;
import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;

import android.util.Log;
import android.view.View;
import android.view.Window;
import android.widget.TextView;

import com.jashnasolutions.anuragamatrimony.HelperClass.HttpHandler;
import com.jashnasolutions.anuragamatrimony.HelperClass.JSONParser;
import com.jashnasolutions.anuragamatrimony.HomePackage.MainastroPaymentsActivity;
import com.jashnasolutions.anuragamatrimony.R;

import org.json.JSONArray;
import org.json.JSONObject;

import java.net.URLEncoder;

public class MyastromembershipActivity extends AppCompatActivity {


    private TextView txt_buyastro;

    private ProgressDialog pDialog;
    SharedPreferences pref;
    SharedPreferences.Editor editor;
    JSONParser jsonParserc = new JSONParser();
    String  uniqID,mobile,name,emailID,userdataID;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        requestWindowFeature(Window.FEATURE_NO_TITLE);
        setContentView(R.layout.activity_mymembershipastro);
        try {

            new Profile_View().execute();

            txt_buyastro =(TextView)findViewById(R.id.txt_buyastro);

            txt_buyastro.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    try{
                        Intent int1 = new Intent(getApplicationContext(), MainastroPaymentsActivity.class);
                        int1.putExtra("userdataID",userdataID);
                        int1.putExtra("membership_id","5");
                        int1.putExtra("membership_name","Matchastro");
                        int1.putExtra("membership_contact","0");
                        int1.putExtra("membership_days","0");
                        int1.putExtra("membership_months","0");
                        int1.putExtra("membership_amount","500");
                        int1.putExtra("membership_amt","5");
                        int1.putExtra("member_id",uniqID);
                        int1.putExtra("member_name",name);
                        int1.putExtra("member_email",emailID);
                        int1.putExtra("member_mobile",mobile);
                        int1.putExtra("txn_amount","500");
                        startActivity(int1);
                    }catch (Exception e){
                        finish();
                    }
                }
            });

        }catch (Exception ex){
            ex.printStackTrace();
        }
    }

    @Override
    public void onBackPressed() {
        super.onBackPressed();
        finish();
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
                pref = MyastromembershipActivity.this.getSharedPreferences("LoginDetails", Context.MODE_PRIVATE);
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
            if (MyastromembershipActivity.this.isDestroyed()) {
                return;
            }
            dismissProgressDialog();



            }
        }
    private void showProgressDialog() {
        if (pDialog == null) {
            pDialog = new ProgressDialog(MyastromembershipActivity.this);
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

}
