package com.jashnasolutions.anuragamatrimony.HomePackage;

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
import android.widget.Button;

import com.jashnasolutions.anuragamatrimony.EditProfilePackage.MyastromembershipActivity;
import com.jashnasolutions.anuragamatrimony.EditProfilePackage.MymembershipActivity;
import com.jashnasolutions.anuragamatrimony.EditProfilePackage.NewMyMembershipActivity;
import com.jashnasolutions.anuragamatrimony.HelperClass.HttpHandler;
import com.jashnasolutions.anuragamatrimony.R;

import org.json.JSONArray;
import org.json.JSONObject;

import java.net.URLEncoder;

public class MainPaymentsActivity1 extends AppCompatActivity {
    Button btn_sample,btn_Buynow;
    private String membertype,uniqID;
    private ProgressDialog pDialog;
    SharedPreferences pref;
    SharedPreferences.Editor editor;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        requestWindowFeature(Window.FEATURE_NO_TITLE);
        setContentView(R.layout.activity_main21);
        new Profile_View().execute();

        pref = MainPaymentsActivity1.this.getSharedPreferences("LoginDetails", Context.MODE_PRIVATE);
        editor = pref.edit();
        uniqID = pref.getString("uniq_ID", null);
        if(uniqID != null && !uniqID.isEmpty()){
            new Profile_View().execute();

        }else{
            onBackPressed();
        }

        btn_sample =(Button)findViewById(R.id.btn_sample);
        btn_Buynow =(Button)findViewById(R.id.btn_Buynow);


        btn_sample.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                try{
                    Intent ints = new Intent(getApplicationContext(), MainSample.class);
                    startActivity(ints);
                }catch (Exception e){
                    e.printStackTrace();
                }
            }
        });
        btn_Buynow.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                try{

                    if(membertype.equals("Free") || membertype.equals("free")){
//                        Intent intents = new Intent(getApplicationContext(), MymembershipActivity.class);
//                        startActivity(intents);
                        Intent intents = new Intent(getApplicationContext(), NewMyMembershipActivity.class);
                        startActivity(intents);
                    }else{
                        Intent intents = new Intent(getApplicationContext(), MyastromembershipActivity.class);
                        startActivity(intents);
                    }
                }catch (Exception e){
                    e.printStackTrace();
                }

            }
        });

    }

    private class Profile_View extends AsyncTask<Void, Void, Void> {
        @Override
        protected void onPreExecute() {
            super.onPreExecute();
        }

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


                        if (data.has("uniqID")) {
                            if (!data.isNull("uniqID")) {
                                uniqID = data.getString("uniqID");
                            }else{
                                uniqID="";
                            }
                        }else{
                            uniqID="";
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


        }
    }

}