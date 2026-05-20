package com.jashnasolutions.anuragamatrimony.EditProfilePackage;

import android.annotation.SuppressLint;
import android.app.Dialog;
import android.app.ProgressDialog;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.graphics.Typeface;
import android.os.AsyncTask;
import android.os.Bundle;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.google.android.material.snackbar.Snackbar;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.cardview.widget.CardView;
import android.text.Editable;
import android.text.TextWatcher;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.inputmethod.InputMethodManager;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.ListView;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.TextView;

import com.jashnasolutions.anuragamatrimony.HelperClass.Age;
import com.jashnasolutions.anuragamatrimony.HelperClass.AgeCalculator;
import com.jashnasolutions.anuragamatrimony.HelperClass.Api;
import com.jashnasolutions.anuragamatrimony.HelperClass.ApiClass;
import com.jashnasolutions.anuragamatrimony.HelperClass.HttpHandler;
import com.jashnasolutions.anuragamatrimony.HelperClass.JSONParser;
import com.jashnasolutions.anuragamatrimony.HelperClass.SampleModel;
import com.jashnasolutions.anuragamatrimony.HomePackage.EditPageProfile;
import com.jashnasolutions.anuragamatrimony.R;

import org.apache.http.NameValuePair;
import org.apache.http.message.BasicNameValuePair;
import org.json.JSONArray;
import org.json.JSONObject;

import java.net.URLEncoder;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.StringTokenizer;

import ir.mirrajabi.searchdialog.SimpleSearchDialogCompat;
import ir.mirrajabi.searchdialog.core.BaseSearchDialogCompat;
import ir.mirrajabi.searchdialog.core.SearchResultListener;

import static android.content.ContentValues.TAG;

public class EditpersonalDetails extends AppCompatActivity {

    private String userdataID,uniqID,emailID,name,age,sex,mstatus,child,childLiving,employedin,height,heightNo,wt;
    private String bodytype,complexion,specialcase,bloodgroup,qualification,qdetail,occupation,occudetail,income;
    private String mtongue,pincode,subcaste,gotra,star,rasi,horoscope,manglik,state1,city,address,mobile,aboutme;
    private String postedby,photo,dob,f2,f3,photo1,photo2,Citizenship,Country,foodpref,incomeno,empid,birthplace,birthtime;
    private String gan,nadi,nri,smoke,drink,paada,other_mtongue,birthbaldasa,hobby,otherhobby,interests,otherinterest,lastlogin;
    private String sub_Caste,sub_Sect,membertype,dop,message,rstatus,phone;
    private Snackbar snackbar;
    private String castID;
    private LinearLayout linerOther;
    private EditText txtProfileBy;

    private EditText txt_Name,txtgender,txtheight,txtmStatus,txtNochild,txtSubCaste,txtSubSect,txt_other,txtmotherton;
    private TextView AOTexDD,autoTexMM,autoTextYear,textage,btnEdit_Personal;
    private LinearLayout linearChild;
    private RadioGroup radioGroup;

    private int textlength=0;
    private ArrayList<String> arr_rid= new ArrayList<String>();
    private ArrayList<String> arr_religion= new ArrayList<String>();
    private ArrayList<String> arr_mid= new ArrayList<String>();
    private ArrayList<String> arr_mothertongue= new ArrayList<String>();
    private ArrayList<String> arr_CasteId= new ArrayList<String>();
    private ArrayList<String> arr_Caste= new ArrayList<String>();
    private ArrayList<String> arr_sort= new ArrayList<String>();
    private ArrayList<String> h_no= new ArrayList<String>();
    private ArrayList<String> h_text= new ArrayList<String>();
    private ProgressDialog pDialog;
    SharedPreferences pref;
    SharedPreferences.Editor editor;
    JSONParser jsonParserc = new JSONParser();
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        requestWindowFeature(Window.FEATURE_NO_TITLE);
        setContentView(R.layout.activityeditpersonaldetails);

