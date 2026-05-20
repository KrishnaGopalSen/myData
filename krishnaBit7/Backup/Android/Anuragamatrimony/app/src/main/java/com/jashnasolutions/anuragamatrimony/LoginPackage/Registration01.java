package com.jashnasolutions.anuragamatrimony.LoginPackage;

import android.Manifest;
import android.accounts.AccountManager;
import android.annotation.SuppressLint;
import android.app.Dialog;
import android.app.ProgressDialog;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.graphics.Typeface;
import android.os.AsyncTask;
import android.os.Bundle;
import android.os.Handler;
import androidx.annotation.NonNull;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.google.android.material.snackbar.Snackbar;
import com.google.android.material.textfield.TextInputEditText;
import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;
import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;
import android.text.Editable;
import android.text.Html;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.util.Log;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.TextView;
import android.widget.Toast;

import com.jashnasolutions.anuragamatrimony.EditProfilePackage.TermsConditionsActivity;
import com.jashnasolutions.anuragamatrimony.HelperClass.Age;
import com.jashnasolutions.anuragamatrimony.HelperClass.AgeCalculator;
import com.jashnasolutions.anuragamatrimony.HelperClass.Api;
import com.jashnasolutions.anuragamatrimony.HelperClass.ApiClass;
import com.jashnasolutions.anuragamatrimony.HelperClass.HttpHandler;
import com.jashnasolutions.anuragamatrimony.HelperClass.PrefManager;
import com.jashnasolutions.anuragamatrimony.HelperClass.SampleModel;
import com.jashnasolutions.anuragamatrimony.R;
import com.google.android.gms.auth.GoogleAuthUtil;
import com.google.android.gms.common.AccountPicker;

import org.json.JSONArray;
import org.json.JSONObject;

import java.net.URLEncoder;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Collections;
import java.util.Comparator;
import java.util.Date;
import java.util.List;
import java.util.StringTokenizer;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import ir.mirrajabi.searchdialog.SimpleSearchDialogCompat;
import ir.mirrajabi.searchdialog.core.BaseSearchDialogCompat;
import ir.mirrajabi.searchdialog.core.SearchResultListener;

import static android.content.ContentValues.TAG;

public class Registration01 extends AppCompatActivity {

    private TextView button_Register;
    private EditText txtProfileBy,txtSubCaste,txtSubSect,txtmotherton,mainEmailAddress;
    private EditText txt_Name,txt_other,txt_mobiles;
    private TextView button_Contact,txtResidingStatus,AOTexDD,autoTexMM,autoTextYear,textage,txtemailcheeck,validemail1;
    private EditText txtcitizenship,txtCountry,txtstates,txtcitys,txtothercity,txtmobileno,txtcountyCode;
    private EditText txtSTDCode,txtphoneno,txtpincode,txtaddress;
    private RadioGroup radioGroup;
    private ProgressDialog pDialog;
    private String castID;
    private LinearLayout linerOther;
    private CheckBox chkIos;
    private  Snackbar snackbar;
    private String uniqID,id,emailID,passw,name,sex="Male",subcaste,subsect,othercaste="",mothertongue,mobile,postedby,phone,pincode,address;
    private String age,dob,message,name11,mobilenovier,messageSendotp;
    private final Handler handler = new Handler();
    private int textlength=0;
    private ArrayList<String> arr_sort= new ArrayList<String>();
    private ArrayList<String> arr_rid= new ArrayList<String>();
    private ArrayList<String> arr_religion= new ArrayList<String>();
    private ArrayList<String> arr_mid= new ArrayList<String>();
    private ArrayList<String> arr_mothertongue= new ArrayList<String>();
    private ArrayList<String> arr_CasteId= new ArrayList<String>();
    private ArrayList<String> arr_Caste= new ArrayList<String>();
    public static final int REQUEST_ID_MULTIPLE_PERMISSIONS = 1;
    private int PICK_IMAGE_REQUEST = 1;
    private static final int STORAGE_PERMISSION_CODE = 123;
    private static final int REQUEST_CODE_EMAIL = 1;
    TextInputEditText txtpassword;
    private TextView txttermscond;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        requestWindowFeature(Window.FEATURE_NO_TITLE);
        setContentView(R.layout.activity_registration01);
        checkAndRequestPermissions();
        doTheAutoRefresh();
        button_Register =(TextView)findViewById(R.id.button_Register);
        txtProfileBy =(EditText)findViewById(R.id.txtProfileBy);
        txtSubCaste = (EditText)findViewById(R.id.txtSubCaste);
        txtSubSect = (EditText)findViewById(R.id.txtSubSect);
        txtmotherton = (EditText)findViewById(R.id.txtmotherton);
        mainEmailAddress = (EditText)findViewById(R.id.mainEmailAddress);
        txtpassword = (TextInputEditText)findViewById(R.id.txtpassword);
        txt_Name = (EditText)findViewById(R.id.txt_Name);
        txt_other = (EditText)findViewById(R.id.txt_other);
        txt_mobiles = (EditText)findViewById(R.id.txt_mobiles);
        linerOther =(LinearLayout)findViewById(R.id.linerOther);
        radioGroup =(RadioGroup)findViewById(R.id.radioGroup);
        chkIos  =(CheckBox)findViewById(R.id.chkIos);
        txtcountyCode =(EditText)findViewById(R.id.txtcountyCode);
        txtSTDCode =(EditText)findViewById(R.id.txtSTDCode);
        txtphoneno =(EditText)findViewById(R.id.txtphoneno);
        txtpincode =(EditText)findViewById(R.id.txtpincode);
        txtaddress =(EditText)findViewById(R.id.txtaddress);
        autoTexMM = (TextView) findViewById(R.id.autoTexMM);
        autoTextYear = (TextView) findViewById(R.id.autoTextYear);
        textage = (TextView) findViewById(R.id.textage);
        AOTexDD =(TextView)findViewById(R.id.AOTexDD);
        txtemailcheeck =(TextView)findViewById(R.id.txtemailcheeck);
        txttermscond =(TextView)findViewById(R.id.txttermscond);
        validemail1 =(TextView)findViewById(R.id.validemail1);

