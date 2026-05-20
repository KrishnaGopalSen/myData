package com.jashnasolutions.anuragamatrimony.EditProfilePackage;

import android.Manifest;
import android.annotation.SuppressLint;
import android.app.Activity;
import android.app.ProgressDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.pm.PackageManager;
import android.database.Cursor;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Typeface;
import android.net.Uri;
import android.os.AsyncTask;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.provider.MediaStore;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.google.android.material.snackbar.Snackbar;
import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;
import android.util.Log;
import android.view.View;
import android.view.Window;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

import com.jashnasolutions.anuragamatrimony.HelperClass.FilePath;
import com.jashnasolutions.anuragamatrimony.HelperClass.HttpHandler;
import com.jashnasolutions.anuragamatrimony.HelperClass.ImageResize;
import com.jashnasolutions.anuragamatrimony.HelperClass.JSONParser;
import com.jashnasolutions.anuragamatrimony.HelperClass.SampleModel;
import com.jashnasolutions.anuragamatrimony.HomePackage.DashboardActivity;
import com.jashnasolutions.anuragamatrimony.HomePackage.EditPageProfile;
import com.jashnasolutions.anuragamatrimony.LoginPackage.EditHoroscopeDetails11;
import com.jashnasolutions.anuragamatrimony.R;

import net.gotev.uploadservice.MultipartUploadRequest;

import org.apache.http.NameValuePair;
import org.apache.http.message.BasicNameValuePair;
import org.json.JSONArray;
import org.json.JSONObject;

import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.UUID;

import ir.mirrajabi.searchdialog.SimpleSearchDialogCompat;
import ir.mirrajabi.searchdialog.core.BaseSearchDialogCompat;
import ir.mirrajabi.searchdialog.core.SearchResultListener;

import static android.content.ContentValues.TAG;

public class PhotoUploadActivity extends AppCompatActivity {

    private String sex, age, name, emailID,uniqID,userdataID,message,rname,remail,pid;
    private ProgressDialog pDialog;
    SharedPreferences pref;
    SharedPreferences.Editor editor;
    JSONParser jsonParserc = new JSONParser();
    private Snackbar snackbar;
    private final Handler handler = new Handler();
    private LinearLayout buttonChoose,linearCamera;
    private Button buttonUpload;
    ImageView imageViewbit;
    String ImageSizepath1;
    private Bitmap bitmap;
    private Uri filePath,filePath1;
    TextView ed;
    String path =null;
    String Profile_ID,type,photo,photo1,photo2,messgess,messageviewa;
    private int finalHeight;
    private int finalWidth;
    ImageResize re_size = new ImageResize();
    EditText txtselectPhotol;
    TextView deletmain,txtdelphoto1,txtdelphoto2;
    ImageView imageViewshow,imageViewshow1,imageViewshow2;
    LinearLayout lineryphoto1,lineryphoto,lineryphoto2;
    String photoname,photopostion,photo_approval,passphotoprivce;

    private int PICK_IMAGE_REQUEST = 1;
    private static final int STORAGE_PERMISSION_CODE = 123;
    private static final int CAMERA_REQUEST = 1888;
    public static final int REQUEST_ID_MULTIPLE_PERMISSIONS = 1;
    private String imgPath,cam;

    @SuppressLint("MissingInflatedId")
    @RequiresApi(api = Build.VERSION_CODES.JELLY_BEAN)
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        requestWindowFeature(Window.FEATURE_NO_TITLE);
        setContentView(R.layout.activity_photo_upload1);

        checkAndRequestPermissions();
        isWriteStoragePermissionGranted();
        isReadStoragePermissionGranted();
        requestStoragePermission();
        deleteCache(PhotoUploadActivity.this);


        buttonChoose = (LinearLayout)findViewById(R.id.buttonChoose);
        imageViewbit = (ImageView)findViewById(R.id.imageViewbit);
        buttonUpload = (Button) findViewById(R.id.buttonUpload);
        linearCamera =(LinearLayout)findViewById(R.id.linearCamera);
        ed =(TextView)findViewById(R.id.ed);
        txtselectPhotol =(EditText) findViewById(R.id.txtselectPhotol);
        imageViewshow =(ImageView)findViewById(R.id.imageViewshow);
        imageViewshow1 =(ImageView)findViewById(R.id.imageViewshow1);
        imageViewshow2 =(ImageView)findViewById(R.id.imageViewshow2);


        deletmain =(TextView)findViewById(R.id.deletmain);
        txtdelphoto1 =(TextView)findViewById(R.id.txtdelphoto1);
        txtdelphoto2 =(TextView)findViewById(R.id.txtdelphoto2);
        lineryphoto1 =(LinearLayout)findViewById(R.id.lineryphoto1);
        lineryphoto =(LinearLayout)findViewById(R.id.lineryphoto);
        lineryphoto2 =(LinearLayout)findViewById(R.id.lineryphoto2);
//        linearphotoprivacy =(LinearLayout)findViewById(R.id.linearphotoprivacy);

