package com.jashnasolutions.anuragamatrimony.LoginPackage;

import android.annotation.SuppressLint;
import android.app.Dialog;
import android.app.ProgressDialog;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.graphics.Typeface;
import android.os.AsyncTask;
import android.os.Bundle;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.google.android.material.snackbar.Snackbar;
import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;
import android.util.Log;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.EditText;
import android.widget.TextView;

import com.jashnasolutions.anuragamatrimony.HelperClass.Api;
import com.jashnasolutions.anuragamatrimony.HelperClass.ApiClass;
import com.jashnasolutions.anuragamatrimony.HelperClass.HttpHandler;
import com.jashnasolutions.anuragamatrimony.HelperClass.JSONParser;
import com.jashnasolutions.anuragamatrimony.HelperClass.SampleModel;
import com.jashnasolutions.anuragamatrimony.HomePackage.DashboardActivity;
import com.jashnasolutions.anuragamatrimony.R;

import org.apache.http.NameValuePair;
import org.apache.http.message.BasicNameValuePair;
import org.json.JSONArray;
import org.json.JSONObject;

import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.List;

import ir.mirrajabi.searchdialog.SimpleSearchDialogCompat;
import ir.mirrajabi.searchdialog.core.BaseSearchDialogCompat;
import ir.mirrajabi.searchdialog.core.SearchResultListener;

import static android.content.ContentValues.TAG;

public class FamilyDetails07 extends AppCompatActivity {

    private TextView button_Family,txtskip;
    private EditText txtFamilyValue,txtFamilyType,txtFamilyStatus,txtnoOfedl_Bro,txtnoOfedl_sis,txtnoOfYaung_bro,txtnoOfYaung_sis;
    private EditText txtnoOfMarried_bro,txtnoOfMarried_sis;

    private String message,uniqID="",familyValues="",familyStatus="",fName="",fAlive="",fOccupation="",mName="",mAlive="",mOccupation="",bElder="";
    private String bMarried="",bYounger="",sElder="",sYounger="",sMarried="",familyType="",ancestralOrigin="",aboutf="",cperson="",familyId="";

    private Snackbar snackbar;
    private ProgressDialog pDialog;
    SharedPreferences pref;
    SharedPreferences.Editor editor;
    JSONParser jsonParserc = new JSONParser();
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_family_details07);

        button_Family =(TextView)findViewById(R.id.button_Family);
        txtFamilyValue =(EditText)findViewById(R.id.txtFamilyValue);
        txtFamilyType =(EditText)findViewById(R.id.txtFamilyType);
        txtFamilyStatus =(EditText)findViewById(R.id.txtFamilyStatus);
        txtnoOfedl_Bro =(EditText)findViewById(R.id.txtnoOfedl_Bro);
        txtnoOfedl_sis =(EditText)findViewById(R.id.txtnoOfedl_sis);
        txtnoOfYaung_bro =(EditText)findViewById(R.id.txtnoOfYaung_bro);
        txtnoOfYaung_sis =(EditText)findViewById(R.id.txtnoOfYaung_sis);
        txtnoOfMarried_bro  =(EditText)findViewById(R.id.txtnoOfMarried_bro);
        txtnoOfMarried_sis =(EditText)findViewById(R.id.txtnoOfMarried_sis);

        pref = FamilyDetails07.this.getSharedPreferences("LoginDetails", Context.MODE_PRIVATE);
        editor = pref.edit();
        uniqID = pref.getString("uniq_ID", null);
        if(uniqID != null && !uniqID.isEmpty()){
            new Profile_View().execute();
            new Profile_View1().execute();
        }else{
            onBackPressed();
        }

