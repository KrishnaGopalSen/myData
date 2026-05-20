package com.jashnasolutions.anuragamatrimony.LoginPackage;

import android.annotation.SuppressLint;
import android.app.Dialog;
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
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.EditText;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.TextView;

import com.jashnasolutions.anuragamatrimony.HelperClass.Api;
import com.jashnasolutions.anuragamatrimony.HelperClass.ApiClass;
import com.jashnasolutions.anuragamatrimony.HelperClass.HttpHandler;
import com.jashnasolutions.anuragamatrimony.HelperClass.JSONParser;
import com.jashnasolutions.anuragamatrimony.HelperClass.PrefManager;
import com.jashnasolutions.anuragamatrimony.HomePackage.DashboardActivity;
import com.jashnasolutions.anuragamatrimony.R;

import org.apache.http.NameValuePair;
import org.apache.http.message.BasicNameValuePair;
import org.json.JSONArray;
import org.json.JSONObject;

import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.List;

import static android.content.ContentValues.TAG;

public class ParentsDetails08 extends AppCompatActivity {

    private TextView button_Parents,txtskip;
    private RadioGroup radioGroup,radioGroup1;
    private EditText txtFname,txtfOccu,txtmname,txtmOccuption,txtancestral,txtfamilyAbout;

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
        requestWindowFeature(Window.FEATURE_NO_TITLE);
        setContentView(R.layout.activity_parents_details08);

        button_Parents =(TextView)findViewById(R.id.button_Parents);
        radioGroup1 =(RadioGroup)findViewById(R.id.radioGroup1);
        radioGroup =(RadioGroup)findViewById(R.id.radioGroup);

        txtFname =(EditText)findViewById(R.id.txtFname);
        txtfOccu =(EditText)findViewById(R.id.txtfOccu);
        txtmname =(EditText)findViewById(R.id.txtmname);
        txtmOccuption =(EditText)findViewById(R.id.txtmOccuption);
        txtancestral =(EditText)findViewById(R.id.txtancestral);
        txtfamilyAbout =(EditText)findViewById(R.id.txtfamilyAbout);

        pref = ParentsDetails08.this.getSharedPreferences("LoginDetails", Context.MODE_PRIVATE);
        editor = pref.edit();
        uniqID = pref.getString("uniq_ID", null);
        if(uniqID != null && !uniqID.isEmpty()){
            new Profile_View().execute();
            new Profile_View1().execute();
        }else{
            onBackPressed();
        }


        radioGroup.setOnCheckedChangeListener(new RadioGroup.OnCheckedChangeListener() {
            public void onCheckedChanged(RadioGroup group, int checkedId) {
                if (checkedId == R.id.radioButton1) {
                    RadioButton r_normal1 = (RadioButton) findViewById(R.id.radioButton1);
                    fAlive = r_normal1.getText().toString().trim();
                } else if (checkedId == R.id.radioButton2) {
                    RadioButton r_ph = (RadioButton) findViewById(R.id.radioButton2);
                    fAlive = r_ph.getText().toString().trim();
                }
            }
        });


//        radioGroup.setOnCheckedChangeListener(new RadioGroup.OnCheckedChangeListener() {
//            public void onCheckedChanged(RadioGroup group, int checkedId) {
//                switch (checkedId) {
//                    case R.id.radioButton1:
//                        RadioButton r_normal1 = (RadioButton) findViewById(R.id.radioButton1);
//                        fAlive = r_normal1.getText().toString().trim();
//                        break;
//                    case R.id.radioButton1:
//                        RadioButton r_ph = (RadioButton) findViewById(R.id.radioButton2);
//                        fAlive = r_ph.getText().toString().trim();
//                        break;
//                }
//            }
//        });

//        radioGroup1.setOnCheckedChangeListener(new RadioGroup.OnCheckedChangeListener() {
//            public void onCheckedChanged(RadioGroup group, int checkedId) {
//                switch (checkedId) {
//                    case R.id.radioButton01:
//                        RadioButton r_normal1 = (RadioButton) findViewById(R.id.radioButton01);
//                        mAlive = r_normal1.getText().toString().trim();
//                        break;
//                    case R.id.radioButton02:
//                        RadioButton r_ph = (RadioButton) findViewById(R.id.radioButton02);
//                        mAlive = r_ph.getText().toString().trim();
//                        break;
//                }
//            }
//        });

        radioGroup1.setOnCheckedChangeListener(new RadioGroup.OnCheckedChangeListener() {
            public void onCheckedChanged(RadioGroup group, int checkedId) {
                if (checkedId == R.id.radioButton01) {
                    RadioButton r_normal1 = (RadioButton) findViewById(R.id.radioButton01);
                    mAlive = r_normal1.getText().toString().trim();
                } else if (checkedId == R.id.radioButton02) {
                    RadioButton r_ph = (RadioButton) findViewById(R.id.radioButton02);
                    mAlive = r_ph.getText().toString().trim();
                }
            }
        });

