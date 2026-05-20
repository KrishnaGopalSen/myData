package com.jashnasolutions.anuragamatrimony.HomePackage;

import android.Manifest;
import android.annotation.SuppressLint;
import android.app.Activity;
import android.app.ProgressDialog;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.pm.PackageManager;
import android.graphics.Typeface;
import android.net.Uri;
import android.os.AsyncTask;
import android.os.Bundle;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.google.android.material.snackbar.Snackbar;
import androidx.core.app.ActivityCompat;
import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;
import android.text.Html;
import android.util.Log;
import android.view.View;
import android.view.Window;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

import com.jashnasolutions.anuragamatrimony.HelperClass.Api;
import com.jashnasolutions.anuragamatrimony.HelperClass.HttpHandler;
import com.jashnasolutions.anuragamatrimony.HelperClass.JSONParser;
import com.jashnasolutions.anuragamatrimony.HelperClass.SampleModel;
import com.jashnasolutions.anuragamatrimony.R;

import org.apache.http.NameValuePair;
import org.apache.http.message.BasicNameValuePair;
import org.json.JSONArray;
import org.json.JSONObject;
import org.json.JSONTokener;

import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.List;

import static android.content.ContentValues.TAG;

import ir.mirrajabi.searchdialog.SimpleSearchDialogCompat;
import ir.mirrajabi.searchdialog.core.BaseSearchDialogCompat;
import ir.mirrajabi.searchdialog.core.SearchResultListener;

public class ViewContSHow extends AppCompatActivity {

    private Snackbar snackbar;
    int textlength=0;
    private ArrayList<String> arr_sort= new ArrayList<String>();
    private ArrayList<String> h_text= new ArrayList<String>();
    private ProgressDialog pDialog;
    SharedPreferences pref;
    SharedPreferences.Editor editor;
    JSONParser jsonParserc = new JSONParser();

    TextView txtnameview,txtnamefather,txtnamemother,txtMobileNoview,txtPhoneNoview,txtEmailview,txtAddressview,txttotalcontac;
    TextView txtviewcontactS,txtinformus,txtshowmesg;
    String uniqID,userdataID,emailID,sex,age,name, familyId,mName,fName,messageinfo,pid,uSpage="1",fire_baseid;
    private String viewPhone,viewMobile,viewaddress,viewemailID,viewRemCon="0",totalContact="0",Massageview,userdataIDuser,sendsubject,sendmsga,success;
    LinearLayout txtlinerlaayout;

    private ArrayList<String> v_proid= new ArrayList<String>();
//    Added by VN 20-june Invalid Contact Complaint - show reason as in web
    TextView txt_reason;
    String mreason;
//    Ends
//Added by VN 29-june to give calling function
    TextView txtcallPhNo,txtcallMobNo, txtMailBox;
//ends
private String calledFrom;//Added by VN 20-Jan23 to know previous activity for view profile

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        requestWindowFeature(Window.FEATURE_NO_TITLE);
        setContentView(R.layout.activity_viewcontshow);
        new Profile_View().execute();
//        comment by RM (5 july 22) To show correct Count==>
//        new CreateSearchResult().execute();
//     End
        pref = ViewContSHow.this.getSharedPreferences("LoginDetails", Context.MODE_PRIVATE);
        editor = pref.edit();
        uniqID = pref.getString("uniq_ID", null);
        pid = getIntent().getStringExtra("pid");
        calledFrom = getIntent().getStringExtra("calledFrom");//Added by VN 20-Jan23 to know previous activity for view profile
        if(pid != null && !pid.isEmpty()){
            new Profile_ViewUser().execute();
        }else{
            onBackPressed();
            finish();
        }


