package com.jashnasolutions.anuragamatrimony.LoginPackage;

import android.annotation.SuppressLint;
import android.app.Dialog;
import android.app.ProgressDialog;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.graphics.Typeface;
import android.os.AsyncTask;
import android.os.Build;
import android.os.Bundle;
import androidx.annotation.RequiresApi;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.google.android.material.snackbar.Snackbar;
import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;
import android.util.Log;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.ArrayAdapter;
import android.widget.AutoCompleteTextView;
import android.widget.EditText;
import android.widget.RadioButton;
import android.widget.RadioGroup;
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
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.StringTokenizer;

import ir.mirrajabi.searchdialog.SimpleSearchDialogCompat;
import ir.mirrajabi.searchdialog.core.BaseSearchDialogCompat;
import ir.mirrajabi.searchdialog.core.SearchResultListener;

import static android.content.ContentValues.TAG;

public class AstrologicalDetails06 extends AppCompatActivity {

    private TextView button_Astrological,txtskip;
    private EditText AOTexDD,autoTexMM,autoTextYear,txtstar,txtmoonrashi,txtpaada,txtPlaceOfBirth;
    private RadioGroup radioGroup;
    private AutoCompleteTextView txtGotra;

    private String userdataID,uniqID,emailID,name,age,sex,mstatus,child,childLiving,employedin,height,heightNo,wt;
    private String bodytype,complexion,specialcase,bloodgroup,qualification,qdetail,occupation,occudetail,income;
    private String mtongue,pincode,subcaste,gotra,star,rasi,horoscope,manglik,state1,city,address,mobile,aboutme;
    private String postedby,photo,dob,f2,f3,photo1,photo2,Citizenship,Country,foodpref,incomeno,empid,birthplace,birthtime;
    private String gan,nadi,nri,smoke,drink="No",paada,other_mtongue,birthbaldasa,hobby,otherhobby,interests,otherinterest,lastlogin;
    private String sub_Caste,sub_Sect,membertype,dop,message,rstatus,phone,starString;
    private Snackbar snackbar;
    private ProgressDialog pDialog;
    SharedPreferences pref;
    SharedPreferences.Editor editor;
    JSONParser jsonParserc = new JSONParser();

    private ArrayList<String> gotraid= new ArrayList<String>();
    private ArrayList<String> gotragotra_name= new ArrayList<String>();
    private ArrayList<String> arr_starid= new ArrayList<String>();
    private ArrayList<String> arr_starname= new ArrayList<String>();
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        requestWindowFeature(Window.FEATURE_NO_TITLE);
        setContentView(R.layout.activity_astrological_details05);

        pref = AstrologicalDetails06.this.getSharedPreferences("LoginDetails", Context.MODE_PRIVATE);
        editor = pref.edit();
        uniqID = pref.getString("uniq_ID", null);
        if(uniqID != null && !uniqID.isEmpty()){
            new Get_subCitizin().execute();
            new Profile_View().execute();
        }else{
            onBackPressed();
        }

        button_Astrological =(TextView)findViewById(R.id.button_Astrological);
        AOTexDD =(EditText)findViewById(R.id.AOTexDD);
        autoTexMM =(EditText)findViewById(R.id.autoTexMM);
        autoTextYear =(EditText)findViewById(R.id.autoTextYear);
        txtstar  =(EditText)findViewById(R.id.txtstar);
        txtmoonrashi  =(EditText)findViewById(R.id.txtmoonrashi);
        txtpaada  =(EditText)findViewById(R.id.txtpaada);
        txtPlaceOfBirth =(EditText)findViewById(R.id.txtPlaceOfBirth);
        txtGotra =(AutoCompleteTextView)findViewById(R.id.txtGotra);
        radioGroup =(RadioGroup)findViewById(R.id.radioGroup);

//        txtskip = (TextView) findViewById(R.id.txtskip);
//        txtskip.setOnClickListener(new View.OnClickListener() {
//            @Override
//            public void onClick(View v) {
//                Intent intent = new Intent(getApplicationContext(), FamilyDetails07.class);
//                startActivity(intent);
//                finish();
//            }
//        });



