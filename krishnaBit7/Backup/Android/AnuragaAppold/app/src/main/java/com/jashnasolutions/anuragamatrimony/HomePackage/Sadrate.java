package com.jashnasolutions.anuragamatrimony.HomePackage;

import android.annotation.SuppressLint;
import android.app.ProgressDialog;
import android.content.Context;
import android.content.SharedPreferences;
import android.os.AsyncTask;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import androidx.cardview.widget.CardView;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

import com.jashnasolutions.anuragamatrimony.HelperClass.HttpHandler;
import com.jashnasolutions.anuragamatrimony.R;

import org.json.JSONObject;

import static android.content.ContentValues.TAG;

public class Sadrate extends AppCompatActivity {
    private ProgressDialog pDialog;
    SharedPreferences pref;
    SharedPreferences.Editor editor;
    EditText Edit_comment;
    TextView txtsendbtn,closetxt;
    Button sendbtn;
    String okfeedback,okstatus="ok",messageviewa;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_sadrate);
        Edit_comment =(EditText)findViewById(R.id.Edit_comment);
        sendbtn =(Button) findViewById(R.id.sendbtn);
        closetxt =(TextView) findViewById(R.id.closetxt);


        sendbtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                okfeedback =Edit_comment.getText().toString();
                if(okfeedback != null && !okfeedback.isEmpty()){
                    new Rating().execute();
//                    Toast.makeText(Okrate.this, messageviewa, Toast.LENGTH_SHORT).show();


                }else{
                    Edit_comment.requestFocus();
                }

            }
        });
        closetxt.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                onBackPressed();
            }
        });
    }
    private class Rating extends AsyncTask<Void, Void, Void> {
        @Override
        protected void onPreExecute() {
            super.onPreExecute();
            showProgressDialog();
        }

        @Override
        protected Void doInBackground(Void... voids) {
            try{

                HttpHandler sh = new HttpHandler();
                pref = Sadrate.this.getSharedPreferences("LoginDetails", Context.MODE_PRIVATE);
                editor = pref.edit();
                String uniqID = pref.getString("uniq_ID", null);
                String url_01 = "https://www.anuragamatrimony.com/json/pages/feedback.php?uniqID="+uniqID+"&status="+okstatus+"&message="+okfeedback;
                String  jsonStr = sh.makeServiceCall(url_01);
                Log.d("Create Response", jsonStr.toString());
                JSONObject jsonObj = new JSONObject(jsonStr);
                if (jsonObj != null) {
                    if (jsonObj.has("message")) {
                        if (!jsonObj.isNull("message")) {
                            messageviewa = jsonObj.getString("message");
                        }else{
                            messageviewa="";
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
            if (Sadrate.this.isDestroyed()) {
                return;
            }
            dismissProgressDialog();
            try {
                if (messageviewa != null && !messageviewa.isEmpty()) {
                    final BottomSheetDialog dialog = new BottomSheetDialog(Sadrate.this);
                    dialog.setContentView(R.layout.bottomdialogbox);
                    dialog.setCancelable(true);
                    TextView txt_messges = (TextView) dialog.findViewById(R.id.txt_messges);
                    txt_messges.setText(messageviewa);
                    CardView crdSubmit = (CardView) dialog.findViewById(R.id.declineButton);
                    crdSubmit.setOnClickListener(new View.OnClickListener() {
                        @Override
                        public void onClick(View view) {
                            dialog.dismiss();
                        }
                    });
                    dialog.show();
                } else {
                }
            }catch (Exception e){
                e.printStackTrace();
            }

        }

    }
    private void showProgressDialog() {
        if (pDialog == null) {
            pDialog = new ProgressDialog(Sadrate.this);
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

}
