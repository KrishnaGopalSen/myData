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
import android.widget.ListView;
import android.widget.TextView;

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
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import ir.mirrajabi.searchdialog.SimpleSearchDialogCompat;
import ir.mirrajabi.searchdialog.core.BaseSearchDialogCompat;
import ir.mirrajabi.searchdialog.core.SearchResultListener;

import static android.content.ContentValues.TAG;

public class EditProfessionalDetails extends AppCompatActivity {


    private TextView button_ContactDet,txteducation,txtOccupation,txtempin;
    private EditText txtedu_Details,txtOcccu_Details,txtSalary;

    private String userdataID,uniqID,emailID,name,age,sex,mstatus,child,childLiving,employedin,height,heightNo,wt;
    private String bodytype,complexion,specialcase,bloodgroup,qualification,qdetail,occupation,occudetail,income;
    private String mtongue,pincode,subcaste,gotra,star,rasi,horoscope,manglik,state1,city,address,mobile,aboutme;
    private String postedby,photo,dob,f2,f3,photo1,photo2,Citizenship,Country,foodpref,incomeno,empid,birthplace,birthtime;
    private String gan,nadi,nri,smoke,drink,paada,other_mtongue,birthbaldasa,hobby,otherhobby,interests,otherinterest,lastlogin;
    private String sub_Caste,sub_Sect,membertype,dop,message,rstatus,phone;
    private Snackbar snackbar;
    int textlength=0;
    private ArrayList<String> arr_sort= new ArrayList<String>();
    private ArrayList<String> h_text= new ArrayList<String>();
    private ProgressDialog pDialog;
    SharedPreferences pref;
    SharedPreferences.Editor editor;
    JSONParser jsonParserc = new JSONParser();

//    added by VN 27-june
    private ArrayList<String> arr_list= new ArrayList<String>();
    private ArrayList<String> arr_list1= new ArrayList<String>();
//    ends..
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        requestWindowFeature(Window.FEATURE_NO_TITLE);
        setContentView(R.layout.activity_editprofessionaldetails);

        pref = EditProfessionalDetails.this.getSharedPreferences("LoginDetails", Context.MODE_PRIVATE);
        editor = pref.edit();
        uniqID = pref.getString("uniq_ID", null);
        if(uniqID != null && !uniqID.isEmpty()){
            new Profile_View().execute();

        }else{
            onBackPressed();
            finish();
        }
        new education().execute();//Added by VN 27june for education.php
        button_ContactDet =(TextView)findViewById(R.id.button_ContactDet);
        txteducation = (TextView) findViewById(R.id.txteducation);
        txtOccupation = (TextView) findViewById(R.id.txtOccupation);
        txtempin = (TextView) findViewById(R.id.txtempin);
        txtedu_Details =(EditText)findViewById(R.id.txtedu_Details);
        txtOcccu_Details =(EditText)findViewById(R.id.txtOcccu_Details);
        txtSalary =(EditText)findViewById(R.id.txtSalary);

        txtempin.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                SimpleSearchDialogCompat dialog = new SimpleSearchDialogCompat(EditProfessionalDetails.this, getResources().getString(R.string.hint_empin),
                        "Please enter ..", null, createempin(),
                        new SearchResultListener<SampleModel>() {
                            @Override
                            public void onSelected(BaseSearchDialogCompat dialog,
                                                   SampleModel item, int position) {
                                txtempin.setText(item.getTitle());
                                dialog.dismiss();
                            }
                        });
                dialog.show();
                dialog.getSearchBox().setTypeface(Typeface.SERIF);
            }
        });

