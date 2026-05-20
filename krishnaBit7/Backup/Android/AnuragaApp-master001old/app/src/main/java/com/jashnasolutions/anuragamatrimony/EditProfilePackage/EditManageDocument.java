package com.jashnasolutions.anuragamatrimony.EditProfilePackage;

import android.Manifest;
import android.annotation.SuppressLint;
import android.app.ProgressDialog;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.pm.PackageManager;
import android.graphics.Typeface;
import android.net.Uri;
import android.os.AsyncTask;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import androidx.annotation.NonNull;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;
import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;
import android.util.Log;
import android.view.View;
import android.view.Window;
import android.widget.Button;
import android.widget.ListView;
import android.widget.TextView;
import android.widget.Toast;

import com.jashnasolutions.anuragamatrimony.Adpterpackage.DoucmentslistAdpter;
import com.jashnasolutions.anuragamatrimony.HelperClass.FilePath;
import com.jashnasolutions.anuragamatrimony.HelperClass.HttpHandler;
import com.jashnasolutions.anuragamatrimony.HelperClass.ImageResize;
import com.jashnasolutions.anuragamatrimony.HelperClass.JSONParser;
import com.jashnasolutions.anuragamatrimony.HelperClass.SampleModel;
import com.jashnasolutions.anuragamatrimony.R;

import net.gotev.uploadservice.MultipartUploadRequest;

import org.apache.http.NameValuePair;
import org.apache.http.message.BasicNameValuePair;
import org.json.JSONArray;
import org.json.JSONObject;
import org.json.JSONTokener;

import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.List;
import java.util.StringTokenizer;
import java.util.UUID;

import ir.mirrajabi.searchdialog.SimpleSearchDialogCompat;
import ir.mirrajabi.searchdialog.core.BaseSearchDialogCompat;
import ir.mirrajabi.searchdialog.core.SearchResultListener;

import static android.content.ContentValues.TAG;

public class EditManageDocument extends AppCompatActivity {

    private TextView txtselectdocument,edname;
    private Button buttonChoose,buttonUpload;
    private int PICK_PDF_REQUEST = 1;
    private int REQUEST_CODE_DOC = 1;
    private static final int STORAGE_PERMISSION_CODE = 123;
    private Uri filePath;
    String path,fileset,f3,doctype;
    String file_url,s1,s2,first,second,ImageSizepath1;
    private int finalHeight;
    private int finalWidth;
    ImageResize re_size = new ImageResize();

    private ArrayList<String> docdocid = new ArrayList<String>();
    private ArrayList<String> docdoc_type = new ArrayList<String>();
    private ArrayList<String> docdoc_file = new ArrayList<String>();

    ListView listView;


    private String sex, age, name, emailID,uniqID,userdataID,message,rname,remail,pid;
    private ProgressDialog pDialog;
    SharedPreferences pref;
    SharedPreferences.Editor editor;
    JSONParser jsonParserc = new JSONParser();
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        requestWindowFeature(Window.FEATURE_NO_TITLE);
        setContentView(R.layout.activity_editmanagedocument);
        requestStoragePermission();


        txtselectdocument =(TextView)findViewById(R.id.txtselectdocument);
        edname =(TextView)findViewById(R.id.edname);
        buttonChoose = (Button)findViewById(R.id.buttonChoose);
        buttonUpload = (Button)findViewById(R.id.buttonUpload);
        listView =(ListView)findViewById(R.id.listView);

        pref = EditManageDocument.this.getSharedPreferences("LoginDetails", Context.MODE_PRIVATE);
        editor = pref.edit();
        uniqID = pref.getString("uniq_ID", null);
        if(uniqID != null && !uniqID.isEmpty()){
            new Profile_View().execute();
        }else{
            onBackPressed();
            finish();
        }

        txtselectdocument.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                SimpleSearchDialogCompat dialog = new SimpleSearchDialogCompat(EditManageDocument.this, "Select Document Type",
                        "Please enter ..", null, createMM(),
                        new SearchResultListener<SampleModel>() {
                            @Override
                            public void onSelected(BaseSearchDialogCompat dialog,
                                                   SampleModel item, int position) {
                                txtselectdocument.setText(item.getTitle());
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
                if(uniqID != null){
                    showFileChooser();
                }else{
                    Toast.makeText(EditManageDocument.this,"Server Busy ...",Toast.LENGTH_LONG).show();
                }
            }
        });