//        txtskip = (TextView) findViewById(R.id.txtskip);
//        txtskip.setOnClickListener(new View.OnClickListener() {
//            @Override
//            public void onClick(View v) {
//                Intent intent = new Intent(getApplicationContext(), ParentsDetails08.class);
//                startActivity(intent);
//                finish();
//            }
//        });


        txtFamilyValue.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                SimpleSearchDialogCompat dialog = new SimpleSearchDialogCompat(FamilyDetails07.this, getResources().getString(R.string.hint_FamilyValues),
                        "Please enter ..", null, createFamilyValue(),
                        new SearchResultListener<SampleModel>() {
                            @Override
                            public void onSelected(BaseSearchDialogCompat dialog,
                                                   SampleModel item, int position) {
                                txtFamilyValue.setText(item.getTitle());
                                dialog.dismiss();
                            }
                        });
                dialog.show();
                dialog.getSearchBox().setTypeface(Typeface.SERIF);
            }
        });
        txtFamilyType.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                SimpleSearchDialogCompat dialog = new SimpleSearchDialogCompat(FamilyDetails07.this, getResources().getString(R.string.hint_FamilyType),
                        "Please enter ..", null, createFamilyType(),
                        new SearchResultListener<SampleModel>() {
                            @Override
                            public void onSelected(BaseSearchDialogCompat dialog,
                                                   SampleModel item, int position) {
                                txtFamilyType.setText(item.getTitle());
                                dialog.dismiss();
                            }
                        });
                dialog.show();
                dialog.getSearchBox().setTypeface(Typeface.SERIF);
            }
        });
        txtFamilyStatus.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                SimpleSearchDialogCompat dialog = new SimpleSearchDialogCompat(FamilyDetails07.this, getResources().getString(R.string.hint_FamilyStatus),
                        "Please enter ..", null, createFamilyStatus(),
                        new SearchResultListener<SampleModel>() {
                            @Override
                            public void onSelected(BaseSearchDialogCompat dialog,
                                                   SampleModel item, int position) {
                                txtFamilyStatus.setText(item.getTitle());
                                dialog.dismiss();
                            }
                        });
                dialog.show();
                dialog.getSearchBox().setTypeface(Typeface.SERIF);
            }
        });

        txtnoOfedl_Bro.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                SimpleSearchDialogCompat dialog = new SimpleSearchDialogCompat(FamilyDetails07.this, getResources().getString(R.string.hint_elderbro),
                        "Please enter ..", null, createnumber(),
                        new SearchResultListener<SampleModel>() {
                            @Override
                            public void onSelected(BaseSearchDialogCompat dialog,
                                                   SampleModel item, int position) {
                                txtnoOfedl_Bro.setText(item.getTitle());
                                dialog.dismiss();
                            }
                        });
                dialog.show();
                dialog.getSearchBox().setTypeface(Typeface.SERIF);
            }
        });
        txtnoOfedl_sis.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                SimpleSearchDialogCompat dialog = new SimpleSearchDialogCompat(FamilyDetails07.this, getResources().getString(R.string.hint_eldersis),
                        "Please enter ..", null, createnumber(),
                        new SearchResultListener<SampleModel>() {
                            @Override
                            public void onSelected(BaseSearchDialogCompat dialog,
                                                   SampleModel item, int position) {
                                txtnoOfedl_sis.setText(item.getTitle());
                                dialog.dismiss();
                            }
                        });
                dialog.show();
                dialog.getSearchBox().setTypeface(Typeface.SERIF);
            }
        });

        txtnoOfYaung_bro.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                SimpleSearchDialogCompat dialog = new SimpleSearchDialogCompat(FamilyDetails07.this, getResources().getString(R.string.hint_yangbro),
                        "Please enter ..", null, createnumber(),
                        new SearchResultListener<SampleModel>() {
                            @Override
                            public void onSelected(BaseSearchDialogCompat dialog,
                                                   SampleModel item, int position) {
                                txtnoOfYaung_bro.setText(item.getTitle());
                                dialog.dismiss();
                            }
                        });
                dialog.show();
                dialog.getSearchBox().setTypeface(Typeface.SERIF);
            }
        });

        txtnoOfYaung_sis.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                SimpleSearchDialogCompat dialog = new SimpleSearchDialogCompat(FamilyDetails07.this, getResources().getString(R.string.hint_yangsis),
                        "Please enter ..", null, createnumber(),
                        new SearchResultListener<SampleModel>() {
                            @Override
                            public void onSelected(BaseSearchDialogCompat dialog,
                                                   SampleModel item, int position) {
                                txtnoOfYaung_sis.setText(item.getTitle());
                                dialog.dismiss();
                            }
                        });
                dialog.show();
                dialog.getSearchBox().setTypeface(Typeface.SERIF);
            }
        });

        txtnoOfMarried_bro.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                SimpleSearchDialogCompat dialog = new SimpleSearchDialogCompat(FamilyDetails07.this, getResources().getString(R.string.hint_bromerg),
                        "Please enter ..", null, createnumber(),
                        new SearchResultListener<SampleModel>() {
                            @Override
                            public void onSelected(BaseSearchDialogCompat dialog,
                                                   SampleModel item, int position) {
                                txtnoOfMarried_bro.setText(item.getTitle());
                                dialog.dismiss();
                            }
                        });
                dialog.show();
                dialog.getSearchBox().setTypeface(Typeface.SERIF);
            }
        });
        txtnoOfMarried_sis.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                SimpleSearchDialogCompat dialog = new SimpleSearchDialogCompat(FamilyDetails07.this, getResources().getString(R.string.hint_nosismerg),
                        "Please enter ..", null, createnumber(),
                        new SearchResultListener<SampleModel>() {
                            @Override
                            public void onSelected(BaseSearchDialogCompat dialog,
                                                   SampleModel item, int position) {
                                txtnoOfMarried_sis.setText(item.getTitle());
                                dialog.dismiss();
                            }
                        });
                dialog.show();
                dialog.getSearchBox().setTypeface(Typeface.SERIF);
            }
        });
        button_Family.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                familyValues = txtFamilyValue.getText().toString().trim();
                familyType = txtFamilyType.getText().toString().trim();
                familyStatus = txtFamilyStatus.getText().toString().trim();
                bElder = txtnoOfedl_Bro.getText().toString().trim();
                sElder = txtnoOfedl_sis.getText().toString().trim();
                bYounger =txtnoOfYaung_bro.getText().toString().trim();
                sYounger = txtnoOfYaung_sis.getText().toString().trim();
                bMarried = txtnoOfMarried_bro.getText().toString().trim();
                sMarried = txtnoOfMarried_sis.getText().toString().trim();
                if(familyStatus != null && !familyStatus.isEmpty()){
                    if(familyType != null && !familyType.isEmpty()){
                        if(familyValues != null && !familyValues.isEmpty()){
                            new CreateUpdateFamilyDetails().execute();
                        }else{snackbar = Snackbar.make(v, "Plese select Family Values..!", Snackbar.LENGTH_LONG);
                            snackbar.show();}
                    }else{snackbar = Snackbar.make(v, "Plese select Family Type..!", Snackbar.LENGTH_LONG);
                        snackbar.show();}
                }else{snackbar = Snackbar.make(v, "Plese select Family Status..!", Snackbar.LENGTH_LONG);
                    snackbar.show();}



            }
        });



    }

    private ArrayList<SampleModel> createnumber() {
        ArrayList<SampleModel> items = new ArrayList<>();
        String[] number;
        number = getResources().getStringArray(R.array.sp_number);
        for (int i = 0; i < number.length; i++) {
            items.add(new SampleModel(number[i]));
        }
        return items;
    }
    private ArrayList<SampleModel> createFamilyStatus() {
        ArrayList<SampleModel> items = new ArrayList<>();
        String[] number;
        number = getResources().getStringArray(R.array.sp_familyStatus);
        for (int i = 0; i < number.length; i++) {
            items.add(new SampleModel(number[i]));
        }
        return items;
    }
    private ArrayList<SampleModel> createFamilyValue() {
        ArrayList<SampleModel> items = new ArrayList<>();
        String[] number;
        number = getResources().getStringArray(R.array.sp_familyvalue);
        for (int i = 0; i < number.length; i++) {
            items.add(new SampleModel(number[i]));
        }
        return items;
    }

    private ArrayList<SampleModel> createFamilyType() {
        ArrayList<SampleModel> items = new ArrayList<>();
        String[] number;
        number = getResources().getStringArray(R.array.sp_familyType);
        for (int i = 0; i < number.length; i++) {
            items.add(new SampleModel(number[i]));
        }
        return items;
    }



    private class CreateUpdateFamilyDetails extends AsyncTask<Void, Void, Void> {
        @Override
        protected void onPreExecute() {
            super.onPreExecute();
            showProgressDialog();
        }
        @Override
        protected Void doInBackground(Void... voids) {
            try{

                String url_01 = Api.App_URL+ ApiClass.url_family;
                List<NameValuePair> params = new ArrayList<NameValuePair>();
                params.add(new BasicNameValuePair("uniqID", uniqID.toString().trim()));
                params.add(new BasicNameValuePair("familyValues", familyValues.toString().trim()));
                params.add(new BasicNameValuePair("familyStatus", familyStatus.toString().trim()));
                params.add(new BasicNameValuePair("fName", fName.toString().trim()));
                params.add(new BasicNameValuePair("fAlive", fAlive.toString().trim()));
                params.add(new BasicNameValuePair("fOccupation", fOccupation.toString().trim()));
                params.add(new BasicNameValuePair("mName", mName.toString().trim()));
                params.add(new BasicNameValuePair("mAlive", mAlive.toString().trim()));
                params.add(new BasicNameValuePair("mOccupation", mOccupation.toString().trim()));
                params.add(new BasicNameValuePair("bElder", bElder.toString().trim()));
                params.add(new BasicNameValuePair("bYounger", bYounger.toString().trim()));
                params.add(new BasicNameValuePair("bMarried", bMarried.toString().trim()));
                params.add(new BasicNameValuePair("sElder", sElder.toString().trim()));
                params.add(new BasicNameValuePair("sYounger", sYounger.toString().trim()));
                params.add(new BasicNameValuePair("sMarried", sMarried.toString().trim()));
                params.add(new BasicNameValuePair("familyType", familyType.toString().trim()));
                params.add(new BasicNameValuePair("ancestralOrigin", ancestralOrigin.toString().trim()));
                params.add(new BasicNameValuePair("aboutf", aboutf.toString().trim()));
                params.add(new BasicNameValuePair("cperson", cperson.toString().trim()));
                JSONObject jsonObj = jsonParserc.makeHttpRequest( url_01,"POST", params);
                Log.d("Create Response", jsonObj.toString());
                if (jsonObj != null) {
                    if (jsonObj.has("message")) {
                        if (!jsonObj.isNull("message")) {
                            message = jsonObj.getString("message");
                        }else{
                            message="";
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
            if (FamilyDetails07.this.isDestroyed()) {
                return;
            }
            dismissProgressDialog();
            if(message != null && !message.isEmpty()){
//                saveFamilyDetails(familyId,familyValues,familyStatus,fName,fAlive,aboutf,fOccupation,mName,mAlive,
//                        mOccupation,bMarried,cperson,sElder,sYounger,sMarried,familyType,ancestralOrigin,bElder,bYounger);
                final BottomSheetDialog dialog = new BottomSheetDialog(FamilyDetails07.this);
                dialog.setContentView(R.layout.bottomdialogbox);
                dialog.setCancelable(true);
                TextView txt_messges = (TextView) dialog.findViewById(R.id.txt_messges);
                txt_messges.setText(getResources().getString(R.string.hint_persnalUpdate5));
                CardView crdSubmit =(CardView)dialog.findViewById(R.id.declineButton);
                crdSubmit.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public void onClick(View view) {
                        dialog.dismiss();
                        Intent intent1 = new Intent(FamilyDetails07.this, ParentsDetails08.class);
                        startActivity(intent1);
                        finish();
                    }
                });
                dialog.show();
            }else{
            }
        }
    }

//    private void saveFamilyDetails(String familyId,String familyValues,String familyStatus,String fName,String fAlive,String aboutf,
//                                   String fOccupation,String mName,String mAlive,String mOccupation,String bMarried,String cperson,
//                                   String sElder,String sYounger,String sMarried,String familyType,String ancestralOrigin,String bElder,String bYounger) {
//        new PrefManager(this).saveFamilyDetails(familyId,familyValues,familyStatus,fName,fAlive,aboutf,fOccupation,mName,mAlive,
//                mOccupation,bMarried,cperson,sElder,sYounger, sMarried, familyType, ancestralOrigin,bElder,bYounger); }


    private void showProgressDialog() {
        if (pDialog == null) {
            pDialog = new ProgressDialog(FamilyDetails07.this);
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
//            showProgressDialog();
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
            if (FamilyDetails07.this.isDestroyed()) {
                return;
            }
//            dismissProgressDialog();



        }
    }

    private class Profile_View1 extends AsyncTask<Void, Void, Void> {
        @Override
        protected void onPreExecute() {
            super.onPreExecute();
            showProgressDialog();
        }

        @Override
        protected Void doInBackground(Void... voids) {
            try {
                HttpHandler sh = new HttpHandler();
                uniqID = URLEncoder.encode(uniqID, "utf-8");
                String url_01 = "https://www.anuragamatrimony.com/json/pages/familydetails.php?uniqID=" + uniqID;
                String jsonStr = sh.makeServiceCall(url_01);
                Log.d("Create Response", jsonStr.toString());
                JSONObject jsonObj = new JSONObject(jsonStr);
                if (jsonObj != null) {
                    JSONArray view_Profile = jsonObj.getJSONArray("FamilyDetails");
                    for (int i = 0; i < view_Profile.length(); i++) {
                        JSONObject data = view_Profile.getJSONObject(i);

                        if (data.has("familyId")) {
                            if (!data.isNull("familyId")) {
                                familyId = data.getString("familyId");
                            } else {
                                familyId = "";
                            }
                        } else {
                            familyId = "";
                        }
                        if (data.has("familyValues")) {
                            if (!data.isNull("familyValues")) {
                                familyValues = data.getString("familyValues");
                            } else {
                                familyValues = "";
                            }
                        } else {
                            familyValues = "";
                        }
                        if (data.has("familyStatus")) {
                            if (!data.isNull("familyStatus")) {
                                familyStatus = data.getString("familyStatus");
                            } else {
                                familyStatus = "";
                            }
                        } else {
                            familyStatus = "";
                        }
                        if (data.has("fName")) {
                            if (!data.isNull("fName")) {
                                fName = data.getString("fName");
                            } else {
                                fName = "";
                            }
                        } else {
                            fName = "";
                        }
                        if (data.has("fAlive")) {
                            if (!data.isNull("fAlive")) {
                                fAlive = data.getString("fAlive");
                            } else {
                                fAlive = "";
                            }
                        } else {
                            fAlive = "";
                        }
                        if (data.has("fOccupation")) {
                            if (!data.isNull("fOccupation")) {
                                fOccupation = data.getString("fOccupation");
                            } else {
                                fOccupation = "";
                            }
                        } else {
                            fOccupation = "";
                        }
                        if (data.has("mName")) {
                            if (!data.isNull("mName")) {
                                mName = data.getString("mName");
                            } else {
                                mName = "";
                            }
                        } else {
                            mName = "";
                        }
                        if (data.has("mAlive")) {
                            if (!data.isNull("mAlive")) {
                                mAlive = data.getString("mAlive");
                            } else {
                                mAlive = "";
                            }
                        } else {
                            mAlive = "";
                        }
                        if (data.has("mOccupation")) {
                            if (!data.isNull("mOccupation")) {
                                mOccupation = data.getString("mOccupation");
                            } else {
                                mOccupation = "";
                            }
                        } else {
                            mOccupation = "";
                        }
                        if (data.has("bMarried")) {
                            if (!data.isNull("bMarried")) {
                                bMarried = data.getString("bMarried");
                            } else {
                                bMarried = "";
                            }
                        } else {
                            bMarried = "";
                        }
                        if (data.has("bElder")) {
                            if (!data.isNull("bElder")) {
                                bElder = data.getString("bElder");
                            } else {
                                bElder = "";
                            }
                        } else {
                            bElder = "";
                        }
                        if (data.has("bYounger")) {
                            if (!data.isNull("bYounger")) {
                                bYounger = data.getString("bYounger");
                            } else {
                                bYounger = "";
                            }
                        } else {
                            bYounger = "";
                        }
                        if (data.has("sElder")) {
                            if (!data.isNull("sElder")) {
                                sElder = data.getString("sElder");
                            } else {
                                sElder = "";
                            }
                        } else {
                            sElder = "";
                        }
                        if (data.has("sYounger")) {
                            if (!data.isNull("sYounger")) {
                                sYounger = data.getString("sYounger");
                            } else {
                                sYounger = "";
                            }
                        } else {
                            sYounger = "";
                        }
                        if (data.has("sMarried")) {
                            if (!data.isNull("sMarried")) {
                                sMarried = data.getString("sMarried");
                            } else {
                                sMarried = "";
                            }
                        } else {
                            sMarried = "";
                        }
                        if (data.has("familyType")) {
                            if (!data.isNull("familyType")) {
                                familyType = data.getString("familyType");
                            } else {
                                familyType = "";
                            }
                        } else {
                            familyType = "";
                        }
                        if (data.has("ancestralOrigin")) {
                            if (!data.isNull("ancestralOrigin")) {
                                ancestralOrigin = data.getString("ancestralOrigin");
                            } else {
                                ancestralOrigin = "";
                            }
                        } else {
                            ancestralOrigin = "";
                        }
                        if (data.has("aboutf")) {
                            if (!data.isNull("aboutf")) {
                                aboutf = data.getString("aboutf");
                            } else {
                                aboutf = "";
                            }
                        } else {
                            aboutf = "";
                        }
                        if (data.has("cperson")) {
                            if (!data.isNull("cperson")) {
                                cperson = data.getString("cperson");
                            } else {
                                cperson = "";
                            }
                        } else {
                            cperson = "";
                        }


                    }
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
            return null;
        }

        @SuppressLint("NewApi")
        protected void onPostExecute(Void aVoid) {
            super.onPostExecute(aVoid);
            if (FamilyDetails07.this.isDestroyed()) {
                return;
            }
            dismissProgressDialog();
            if (familyId != null && !familyId.isEmpty()) {

//                if (familyValues != null && !familyValues.isEmpty()) {
//                    txtFamilyValue.setText(familyValues);
//                } else {
//                    txtFamilyValue.setText(getResources().getString(R.string.hint_notfill));
//                    txtFamilyValue.setTextColor(getResources().getColor(R.color.colormenu));
//                }
//                if (familyStatus != null && !familyStatus.isEmpty()) {
//                    txtFamilyStatus.setText(familyStatus);
//                } else {
//                    txtFamilyStatus.setText(getResources().getString(R.string.hint_notfill));
//                    txtFamilyStatus.setTextColor(getResources().getColor(R.color.colormenu));
//                }
//                if (familyType != null && !familyType.isEmpty()) {
//                    txtFamilyType.setText(familyType);
//                } else {
//                    txtFamilyType.setText(getResources().getString(R.string.hint_notfill));
//                    txtFamilyType.setTextColor(getResources().getColor(R.color.colormenu));
//                }
//
//                if (bElder != null && !bElder.isEmpty()) {
//                    if (bElder.equals("0")) {
//                        txtnoOfedl_Bro.setText("None");
//                    } else {
//                        txtnoOfedl_Bro.setText(bElder);
//                    }
//                } else {
//                    txtnoOfedl_Bro.setText(getResources().getString(R.string.hint_notfill));
//                    txtnoOfedl_Bro.setTextColor(getResources().getColor(R.color.colormenu));
//                }
//                if (sElder != null && !sElder.isEmpty()) {
//                    if (sElder.equals("0")) {
//                        txtnoOfedl_sis.setText("None");
//                    } else {
//                        txtnoOfedl_sis.setText(sElder);
//                    }
//                } else {
//                    txtnoOfedl_sis.setText(getResources().getString(R.string.hint_notfill));
//                    txtnoOfedl_sis.setTextColor(getResources().getColor(R.color.colormenu));
//                }
//                if (sYounger != null && !sYounger.isEmpty()) {
//                    if (sYounger.equals("0")) {
//                        txtnoOfYaung_sis.setText("None");
//                    } else {
//                        txtnoOfYaung_sis.setText(sYounger);
//                    }
//                } else {
//                    txtnoOfYaung_sis.setText(getResources().getString(R.string.hint_notfill));
//                    txtnoOfYaung_sis.setTextColor(getResources().getColor(R.color.colormenu));
//                }
//
//                if (bYounger != null && !bYounger.isEmpty()) {
//                    if (bYounger.equals("0")) {
//                        txtnoOfYaung_bro.setText("None");
//                    } else {
//                        txtnoOfYaung_bro.setText(bYounger);
//                    }
//                } else {
//                    txtnoOfYaung_bro.setText(getResources().getString(R.string.hint_notfill));
//                    txtnoOfYaung_bro.setTextColor(getResources().getColor(R.color.colormenu));
//                }
//                if (bMarried != null && !bMarried.isEmpty()) {
//                    if (bMarried.equals("0")) {
//                        txtnoOfMarried_bro.setText("None");
//                    } else {
//                        txtnoOfMarried_bro.setText(bMarried);
//                    }
//                } else {
//                    txtnoOfMarried_bro.setText(getResources().getString(R.string.hint_notfill));
//                    txtnoOfMarried_bro.setTextColor(getResources().getColor(R.color.colormenu));
//                }
//                if (sMarried != null && !sMarried.isEmpty()) {
//                    if (sMarried.equals("0")) {
//                        txtnoOfMarried_sis.setText("None");
//                    } else {
//                        txtnoOfMarried_sis.setText(sMarried);
//                    }
//                } else {
//                    txtnoOfMarried_sis.setText(getResources().getString(R.string.hint_notfill));
//                    txtnoOfMarried_sis.setTextColor(getResources().getColor(R.color.colormenu));
//                }

            }
        }
    }
    @Override
    public boolean onKeyDown(int keyCode, KeyEvent event) {
        //Handle the back button
        if(keyCode == KeyEvent.KEYCODE_BACK) {
            final Dialog dialog = new Dialog(this, R.style.theme_dialog);
            dialog.requestWindowFeature(Window.FEATURE_NO_TITLE);
            dialog.setCancelable(false);
            dialog.setContentView(R.layout.dialogexites);
            TextView Settings1 = (TextView) dialog.findViewById(R.id.Settings);
            Settings1.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    Intent intent1  = new Intent(getApplicationContext(), DashboardActivity.class);
                    startActivity(intent1);
                    finishAffinity();
                    dialog.dismiss();
                }
            });
            TextView ok = (TextView) dialog.findViewById(R.id.ok);
            ok.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    dialog.dismiss();
                }
            });
            Window window = dialog.getWindow();
            window.setLayout(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT);
            dialog.show();
            return true;
        }
        else {
            return super.onKeyDown(keyCode, event);
        }

    }
}