        linerOther.setVisibility(linerOther.GONE);
        new Get_subcaste().execute();


        txtSubCaste.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                SimpleSearchDialogCompat dialog = new SimpleSearchDialogCompat(Registration01.this, getResources().getString(R.string.hint_usersubcaste),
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
                SimpleSearchDialogCompat dialog = new SimpleSearchDialogCompat(Registration01.this, getResources().getString(R.string.hint_userSubSect),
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
                SimpleSearchDialogCompat dialog = new SimpleSearchDialogCompat(Registration01.this, getResources().getString(R.string.hint_mothertone),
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
                SimpleSearchDialogCompat dialog = new SimpleSearchDialogCompat(Registration01.this, getResources().getString(R.string.hint_userprofilecreated),
                        "Please enter text here..", null, createProfileBy(),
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

//        radioGroup.setOnCheckedChangeListener(new RadioGroup.OnCheckedChangeListener() {
//            public void onCheckedChanged(RadioGroup group, int checkedId) {
//                switch (checkedId) {
//                    case R.id.radioButton1:
//                        RadioButton r_normal1 = (RadioButton) findViewById(R.id.radioButton1);
//                        sex = r_normal1.getText().toString().trim();
//                        break;
//                    case R.id.radioButton2:
//                        RadioButton r_ph = (RadioButton) findViewById(R.id.radioButton2);
//                        sex = r_ph.getText().toString().trim();
//                        break;
//                }
//            }
//        });
        radioGroup.setOnCheckedChangeListener(new RadioGroup.OnCheckedChangeListener() {
            public void onCheckedChanged(RadioGroup group, int checkedId) {
                if (checkedId == R.id.radioButton1) {
                    RadioButton r_normal1 = (RadioButton) findViewById(R.id.radioButton1);
                    sex = r_normal1.getText().toString().trim();
                } else if (checkedId == R.id.radioButton2) {
                    RadioButton r_ph = (RadioButton) findViewById(R.id.radioButton2);
                    sex = r_ph.getText().toString().trim();
                }
            }
        });

        AOTexDD.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                SimpleSearchDialogCompat dialog = new SimpleSearchDialogCompat(Registration01.this, "Day.",
                        "Please enter ..", null, createDay(),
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
                SimpleSearchDialogCompat dialog = new SimpleSearchDialogCompat(Registration01.this, "Month.",
                        "Please enter ..", null, createMonth(),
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
                SimpleSearchDialogCompat dialog = new SimpleSearchDialogCompat(Registration01.this, "Year.",
                        "Please enter ..", null, createYear(),
                        new SearchResultListener<SampleModel>() {
                            @Override
                            public void onSelected(BaseSearchDialogCompat dialog,
                                                   SampleModel item, int position) {
                                autoTextYear.setText(item.getTitle());
                                    Calendar calendar = Calendar.getInstance();
                                    int year = calendar.get(Calendar.YEAR);
                                    int old = Integer.parseInt(item.getTitle());
                                    old = year - old;
                                    String str = String.valueOf(old);
                                    textage.setText(str);
                                dialog.dismiss();
                            }
                        });
                dialog.show();
                dialog.getSearchBox().setTypeface(Typeface.SERIF);
            }
        });

        mainEmailAddress.addTextChangedListener(new MyTextWatcher(mainEmailAddress));
        button_Register.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String days,month,years;
                postedby = txtProfileBy.getText().toString().trim();
                subcaste = txtSubCaste.getText().toString().trim();
                subsect = txtSubSect.getText().toString().trim();
                mothertongue = txtmotherton.getText().toString().trim();
                if (!validateEmail()) {
                    validemail1.setVisibility(validemail1.VISIBLE);
                    return;
                }
                emailID = mainEmailAddress.getText().toString().trim();
                passw = txtpassword.getText().toString().trim();
                name = txt_Name.getText().toString().trim();
                name11 = txt_Name.getText().toString().trim();
                othercaste = txt_other.getText().toString().trim();
                mobile = txt_mobiles.getText().toString().trim();

                days = AOTexDD.getText().toString().trim();
                month = autoTexMM.getText().toString().trim();
                years = autoTextYear.getText().toString().trim();
//                age = textage.getText().toString().trim();

                txtcountyCode.getText().toString().trim();
                String st1 =  txtSTDCode.getText().toString().trim();
                String st2 =  txtphoneno.getText().toString().trim();
                phone =st1+"-"+st2;
                address = txtaddress.getText().toString().trim();
                pincode =txtpincode.getText().toString().trim();

                if(emailID != null && !emailID.isEmpty()){
                    if(passw != null && !passw.isEmpty()){
                        if(passw.length() >=6 ){
                        if(name != null && !name.isEmpty()){
                            if(sex != null && !sex.isEmpty()){
                                if(days != null && !days.isEmpty()){
                                    if(month != null && !month.isEmpty()){
                                        if(years != null && !years.isEmpty()){
                                            if(subcaste != null && !subcaste.isEmpty()){
                                                if(subsect != null && !subsect.isEmpty()){
                                                   if(mothertongue != null && !mothertongue.isEmpty()){
                                                      if(mobile != null && !mobile.isEmpty()){
                                                         if(address != null && !address.isEmpty()){
                                                            if(pincode != null && !pincode.isEmpty()){
                                                              if(postedby != null && !postedby.isEmpty()){
                                                                if(chkIos.isChecked()){
                                                                  dob=years.toString().trim()+"-"+monthShow1(month)+"-"+days;
                                                                    try {
                                                                        String dateID = years.toString().trim()+"-"+monthShow1(month)+"-"+days;
                                                                        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
                                                                        Date birthDate = null;
                                                                        birthDate = sdf.parse(dateID);
                                                                        Age age01 = AgeCalculator.calculateAge(birthDate);
                                                                        String ageTotal = String.valueOf(age01);
                                                                        StringTokenizer tokens = new StringTokenizer(ageTotal, "-");
                                                                        age = tokens.nextToken();
                                                                        String second = tokens.nextToken();
                                                                        String thered = tokens.nextToken();
                                                                        mobileNoCheck();
                                                                    } catch (ParseException e) {
                                                                        e.printStackTrace();
                                                                    }

                                                                }else{snackbar = Snackbar.make(v, "Accept Terms & Conditions..!", Snackbar.LENGTH_LONG);
                                                                snackbar.show();}
                                                              }else{snackbar = Snackbar.make(v, "Plese Select Profile Created by ...!", Snackbar.LENGTH_LONG);
                                                               snackbar.show();}
                                                            }else{snackbar = Snackbar.make(v, "Plese enter your city Pincode..!", Snackbar.LENGTH_LONG);
                                                             snackbar.show();}
                                                         }else{snackbar = Snackbar.make(v, "Plese enter Contact Address..!", Snackbar.LENGTH_LONG);
                                                          snackbar.show();}
                                                        }else{snackbar = Snackbar.make(v, "Plese Enter Mobile No ...!", Snackbar.LENGTH_LONG);
                                                         snackbar.show();}
                                                      }else{snackbar = Snackbar.make(v, "Plese Select "+ getResources().getString(R.string.hint_mothertone), Snackbar.LENGTH_LONG);
                                                       snackbar.show();}
                                                    }else{snackbar = Snackbar.make(v, "Plese Select "+getResources().getString(R.string.hint_userSubSect), Snackbar.LENGTH_LONG);
                                                      snackbar.show();}
                                                  }else{snackbar = Snackbar.make(v, "Plese Select "+getResources().getString(R.string.hint_usersubcaste), Snackbar.LENGTH_LONG);
                                                  snackbar.show();}
                                        }else{snackbar = Snackbar.make(v, "Plese Select Date of Birth..!", Snackbar.LENGTH_LONG);
                                            snackbar.show();}
                                    }else{snackbar = Snackbar.make(v, "Plese Select Date of Birth..!", Snackbar.LENGTH_LONG);
                                        snackbar.show();}
                                }else{snackbar = Snackbar.make(v, "Plese Select Date of Birth..!", Snackbar.LENGTH_LONG);
                                    snackbar.show();}
                            }else{snackbar = Snackbar.make(v, "Plese Select Your Gender ...!", Snackbar.LENGTH_LONG);
                                snackbar.show();}
                        }else{snackbar = Snackbar.make(v, "Plese Enter Your Name ...!", Snackbar.LENGTH_LONG);
                            snackbar.show();
                            txt_Name.requestFocus();}
                        }else{snackbar = Snackbar.make(v, "PassWord should be  of minimum 6 characters ...!", Snackbar.LENGTH_LONG);
                            snackbar.show();
                            txtpassword.requestFocus();}
                    }else{snackbar = Snackbar.make(v, "Plese Enter PassWord ...!", Snackbar.LENGTH_LONG);
                        snackbar.show();
                        txtpassword.requestFocus();}
                }else{snackbar = Snackbar.make(v, "Plese Enter Email Id ...!", Snackbar.LENGTH_LONG);
                    snackbar.show();
                    mainEmailAddress.requestFocus();}

            }
        });