       txtnameview = (TextView)findViewById(R.id.txtnameview);
       txtnamefather = (TextView)findViewById(R.id.txtnamefather);
       txtnamemother = (TextView)findViewById(R.id.txtnamemother);
       txtMobileNoview = (TextView)findViewById(R.id.txtMobileNoview);
       txtPhoneNoview = (TextView)findViewById(R.id.txtPhoneNoview);
       txtEmailview = (TextView)findViewById(R.id.txtEmailview);
       txtAddressview = (TextView)findViewById(R.id.txtAddressview);
       txttotalcontac = (TextView)findViewById(R.id.txttotalcontac);
       txtviewcontactS = (TextView)findViewById(R.id.txtviewcontactS);
       txtshowmesg = (TextView)findViewById(R.id.txtshowmesg);
       txtinformus = (TextView)findViewById(R.id.txtinformus);
       txtlinerlaayout =(LinearLayout)findViewById(R.id.txtlinerlaayout);
        txtlinerlaayout.setVisibility(txtlinerlaayout.INVISIBLE);
//        Added by VN 20-june Invalid Contact complaint - show reason as in web
        txt_reason = (TextView) findViewById(R.id.txt_reason);
        txtMailBox = (TextView) findViewById(R.id.txtMailBox);
//        ends..
//        Added by VN 29-june to give calling function
        txtcallMobNo = (TextView)findViewById(R.id.txtcallMobNo);
        txtcallPhNo = (TextView)findViewById(R.id.txtcallPhNo);

        txtcallPhNo.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                try {
                    String smsNumber = txtPhoneNoview.getText().toString();
                    Intent callIntent = new Intent(Intent.ACTION_CALL);
                    callIntent.setData(Uri.parse("tel:"+smsNumber));
                    if (ActivityCompat.checkSelfPermission(ViewContSHow.this, Manifest.permission.CALL_PHONE) != PackageManager.PERMISSION_GRANTED) {
                        ActivityCompat.requestPermissions((Activity) ViewContSHow.this,
                                new String[]{Manifest.permission.CALL_PHONE},   //request specific permission from user
                                10);
                        return;
                    }else {
                        try{
                            ViewContSHow.this.startActivity(callIntent);
                        }
                        catch (android.content.ActivityNotFoundException ex){
                            Toast.makeText(ViewContSHow.this,"yourActivity is not founded",Toast.LENGTH_SHORT).show();
                        }
                    }

                }catch(Exception e){
                    e.printStackTrace();
                }

            }
        });
        txtcallMobNo.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                try {
                    String smsNumber = txtMobileNoview.getText().toString();
                    Intent callIntent = new Intent(Intent.ACTION_CALL);
                    callIntent.setData(Uri.parse("tel:"+smsNumber));
                    if (ActivityCompat.checkSelfPermission(ViewContSHow.this, Manifest.permission.CALL_PHONE) != PackageManager.PERMISSION_GRANTED) {
                        ActivityCompat.requestPermissions((Activity) ViewContSHow.this,
                                new String[]{Manifest.permission.CALL_PHONE},   //request specific permission from user
                                10);
                        return;
                    }else {
                        try{
                            ViewContSHow.this.startActivity(callIntent);
                        }
                        catch (android.content.ActivityNotFoundException ex){
                            Toast.makeText(ViewContSHow.this,"yourActivity is not founded",Toast.LENGTH_SHORT).show();
                        }
                    }

                }catch(Exception e){
                    e.printStackTrace();
                }

            }
        });
//  Added by RM (12 july 22) ===>
//        txtMailBox.setOnClickListener(new View.OnClickListener() {
//            @Override
//            public void onClick(View view) {
//
//                try {
////                    String ems = v_emailID.get(position);
////                    String isd = v_proid.get(position);
//                    Intent i = new Intent(Intent.ACTION_SEND);
//                    i.setType("message/rfc822");
////                    i.putExtra(Intent.EXTRA_EMAIL, new String[]{ems});
//                    i.putExtra(Intent.EXTRA_SUBJECT, "Anuraga Matrimony");
//                    i.putExtra(Intent.EXTRA_TEXT, "Hello..");
//                    try {
//                        final PackageManager pm = ViewContSHow.this.getPackageManager();
//                        final List<ResolveInfo> matches = pm.queryIntentActivities(i, 0);
//                        ResolveInfo best = null;
//                        for (final ResolveInfo info : matches)
//                            if (info.activityInfo.packageName.endsWith(".gm") || info.activityInfo.name.toLowerCase().contains("gmail"))
//                                best = info;
//                        if (best != null)
//                            i.setClassName(best.activityInfo.packageName, best.activityInfo.name);
//                        ViewContSHow.this.startActivity(Intent.createChooser(i, "Send mail..."));
//                    } catch (android.content.ActivityNotFoundException ex) {
//                        Toast.makeText(ViewContSHow.this, "There are no email clients installed.", Toast.LENGTH_SHORT).show();
//                    }
//
//                } catch (Exception e) {
//                    e.printStackTrace();
//                }
//
//            }
//        });
//        Ends Added by RM
//ends
        txt_reason.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                SimpleSearchDialogCompat dialog = new SimpleSearchDialogCompat(ViewContSHow.this, "Select Reason",
                        "Please enter ..", null, createReason(),
                        new SearchResultListener<SampleModel>() {
                            @Override
                            public void onSelected(BaseSearchDialogCompat dialog,
                                                   SampleModel item, int position) {
                                txt_reason.setText(item.getTitle());
                                mreason = String.valueOf(txt_reason.getText());
                                dialog.dismiss();
                            }
                        });
                dialog.show();
                dialog.getSearchBox().setTypeface(Typeface.SERIF);
            }
        });