        AOTexDD.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                SimpleSearchDialogCompat dialog = new SimpleSearchDialogCompat(AstrologicalDetails06.this, getResources().getString(R.string.hint_hours),
                        "Please enter ..", null, createHH(),
                        new SearchResultListener<SampleModel>() {
                            @Override
                            public void onSelected(BaseSearchDialogCompat dialog,
                                                   SampleModel item, int position) {
                                AOTexDD.setText(item.getTitle());
                                dialog.dismiss();
                            }
                        });
                dialog.show();
                dialog.getSearchBox().setTypeface(Typeface.SERIF);
            }
        });

        autoTexMM.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                SimpleSearchDialogCompat dialog = new SimpleSearchDialogCompat(AstrologicalDetails06.this, getResources().getString(R.string.hint_minute),
                        "Please enter ..", null, createMM(),
                        new SearchResultListener<SampleModel>() {
                            @Override
                            public void onSelected(BaseSearchDialogCompat dialog,
                                                   SampleModel item, int position) {
                                autoTexMM.setText(item.getTitle());
                                dialog.dismiss();
                            }
                        });
                dialog.show();
                dialog.getSearchBox().setTypeface(Typeface.SERIF);
            }
        });
        autoTextYear.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                SimpleSearchDialogCompat dialog = new SimpleSearchDialogCompat(AstrologicalDetails06.this, getResources().getString(R.string.hint_AMPM),
                        "Please enter ..", null, createPNAN(),
                        new SearchResultListener<SampleModel>() {
                            @Override
                            public void onSelected(BaseSearchDialogCompat dialog,
                                                   SampleModel item, int position) {
                                autoTextYear.setText(item.getTitle());
                                dialog.dismiss();
                            }
                        });
                dialog.show();
                dialog.getSearchBox().setTypeface(Typeface.SERIF);
            }
        });

        txtstar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                SimpleSearchDialogCompat dialog = new SimpleSearchDialogCompat(AstrologicalDetails06.this, getResources().getString(R.string.hint_Star),
                        "Please enter ..", null, createStar(),
                        new SearchResultListener<SampleModel>() {
                            @Override
                            public void onSelected(BaseSearchDialogCompat dialog,
                                                   SampleModel item, int position) {
                                txtstar.setText(item.getTitle());
                                dialog.dismiss();
                            }
                        });
                dialog.show();
                dialog.getSearchBox().setTypeface(Typeface.SERIF);
            }
        });


        txtmoonrashi.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                SimpleSearchDialogCompat dialog = new SimpleSearchDialogCompat(AstrologicalDetails06.this, getResources().getString(R.string.hint_Rashi1),
                        "Please enter ..", null, createMoon(),
                        new SearchResultListener<SampleModel>() {
                            @Override
                            public void onSelected(BaseSearchDialogCompat dialog,
                                                   SampleModel item, int position) {
                                starString = item.getTitle();
                                if(starString != null && !starString.isEmpty()){
                                    new AstrologicalDetails06.Get_Statar1().execute();
                                }else{

                                }
                                txtmoonrashi.setText(item.getTitle());
                                dialog.dismiss();
                            }
                        });
                dialog.show();
                dialog.getSearchBox().setTypeface(Typeface.SERIF);
            }
        });
//        txtGotra.setOnClickListener(new View.OnClickListener() {
//            @Override
//            public void onClick(View v) {
//                SimpleSearchDialogCompat dialog = new SimpleSearchDialogCompat(AstrologicalDetails06.this, getResources().getString(R.string.hint_Gotra),
//                        "Please enter ..", null, createMoon1(),
//                        new SearchResultListener<SampleModel>() {
//                            @Override
//                            public void onSelected(BaseSearchDialogCompat dialog,
//                                                   SampleModel item, int position) {
//                                txtGotra.setText(item.getTitle());
//                                dialog.dismiss();
//                            }
//                        });
//                dialog.show();
//                dialog.getSearchBox().setTypeface(Typeface.SERIF);
//            }
//        });
        ArrayAdapter<String> adapter = new ArrayAdapter<String>
                (this, android.R.layout.select_dialog_item, gotragotra_name);
        txtGotra.setThreshold(1);
        txtGotra.setAdapter(adapter);


        txtpaada.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                SimpleSearchDialogCompat dialog = new SimpleSearchDialogCompat(AstrologicalDetails06.this, getResources().getString(R.string.hint_Paada),
                        "Please enter ..", null, createPaada(),
                        new SearchResultListener<SampleModel>() {
                            @Override
                            public void onSelected(BaseSearchDialogCompat dialog,
                                                   SampleModel item, int position) {
                                txtpaada.setText(item.getTitle());
                                dialog.dismiss();
                            }
                        });
                dialog.show();
                dialog.getSearchBox().setTypeface(Typeface.SERIF);
            }
        });

//        radioGroup.setOnCheckedChangeListener(new RadioGroup.OnCheckedChangeListener() {
//            public void onCheckedChanged(RadioGroup group, int checkedId) {
//                switch (checkedId) {
//                    case R.id.radioButton1:
//                        RadioButton r_normal1 = (RadioButton) findViewById(R.id.radioButton1);
//                        horoscope = r_normal1.getText().toString().trim();
//                        break;
//                    case R.id.radioButton2:
//                        RadioButton r_ph = (RadioButton) findViewById(R.id.radioButton2);
//                        horoscope = r_ph.getText().toString().trim();
//                        break;
//                    case R.id.radioButton3:
//                        RadioButton r_ph1 = (RadioButton) findViewById(R.id.radioButton3);
//                        horoscope = r_ph1.getText().toString().trim();
//                        break;
//                }
//            }
//        });
        radioGroup.setOnCheckedChangeListener(new RadioGroup.OnCheckedChangeListener() {
            public void onCheckedChanged(RadioGroup group, int checkedId) {
                if (checkedId == R.id.radioButton1) {
                    RadioButton r_normal1 = (RadioButton) findViewById(R.id.radioButton1);
                    horoscope = r_normal1.getText().toString().trim();
                } else if (checkedId == R.id.radioButton2) {
                    RadioButton r_ph = (RadioButton) findViewById(R.id.radioButton2);
                    horoscope = r_ph.getText().toString().trim();
                }else if (checkedId == R.id.radioButton3) {
                    RadioButton r_ph1 = (RadioButton) findViewById(R.id.radioButton3);
                    horoscope = r_ph1.getText().toString().trim();
                }
            }
        });

        button_Astrological.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                String hh = AOTexDD.getText().toString().trim();
                String mm = autoTexMM.getText().toString().trim();
                String ap = autoTextYear.getText().toString().trim();
                star = txtstar.getText().toString().trim();
                rasi = txtmoonrashi.getText().toString().trim();
                paada = txtpaada.getText().toString().trim();
                birthplace = txtPlaceOfBirth.getText().toString().trim();
                gotra = txtGotra.getText().toString().trim();

                if(hh != null && !hh.isEmpty()){
                    if(mm != null && !mm.isEmpty()){
                        if(ap != null && !ap.isEmpty()){
                            if(birthplace != null && !birthplace.isEmpty()){
                                if(gotra != null && !gotra.isEmpty()){
                                    if(star != null && !star.isEmpty()){
                                        if(rasi != null && !rasi.isEmpty()){
                                            birthtime =hh+":"+mm+" "+ap;
                                            Log.e( "birthtime: ", birthtime);
                                            new CreateUpdateProfile().execute();
                                        }else{snackbar = Snackbar.make(v, "Plese select Rashi / Moon sign..!", Snackbar.LENGTH_LONG);
                                            snackbar.show();}
                                    }else{snackbar = Snackbar.make(v, "Plese select Star..!", Snackbar.LENGTH_LONG);
                                        snackbar.show();}
                                }else{snackbar = Snackbar.make(v, "Plese enter Gotra(m)..!", Snackbar.LENGTH_LONG);
                                    snackbar.show();}
                            }else{snackbar = Snackbar.make(v, "Plese enter Place of Birth..!", Snackbar.LENGTH_LONG);
                                snackbar.show();}
                        }else{snackbar = Snackbar.make(v, "Plese Select AM/PM..!", Snackbar.LENGTH_LONG);
                            snackbar.show();}
                    }else{snackbar = Snackbar.make(v, "Plese Select minute..!", Snackbar.LENGTH_LONG);
                        snackbar.show();}
                }else{snackbar = Snackbar.make(v, "Plese Select Hours..!", Snackbar.LENGTH_LONG);
                    snackbar.show();}
        }
    });

 }