        txtemailcheeck.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                emailID = mainEmailAddress.getText().toString();
                if(emailID != null && !emailID.isEmpty()){
                   new Createmailcheeck().execute();
                }

            }
        });

        String sourceString = "Please tick this box to indicate that you have read and agree to the &nbsp;<b>" + "<font color='red'><u>Terms &amp; Conditions</u></font>" + "</b>&nbsp; of Service. " ;
        txttermscond.setText(Html.fromHtml(sourceString));

        txttermscond.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(Registration01.this, TermsConditionsActivity.class);
                startActivity(intent);

            }
        });

    }
    private class Createmailcheeck extends AsyncTask<Void, Void, Void> {
        @Override
        protected void onPreExecute() {
            super.onPreExecute();
            showProgressDialog();
        }
        @Override
        protected Void doInBackground(Void... voids) {
            try{
                HttpHandler sh = new HttpHandler();

                emailID = URLEncoder.encode(emailID, "utf-8");

                String url_01 = Api.App_URL+"checkemail.php?emailid="+emailID;
                String  jsonStr = sh.makeServiceCall(url_01);
                Log.d("Create Response", jsonStr.toString());
                if (jsonStr != null) {
                    try {
                        JSONObject jsonObj1 = new JSONObject(jsonStr);
                        if (jsonObj1.has("message")) {
                            if (!jsonObj1.isNull("message")) {
                                message = jsonObj1.getString("message");
                            }else{
                                message="";
                            }
                        }else{
                            message="";
                        }
                    } catch (final Exception e) {
                        Log.e(TAG, "server busy : " + e.getMessage());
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
            if (Registration01.this.isDestroyed()) {
                return;
            }
            dismissProgressDialog();
            if(message.equals("This Email Id Already Exit")){
                final BottomSheetDialog dialog = new BottomSheetDialog(Registration01.this);
                dialog.setContentView(R.layout.bottomdialogbox);
                dialog.setCancelable(true);
                TextView txt_messges = (TextView) dialog.findViewById(R.id.txt_messges);
                txt_messges.setText("You are already a member of Anuraga Matrimony. Please call\n" +
                        "back on 8105626363 for your Login Details.");
                CardView crdSubmit =(CardView)dialog.findViewById(R.id.declineButton);
                crdSubmit.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public void onClick(View view) {
                        dialog.dismiss();
                    }
                });
                dialog.show();
            }else{
                final BottomSheetDialog dialog = new BottomSheetDialog(Registration01.this);
                dialog.setContentView(R.layout.bottomdialogbox);
                dialog.setCancelable(true);
                TextView txt_messges = (TextView) dialog.findViewById(R.id.txt_messges);
                txt_messges.setText("Available !!!  \n Continue to Register");
                CardView crdSubmit =(CardView)dialog.findViewById(R.id.declineButton);
                crdSubmit.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public void onClick(View view) {
                        txtpassword.requestFocus();
                        dialog.dismiss();
                    }
                });
                dialog.show();
            }

        }
    }

