package com.jashnasolutions.anuragamatrimony.EditProfilePackage;

import android.annotation.SuppressLint;
import android.app.ProgressDialog;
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

import org.json.JSONObject;

import java.net.URLEncoder;

import static android.content.ContentValues.TAG;

public class ForgotPasswordActivity extends AppCompatActivity {

    private ProgressDialog pDialog;
    SharedPreferences pref;
    SharedPreferences.Editor editor;
    JSONParser jsonParserc = new JSONParser();
    private String message,remail;
    private TextView button_ContactDet;
    private EditText mainEditText1;
    private Snackbar snackbar;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        requestWindowFeature(Window.FEATURE_NO_TITLE);
        setContentView(R.layout.activity_forgotpassword);

        button_ContactDet =(TextView)findViewById(R.id.button_ContactDet);
        mainEditText1 =(EditText)findViewById(R.id.mainEditText1);



        button_ContactDet.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                remail = mainEditText1.getText().toString().trim();
                if(remail != null && !remail.isEmpty()){
                    new CreateUpdatDetails().execute();
                }else{
                    snackbar = Snackbar.make(v, "Plese enter Email Address ..!", Snackbar.LENGTH_LONG);
                    snackbar.show();
                }
            }
        });



    }

    private void showProgressDialog() {
        if (pDialog == null) {
            pDialog = new ProgressDialog(ForgotPasswordActivity.this);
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
                HttpHandler sh = new HttpHandler();
//                String url_01 = Api.App_URL +"forgetpassword.php";
//                List<NameValuePair> params = new ArrayList<NameValuePair>();
//                params.add(new BasicNameValuePair("remail", remail.toString().trim()));
//                JSONObject jsonObj = jsonParserc.makeHttpRequest(url_01, "POST", params);
//                Log.d("Create Response", jsonObj.toString());

                remail = URLEncoder.encode(remail, "utf-8");
                String url_01 = Api.App_URL+"forgetpassword.php?remail="+remail;
                String  jsonStr = sh.makeServiceCall(url_01);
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
            if (ForgotPasswordActivity.this.isDestroyed()) {
                return;
            }
            dismissProgressDialog();
            if (message != null && !message.isEmpty()) {
                final BottomSheetDialog dialog = new BottomSheetDialog(ForgotPasswordActivity.this);
                dialog.setContentView(R.layout.bottomdialogbox);
                dialog.setCancelable(true);
                TextView txt_messges = (TextView) dialog.findViewById(R.id.txt_messges);
                txt_messges.setText("Receive your password at your E-mail ID.!");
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
                final BottomSheetDialog dialog = new BottomSheetDialog(ForgotPasswordActivity.this);
                dialog.setContentView(R.layout.bottomdialogbox);
                dialog.setCancelable(true);
                TextView txt_messges = (TextView) dialog.findViewById(R.id.txt_messges);
                txt_messges.setText("Receive your password at your E-mail ID.!");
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
            }
        }
    }
}