private class CreateUpdateProfile extends AsyncTask<Void, Void, Void> {
    @Override
    protected void onPreExecute() {
        super.onPreExecute();
        showProgressDialog();
    }
    @Override
    protected Void doInBackground(Void... voids) {
        try{
            Log.e( "Inupdate: ",birthplace+","+birthtime );
            String url_01 = Api.App_URL+ ApiClass.url_update;
            List<NameValuePair> params = new ArrayList<NameValuePair>();
            params.add(new BasicNameValuePair("uniqID", uniqID.toString().trim()));
            params.add(new BasicNameValuePair("emailID", emailID.toString().trim()));
            params.add(new BasicNameValuePair("name", name.toString().trim()));
            params.add(new BasicNameValuePair("age", age.toString().trim()));
            params.add(new BasicNameValuePair("sex", sex.toString().trim()));
            params.add(new BasicNameValuePair("mstatus", mstatus.toString().trim()));
            params.add(new BasicNameValuePair("child", child.toString().trim()));
            params.add(new BasicNameValuePair("childLiving", childLiving.toString().trim()));
            params.add(new BasicNameValuePair("religion", sub_Caste.toString().trim()));
            params.add(new BasicNameValuePair("employedin", employedin.toString().trim()));
            params.add(new BasicNameValuePair("height", height.toString().trim()));
            params.add(new BasicNameValuePair("heightNo", heightNo.toString().trim()));
            params.add(new BasicNameValuePair("wt", wt.toString().trim()));
            params.add(new BasicNameValuePair("bodytype", bodytype.toString().trim()));
            params.add(new BasicNameValuePair("complexion", complexion.toString().trim()));
            params.add(new BasicNameValuePair("specialcase", specialcase.toString().trim()));
            params.add(new BasicNameValuePair("bloodgroup", bloodgroup.toString().trim()));
            params.add(new BasicNameValuePair("qualification", qualification.toString().trim()));
            params.add(new BasicNameValuePair("qdetail", qdetail.toString().trim()));
            params.add(new BasicNameValuePair("occupation", occupation.toString().trim()));
            params.add(new BasicNameValuePair("occudetail", occudetail.toString().trim()));
            params.add(new BasicNameValuePair("income", income.toString().trim()));
            params.add(new BasicNameValuePair("phone", phone.toString().trim()));
            params.add(new BasicNameValuePair("mtongue", mtongue.toString().trim()));
            params.add(new BasicNameValuePair("caste", sub_Sect.toString().trim()));
            params.add(new BasicNameValuePair("pincode", pincode.toString().trim()));
            params.add(new BasicNameValuePair("subcaste", subcaste.toString().trim()));
            params.add(new BasicNameValuePair("gotra", gotra.toString().trim()));
            params.add(new BasicNameValuePair("star", star.toString().trim()));
            params.add(new BasicNameValuePair("rasi", rasi.toString().trim()));
            params.add(new BasicNameValuePair("horoscope", horoscope.toString().trim()));
            params.add(new BasicNameValuePair("manglik", manglik.toString().trim()));
            params.add(new BasicNameValuePair("state1", state1.toString().trim()));
            params.add(new BasicNameValuePair("city", city.toString().trim()));
            params.add(new BasicNameValuePair("address", address.toString().trim()));
            params.add(new BasicNameValuePair("mobile", mobile.toString().trim()));
            params.add(new BasicNameValuePair("aboutme", aboutme.toString().trim()));
            params.add(new BasicNameValuePair("postedby", postedby.toString().trim()));
            params.add(new BasicNameValuePair("dob", dob.toString().trim()));
            params.add(new BasicNameValuePair("Citizenship", Citizenship.toString().trim()));
            params.add(new BasicNameValuePair("Country", Country.toString().trim()));
            params.add(new BasicNameValuePair("foodpref", foodpref.toString().trim()));
            params.add(new BasicNameValuePair("incomeno", incomeno.toString().trim()));
            params.add(new BasicNameValuePair("empid", empid.toString().trim()));
            params.add(new BasicNameValuePair("birthplace", birthplace.toString().trim()));
            params.add(new BasicNameValuePair("birthtime", birthtime.toString().trim()));
            params.add(new BasicNameValuePair("gan", gan.toString().trim()));
            params.add(new BasicNameValuePair("nadi", nadi.toString().trim()));
            params.add(new BasicNameValuePair("nri", nri.toString().trim()));
            params.add(new BasicNameValuePair("smoke", smoke.toString().trim()));
            params.add(new BasicNameValuePair("drink", drink.toString().trim()));
            params.add(new BasicNameValuePair("paada", paada.toString().trim()));
            params.add(new BasicNameValuePair("other_mtongue", other_mtongue.toString().trim()));
            params.add(new BasicNameValuePair("birthbaldasa", birthbaldasa.toString().trim()));
            params.add(new BasicNameValuePair("hobby", hobby.toString().trim()));
            params.add(new BasicNameValuePair("otherhobby", otherhobby.toString().trim()));
            params.add(new BasicNameValuePair("interests", interests.toString().trim()));
            params.add(new BasicNameValuePair("otherinterest", otherinterest.toString().trim()));
            params.add(new BasicNameValuePair("rstatus", rstatus.toString().trim()));
            JSONObject json = jsonParserc.makeHttpRequest( url_01,"POST", params);
            Log.d("Create Response", json.toString());
            if (json != null) {
                if (json.has("message")) {
                    if (!json.isNull("message")) {
                        message = json.getString("message");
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
        if (AstrologicalDetails06.this.isDestroyed()) {
            return;
        }
        dismissProgressDialog();
        if(message != null && !message.isEmpty()){
            final BottomSheetDialog dialog = new BottomSheetDialog(AstrologicalDetails06.this);
            dialog.setContentView(R.layout.bottomdialogbox);
            dialog.setCancelable(true);
            TextView txt_messges = (TextView) dialog.findViewById(R.id.txt_messges);
            txt_messges.setText(getResources().getString(R.string.hint_persnalUpdate4));
            CardView crdSubmit =(CardView)dialog.findViewById(R.id.declineButton);
            crdSubmit.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View view) {
                    dialog.dismiss();
                    Intent intent1 = new Intent(AstrologicalDetails06.this, FamilyDetails07.class);
                    startActivity(intent1);
                    finish();
                }
            });
            dialog.show();
        }else{
        }
    }
}
    private ArrayList<SampleModel> createPaada() {
        ArrayList<SampleModel> items = new ArrayList<>();
        String[] number;
        number = getResources().getStringArray(R.array.sp_paaada);
        for (int i = 0; i < number.length; i++) {
            items.add(new SampleModel(number[i]));
        }
        return items;
    }
    private ArrayList<SampleModel> createMoon() {
        ArrayList<SampleModel> items = new ArrayList<>();
//        String[] number;
//        number = getResources().getStringArray(R.array.sp_moons);
        for (int i = 0; i < arr_starname.size(); i++) {
            items.add(new SampleModel(arr_starname.get(i)));
        }
        return items;
    }
    private ArrayList<SampleModel> createStar() {
        ArrayList<SampleModel> items = new ArrayList<>();
//        String[] number;
//        number = getResources().getStringArray(R.array.sp_star);
        for (int i = 0; i < arr_starid.size(); i++) {
            items.add(new SampleModel(arr_starid.get(i)));
        }
        return items;
    }
    private ArrayList<SampleModel> createMoon1() {
        ArrayList<SampleModel> items = new ArrayList<>();
        String[] number;
//        number = getResources().getStringArray(R.array.sp_moons);
        for (int i = 0; i < gotragotra_name.size(); i++) {
            items.add(new SampleModel(gotragotra_name.get(i)));
        }
        return items;
    }

