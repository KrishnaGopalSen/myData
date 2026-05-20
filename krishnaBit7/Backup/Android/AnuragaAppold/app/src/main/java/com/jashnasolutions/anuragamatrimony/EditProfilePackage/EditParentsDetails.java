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
import android.widget.EditText;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.TextView;

import com.jashnasolutions.anuragamatrimony.HelperClass.Api;
import com.jashnasolutions.anuragamatrimony.HelperClass.ApiClass;
import com.jashnasolutions.anuragamatrimony.HelperClass.HttpHandler;
import com.jashnasolutions.anuragamatrimony.HelperClass.JSONParser;
import com.jashnasolutions.anuragamatrimony.HomePackage.EditPageProfile;
import com.jashnasolutions.anuragamatrimony.R;

import org.apache.http.NameValuePair;
import org.apache.http.message.BasicNameValuePair;
import org.json.JSONArray;
import org.json.JSONObject;

import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.List;

import static android.content.ContentValues.TAG;

public class EditParentsDetails extends AppCompatActivity {

    private TextView button_Parents;
    private RadioGroup radioGroup,radioGroup1;
    private EditText txtFname,txtfOccu,txtmname,txtmOccuption,txtancestral,txtfamilyAbout;

    private String message, uniqID = "", familyValues = "", familyStatus = "", fName = "", fAlive = "", fOccupation = "", mName = "", mAlive = "", mOccupation = "", bElder = "";
    private String bMarried = "", bYounger = "", sElder = "", sYounger = "", sMarried = "", familyType = "", ancestralOrigin = "", aboutf = "", cperson = "", familyId = "";

    private Snackbar snackbar;
    private ProgressDialog pDialog;
    SharedPreferences pref;
    SharedPreferences.Editor editor;
    JSONParser jsonParserc = new JSONParser();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        requestWindowFeature(Window.FEATURE_NO_TITLE);
        setContentView(R.layout.activity_editparentsdetails);

        button_Parents =(TextView)findViewById(R.id.button_Parents);
        radioGroup1 =(RadioGroup)findViewById(R.id.radioGroup1);
        radioGroup =(RadioGroup)findViewById(R.id.radioGroup);

        txtFname =(EditText)findViewById(R.id.txtFname);
        txtfOccu =(EditText)findViewById(R.id.txtfOccu);
        txtmname =(EditText)findViewById(R.id.txtmname);
        txtmOccuption =(EditText)findViewById(R.id.txtmOccuption);
        txtancestral =(EditText)findViewById(R.id.txtancestral);
        txtfamilyAbout =(EditText)findViewById(R.id.txtfamilyAbout);

        pref = EditParentsDetails.this.getSharedPreferences("LoginDetails", Context.MODE_PRIVATE);
        editor = pref.edit();
        uniqID = pref.getString("uniq_ID", null);
        if (uniqID != null && !uniqID.isEmpty()) {
            new Profile_View().execute();
        } else {
            onBackPressed();
        }

        radioGroup.setOnCheckedChangeListener(new RadioGroup.OnCheckedChangeListener() {
            public void onCheckedChanged(RadioGroup group, int checkedId) {
                switch (checkedId) {
                    case R.id.radioButton1:
                        RadioButton r_normal1 = (RadioButton) findViewById(R.id.radioButton1);
                        fAlive = r_normal1.getText().toString().trim();
                        break;
                    case R.id.radioButton2:
                        RadioButton r_ph = (RadioButton) findViewById(R.id.radioButton2);
                        fAlive = r_ph.getText().toString().trim();
                        break;
                }
            }
        });
//        Log.e("FatherAlive Status",fAlive);

