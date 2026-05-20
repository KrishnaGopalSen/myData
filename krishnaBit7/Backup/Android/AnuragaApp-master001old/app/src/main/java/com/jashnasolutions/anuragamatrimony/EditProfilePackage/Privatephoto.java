package com.jashnasolutions.anuragamatrimony.EditProfilePackage;

import android.annotation.SuppressLint;
import android.app.Dialog;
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
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

import com.jashnasolutions.anuragamatrimony.HelperClass.HttpHandler;
import com.jashnasolutions.anuragamatrimony.R;
import com.squareup.picasso.Picasso;

import org.json.JSONArray;
import org.json.JSONObject;

import static android.content.ContentValues.TAG;

public class Privatephoto extends AppCompatActivity {

    LinearLayout linearphotoprivacy;
    TextView removep;
    String passphotoprivce,messageviewa;
    String userdataID,photo_protect;
    //Added by VN 15-june
    String photo;
    ImageView imageViewshow2;
    //Ends..
    private ProgressDialog pDialog;
    SharedPreferences pref;
    SharedPreferences.Editor editor;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_privatephoto);
        new Photoprotect().execute();



        linearphotoprivacy = (LinearLayout)findViewById(R.id.linearphotoprivacy);
        removep = (TextView)findViewById(R.id.removep);
        //Added by VN 15-jun
        imageViewshow2 = (ImageView)findViewById(R.id.imageViewshow2);
        //ends..

//        new Photoprotect().execute();
//        if (photo_protect != null && !photo_protect.isEmpty()) {
//            linearphotoprivacy.setVisibility(View.GONE);
//            removep.setVisibility(View.VISIBLE);
//        } else {
//            linearphotoprivacy.setVisibility(View.VISIBLE);
//            removep.setVisibility(View.GONE);
//        }


        linearphotoprivacy.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                //Added by VN - 15-june- starts note added
                    final BottomSheetDialog dialog = new BottomSheetDialog(Privatephoto.this);
                    dialog.setContentView(R.layout.bottomdialogbox11);
                    dialog.setCancelable(true);
                    TextView txt_messges = (TextView) dialog.findViewById(R.id.txt_messges);
                    txt_messges.setText(" If you opt for this option, members need to ask you for permission and tend to skip your profile. Persons showing interest on your profile may be Few. \n" +
                            "\n" +
                            "NOTE : Your photos will be visible without permission for whom you have send interest or message.");
                CardView crdSubmit = (CardView) dialog.findViewById(R.id.declineButton);
                crdSubmit.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public void onClick(View view) {
                        dialog.dismiss();
//                        comment by RM (5 july 22)==>
                        final  Dialog dialog = new Dialog(Privatephoto.this);
//                        final BottomSheetDialog dialog = new BottomSheetDialog(Privatephoto.this);
//                        <== End
                        dialog.setContentView(R.layout.bottomdialogboxphotoprivace);
                        dialog.setCancelable(true);
                        final EditText txtpassword =(EditText)dialog.findViewById(R.id.txtpassword);
                        TextView closetxt =(TextView)dialog.findViewById(R.id.closetxt);
                        CardView crdSubmit =(CardView)dialog.findViewById(R.id.declineButton);
                        crdSubmit.setOnClickListener(new View.OnClickListener() {
                            @Override
                            public void onClick(View view) {
                                passphotoprivce =txtpassword.getText().toString();
                                if(passphotoprivce != null && !passphotoprivce.isEmpty()){
                                    new Privatephoto.Viewmessagedecline().execute();
                                    dialog.dismiss();
                                }else{
                                    txtpassword.requestFocus();
                                }
                            }
                        });
                        closetxt.setOnClickListener(new View.OnClickListener() {
                            @Override
                            public void onClick(View view) {
                                dialog.dismiss();
                            }
                        });
                        dialog.show();

                    }

                });
                dialog.show();