    private ArrayList<SampleModel> createPNAN() {
        ArrayList<SampleModel> items = new ArrayList<>();
        String[] number;
        number = getResources().getStringArray(R.array.sp_AMPM);
        for (int i = 0; i < number.length; i++) {
            items.add(new SampleModel(number[i]));
        }
        return items;
    }
    private ArrayList<SampleModel> createMM() {
        ArrayList<SampleModel> items = new ArrayList<>();
        String[] number;
        number = getResources().getStringArray(R.array.sp_MM);
        for (int i = 0; i < number.length; i++) {
            items.add(new SampleModel(number[i]));
        }
        return items;
    }
    private ArrayList<SampleModel> createHH() {
        ArrayList<SampleModel> items = new ArrayList<>();
        String[] number;
        number = getResources().getStringArray(R.array.sp_HH);
        for (int i = 0; i < number.length; i++) {
            items.add(new SampleModel(number[i]));
        }
        return items;
    }
    private void showProgressDialog() {
        if (pDialog == null) {
            pDialog = new ProgressDialog(AstrologicalDetails06.this);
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
                        if (data.has("religion")) {
                            if (!data.isNull("religion")) {
                                sub_Caste = data.getString("religion");
                            }else{
                                sub_Caste="";
                            }
                        }else{
                            sub_Caste="";
                        }
                        if (data.has("mstatus")) {
                            if (!data.isNull("mstatus")) {
                                mstatus = data.getString("mstatus");
                            }else{
                                mstatus="";
                            }
                        }else{
                            mstatus="";
                        }
                        if (data.has("child")) {
                            if (!data.isNull("child")) {
                                child = data.getString("child");
                            }else{
                                child="";
                            }
                        }else{
                            child="";
                        }
                        if (data.has("childLiving")) {
                            if (!data.isNull("childLiving")) {
                                childLiving = data.getString("childLiving");
                            }else{
                                childLiving="";
                            }
                        }else{
                            childLiving="";
                        }
                        if (data.has("employedin")) {
                            if (!data.isNull("employedin")) {
                                employedin = data.getString("employedin");
                            }else{
                                employedin="";
                            }
                        }else{
                            employedin="";
                        }
                        if (data.has("height")) {
                            if (!data.isNull("height")) {
                                height = data.getString("height");
                            }else{
                                height="";
                            }
                        }else{
                            height="";
                        }
                        if (data.has("heightNo")) {
                            if (!data.isNull("heightNo")) {
                                heightNo = data.getString("heightNo");
                                if(heightNo.equals("0")){
                                    heightNo="";
                                }
                            }else{
                                heightNo="";
                            }
                        }else{
                            heightNo="";
                        }
                        if (data.has("wt")) {
                            if (!data.isNull("wt")) {
                                wt = data.getString("wt");
                            }else{
                                wt="";
                            }
                        }else{
                            wt="";
                        }
                        if (data.has("bodytype")) {
                            if (!data.isNull("bodytype")) {
                                bodytype = data.getString("bodytype");
                            }else{
                                bodytype="";
                            }
                        }else{
                            bodytype="";
                        }
                        if (data.has("complexion")) {
                            if (!data.isNull("complexion")) {
                                complexion = data.getString("complexion");
                            }else{
                                complexion="";
                            }
                        }else{
                            complexion="";
                        }
                        if (data.has("specialcase")) {
                            if (!data.isNull("specialcase")) {
                                specialcase = data.getString("specialcase");
                            }else{
                                specialcase="";
                            }
                        }else{
                            specialcase="";
                        }
                        if (data.has("bloodgroup")) {
                            if (!data.isNull("bloodgroup")) {
                                bloodgroup = data.getString("bloodgroup");
                            }else{
                                bloodgroup="";
                            }
                        }else{
                            bloodgroup="";
                        }
                        if (data.has("qualification")) {
                            if (!data.isNull("qualification")) {
                                qualification = data.getString("qualification");
                            }else{
                                qualification="";
                            }
                        }else{
                            qualification="";
                        }
                        if (data.has("qdetail")) {
                            if (!data.isNull("qdetail")) {
                                qdetail = data.getString("qdetail");
                            }else{
                                qdetail="";
                            }
                        }else{
                            qdetail="";
                        }
                        if (data.has("occupation")) {
                            if (!data.isNull("occupation")) {
                                occupation = data.getString("occupation");
                            }else{
                                occupation="";
                            }
                        }else{
                            occupation="";
                        }
                        if (data.has("occudetail")) {
                            if (!data.isNull("occudetail")) {
                                occudetail = data.getString("occudetail");
                            }else{
                                occudetail="";
                            }
                        }else{
                            occudetail="";
                        }
                        if (data.has("income")) {
                            if (!data.isNull("income")) {
                                income = data.getString("income");
                            }else{
                                income="";
                            }
                        }else{
                            income="";
                        }
                        if (data.has("mtongue")) {
                            if (!data.isNull("mtongue")) {
                                mtongue = data.getString("mtongue");
                            }else{
                                mtongue="Hindi";
                            }
                        }else{
                            mtongue="Hindi";
                        }
                        if (data.has("caste")) {
                            if (!data.isNull("caste")) {
                                sub_Sect = data.getString("caste");
                            }else{
                                sub_Sect="";
                            }
                        }else{
                            sub_Sect="";
                        }
                        if (data.has("pincode")) {
                            if (!data.isNull("pincode")) {
                                pincode = data.getString("pincode");
                                if(pincode.equals("0")){
                                    pincode="";
                                }
                            }else{
                                pincode="";
                            }
                        }else{
                            pincode="";
                        }
                        if (data.has("subcaste")) {
                            if (!data.isNull("subcaste")) {
                                subcaste = data.getString("subcaste");
                            }else{
                                subcaste="";
                            }
                        }else{
                            subcaste="";
                        }
                        if (data.has("gotra")) {
                            if (!data.isNull("gotra")) {
                                gotra = data.getString("gotra");
                            }else{
                                gotra="";
                            }
                        }else{
                            gotra="";
                        }
                        if (data.has("star")) {
                            if (!data.isNull("star")) {
                                star = data.getString("star");
                            }else{
                                star="";
                            }
                        }else{
                            star="";
                        }
                        if (data.has("rasi")) {
                            if (!data.isNull("rasi")) {
                                rasi = data.getString("rasi");
                            }else{
                                rasi="";
                            }
                        }else{
                            rasi="";
                        }
                        if (data.has("horoscope")) {
                            if (!data.isNull("horoscope")) {
                                horoscope = data.getString("horoscope");
                            }else{
                                horoscope="";
                            }
                        }else{
                            horoscope="";
                        }
                        if (data.has("manglik")) {
                            if (!data.isNull("manglik")) {
                                manglik = data.getString("manglik");
                            }else{
                                manglik="";
                            }
                        }else{
                            manglik="";
                        }
                        if (data.has("state1")) {
                            if (!data.isNull("state1")) {
                                state1 = data.getString("state1");
                            }else{
                                state1="";
                            }
                        }else{
                            state1="";
                        }
                        if (data.has("city")) {
                            if (!data.isNull("city")) {
                                city = data.getString("city");
                            }else{
                                city="";
                            }
                        }else{
                            city="";
                        }
                        if (data.has("address")) {
                            if (!data.isNull("address")) {
                                address = data.getString("address");
                            }else{
                                address="";
                            }
                        }else{
                            address="";
                        }
                        if (data.has("mobile")) {
                            if (!data.isNull("mobile")) {
                                mobile = data.getString("mobile");
                            }else{
                                mobile="";
                            }
                        }else{
                            mobile="";
                        }
                        if (data.has("aboutme")) {
                            if (!data.isNull("aboutme")) {
                                aboutme = data.getString("aboutme");
                            }else{
                                aboutme="";
                            }
                        }else{
                            aboutme="";
                        }
                        if (data.has("Country")) {
                            if (!data.isNull("Country")) {
                                Country = data.getString("Country");
                            }else{
                                Country="";
                            }
                        }else{
                            Country="";
                        }
                        if (data.has("Citizenship")) {
                            if (!data.isNull("Citizenship")) {
                                Citizenship = data.getString("Citizenship");
                            }else{
                                Citizenship="";
                            }
                        }else{
                            Citizenship="";
                        }
                        if (data.has("postedby")) {
                            if (!data.isNull("postedby")) {
                                postedby = data.getString("postedby");
                            }else{
                                postedby="";
                            }
                        }else{
                            postedby="";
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
                        if (data.has("phone")) {
                            if (!data.isNull("phone")) {
                                phone = data.getString("phone");
                            }else{
                                phone="";
                            }
                        }else{
                            phone="";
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
                        if (data.has("dob")) {
                            if (!data.isNull("dob")) {
                                dob = data.getString("dob");
                            }else{
                                dob="";
                            }
                        }else{
                            dob="";
                        }
                        if (data.has("f2")) {
                            if (!data.isNull("f2")) {
                                f2 = data.getString("f2");
                                if(f2.equals("0")){
                                    f2="";
                                }
                            }else{
                                f2="";
                            }
                        }else{
                            f2="";
                        }
                        if (data.has("f3")) {
                            if (!data.isNull("f3")) {
                                f3 = data.getString("f3");
                            }else{
                                f3="";
                            }
                        }else{
                            f3="";
                        }
                        if (data.has("smoke")) {
                            if (!data.isNull("smoke")) {
                                smoke = data.getString("smoke");
                            }else{
                                smoke="No";
                            }
                        }else{
                            smoke="No";
                        }
                        if (data.has("nri")) {
                            if (!data.isNull("nri")) {
                                nri = data.getString("nri");
                            }else{
                                nri="";
                            }
                        }else{
                            nri="";
                        }
                        if (data.has("nadi")) {
                            if (!data.isNull("nadi")) {
                                nadi = data.getString("nadi");
                            }else{
                                nadi="";
                            }
                        }else{
                            nadi="";
                        }
                        if (data.has("foodpref")) {
                            if (!data.isNull("foodpref")) {
                                foodpref = data.getString("foodpref");
                            }else{
                                foodpref="";
                            }
                        }else{
                            foodpref="";
                        }
                        if (data.has("incomeno")) {
                            if (!data.isNull("incomeno")) {
                                incomeno = data.getString("incomeno");
                                if(incomeno.equals("0")){
                                    incomeno="";
                                }
                            }else{
                                incomeno="";
                            }
                        }else{
                            incomeno="";
                        }
                        if (data.has("empid")) {
                            if (!data.isNull("empid")) {
                                empid = data.getString("empid");
                                if(empid.equals("0")){
                                    empid="";
                                }
                            }else{
                                empid="";
                            }
                        }else{
                            empid="";
                        }
                        if (data.has("birthplace")) {
                            if (!data.isNull("birthplace")) {
                                birthplace = data.getString("birthplace");
                            }else{
                                birthplace="";
                            }
                        }else{
                            birthplace="";
                        }
                        if (data.has("birthtime")) {
                            if (!data.isNull("birthtime")) {
                                birthtime = data.getString("birthtime");
                            }else{
                                birthtime="";
                            }
                        }else{
                            birthtime="";
                        }
                        if (data.has("gan")) {
                            if (!data.isNull("gan")) {
                                gan = data.getString("gan");
                            }else{
                                gan="";
                            }
                        }else{
                            gan="";
                        }
                        if (data.has("otherinterest")) {
                            if (!data.isNull("otherinterest")) {
                                otherinterest = data.getString("otherinterest");
                            }else{
                                otherinterest="";
                            }
                        }else{
                            otherinterest="";
                        }
                        if (data.has("interests")) {
                            if (!data.isNull("interests")) {
                                interests = data.getString("interests");
                            }else{
                                interests="";
                            }
                        }else{
                            interests="";
                        }
                        if (data.has("otherhobby")) {
                            if (!data.isNull("otherhobby")) {
                                otherhobby = data.getString("otherhobby");
                            }else{
                                otherhobby="";
                            }
                        }else{
                            otherhobby="";
                        }
                        if (data.has("hobby")) {
                            if (!data.isNull("hobby")) {
                                hobby = data.getString("hobby");
                            }else{
                                hobby="";
                            }
                        }else{
                            hobby="";
                        }
                        if (data.has("birthbaldasa")) {
                            if (!data.isNull("birthbaldasa")) {
                                birthbaldasa = data.getString("birthbaldasa");
                            }else{
                                birthbaldasa="";
                            }
                        }else{
                            birthbaldasa="";
                        }
                        if (data.has("other_mtongue")) {
                            if (!data.isNull("other_mtongue")) {
                                other_mtongue = data.getString("other_mtongue");
                            }else{
                                other_mtongue="";
                            }
                        }else{
                            other_mtongue="";
                        }
                        if (data.has("paada")) {
                            if (!data.isNull("paada")) {
                                paada = data.getString("paada");
                            }else{
                                paada="";
                            }
                        }else{
                            paada="";
                        }
                        if (data.has("drink")) {
                            if (!data.isNull("drink")) {
                                drink = data.getString("drink");
                            }else{
                                drink="No";
                            }
                        }else{
                            drink="No";
                        }


                        if (data.has("lastlogin")) {
                            if (!data.isNull("lastlogin")) {
                                lastlogin = data.getString("lastlogin");
                            }else{
                                lastlogin="";
                            }
                        }else{
                            lastlogin="";
                        }
                        if (data.has("membertype")) {
                            if (!data.isNull("membertype")) {
                                membertype = data.getString("membertype");
                            }else{
                                membertype="";
                            }
                        }else{
                            membertype="";
                        }
                        if (data.has("dop")) {
                            if (!data.isNull("dop")) {
                                dop = data.getString("dop");
                            }else{
                                dop="";
                            }
                        }else{
                            dop="";
                        }
                        if (data.has("rstatus")) {
                            if (!data.isNull("rstatus")) {
                                rstatus = data.getString("rstatus");
                            }else{
                                rstatus="";
                            }
                        }else{
                            rstatus="";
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
            if (AstrologicalDetails06.this.isDestroyed()) {
                return;
            }
            dismissProgressDialog();
        }
    }

    private class Get_subCitizin extends AsyncTask<Void, Void, Void> {
        @Override
        protected Void doInBackground(Void... voids) {
            try{
                gotraid.clear();
                gotragotra_name.clear();
                String url_01 = "https://www.anuragamatrimony.com/json/pages/gotra.php";
                HttpHandler sh = new HttpHandler();
                String  jsonStr = sh.makeServiceCall(url_01);
                Log.d("Create Response", jsonStr.toString());
                try{
                    JSONObject jsonObj = new JSONObject(jsonStr);
                    if (jsonObj != null) {
                        JSONArray cast = jsonObj.getJSONArray("gotra");
                        for (int i = 0; i < cast.length(); i++) {
                            JSONObject c1 = cast.getJSONObject(i);

                            String u_Id = "";
                            if (!c1.isNull("id")) {
                                u_Id = c1.getString("id");
                            }
                            String Country = "";
                            if (!c1.isNull("gotra_name")) {
                                Country = c1.getString("gotra_name");
                            }
                            gotraid.add(u_Id);
                            gotragotra_name.add(Country);
                        }
                    }
                }catch (Exception e){
                    e.printStackTrace();
                }
            }catch (Exception e){
                e.printStackTrace();
            }
            return null;
        }
        @Override
        protected void onPostExecute(Void aVoid) {
            super.onPostExecute(aVoid);
            new AstrologicalDetails06.Get_Statar().execute();
        }
    }
    private class Get_Statar extends AsyncTask<Void, Void, Void> {
        @Override
        protected Void doInBackground(Void... voids) {
            try{
                arr_starid.clear();
                arr_starname.clear();
                String url_01 = "https://www.anuragamatrimony.com/json/pages/rashi.php";
                HttpHandler sh = new HttpHandler();
                String  jsonStr = sh.makeServiceCall(url_01);
                Log.d("Create Response", jsonStr.toString());
                try{
                    JSONObject jsonObj = new JSONObject(jsonStr);
                    if (jsonObj != null) {
                        JSONArray cast = jsonObj.getJSONArray("rashi");
                        for (int i = 0; i < cast.length(); i++) {
                            JSONObject c1 = cast.getJSONObject(i);


                            String Country = "";
                            if (!c1.isNull("rashi")) {
                                Country = c1.getString("rashi");
                            }
                            arr_starname.add(Country);
                        }
                    }
                }catch (Exception e){
                    e.printStackTrace();
                }
            }catch (Exception e){
                e.printStackTrace();
            }
            return null;
        }
    }
    private class Get_Statar1 extends AsyncTask<Void, Void, Void> {
        @Override
        protected Void doInBackground(Void... voids) {
            try{
                arr_starid.clear();
                starString.replace(" ","%20");
                starString = URLEncoder.encode(starString, "utf-8");
                String url_01 = "https://www.anuragamatrimony.com/json/pages/star.php?rashi="+starString;
                HttpHandler sh = new HttpHandler();
                String  jsonStr = sh.makeServiceCall(url_01);
                Log.d("Create Response", jsonStr.toString());
                try{
                    JSONObject jsonObj = new JSONObject(jsonStr);
                    if (jsonObj != null) {
                        JSONArray cast = jsonObj.getJSONArray("star");
                        for (int i = 0; i < cast.length(); i++) {
                            JSONObject c1 = cast.getJSONObject(i);


                            String star1 = "";
                            if (!c1.isNull("star")) {
                                star1 = c1.getString("star");

                            }
                            StringTokenizer tokens0 = new StringTokenizer(star1, ",");
                            String first0 = tokens0.hasMoreTokens() ? tokens0.nextToken() : null;

//                            StringTokenizer tokens1 = new StringTokenizer(first0, ",");
//                            String first1 = tokens1.hasMoreTokens() ? tokens1.nextToken() : null;
//                            arr_starid.add(first1);
//                            String second1 = tokens1.hasMoreTokens() ? tokens1.nextToken() : null;
//                            arr_starid.add(second1);
//                            String thered1 = tokens1.hasMoreTokens() ? tokens1.nextToken() : null;
//                            arr_starid.add(thered1);
//                            String fore1 = tokens1.hasMoreTokens() ? tokens1.nextToken() : null;
//                            arr_starid.add(fore1);
//                            String five1 = tokens1.hasMoreTokens() ? tokens1.nextToken() : null;
                            arr_starid.add(first0);

                            String second0 = tokens0.hasMoreTokens() ? tokens0.nextToken() : null;
//                            StringTokenizer second2 = new StringTokenizer(second0, ",");
//
//                            String first2 = second2.hasMoreTokens() ? second2.nextToken() : null;
//                            arr_starid.add(first2);
//                            String second21 = second2.hasMoreTokens() ? second2.nextToken() : null;
//                            arr_starid.add(second21);
//                            String thered2 = second2.hasMoreTokens() ? second2.nextToken() : null;
//                            arr_starid.add(thered2);
//                            String fore2 = second2.hasMoreTokens() ? second2.nextToken() : null;
//                            arr_starid.add(fore2);
//                            String five2 = second2.hasMoreTokens() ? second2.nextToken() : null;
                            arr_starid.add(second0);


                            String thered0 = tokens0.hasMoreTokens() ? tokens0.nextToken() : null;
//                            StringTokenizer thered03 = new StringTokenizer(thered0, ",");
//                            String first4 = thered03.hasMoreTokens() ? thered03.nextToken() : null;
//                            arr_starid.add(first4);
//                            String thered034 = thered03.hasMoreTokens() ? thered03.nextToken() : null;
//                            arr_starid.add(thered034);
//                            String thered4 = thered03.hasMoreTokens() ? thered03.nextToken() : null;
//                            arr_starid.add(thered4);
//                            String fore4 = thered03.hasMoreTokens() ? thered03.nextToken() : null;
//                            arr_starid.add(fore4);
//                            String five4 = thered03.hasMoreTokens() ? thered03.nextToken() : null;
                            arr_starid.add(thered0);


                            String fo4 = tokens0.hasMoreTokens() ? tokens0.nextToken() : null;
//                            StringTokenizer thered04 = new StringTokenizer(fo4, ",");
//
//                            String first5 = thered04.hasMoreTokens() ? thered04.nextToken() : null;
//                            arr_starid.add(first5);
//                            String thered045 = thered04.hasMoreTokens() ? thered04.nextToken() : null;
//                            arr_starid.add(thered045);
//                            String thered5 = thered04.hasMoreTokens() ? thered04.nextToken() : null;
//                            arr_starid.add(thered5);
//                            String fore5 = thered04.hasMoreTokens() ? thered04.nextToken() : null;
//                            arr_starid.add(fore5);
//                            String five5 = thered04.hasMoreTokens() ? thered04.nextToken() : null;
                            arr_starid.add(fo4);


                            String fo5 = tokens0.hasMoreTokens() ? tokens0.nextToken() : null;
//                            StringTokenizer thered05 = new StringTokenizer(fo5, ",");
//
//                            String first6 = thered05.hasMoreTokens() ? thered05.nextToken() : null;
//                            arr_starid.add(first6);
//                            String thered055 = thered05.hasMoreTokens() ? thered05.nextToken() : null;
//                            arr_starid.add(thered055);
//                            String thered6 = thered05.hasMoreTokens() ? thered05.nextToken() : null;
//                            arr_starid.add(thered6);
//                            String fore6 = thered05.hasMoreTokens() ? thered05.nextToken() : null;
//                            arr_starid.add(fore6);
//                            String five6 = thered05.hasMoreTokens() ? thered05.nextToken() : null;
                            arr_starid.add(fo5);

                            String fo6 = tokens0.hasMoreTokens() ? tokens0.nextToken() : null;
                            arr_starid.add(fo6);
                            String fo7 = tokens0.hasMoreTokens() ? tokens0.nextToken() : null;
                            arr_starid.add(fo7);
                            String fo8 = tokens0.hasMoreTokens() ? tokens0.nextToken() : null;
                            arr_starid.add(fo8);



                        }
                    }
                }catch (Exception e){
                    e.printStackTrace();
                }
            }catch (Exception e){
                e.printStackTrace();
            }
            return null;
        }

        @Override
        protected void onPostExecute(Void aVoid) {
            super.onPostExecute(aVoid);
            arr_starid.removeAll(Collections.singleton(null));
            Set<String> set = new HashSet<>(arr_starid);
            arr_starid.clear();
            arr_starid.addAll(set);
            Collections.sort(arr_starid);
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
                @RequiresApi(api = Build.VERSION_CODES.JELLY_BEAN)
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