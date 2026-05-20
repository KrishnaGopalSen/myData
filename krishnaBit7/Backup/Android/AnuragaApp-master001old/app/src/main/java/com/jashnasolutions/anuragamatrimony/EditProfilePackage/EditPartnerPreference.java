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
import android.widget.TextView;
import android.widget.Toast;

import com.jashnasolutions.anuragamatrimony.Adpterpackage.CountryLivingAdapter;
import com.jashnasolutions.anuragamatrimony.Adpterpackage.EduAdapter;
import com.jashnasolutions.anuragamatrimony.Adpterpackage.EmployeinAdapter;
import com.jashnasolutions.anuragamatrimony.Adpterpackage.MaritalStatusAdapter;
import com.jashnasolutions.anuragamatrimony.Adpterpackage.OccuptionAdapter;
import com.jashnasolutions.anuragamatrimony.Adpterpackage.SubCasteAdapter;
import com.jashnasolutions.anuragamatrimony.Adpterpackage.SubsectAdapter;
import com.jashnasolutions.anuragamatrimony.HelperClass.Api;
import com.jashnasolutions.anuragamatrimony.HelperClass.ApiClass;
import com.jashnasolutions.anuragamatrimony.HelperClass.Country_Living_In;
import com.jashnasolutions.anuragamatrimony.HelperClass.Edu_Occupational;
import com.jashnasolutions.anuragamatrimony.HelperClass.EmployedIn;
import com.jashnasolutions.anuragamatrimony.HelperClass.HttpHandler;
import com.jashnasolutions.anuragamatrimony.HelperClass.JSONParser;
import com.jashnasolutions.anuragamatrimony.HelperClass.MaritalStatus;
import com.jashnasolutions.anuragamatrimony.HelperClass.Occ_Occupational;
import com.jashnasolutions.anuragamatrimony.HelperClass.SampleModel;
import com.jashnasolutions.anuragamatrimony.HelperClass.SubCaste;
import com.jashnasolutions.anuragamatrimony.HelperClass.SubSectCaste;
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

public class EditPartnerPreference extends AppCompatActivity {

    private EditText txtMinimum,txtMaximum,txtMarital_Status,txtchildStus,txtHeightTo,txtHeightFrom,txtexpectation;
    private EditText txt_education,txt_Occuption,txt_Employed,txt_CountryLivingin,txtSubCaste,txtSubSect;
    private TextView button_Partner;
    private int miniAge,maxAge;
    private TextView txtskip;
    private ProgressDialog pDialog;
    private String castID;
    private Snackbar snackbar;

    private int textlength=0;
    private ArrayList<String> arr_sort= new ArrayList<String>();
    private ArrayList<String> arr_rid= new ArrayList<String>();
    private ArrayList<String> arr_religion= new ArrayList<String>();
    private ArrayList<String> arr_mid= new ArrayList<String>();
    private ArrayList<String> arr_mothertongue= new ArrayList<String>();
    private ArrayList<String> arr_CasteId= new ArrayList<String>();
    private ArrayList<String> arr_Caste= new ArrayList<String>();
    private ArrayList<String> arr_cid= new ArrayList<String>();
    private ArrayList<String> arr_countryname= new ArrayList<String>();


    ArrayList<MaritalStatus>   marital_Status;
    ArrayList<EmployedIn>   employe_id;
    ArrayList<Edu_Occupational>   marital_Edu;
    ArrayList<Occ_Occupational>   marital_Occut;
    ArrayList<Country_Living_In>   country_Livingin;
    ArrayList<SubCaste>   sub_CasteR;
    ArrayList<SubSectCaste>   subsect;
    MaritalStatusAdapter maritalAdapter = null;
    EduAdapter eduAdapter = null;
    OccuptionAdapter occupAdapter = null;
    EmployeinAdapter emploAdapter = null;
    CountryLivingAdapter countryAdapter = null;
    SubCasteAdapter subCasteAdapter = null;
    SubsectAdapter subsectAdapter = null;

    String heightNoTO,heightNoFrom,uniqID,PartnerID="",message="";
    String agex="",agey="",htx="",hty="",heightx="",heighty="",mstatus="",specialcase="",childLiving="",mtongue="",religion="",caste="",manglik="",foodPref="",
            education="",Citizenship="",Country="",state1="",Rstatus="",child="",horo="",occupation="",employedin="",minincome="",maxincome="",expectation="";

    StringBuffer respoMstatus,respoEdu,respoOccu,respoEmp,respoCountry,respoSubcaste,respoSubsect;
    private ArrayList<String> h_no= new ArrayList<String>();
    private ArrayList<String> h_text= new ArrayList<String>();

    SharedPreferences pref;
    SharedPreferences.Editor editor;
    JSONParser jsonParserc = new JSONParser();
    LinearLayout lin012;

    //Added to count no. of characters for partner prefecrence
    private TextView txtpartnerExpectCnt;
//    ends...
//    added by VN 27-june
    private ArrayList<String> arr_list= new ArrayList<String>();
    private ArrayList<String> arr_list1= new ArrayList<String>();
//    ends..

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        requestWindowFeature(Window.FEATURE_NO_TITLE);
        setContentView(R.layout.activity_editpartnerpreference);
        marital_Status = new ArrayList<>();
        marital_Edu = new ArrayList<>();
        marital_Occut = new ArrayList<>();
        employe_id = new ArrayList<>();
        country_Livingin = new ArrayList<>();
        sub_CasteR = new ArrayList<>();
        subsect  = new ArrayList<>();

        txtMinimum =(EditText)findViewById(R.id.txtMinimum);
        txtMaximum =(EditText)findViewById(R.id.txtMaximum);
        txtMarital_Status =(EditText)findViewById(R.id.txtMarital_Status);
        txtchildStus =(EditText)findViewById(R.id.txtchildStus);
        txtHeightTo =(EditText)findViewById(R.id.txtHeightTo);
        txtHeightFrom =(EditText)findViewById(R.id.txtHeightFrom);
        txt_education =(EditText)findViewById(R.id.txt_education);
        txt_Occuption =(EditText)findViewById(R.id.txt_Occuption);
        txt_Employed =(EditText)findViewById(R.id.txt_Employed);
        txt_CountryLivingin =(EditText)findViewById(R.id.txt_CountryLivingin);
        txtSubCaste =(EditText)findViewById(R.id.txtSubCaste);
        txtSubSect =(EditText)findViewById(R.id.txtSubSect);
        txtexpectation =(EditText)findViewById(R.id.txtexpectation);
        button_Partner = (TextView)findViewById(R.id.button_Partner);
        lin012 =(LinearLayout)findViewById(R.id.lin012);
        lin012.setVisibility(lin012.GONE);

//        Added to count no. of characters for partner prefecrence
         txtpartnerExpectCnt = (TextView)findViewById(R.id.txtpartnerExpectCnt);
         txtexpectation.addTextChangedListener(mWatcher);
//        ends...