        imageViewbit.setVisibility(imageViewbit.GONE);
        imageViewshow.setVisibility(imageViewshow.GONE);
        imageViewshow1.setVisibility(imageViewshow1.GONE);
        imageViewshow2.setVisibility(imageViewshow2.GONE);
//        deletmain.setVisibility(deletmain.GONE);Commented by VN 22-june to remove option to delete main photo
        txtdelphoto1.setVisibility(txtdelphoto1.GONE);
        txtdelphoto2.setVisibility(txtdelphoto2.GONE);

        pref = PhotoUploadActivity.this.getSharedPreferences("LoginDetails", Context.MODE_PRIVATE);
        editor = pref.edit();
        uniqID = pref.getString("uniq_ID", null);
        if(uniqID != null && !uniqID.isEmpty()){
            new Profile_View().execute();
        }else{
            onBackPressed();
            finish();
        }

        lineryphoto1.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                showFileChooser();
                txtselectPhotol.setText("Photo 1");
            }
        });
        lineryphoto.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                showFileChooser();
                txtselectPhotol.setText("Main Photo");
            }
        });
        lineryphoto2.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                showFileChooser();
                txtselectPhotol.setText("Photo 2");
            }
        });



        txtselectPhotol.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                SimpleSearchDialogCompat dialog = new SimpleSearchDialogCompat(PhotoUploadActivity.this, "Select Photo Type",
                        "Please enter ..", null, createMM(),
                        new SearchResultListener<SampleModel>() {
                            @Override
                            public void onSelected(BaseSearchDialogCompat dialog,
                                                   SampleModel item, int position) {
                                txtselectPhotol.setText(item.getTitle());
                                dialog.dismiss();
                            }
                        });
                dialog.show();
                dialog.getSearchBox().setTypeface(Typeface.SERIF);
            }
        });

        buttonChoose.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                showFileChooser();
            }
        });
//        buttonUpload.setOnClickListener(new View.OnClickListener() {
//            @Override
//            public void onClick(View v) {
//                String gate =  ed.getText().toString().trim();
//                if(gate != null && !gate.isEmpty()){
//                    try {
//                        type =txtselectPhotol.getText().toString().trim();
//                        finalHeight =imageViewbit.getDrawable().getIntrinsicHeight();
//                        finalWidth =imageViewbit.getDrawable().getIntrinsicWidth();
//                        path =re_size.resizeAndCompressImageBeforeSend1(PhotoUploadActivity.this, ImageSizepath1, "Image.jpg",finalHeight,finalWidth);
//                        uploadMultipart();
//                    } catch (Exception e) {
//                        e.printStackTrace();
//                    }
//                }else{
//                    Toast.makeText(PhotoUploadActivity.this,"Please choose a file to upload",Toast.LENGTH_LONG).show();
//                }
//
//            }
//        });
        buttonUpload.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String gate =  ed.getText().toString().trim();
                if(gate != null && !gate.isEmpty()){
                    try {
                        if (cam != null && !cam.isEmpty()) {
                            try {
                                type =txtselectPhotol.getText().toString().trim();
                                finalHeight =imageViewbit.getDrawable().getIntrinsicHeight();
                                finalWidth =imageViewbit.getDrawable().getIntrinsicWidth();
//                                Commented BY VN 13Oct23 not to compress the image
                                path =ImageSizepath1;
                                Log.e("Cam: ",path );
//                                path =re_size.resizeAndCompressImageBeforeSend1(PhotoUploadActivity.this, ImageSizepath1, "Image.jpg",finalHeight,finalWidth);
                                uploadMultipart();
                            } catch (Exception e) {
                                e.printStackTrace();
                            }
                        } else{
                            try {
                                type =txtselectPhotol.getText().toString().trim();
                                finalHeight =imageViewbit.getDrawable().getIntrinsicHeight();
                                finalWidth =imageViewbit.getDrawable().getIntrinsicWidth();
//                                Commented BY VN 13Oct23 not to compress the image
                                path =ImageSizepath1;
                                Log.e("Cam:Else ",path );
//                                path =re_size.resizeAndCompressImageBeforeSend1(PhotoUploadActivity.this, ImageSizepath1, "Image.jpg",finalHeight,finalWidth);
                                uploadMultipart();
                            } catch (Exception e) {
                                e.printStackTrace();
                            }
                        }

                    } catch (Exception exc) {

                    }

                }else{
                    Toast.makeText(PhotoUploadActivity.this,"Please choose a file to upload",Toast.LENGTH_LONG).show();
                }

//                try {
//                    type =txtselectPhotol.getText().toString().trim();
//                    finalHeight =imageViewbit.getDrawable().getIntrinsicHeight();
//                    finalWidth =imageViewbit.getDrawable().getIntrinsicWidth();
//                    path =re_size.resizeAndCompressImageBeforeSend1(PhotoUploadActivity10.this, ImageSizepath1, "Image.jpg",finalHeight,finalWidth);
//                    uploadMultipart();
//                } catch (Exception e) {
//                    e.printStackTrace();
//                }

            }
        });




//        Commented by VN 22-june to remove option to delete main photo starts

