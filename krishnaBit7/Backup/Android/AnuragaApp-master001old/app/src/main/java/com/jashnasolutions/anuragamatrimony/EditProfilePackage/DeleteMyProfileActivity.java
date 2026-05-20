package com.jashnasolutions.anuragamatrimony.EditProfilePackage;

import android.annotation.SuppressLint;
import android.app.ProgressDialog;
import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.Typeface;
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
import com.jashnasolutions.anuragamatrimony.HelperClass.JSONParser;
import com.jashnasolutions.anuragamatrimony.HelperClass.SampleModel;
import com.jashnasolutions.anuragamatrimony.R;

import org.apache.http.NameValuePair;
import org.apache.http.message.BasicNameValuePair;
import org.json.JSONObject;

import java.util.ArrayList;
import java.util.List;

import ir.mirrajabi.searchdialog.SimpleSearchDialogCompat;
import ir.mirrajabi.searchdialog.core.BaseSearchDialogCompat;
import ir.mirrajabi.searchdialog.core.SearchResultListener;

import static android.content.ContentValues.TAG;

public class DeleteMyProfileActivity extends AppCompatActivity {

    private EditText txtreason,txtSource,txtFamilyStatus;
    private TextView button_Submit;

    private ProgressDialog pDialog;
    SharedPreferences pref;
    SharedPreferences.Editor editor;
    JSONParser jsonParserc = new JSONParser();
    JSONParser jsonParserc1 = new JSONParser();
    private Snackbar snackbar;
    private String message,reason,uniqID,source,shareexp;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        requestWindowFeature(Window.FEATURE_NO_TITLE);
        setContentView(R.layout.activitydeletemyprofile);


        txtreason =(EditText)findViewById(R.id.txtreason);
        txtSource =(EditText)findViewById(R.id.txtSource);
        txtFamilyStatus =(EditText)findViewById(R.id.txtFamilyStatus);
        button_Submit =(TextView) findViewById(R.id.button_Submit);



        txtreason.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                SimpleSearchDialogCompat dialog = new SimpleSearchDialogCompat(DeleteMyProfileActivity.this, "Select the reason for deleting your profile",
                        "Please enter ..", null, createFamilyValue(),
                        new SearchResultListener<SampleModel>() {
                            @Override
                            public void onSelected(BaseSearchDialogCompat dialog,
                                                   SampleModel item, int position) {
                                txtreason.setText(item.getTitle());
                                dialog.dismiss();
                            }
                        });
                dialog.show();
                dialog.getSearchBox().setTypeface(Typeface.SERIF);
            }
        });
        txtSource.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                SimpleSearchDialogCompat dialog = new SimpleSearchDialogCompat(DeleteMyProfileActivity.this, "Select the Source",
                        "Please enter ..", null, createFamilyValue1(),
                        new SearchResultListener<SampleModel>() {
                            @Override
                            public void onSelected(BaseSearchDialogCompat dialog,
                                                   SampleModel item, int position) {
                                txtSource.setText(item.getTitle());
                                dialog.dismiss();
                            }
                        });
                dialog.show();
                dialog.getSearchBox().setTypeface(Typeface.SERIF);
            }
        });
        button_Submit.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
//                Added by RM 16 june 22 ==>
                if(txtreason.getText().toString().equals("--Select--") ) {
//                    Toast.makeText(DeleteMyProfileActivity.this, "Please Select Reason", Toast.LENGTH_SHORT).show();
                    snackbar = Snackbar.make(v, "Please Select Reason..!", Snackbar.LENGTH_LONG);
                    snackbar.show();
                }
                else if( txtSource.getText().toString().equals("--Select--")) {
//                    Toast.makeText(DeleteMyProfileActivity.this, "Please Select Source", Toast.LENGTH_SHORT).show();
                    snackbar = Snackbar.make(v, "Please Select Source ..!", Snackbar.LENGTH_LONG);
                    snackbar.show();
                }
                else {

//                End <===
                    reason = txtreason.getText().toString().trim();
                    source = txtSource.getText().toString().trim();
                    shareexp = txtFamilyStatus.getText().toString().trim();
                    new CreateUpdatDetails().execute();
                }
            }
        });

    }
    private ArrayList<SampleModel> createFamilyValue() {
        ArrayList<SampleModel> items = new ArrayList<>();
        String[] number;
        number = getResources().getStringArray(R.array.sp_reason);
        for (int i = 0; i < number.length; i++) {
            items.add(new SampleModel(number[i]));
        }
        return items;
    }
    private ArrayList<SampleModel> createFamilyValue1() {
        ArrayList<SampleModel> items = new ArrayList<>();
        String[] number;
        number = getResources().getStringArray(R.array.sp_reason1);
        for (int i = 0; i < number.length; i++) {
            items.add(new SampleModel(number[i]));
        }
        return items;
    }
    private void showProgressDialog() {
        if (pDialog == null) {
            pDialog = new ProgressDialog(DeleteMyProfileActivity.this);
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
    private class CreateUpdatDetails extends AsyncTask<Void, Void, Void> {
        @Override
        protected void onPreExecute() {
            super.onPreExecute();
            showProgressDialog();
        }

        @Override
        protected Void doInBackground(Void... voids) {
            try {
                pref = DeleteMyProfileActivity.this.getSharedPreferences("LoginDetails", Context.MODE_PRIVATE);
                editor = pref.edit();
                uniqID = pref.getString("uniq_ID", null);

                String url_01 = Api.App_URL +"deleteprofile.php";
                List<NameValuePair> params = new ArrayList<NameValuePair>();
                params.add(new BasicNameValuePair("uniqID", uniqID.toString().trim()));
                params.add(new BasicNameValuePair("reason", reason.toString().trim()));
                params.add(new BasicNameValuePair("source", source.toString().trim()));
                params.add(new BasicNameValuePair("shareexp", shareexp.toString().trim()));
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
            if (DeleteMyProfileActivity.this.isDestroyed()) {
                return;
            }
            dismissProgressDialog();
            if (message != null && !message.isEmpty()) {
                final BottomSheetDialog dialog = new BottomSheetDialog(DeleteMyProfileActivity.this);
                dialog.setContentView(R.layout.bottomdialogbox);
                dialog.setCancelable(true);
                TextView txt_messges = (TextView) dialog.findViewById(R.id.txt_messges);
                txt_messges.setText("Request to delete your profile has been submitted. You will be notified by\n" +
                        "SMS and Email once it is deleted.");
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
                onBackPressed();
                finish();
            }
        }
    }
}