        txt_Name =(EditText)findViewById(R.id.txt_Name);
        AOTexDD =(TextView) findViewById(R.id.AOTexDD);
        autoTexMM =(TextView) findViewById(R.id.autoTexMM);
        autoTextYear =(TextView) findViewById(R.id.autoTextYear);
        textage =(TextView)findViewById(R.id.textage);
        txtgender =(EditText)findViewById(R.id.txtgender);
        txtheight =(EditText)findViewById(R.id.txtheight);
        txtmStatus =(EditText)findViewById(R.id.txtmStatus);
        txtNochild =(EditText)findViewById(R.id.txtNochild);
        txtSubCaste =(EditText)findViewById(R.id.txtSubCaste);
        txtSubSect =(EditText)findViewById(R.id.txtSubSect);
        txt_other =(EditText)findViewById(R.id.txt_other);
        txtmotherton =(EditText)findViewById(R.id.txtmotherton);
        btnEdit_Personal =(TextView)findViewById(R.id.btnEdit_Personal);
        radioGroup =(RadioGroup)findViewById(R.id.radioGroup);
        linearChild =(LinearLayout)findViewById(R.id.linearChild);
        linerOther =(LinearLayout)findViewById(R.id.linerOther);
        txtProfileBy =(EditText)findViewById(R.id.txtProfileBy);

        linerOther.setVisibility(linerOther.GONE);
        linearChild.setVisibility(linearChild.GONE);

        pref = EditpersonalDetails.this.getSharedPreferences("LoginDetails", Context.MODE_PRIVATE);
        editor = pref.edit();
        uniqID = pref.getString("uniq_ID", null);
        if(uniqID != null && !uniqID.isEmpty()){
                new Profile_View().execute();
        }else{
            onBackPressed();
            finish();
        }