//        deletmain.setOnClickListener(new View.OnClickListener() {
//            @Override
//            public void onClick(View v) {
//                AlertDialog.Builder builder;
//                if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.LOLLIPOP) {
//                    builder = new AlertDialog.Builder(PhotoUploadActivity.this, android.R.style.Theme_Material_Dialog_Alert);
//                } else {
//                    builder = new AlertDialog.Builder(PhotoUploadActivity.this);
//                }
//                builder.setTitle("Photo delete ")
//                        .setMessage("Are you sure you want to delete this photo?")
//                        .setPositiveButton(android.R.string.yes, new DialogInterface.OnClickListener() {
//                            public void onClick(DialogInterface dialog, int which) {
//                                photoname =photo.toString();
//                                photopostion="photo";
//                                new Get_deletphoto().execute();
//                            }
//                        })
//                        .setNegativeButton(android.R.string.no, new DialogInterface.OnClickListener() {
//                            public void onClick(DialogInterface dialog, int which) {
//
//                            }
//                        })
//                        .setIcon(android.R.drawable.ic_dialog_alert)
//                        .show();
//            }
//        });

//      Added by RM Starts===>

//        deletmain.setOnClickListener(new View.OnClickListener() {
//            @Override
//            public void onClick(View v) {
//                AlertDialog.Builder builder;
//                if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.LOLLIPOP) {
//                    builder = new AlertDialog.Builder(PhotoUploadActivity.this, android.R.style.Theme_Material_Dialog_Alert);
//                } else {
//                    builder = new AlertDialog.Builder(PhotoUploadActivity.this);
//                }
//                builder.setTitle("Set Main Photo ")
//                        .setMessage("Are you sure you want to Set this photo to Main Photo")
//                        .setPositiveButton(android.R.string.yes, new DialogInterface.OnClickListener() {
//                            public void onClick(DialogInterface dialog, int which) {
//
//
//                                 path = "https://www.anuragamatrimony.com/" + photo.trim();
//                                if (path != null && !path.isEmpty()){
//                                    try {
//                                        type= "Main Photo";
////                                        finalHeight =imageViewbit.getDrawable().getIntrinsicHeight();
////                                        finalWidth =imageViewbit.getDrawable().getIntrinsicWidth();
////                                        path =re_size.resizeAndCompressImageBeforeSend1(PhotoUploadActivity.this, uri, "Image.jpg",finalHeight,finalWidth);
//                                        uploadMultipart();
//                                    } catch (Exception e) {
//                                        e.printStackTrace();
//                                    }
//                                }
//
//                                }
//                        })
//                        .setNegativeButton(android.R.string.no, new DialogInterface.OnClickListener() {
//                            public void onClick(DialogInterface dialog, int which) {
//                            }
//                        })
//                        .setIcon(android.R.drawable.ic_dialog_alert)
//                        .show();
//            }
//        });