//        Commented by VN 27-june  Starts
//        txteducation.setOnClickListener(new View.OnClickListener() {
//            @Override
//            public void onClick(View v) {
//                try{
//                    h_text.clear();
//                    String[] number;
//                    String s1,s2;
//                    number = getResources().getStringArray(R.array.sp_Education);
//                    for (int i = 0;i<number.length; i++){
//                        String currentString = number[i];
//                        h_text.add(currentString);
//                    }
//                    final Dialog dialog = new Dialog(EditProfessionalDetails.this, R.style.theme_dialog);
//                    dialog.requestWindowFeature(Window.FEATURE_NO_TITLE);
//                    dialog.setCancelable(false);
//                    dialog.setContentView(R.layout.search_dialogbox);
//                    AppCompatTextView txt_title =(AppCompatTextView) dialog.findViewById(R.id.txt_title);
//                    final ListView stations = (ListView) dialog.findViewById(R.id.listViewstations);
//                    final EditText ed =(EditText) dialog.findViewById(R.id.editTextSearch);
//                    ed.setHint("Please enter Education...");
//                    txt_title.setText(getResources().getString(R.string.hint_Education));
//                    stations.setAdapter(new ArrayAdapter<String>(EditProfessionalDetails.this,R.layout.simple_list_item01, h_text));
//                    ed.addTextChangedListener(new TextWatcher()
//                    {
//                        @Override
//                        public void afterTextChanged(Editable s)
//                        {
//                        }
//                        @Override
//                        public void beforeTextChanged(CharSequence s, int start, int count,int after)
//                        {
//                        }
//                        @Override
//                        public void onTextChanged(CharSequence s, int start, int before, int count)
//                        {
//                            textlength=ed.getText().length();
//                            arr_sort.clear();
//                            String str=ed.getText().toString().toUpperCase();
//                            for(int i=0;i<h_text.size();i++)
//                            {
//                                if(textlength<=h_text.get(i).length())
//                                {
//                                    if (h_text.get(i).toUpperCase().trim().contains(str))
//                                    {
//                                        arr_sort.add(h_text.get(i));
//                                    }
//                                }
//                            }
//                            stations.setAdapter(new ArrayAdapter<String>(EditProfessionalDetails.this,R.layout.simple_list_item01 , arr_sort));
//                        }
//                    });
//                    stations.setOnItemClickListener(new AdapterView.OnItemClickListener()
//                    {
//                        @Override
//                        public void onItemClick(AdapterView<?> parent, View view, int position, long id) {
//                            try  {
//                                InputMethodManager imm = (InputMethodManager)EditProfessionalDetails.this.getSystemService(INPUT_METHOD_SERVICE);
//                                imm.hideSoftInputFromWindow(EditProfessionalDetails.this.getCurrentFocus().getWindowToken(), 0);
//                            } catch (Exception e) {
//                            }
//
//                            int itemPosition     = position;
//                            String  itemValue    = (String) stations.getItemAtPosition(position);
//                            ed.setText(itemValue);
//                            txteducation.setText(itemValue);
//                            dialog.dismiss();
//                        }
//                    });
//                    txt_title.setOnClickListener(new View.OnClickListener() {
//                        @Override
//                        public void onClick(View v) {
//                            dialog.dismiss();
//                        }
//                    });
//
//                    Window window = dialog.getWindow();
//                    window.setLayout(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT);
//                    dialog.show();
//
//                }catch (Exception e){
//                    e.printStackTrace();
//                }
//            }
//        });
//        ends..