//                Commented by VN
//                final BottomSheetDialog dialog = new BottomSheetDialog(Privatephoto.this);
//                dialog.setContentView(R.layout.bottomdialogboxphotoprivace);
//                dialog.setCancelable(true);
//                final EditText txtpassword =(EditText)dialog.findViewById(R.id.txtpassword);
//                TextView closetxt =(TextView)dialog.findViewById(R.id.closetxt);
//                CardView crdSubmit =(CardView)dialog.findViewById(R.id.declineButton);
//                crdSubmit.setOnClickListener(new View.OnClickListener() {
//                    @Override
//                    public void onClick(View view) {
//                        passphotoprivce =txtpassword.getText().toString();
//                        if(passphotoprivce != null && !passphotoprivce.isEmpty()){
//                            new Privatephoto.Viewmessagedecline().execute();
//                            dialog.dismiss();
//                        }else{
//                            txtpassword.requestFocus();
//                        }
//                    }
//                });
//                closetxt.setOnClickListener(new View.OnClickListener() {
//                    @Override
//                    public void onClick(View view) {
//                        dialog.dismiss();
//                    }
//                });
//                dialog.show();

                // ends...
            }
        });
        removep.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                new Photoprotect().execute();
                final BottomSheetDialog dialog = new BottomSheetDialog(Privatephoto.this);
                dialog.setContentView(R.layout.bottomdialogboxphotoprivace12);
                dialog.setCancelable(true);
                final TextView txtpassword =(TextView)dialog.findViewById(R.id.txtpassword);
                txtpassword.setText(photo_protect);
                TextView closetxt =(TextView)dialog.findViewById(R.id.closetxt);
                TextView closetxt1 =(TextView)dialog.findViewById(R.id.closetxt1);

                closetxt1.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public void onClick(View view) {
                        passphotoprivce =txtpassword.getText().toString();
                        new Privatephoto.Viewmessagedecline().execute();
                        passphotoprivce ="";
                        txtpassword.setText(passphotoprivce);
                        Toast.makeText(Privatephoto.this, "Protection Can be Removed", Toast.LENGTH_SHORT).show();
                        dialog.dismiss();
                    }
                });
                closetxt.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public void onClick(View view) {
                        dialog.dismiss();
                    }
                });
                dialog.show();
            }
        });

//        removep.setOnClickListener(new View.OnClickListener() {
//            @Override
//            public void onClick(View v) {
//                new Privatephoto.Viewmessagedecline().execute();
//                if(photo_protect != null && !photo_protect.isEmpty()){
//                    new Privatephoto.Viewmessagedecline().execute();
//                    photo_protect ="";
//
//                    Toast.makeText(Privatephoto.this, "Protection Can be Removed", Toast.LENGTH_SHORT).show();
//                }else{
//
//                }
//
//            }
//        });

    }

    private class Photoprotect extends AsyncTask<Void, Void, Void> {
        @Override
        protected void onPreExecute() {
            super.onPreExecute();
            showProgressDialog();
        }

        @Override
        protected Void doInBackground(Void... voids) {
            try{

                HttpHandler sh = new HttpHandler();
                pref = Privatephoto.this.getSharedPreferences("LoginDetails", Context.MODE_PRIVATE);
                editor = pref.edit();
                String uniqID = pref.getString("uniq_ID", null);
                String url_01 = "https://www.anuragamatrimony.com/json/pages/profile.php?uniqID="+uniqID;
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
                        if (data.has("photo_protect")) {
                            if (!data.isNull("photo_protect")) {
                                photo_protect = data.getString("photo_protect");
                            }else{
                                photo_protect="";
                            }
                        }else{
                            photo_protect="";
                        }
                        //Added by 15-june VN to show photo
                        if (data.has("photo")) {
                            if (!data.isNull("photo")) {
                                photo = data.getString("photo");
                            }else{
                                photo="";
                            }
                        }else{
                            photo="";
                        }
                        //Ends...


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
            if (Privatephoto.this.isDestroyed()) {
                return;
            }
            dismissProgressDialog();
            try {
                if (photo_protect != null && !photo_protect.isEmpty()) {

                    linearphotoprivacy.setVisibility(View.GONE);
                    removep.setVisibility(View.VISIBLE);

                } else {
                    linearphotoprivacy.setVisibility(View.VISIBLE);
                    removep.setVisibility(View.GONE);

                }
                //Added by VN to show profile photo
                if (photo != null && !photo.isEmpty()) {

                     Picasso.with(Privatephoto.this).load("https://www.anuragamatrimony.com/" + photo).into(imageViewshow2);
                }
                //ends...
            }catch (Exception e){
                e.printStackTrace();
            }

        }
    }



    private class Viewmessagedecline extends AsyncTask<Void, Void, Void> {
        @Override
        protected void onPreExecute() {
            super.onPreExecute();
            showProgressDialog();
        }

        @Override
        protected Void doInBackground(Void... voids) {
            try{

                HttpHandler sh = new HttpHandler();
                pref = Privatephoto.this.getSharedPreferences("LoginDetails", Context.MODE_PRIVATE);
                editor = pref.edit();
                String uniqID = pref.getString("uniq_ID", null);
                String url_01 = "https://www.anuragamatrimony.com/json/pages/photoprotected.php?uniqID="+uniqID+"&photo_password="+passphotoprivce;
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
            if (Privatephoto.this.isDestroyed()) {
                return;
            }
            dismissProgressDialog();
            try {
                if (messageviewa != null && !messageviewa.isEmpty()) {
                    final BottomSheetDialog dialog = new BottomSheetDialog(Privatephoto.this);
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
            pDialog = new ProgressDialog(Privatephoto.this);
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