        pref = EditPartnerPreference.this.getSharedPreferences("LoginDetails", Context.MODE_PRIVATE);
        editor = pref.edit();
        uniqID = pref.getString("uniq_ID", null);
        if(uniqID != null && !uniqID.isEmpty()){
            new Profile_Viewpatner().execute();
        }else{
            onBackPressed();
        }



        txtMinimum.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                SimpleSearchDialogCompat dialog = new SimpleSearchDialogCompat(EditPartnerPreference.this, getResources().getString(R.string.hint_Minimum),
                        "Please enter ..", null, createAge(),
                        new SearchResultListener<SampleModel>() {
                            @Override
                            public void onSelected(BaseSearchDialogCompat dialog,
                                                   SampleModel item, int position) {
                                txtMinimum.setText(item.getTitle());
                                dialog.dismiss();
                            }
                        });
                dialog.show();
                dialog.getSearchBox().setTypeface(Typeface.SERIF);
            }
        });

        txtMaximum.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                SimpleSearchDialogCompat dialog = new SimpleSearchDialogCompat(EditPartnerPreference.this, getResources().getString(R.string.hint_Maximum),
                        "Please enter ..", null, createAge(),
                        new SearchResultListener<SampleModel>() {
                            @Override
                            public void onSelected(BaseSearchDialogCompat dialog,
                                                   SampleModel item, int position) {

                                miniAge = Integer.parseInt(txtMinimum.getText().toString().trim());
                                maxAge = Integer.parseInt(item.getTitle());
                                if(miniAge >= maxAge){
                                    miniAge =miniAge +1;
                                    txtMaximum.setText(String.valueOf(miniAge));
                                }else{
                                    txtMaximum.setText(item.getTitle());
                                }


                                dialog.dismiss();
                            }
                        });
                dialog.show();
                dialog.getSearchBox().setTypeface(Typeface.SERIF);
            }
        });

        marital_Status.add(new MaritalStatus("Unmarried",true));
        marital_Status.add(new MaritalStatus("Widowed",false));
        marital_Status.add(new MaritalStatus("Divorced",false));
        marital_Status.add(new MaritalStatus("Separated",false));
        marital_Status.add(new MaritalStatus("Any",false));
        txtMarital_Status.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                try {
                    maritalAdapter = new MaritalStatusAdapter(marital_Status, EditPartnerPreference.this);
                    final Dialog dialog = new Dialog(EditPartnerPreference.this, R.style.theme_dialog);
                    dialog.requestWindowFeature(Window.FEATURE_NO_TITLE);
                    dialog.setCancelable(false);
                    dialog.setContentView(R.layout.activity_popup_window);
                    TextView txt_title =(TextView) dialog.findViewById(R.id.txttitle);
                    final ListView smsListView = (ListView) dialog.findViewById(R.id.listViewstations);
                    TextView btnok = (TextView) dialog.findViewById(R.id.btnok);
                    smsListView.setAdapter(maritalAdapter);
                    txt_title.setText(getResources().getString(R.string.hint_mStatus));
                    btnok.setOnClickListener(new View.OnClickListener() {
                        @Override
                        public void onClick(View v) {
                            respoMstatus = new StringBuffer();
                            ArrayList<MaritalStatus> res1= marital_Status;
                            for(int i=0;i<res1.size();i++){
                                MaritalStatus coy1 = marital_Status.get(i);
                                if(coy1.isChecked()){
                                    respoMstatus.append(","+coy1.getName());
                                }
                            }
                            String st6 = String.valueOf(respoMstatus);
                            if(st6 != null && !st6.isEmpty()){
                                String st7 = respoMstatus.substring(1);
                                if(st7.equals("Unmarried")){
                                    lin012.setVisibility(lin012.GONE);
                                }else {
                                    lin012.setVisibility(lin012.VISIBLE);
                                }
                                txtMarital_Status.setText(st7.toString());
                            }else {
                                txtMarital_Status.setText("Unmarried");
                            }
                            dialog.dismiss();
                        }
                    });

                    txt_title.setOnClickListener(new View.OnClickListener() {
                        @Override
                        public void onClick(View v) {
                            dialog.dismiss();
                        }
                    });

                    smsListView.setOnItemClickListener(new AdapterView.OnItemClickListener() {
                        @Override
                        public void onItemClick(AdapterView<?> adapterView, View view, int itemIndex, long l) {
                            MaritalStatus csd= marital_Status.get(itemIndex);
                            csd.checked = !csd.checked;
                            maritalAdapter.notifyDataSetChanged();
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

        txtchildStus.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                SimpleSearchDialogCompat dialog = new SimpleSearchDialogCompat(EditPartnerPreference.this, "Children Status.",
                        "Please enter ..", null, createChild(),
                        new SearchResultListener<SampleModel>() {
                            @Override
                            public void onSelected(BaseSearchDialogCompat dialog,
                                                   SampleModel item, int position) {
                                txtchildStus.setText(item.getTitle());
                                dialog.dismiss();
                            }
                        });
                dialog.show();
                dialog.getSearchBox().setTypeface(Typeface.SERIF);
            }
        });

        txtHeightTo.setOnClickListener(new View.OnClickListener() {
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
                    final Dialog dialog = new Dialog(EditPartnerPreference.this, R.style.theme_dialog);
                    dialog.requestWindowFeature(Window.FEATURE_NO_TITLE);
                    dialog.setCancelable(false);
                    dialog.setContentView(R.layout.search_dialogbox);
                    AppCompatTextView txt_title =(AppCompatTextView) dialog.findViewById(R.id.txt_title);
                    final ListView stations = (ListView) dialog.findViewById(R.id.listViewstations);
                    final EditText ed =(EditText) dialog.findViewById(R.id.editTextSearch);
                    ed.setHint("Please enter height........");
                    txt_title.setText("Select Minimum Age..");
                    stations.setAdapter(new ArrayAdapter<String>(EditPartnerPreference.this,R.layout.simple_list_item01, h_text));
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
                                        htx =h_no.get(i);
                                        arr_sort.add(h_text.get(i));
                                    }
                                }
                            }
                            stations.setAdapter(new ArrayAdapter<String>(EditPartnerPreference.this,R.layout.simple_list_item01 , arr_sort));
                        }
                    });
                    stations.setOnItemClickListener(new AdapterView.OnItemClickListener()
                    {
                        @Override
                        public void onItemClick(AdapterView<?> parent, View view, int position, long id) {
                            try  {
                                InputMethodManager imm = (InputMethodManager)EditPartnerPreference.this.getSystemService(INPUT_METHOD_SERVICE);
                                imm.hideSoftInputFromWindow(EditPartnerPreference.this.getCurrentFocus().getWindowToken(), 0);
                            } catch (Exception e) {
                            }

                            int itemPosition     = position;
                            String  itemValue    = (String) stations.getItemAtPosition(position);
                            ed.setText(itemValue);
                            txtHeightTo.setText(itemValue);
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

        txtHeightFrom.setOnClickListener(new View.OnClickListener() {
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
                    final Dialog dialog = new Dialog(EditPartnerPreference.this, R.style.theme_dialog);
                    dialog.requestWindowFeature(Window.FEATURE_NO_TITLE);
                    dialog.setCancelable(false);
                    dialog.setContentView(R.layout.search_dialogbox);
                    AppCompatTextView txt_title =(AppCompatTextView) dialog.findViewById(R.id.txt_title);
                    final ListView stations = (ListView) dialog.findViewById(R.id.listViewstations);
                    final EditText ed =(EditText) dialog.findViewById(R.id.editTextSearch);
                    ed.setHint("Please enter height........");
                    txt_title.setText("Select Maximum Age..");
                    stations.setAdapter(new ArrayAdapter<String>(EditPartnerPreference.this,R.layout.simple_list_item01, h_text));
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
                                        hty =h_no.get(i);
                                        arr_sort.add(h_text.get(i));

                                    }
                                }
                            }
                            stations.setAdapter(new ArrayAdapter<String>(EditPartnerPreference.this,R.layout.simple_list_item01 , arr_sort));
                        }
                    });
                    stations.setOnItemClickListener(new AdapterView.OnItemClickListener()
                    {
                        @Override
                        public void onItemClick(AdapterView<?> parent, View view, int position, long id) {
                            try  {
                                InputMethodManager imm = (InputMethodManager)EditPartnerPreference.this.getSystemService(INPUT_METHOD_SERVICE);
                                imm.hideSoftInputFromWindow(EditPartnerPreference.this.getCurrentFocus().getWindowToken(), 0);
                            } catch (Exception e) {
                            }

                            int itemPosition     = position;
                            String  itemValue    = (String) stations.getItemAtPosition(position);
                            ed.setText(itemValue);
                            int garTO = Integer.parseInt(htx);
                            int garFORM = Integer.parseInt(hty);
                            if(garFORM < garTO){
                                Toast.makeText(getApplicationContext(),"Please select to height greater than !",Toast.LENGTH_LONG).show();
                                txtHeightFrom.setText("");
                            }else{
                                txtHeightFrom.setText(itemValue);
                                dialog.dismiss();
                            }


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
//        Commented by VN 27-june

//        txt_education.setOnClickListener(new View.OnClickListener() {
//            @Override
//            public void onClick(View v) {
//                try{
//                    marital_Edu.clear();
//                    h_text.clear();
//                    String[] number;
//                    String s1,s2;
//                    number = getResources().getStringArray(R.array.sp_Education);
//                    for (int i = 0;i<number.length; i++){
//                        String currentString = number[i];
//                        h_text.add(currentString);
//                        marital_Edu.add(new Edu_Occupational(currentString,false));
//                    }
//                    eduAdapter = new EduAdapter(marital_Edu, EditPartnerPreference.this);
//                    final Dialog dialog = new Dialog(EditPartnerPreference.this, R.style.theme_dialog);
//                    dialog.requestWindowFeature(Window.FEATURE_NO_TITLE);
//                    dialog.setCancelable(false);
//                    dialog.setContentView(R.layout.activity_popup_window);
//                    TextView txt_title =(TextView) dialog.findViewById(R.id.txttitle);
//                    final ListView smsListView = (ListView) dialog.findViewById(R.id.listViewstations);
//                    TextView btnok = (TextView) dialog.findViewById(R.id.btnok);
//                    smsListView.setAdapter(eduAdapter);
//                    txt_title.setText(getResources().getString(R.string.hint_Education));
//                    btnok.setOnClickListener(new View.OnClickListener() {
//                        @Override
//                        public void onClick(View v) {
//                            respoEdu = new StringBuffer();
//                            ArrayList<Edu_Occupational> res1= marital_Edu;
//                            for(int i=0;i<res1.size();i++){
//                                Edu_Occupational coy1 = marital_Edu.get(i);
//                                if(coy1.isChecked()){
//                                    respoEdu.append(","+coy1.getName());
//                                }
//                            }
//                            String st6 = String.valueOf(respoEdu);
//                            if(st6 != null && !st6.isEmpty()){
//                                String st7 = respoEdu.substring(1);
//                                txt_education.setText(st7.toString());
//                            }else {
//                                txt_education.setText("Any");
//                            }
//                            dialog.dismiss();
//                        }
//                    });
//
//                    txt_title.setOnClickListener(new View.OnClickListener() {
//                        @Override
//                        public void onClick(View v) {
//                            dialog.dismiss();
//                        }
//                    });
//
//                    smsListView.setOnItemClickListener(new AdapterView.OnItemClickListener() {
//                        @Override
//                        public void onItemClick(AdapterView<?> adapterView, View view, int itemIndex, long l) {
//                            Edu_Occupational csd= marital_Edu.get(itemIndex);
//                            csd.checked = !csd.checked;
//                            eduAdapter.notifyDataSetChanged();
//                        }
//                    });
//                    Window window = dialog.getWindow();
//                    window.setLayout(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT);
//                    dialog.show();
//
//                }catch (Exception e){
//                    e.printStackTrace();
//                }
//            }
//        });
//Ends..
//        Added by VN 27-june education.php
        txt_education.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                try{
                    marital_Edu.clear();
                    h_text.clear();
                    String[] number;
                    String s1,s2;
//                    number = getResources().getStringArray(R.array.sp_Education);
                    for (int i = 0;i<arr_list1.size(); i++){
                        String currentString = arr_list1.get(i);
//                        h_text.add(currentString);
                        marital_Edu.add(new Edu_Occupational(currentString,false));
                    }
                    eduAdapter = new EduAdapter(marital_Edu, EditPartnerPreference.this);
                    final Dialog dialog = new Dialog(EditPartnerPreference.this, R.style.theme_dialog);
                    dialog.requestWindowFeature(Window.FEATURE_NO_TITLE);
                    dialog.setCancelable(false);
                    dialog.setContentView(R.layout.activity_popup_window);
                    TextView txt_title =(TextView) dialog.findViewById(R.id.txttitle);
                    final ListView smsListView = (ListView) dialog.findViewById(R.id.listViewstations);
                    TextView btnok = (TextView) dialog.findViewById(R.id.btnok);
                    smsListView.setAdapter(eduAdapter);
                    txt_title.setText(getResources().getString(R.string.hint_Education));
                    btnok.setOnClickListener(new View.OnClickListener() {
                        @Override
                        public void onClick(View v) {
                            respoEdu = new StringBuffer();
                            ArrayList<Edu_Occupational> res1= marital_Edu;
                            for(int i=0;i<res1.size();i++){
                                Edu_Occupational coy1 = marital_Edu.get(i);
                                if(coy1.isChecked()){
                                    respoEdu.append(","+coy1.getName());
                                }
                            }
                            String st6 = String.valueOf(respoEdu);
                            if(st6 != null && !st6.isEmpty()){
                                String st7 = respoEdu.substring(1);
                                txt_education.setText(st7.toString());
                            }else {
                                txt_education.setText("Any");
                            }
                            dialog.dismiss();
                        }
                    });

                    txt_title.setOnClickListener(new View.OnClickListener() {
                        @Override
                        public void onClick(View v) {
                            dialog.dismiss();
                        }
                    });

                    smsListView.setOnItemClickListener(new AdapterView.OnItemClickListener() {
                        @Override
                        public void onItemClick(AdapterView<?> adapterView, View view, int itemIndex, long l) {
                            Edu_Occupational csd= marital_Edu.get(itemIndex);
                            csd.checked = !csd.checked;
                            eduAdapter.notifyDataSetChanged();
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
//        ends...
        txt_Occuption.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                try{
                    marital_Occut.clear();
                    h_text.clear();
                    String[] number;
                    String s1,s2;
                    number = getResources().getStringArray(R.array.sp_Occupation);
//                    Added by RM for Any option in occupation list  ===>
                    marital_Occut.add(new Occ_Occupational("Any",false));
//                    End
                    for (int i = 0;i<number.length; i++){
                        String currentString = number[i];
                        h_text.add(currentString);
                        marital_Occut.add(new Occ_Occupational(currentString,false));
                    }
                    occupAdapter = new OccuptionAdapter(marital_Occut, EditPartnerPreference.this);
                    final Dialog dialog = new Dialog(EditPartnerPreference.this, R.style.theme_dialog);
                    dialog.requestWindowFeature(Window.FEATURE_NO_TITLE);
                    dialog.setCancelable(false);
                    dialog.setContentView(R.layout.activity_popup_window);
                    TextView txt_title =(TextView) dialog.findViewById(R.id.txttitle);
                    final ListView smsListView = (ListView) dialog.findViewById(R.id.listViewstations);
                    TextView btnok = (TextView) dialog.findViewById(R.id.btnok);
                    smsListView.setAdapter(occupAdapter);
                    txt_title.setText(getResources().getString(R.string.hint_Occupation));
                    btnok.setOnClickListener(new View.OnClickListener() {
                        @Override
                        public void onClick(View v) {
                            respoOccu = new StringBuffer();
                            ArrayList<Occ_Occupational> res1= marital_Occut;
                            for(int i=0;i<res1.size();i++){
                                Occ_Occupational coy1 = marital_Occut.get(i);
                                if(coy1.isChecked()){
                                    respoOccu.append(","+coy1.getName());
                                }
                            }
                            String st6 = String.valueOf(respoOccu);
                            if(st6 != null && !st6.isEmpty()){
                                String st7 = respoOccu.substring(1);
                                txt_Occuption.setText(st7.toString());
                            }else {
                                txt_Occuption.setText("Any");
                            }
                            dialog.dismiss();
                        }
                    });

                    txt_title.setOnClickListener(new View.OnClickListener() {
                        @Override
                        public void onClick(View v) {
                            dialog.dismiss();
                        }
                    });

                    smsListView.setOnItemClickListener(new AdapterView.OnItemClickListener() {
                        @Override
                        public void onItemClick(AdapterView<?> adapterView, View view, int itemIndex, long l) {
                            Occ_Occupational csd= marital_Occut.get(itemIndex);
                            csd.checked = !csd.checked;
                            occupAdapter.notifyDataSetChanged();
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
        txt_Employed.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                try{
                    employe_id.clear();
                    String[] number;
                    number = getResources().getStringArray(R.array.sp_Employed);
                    for (int i = 0;i<number.length; i++){
                        String currentString = number[i];
                        employe_id.add(new EmployedIn(currentString,false));
                    }
                    emploAdapter = new EmployeinAdapter(employe_id, EditPartnerPreference.this);
                    final Dialog dialog = new Dialog(EditPartnerPreference.this, R.style.theme_dialog);
                    dialog.requestWindowFeature(Window.FEATURE_NO_TITLE);
                    dialog.setCancelable(false);
                    dialog.setContentView(R.layout.activity_popup_window);
                    TextView txt_title =(TextView) dialog.findViewById(R.id.txttitle);
                    final ListView smsListView = (ListView) dialog.findViewById(R.id.listViewstations);
                    TextView btnok = (TextView) dialog.findViewById(R.id.btnok);
                    smsListView.setAdapter(emploAdapter);
                    txt_title.setText(getResources().getString(R.string.hint_empin));
                    btnok.setOnClickListener(new View.OnClickListener() {
                        @Override
                        public void onClick(View v) {
                            respoEmp = new StringBuffer();
                            ArrayList<EmployedIn> res1= employe_id;
                            for(int i=0;i<res1.size();i++){
                                EmployedIn coy1 = employe_id.get(i);
                                if(coy1.isChecked()){
                                    respoEmp.append(","+coy1.getName());
                                }
                            }
                            String st6 = String.valueOf(respoEmp);
                            if(st6 != null && !st6.isEmpty()){
                                String st7 = respoEmp.substring(1);
                                txt_Employed.setText(st7.toString());
                            }else {
                                txt_Employed.setText("Any");
                            }
                            dialog.dismiss();
                        }
                    });

                    txt_title.setOnClickListener(new View.OnClickListener() {
                        @Override
                        public void onClick(View v) {
                            dialog.dismiss();
                        }
                    });

                    smsListView.setOnItemClickListener(new AdapterView.OnItemClickListener() {
                        @Override
                        public void onItemClick(AdapterView<?> adapterView, View view, int itemIndex, long l) {
                            EmployedIn csd= employe_id.get(itemIndex);
                            csd.checked = !csd.checked;
                            emploAdapter.notifyDataSetChanged();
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
        txt_CountryLivingin.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                try{
                    countryAdapter = new CountryLivingAdapter(country_Livingin, EditPartnerPreference.this);
                    final Dialog dialog = new Dialog(EditPartnerPreference.this, R.style.theme_dialog);
                    dialog.requestWindowFeature(Window.FEATURE_NO_TITLE);
                    dialog.setCancelable(false);
                    dialog.setContentView(R.layout.activity_popup_window);
                    TextView txt_title =(TextView) dialog.findViewById(R.id.txttitle);
                    final ListView smsListView = (ListView) dialog.findViewById(R.id.listViewstations);
                    TextView btnok = (TextView) dialog.findViewById(R.id.btnok);
                    smsListView.setAdapter(countryAdapter);
                    txt_title.setText(getResources().getString(R.string.hint_CountryLivingin));
                    smsListView.setSelection(99);
                    btnok.setOnClickListener(new View.OnClickListener() {
                        @Override
                        public void onClick(View v) {
                            respoCountry = new StringBuffer();
                            ArrayList<Country_Living_In> res1= country_Livingin;
                            for(int i=0;i<res1.size();i++){
                                Country_Living_In coy1 = country_Livingin.get(i);
                                if(coy1.isChecked()){
                                    respoCountry.append(","+coy1.getName());
                                }
                            }
                            String st6 = String.valueOf(respoCountry);
                            if(st6 != null && !st6.isEmpty()){
                                String st7 = respoCountry.substring(1);
                                txt_CountryLivingin.setText(st7.toString());
                            }else {
                                txt_CountryLivingin.setText("India");
                            }
                            dialog.dismiss();
                        }
                    });

                    txt_title.setOnClickListener(new View.OnClickListener() {
                        @Override
                        public void onClick(View v) {
                            dialog.dismiss();
                            txt_CountryLivingin.setText("India");
                        }
                    });

                    smsListView.setOnItemClickListener(new AdapterView.OnItemClickListener() {
                        @Override
                        public void onItemClick(AdapterView<?> adapterView, View view, int itemIndex, long l) {
                            Country_Living_In csd= country_Livingin.get(itemIndex);
                            csd.checked = !csd.checked;
                            countryAdapter.notifyDataSetChanged();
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

        txtSubCaste.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                subsect.clear();
                try{

                    subCasteAdapter = new SubCasteAdapter(sub_CasteR, EditPartnerPreference.this);
                    final Dialog dialog = new Dialog(EditPartnerPreference.this, R.style.theme_dialog);
                    dialog.requestWindowFeature(Window.FEATURE_NO_TITLE);
                    dialog.setCancelable(false);
                    dialog.setContentView(R.layout.activity_popup_window);
                    TextView txt_title =(TextView) dialog.findViewById(R.id.txttitle);
                    final ListView smsListView = (ListView) dialog.findViewById(R.id.listViewstations);
                    TextView btnok = (TextView) dialog.findViewById(R.id.btnok);
                    smsListView.setAdapter(subCasteAdapter);
                    txt_title.setText(getResources().getString(R.string.hint_usersubcaste));
                    btnok.setOnClickListener(new View.OnClickListener() {
                        @Override
                        public void onClick(View v) {

                            respoSubcaste = new StringBuffer();
                            ArrayList<SubCaste> res1= sub_CasteR;
                            for(int i=0;i<res1.size();i++){
                                SubCaste coy1 = sub_CasteR.get(i);
                                if(coy1.isChecked()){
                                    respoSubcaste.append(","+coy1.getName());
                                }
                            }
//                           Added by RM 19 oct change for susect ====>
                            arr_rid.clear();
                            arr_religion.clear();
                            sub_CasteR.clear();
                            new Get_subcaste().execute();
//                            End
                            String st6 = String.valueOf(respoSubcaste);
                            Log.e("st6",st6);
                            if(st6 != null && !st6.isEmpty()){
                                String st7 = respoSubcaste.substring(1);
                                Log.e("in if st7",st6);
                                txtSubCaste.setText(st7.toString());
                            }else {
                                txtSubCaste.setText("Any");
                            }
                            dialog.dismiss();
                        }
                    });

                    txt_title.setOnClickListener(new View.OnClickListener() {
                        @Override
                        public void onClick(View v) {
//                            Added by Rm 18 oct for clear subsect list single selection ===>
                            subsect.clear();
//                            End
                            dialog.dismiss();
                        }
                    });

                    smsListView.setOnItemClickListener(new AdapterView.OnItemClickListener() {
                        @Override
                        public void onItemClick(AdapterView<?> adapterView, View view, int itemIndex, long l) {
                            SubCaste csd= sub_CasteR.get(itemIndex);
                            csd.checked = !csd.checked;
                            subCasteAdapter.notifyDataSetChanged();
                            castID = arr_rid.get(itemIndex);
                            if(castID != null && !castID.isEmpty()){
                                if(castID.equals("0")){
                                    subsect.clear();
                                    subsect.add(new SubSectCaste("Any",true));
                                }else{
//                              commented by RM 26 22 === >
//                                    castID ="1";
//                                    subsect.clear();
                                    new Get_subSect().execute();
                                    Log.e(TAG,"In else subsect");
                                }
                            }else{
//                              commented by RM 26 22 === >
//                                castID ="1";
//                                subsect.clear();
                                new EditPartnerPreference.Get_subSect().execute();
                                Log.e(TAG,"In else else subsect");
                            }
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

//        txtSubSect.setOnClickListener(new View.OnClickListener() {
//            @Override
//            public void onClick(View v) {
//                try{
//                    subsectAdapter = new SubsectAdapter(subsect, EditPartnerPreference.this);
//                    final Dialog dialog = new Dialog(EditPartnerPreference.this, R.style.theme_dialog);
//                    dialog.requestWindowFeature(Window.FEATURE_NO_TITLE);
//                    dialog.setCancelable(false);
//                    dialog.setContentView(R.layout.activity_popup_window);
//                    TextView txt_title =(TextView) dialog.findViewById(R.id.txttitle);
//                    final ListView smsListView = (ListView) dialog.findViewById(R.id.listViewstations);
//                    TextView btnok = (TextView) dialog.findViewById(R.id.btnok);
//                    smsListView.setAdapter(subsectAdapter);
//                    txt_title.setText(getResources().getString(R.string.hint_userSubSect));
//                    btnok.setOnClickListener(new View.OnClickListener() {
//                        @Override
//                        public void onClick(View v) {
//
//                            respoSubsect = new StringBuffer();
//                            ArrayList<SubSectCaste> res1= subsect;
//                            for(int i=0;i<res1.size();i++){
//                                SubSectCaste coy1 = subsect.get(i);
//                                if(coy1.isChecked()){
//                                    respoSubsect.append(","+coy1.getName());
//                                }
//                            }
//                            String st6 = String.valueOf(respoSubsect);
//                            if(st6 != null && !st6.isEmpty()){
//                                String st7 = respoSubsect.substring(1);
//                                txtSubSect.setText(st7.toString());
//                            }else {
//                                txtSubSect.setText("Any");
//                            }
//                            dialog.dismiss();
//                        }
//                    });
//
//                    txt_title.setOnClickListener(new View.OnClickListener() {
//                        @Override
//                        public void onClick(View v) {
//                            dialog.dismiss();
//                        }
//                    });
//
//                    smsListView.setOnItemClickListener(new AdapterView.OnItemClickListener() {
//                        @Override
//                        public void onItemClick(AdapterView<?> adapterView, View view, int itemIndex, long l) {
//                            SubSectCaste csd= subsect.get(itemIndex);
//                            csd.checked = !csd.checked;
//                            subsectAdapter.notifyDataSetChanged();
//
//                        }
//                    });
//                    Window window = dialog.getWindow();
//                    window.setLayout(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT);
//                    dialog.show();
//
//                }catch (Exception e){
//                    e.printStackTrace();
//                }
//            }
//        });

        txtSubSect.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                try{
                    if(subsect != null && !subsect.isEmpty()) {
//                        Added by 19 oct
                        int cnt =0;
//                        Log.e("beforeLoop: ", String.valueOf(subsect.size()));
                        for (int i=0;i<subsect.size();i++) {
                            if(subsect.get(i).getName().equals("Any")) {
                                cnt++;
//                                Log.e("count: ", String.valueOf(cnt));
//                                Log.e("Subsect1: ", subsect.get(i).getName());
                                if (cnt != 1) {
//                                    Log.e("Subsect2: ", subsect.get(i).getName());
                                    subsect.remove(i);
//                                    break;
                                }
                            }
//                            Log.e("Subsect3: ", subsect.get(i).getName());
                        }
//                        Log.e("afterLoop: ", String.valueOf(subsect.size()));

//                        End
                        subsectAdapter = new SubsectAdapter(subsect, EditPartnerPreference.this);
                        final Dialog dialog = new Dialog(EditPartnerPreference.this, R.style.theme_dialog);
                        dialog.requestWindowFeature(Window.FEATURE_NO_TITLE);
                        dialog.setCancelable(false);
                        dialog.setContentView(R.layout.activity_popup_window);
                        TextView txt_title = (TextView) dialog.findViewById(R.id.txttitle);
                        final ListView smsListView = (ListView) dialog.findViewById(R.id.listViewstations);
                        TextView btnok = (TextView) dialog.findViewById(R.id.btnok);
                        smsListView.setAdapter(subsectAdapter);
                        txt_title.setText(getResources().getString(R.string.hint_userSubSect));
                        btnok.setOnClickListener(new View.OnClickListener() {
                            @Override
                            public void onClick(View v) {

                                respoSubsect = new StringBuffer();
                                ArrayList<SubSectCaste> res1 = subsect;
                                for (int i = 0; i < res1.size(); i++) {
                                    SubSectCaste coy1 = subsect.get(i);
                                    if (coy1.isChecked()) {
//                                        Commented & added by RM 14 oct 22 for subsect ===>
//                                            respoSubsect.append(","+coy1.getName());
                                        respoSubsect.append(","+"'"+coy1.getName()+"'");
//                                            End
                                    }
                                }
                                String st6 = String.valueOf(respoSubsect);
                                if (st6 != null && !st6.isEmpty()) {
                                    String st7 = respoSubsect.substring(1);
                                    txtSubSect.setText(st7.toString());
                                } else {
                                    txtSubSect.setText("Any");
                                }
                                dialog.dismiss();
                            }
                        });

                        txt_title.setOnClickListener(new View.OnClickListener() {
                            @Override
                            public void onClick(View v) {
                                dialog.dismiss();
                            }
                        });

                        smsListView.setOnItemClickListener(new AdapterView.OnItemClickListener() {
                            @Override
                            public void onItemClick(AdapterView<?> adapterView, View view, int itemIndex, long l) {
                                SubSectCaste csd = subsect.get(itemIndex);
                                csd.checked = !csd.checked;
                                subsectAdapter.notifyDataSetChanged();

                            }
                        });
                        Window window = dialog.getWindow();
                        window.setLayout(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT);
                        dialog.show();
                    }else{
                        subsect.clear();
                        subsect.add(new SubSectCaste("Any",false));
                        subsectAdapter = new SubsectAdapter(subsect, EditPartnerPreference.this);
                        final Dialog dialog = new Dialog(EditPartnerPreference.this, R.style.theme_dialog);
                        dialog.requestWindowFeature(Window.FEATURE_NO_TITLE);
                        dialog.setCancelable(false);
                        dialog.setContentView(R.layout.activity_popup_window);
                        TextView txt_title = (TextView) dialog.findViewById(R.id.txttitle);
                        final ListView smsListView = (ListView) dialog.findViewById(R.id.listViewstations);
                        TextView btnok = (TextView) dialog.findViewById(R.id.btnok);
                        smsListView.setAdapter(subsectAdapter);
                        txt_title.setText(getResources().getString(R.string.hint_userSubSect));
                        btnok.setOnClickListener(new View.OnClickListener() {
                            @Override
                            public void onClick(View v) {

                                respoSubsect = new StringBuffer();
                                ArrayList<SubSectCaste> res1 = subsect;
                                for (int i = 0; i < res1.size(); i++) {
                                    SubSectCaste coy1 = subsect.get(i);
                                    if (coy1.isChecked()) {
//                                        respoSubsect.append("," + coy1.getName());
//                                        Commented & added by RM 18 oct 22 for subsect ===>
//                                            respoSubsect.append(","+coy1.getName());
                                        respoSubsect.append(","+"'"+coy1.getName()+"'");
//                                            End
                                    }
                                }
                                String st6 = String.valueOf(respoSubsect);
                                if (st6 != null && !st6.isEmpty()) {
                                    String st7 = respoSubsect.substring(1);
                                    txtSubSect.setText(st7.toString());
                                } else {
                                    txtSubSect.setText("Any");
                                }
                                dialog.dismiss();
                            }
                        });

                        txt_title.setOnClickListener(new View.OnClickListener() {
                            @Override
                            public void onClick(View v) {
                                dialog.dismiss();
                            }
                        });

                        smsListView.setOnItemClickListener(new AdapterView.OnItemClickListener() {
                            @Override
                            public void onItemClick(AdapterView<?> adapterView, View view, int itemIndex, long l) {
                                SubSectCaste csd = subsect.get(itemIndex);
                                csd.checked = !csd.checked;
                                subsectAdapter.notifyDataSetChanged();

                            }
                        });
                        Window window = dialog.getWindow();
                        window.setLayout(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT);
                        dialog.show();
                    }

                }catch (Exception e){
                    e.printStackTrace();
                }
            }
        });

        button_Partner.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                agex = txtMinimum.getText().toString().trim();
                agey = txtMaximum.getText().toString().trim();
                mstatus = txtMarital_Status.getText().toString().trim();
                child = txtchildStus.getText().toString().trim();
                heightx = txtHeightTo.getText().toString().trim();
                heighty = txtHeightFrom.getText().toString().trim();
                religion = txtSubCaste.getText().toString().trim();
                caste = txtSubSect.getText().toString().trim();
                education = txt_education.getText().toString().trim();
                occupation = txt_Occuption.getText().toString().trim();
                employedin = txt_Employed.getText().toString().trim();
                Country = txt_CountryLivingin.getText().toString().trim();
                expectation = txtexpectation.getText().toString().trim();
                if(child.equals("Without Issues")){ child ="No";}
                if(child.equals("With Issue OK")){ child ="Yes";}

                if(agex != null && !agex.isEmpty()){
                    if(agey != null && !agey.isEmpty()){
                        if(heightx != null && !heightx.isEmpty()){
                            if(heighty != null && !heighty.isEmpty()){
                                new CreateUpdateFamilyDetails().execute();
                            }else{
                                snackbar = Snackbar.make(v, getString(R.string.hint_Maximum1), Snackbar.LENGTH_LONG);
                                snackbar.show();
                                txtHeightFrom.requestFocus();
                            }

                        }else{
                            snackbar = Snackbar.make(v, getString(R.string.hint_Minimum1), Snackbar.LENGTH_LONG);
                            snackbar.show();
                            txtHeightTo.requestFocus();
                        }
                    }else{
                        snackbar = Snackbar.make(v, getString(R.string.hint_Maximum), Snackbar.LENGTH_LONG);
                        snackbar.show();
                        txtMaximum.requestFocus();
                    }
                }else{
                    snackbar = Snackbar.make(v, getString(R.string.hint_Minimum), Snackbar.LENGTH_LONG);
                    snackbar.show();
                    txtMinimum.requestFocus();
                }

            }
        });






    }
    //Added to count no. of characters for partner preference
    private final TextWatcher mWatcher = new TextWatcher() {
        @Override
        public void beforeTextChanged(CharSequence charSequence, int i, int i1, int i2) {

        }

        @Override
        public void onTextChanged(CharSequence charSequence, int i, int i1, int i2) {
            txtpartnerExpectCnt.setText(250 -charSequence.length() + " Characters Remaining of Maximum 250." );
        }

        @Override
        public void afterTextChanged(Editable editable) {


        }
    };
//    ends...

    private ArrayList<SampleModel> createAge() {
        ArrayList<SampleModel> items = new ArrayList<>();
        ArrayList<String> items1 = new ArrayList<>();
        for (int i = 18 ; i <= 70; i++){
            items1.add(String.valueOf(i));
        }
        for (int i = 0; i < items1.size(); i++) {
            items.add(new SampleModel(items1.get(i)));
        }
        return items;
    }

    private ArrayList<SampleModel> createChild() {
        ArrayList<SampleModel> items = new ArrayList<>();
        String[] number;
        number = getResources().getStringArray(R.array.spchilds);
        for (int i = 0; i < number.length; i++) {
            items.add(new SampleModel(number[i]));
        }
        return items;
    }
    private class Profile_Viewpatner extends AsyncTask<Void, Void, Void> {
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
                String url_01 ="https://www.anuragamatrimony.com/json/pages/partnerdetails.php?uniqID="+uniqID;
                String  jsonStr = sh.makeServiceCall(url_01);
                Log.d("Create Response", jsonStr.toString());
                JSONObject jsonObj = new JSONObject(jsonStr);
                if (jsonObj != null) {
                    JSONArray view_Profile = jsonObj.getJSONArray("PartnerDetails");
                    for (int i = 0; i < view_Profile.length(); i++) {
                        JSONObject data = view_Profile.getJSONObject(i);

                        if (data.has("PartnerID")) {
                            if (!data.isNull("PartnerID")) {
                                PartnerID = data.getString("PartnerID");
                            }else{
                                PartnerID="";
                            }
                        }else{
                            PartnerID="";
                        }

                        if (data.has("agex")) {
                            if (!data.isNull("agex")) {
                                agex = data.getString("agex");
                            }else{
                                agex="";
                            }
                        }else{
                            agex="";
                        }
                        if (data.has("agey")) {
                            if (!data.isNull("agey")) {
                                agey = data.getString("agey");
                            }else{
                                agey="";
                            }
                        }else{
                            agey="";
                        }
                        if (data.has("htx")) {
                            if (!data.isNull("htx")) {
                                htx = data.getString("htx");
                            }else{
                                htx="";
                            }
                        }else{
                            htx="";
                        }

                        if (data.has("hty")) {
                            if (!data.isNull("hty")) {
                                hty = data.getString("hty");
                            }else{
                                hty="";
                            }
                        }else{
                            hty="";
                        }
                        if (data.has("heightx")) {
                            if (!data.isNull("heightx")) {
                                heightx = data.getString("heightx");
                            }else{
                                heightx="";
                            }
                        }else{
                            heightx="";
                        }
                        if (data.has("heighty")) {
                            if (!data.isNull("heighty")) {
                                heighty = data.getString("heighty");
                            }else{
                                heighty="";
                            }
                        }else{
                            heighty="";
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
                        if (data.has("religion")) {
                            if (!data.isNull("religion")) {
                                religion = data.getString("religion");
                            }else{
                                religion="";
                            }
                        }else{
                            religion="";
                        }
                        if (data.has("caste")) {
                            if (!data.isNull("caste")) {
                                caste = data.getString("caste");
                            }else{
                                caste="";
                            }
                        }else{
                            caste="";
                        }
                        if (data.has("education")) {
                            if (!data.isNull("education")) {
                                education = data.getString("education");
                            }else{
                                education="";
                            }
                        }else{
                            education="";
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
                        if (data.has("employedin")) {
                            if (!data.isNull("employedin")) {
                                employedin = data.getString("employedin");
                            }else{
                                employedin="";
                            }
                        }else{
                            employedin="";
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
                        if (data.has("expectation")) {
                            if (!data.isNull("expectation")) {
                                expectation = data.getString("expectation");
                            }else{
                                expectation="";
                            }
                        }else{
                            expectation="";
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
//            if (EditPartnerPreference.this.isDestroyed()) {
//                return;
//            }
//            dismissProgressDialog();
         new Get_subcaste().execute();
         if(PartnerID != null && !PartnerID.isEmpty()){

             txtMinimum.setText(agex);
             txtMaximum.setText(agey);
             txtMarital_Status.setText(mstatus);
             if(mstatus.equals("Unmarried")){
                 lin012.setVisibility(lin012.GONE);
             }else {
                 lin012.setVisibility(lin012.VISIBLE);
             }

             if(child.equals("No")){
                 child ="Without Issues";
                 txtchildStus.setText(child);
             }else if(child.equals("Yes")){
                 child ="With Issue OK";
                 txtchildStus.setText(child);
             }else{
                 txtchildStus.setText(child);
             }
             txtHeightTo.setText(heightx);
             txtHeightFrom.setText(heighty);
             txtSubCaste.setText(religion);
             txtSubSect.setText(caste);
             txt_education.setText(education);
             txt_Occuption.setText(occupation);
             txt_Employed.setText(employedin);
             txt_CountryLivingin.setText(Country);
             txtexpectation.setText(expectation);

         }



        }
    }
    private class Get_subcaste extends AsyncTask<Void, Void, Void> {

        @Override
        protected Void doInBackground(Void... voids) {
            try{
                arr_rid.clear();
                arr_religion.clear();
                sub_CasteR.clear();
                String url_01 = Api.App_URL+ ApiClass.url_subcaste;
                HttpHandler sh = new HttpHandler();
                String  jsonStr = sh.makeServiceCall(url_01);
                Log.d("Create Response", jsonStr.toString());
                try{
                    JSONObject jsonObj = new JSONObject(jsonStr);
                    if (jsonObj != null) {
                        JSONArray cast = jsonObj.getJSONArray("religion");
//                        added by RM 6 sep 22 for any option on subcaste ===>
//                        sub_CasteR.add(new SubCaste("Any",false));

//                     End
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
                            sub_CasteR.add(new SubCaste(Country,false));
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

//            for (int i = 0; i <= arr_religion.size(); i++){
//                boolean flag = false;
//                for (int ii = 0; ii < mAuthorNameList.size(); ii++) {
//                    String mAuthorName1 = mAuthorNameList.get(ii);
//                    if (mAuthorName1.equals(mAuthorName)) {
//                        flag = true;
//                        break;
//                    }
//                }
//                if (flag == false) {
//                    mAuthorNameList.add(mAuthorName);
//                    flag = false;
//                }
//
//            }

//            sub_CasteR.add(new SubCaste(Country,false));
            new Get_subCitizin().execute();

        }

    }

    private class Get_subCitizin extends AsyncTask<Void, Void, Void> {
        @Override
        protected Void doInBackground(Void... voids) {
            try{
                arr_cid.clear();
                arr_countryname.clear();
                country_Livingin.clear();
                String url_01 = Api.App_URL+ ApiClass.urlcountry;
                HttpHandler sh = new HttpHandler();
                String  jsonStr = sh.makeServiceCall(url_01);
                Log.d("Create Response", jsonStr.toString());
                try{
                    JSONObject jsonObj = new JSONObject(jsonStr);
                    if (jsonObj != null) {
                        JSONArray cast = jsonObj.getJSONArray("Country");
                        for (int i = 0; i < cast.length(); i++) {
                            JSONObject c1 = cast.getJSONObject(i);

                            String u_Id = "";
                            if (!c1.isNull("cid")) {
                                u_Id = c1.getString("cid");
                            }
                            String Country = "";
                            if (!c1.isNull("countryname")) {
                                Country = c1.getString("countryname");
                            }
                            arr_cid.add(u_Id);
                            arr_countryname.add(Country);
                            country_Livingin.add(new Country_Living_In(Country,false));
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
            if (EditPartnerPreference.this.isDestroyed()) {
                return;
            }
            dismissProgressDialog();
            new education().execute();//            Added by VN 23-june to get education.php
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
                        arr_list1.add("Any");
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
            if (EditPartnerPreference.this.isDestroyed()) {
                return;
            }
            dismissProgressDialog();

        }
    }

    //ends..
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
//                Commented by RM 18 oct for clear subsect for single select ===>
//                subsect.clear();
//  End
                String url_01 = Api.App_URL+ ApiClass.url_subsect+castID;
                HttpHandler sh = new HttpHandler();
                String  jsonStr = sh.makeServiceCall(url_01);
                Log.d("Create Response", jsonStr.toString());
                try{
                    JSONObject jsonObj = new JSONObject(jsonStr);
                    if (jsonObj != null) {
                        JSONArray cast = jsonObj.getJSONArray("Caste");
//                       Added by RM 6 sep 22 for Any option in subsect list ===>

//                        subsect.add(new SubSectCaste("Any",false));

//                        End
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
                            subsect.add(new SubSectCaste(Country,false));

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
            if (EditPartnerPreference.this.isDestroyed()) {
                return;
            }
            dismissProgressDialog();
        }
    }




    private void showProgressDialog() {
        if (pDialog == null) {
            pDialog = new ProgressDialog(EditPartnerPreference.this);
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
    private class CreateUpdateFamilyDetails extends AsyncTask<Void, Void, Void> {
        @Override
        protected void onPreExecute() {
            super.onPreExecute();
            showProgressDialog();
        }
        @Override
        protected Void doInBackground(Void... voids) {
            try{

                String url_01 = Api.App_URL+ ApiClass.url_partner;
                List<NameValuePair> params = new ArrayList<NameValuePair>();
                params.add(new BasicNameValuePair("uniqID", uniqID.toString().trim()));
                params.add(new BasicNameValuePair("agex", agex.toString().trim()));
                params.add(new BasicNameValuePair("agey", agey.toString().trim()));
                params.add(new BasicNameValuePair("htx", htx.toString().trim()));
                params.add(new BasicNameValuePair("hty", hty.toString().trim()));
                params.add(new BasicNameValuePair("heightx", heightx.toString().trim()));
                params.add(new BasicNameValuePair("heighty", heighty.toString().trim()));
                params.add(new BasicNameValuePair("mstatus", mstatus.toString().trim()));
                params.add(new BasicNameValuePair("specialcase", specialcase.toString().trim()));
                params.add(new BasicNameValuePair("childLiving", childLiving.toString().trim()));
                params.add(new BasicNameValuePair("mtongue", mtongue.toString().trim()));
                params.add(new BasicNameValuePair("religion", religion.toString().trim()));
                params.add(new BasicNameValuePair("caste", caste.toString().trim()));
                params.add(new BasicNameValuePair("manglik", manglik.toString().trim()));
                params.add(new BasicNameValuePair("foodPref", foodPref.toString().trim()));
                params.add(new BasicNameValuePair("education", education.toString().trim()));
                params.add(new BasicNameValuePair("Citizenship", Citizenship.toString().trim()));
                params.add(new BasicNameValuePair("Country", Country.toString().trim()));
                params.add(new BasicNameValuePair("state1", state1.toString().trim()));
                params.add(new BasicNameValuePair("Rstatus", Rstatus.toString().trim()));
                params.add(new BasicNameValuePair("child", child.toString().trim()));
                params.add(new BasicNameValuePair("horo", horo.toString().trim()));
                params.add(new BasicNameValuePair("occupation", occupation.toString().trim()));
                params.add(new BasicNameValuePair("employedin", employedin.toString().trim()));
                params.add(new BasicNameValuePair("minincome", minincome.toString().trim()));
                params.add(new BasicNameValuePair("maxincome", maxincome.toString().trim()));
                params.add(new BasicNameValuePair("expectation", expectation.toString().trim()));
                JSONObject jsonObj = jsonParserc.makeHttpRequest( url_01,"POST", params);
                Log.d("Create Response", jsonObj.toString());
                if (jsonObj != null) {
                    if (jsonObj.has("message")) {
                        if (!jsonObj.isNull("message")) {
                            message = jsonObj.getString("message");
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
            if (EditPartnerPreference.this.isDestroyed()) {
                return;
            }
            dismissProgressDialog();
            if(message != null && !message.isEmpty()){
                final BottomSheetDialog dialog = new BottomSheetDialog(EditPartnerPreference.this);
                dialog.setContentView(R.layout.bottomdialogbox);
                dialog.setCancelable(true);
                TextView txt_messges = (TextView) dialog.findViewById(R.id.txt_messges);
//                Added by VN 20-june Change Text at pop-up after submission Starts
//                txt_messges.setText("Partner Preference Details Update Successfully ");
                 txt_messges.setText("Changes will reflect after approval by Admin. Please check back after sometime.  ");
//                Ends..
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