//        Added by VN 27-june for using education.php
        txteducation.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                try{

                    final Dialog dialog = new Dialog(EditProfessionalDetails.this, R.style.theme_dialog);
                    dialog.requestWindowFeature(Window.FEATURE_NO_TITLE);
                    dialog.setCancelable(false);
                    dialog.setContentView(R.layout.search_dialogbox);
                    AppCompatTextView txt_title =(AppCompatTextView) dialog.findViewById(R.id.txt_title);
                    final ListView stations = (ListView) dialog.findViewById(R.id.listViewstations);
                    final EditText ed =(EditText) dialog.findViewById(R.id.editTextSearch);
                    ed.setHint("Please enter Education...");
                    txt_title.setText(getResources().getString(R.string.hint_Education));
                    stations.setAdapter(new ArrayAdapter<String>(EditProfessionalDetails.this,R.layout.simple_list_item01, arr_list1));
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
                            for(int i=0;i<arr_list1.size();i++)
                            {
                                if(textlength<=arr_list1.get(i).length())
                                {
                                    if (arr_list1.get(i).toUpperCase().trim().contains(str))
                                    {
                                        arr_sort.add(arr_list1.get(i));
                                    }
                                }
                            }
                            stations.setAdapter(new ArrayAdapter<String>(EditProfessionalDetails.this,R.layout.simple_list_item01 , arr_sort));
                        }
                    });
                    stations.setOnItemClickListener(new AdapterView.OnItemClickListener()
                    {
                        @Override
                        public void onItemClick(AdapterView<?> parent, View view, int position, long id) {
                            try  {
                                InputMethodManager imm = (InputMethodManager)EditProfessionalDetails.this.getSystemService(INPUT_METHOD_SERVICE);
                                imm.hideSoftInputFromWindow(EditProfessionalDetails.this.getCurrentFocus().getWindowToken(), 0);
                            } catch (Exception e) {
                            }

                            int itemPosition     = position;
                            String  itemValue    = (String) stations.getItemAtPosition(position);
                            ed.setText(itemValue);
                            txteducation.setText(itemValue);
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
//        ends..
        txtOccupation.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                try{
                    h_text.clear();
                    String[] number;
                    String s1,s2;
                    number = getResources().getStringArray(R.array.sp_Occupation);
                    for (int i = 0;i<number.length; i++){
                        String currentString = number[i];
                        h_text.add(currentString);
                    }
                    final Dialog dialog = new Dialog(EditProfessionalDetails.this, R.style.theme_dialog);
                    dialog.requestWindowFeature(Window.FEATURE_NO_TITLE);
                    dialog.setCancelable(false);
                    dialog.setContentView(R.layout.search_dialogbox);
                    AppCompatTextView txt_title =(AppCompatTextView) dialog.findViewById(R.id.txt_title);
                    final ListView stations = (ListView) dialog.findViewById(R.id.listViewstations);
                    final EditText ed =(EditText) dialog.findViewById(R.id.editTextSearch);
                    ed.setHint("Please enter Occupation..");
                    txt_title.setText(getResources().getString(R.string.hint_Occupation));
                    stations.setAdapter(new ArrayAdapter<String>(EditProfessionalDetails.this,R.layout.simple_list_item01, h_text));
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
                                        arr_sort.add(h_text.get(i));
                                    }
                                }
                            }
                            stations.setAdapter(new ArrayAdapter<String>(EditProfessionalDetails.this,R.layout.simple_list_item01 , arr_sort));
                        }
                    });
                    stations.setOnItemClickListener(new AdapterView.OnItemClickListener(){
                        @Override
                        public void onItemClick(AdapterView<?> parent, View view, int position, long id) {
                            try{
                                InputMethodManager imm = (InputMethodManager)EditProfessionalDetails.this.getSystemService(INPUT_METHOD_SERVICE);
                                imm.hideSoftInputFromWindow(EditProfessionalDetails.this.getCurrentFocus().getWindowToken(), 0);
                            }catch (Exception e) { }
                            int itemPosition     = position;
                            String  itemValue    = (String) stations.getItemAtPosition(position);
                            ed.setText(itemValue);
                            txtOccupation.setText(itemValue);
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
       
        
        button_ContactDet.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                qualification = txteducation.getText().toString().trim();
                qdetail = txtedu_Details.getText().toString().trim();
                occupation = txtOccupation.getText().toString().trim();
                occudetail = txtOcccu_Details.getText().toString().trim();
                employedin = txtempin.getText().toString().trim();
                income = txtSalary.getText().toString().trim();
                new CreateUpdateProfile().execute();
            }
        });


    }
    private ArrayList<SampleModel> createempin() {
        ArrayList<SampleModel> items = new ArrayList<>();
        String[] number;
        number = getResources().getStringArray(R.array.sp_Employed);
        for (int i = 0; i < number.length; i++) {
            items.add(new SampleModel(number[i]));
        }
        return items;
    }
   
    private void showProgressDialog() {
        if (pDialog == null) {
            pDialog = new ProgressDialog(EditProfessionalDetails.this);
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
            if (EditProfessionalDetails.this.isDestroyed()) {
                return;
            }
            dismissProgressDialog();
            if(userdataID != null && !uniqID.isEmpty()){
                 txteducation.setText(qualification);
                 txtedu_Details.setText(qdetail);
                 txtOccupation.setText(occupation);
                 txtOcccu_Details.setText(occudetail);
                 txtempin.setText(employedin);
                 txtSalary.setText(income);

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
                params.add(new BasicNameValuePair("phone", phone.toString().trim()));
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
            if (EditProfessionalDetails.this.isDestroyed()) {
                return;
            }
            dismissProgressDialog();
            if(message != null && !message.isEmpty()){
                final BottomSheetDialog dialog = new BottomSheetDialog(EditProfessionalDetails.this);
                dialog.setContentView(R.layout.bottomdialogbox);
                dialog.setCancelable(true);
                TextView txt_messges = (TextView) dialog.findViewById(R.id.txt_messges);
                txt_messges.setText("Professional Details Update Successfully ");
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
            }
        }
    }
//    Added by VN 23-june for education.php
private class education extends AsyncTask<Void, Void, Void> {
    @Override
    protected void onPreExecute() {
        super.onPreExecute();
        showProgressDialog();
    }
    @Override
    protected Void doInBackground(Void... voids) {
        try{
            arr_list.clear();
            arr_list1.clear();
            String url_01 = Api.App_URL+ ApiClass.url_education;
            HttpHandler sh = new HttpHandler();
            String  jsonStr = sh.makeServiceCall(url_01);
            Log.d("Create Response", jsonStr.toString());
            try{
                JSONObject jsonObj = new JSONObject(jsonStr);
                if (jsonObj != null) {
                    JSONArray cast = jsonObj.getJSONArray("education");
                    for (int i = 0; i < cast.length(); i++) {
                        JSONObject c1 = cast.getJSONObject(i);

                        String u_Id = "";
                        if (!c1.isNull("Eduid")) {
                            u_Id = c1.getString("Eduid");
                        }
                        String Edu_list = "";
                        if (!c1.isNull("Education")) {
                            Edu_list = c1.getString("Education");
                            }
                        arr_list.add(u_Id);
                        arr_list1.add(Edu_list);
                    }
                    Collections.sort(arr_list1);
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
        if (EditProfessionalDetails.this.isDestroyed()) {
            return;
        }
        dismissProgressDialog();

    }
}

//ends..
}