        button_Parents.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {


                fName = txtFname.getText().toString().trim();
                fOccupation = txtfOccu.getText().toString().trim();
                mName = txtmname.getText().toString().trim();
                mOccupation = txtmOccuption.getText().toString().trim();
                ancestralOrigin = txtancestral.getText().toString().trim();
                aboutf = txtfamilyAbout.getText().toString().trim();

                if(fAlive != null && !fAlive.isEmpty()){ }else{  fAlive="Alive";  }
                if(mAlive != null && !mAlive.isEmpty()){ }else{  mAlive="Alive";  }
                if(fName != null && !fName.isEmpty()){
                    if(fOccupation != null && !fOccupation.isEmpty()){
                        if(mName != null && !mName.isEmpty()){
                            if(mOccupation != null && !mOccupation.isEmpty()){
                               new CreateUpdateFamilyDetails().execute();
                            }else{snackbar = Snackbar.make(v, "Plese enter Mother's Occupation..!", Snackbar.LENGTH_LONG);
                                snackbar.show();}
                        }else{snackbar = Snackbar.make(v, "Plese enter Mother name..!", Snackbar.LENGTH_LONG);
                            snackbar.show();}
                    }else{snackbar = Snackbar.make(v, "Plese enter Father's Occupation..!", Snackbar.LENGTH_LONG);
                        snackbar.show();}
                }else{snackbar = Snackbar.make(v, "Plese enter father name..!", Snackbar.LENGTH_LONG);
                    snackbar.show();}
            }
        });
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
                //                Commented & added by RM 8 Sep 22 ==>
//                params.add(new BasicNameValuePair("mName", mName.toString().trim()));
                params.add(new BasicNameValuePair("mNameMor", mName.toString().trim()));
//                End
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
            if (ParentsDetails08.this.isDestroyed()) {
                return;
            }
            dismissProgressDialog();
            if(message != null && !message.isEmpty()){
                final BottomSheetDialog dialog = new BottomSheetDialog(ParentsDetails08.this);
                dialog.setContentView(R.layout.bottomdialogbox);
                dialog.setCancelable(true);
                TextView txt_messges = (TextView) dialog.findViewById(R.id.txt_messges);
                txt_messges.setText(getResources().getString(R.string.hint_persnalUpdate6));
                CardView crdSubmit =(CardView)dialog.findViewById(R.id.declineButton);
                crdSubmit.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public void onClick(View view) {
                        dialog.dismiss();
                        Intent intent1 = new Intent(ParentsDetails08.this, PartnerPreference09.class);
                        startActivity(intent1);
                        finish();
                    }
                });
                dialog.show();
            }else{
            }
        }
    }

    private void saveFamilyDetails(String familyId,String familyValues,String familyStatus,String fName,String fAlive,String aboutf,
                                   String fOccupation,String mName,String mAlive,String mOccupation,String bMarried,String cperson,
                                   String sElder,String sYounger,String sMarried,String familyType,String ancestralOrigin,String bElder,String bYounger) {
        new PrefManager(this).saveFamilyDetails(familyId,familyValues,familyStatus,fName,fAlive,aboutf,fOccupation,mName,mAlive,
                mOccupation,bMarried,cperson,sElder,sYounger, sMarried, familyType, ancestralOrigin,bElder,bYounger); }


    private void showProgressDialog() {
        if (pDialog == null) {
            pDialog = new ProgressDialog(ParentsDetails08.this);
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
            try {
                HttpHandler sh = new HttpHandler();
                uniqID = URLEncoder.encode(uniqID, "utf-8");
                String url_01 = "https://www.anuragamatrimony.com/json/pages/profile.php?uniqID=" + uniqID;
                String jsonStr = sh.makeServiceCall(url_01);
                Log.d("Create Response", jsonStr.toString());
                JSONObject jsonObj = new JSONObject(jsonStr);
                if (jsonObj != null) {
                    JSONArray view_Profile = jsonObj.getJSONArray("Details");
                    for (int i = 0; i < view_Profile.length(); i++) {
                        JSONObject data = view_Profile.getJSONObject(i);

                        if (data.has("uniqID")) {
                            if (!data.isNull("uniqID")) {
                                uniqID = data.getString("uniqID");
                            } else {
                                uniqID = "";
                            }
                        } else {
                            uniqID = "";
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
            if (ParentsDetails08.this.isDestroyed()) {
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
//                        Commeted by Rm 8 sep 22 ===>
//                        if (data.has("mName")) {
//                            if (!data.isNull("mName")) {
//                                mName = data.getString("mName");
//                            } else {
//                                mName = "";
//                            }
//                        } else {
//                            mName = "";
//                        }
//                    End
//               Added by RM 8 sep 22 == >
                        if (data.has("mNameMor")) {
                            if (!data.isNull("mNameMor")) {
                                mName = data.getString("mNameMor");
                            } else {
                                mName = "";
                            }
                        } else {
                            mName = "";
                        }
//                        End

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
            if (ParentsDetails08.this.isDestroyed()) {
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
                @SuppressLint("NewApi")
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