//        txtdelphoto1.setOnClickListener(new View.OnClickListener() {
//            @Override
//            public void onClick(View v) {
//                AlertDialog.Builder builder;
//                if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.LOLLIPOP) {
//                    builder = new AlertDialog.Builder(PhotoUploadActivity.this, android.R.style.Theme_Material_Dialog_Alert);
//                } else {
//                    builder = new AlertDialog.Builder(PhotoUploadActivity.this);
//                }
//                builder.setTitle("Set Main Photo ")
//                        .setMessage("Are you sure you want to Set this photo to Main Photo")
//                        .setPositiveButton(android.R.string.yes, new DialogInterface.OnClickListener() {
//                            public void onClick(DialogInterface dialog, int which) {
//
//                         path = "https://www.anuragamatrimony.com/" + photo1.trim();
//                                Log.e("path: ", path);
//                                if (path != null && !path.isEmpty()){
//                                    try {
//                                        type= "Photo 1";
////                                        imageViewshow1.setVisibility(imageViewshow1.VISIBLE);
////                                        finalHeight =imageViewshow1.getDrawable().getIntrinsicHeight();
////                                        finalWidth =imageViewshow1.getDrawable().getIntrinsicWidth();
////                                        path =re_size.resizeAndCompressImageBeforeSend1(PhotoUploadActivity.this, uri, "Image.jpg",finalHeight,finalWidth);
//                                        uploadMultipart();
//                                    } catch (Exception e) {
//                                        e.printStackTrace();
//                                    }
//                                }
//
//                            }
//                        })
//                        .setNegativeButton(android.R.string.no, new DialogInterface.OnClickListener() {
//                            public void onClick(DialogInterface dialog, int which) {
//
//                            }
//                        })
//                        .setIcon(android.R.drawable.ic_dialog_alert)
//                        .show();
//            }
//        });
//        txtdelphoto2.setOnClickListener(new View.OnClickListener() {
//            @Override
//            public void onClick(View v) {
//                AlertDialog.Builder builder;
//                if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.LOLLIPOP) {
//                    builder = new AlertDialog.Builder(PhotoUploadActivity.this, android.R.style.Theme_Material_Dialog_Alert);
//                } else {
//                    builder = new AlertDialog.Builder(PhotoUploadActivity.this);
//                }
//                builder.setTitle("Set Main Photo ")
//                        .setMessage("Are you sure you want to Set this photo to Main Photo")
//                        .setPositiveButton(android.R.string.yes, new DialogInterface.OnClickListener() {
//                            public void onClick(DialogInterface dialog, int which) {
//
//                                path = "https://www.anuragamatrimony.com/" + photo2.trim();
//                                Log.e("path: ", path);
//                                if (path != null && !path.isEmpty()){
//                                    try {
//                                        type= "Photo 1";
////                                        imageViewshow1.setVisibility(imageViewshow1.VISIBLE);
////                                        finalHeight =imageViewshow1.getDrawable().getIntrinsicHeight();
////                                        finalWidth =imageViewshow1.getDrawable().getIntrinsicWidth();
////                                        path =re_size.resizeAndCompressImageBeforeSend1(PhotoUploadActivity.this, uri, "Image.jpg",finalHeight,finalWidth);
//                                        uploadMultipart();
//                                    } catch (Exception e) {
//                                        e.printStackTrace();
//                                    }
//                                }
//
//                            }
//                        })
//                        .setNegativeButton(android.R.string.no, new DialogInterface.OnClickListener() {
//                            public void onClick(DialogInterface dialog, int which) {
//
//                            }
//                        })
//                        .setIcon(android.R.drawable.ic_dialog_alert)
//                        .show();
//            }
//        });


        txtdelphoto1.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                AlertDialog.Builder builder;
                if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.LOLLIPOP) {
                    builder = new AlertDialog.Builder(PhotoUploadActivity.this, android.R.style.Theme_Material_Dialog_Alert);
                } else {
                    builder = new AlertDialog.Builder(PhotoUploadActivity.this);
                }
                builder.setTitle("Photo delete ")
                        .setMessage("Are you sure you want to delete this photo?")
                        .setPositiveButton(android.R.string.yes, new DialogInterface.OnClickListener() {
                            public void onClick(DialogInterface dialog, int which) {
                                photoname =photo1.toString();
                                photopostion="photo1";
                                new Get_deletphoto().execute();
                            }
                        })
                        .setNegativeButton(android.R.string.no, new DialogInterface.OnClickListener() {
                            public void onClick(DialogInterface dialog, int which) {

                            }
                        })
                        .setIcon(android.R.drawable.ic_dialog_alert)
                        .show();
            }
        });


        txtdelphoto2.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                AlertDialog.Builder builder;
                if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.LOLLIPOP) {
                    builder = new AlertDialog.Builder(PhotoUploadActivity.this, android.R.style.Theme_Material_Dialog_Alert);
                } else {
                    builder = new AlertDialog.Builder(PhotoUploadActivity.this);
                }
                builder.setTitle("Photo delete ")
                        .setMessage("Are you sure you want to delete this photo?")
                        .setPositiveButton(android.R.string.yes, new DialogInterface.OnClickListener() {
                            public void onClick(DialogInterface dialog, int which) {
                                photoname =photo2.toString();
                                photopostion="photo2";
                                new Get_deletphoto().execute();
                            }
                        })
                        .setNegativeButton(android.R.string.no, new DialogInterface.OnClickListener() {
                            public void onClick(DialogInterface dialog, int which) {

                            }
                        })
                        .setIcon(android.R.drawable.ic_dialog_alert)
                        .show();
            }
        });

//        Ends...


