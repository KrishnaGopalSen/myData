package com.jashnasolutions.anuragamatrimony.HomePackage;

import android.annotation.SuppressLint;
import android.app.ProgressDialog;
import android.content.SharedPreferences;
import android.os.AsyncTask;
import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import android.util.Log;
import android.view.Window;
import android.widget.ImageView;
import android.widget.TextView;

import com.jashnasolutions.anuragamatrimony.HelperClass.HttpHandler;
import com.jashnasolutions.anuragamatrimony.HelperClass.JSONParser;
import com.jashnasolutions.anuragamatrimony.R;
import com.squareup.picasso.Picasso;

import org.json.JSONArray;
import org.json.JSONObject;

public class PhotoviewActivity extends AppCompatActivity {
    private ImageView imge1,imge2,imge3;
    private String userdataID,photo2,photo1,photo,sex,age,name,uniqID;
    private TextView txts;

    private ProgressDialog pDialog;
    SharedPreferences pref;
    SharedPreferences.Editor editor;
    JSONParser jsonParserc = new JSONParser();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        requestWindowFeature(Window.FEATURE_NO_TITLE);
        setContentView(R.layout.activity_photoview);

        imge1 = (ImageView)findViewById(R.id.imge1);
        imge2 = (ImageView)findViewById(R.id.imge2);
        imge3 = (ImageView)findViewById(R.id.imge3);
        txts =(TextView)findViewById(R.id.txts);
        imge1.setVisibility(imge1.GONE);
        imge2.setVisibility(imge2.GONE);
        imge3.setVisibility(imge3.GONE);


        uniqID = getIntent().getStringExtra("unid");
        if(uniqID != null && !uniqID.isEmpty()){
           new Profile_View().execute();
        }else{
            onBackPressed();
        }



    }
    private void showProgressDialog() {
        if (pDialog == null) {
            pDialog = new ProgressDialog(PhotoviewActivity.this);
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
        protected void onPreExecute() {
            super.onPreExecute();
            showProgressDialog();
        }
        @Override
        protected Void doInBackground(Void... voids) {
            try{
                HttpHandler sh = new HttpHandler();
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

                        if (data.has("name")) {
                            if (!data.isNull("name")) {
                                name = data.getString("name");
                            }else{
                                name="";
                            }
                        }else{
                            name="";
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
            if (PhotoviewActivity.this.isDestroyed()) {
                return;
            }
            dismissProgressDialog();
            try{
                txts.setText(uniqID+" : "+name);
                if (photo != null && !photo.isEmpty()) {
                    imge1.setVisibility(imge1.VISIBLE);
                    Picasso.with(PhotoviewActivity.this).load("https://www.anuragamatrimony.com/" + photo).into(imge1);
                } else {
                    imge1.setVisibility(imge1.GONE);
                }
                if (photo1 != null && !photo1.isEmpty()) {
                    imge2.setVisibility(imge2.VISIBLE);
                    Picasso.with(PhotoviewActivity.this).load("https://www.anuragamatrimony.com/" + photo1).into(imge2);
                } else {
                    imge2.setVisibility(imge2.GONE);
                }
                if (photo2 != null && !photo2.isEmpty()) {
                    imge3.setVisibility(imge3.VISIBLE);
                    Picasso.with(PhotoviewActivity.this).load("https://www.anuragamatrimony.com/" + photo2).into(imge3);
                } else {
                    imge3.setVisibility(imge3.GONE);
                }
                }catch (Exception e){
                    e.printStackTrace();
                }
            }
        }
    }