        txtheight.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                try{
                    h_no.clear();
                    h_text.clear();
                    String[] number;
                    String s1,s2;
                    number = getResources().getStringArray(R.array.Height);
                    for (int i = 0;i<number.length; i++){
                        String currentString = number[i];
                        String[] separated = currentString.split("/");
                        s1 = separated[0];
                        s2 = separated[1];
                        h_text.add(s2);
                        h_no.add(s1);
                    }
                    final Dialog dialog = new Dialog(EditpersonalDetails.this, R.style.theme_dialog);
                    dialog.requestWindowFeature(Window.FEATURE_NO_TITLE);
                    dialog.setCancelable(false);
                    dialog.setContentView(R.layout.search_dialogbox);
                    AppCompatTextView txt_title =(AppCompatTextView) dialog.findViewById(R.id.txt_title);
                    final ListView stations = (ListView) dialog.findViewById(R.id.listViewstations);
                    final EditText ed =(EditText) dialog.findViewById(R.id.editTextSearch);
                    LinearLayout lis =(LinearLayout)dialog.findViewById(R.id.lis);
                    lis.setVisibility(lis.GONE);
                    ed.setHint("Please enter height........");
                    txt_title.setText("Height..");
                    stations.setAdapter(new ArrayAdapter<String>(EditpersonalDetails.this,R.layout.simple_list_item01, h_text));
                    ed.addTextChangedListener(new TextWatcher()
                    {
                        @Override
                        public void afterTextChanged(Editable s)
                        {
                        }
                        @Override
                        public void beforeTextChanged(CharSequence s, int start, int count,int after)
                        {
                        }
                        @Override
                        public void onTextChanged(CharSequence s, int start, int before, int count)
                        {
                            textlength=ed.getText().length();
                            arr_sort.clear();
                            String str=ed.getText().toString().toUpperCase();
                            for(int i=0;i<h_text.size();i++)
                            {
                                if(textlength<=h_text.get(i).length())
                                {
                                    if (h_text.get(i).toUpperCase().trim().contains(str))
                                    {
                                        heightNo =h_no.get(i);
                                        arr_sort.add(h_text.get(i));
                                    }
                                }
                            }
                            stations.setAdapter(new ArrayAdapter<String>(EditpersonalDetails.this,R.layout.simple_list_item01 , arr_sort));
                        }
                    });
                    stations.setOnItemClickListener(new AdapterView.OnItemClickListener()
                    {
                        @Override
                        public void onItemClick(AdapterView<?> parent, View view, int position, long id) {
                            try  {
                                InputMethodManager imm = (InputMethodManager)EditpersonalDetails.this.getSystemService(INPUT_METHOD_SERVICE);
                                imm.hideSoftInputFromWindow(EditpersonalDetails.this.getCurrentFocus().getWindowToken(), 0);
                            } catch (Exception e) {
                            }

                            int itemPosition     = position;
                            String  itemValue    = (String) stations.getItemAtPosition(position);
                            ed.setText(itemValue);
                            txtheight.setText(itemValue);
                            dialog.dismiss();
                        }
                    });
                    txt_title.setOnClickListener(new View.OnClickListener() {
                        @Override
                        public void onClick(View v) {
                            dialog.dismiss();
                        }
                    });

                    Window window = dialog.getWindow();
                    window.setLayout(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT);
                    dialog.show();

                }catch (Exception e){
                    e.printStackTrace();
                }
            }
        });

        linearChild.setVisibility(linearChild.GONE);
        txtmStatus.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                SimpleSearchDialogCompat dialog = new SimpleSearchDialogCompat(EditpersonalDetails.this, getResources().getString(R.string.hint_mStatus),
                        "Please enter text here..", null, createProfileBy(),
                        new SearchResultListener<SampleModel>() {
                            @Override
                            public void onSelected(BaseSearchDialogCompat dialog,
                                                   SampleModel item, int position) {
                                txtmStatus.setText(item.getTitle());
                                if(item.getTitle().equals("Unmarried")){
                                    linearChild.setVisibility(linearChild.GONE);
                                }else{
                                    linearChild.setVisibility(linearChild.VISIBLE);
                                }
                                dialog.dismiss();
                            }
                        });
                dialog.show();
                dialog.getSearchBox().setTypeface(Typeface.SERIF);
            }
        });
        txtNochild.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                SimpleSearchDialogCompat dialog = new SimpleSearchDialogCompat(EditpersonalDetails.this, getResources().getString(R.string.hint_nochild),
                        "Please enter ..", null, createChild(),
                        new SearchResultListener<SampleModel>() {
                            @Override
                            public void onSelected(BaseSearchDialogCompat dialog,
                                                   SampleModel item, int position) {
                                txtNochild.setText(item.getTitle());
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
//                        childLiving = "Living with me";
//                        break;
//                    case R.id.radioButton2:
//                        RadioButton r_ph = (RadioButton) findViewById(R.id.radioButton2);
//                        childLiving = "Not Living with me";
//                        break;
//                }
//            }
//        });

        radioGroup.setOnCheckedChangeListener(new RadioGroup.OnCheckedChangeListener() {
            public void onCheckedChanged(RadioGroup group, int checkedId) {
                if (checkedId == R.id.radioButton1) {
                    RadioButton r_normal1 = (RadioButton) findViewById(R.id.radioButton1);
                    childLiving = "Living with me";
                } else if (checkedId == R.id.radioButton2) {
                    RadioButton r_ph = (RadioButton) findViewById(R.id.radioButton2);
                    childLiving = "Not Living with me";
                }
            }
        });

        txtSubCaste.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                SimpleSearchDialogCompat dialog = new SimpleSearchDialogCompat(EditpersonalDetails.this, getResources().getString(R.string.hint_usersubcaste),
                        "Please enter text here..", null, createsubcaste(),
                        new SearchResultListener<SampleModel>() {
                            @Override
                            public void onSelected(BaseSearchDialogCompat dialog,
                                                   SampleModel item, int position) {
                                castID =arr_rid.get(position);
                                txtSubCaste.setText(item.getTitle());
                                if(castID != null && !castID.isEmpty()){
                                    new Get_subSect().execute();
                                }else{
                                    castID ="1";
                                    new Get_subSect().execute();
                                }

                                dialog.dismiss();
                            }
                        });
                dialog.show();
                dialog.getSearchBox().setTypeface(Typeface.SERIF);
            }
        });

        txtSubSect.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                SimpleSearchDialogCompat dialog = new SimpleSearchDialogCompat(EditpersonalDetails.this, getResources().getString(R.string.hint_userSubSect),
                        "Please enter text here..", null, createSect(),
                        new SearchResultListener<SampleModel>() {
                            @Override
                            public void onSelected(BaseSearchDialogCompat dialog,
                                                   SampleModel item, int position) {
                                txtSubSect.setText(item.getTitle());
                                String str = item.getTitle();
                                if(str.equals("Others")){
                                    linerOther.setVisibility(linerOther.VISIBLE);
                                }else{
                                    linerOther.setVisibility(linerOther.GONE);
                                }
                                dialog.dismiss();
                            }
                        });
                dialog.show();
                dialog.getSearchBox().setTypeface(Typeface.SERIF);
            }
        });

        txtmotherton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                SimpleSearchDialogCompat dialog = new SimpleSearchDialogCompat(EditpersonalDetails.this, getResources().getString(R.string.hint_mothertone),
                        "Please enter text here..", null, createMT(),
                        new SearchResultListener<SampleModel>() {
                            @Override
                            public void onSelected(BaseSearchDialogCompat dialog,
                                                   SampleModel item, int position) {
                                txtmotherton.setText(item.getTitle());
                                dialog.dismiss();
                            }
                        });
                dialog.show();
                dialog.getSearchBox().setTypeface(Typeface.SERIF);
            }
        });
        txtProfileBy.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                SimpleSearchDialogCompat dialog = new SimpleSearchDialogCompat(EditpersonalDetails.this, getResources().getString(R.string.hint_userprofilecreated),
                        "Please enter text here..", null, createProfileBy1(),
                        new SearchResultListener<SampleModel>() {
                            @Override
                            public void onSelected(BaseSearchDialogCompat dialog,
                                                   SampleModel item, int position) {
                                txtProfileBy.setText(item.getTitle());
                                dialog.dismiss();
                            }
                        });
                dialog.show();
                dialog.getSearchBox().setTypeface(Typeface.SERIF);
            }
        });

        btnEdit_Personal.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                try {
                name = txt_Name.getText().toString().trim();
                height = txtheight.getText().toString().trim();
                mstatus = txtmStatus.getText().toString().trim();
                child = txtNochild.getText().toString().trim();
                sub_Caste = txtSubCaste.getText().toString().trim();
                sub_Sect = txtSubSect.getText().toString().trim();
                subcaste = txt_other.getText().toString().trim();
                mtongue = txtmotherton.getText().toString().trim();
                postedby = txtProfileBy.getText().toString();

                if(mstatus.equals("Unmarried")){
                    child="None";
                }
                if(sub_Sect.equals("Others")){
                    subcaste = txt_other.getText().toString().trim();
                }else{
                    subcaste="";
                }

                    SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
                    Date birthDate = null;
                    birthDate = sdf.parse(dob);
                    Age age01 = AgeCalculator.calculateAge(birthDate);
                    String ageTotal = String.valueOf(age01);
                    StringTokenizer tokens = new StringTokenizer(ageTotal, "-");
                    age = tokens.nextToken();
                    String second = tokens.nextToken();
                    String thered = tokens.nextToken();

                new CreateUpdateProfile().execute();
                } catch (ParseException e) {
                    e.printStackTrace();
                }catch (ArrayIndexOutOfBoundsException e){
                    e.printStackTrace();
                }catch (Exception e){
                    e.printStackTrace();
                }
            }
        });



    }
    private ArrayList<SampleModel> createProfileBy1(){
        ArrayList<SampleModel> items = new ArrayList<>();
        String[] number;
        number = getResources().getStringArray(R.array.sp_ProfileBy);
        for (int i = 0;i<number.length; i++){
            items.add(new SampleModel(number[i]));
        }
        return items;
    }

    private ArrayList<SampleModel> createProfileBy() {
        ArrayList<SampleModel> items = new ArrayList<>();
        String[] number;
        number = getResources().getStringArray(R.array.sp_MaritalStatus);
        for (int i = 0; i < number.length; i++) {
            items.add(new SampleModel(number[i]));
        }
        return items;
    }
    private ArrayList<SampleModel> createChild() {
        ArrayList<SampleModel> items = new ArrayList<>();
        String[] number;
        number = getResources().getStringArray(R.array.sp_child);
        for (int i = 0; i < number.length; i++) {
            items.add(new SampleModel(number[i]));
        }
        return items;
    }
    private ArrayList<SampleModel> createsubcaste(){
        ArrayList<SampleModel> items = new ArrayList<>();
        for (int i = 0;i<arr_religion.size(); i++){
            items.add(new SampleModel(arr_religion.get(i)));
        }
        return items;
    }
    private ArrayList<SampleModel> createMT(){
        ArrayList<SampleModel> items = new ArrayList<>();
        for (int i = 0;i<arr_mothertongue.size(); i++){
            items.add(new SampleModel(arr_mothertongue.get(i)));
        }
        return items;
    }
    private ArrayList<SampleModel> createSect(){
        ArrayList<SampleModel> items = new ArrayList<>();
        for (int i = 0;i<arr_Caste.size(); i++){
            items.add(new SampleModel(arr_Caste.get(i)));
        }
        return items;
    }


    private class Get_subcaste extends AsyncTask<Void, Void, Void> {

        @Override
        protected Void doInBackground(Void... voids) {
            try{
                arr_rid.clear();
                arr_religion.clear();
                String url_01 = Api.App_URL+ ApiClass.url_subcaste;
                HttpHandler sh = new HttpHandler();
                String  jsonStr = sh.makeServiceCall(url_01);
                Log.d("Create Response", jsonStr.toString());
                try{
                    JSONObject jsonObj = new JSONObject(jsonStr);
                    if (jsonObj != null) {
                        JSONArray cast = jsonObj.getJSONArray("religion");
                        for (int i = 0; i < cast.length(); i++) {
                            JSONObject c1 = cast.getJSONObject(i);

                            String u_Id = "";
                            if (c1.has("Rid")) {
                                if (!c1.isNull("Rid")) {
                                    u_Id = c1.getString("Rid");
                                }
                            }
                            String Country = "";
                            if (c1.has("Religion")) {
                                if (!c1.isNull("Religion")) {
                                    Country = c1.getString("Religion");
                                }
                            }
                            arr_rid.add(u_Id);
                            arr_religion.add(Country);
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
        @SuppressLint("NewApi")
        protected void onPostExecute(Void aVoid) {
            super.onPostExecute(aVoid);
            new Get_MotherTo().execute();

        }
    }
    private class Get_MotherTo extends AsyncTask<Void, Void, Void> {

        @Override
        protected Void doInBackground(Void... voids) {
            try{
                arr_mid.clear();
                arr_mothertongue.clear();
                String url_02 = Api.App_URL+ ApiClass.url_MotherTounge;
                HttpHandler sh = new HttpHandler();
                String  jsonStr1 = sh.makeServiceCall(url_02);
                Log.d("Create Response", jsonStr1.toString());
                try{
                    JSONObject jsonObj1 = new JSONObject(jsonStr1);
                    if (jsonObj1 != null) {
                        JSONArray cast1 = jsonObj1.getJSONArray("mother_tongue");
                        for (int i = 0; i < cast1.length(); i++) {
                            JSONObject mt = cast1.getJSONObject(i);

                            String u_Id = "";
                            if (mt.has("mid")) {
                                if (!mt.isNull("mid")) {
                                    u_Id = mt.getString("mid");
                                }
                            }
                            String Country = "";
                            if (mt.has("mothertongue")) {
                                if (!mt.isNull("mothertongue")) {
                                    Country = mt.getString("mothertongue");
                                }
                            }
                            arr_mid.add(u_Id);
                            arr_mothertongue.add(Country);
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
        @SuppressLint("NewApi")
        protected void onPostExecute(Void aVoid) {
            super.onPostExecute(aVoid);
            if (EditpersonalDetails.this.isDestroyed()) {
                return;
            }
            dismissProgressDialog();

        }
    }



    private class Get_subSect extends AsyncTask<Void, Void, Void> {
        @Override
        protected void onPreExecute() {
            super.onPreExecute();
            showProgressDialog();
        }
        @Override
        protected Void doInBackground(Void... voids) {
            try{
                arr_CasteId.clear();
                arr_Caste.clear();

                String url_01 = Api.App_URL+ ApiClass.url_subsect+castID;
                HttpHandler sh = new HttpHandler();
                String  jsonStr = sh.makeServiceCall(url_01);
                Log.d("Create Response", jsonStr.toString());
                try{
                    JSONObject jsonObj = new JSONObject(jsonStr);
                    if (jsonObj != null) {
                        JSONArray cast = jsonObj.getJSONArray("Caste");
                        for (int i = 0; i < cast.length(); i++) {
                            JSONObject c1 = cast.getJSONObject(i);

                            String u_Id = "";
                            if (c1.has("CasteId")) {
                                if (!c1.isNull("CasteId")) {
                                    u_Id = c1.getString("CasteId");
                                }
                            }
                            String Country = "";
                            if (c1.has("Caste")) {
                                if (!c1.isNull("Caste")) {
                                    Country = c1.getString("Caste");
                                }
                            }
                            arr_CasteId.add(u_Id);
                            arr_Caste.add(Country);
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
        @SuppressLint("NewApi")
        protected void onPostExecute(Void aVoid) {
            super.onPostExecute(aVoid);
            if (EditpersonalDetails.this.isDestroyed()) {
                return;
            }
            dismissProgressDialog();

        }
    }


    private void showProgressDialog() {
        if (pDialog == null) {
            pDialog = new ProgressDialog(EditpersonalDetails.this);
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
                                smoke="";
                            }
                        }else{
                            smoke="";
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
                                drink="";
                            }
                        }else{
                            drink="";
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
                        if (data.has("phone")) {
                            if (!data.isNull("phone")) {
                                phone = data.getString("phone");
                            }else{
                                phone="";
                            }
                        }else{
                            phone="";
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
            super.onPostExecute(aVoid);
//            if (EditpersonalDetails.this.isDestroyed()) {
//                return;
//            }
//            dismissProgressDialog();
            if(userdataID != null && !uniqID.isEmpty()){

                if(sub_Caste.equals("Iyer")){
                }else if(sub_Caste.equals("Smartha")){
                    castID ="3";
                    new Get_subSect1().execute();
                    castID ="1";
                    new Get_subSect1().execute();
                }else if(sub_Caste.equals("Madhwa")){
                    castID ="2";
                    new Get_subSect1().execute();
                }else if(sub_Caste.equals("Others")){
                    castID ="5";
                    new Get_subSect1().execute();
                }else{
                    castID ="4";
                    new Get_subSect1().execute();
                }

                txt_Name.setText(name);
               try{
                   if(dob != null && !dob.isEmpty()){
                     StringTokenizer tokens = new StringTokenizer(dob, "-");
                     String first = tokens.nextToken();
                     String second = tokens.nextToken();
                     String thered = tokens.nextToken();
                     AOTexDD.setText(thered);
                     autoTexMM.setText(monthShow1(second));
                     autoTextYear.setText(first);
                  }
                }catch (ArrayIndexOutOfBoundsException e){
                   e.printStackTrace();
                }catch (Exception e){
                   e.printStackTrace();
                }
                textage.setText(age);
                txtgender.setText(sex);
                txtheight.setText(height);
                txtmStatus.setText(mstatus);
                if(mstatus.equals("Unmarried")){
                    linearChild.setVisibility(linearChild.GONE);
                }else{
                    linearChild.setVisibility(linearChild.VISIBLE);
                }
                txtNochild.setText(child);
                txtSubCaste.setText(sub_Caste);
                txtSubSect.setText(sub_Sect);
                if(sub_Sect.equals("Others")){
                    linerOther.setVisibility(linerOther.VISIBLE);
                }else{
                    linerOther.setVisibility(linerOther.GONE);
                }
                txt_other.setText(subcaste);
                txtmotherton.setText(mtongue);
                txtProfileBy.setText(postedby);



            }
        }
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
                params.add(new BasicNameValuePair("mtongue", mtongue.toString().trim()));
                params.add(new BasicNameValuePair("caste", sub_Sect.toString().trim()));
                params.add(new BasicNameValuePair("pincode", pincode.toString().trim()));
                params.add(new BasicNameValuePair("subcaste", subcaste.toString().trim()));
                params.add(new BasicNameValuePair("gotra", gotra.toString().trim()));
                params.add(new BasicNameValuePair("star", star.toString().trim()));
                params.add(new BasicNameValuePair("rasi", rasi.toString().trim()));
                params.add(new BasicNameValuePair("phone", phone.toString().trim()));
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
            if (EditpersonalDetails.this.isDestroyed()) {
                return;
            }
            dismissProgressDialog();
            if(message != null && !message.isEmpty()){
                final BottomSheetDialog dialog = new BottomSheetDialog(EditpersonalDetails.this);
                dialog.setContentView(R.layout.bottomdialogbox);
                dialog.setCancelable(true);
                TextView txt_messges = (TextView) dialog.findViewById(R.id.txt_messges);
                txt_messges.setText("Personal Detail Update Successfully ");
                CardView crdSubmit =(CardView)dialog.findViewById(R.id.declineButton);
                crdSubmit.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public void onClick(View view) {
                        dialog.dismiss();
                        Intent intent1 = new Intent(getApplicationContext(), EditPageProfile.class);
                        startActivity(intent1);
                        finish();
                    }
                });
                dialog.show();
            }else{
                onBackPressed();
            }
        }
    }
    public String monthShow1(String mont){

        String mo1 = mont;
        if(mo1.equals("01")){
            mo1="Jan";
        }else if(mo1.equals("02")){
            mo1="Feb";
        }else if(mo1.equals("03")){
            mo1="Mar";
        }
        else if(mo1.equals("04")){
            mo1="Apr";
        }
        else if(mo1.equals("05")){
            mo1="May";
        }
        else if(mo1.equals("06")){
            mo1="Jun";
        }
        else if(mo1.equals("07")){
            mo1="Jul";
        }
        else if(mo1.equals("08")){
            mo1="Aug";
        }
        else if(mo1.equals("09")){
            mo1="Sep";
        }else if(mo1.equals("1")){
            mo1="Jan";
        }else if(mo1.equals("2")){
            mo1="Feb";
        }else if(mo1.equals("3")){
            mo1="Mar";
        }
        else if(mo1.equals("4")){
            mo1="Apr";
        }
        else if(mo1.equals("5")){
            mo1="May";
        }
        else if(mo1.equals("6")){
            mo1="Jun";
        }
        else if(mo1.equals("7")){
            mo1="Jul";
        }
        else if(mo1.equals("8")){
            mo1="Aug";
        }
        else if(mo1.equals("9")){
            mo1="Sep";
        }
        else if(mo1.equals("10")){
            mo1="Oct";
        }
        else if(mo1.equals("11")){
            mo1="Nov";
        }
        else if(mo1.equals("12")){
            mo1="Dec";
        }
        return mo1;
    }

    private class Get_subSect1 extends AsyncTask<Void, Void, Void> {

        @Override
        protected Void doInBackground(Void... voids) {
            try{
                arr_CasteId.clear();
                arr_Caste.clear();

                String url_01 = Api.App_URL+ ApiClass.url_subsect+castID;
                HttpHandler sh = new HttpHandler();
                String  jsonStr = sh.makeServiceCall(url_01);
                Log.d("Create Response", jsonStr.toString());
                try{
                    JSONObject jsonObj = new JSONObject(jsonStr);
                    if (jsonObj != null) {
                        JSONArray cast = jsonObj.getJSONArray("Caste");
                        for (int i = 0; i < cast.length(); i++) {
                            JSONObject c1 = cast.getJSONObject(i);

                            String u_Id = "";
                            if (c1.has("CasteId")) {
                                if (!c1.isNull("CasteId")) {
                                    u_Id = c1.getString("CasteId");
                                }
                            }
                            String Country = "";
                            if (c1.has("Caste")) {
                                if (!c1.isNull("Caste")) {
                                    Country = c1.getString("Caste");
                                }
                            }
                            arr_CasteId.add(u_Id);
                            arr_Caste.add(Country);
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
        @SuppressLint("NewApi")
        protected void onPostExecute(Void aVoid) {
            super.onPostExecute(aVoid);
            new Get_subcaste().execute();
        }

    }

}