//        linearphotoprivacy.setOnClickListener(new View.OnClickListener() {
//            @Override
//            public void onClick(View v) {
//                final BottomSheetDialog dialog = new BottomSheetDialog(PhotoUploadActivity.this);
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
//                            new Viewmessagedecline().execute();
//                            dialog.dismiss();
//                        }else{
//                            txtpassword.requestFocus();
//                        }
//
//                    }
//                });
//                closetxt.setOnClickListener(new View.OnClickListener() {
//                    @Override
//                    public void onClick(View view) {
//                            dialog.dismiss();
//                    }
//                });
//                dialog.show();
//            }
//        });

        linearCamera.setOnClickListener(new View.OnClickListener() {

            @Override
            public void onClick(View v) {
                if (getApplicationContext().getPackageManager().hasSystemFeature(
                        PackageManager.FEATURE_CAMERA)) {
                    // Open default camera
                    Intent intent = new Intent(MediaStore.ACTION_IMAGE_CAPTURE);
                    intent.putExtra(MediaStore.EXTRA_OUTPUT, filePath);
                    startActivityForResult(intent, CAMERA_REQUEST);

                } else {
                    Toast.makeText(getApplication(), "Camera not supported", Toast.LENGTH_LONG).show();
                }
            }
        });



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
                pref = PhotoUploadActivity.this.getSharedPreferences("LoginDetails", Context.MODE_PRIVATE);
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
            if (PhotoUploadActivity.this.isDestroyed()) {
                return;
            }
            dismissProgressDialog();
            try {
                if (messageviewa != null && !messageviewa.isEmpty()) {
                    final BottomSheetDialog dialog = new BottomSheetDialog(PhotoUploadActivity.this);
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




    @RequiresApi(api = Build.VERSION_CODES.JELLY_BEAN)
    @Override
    public void onBackPressed() {
        super.onBackPressed();
        Intent intent1  = new Intent(getApplicationContext(), DashboardActivity.class);
        startActivity(intent1);
        finishAffinity();
    }

    private ArrayList<SampleModel> createMM() {
        ArrayList<SampleModel> items = new ArrayList<>();
        String[] number;
        number = getResources().getStringArray(R.array.sp_photo);
        for (int i = 0; i < number.length; i++) {
            items.add(new SampleModel(number[i]));
        }
        return items;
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
                        if (data.has("photo_approval")) {
                            if (!data.isNull("photo_approval")) {
                                photo_approval = data.getString("photo_approval");
                            }else{
                                photo_approval="";
                            }
                        }else{
                            photo_approval="";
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
            if (PhotoUploadActivity.this.isDestroyed()) {
                return;
            }
            dismissProgressDialog();
            try{

                if(photo != null && !photo.isEmpty()){
                    imageViewshow.setVisibility(imageViewshow.VISIBLE);
//                    deletmain.setVisibility(deletmain.VISIBLE); Commented BY VN 22-june to remove delete option for main photo
                    String uri = "https://www.anuragamatrimony.com/" + photo.trim();
//                    Picasso.with(PhotoUploadActivity.this).load(uri).into(imageViewshow);
                    new DownloadImageTask().execute(uri);

                }else{
                    imageViewshow.setVisibility(imageViewshow.VISIBLE);

                    if(sex.equals("Male")){
                        imageViewshow.setImageResource(R.mipmap.boyimage);
                    }else{
                        imageViewshow.setImageResource(R.mipmap.girlimage);
                    }
                }
                if(photo1 != null && !photo1.isEmpty()){
                    txtdelphoto1.setVisibility(txtdelphoto1.VISIBLE);
                    imageViewshow1.setVisibility(imageViewshow1.VISIBLE);
                    String uri = "https://www.anuragamatrimony.com/" + photo1.trim();
                  //  Picasso.with(PhotoUploadActivity.this).load(uri).into(imageViewshow1);
                    new DownloadImageTask1().execute(uri);
                }else{
                    imageViewshow1.setVisibility(imageViewshow1.VISIBLE);
                    if(sex.equals("Male")){
                        imageViewshow1.setImageResource(R.mipmap.boyimage);
                    }else{
                        imageViewshow1.setImageResource(R.mipmap.girlimage);
                    }
                }
                if(photo2 != null && !photo2.isEmpty()){
                    txtdelphoto2.setVisibility(txtdelphoto2.VISIBLE);
                    imageViewshow2.setVisibility(imageViewshow2.VISIBLE);
                    String uri = "https://www.anuragamatrimony.com/" + photo2.trim();
                   // Picasso.with(PhotoUploadActivity.this).load(uri).into(imageViewshow2);
                    new DownloadImageTask2().execute(uri);
                }else{
                    imageViewshow2.setVisibility(imageViewshow2.VISIBLE);
                    if(sex.equals("Male")){
                        imageViewshow2.setImageResource(R.mipmap.boyimage);
                    }else{
                        imageViewshow2.setImageResource(R.mipmap.girlimage);
                    }
                }
            }catch (Exception e){
                e.printStackTrace();
            }
        }
    }
    private class DownloadImageTask extends AsyncTask<String, Void, Bitmap> {

        @Override
        protected void onPreExecute() {
            super.onPreExecute();
            showProgressDialog();
        }

        public DownloadImageTask() {

        }
        protected Bitmap doInBackground(String... urls) {
            String urldisplay = urls[0];
            Bitmap mIcon11 = null;
            try {
                InputStream in = new java.net.URL(urldisplay).openStream();
                mIcon11 = BitmapFactory.decodeStream(in);
            } catch (Exception e) {
                Log.e("Error", e.getMessage());
                e.printStackTrace();
            }
            return mIcon11;
        }

        @RequiresApi(api = Build.VERSION_CODES.JELLY_BEAN_MR1)
        protected void onPostExecute(Bitmap result) {
            if (PhotoUploadActivity.this.isDestroyed()) {
                return;
            }
            dismissProgressDialog();
            imageViewshow.setImageBitmap(result);

        }
    }

    private class DownloadImageTask1 extends AsyncTask<String, Void, Bitmap> {

        public DownloadImageTask1() {

        }
        protected Bitmap doInBackground(String... urls) {
            String urldisplay = urls[0];
            Bitmap mIcon11 = null;
            try {
                InputStream in = new java.net.URL(urldisplay).openStream();
                mIcon11 = BitmapFactory.decodeStream(in);
            } catch (Exception e) {
                Log.e("Error", e.getMessage());
                e.printStackTrace();
            }
            return mIcon11;
        }

        protected void onPostExecute(Bitmap result) {
            imageViewshow1.setImageBitmap(result);

        }
    }

    private class DownloadImageTask2 extends AsyncTask<String, Void, Bitmap> {

        public DownloadImageTask2() {

        }
        protected Bitmap doInBackground(String... urls) {
            String urldisplay = urls[0];
            Bitmap mIcon11 = null;
            try {
                InputStream in = new java.net.URL(urldisplay).openStream();
                mIcon11 = BitmapFactory.decodeStream(in);
            } catch (Exception e) {
                Log.e("Error", e.getMessage());
                e.printStackTrace();
            }
            return mIcon11;
        }

        protected void onPostExecute(Bitmap result) {
            imageViewshow2.setImageBitmap(result);

        }
    }




    private void showFileChooser() {
        Intent intent = new Intent();
        intent.setType("image/*");
        intent.setAction(Intent.ACTION_GET_CONTENT);
        startActivityForResult(Intent.createChooser(intent, "Select Picture"), PICK_IMAGE_REQUEST);
        imageViewbit.setVisibility(imageViewbit.VISIBLE);
    }
//    @Override
//    protected void onActivityResult(int requestCode, int resultCode, Intent data) {
//        super.onActivityResult(requestCode, resultCode, data);
//
//        if (requestCode == PICK_IMAGE_REQUEST && resultCode == PhotoUploadActivity.this.RESULT_OK && data != null && data.getData() != null) {
//            filePath = data.getData();
//            try {
//                ImageSizepath1 = FilePath.getPath(PhotoUploadActivity.this, filePath);
//                String path1 = FilePath.getPath(PhotoUploadActivity.this, filePath);
//                bitmap = MediaStore.Images.Media.getBitmap(PhotoUploadActivity.this.getContentResolver(), filePath);
//                imageViewbit.setImageBitmap(bitmap);
//                String idStr = path1.substring(path1.lastIndexOf('/') + 1);
//                String pdfName = idStr.replace("/", "");
//                ed.setText(pdfName);
//            } catch (IOException e) {
//                e.printStackTrace();
//            }
//        }
//
//    }

    @RequiresApi(api = Build.VERSION_CODES.KITKAT)
    @Override
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        if (resultCode != Activity.RESULT_CANCELED) {
            if (requestCode == PICK_IMAGE_REQUEST && resultCode == RESULT_OK && data != null && data.getData() != null) {
                filePath = data.getData();
                try {
                    ImageSizepath1 = FilePath.getPath(this, filePath);
                    String path1 = FilePath.getPath(this, filePath);
//                    New code added to check the image size not exceeding 2MB ==>Starts
                    File file = new File(path1);
                    long fileSizeInBytes = file.length();
                    long fileSizeInMB = fileSizeInBytes / (1024 * 1024);
                    Log.e( "imageSize: ", String.valueOf(fileSizeInMB));

                    // Check if the image size is greater than 2MB
                    if (fileSizeInMB > 2) {
                        // Flash a message to the user
                        Toast.makeText(this, "Please upload a photo less than 2MB", Toast.LENGTH_SHORT).show();
                    } else
//                    Ends..
                    {
                        imageViewbit.setVisibility(imageViewbit.VISIBLE);
                        bitmap = MediaStore.Images.Media.getBitmap(getContentResolver(), filePath);
                        imageViewbit.setImageBitmap(bitmap);
                        String idStr = path1.substring(path1.lastIndexOf('/') + 1);
                        String pdfName = idStr.replace("/", "");
                        ed.setText(pdfName);
                    }

                } catch (IOException e) {
                    e.printStackTrace();
                }
            } else if (requestCode == CAMERA_REQUEST && resultCode == RESULT_OK ) {
                try {
                    cam ="cam";
                    filePath1 = Uri.parse(getImagePath());
                    String filePaths = String.valueOf(filePath1);
                    Bitmap photo = (Bitmap) data.getExtras().get("data");
                    //                    New code added to check the image size not exceeding 2MB ==>Starts
                    File file = new File(filePaths);
                    long fileSizeInBytes = file.length();
                    long fileSizeInMB = fileSizeInBytes / (1024 * 1024);
                    Log.e( "imageSize: ", String.valueOf(fileSizeInMB));

                    // Check if the image size is greater than 2MB
                    if (fileSizeInMB > 2) {
                        // Flash a message to the user
                        Toast.makeText(this, "Please upload a photo less than 2MB", Toast.LENGTH_SHORT).show();
                    } else
//                    Ends..
                    {
                        imageViewbit.setVisibility(imageViewbit.VISIBLE);
                        imageViewbit.setImageBitmap(photo);
                        Uri tempUri = getImageUri(getApplicationContext(), photo);
                        filePath = getImageUri(getApplicationContext(), photo);
                        File finalFile = new File(getRealPathFromURI(tempUri));
                        ImageSizepath1 = String.valueOf(finalFile);
                        String idStr = filePaths.substring(filePaths.lastIndexOf('/') + 1);
                        String pdfName = idStr.replace("/", "");
                        ed.setText(pdfName);
                    }

                } catch (Exception e) {
                    e.printStackTrace();
                }


            } else {
                super.onActivityResult(requestCode, resultCode, data);
            }
        }

    }

    public String getImagePath() {
        //File file = new File(Environment.getExternalStorageDirectory() + "/DCIM/", "Camera/" + new Date().getTime() + ".png");
        File file = new File("/storage/emulated/0/DCIM/", "Camera/" + new Date().getTime() + ".png");
        Uri imgUri = Uri.fromFile(file);
        this.imgPath = file.getAbsolutePath();
        return imgPath;
    }

    public Uri getImageUri(Context inContext, Bitmap inImage) {
        Bitmap OutImage = Bitmap.createScaledBitmap(inImage, 1000, 1000,true);
        String path = MediaStore.Images.Media.insertImage(inContext.getContentResolver(), OutImage, "Title", null);
        return Uri.parse(path);
    }

    public String getRealPathFromURI(Uri uri) {
        String path = "";
        if (getContentResolver() != null) {
            Cursor cursor = getContentResolver().query(uri, null, null, null, null);
            if (cursor != null) {
                cursor.moveToFirst();
                int idx = cursor.getColumnIndex(MediaStore.Images.ImageColumns.DATA);
                path = cursor.getString(idx);
                cursor.close();
            }
        }
        return path;
    }

    @RequiresApi(api = Build.VERSION_CODES.JELLY_BEAN)
    public void uploadMultipart() {
        {
            if (path == null) {

                Toast.makeText(PhotoUploadActivity.this, "Please move your .pdf file to internal storage and retry", Toast.LENGTH_LONG).show();
            } else {
                //Uploading code
                try {
                    pDialog = new ProgressDialog(PhotoUploadActivity.this);
                    pDialog.setMessage("Uploading, please wait...");
                    pDialog.setCancelable(false);
                    pDialog.show();

                    Log.e("type",type);
                    type = type.replace(" ", "");
                    type = type.toLowerCase();
                    type = type.replace(" ", "");
                    Log.e("type1",type);
                    Log.e("path",path);

                    pref = PhotoUploadActivity.this.getSharedPreferences("LoginDetails", Context.MODE_PRIVATE);
                    editor = pref.edit();
                    Profile_ID = pref.getString("uniq_ID", null);


                    String url_view ="https://www.anuragamatrimony.com/json/pages/uploadphoto.php";
                    String uploadId = UUID.randomUUID().toString();
                    new MultipartUploadRequest(PhotoUploadActivity.this, uploadId, url_view)
                            .addFileToUpload(path, "image")
                            .addParameter("imageType", type)
                            .addParameter("uniqID", Profile_ID)
                            .setMaxRetries(2)
                            .startUpload(); //Starting the upload

                    new Handler().postDelayed(new Runnable() {
                        @Override
                        public void run() {
                            if (pDialog.isShowing()) {
                                pDialog.dismiss();
                            }
                            ed.setText("");
                            Log.e("After Upload Request","After Upload Request");
                            imageViewbit.setVisibility(imageViewbit.GONE);
                            final BottomSheetDialog dialog = new BottomSheetDialog(PhotoUploadActivity.this);
                            dialog.setContentView(R.layout.bottomdialogbox);
                            dialog.setCancelable(true);
                            TextView txt_messges = (TextView) dialog.findViewById(R.id.txt_messges);
                            txt_messges.setText("Photo Uploaded Successfully, Members can view it after approval from admin..!");
                            CardView crdSubmit =(CardView)dialog.findViewById(R.id.declineButton);
                            crdSubmit.setOnClickListener(new View.OnClickListener() {
                                @Override
                                public void onClick(View view) {
                                    dialog.dismiss();
//                                    Changed By VN 24Aug23 calling of PhotoUploadActivity as it is going in infinite loop
//                                    Intent intent1 = new Intent(getApplicationContext(), PhotoUploadActivity.class);
//                                    startActivity(intent1);
//                                    finish();
                                    Intent intent1 = new Intent(getApplicationContext(), DashboardActivity.class);
                                    startActivity(intent1);
                                    finishAffinity();
                                }
                            });
                            dialog.show();


                        }
                    }, 20000);

                } catch (Exception exc) {
                    Toast.makeText(this,"Fail",Toast.LENGTH_SHORT).show();
                    finish();
                    onBackPressed();
                }
            }
        }
    }

    private void requestStoragePermission() {
        if (ContextCompat.checkSelfPermission(this, Manifest.permission.READ_EXTERNAL_STORAGE) == PackageManager.PERMISSION_GRANTED)
            return;

        if (ActivityCompat.shouldShowRequestPermissionRationale(this, Manifest.permission.READ_EXTERNAL_STORAGE)) {

        }
        ActivityCompat.requestPermissions(this, new String[]{Manifest.permission.READ_EXTERNAL_STORAGE}, STORAGE_PERMISSION_CODE);
    }

    @Override
    public void onRequestPermissionsResult(int requestCode, @NonNull String[] permissions, @NonNull int[] grantResults) {


        if (requestCode == STORAGE_PERMISSION_CODE) {

            if (grantResults.length > 0 && grantResults[0] == PackageManager.PERMISSION_GRANTED) {
                Toast.makeText(this, "Permission granted now you can read the storage", Toast.LENGTH_LONG).show();
            } else {
                Toast.makeText(this, "Oops you just denied the permission", Toast.LENGTH_LONG).show();
            }
        }

    }

    private  boolean checkAndRequestPermissions() {
        int internet = ContextCompat.checkSelfPermission(this, Manifest.permission.INTERNET);
        int camera = ContextCompat.checkSelfPermission(this, android.Manifest.permission.CAMERA);
        int storage = ContextCompat.checkSelfPermission(this, android.Manifest.permission.WRITE_EXTERNAL_STORAGE);
        int loc = ContextCompat.checkSelfPermission(this, android.Manifest.permission.ACCESS_COARSE_LOCATION);
        int loc2 = ContextCompat.checkSelfPermission(this, android.Manifest.permission.ACCESS_FINE_LOCATION);
        int loc3 = ContextCompat.checkSelfPermission(this, android.Manifest.permission.READ_EXTERNAL_STORAGE);
        List<String> listPermissionsNeeded = new ArrayList<>();

        if (camera != PackageManager.PERMISSION_GRANTED) {
            listPermissionsNeeded.add(android.Manifest.permission.CAMERA);
        }
        if (internet != PackageManager.PERMISSION_GRANTED) {
            listPermissionsNeeded.add(android.Manifest.permission.INTERNET);
        }
        if (storage != PackageManager.PERMISSION_GRANTED) {
            listPermissionsNeeded.add(android.Manifest.permission.WRITE_EXTERNAL_STORAGE);
        }
        if (loc2 != PackageManager.PERMISSION_GRANTED) {
            listPermissionsNeeded.add(android.Manifest.permission.ACCESS_FINE_LOCATION);
        }
        if (loc != PackageManager.PERMISSION_GRANTED) {
            listPermissionsNeeded.add(android.Manifest.permission.ACCESS_COARSE_LOCATION);
        }
        if (loc3 != PackageManager.PERMISSION_GRANTED) {
            listPermissionsNeeded.add(Manifest.permission.READ_EXTERNAL_STORAGE);
        }
        if (!listPermissionsNeeded.isEmpty())
        {
            ActivityCompat.requestPermissions(this,listPermissionsNeeded.toArray
                    (new String[listPermissionsNeeded.size()]),REQUEST_ID_MULTIPLE_PERMISSIONS);
            return false;
        }
        return true;
    }






    private class Get_deletphoto extends AsyncTask<Void, Void, Void> {

        @Override
        protected void onPreExecute() {
            super.onPreExecute();
            showProgressDialog();
        }
        @Override
        protected Void doInBackground(Void... voids) {

            try{

                pref = PhotoUploadActivity.this.getSharedPreferences("LoginDetails", Context.MODE_PRIVATE);
                editor = pref.edit();
                String usID = pref.getString("uniq_ID", null);
                String url_deletphoto = "https://www.anuragamatrimony.com/json/pages/deletephoto.php";

                List<NameValuePair> params = new ArrayList<NameValuePair>();
                params.add(new BasicNameValuePair("uniqID", usID.toString().trim()));
                params.add(new BasicNameValuePair("photo", photoname.toString().trim()));
                params.add(new BasicNameValuePair("photoname", photopostion.toString().trim()));

                JSONObject json = jsonParserc.makeHttpRequest(url_deletphoto,"POST", params);
                Log.d("Create Response", json.toString());
                messgess =json.getString("message");



            }catch (Exception e){
                e.printStackTrace();
            }
            return null;
        }

        @RequiresApi(api = Build.VERSION_CODES.JELLY_BEAN_MR1)
        protected void onPostExecute(Void aVoid) {
            super.onPostExecute(aVoid);
            if (PhotoUploadActivity.this.isDestroyed()) {
                return;
            }
            dismissProgressDialog();
            if(messgess.equals("Success")){
                Intent intent = new Intent(PhotoUploadActivity.this,EditPageProfile.class);
                startActivity(intent);
                finish();
                Toast.makeText(PhotoUploadActivity.this,"Photo you successfully delete...",Toast.LENGTH_LONG).show();
            }else {
               onBackPressed();
               finish();
            }

        }
    }
    private void showProgressDialog() {
        if (pDialog == null) {
            pDialog = new ProgressDialog(PhotoUploadActivity.this);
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
    public static void deleteCache(Context context) {
        try {
            File dir = context.getCacheDir();
            deleteDir(dir);
        } catch (Exception e) { e.printStackTrace();}
    }

    public static boolean deleteDir(File dir) {
        if (dir != null && dir.isDirectory()) {
            String[] children = dir.list();
            for (int i = 0; i < children.length; i++) {
                boolean success = deleteDir(new File(dir, children[i]));
                if (!success) {
                    return false;
                }
            }
            return dir.delete();
        } else if(dir!= null && dir.isFile()) {
            return dir.delete();
        } else {
            return false;
        }
    }
    public  boolean isReadStoragePermissionGranted() {
        if (Build.VERSION.SDK_INT >= 23) {
            if (checkSelfPermission(Manifest.permission.READ_EXTERNAL_STORAGE)
                    == PackageManager.PERMISSION_GRANTED) {
                return true;
            } else {
                ActivityCompat.requestPermissions(this, new String[]{Manifest.permission.READ_EXTERNAL_STORAGE}, 3);
                return false;
            }
        }
        else {
            return true;
        }
    }

    public  boolean isWriteStoragePermissionGranted() {
        if (Build.VERSION.SDK_INT >= 23) {
            if (checkSelfPermission(Manifest.permission.WRITE_EXTERNAL_STORAGE)
                    == PackageManager.PERMISSION_GRANTED) {
                return true;
            } else {
                ActivityCompat.requestPermissions(this, new String[]{Manifest.permission.WRITE_EXTERNAL_STORAGE}, 2);
                return false;
            }
        }
        else { //permission is automatically granted on sdk<23 upon installation
            return true;
        }
    }


}