        radioGroup1.setOnCheckedChangeListener(new RadioGroup.OnCheckedChangeListener() {
            public void onCheckedChanged(RadioGroup group, int checkedId) {
                switch (checkedId) {
                    case R.id.radioButton01:
                        RadioButton r_normal1 = (RadioButton) findViewById(R.id.radioButton01);
                        mAlive = r_normal1.getText().toString().trim();
                        break;
                    case R.id.radioButton02:
                        RadioButton r_ph = (RadioButton) findViewById(R.id.radioButton02);
                        mAlive = r_ph.getText().toString().trim();
                        break;
                }
            }
        });
//        Log.e("MotherAlive Status",mAlive);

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
//                Log.e("FatherAlive  on saving",fAlive);
//                Log.e("MotherAlive on saving",mAlive);
                 new CreateUpdateFamilyDetails().execute();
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
            try {

                String url_01 = Api.App_URL + ApiClass.url_family;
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
//                Log.e("fAlive on  Update", fAlive);
//                Log.e("mAlive on  Update", mAlive);
//                Log.e("mNameMor on  Update", mName);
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
                JSONObject jsonObj = jsonParserc.makeHttpRequest(url_01, "POST", params);
                Log.e("Update Url", url_01);
                Log.d("Create Response", jsonObj.toString());
                Log.e("Create Response update", jsonObj.toString());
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
            if (EditParentsDetails.this.isDestroyed()) {
                return;
            }
            dismissProgressDialog();
            if (message != null && !message.isEmpty()) {
                final BottomSheetDialog dialog = new BottomSheetDialog(EditParentsDetails.this);
                dialog.setContentView(R.layout.bottomdialogbox);
                dialog.setCancelable(true);
                TextView txt_messges = (TextView) dialog.findViewById(R.id.txt_messges);
                txt_messges.setText("Parents Details Update Successfully ");
                CardView crdSubmit = (CardView) dialog.findViewById(R.id.declineButton);
                crdSubmit.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public void onClick(View view) {
                        dialog.dismiss();
                        Intent intent1 = new Intent(EditParentsDetails.this, EditPageProfile.class);
                        startActivity(intent1);
                        finish();
                    }
                });
                dialog.show();
            } else {
            }
        }
    }


    private void showProgressDialog() {
        if (pDialog == null) {
            pDialog = new ProgressDialog(EditParentsDetails.this);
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
            try {
                HttpHandler sh = new HttpHandler();
                uniqID = URLEncoder.encode(uniqID, "utf-8");
                String url_01 = "https://www.anuragamatrimony.com/json/pages/familydetails.php?uniqID=" + uniqID;
                String jsonStr = sh.makeServiceCall(url_01);
                Log.d("Create Response", jsonStr.toString());
//                Log.e("Create Response Read", jsonStr.toString());
                JSONObject jsonObj = new JSONObject(jsonStr);
                if (jsonObj != null) {
                    JSONArray view_Profile = jsonObj.getJSONArray("FamilyDetails");
                    for (int i = 0; i < view_Profile.length(); i++) {
                        JSONObject data = view_Profile.getJSONObject(i);
                        Log.e("Data", String.valueOf(data));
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
//          commented by RM 8 sep 22 for Father Sattus===>
//                        if (data.has("fAlive")) {
//                            if (!data.isNull("fAlive")) {
//                                fAlive = data.getString("fAlive");
//                            } else {
//                                fAlive = "";
//                            }
//                        } else {
//                            fAlive = "";
//                        }
//              End
//                      Added by RM 8 sep 22 for Father Status ===>
                        if (data.has("fAlive")) {
                            if (!data.isNull("fAlive")) {
                                fAlive = data.getString("fAlive");
                            } else {
                                fAlive = "Alive";
                            }
                        } else {
                            fAlive = "Alive";
                        }
//                End
                        if (data.has("fOccupation")) {
                            if (!data.isNull("fOccupation")) {
                                fOccupation = data.getString("fOccupation");
                            } else {
                                fOccupation = "";
                            }
                        } else {
                            fOccupation = "";
                        }
//               commented by RM 8 sep 22 == >
//                        if (data.has("mName")) {
//                            if (!data.isNull("mName")) {
//                                mName = data.getString("mName");
//                            } else {
//                                mName = "";
//                            }
//                        } else {
//                            mName = "";
//                        }
// End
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
//                        Log.e("Read MName",mName);
//                        End
//                       Commented by Rm 8 sep 22 For mother Status ===>
//                        if (data.has("mAlive")) {
//                            if (!data.isNull("mAlive")) {
//                                mAlive = data.getString("mAlive");
//                            } else {
//                                mAlive = "";
//                            }
//                        } else {
//                            mAlive = "";
//                        }
//  End
//                       Added by Rm 8 sep 22 For mother Status ===>
                        if (data.has("mAlive")) {
                            if (!data.isNull("mAlive")) {
                                mAlive = data.getString("mAlive");
                            } else {
                                mAlive = "Alive";
                            }
                        } else {
                            mAlive = "Alive";
                        }
//                        End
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
            if (EditParentsDetails.this.isDestroyed()) {
                return;
            }
            dismissProgressDialog();
            if (familyId != null && !familyId.isEmpty()) {
                txtFname.setText(fName);
                txtfOccu.setText(fOccupation);
                txtmname.setText(mName);
                txtmOccuption.setText(mOccupation);
                txtancestral.setText(ancestralOrigin);
                txtfamilyAbout.setText(aboutf);

                RadioButton radioButton1,radioButton2,radioButton02,radioButton01;
                radioButton1 =(RadioButton)findViewById(R.id.radioButton1);
                radioButton2 =(RadioButton)findViewById(R.id.radioButton2);
                radioButton01 =(RadioButton)findViewById(R.id.radioButton01);
                radioButton02 =(RadioButton)findViewById(R.id.radioButton02);
//                Log.e("read fAlive", fAlive);
//                Log.e("read mAlive", mAlive);

                if (fAlive.equals("Alive")) {
                    radioButton1.setChecked(true);
                    radioButton2.setChecked(false);
                }else{
                    radioButton1.setChecked(false);
                    radioButton2.setChecked(true);
                }
                if (mAlive.equals("Alive")) {
                    radioButton01.setChecked(true);
                    radioButton02.setChecked(false);
                }else{
                    radioButton01.setChecked(false);
                    radioButton02.setChecked(true);
                }


            }
        }
    }
}