//        Ends..
//   comment by RM (5 july 22) To show correct Count==>
//        String sage ="If contact not viewed already,one contact will be reduced from "+
//                "your allotted "+"<b>" + " (" +totalContact+")."+"</b>"+"<br> contact!!. Available Contacts"+"<b>" + " (" +viewRemCon+")"+".</b> ";

//        txttotalcontac.setText(Html.fromHtml(sage));
        //   <=== end

        txtviewcontactS.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                try{
                    if(pid != null && !pid.isEmpty()){
                        new CreateViewCont().execute();

                    }else{
                        onBackPressed();
                    }
                }catch(Exception e){
                    e.printStackTrace();
                }
            }
        });
        txtinformus.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                try{
                    if(uniqID != null && !uniqID.isEmpty()){
                        if (mreason != null) {

                            new CreateViewinfo().execute();
                        }else {
                            Toast.makeText(ViewContSHow.this,"Please select the reason!...",Toast.LENGTH_SHORT).show();
                        }
                    }else{

                    }
                }catch(Exception e){
                    e.printStackTrace();
                }
            }
        });
        LinearLayout linsd = (LinearLayout) findViewById(R.id.linsd);
        linsd.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                try{
                    onBackPressed();
                }catch(Exception e){
                    e.printStackTrace();
                }
            }
        });


        String sage1 ="In case the contacted "+"<b>bride / groom is already married</b>"+"," +
                " please inform us, we will confirm the same and "+"<b>add you </b>"+"the number of contacts to your account.";
        txtshowmesg.setText(Html.fromHtml(sage1));

    }
//Added by VN 20-june Invalid contact complaint reason
    private ArrayList<SampleModel> createReason() {
        ArrayList<SampleModel> items = new ArrayList<>();
        String[] number;
        number = getResources().getStringArray(R.array.sp_reason3);
        for (int i = 0; i < number.length; i++) {
            items.add(new SampleModel(number[i]));
        }
        return items;

    }
