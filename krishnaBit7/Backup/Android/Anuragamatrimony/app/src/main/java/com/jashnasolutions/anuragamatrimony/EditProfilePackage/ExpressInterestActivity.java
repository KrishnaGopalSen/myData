package com.jashnasolutions.anuragamatrimony.EditProfilePackage;

import android.annotation.SuppressLint;
import android.app.ProgressDialog;
import android.content.Context;
import android.content.Intent;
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
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.TextView;

import com.jashnasolutions.anuragamatrimony.HelperClass.Api;
import com.jashnasolutions.anuragamatrimony.HelperClass.ApiClass;
import com.jashnasolutions.anuragamatrimony.HelperClass.HttpHandler;
import com.jashnasolutions.anuragamatrimony.HelperClass.JSONParser;
import com.jashnasolutions.anuragamatrimony.HomePackage.ViewProfile;
import com.jashnasolutions.anuragamatrimony.R;

import org.json.JSONArray;
import org.json.JSONObject;

import java.net.URLEncoder;

import static android.content.ContentValues.TAG;

public class ExpressInterestActivity extends AppCompatActivity {

    private RadioGroup radioGroup;
    private TextView button_SendMyInterest,button_Cancel;
    private Snackbar snackbar;
    private ProgressDialog pDialog;
    SharedPreferences pref;
    SharedPreferences.Editor editor;
    JSONParser jsonParserc11 = new JSONParser();

    private String uniqID,message,RecId,ioption,userdataID,fire_baseid;
    private String calledFrom;//Added by VN 20-Jan23 to know previous activity for view profile

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        requestWindowFeature(Window.FEATURE_NO_TITLE);
        setContentView(R.layout.activity_expressinterest);


        radioGroup =(RadioGroup)findViewById(R.id.radioGroup);
        button_Cancel =(TextView)findViewById(R.id.button_Cancel);
        button_SendMyInterest =(TextView)findViewById(R.id.button_SendMyInterest);



        ioption = getResources().getString(R.string.hint_opction2);
        RecId = getIntent().getStringExtra("RecId");
        calledFrom =getIntent().getStringExtra("calledFrom");//Added by VN 20-Jan23 to know previous activity for view profile
        if(RecId != null && !RecId.isEmpty()){
            new Profile_View().execute();
        }else{
            onBackPressed();
        }


//        radioGroup.setOnCheckedChangeListener(new RadioGroup.OnCheckedChangeListener() {
//            public void onCheckedChanged(RadioGroup group, int checkedId) {
//                switch (checkedId) {
//                    case R.id.radioButton1:
//                        RadioButton r_normal1 = (RadioButton) findViewById(R.id.radioButton1);
//                        ioption = r_normal1.getText().toString().trim();
//                        break;
//                    case R.id.radioButton2:
//                        RadioButton r_normal2 = (RadioButton) findViewById(R.id.radioButton2);
//                        ioption = r_normal2.getText().toString().trim();
//                        break;
//                    case R.id.radioButton3:
//                        RadioButton r_normal3 = (RadioButton) findViewById(R.id.radioButton3);
//                        ioption = r_normal3.getText().toString().trim();
//                        break;
//                    case R.id.radioButton4:
//                        RadioButton r_normal4 = (RadioButton) findViewById(R.id.radioButton4);
//                        ioption = r_normal4.getText().toString().trim();
//                        break;
//                }
//            }
//        });


        radioGroup.setOnCheckedChangeListener(new RadioGroup.OnCheckedChangeListener() {
            public void onCheckedChanged(RadioGroup group, int checkedId) {
                if (checkedId == R.id.radioButton1) {
                    RadioButton r_normal1 = findViewById(R.id.radioButton1);
                    ioption = r_normal1.getText().toString().trim();
                } else if (checkedId == R.id.radioButton2) {
                    RadioButton r_normal2 = findViewById(R.id.radioButton2);
                    ioption = r_normal2.getText().toString().trim();
                } else if (checkedId == R.id.radioButton3) {
                    RadioButton r_normal3 = findViewById(R.id.radioButton3);
                    ioption = r_normal3.getText().toString().trim();
                } else if (checkedId == R.id.radioButton4) {
                    RadioButton r_normal4 = findViewById(R.id.radioButton4);
                    ioption = r_normal4.getText().toString().trim();
                }
            }
        });

        button_SendMyInterest.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if(RecId != null && !RecId.isEmpty()){
                    new CreateUpdatDetails().execute();
                }else{
                    onBackPressed();
                }


            }
        });
        button_Cancel.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                onBackPressed();
                finish();

            }
        });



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
                HttpHandler sh = new HttpHandler();
                pref = ExpressInterestActivity.this.getSharedPreferences("LoginDetails", Context.MODE_PRIVATE);
                editor = pref.edit();
                uniqID = pref.getString("uniq_ID", null);

                String url_01 = Api.App_URL + ApiClass.url_expressIntres;
                uniqID = URLEncoder.encode(uniqID, "utf-8");
                RecId = URLEncoder.encode(RecId, "utf-8");
                ioption = URLEncoder.encode(ioption, "utf-8");

                String url_express = Api.App_URL+"expressinterest.php?uniqID="+uniqID+"&RecId="+RecId+"&ioption="+ioption;
                String  jsonStr = sh.makeServiceCall(url_express);
                Log.d("Create Response", jsonStr.toString());