        buttonUpload.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                try{
                    String str = edname.getText().toString();
                    StringTokenizer tokens = new StringTokenizer(str, ".");
                    first = tokens.nextToken();
                    second = tokens.nextToken();
                    if(str != null && !str.isEmpty() && !str.equals("null")) {
                        doctype = txtselectdocument.getText().toString().trim();
                        if(doctype != null && !doctype.isEmpty()){
                            if(second.equals("jpg")){
                            ImageSizepath1 = FilePath.getPath(EditManageDocument.this, filePath);
                            finalHeight =600;
                            finalWidth =450;
                            path =re_size.resizeAndCompressImageBeforeSend1(EditManageDocument.this, ImageSizepath1, "Image.jpg",finalHeight,finalWidth);
                            uploadMultipart();
                        }else{
                            path = FilePath.getPath(EditManageDocument.this, filePath);
                            if (path != null && !path.isEmpty()) {
                                path = FilePath.getPath(EditManageDocument.this, filePath);
                                uploadMultipart();
                            } else {
                                Toast.makeText(EditManageDocument.this, "Server Busy ...", Toast.LENGTH_LONG).show();
                            }
                        }
                    }else{
                            Toast.makeText(EditManageDocument.this, "Please Select Document Type...", Toast.LENGTH_LONG).show();

                    }
                    }else{
                        Toast.makeText(EditManageDocument.this, "Server Busy ...", Toast.LENGTH_LONG).show();
                    }

                }catch (Exception e){
                    e.printStackTrace();
                    onBackPressed();
                }
            }
        });





    }
    private ArrayList<SampleModel> createMM() {
        ArrayList<SampleModel> items = new ArrayList<>();
        String[] number;
        number = getResources().getStringArray(R.array.sp_photo1);
        for (int i = 0; i < number.length; i++) {
            items.add(new SampleModel(number[i]));
        }
        return items;
    }
    private void showProgressDialog() {
        if (pDialog == null) {
            pDialog = new ProgressDialog(EditManageDocument.this);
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
//            if (EditManageDocument.this.isDestroyed()) {
//                return;
//            }
//            dismissProgressDialog();
            try{
               new CreateSearchResult().execute();

            }catch (Exception e){
                e.printStackTrace();
            }
        }
    }
    private class CreateSearchResult extends AsyncTask<Void, Void, Void> {

        @Override
        protected Void doInBackground(Void... voids) {
            try{

                pref = EditManageDocument.this.getSharedPreferences("LoginDetails", Context.MODE_PRIVATE);
                editor = pref.edit();
                String uniqIDs = pref.getString("uniq_ID", null);

                String url_01 ="https://www.anuragamatrimony.com/json/pages/doclist.php";
                List<NameValuePair> params = new ArrayList<NameValuePair>();
                params.add(new BasicNameValuePair("uniqID", uniqIDs.toString().trim()));
                JSONObject json = jsonParserc.makeHttpRequest( url_01,"POST", params);
                Log.d("Create Response", json.toString());
                if (json != null) {
                    String addcont =json.getString("doclist");
                    Object jsonResult = new JSONTokener(addcont).nextValue();
                    if(jsonResult instanceof JSONObject){
                        JSONObject jsonObj5 = new JSONObject(addcont);

                        String docid = "";
                        if (jsonObj5.has("docid")) {
                            if (!jsonObj5.isNull("docid")) {
                                docid = jsonObj5.getString("docid");
                            }
                        }
                        String doc_type = "";
                        if (jsonObj5.has("doc_type")) {
                            if (!jsonObj5.isNull("doc_type")) {
                                doc_type = jsonObj5.getString("doc_type");
                            }
                        }
                        String doc_file = "";
                        if (jsonObj5.has("doc_file")) {
                            if (!jsonObj5.isNull("doc_file")) {
                                doc_file = jsonObj5.getString("doc_file");
                            }
                        }
                        docdocid.add(docid);
                        docdoc_type.add(doc_type);
                        docdoc_file.add(doc_file);

                    }else {
                        JSONArray rel = json.getJSONArray("doclist");
                        for (int i = 0; i < rel.length(); i++) {
                            JSONObject jsonObj5 = rel.getJSONObject(i);

                            String docid = "";
                            if (jsonObj5.has("docid")) {
                                if (!jsonObj5.isNull("docid")) {
                                    docid = jsonObj5.getString("docid");
                                }
                            }
                            String doc_type = "";
                            if (jsonObj5.has("doc_type")) {
                                if (!jsonObj5.isNull("doc_type")) {
                                    doc_type = jsonObj5.getString("doc_type");
                                }
                            }
                            String doc_file = "";
                            if (jsonObj5.has("doc_file")) {
                                if (!jsonObj5.isNull("doc_file")) {
                                    doc_file = jsonObj5.getString("doc_file");
                                }
                            }
                            docdocid.add(docid);
                            docdoc_type.add(doc_type);
                            docdoc_file.add(doc_file);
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
            if (EditManageDocument.this.isDestroyed()) {
                return;
            }
            dismissProgressDialog();
//            try{
                DoucmentslistAdpter quickSearchAdpter = new DoucmentslistAdpter(EditManageDocument.this,docdocid,docdoc_type,docdoc_file);
                listView.setAdapter(quickSearchAdpter);

//            }catch (Exception e){
//                e.printStackTrace();
//            }


        }
    }






    public void uploadMultipart() {

        if (path == null) {

            Toast.makeText(EditManageDocument.this, "Please move your .pdf file to internal storage and retry", Toast.LENGTH_LONG).show();
        } else {
            try {
                pDialog = new ProgressDialog(EditManageDocument.this);
                pDialog.setMessage("Uploading, please wait...");
                pDialog.setCancelable(false);
                pDialog.show();



                pref = EditManageDocument.this.getSharedPreferences("LoginDetails", Context.MODE_PRIVATE);
                editor = pref.edit();
                String uniq_ID1 = pref.getString("uniq_ID", null);
                String urlupload ="https://www.anuragamatrimony.com/json/pages/uploaddoc.php";
                String uploadId = UUID.randomUUID().toString();

                new MultipartUploadRequest(EditManageDocument.this, uploadId, urlupload)
                        .addFileToUpload(path, "image")
                        .addParameter("uniqID", uniq_ID1)
                        .addParameter("doctype", doctype)
                        .setMaxRetries(2)
                        .startUpload();

                new Handler().postDelayed(new Runnable() {
                    @Override
                    public void run() {
                        if (pDialog.isShowing()) {
                            pDialog.dismiss();
                        }
                        edname.setText("");
                        final BottomSheetDialog dialog = new BottomSheetDialog(EditManageDocument.this);
                        dialog.setContentView(R.layout.bottomdialogbox);
                        dialog.setCancelable(true);
                        TextView txt_messges = (TextView) dialog.findViewById(R.id.txt_messges);
                        txt_messges.setText("Document uploaded Successfully ...!");
                        CardView crdSubmit =(CardView)dialog.findViewById(R.id.declineButton);
                        crdSubmit.setOnClickListener(new View.OnClickListener() {
                            @Override
                            public void onClick(View view) {
                                dialog.dismiss();
                                Intent intent1 = new Intent(getApplicationContext(), EditManageDocument.class);
                                startActivity(intent1);
                                finish();
                            }
                        });
                        dialog.show();


                    }
                }, 20000);

            } catch (Exception exc) {
            }
        }
    }
    private void showFileChooser() {

        String[] mimeTypes =
                {"application/msword","application/vnd.openxmlformats-officedocument.wordprocessingml.document", // .doc & .docx
                        "application/vnd.ms-powerpoint","application/vnd.openxmlformats-officedocument.presentationml.presentation", // .ppt & .pptx
                        "application/vnd.ms-excel","application/vnd.openxmlformats-officedocument.spreadsheetml.sheet", // .xls & .xlsx
                        "text/plain",
                        "application/pdf","image/*",
                        "application/zip"};

        Intent intent = new Intent(Intent.ACTION_GET_CONTENT);
        intent.addCategory(Intent.CATEGORY_OPENABLE);

        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.KITKAT) {
            intent.setType(mimeTypes.length == 1 ? mimeTypes[0] : "*/*");
            if (mimeTypes.length > 0) {
                intent.putExtra(Intent.EXTRA_MIME_TYPES, mimeTypes);
            }
        } else {
            String mimeTypesStr = "";
            for (String mimeType : mimeTypes) {
                mimeTypesStr += mimeType + "|";
            }
            intent.setType(mimeTypesStr.substring(0,mimeTypesStr.length() - 1));
        }
        startActivityForResult(Intent.createChooser(intent,"ChooseFile"), REQUEST_CODE_DOC);

    }
    @Override
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);

        if (requestCode == PICK_PDF_REQUEST && resultCode == EditManageDocument.this.RESULT_OK && data != null && data.getData() != null) {
            filePath = data.getData();
            path = FilePath.getPath(EditManageDocument.this, filePath);
            String idStr = path.substring(path.lastIndexOf('/') + 1);
            String pdfName = idStr.replace("/", "");
            edname.setText(pdfName);
        }
    }
    private void requestStoragePermission() {
        if (ContextCompat.checkSelfPermission(EditManageDocument.this, Manifest.permission.READ_EXTERNAL_STORAGE) == PackageManager.PERMISSION_GRANTED)
            return;

        if (ActivityCompat.shouldShowRequestPermissionRationale(EditManageDocument.this, Manifest.permission.READ_EXTERNAL_STORAGE)) {

        }
        ActivityCompat.requestPermissions(EditManageDocument.this, new String[]{Manifest.permission.READ_EXTERNAL_STORAGE}, STORAGE_PERMISSION_CODE);
    }

    @Override
    public void onRequestPermissionsResult(int requestCode, @NonNull String[] permissions, @NonNull int[] grantResults) {


        if (requestCode == STORAGE_PERMISSION_CODE) {

            if (grantResults.length > 0 && grantResults[0] == PackageManager.PERMISSION_GRANTED) {
                Toast.makeText(EditManageDocument.this, "Permission granted now you can read the storage", Toast.LENGTH_LONG).show();
            } else {
                Toast.makeText(EditManageDocument.this, "Oops you just denied the permission", Toast.LENGTH_LONG).show();
            }
        }
    }
}
