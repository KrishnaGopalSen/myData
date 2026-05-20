package com.jashnasolutions.anuragamatrimony.HomePackage;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.SharedPreferences;
import android.os.AsyncTask;
import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.util.Log;
import android.webkit.WebView;

import com.jashnasolutions.anuragamatrimony.HelperClass.HttpHandler;
import com.jashnasolutions.anuragamatrimony.R;

import org.json.JSONArray;
import org.json.JSONObject;

import java.net.URLEncoder;

public class Astro extends AppCompatActivity {

    WebView webview;
    SharedPreferences pref;
    SharedPreferences.Editor editor;
    private String userdataID,uniqID,proid,uniqID1;
    private String RecId,ioption;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_astro);


        pref = Astro.this.getSharedPreferences("LoginDetails", Context.MODE_PRIVATE);
        editor = pref.edit();
        String uniquserID = pref.getString("uniq_ID", null);

        RecId = getIntent().getStringExtra("RecId");
        if(RecId != null && !RecId.isEmpty()){
            new Profile_View().execute();
        }else{
            onBackPressed();
        }

        new Profile_View().execute();
        webview = (WebView)findViewById(R.id.webview);
//        webview.loadUrl("http://www.sahumarriage.com/default.php");
        webview.loadUrl("https://www.anuragamatrimony.com/matchastro1.php?userid="+uniquserID+"&proid="+RecId);

    }
    private class Profile_View extends AsyncTask<Void, Void, Void> {
        @Override
        protected void onPreExecute() {
            super.onPreExecute();
        }
        @Override
        protected Void doInBackground(Void... voids) {
            try{
                pref = Astro.this.getSharedPreferences("LoginDetails", Context.MODE_PRIVATE);
                editor = pref.edit();
                uniqID = pref.getString("uniq_ID", null);

                HttpHandler sh = new HttpHandler();
                RecId = URLEncoder.encode(RecId, "utf-8");
                String url_01 ="https://www.anuragamatrimony.com/json/pages/profile.php?uniqID="+RecId;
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
            if (Astro.this.isDestroyed()) {
                return;
            }


        }
    }

}