//    Ends..


    private void showProgressDialog() {
        if (pDialog == null) {
            pDialog = new ProgressDialog(ViewContSHow.this);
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
    private class Profile_ViewUser extends AsyncTask<Void, Void, Void> {
        @Override
        protected void onPreExecute() {
            super.onPreExecute();
            showProgressDialog();
        }

        @Override
        protected Void doInBackground(Void... voids) {
            try{
                SharedPreferences pref = ViewContSHow.this.getSharedPreferences("LoginDetails", Context.MODE_PRIVATE);
                SharedPreferences.Editor editor = pref.edit();
                String uniqIDuserd = pref.getString("uniq_ID", null);
                HttpHandler sh = new HttpHandler();
                String url_01 ="https://www.anuragamatrimony.com/json/pages/profile.php?uniqID="+uniqIDuserd;
                String  jsonStr = sh.makeServiceCall(url_01);
                Log.d("Create Response", jsonStr.toString());
                JSONObject jsonObj = new JSONObject(jsonStr);
                if (jsonObj != null) {
                    JSONArray view_Profile = jsonObj.getJSONArray("Details");
                    for (int i = 0; i < view_Profile.length(); i++) {
                        JSONObject data = view_Profile.getJSONObject(i);

                        if (data.has("userdataID")) {
                            if (!data.isNull("userdataID")) {
                                userdataIDuser = data.getString("userdataID");
                            }else{
                                userdataIDuser="";
                            }
                        }else{
                            userdataIDuser="";
                        }
                        if (data.has("totalContact")) {
                            if (!data.isNull("totalContact")) {
                                totalContact = data.getString("totalContact");
                            }else{
                                totalContact="";
                            }
                        }else{
                            totalContact="";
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
//      comment by RM (5 july 22) To show correct Count==>
//            String sage ="If contact not viewed already,one contact will be reduced from "+
//                    "your allotted "+"<b>" + " (" +totalContact+")."+"</b>"+"<br> contact!!. Available Contacts"+"<b>" + " (" +viewRemCon+")"+".</b> ";
//            txttotalcontac.setText(Html.fromHtml(sage));
            new CreateSearchResult().execute();
//             <=== End
            new Profile_View().execute();
        }
    }


    private class Profile_View extends AsyncTask<Void, Void, Void> {

        @Override
        protected Void doInBackground(Void... voids) {
            try{
                HttpHandler sh = new HttpHandler();

                pid = URLEncoder.encode(pid, "utf-8");
                String url_01 ="https://www.anuragamatrimony.com/json/pages/profile.php?uniqID="+pid;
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
                                pid = data.getString("uniqID");
                            }else{
                                pid="";
                            }
                        }else{
                            pid="";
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
                        if (data.has("fire_baseid")) {
                            if (!data.isNull("fire_baseid")) {
                                fire_baseid = data.getString("fire_baseid");
                            }else{
                                fire_baseid="";
                            }
                        }else{
                            fire_baseid="";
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
            try{
                new Profile_ViewFamily().execute();

            }catch (Exception e){
                e.printStackTrace();
            }
        }
    }
    private class Profile_ViewFamily extends AsyncTask<Void, Void, Void> {

        @Override
        protected Void doInBackground(Void... voids) {
            try{
                HttpHandler sh = new HttpHandler();
                pid = URLEncoder.encode(pid, "utf-8");
                String url_01 ="https://www.anuragamatrimony.com/json/pages/familydetails.php?uniqID="+pid;
                String  jsonStr = sh.makeServiceCall(url_01);
                Log.d("Create Response", jsonStr.toString());
                JSONObject jsonObj = new JSONObject(jsonStr);
                if (jsonObj != null) {
                    JSONArray view_Profile = jsonObj.getJSONArray("FamilyDetails");
                    for (int i = 0; i < view_Profile.length(); i++) {
                        JSONObject data = view_Profile.getJSONObject(i);

                        if (data.has("familyId")) {
                            if (!data.isNull("familyId")) {
                                familyId = data.getString("familyId");
                            }else{
                                familyId="";
                            }
                        }else{
                            familyId="";
                        }

                        if (data.has("fName")) {
                            if (!data.isNull("fName")) {
                                fName = data.getString("fName");
                            }else{
                                fName="";
                            }
                        }else{
                            fName="";
                        }


                        if (data.has("mName")) {
                            if (!data.isNull("mName")) {
                                mName = data.getString("mName");
                            }else{
                                mName="";
                            }
                        }else{
                            mName="";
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

//            comment by RM (5 july 22) To show correct Count ===>
//            new CreateSearchResult().execute();
//        End
            }
        }
    private class CreateViewCont extends AsyncTask<Void, Void, Void> {
        @Override
        protected void onPreExecute() {
            super.onPreExecute();
            showProgressDialog();
        }

        @Override
        protected Void doInBackground(Void... voids) {
            try {

                pref = ViewContSHow.this.getSharedPreferences("LoginDetails", Context.MODE_PRIVATE);
                editor = pref.edit();
                String UseruniqID = pref.getString("uniq_ID", null);
//                String url_01 = Api.App_URL +"viewcontact.php";
                String url_01 = Api.App_URL+"viewcontact.php?uniqID="+UseruniqID+"&pid="+pid;
                List<NameValuePair> params = new ArrayList<NameValuePair>();
                params.add(new BasicNameValuePair("uniqID", UseruniqID.toString().trim()));
                params.add(new BasicNameValuePair("pid", pid.toString().trim()));
                JSONObject json = jsonParserc.makeHttpRequest( url_01,"POST", params);
                Log.d("Create Response", json.toString());
                if (json != null) {

                    if (json.has("Massage")) {
                        if (!json.isNull("Massage")) {
                            Massageview = json.getString("Massage");
                        }else{
                            Massageview="";
                        }
                    }

                    String addcont = json.getString("Viewcontact");
                    Object jsonResult = new JSONTokener(addcont).nextValue();
                    if (jsonResult instanceof JSONObject) {
                        JSONObject jsonObj5 = new JSONObject(addcont);

                        if (jsonObj5.has("RemCon")) {
                            if (!jsonObj5.isNull("RemCon")) {
                                viewRemCon = jsonObj5.getString("RemCon");
                            }
                        }
                        if (jsonObj5.has("Phone")) {
                            if (!jsonObj5.isNull("Phone")) {
                                viewPhone = jsonObj5.getString("Phone");
                            }
                        }

                        if (jsonObj5.has("Mobile")) {
                            if (!jsonObj5.isNull("Mobile")) {
                                viewMobile = jsonObj5.getString("Mobile");
                            }else{
                                viewMobile="";
                            }
                        }else{
                            viewMobile="";
                        }
                        if (jsonObj5.has("address")) {
                            if (!jsonObj5.isNull("address")) {
                                viewaddress = jsonObj5.getString("address");
                            }
                        }
                        if (jsonObj5.has("emailID")) {
                            if (!jsonObj5.isNull("emailID")) {
                                viewemailID = jsonObj5.getString("emailID");
                            }
                        }

                    } else {
                        JSONArray rel = json.getJSONArray("Viewcontact");
                        for (int i = 0; i < rel.length(); i++) {
                            JSONObject jsonObj5 = rel.getJSONObject(i);


                            if (jsonObj5.has("RemCon")) {
                                if (!jsonObj5.isNull("RemCon")) {
                                    viewRemCon = jsonObj5.getString("RemCon");
                                }
                            }

                            if (jsonObj5.has("Phone")) {
                                if (!jsonObj5.isNull("Phone")) {
                                    viewPhone = jsonObj5.getString("Phone");
                                }
                            }

                            if (jsonObj5.has("Mobile")) {
                                if (!jsonObj5.isNull("Mobile")) {
                                    viewMobile = jsonObj5.getString("Mobile");
                                }else{
                                    viewMobile="";
                                }
                            }else{
                                viewMobile="";
                            }
                            if (jsonObj5.has("address")) {
                                if (!jsonObj5.isNull("address")) {
                                    viewaddress = jsonObj5.getString("address");
                                }
                            }
                            if (jsonObj5.has("emailID")) {
                                if (!jsonObj5.isNull("emailID")) {
                                    viewemailID = jsonObj5.getString("emailID");
                                }
                            }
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
            if (ViewContSHow.this.isDestroyed()) {
                return;
            }
            dismissProgressDialog();
            if (viewMobile != null && !viewMobile.isEmpty()) {
                txtlinerlaayout.setVisibility(txtlinerlaayout.VISIBLE);
                String sage ="If contact not viewed already,one contact will be reduced from "+
                        "your allotted "+"<b>" + " (" +totalContact+")."+"</b>"+"<br> contact!!. Available Contacts"+"<b>" + " (" +viewRemCon+")"+".</b> ";
                txttotalcontac.setText(Html.fromHtml(sage));
                txtnameview.setText(name);
                txtnamefather.setText(fName);
                txtnamemother.setText(mName);
                txtPhoneNoview.setText(viewPhone);
                txtMobileNoview.setText(viewMobile);
                txtEmailview.setText(viewemailID);
                txtAddressview.setText(viewaddress);

                if(fire_baseid != null && !fire_baseid.isEmpty()){
                    new Get_firbase().execute();
                }else{

                }

            } else if(Massageview != null && !Massageview.isEmpty()) {
                final BottomSheetDialog dialog = new BottomSheetDialog(ViewContSHow.this);
                dialog.setContentView(R.layout.bottomdialogbox);
                dialog.setCancelable(true);
                TextView txt_messges = (TextView) dialog.findViewById(R.id.txt_messges);
                txt_messges.setText(Massageview);
                CardView crdSubmit =(CardView)dialog.findViewById(R.id.declineButton);
                crdSubmit.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public void onClick(View view) {
                        dialog.dismiss();
                    }
                });
                dialog.show();

            }else {
                final BottomSheetDialog dialog = new BottomSheetDialog(ViewContSHow.this);
                dialog.setContentView(R.layout.bottomdialogbox);
                dialog.setCancelable(true);
                TextView txt_messges = (TextView) dialog.findViewById(R.id.txt_messges);
                txt_messges.setText(Massageview);
                CardView crdSubmit =(CardView)dialog.findViewById(R.id.declineButton);
                crdSubmit.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public void onClick(View view) {
                        dialog.dismiss();
                    }
                });
                dialog.show();

            }
        }
    }

    private class Get_firbase extends AsyncTask<Void, Void, Void> {


        @Override
        protected Void doInBackground(Void... voids) {

            try{
                SharedPreferences pref = ViewContSHow.this.getSharedPreferences("LoginDetails", Context.MODE_PRIVATE);
                SharedPreferences.Editor editor = pref.edit();
                String uniqID = pref.getString("uniq_ID", null);
                String mess ="Your%20View%20Contact%20by%20Profile%20Id%20("+uniqID+")";
                HttpHandler sh = new HttpHandler();
                String urls ="https://www.anuragamatrimony.com/json/notification/index.php?regId="+fire_baseid+"&title=View%20Contact&message="+mess+"&push_type=individual";
                String jsonStr = sh.makeServiceCall(urls);
                Log.d("Create Response", jsonStr.toString());

            }catch (Exception e){
                e.printStackTrace();
                finish();
            }
            return null;
        }
    }

    private class CreateViewinfo extends AsyncTask<Void, Void, Void> {
        @Override
        protected void onPreExecute() {
            super.onPreExecute();
            showProgressDialog();
        }

        @Override
        protected Void doInBackground(Void... voids) {
            try {
                pref = ViewContSHow.this.getSharedPreferences("LoginDetails", Context.MODE_PRIVATE);
                editor = pref.edit();
                String UseruniqID = pref.getString("uniq_ID", null);
                String url_01 = Api.App_URL +"userreq.php";
                List<NameValuePair> params = new ArrayList<NameValuePair>();
                params.add(new BasicNameValuePair("uniqID", UseruniqID.toString().trim()));
                params.add(new BasicNameValuePair("reqID", pid.toString().trim()));
//                Added by VN 20-june invalid contact complaint show reason
                params.add(new BasicNameValuePair("adm_remark",txt_reason.getText().toString()));
//                ends..
                JSONObject json = jsonParserc.makeHttpRequest( url_01,"POST", params);
                Log.d("Create Response", json.toString());
                if (json != null) {
                    if (json.has("message")) {
                        if (!json.isNull("message")) {
                            messageinfo = json.getString("message");
                        }else{
                            messageinfo="";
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
            if (ViewContSHow.this.isDestroyed()) {
                return;
            }
            dismissProgressDialog();
            if(messageinfo.equals("Success")) {
                final BottomSheetDialog dialog = new BottomSheetDialog(ViewContSHow.this);
                dialog.setContentView(R.layout.bottomdialogbox);
                dialog.setCancelable(true);
                TextView txt_messges = (TextView) dialog.findViewById(R.id.txt_messges);
                txt_messges.setText("Your request recieved successfully. We will get back to you once we get verify your request. ");
                CardView crdSubmit =(CardView)dialog.findViewById(R.id.declineButton);
                crdSubmit.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public void onClick(View view) {
                        dialog.dismiss();
                    }
                });
                dialog.show();

            }else {
                final BottomSheetDialog dialog = new BottomSheetDialog(ViewContSHow.this);
                dialog.setContentView(R.layout.bottomdialogbox);
                dialog.setCancelable(true);
                TextView txt_messges = (TextView) dialog.findViewById(R.id.txt_messges);
                txt_messges.setText(messageinfo);
                CardView crdSubmit =(CardView)dialog.findViewById(R.id.declineButton);
                crdSubmit.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public void onClick(View view) {
                        dialog.dismiss();
                    }
                });
                dialog.show();

            }
        }
    }
//    private class Profile_ViewUser extends AsyncTask<Void, Void, Void> {
//
//        @Override
//        protected Void doInBackground(Void... voids) {
//            try{
//                SharedPreferences pref = ViewContSHow.this.getSharedPreferences("LoginDetails", Context.MODE_PRIVATE);
//                SharedPreferences.Editor editor = pref.edit();
//                String uniqIDuserd = pref.getString("uniq_ID", null);
//                HttpHandler sh = new HttpHandler();
//                String url_01 ="https://www.anuragamatrimony.com/json/pages/profile.php?uniqID="+uniqIDuserd;
//                String  jsonStr = sh.makeServiceCall(url_01);
//                Log.d("Create Response", jsonStr.toString());
//                JSONObject jsonObj = new JSONObject(jsonStr);
//                if (jsonObj != null) {
//                    JSONArray view_Profile = jsonObj.getJSONArray("Details");
//                    for (int i = 0; i < view_Profile.length(); i++) {
//                        JSONObject data = view_Profile.getJSONObject(i);
//
//                        if (data.has("userdataID")) {
//                            if (!data.isNull("userdataID")) {
//                                userdataIDuser = data.getString("userdataID");
//                            }else{
//                                userdataIDuser="";
//                            }
//                        }else{
//                            userdataIDuser="";
//                        }
//                        if (data.has("totalContact")) {
//                            if (!data.isNull("totalContact")) {
//                                totalContact = data.getString("totalContact");
//                            }else{
//                                totalContact="";
//                            }
//                        }else{
//                            totalContact="";
//                        }
//
//
//                    }
//                }
//            }catch (Exception e){
//                e.printStackTrace();
//            }
//            return null;
//        }
//        @SuppressLint("NewApi")
//        protected void onPostExecute(Void aVoid) {
//            super.onPostExecute(aVoid);
//            new CreateSearchResult().execute();
//        }
//    }
    private class CreateSearchResult extends AsyncTask<Void, Void, Void> {

        @Override
        protected Void doInBackground(Void... voids) {
            try{
                v_proid.clear();

                pref = ViewContSHow.this.getSharedPreferences("LoginDetails", Context.MODE_PRIVATE);
                editor = pref.edit();
                String uniqIDs = pref.getString("uniq_ID", null);

                String url_01 ="https://www.anuragamatrimony.com/json/pages/viewcontactlist.php";
                List<NameValuePair> params = new ArrayList<NameValuePair>();
                params.add(new BasicNameValuePair("uniqID", uniqIDs.toString().trim()));
                params.add(new BasicNameValuePair("page", uSpage.toString().trim()));
                JSONObject json = jsonParserc.makeHttpRequest( url_01,"POST", params);
                Log.d("Create Response", json.toString());
                if (json != null) {
                    String addcont =json.getString("Reccontactview");
                    Object jsonResult = new JSONTokener(addcont).nextValue();
                    if(jsonResult instanceof JSONObject){
                        JSONObject jsonObj5 = new JSONObject(addcont);

                        String useruniqID = "";
                        if (jsonObj5.has("proid")) {
                            if (!jsonObj5.isNull("proid")) {
                                useruniqID = jsonObj5.getString("proid");
                            }
                        }
                        v_proid.add(useruniqID);

                    }else {
                        JSONArray rel = json.getJSONArray("Reccontactview");
                        for (int i = 0; i < rel.length(); i++) {
                            JSONObject jsonObj5 = rel.getJSONObject(i);

                            String useruniqID = "";
                            if (jsonObj5.has("proid")) {
                                if (!jsonObj5.isNull("proid")) {
                                    useruniqID = jsonObj5.getString("proid");
                                }
                            }
                            v_proid.add(useruniqID);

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
            if (ViewContSHow.this.isDestroyed()) {
                return;
            }
            dismissProgressDialog();
            if(v_proid != null && !v_proid.isEmpty()){
               int vies1 = v_proid.size();
               int vies2 = Integer.parseInt(totalContact);
               viewRemCon = String.valueOf(vies2 - vies1);
                String sage ="If contact not viewed already,one contact will be reduced from "+
                        "your allotted "+"<b>" + " (" +totalContact+")."+"</b>"+"<br> contact!!. Available Contacts"+"<b>" + " (" +viewRemCon+")"+".</b> ";
                txttotalcontac.setText(Html.fromHtml(sage));
            }else{
                int vies1 = v_proid.size();
                int vies2 = Integer.parseInt(totalContact);
                viewRemCon = String.valueOf(vies2 - vies1);
                String sage ="If contact not viewed already,one contact will be reduced from "+
                        "your allotted "+"<b>" + " (" +totalContact+")."+"</b>"+"<br> contact!!. Available Contacts"+"<b>" + " (" +viewRemCon+")"+".</b> ";
                txttotalcontac.setText(Html.fromHtml(sage));
            }

        }
    }
}