package com.jashnasolutions.anuragamatrimony.EditProfilePackage;

import android.annotation.SuppressLint;
import android.app.ProgressDialog;
import android.content.Context;
import android.content.SharedPreferences;
import android.os.AsyncTask;
import android.os.Bundle;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.google.android.material.snackbar.Snackbar;
import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;
import android.util.Log;
import android.view.View;
import android.view.Window;
import android.widget.EditText;
import android.widget.TextView;

import com.jashnasolutions.anuragamatrimony.HelperClass.Api;
import com.jashnasolutions.anuragamatrimony.HelperClass.HttpHandler;
import com.jashnasolutions.anuragamatrimony.HelperClass.JSONParser;
import com.jashnasolutions.anuragamatrimony.R;

import org.apache.http.NameValuePair;
import org.apache.http.message.BasicNameValuePair;
import org.json.JSONArray;
import org.json.JSONObject;

import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.List;

import static android.content.ContentValues.TAG;

public class ForwardProfiles extends AppCompatActivity {

    private String sex, age, name, emailID,uniqID,userdataID,message,rname,remail,pid;
    private ProgressDialog pDialog;
    SharedPreferences pref;
    SharedPreferences.Editor editor;
    JSONParser jsonParserc = new JSONParser();
    JSONParser jsonParserc1 = new JSONParser();
    private Snackbar snackbar;

    private TextView button_ContactDet;
    private EditText txt_rname,txt_mails;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        requestWindowFeature(Window.FEATURE_NO_TITLE);
        setContentView(R.layout.activity_forwardprofiles);

        button_ContactDet =(TextView)findViewById(R.id.button_ContactDet);
        txt_rname =(EditText)findViewById(R.id.txt_rname);
        txt_mails =(EditText)findViewById(R.id.txt_mails);

        pid = getIntent().getStringExtra("RecId");

        pref = ForwardProfiles.this.getSharedPreferences("LoginDetails", Context.MODE_PRIVATE);
        editor = pref.edit();
        uniqID = pref.getString("uniq_ID", null);
        if(uniqID != null && !uniqID.isEmpty()){
            new Profile_View().execute();
        }else{
            onBackPressed();
            finish();
        }

        button_ContactDet.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                rname = txt_rname.getText().toString().trim();
                remail = txt_mails.getText().toString().trim();

                if(pid != null && !pid.isEmpty()){
                    if(rname != null && !rname.isEmpty()){
                        if(remail != null && !remail.isEmpty()){
                            new CreateUpdatDetails().execute();
                        }else{snackbar = Snackbar.make(v, "Plese enter Recipient's Email Address ..!", Snackbar.LENGTH_LONG);
                            snackbar.show();
                        }
                    }else{snackbar = Snackbar.make(v, "Plese enter Recipient's Name ..!", Snackbar.LENGTH_LONG);
                        snackbar.show();
                    }
                }else{
                    onBackPressed();
                    finish();
                }
            }
        });



    }
    private void showProgressDialog() {
        if (pDialog == null) {
            pDialog = new ProgressDialog(ForwardProfiles.this);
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
            try{
            }catch (Exception e){
                e.printStackTrace();
            }
        }
    }
    private class CreateUpdatDetails extends AsyncTask<Void, Void, Void> {
        @Override
        protected void onPreExecute() {
            super.onPreExecute();
            showProgressDialog();
        }

        @Override
        protected Void doInBackground(Void... voids) {
            try {
                pref = ForwardProfiles.this.getSharedPreferences("LoginDetails", Context.MODE_PRIVATE);
                editor = pref.edit();
              String uniqIDo1 = pref.getString("uniq_ID", null);

                String url_01 = Api.App_URL +"forwordmail.php";
                List<NameValuePair> params = new ArrayList<NameValuePair>();
                params.add(new BasicNameValuePair("uniqID", uniqIDo1.toString().trim()));
                params.add(new BasicNameValuePair("rname", rname.toString().trim()));
                params.add(new BasicNameValuePair("remail", remail.toString().trim()));
                params.add(new BasicNameValuePair("pid", pid.toString().trim()));
                JSONObject jsonObj = jsonParserc1.makeHttpRequest(url_01, "POST", params);
                Log.d("Create Response", jsonObj.toString());
                if (jsonObj != null) {
                    if (jsonObj.has("message")) {
                        if (!jsonObj.isNull("message")) {
                            message = jsonObj.getString("message");
                        } else {
                            message = "";
                        }
                    }
                } else {
                    Log.e(TAG, "server. busy");
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
            return null;
        }

        @SuppressLint("NewApi")
        protected void onPostExecute(Void aVoid) {
            super.onPostExecute(aVoid);
            if (ForwardProfiles.this.isDestroyed()) {
                return;
            }
            dismissProgressDialog();
            if (message != null && !message.isEmpty()) {
                final BottomSheetDialog dialog = new BottomSheetDialog(ForwardProfiles.this);
                dialog.setContentView(R.layout.bottomdialogbox);
                dialog.setCancelable(true);
                TextView txt_messges = (TextView) dialog.findViewById(R.id.txt_messges);
                txt_messges.setText(message);
                CardView crdSubmit = (CardView) dialog.findViewById(R.id.declineButton);
                crdSubmit.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public void onClick(View view) {
                        dialog.dismiss();
                        onBackPressed();
                        finish();
                    }
                });
                dialog.show();
            } else {
                final BottomSheetDialog dialog = new BottomSheetDialog(ForwardProfiles.this);
                dialog.setContentView(R.layout.bottomdialogbox);
                dialog.setCancelable(true);
                TextView txt_messges = (TextView) dialog.findViewById(R.id.txt_messges);
                txt_messges.setText("Forward Profiles Successfully");
                CardView crdSubmit = (CardView) dialog.findViewById(R.id.declineButton);
                crdSubmit.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public void onClick(View view) {
                        dialog.dismiss();
                        onBackPressed();
                        finish();
                    }
                });
                dialog.show();
//                onBackPressed();
//                finish();
            }
        }
    }
}
