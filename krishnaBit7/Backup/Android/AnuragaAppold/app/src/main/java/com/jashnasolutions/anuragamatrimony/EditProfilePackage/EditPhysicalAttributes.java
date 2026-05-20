package com.jashnasolutions.anuragamatrimony.EditProfilePackage;

import android.annotation.SuppressLint;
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
import androidx.cardview.widget.CardView;
import android.util.Log;
import android.view.View;
import android.view.Window;
import android.widget.RadioButton;
import android.widget.RadioGroup;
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
import java.util.List;

import ir.mirrajabi.searchdialog.SimpleSearchDialogCompat;
import ir.mirrajabi.searchdialog.core.BaseSearchDialogCompat;
import ir.mirrajabi.searchdialog.core.SearchResultListener;

import static android.content.ContentValues.TAG;

public class EditPhysicalAttributes extends AppCompatActivity {


    private TextView button_ContactDet,txtphy_status,txtweight,txtbodytype,txtComplexion,txtbloodgroup,txtEatingHabits,txtskip;
    private RadioGroup radioGroup,radioGroup1;
    private  RadioButton r_01D,r_02D,r_03D,r_05S,r_06S,r_07S;

    private String userdataID,uniqID,emailID,name,age,sex,mstatus,child,childLiving,employedin,height,heightNo,wt;
    private String bodytype,complexion,specialcase,bloodgroup,qualification,qdetail,occupation,occudetail,income;
    private String mtongue,pincode,subcaste,gotra,star,rasi,horoscope,manglik,state1,city,address,mobile,aboutme;
    private String postedby,photo,dob,f2,f3,photo1,photo2,Citizenship,Country,foodpref,incomeno,empid,birthplace,birthtime;
    private String gan,nadi,nri,smoke,drink,paada,other_mtongue,birthbaldasa,hobby,otherhobby,interests,otherinterest,lastlogin;
    private String sub_Caste,sub_Sect,membertype,dop,message,rstatus,phone;
    private Snackbar snackbar;
    int textlength=0;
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
        setContentView(R.layout.activity_editphysicalattributes);

        pref = EditPhysicalAttributes.this.getSharedPreferences("LoginDetails", Context.MODE_PRIVATE);
        editor = pref.edit();
        uniqID = pref.getString("uniq_ID", null);
        if(uniqID != null && !uniqID.isEmpty()){
            new Profile_View().execute();
        }else{
            onBackPressed();
            finish();
        }

        button_ContactDet =(TextView)findViewById(R.id.button_ContactDet);
        txtphy_status =(TextView)findViewById(R.id.txtphy_status);
        txtweight =(TextView)findViewById(R.id.txtweight);
        txtbodytype =(TextView)findViewById(R.id.txtbodytype);
        txtComplexion =(TextView)findViewById(R.id.txtComplexion);
        txtbloodgroup =(TextView)findViewById(R.id.txtbloodgroup);
        txtEatingHabits =(TextView)findViewById(R.id.txtEatingHabits);
        radioGroup =(RadioGroup)findViewById(R.id.radioGroup);
        radioGroup1 =(RadioGroup)findViewById(R.id.radioGroup1);
        r_01D = (RadioButton) findViewById(R.id.radioButton1);
        r_02D = (RadioButton) findViewById(R.id.radioButton2);
        r_03D = (RadioButton) findViewById(R.id.radioButton3);
        r_05S = (RadioButton) findViewById(R.id.radioButton5);
        r_06S = (RadioButton) findViewById(R.id.radioButton6);
        r_07S = (RadioButton) findViewById(R.id.radioButton7);