//    @Override
//    public boolean onKeyDown(int keyCode, KeyEvent event) {
//        //Handle the back button
//        if(keyCode == KeyEvent.KEYCODE_BACK) {
//            new AlertDialog.Builder(this)
//                    .setIcon(R.drawable.ic_warning_black_24dp)
//                    .setTitle(R.string.app_name)
//                    .setMessage("Profile Not Completed, Do you want to quit..   ")
//                    .setPositiveButton("Yes", new DialogInterface.OnClickListener() {
//
//                        @Override
//                        public void onClick(DialogInterface dialog, int which) {
//                           onBackPressed();
//                        }
//                    })
//                    .setNegativeButton("No", null)
//                    .show();
//
//            return true;
//        }
//        else {
//            return super.onKeyDown(keyCode, event);
//        }
//
//    }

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
                @Override
                public void onClick(View v) {
                    onBackPressed();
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


    public void mobileNoCheck(){
        String no = txt_mobiles.getText().toString().trim();
        if(isValidPhone(no.toString())){
            if(no.length() >= 10 && no.length() <= 14){
                new CreateNewReg().execute();
            }else{
                if(no == null ){
                    Toast.makeText(getApplicationContext(), "Plese Enter  Mobile No...!", Toast.LENGTH_LONG).show();
                    txt_mobiles.requestFocus();
                }else {
                    Toast.makeText(getApplicationContext(), "Plese Enter Vaild Mobile No...!", Toast.LENGTH_LONG).show();
                    txt_mobiles.requestFocus();
                }
            }
        }else {
            txt_mobiles.requestFocus();
            final BottomSheetDialog dialog = new BottomSheetDialog(Registration01.this);
            dialog.setContentView(R.layout.bottomdialogbox);
            dialog.setCancelable(true);
            TextView txt_messges = (TextView) dialog.findViewById(R.id.txt_messges);
            txt_messges.setText("Phone number is not valid");
            CardView crdSubmit =(CardView)dialog.findViewById(R.id.declineButton);
            crdSubmit.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View view) {
                    txt_mobiles.requestFocus();
                    dialog.dismiss();
                }
            });
            dialog.show();