//                List<NameValuePair> params = new ArrayList<NameValuePair>();
//                params.add(new BasicNameValuePair("uniqID", uniqID.toString().trim()));
//                params.add(new BasicNameValuePair("RecId", RecId.toString().trim()));
//                params.add(new BasicNameValuePair("ioption", ioption.toString().trim()));
//                JSONObject jsonObj = jsonParserc11.makeHttpRequest(url_01, "POST", params);

                Log.d("Create Response", jsonStr.toString());
                JSONObject jsonObj = new JSONObject(jsonStr);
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
            if (ExpressInterestActivity.this.isDestroyed()) {
                return;
            }
            dismissProgressDialog();
            if (message != null && !message.isEmpty()) {
                if(fire_baseid != null && !fire_baseid.isEmpty()){
                    new Get_firbase().execute();
                }else{

                }
                if (message.equals("Your profile is not verified..!")) {
                    final BottomSheetDialog dialog = new BottomSheetDialog(ExpressInterestActivity.this);
                    dialog.setContentView(R.layout.bottomdialogbox10);
                    dialog.setCancelable(true);
                    TextView txt_messges = (TextView) dialog.findViewById(R.id.txt_messges);
                    txt_messges.setText(getString(R.string.title_virifiya));
                    CardView crdSubmit = (CardView) dialog.findViewById(R.id.declineButton);
                    crdSubmit.setOnClickListener(new View.OnClickListener() {
                        @Override
                        public void onClick(View view) {
                            dialog.dismiss();
                        }
                    });
                    dialog.show();
                } else {
                    final BottomSheetDialog dialog = new BottomSheetDialog(ExpressInterestActivity.this);
                    dialog.setContentView(R.layout.bottomdialogbox);
                    dialog.setCancelable(true);
                    TextView txt_messges = (TextView) dialog.findViewById(R.id.txt_messges);
                    txt_messges.setText(message);
                    CardView crdSubmit = (CardView) dialog.findViewById(R.id.declineButton);
                    crdSubmit.setOnClickListener(new View.OnClickListener() {
                        @Override
                        public void onClick(View view) {
                            dialog.dismiss();
                            //commented by VN 4jan 23 to change colour to green if express interest
//                            onBackPressed();
                            //Added by VN 4-jan-23 to change colour to green if express interest
                            try{
                                Intent intView = new Intent(getApplicationContext(), ViewProfile.class);
                                intView.putExtra("profileID",RecId);
                                intView.putExtra("calledFrom",calledFrom);//Added by VN 20-Jan23 to know previous activity for view profile
                                startActivity(intView);
                            }catch(Exception e){
                                e.printStackTrace();
                            }
                            //end..
                            finish();
                        }
                    });
                    dialog.show();

                }

            } else {
                final BottomSheetDialog dialog = new BottomSheetDialog(ExpressInterestActivity.this);
                dialog.setContentView(R.layout.bottomdialogbox);
                dialog.setCancelable(true);
                TextView txt_messges = (TextView) dialog.findViewById(R.id.txt_messges);
                txt_messges.setText("Express interest sent successfully..!");
                CardView crdSubmit = (CardView) dialog.findViewById(R.id.declineButton);
                crdSubmit.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public void onClick(View view) {
                        dialog.dismiss();
                        //commented by VN 4jan 23 to change colour to green if express interest
//                        onBackPressed();
                        //Added by VN 4-jan-23 to change colour to green if express interest
                        try{
                            Intent intView = new Intent(getApplicationContext(), ViewProfile.class);
                            intView.putExtra("profileID",RecId);
                            intView.putExtra("calledFrom",calledFrom);//Added by VN 20-Jan23 to know previous activity for view profile
                            startActivity(intView);
                        }catch(Exception e){
                            e.printStackTrace();
                        }
                        //end..
                        finish();
                    }
                });
                dialog.show();
            }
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
                pref = ExpressInterestActivity.this.getSharedPreferences("LoginDetails", Context.MODE_PRIVATE);
                editor = pref.edit();
                uniqID = pref.getString("uniq_ID", null);

                HttpHandler sh = new HttpHandler();
                RecId = URLEncoder.encode(RecId, "utf-8");
                Log.d("ExpressInterest", RecId);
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
                        if (data.has("fire_baseid")) {
                            if (!data.isNull("fire_baseid")) {
                                fire_baseid = data.getString("fire_baseid");
                            }else{
                                fire_baseid="";
                            }
                        }else{
                            fire_baseid="";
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
            if (ExpressInterestActivity.this.isDestroyed()) {
                return;
            }
            dismissProgressDialog();

            }
        }


    private void showProgressDialog() {
        if (pDialog == null) {
            pDialog = new ProgressDialog(ExpressInterestActivity.this);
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

    private class Get_firbase extends AsyncTask<Void, Void, Void> {


        @Override
        protected Void doInBackground(Void... voids) {

            try{
                SharedPreferences pref = ExpressInterestActivity.this.getSharedPreferences("LoginDetails", Context.MODE_PRIVATE);
                SharedPreferences.Editor editor = pref.edit();
                uniqID = pref.getString("uniq_ID", null);
                String mess ="Interest%20Sent%20by%20Profile%20Id%20("+uniqID+")";
                HttpHandler sh = new HttpHandler();
                String urls ="https://www.anuragamatrimony.com/json/notification/index.php?regId="+fire_baseid+"&title=Interest%20Received&message="+mess+"&push_type=individual";
                String jsonStr = sh.makeServiceCall(urls);
                Log.d("Create Response", jsonStr.toString());

            }catch (Exception e){
                e.printStackTrace();
                finish();
            }
            return null;
        }
    }



}