        txtweight.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                SimpleSearchDialogCompat dialog = new SimpleSearchDialogCompat(EditPhysicalAttributes.this, getResources().getString(R.string.hint_Weight),
                        "Please enter ..", null, createWeight(),
                        new SearchResultListener<SampleModel>() {
                            @Override
                            public void onSelected(BaseSearchDialogCompat dialog,
                                                   SampleModel item, int position) {
                                txtweight.setText(item.getTitle());
                                dialog.dismiss();
                            }
                        });
                dialog.show();
                dialog.getSearchBox().setTypeface(Typeface.SERIF);
            }
        });
        txtbodytype.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                SimpleSearchDialogCompat dialog = new SimpleSearchDialogCompat(EditPhysicalAttributes.this, getResources().getString(R.string.hint_BodyType),
                        "Please enter ..", null, createBodytype(),
                        new SearchResultListener<SampleModel>() {
                            @Override
                            public void onSelected(BaseSearchDialogCompat dialog,
                                                   SampleModel item, int position) {
                                txtbodytype.setText(item.getTitle());
                                dialog.dismiss();
                            }
                        });
                dialog.show();
                dialog.getSearchBox().setTypeface(Typeface.SERIF);
            }
        });
        txtComplexion.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                SimpleSearchDialogCompat dialog = new SimpleSearchDialogCompat(EditPhysicalAttributes.this, getResources().getString(R.string.hint_Complexion),
                        "Please enter ..", null, createComplexion(),
                        new SearchResultListener<SampleModel>() {
                            @Override
                            public void onSelected(BaseSearchDialogCompat dialog,
                                                   SampleModel item, int position) {
                                txtComplexion.setText(item.getTitle());
                                dialog.dismiss();
                            }
                        });
                dialog.show();
                dialog.getSearchBox().setTypeface(Typeface.SERIF);
            }
        });
        txtbloodgroup.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                SimpleSearchDialogCompat dialog = new SimpleSearchDialogCompat(EditPhysicalAttributes.this, getResources().getString(R.string.hint_BloodGroup),
                        "Please enter ..", null, createBloodGroup(),
                        new SearchResultListener<SampleModel>() {
                            @Override
                            public void onSelected(BaseSearchDialogCompat dialog,
                                                   SampleModel item, int position) {
                                txtbloodgroup.setText(item.getTitle());
                                dialog.dismiss();
                            }
                        });
                dialog.show();
                dialog.getSearchBox().setTypeface(Typeface.SERIF);
            }
        });

        txtEatingHabits.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                SimpleSearchDialogCompat dialog = new SimpleSearchDialogCompat(EditPhysicalAttributes.this, getResources().getString(R.string.hint_EatingHabits),
                        "Please enter ..", null, createEatingHabits(),
                        new SearchResultListener<SampleModel>() {
                            @Override
                            public void onSelected(BaseSearchDialogCompat dialog,
                                                   SampleModel item, int position) {
                                txtEatingHabits.setText(item.getTitle());
                                dialog.dismiss();
                            }
                        });
                dialog.show();
                dialog.getSearchBox().setTypeface(Typeface.SERIF);
            }
        });
        radioGroup.setOnCheckedChangeListener(new RadioGroup.OnCheckedChangeListener() {
            public void onCheckedChanged(RadioGroup group, int checkedId) {
                switch (checkedId) {
                    case R.id.radioButton1:
                        drink = r_01D.getText().toString().trim();
                        break;
                    case R.id.radioButton2:
                        drink = r_02D.getText().toString().trim();
                        break;
                    case R.id.radioButton3:
                        drink = r_03D.getText().toString().trim();
                        break;
                }
            }
        });
        radioGroup1.setOnCheckedChangeListener(new RadioGroup.OnCheckedChangeListener() {
            public void onCheckedChanged(RadioGroup group, int checkedId) {
                switch (checkedId) {
                    case R.id.radioButton5:
                        smoke = r_05S.getText().toString().trim();
                        break;
                    case R.id.radioButton6:
                        smoke = r_06S.getText().toString().trim();
                        break;
                    case R.id.radioButton7:
                        smoke = r_07S.getText().toString().trim();
                        break;
                }
            }
        });



        txtphy_status.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                SimpleSearchDialogCompat dialog = new SimpleSearchDialogCompat(EditPhysicalAttributes.this, getResources().getString(R.string.hint_PhysicalStatus),
                        "Please enter text here..", null, createPhystatus(),
                        new SearchResultListener<SampleModel>() {
                            @Override
                            public void onSelected(BaseSearchDialogCompat dialog,
                                                   SampleModel item, int position) {
                                txtphy_status.setText(item.getTitle());
                                dialog.dismiss();
                            }
                        });
                dialog.show();
                dialog.getSearchBox().setTypeface(Typeface.SERIF);
            }
        });

        button_ContactDet.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                wt = txtweight.getText().toString().trim();
                bodytype = txtbodytype.getText().toString().trim();
                bloodgroup = txtbloodgroup.getText().toString().trim();
                foodpref = txtEatingHabits.getText().toString().trim();
                complexion = txtComplexion.getText().toString().trim();
                specialcase = txtphy_status.getText().toString().trim();
                if(smoke != null && !smoke.isEmpty()){  }else{ smoke="No";}
                if(drink != null && !drink.isEmpty()){  }else{ drink="No";}

                if(complexion != null && !complexion.isEmpty()){
                    new CreateUpdateProfile().execute();
                }else{snackbar = Snackbar.make(v, "Plese Select Complexion..!", Snackbar.LENGTH_LONG);
                    snackbar.show();
                }
            }
        });






    }
    private ArrayList<SampleModel> createPhystatus() {
        ArrayList<SampleModel> items = new ArrayList<>();
        String[] number;
        number = getResources().getStringArray(R.array.sp_PhysicalStatus);
        for (int i = 0; i < number.length; i++) {
            items.add(new SampleModel(number[i]));
        }
        return items;
    }
    private ArrayList<SampleModel> createEatingHabits() {
        ArrayList<SampleModel> items = new ArrayList<>();
        String[] number;
        number = getResources().getStringArray(R.array.sp_Eatinghabits);
        for (int i = 0; i < number.length; i++) {
            items.add(new SampleModel(number[i]));
        }
        return items;
    }
    private ArrayList<SampleModel> createBloodGroup() {
        ArrayList<SampleModel> items = new ArrayList<>();
        String[] number;
        number = getResources().getStringArray(R.array.sp_BloodGroup);
        for (int i = 0; i < number.length; i++) {
            items.add(new SampleModel(number[i]));
        }
        return items;
    }
    private ArrayList<SampleModel> createComplexion() {
        ArrayList<SampleModel> items = new ArrayList<>();
        String[] number;
        number = getResources().getStringArray(R.array.sp_Complexion);
        for (int i = 0; i < number.length; i++) {
            items.add(new SampleModel(number[i]));
        }
        return items;
    }

    private ArrayList<SampleModel> createBodytype() {
        ArrayList<SampleModel> items = new ArrayList<>();
        String[] number;
        number = getResources().getStringArray(R.array.sp_BodyType);
        for (int i = 0; i < number.length; i++) {
            items.add(new SampleModel(number[i]));
        }
        return items;
    }

    private ArrayList<SampleModel> createWeight() {
        ArrayList<SampleModel> items = new ArrayList<>();
        ArrayList<String> items1 = new ArrayList<>();
        for (int i = 35 ; i <= 140; i++){
            items1.add(i+" Kg");
        }
        for (int i = 0; i < items1.size(); i++) {
            items.add(new SampleModel(items1.get(i)));
        }
        return items;
    }
    private void showProgressDialog() {
        if (pDialog == null) {
            pDialog = new ProgressDialog(EditPhysicalAttributes.this);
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
                        if (data.has("phone")) {
                            if (!data.isNull("phone")) {
                                phone = data.getString("phone");
                            }else{
                                phone="";
                            }
                        }else{
                            phone="";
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
            if (EditPhysicalAttributes.this.isDestroyed()) {
                return;
            }
            dismissProgressDialog();
            if(userdataID != null && !uniqID.isEmpty()){
                txtweight.setText(wt);
                txtbodytype.setText(bodytype);
                txtbloodgroup.setText(bloodgroup);
                txtEatingHabits.setText(foodpref);
                txtComplexion.setText(complexion);
                txtphy_status.setText(specialcase);

                if (drink.equals("Yes")) {
                    r_01D.setChecked(true);
                    r_02D.setChecked(false);
                    r_03D.setChecked(false);
                } else if(drink.equals("No")){
                    r_01D.setChecked(false);
                    r_02D.setChecked(true);
                    r_03D.setChecked(false);
                }else{
                    r_01D.setChecked(false);
                    r_02D.setChecked(false);
                    r_03D.setChecked(true);
                }
                if (smoke.equals("Yes")) {
                    r_05S.setChecked(true);
                    r_06S.setChecked(false);
                    r_07S.setChecked(false);
                } else if(smoke.equals("No")){
                    r_05S.setChecked(false);
                    r_06S.setChecked(true);
                    r_07S.setChecked(false);
                }else{
                    r_05S.setChecked(false);
                    r_06S.setChecked(false);
                    r_07S.setChecked(true);
                }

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
                params.add(new BasicNameValuePair("phone", phone.toString().trim()));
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
            if (EditPhysicalAttributes.this.isDestroyed()) {
                return;
            }
            dismissProgressDialog();
            if(message != null && !message.isEmpty()){
                final BottomSheetDialog dialog = new BottomSheetDialog(EditPhysicalAttributes.this);
                dialog.setContentView(R.layout.bottomdialogbox);
                dialog.setCancelable(true);
                TextView txt_messges = (TextView) dialog.findViewById(R.id.txt_messges);
                txt_messges.setText("Physical Attributes Update Successfully ");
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
}