//            Toast.makeText(getApplicationContext(),"Phone number is not valid",Toast.LENGTH_SHORT).show();
        }
    }
    public boolean isValidPhone(CharSequence phone) {
        if (TextUtils.isEmpty(phone)) {
            return false;
        } else {
            return android.util.Patterns.PHONE.matcher(phone).matches();
        }
    }
    private class CreateNewReg extends AsyncTask<Void, Void, Void> {
        @Override
        protected void onPreExecute() {
            super.onPreExecute();
            showProgressDialog();
        }
        @Override
        protected Void doInBackground(Void... voids) {
            try{
                HttpHandler sh = new HttpHandler();

                emailID = URLEncoder.encode(emailID, "utf-8");passw = URLEncoder.encode(passw, "utf-8");
                name = URLEncoder.encode(name, "utf-8");sex = URLEncoder.encode(sex, "utf-8");
                subsect = URLEncoder.encode(subsect, "utf-8");subcaste = URLEncoder.encode(subcaste, "utf-8");
                mothertongue = URLEncoder.encode(mothertongue, "utf-8");othercaste = URLEncoder.encode(othercaste, "utf-8");
                mobile = URLEncoder.encode(mobile, "utf-8");postedby = URLEncoder.encode(postedby, "utf-8");
                phone = URLEncoder.encode(phone, "utf-8");
                pincode = URLEncoder.encode(pincode, "utf-8");
                address = URLEncoder.encode(address, "utf-8");
                dob = URLEncoder.encode(dob, "utf-8");
                age = URLEncoder.encode(age, "utf-8");

                String url_01 = Api.App_URL+ ApiClass.url_reg01+emailID+"&passw="+passw+"&name="+name+"&sex="+sex+"&subcaste="+subcaste+
                        "&subsect="+subsect+"&othercaste="+othercaste+"&mothertongue="+mothertongue+"&mobile="+mobile+"&phone="+phone+
                        "&address="+address+"&pincode="+pincode+"&dob="+dob+"&age="+age+"&postedby="+postedby;
                String  jsonStr = sh.makeServiceCall(url_01);
                Log.d("Create Response", jsonStr.toString());
                if (jsonStr != null) {
                    try {
                        JSONObject jsonObj1 = new JSONObject(jsonStr);
                        if (jsonObj1.has("uniqID")) {
                            if (!jsonObj1.isNull("uniqID")) {
                                uniqID = jsonObj1.getString("uniqID");
                            }else{
                                uniqID="";
                            }
                        }else{
                            uniqID="";
                        }
                        if (jsonObj1.has("emailID")) {
                            if (!jsonObj1.isNull("emailID")) {
                                emailID = jsonObj1.getString("emailID");
                            }else{
                                emailID="";
                            }
                        }else{
                            emailID="";
                        }
                    } catch (final Exception e) {
                        Log.e(TAG, "server busy : " + e.getMessage());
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
            if (Registration01.this.isDestroyed()) {
                return;
            }
            dismissProgressDialog();
            if(uniqID != null && !uniqID.isEmpty() && emailID != null && !emailID.isEmpty()){
                saveLoginDetails(uniqID, emailID);

                final BottomSheetDialog dialog = new BottomSheetDialog(Registration01.this);
                dialog.setContentView(R.layout.wellcomebottomdialogbox);
                dialog.setCancelable(true);
                TextView txt_messges = (TextView) dialog.findViewById(R.id.txt_messges);
                txt_messges.setText("Dear "+name11);
                CardView crdSubmit =(CardView)dialog.findViewById(R.id.declineButton);
                crdSubmit.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public void onClick(View view) {
                        Intent intent = new Intent(Registration01.this,PersonalDetails02.class);
                        startActivity(intent);
                        finish();
                        dialog.dismiss();
                    }
                });
                dialog.show();




//                final Dialog dialog = new Dialog(Registration01.this, R.style.theme_dialog);
//                dialog.requestWindowFeature(Window.FEATURE_NO_TITLE);
//                dialog.setCancelable(false);
//                dialog.setContentView(R.layout.dialogboxsendmessges1);
//                TextView txtnameview =(TextView)dialog.findViewById(R.id.txtnameview);
//                ImageView crdSubmit = (ImageView) dialog.findViewById(R.id.declineButton);
//                crdSubmit.setVisibility(crdSubmit.GONE);
//                TextView txtsendbtn =(TextView)dialog.findViewById(R.id.txtsendbtn);
//                LinearLayout lit =(LinearLayout)dialog.findViewById(R.id.lit);
//                lit.setVisibility(lit.GONE);
//                final EditText txtmobilenos =(EditText)dialog.findViewById(R.id.txtmobilenos);
//                txtmobilenos.setText(mobile);
//                crdSubmit.setOnClickListener(new View.OnClickListener() {
//                    @Override
//                    public void onClick(View view) {
//                        dialog.dismiss();
//                    }
//                });
//                txtsendbtn.setOnClickListener(new View.OnClickListener() {
//                    @Override
//                    public void onClick(View v) {
//                        mobilenovier = txtmobilenos.getText().toString().trim();
//                        if(mobilenovier != null && !mobilenovier.isEmpty()){
//                            new Profile_sendotp().execute();
//                            dialog.dismiss();
//                        }else{
//                            txtmobilenos.requestFocus();
//                        }
//
//                    }
//                });
//
//                Window window = dialog.getWindow();
//                window.setLayout(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT);
//                dialog.show();
//                final Dialog dialog = new Dialog(Registration01.this, R.style.theme_dialog);
//                dialog.setContentView(R.layout.registrationdialogbox);
//                dialog.setTitle(R.string.app_name);
//                TextView text = (TextView) dialog.findViewById(R.id.textId);
//                text.setText(uniqID);
//                TextView text1 = (TextView) dialog.findViewById(R.id.textEmail);
//                text1.setText(emailID);
//                TextView textpass = (TextView) dialog.findViewById(R.id.textpass);
//                String st = txtpassword.getText().toString();
//                textpass.setText(st);
//                CardView declineButton = (CardView) dialog.findViewById(R.id.declineButton);
//                declineButton.setOnClickListener(new View.OnClickListener() {
//                    @Override
//                    public void onClick(View v) {
//                        saveLoginDetails(uniqID, emailID);
//                        Intent intent = new Intent(Registration01.this,PersonalDetails02.class);
//                        startActivity(intent);
//                        dialog.dismiss();
//                        finish();
//                    }
//                });
//                Window window = dialog.getWindow();
//                window.setLayout(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT);
//                dialog.show();
            }else{
                final BottomSheetDialog dialog = new BottomSheetDialog(Registration01.this);
                dialog.setContentView(R.layout.bottomdialogbox);
                dialog.setCancelable(true);
                TextView txt_messges = (TextView) dialog.findViewById(R.id.txt_messges);
                txt_messges.setText("You are already a registered member... ");
                CardView crdSubmit =(CardView)dialog.findViewById(R.id.declineButton);
                crdSubmit.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public void onClick(View view) {
                        txt_mobiles.requestFocus();
                        dialog.dismiss();
                    }
                });
                dialog.show();
            }

        }
    }

    private void saveLoginDetails(String uniqID, String emailID) {
        new PrefManager(this).saveLoginDetails(uniqID, emailID);
    }


    private ArrayList<SampleModel> createProfileBy(){
        ArrayList<SampleModel> items = new ArrayList<>();
        String[] number;
        number = getResources().getStringArray(R.array.sp_ProfileBy);
        for (int i = 0;i<number.length; i++){
            items.add(new SampleModel(number[i]));
        }
        return items;
    }

    private ArrayList<SampleModel> createsubcaste(){
        ArrayList<SampleModel> items = new ArrayList<>();
        for (int i = 0;i<arr_religion.size(); i++){
            items.add(new SampleModel(arr_religion.get(i)));
           Log.e("arr_religion",arr_religion.get(i) + "i=" +i );
//           Log.e("item", String.valueOf(items.remove(i)));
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
    private ArrayList<SampleModel> createDay(){
        ArrayList<SampleModel> items = new ArrayList<>();

        String[] number;
        number = getResources().getStringArray(R.array.day);

        for (int i = 0;i<number.length; i++){
            items.add(new SampleModel(number[i]));
        }
        return items;
    }

    private ArrayList<SampleModel> createMonth(){
        ArrayList<SampleModel> items = new ArrayList<>();

        String[] number;
        number = getResources().getStringArray(R.array.month);

        for (int i = 0;i<number.length; i++){
            items.add(new SampleModel(number[i]));
        }
        return items;
    }
    private ArrayList<SampleModel> createYear(){
//        Commented by VN 27May2024
//        ArrayList<SampleModel> items = new ArrayList<>();
//
//        String[] number;
//        number = getResources().getStringArray(R.array.year);
//
//        for (int i = 0;i<number.length; i++){
//            items.add(new SampleModel(number[i]));
//        }
//        return items;
//        Ends Here..
//        New code Starts Here
        ArrayList<SampleModel> items = new ArrayList<>();

        Calendar calendar = Calendar.getInstance();
        int currentYear = calendar.get(Calendar.YEAR);
        int startYear = currentYear - 70; // Example: Past 70 years
        int endYear = currentYear -19;   // Example: till current-19  years
//populate in desc order of year
        for (int year = endYear; year >= startYear; year--){
            items.add(new SampleModel(String.valueOf(year)));
        }
        return items;
    }

    private class Get_subcaste extends AsyncTask<Void, Void, Void> {
        @Override
        protected void onPreExecute() {
            super.onPreExecute();
            showProgressDialog();
        }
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
                        Log.e("CasteList: ", String.valueOf(c1));
//                        Remove Any from subcaste added if condition only 2 nov ===>
                        if (!c1.getString("Religion").equals("Any")) {
//                            End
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
            if (Registration01.this.isDestroyed()) {
                return;
            }
            dismissProgressDialog();
            try {
                Intent googlePicker = AccountPicker.newChooseAccountIntent(null, null, new String[]{GoogleAuthUtil.GOOGLE_ACCOUNT_TYPE}, true, null, null, null, null);
                startActivityForResult(googlePicker, REQUEST_CODE_EMAIL);
            }catch(Exception e)
            {
                Log.i("Exception", "Exception:" + e);
            }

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
//                            Remove Any from subsect add only if condition 2 nov ====>
                           if (!c1.getString("Caste").equals("Any")) {
//                               End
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
            if (Registration01.this.isDestroyed()) {
                return;
            }
            dismissProgressDialog();

        }
    }


    private void showProgressDialog() {
        if (pDialog == null) {
            pDialog = new ProgressDialog(Registration01.this);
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

    private  boolean checkAndRequestPermissions() {

        int internet = ContextCompat.checkSelfPermission(this, Manifest.permission.INTERNET);
        int camera = ContextCompat.checkSelfPermission(this, android.Manifest.permission.CAMERA);
        int storage = ContextCompat.checkSelfPermission(this, android.Manifest.permission.WRITE_EXTERNAL_STORAGE);
        int loc = ContextCompat.checkSelfPermission(this, android.Manifest.permission.ACCESS_COARSE_LOCATION);
        int loc2 = ContextCompat.checkSelfPermission(this, android.Manifest.permission.ACCESS_FINE_LOCATION);
        int per01 = ContextCompat.checkSelfPermission(this, android.Manifest.permission.ACCESS_NETWORK_STATE);
        int per04 = ContextCompat.checkSelfPermission(this, android.Manifest.permission.READ_EXTERNAL_STORAGE);
        int per05 = ContextCompat.checkSelfPermission(this, android.Manifest.permission.GET_ACCOUNTS);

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
        if (per01 != PackageManager.PERMISSION_GRANTED) {
            listPermissionsNeeded.add(android.Manifest.permission.ACCESS_NETWORK_STATE);
        }
        if (per04 != PackageManager.PERMISSION_GRANTED) {
            listPermissionsNeeded.add(android.Manifest.permission.READ_EXTERNAL_STORAGE);
        }
        if (per05 != PackageManager.PERMISSION_GRANTED) {
            listPermissionsNeeded.add(android.Manifest.permission.GET_ACCOUNTS);
        }
        if (!listPermissionsNeeded.isEmpty())
        {
            ActivityCompat.requestPermissions(this,listPermissionsNeeded.toArray
                    (new String[listPermissionsNeeded.size()]),REQUEST_ID_MULTIPLE_PERMISSIONS);
            return false;
        }
        requestStoragePermission();
        return true;
    }
    private void requestStoragePermission() {
        if (ContextCompat.checkSelfPermission(Registration01.this, Manifest.permission.READ_EXTERNAL_STORAGE) == PackageManager.PERMISSION_GRANTED)
            return;
        if (ActivityCompat.shouldShowRequestPermissionRationale(Registration01.this, Manifest.permission.READ_EXTERNAL_STORAGE)) {
        }
        ActivityCompat.requestPermissions(Registration01.this, new String[]{Manifest.permission.READ_EXTERNAL_STORAGE}, STORAGE_PERMISSION_CODE);
    }
    @Override
    public void onRequestPermissionsResult(int requestCode, @NonNull String[] permissions, @NonNull int[] grantResults) {
        super.onRequestPermissionsResult(requestCode, permissions, grantResults);
        if (requestCode == STORAGE_PERMISSION_CODE) {
            if (grantResults.length > 0 && grantResults[0] == PackageManager.PERMISSION_GRANTED) {
                Toast.makeText(Registration01.this, "Permission granted now you can read the storage", Toast.LENGTH_LONG).show();
            } else {
                Toast.makeText(Registration01.this, "Oops you just denied the permission", Toast.LENGTH_LONG).show();
            }
        }
    }

    protected void onActivityResult(final int requestCode, final int resultCode,
                                    final Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode == REQUEST_CODE_EMAIL && resultCode == RESULT_OK) {
            String accountName = data.getStringExtra(AccountManager.KEY_ACCOUNT_NAME);
            mainEmailAddress.setText(accountName);
        }
    }

    private void doTheAutoRefresh() {
        handler.postDelayed(new Runnable() {
            @Override
            public void run() {
                doTheAutoRefresh();

            }
        }, 1000);
    }
    public String monthShow1(String mont){

        String mo1 = mont;
        if(mo1.equals("Jan")){
            mo1="01";
        }else if(mo1.equals("Feb")){
            mo1="02";
        }else if(mo1.equals("Mar")){
            mo1="03";
        }
        else if(mo1.equals("Apr")){
            mo1="04";
        }
        else if(mo1.equals("May")){
            mo1="05";
        }
        else if(mo1.equals("Jun")){
            mo1="06";
        }
        else if(mo1.equals("Jul")){
            mo1="07";
        }
        else if(mo1.equals("Aug")){
            mo1="08";
        }
        else if(mo1.equals("Sep")){
            mo1="09";
        }
        else if(mo1.equals("Oct")){
            mo1="10";
        }
        else if(mo1.equals("Nov")){
            mo1="11";
        }
        else if(mo1.equals("Dec")){
            mo1="12";
        }
        return mo1;

    }
    private class Profile_sendotp extends AsyncTask<Void, Void, Void> {
        @Override
        protected void onPreExecute() {
            super.onPreExecute();
            showProgressDialog();
        }
        @Override
        protected Void doInBackground(Void... voids) {
            try{

                HttpHandler sh = new HttpHandler();
                String url_01 ="https://www.anuragamatrimony.com/json/pages/mobile_verify_sms.php?uniqID="+uniqID+"&mobileno="+mobilenovier;
                String  jsonStr = sh.makeServiceCall(url_01);
                Log.d("Create Response", jsonStr.toString());
                JSONObject jsonObj = new JSONObject(jsonStr);
                if (jsonObj != null) {
                    if (jsonObj.has("message")) {
                        if (!jsonObj.isNull("message")) {
                            messageSendotp = jsonObj.getString("message");
                        } else {
                            messageSendotp = "";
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
            if (Registration01.this.isDestroyed()) {
                return;
            }
            dismissProgressDialog();
            if(messageSendotp.equals("Success")){
                mobilenovier="";
                final Dialog dialog = new Dialog(Registration01.this, R.style.theme_dialog);
                dialog.requestWindowFeature(Window.FEATURE_NO_TITLE);
                dialog.setCancelable(false);
                dialog.setContentView(R.layout.dialogboxsendmessges2);
                ImageView crdSubmit = (ImageView) dialog.findViewById(R.id.declineButton);
                TextView txtsendbtn =(TextView)dialog.findViewById(R.id.txtotp);
                final EditText txtOTP =(EditText)dialog.findViewById(R.id.txtOTP);
                crdSubmit.setVisibility(crdSubmit.GONE);
                crdSubmit.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public void onClick(View view) {
                        dialog.dismiss();
                    }
                });
                txtsendbtn.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public void onClick(View v) {
                        mobilenovier = txtOTP.getText().toString().trim();
                        if(mobilenovier != null && !mobilenovier.isEmpty()){
                            new Profile_sendotp1().execute();
                            dialog.dismiss();
                        }else{
                            txtOTP.requestFocus();
                        }
                    }
                });
                Window window = dialog.getWindow();
                window.setLayout(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT);
                dialog.show();

            }else{

            }
        }
    }
    private class Profile_sendotp1 extends AsyncTask<Void, Void, Void> {
        @Override
        protected void onPreExecute() {
            super.onPreExecute();
            showProgressDialog();
        }
        @Override
        protected Void doInBackground(Void... voids) {
            try{
                messageSendotp ="";
                HttpHandler sh = new HttpHandler();
                uniqID = URLEncoder.encode(uniqID, "utf-8");
                String url_01 ="https://www.anuragamatrimony.com/json/pages/mobile_otp_verify.php?uniqID="+uniqID+"&otp="+mobilenovier;
                String  jsonStr = sh.makeServiceCall(url_01);
                Log.d("Create Response", jsonStr.toString());
                JSONObject jsonObj = new JSONObject(jsonStr);
                if (jsonObj != null) {
                    if (jsonObj.has("message")) {
                        if (!jsonObj.isNull("message")) {
                            messageSendotp = jsonObj.getString("message");
                        } else {
                            messageSendotp = "";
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
            if (Registration01.this.isDestroyed()) {
                return;
            }
            dismissProgressDialog();
            if(messageSendotp.equals("Success")){
                final BottomSheetDialog dialog = new BottomSheetDialog(Registration01.this);
                dialog.setContentView(R.layout.wellcomebottomdialogbox);
                dialog.setCancelable(true);
                TextView txt_messges = (TextView) dialog.findViewById(R.id.txt_messges);
                txt_messges.setText("Dear "+name11);
                CardView crdSubmit =(CardView)dialog.findViewById(R.id.declineButton);
                crdSubmit.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public void onClick(View view) {
                        Intent intent = new Intent(Registration01.this,PersonalDetails02.class);
                        startActivity(intent);
                        finish();
                        dialog.dismiss();
                    }
                });
                dialog.show();

            }else{
                mobilenovier="";
                final Dialog dialog = new Dialog(Registration01.this, R.style.theme_dialog);
                dialog.requestWindowFeature(Window.FEATURE_NO_TITLE);
                dialog.setCancelable(false);
                dialog.setContentView(R.layout.dialogboxsendmessges2);
                ImageView crdSubmit = (ImageView) dialog.findViewById(R.id.declineButton);
                TextView txtsendbtn =(TextView)dialog.findViewById(R.id.txtotp);
                TextView txtotp1 =(TextView)dialog.findViewById(R.id.txtotp1);
                txtotp1.setText(messageSendotp);
                final EditText txtOTP =(EditText)dialog.findViewById(R.id.txtOTP);

                crdSubmit.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public void onClick(View view) {
                        dialog.dismiss();
                    }
                });
                txtsendbtn.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public void onClick(View v) {
                            dialog.dismiss();

                    }
                });

                Window window = dialog.getWindow();
                window.setLayout(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT);
                dialog.show();

            }

        }
    }
    private String parseCode(String message) {
        Pattern p = Pattern.compile("\\b\\d{4}\\b");
        Matcher m = p.matcher(message);
        String code = "";
        while (m.find()) {
            code = m.group(0);
        }
        return code;
    }


    private class MyTextWatcher implements TextWatcher {

        private View view;

        private MyTextWatcher(View view) {
            this.view = view;
        }

        public void beforeTextChanged(CharSequence charSequence, int i, int i1, int i2) {
        }

        public void onTextChanged(CharSequence charSequence, int i, int i1, int i2) {
        }

        public void afterTextChanged(Editable editable) {
            int id = view.getId();
            if (id == R.id.mainEmailAddress) {
                validateEmail();
            }
        }

    }
    private boolean validateEmail() {
        String email = mainEmailAddress.getText().toString().trim();
        if (email.isEmpty() || !isValidEmail(email)) {
            requestFocus(mainEmailAddress);
            requestFocus(validemail1);
//            validemail1.setVisibility(validemail1.VISIBLE);
            return false;
       } else {
//            txtviewEmail.setVisibility(txtviewEmail.GONE);
        }
        return true;
    }
    private static boolean isValidEmail(String email) {
        return !TextUtils.isEmpty(email) && android.util.Patterns.EMAIL_ADDRESS.matcher(email).matches();
    }
    private void requestFocus(View view) {
        if (view.requestFocus()) {
            getWindow().setSoftInputMode(WindowManager.LayoutParams.SOFT_INPUT_STATE_ALWAYS_VISIBLE);
        }
    }
}