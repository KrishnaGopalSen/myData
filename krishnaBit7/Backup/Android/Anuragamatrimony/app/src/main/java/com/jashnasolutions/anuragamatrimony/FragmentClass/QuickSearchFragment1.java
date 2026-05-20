package com.jashnasolutions.anuragamatrimony.FragmentClass;

import android.annotation.SuppressLint;
import android.app.Dialog;
import android.app.ProgressDialog;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.graphics.Typeface;
import android.os.AsyncTask;
import android.os.Bundle;
import androidx.annotation.Nullable;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.google.android.material.snackbar.Snackbar;
import androidx.fragment.app.Fragment;
import androidx.cardview.widget.CardView;

import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.AdapterView;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.ListView;
import android.widget.TextView;

import com.jashnasolutions.anuragamatrimony.Adpterpackage.CountryLivingAdapter;
import com.jashnasolutions.anuragamatrimony.Adpterpackage.EduAdapter;
import com.jashnasolutions.anuragamatrimony.Adpterpackage.EmployeinAdapter;
import com.jashnasolutions.anuragamatrimony.Adpterpackage.MaritalStatusAdapter;
import com.jashnasolutions.anuragamatrimony.Adpterpackage.OccuptionAdapter;
import com.jashnasolutions.anuragamatrimony.Adpterpackage.StarAdapter;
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
import com.jashnasolutions.anuragamatrimony.HelperClass.Star_list;
import com.jashnasolutions.anuragamatrimony.HelperClass.SubCaste;
import com.jashnasolutions.anuragamatrimony.HelperClass.SubSectCaste;
import com.jashnasolutions.anuragamatrimony.HelperClass.USERDATALogOut;
import com.jashnasolutions.anuragamatrimony.HomePackage.SearchResultActivity;
import com.jashnasolutions.anuragamatrimony.LoginPackage.LoginActivity;
import com.jashnasolutions.anuragamatrimony.R;

import org.json.JSONArray;
import org.json.JSONObject;

import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.Collections;

import ir.mirrajabi.searchdialog.SimpleSearchDialogCompat;
import ir.mirrajabi.searchdialog.core.BaseSearchDialogCompat;
import ir.mirrajabi.searchdialog.core.SearchResultListener;

import static android.content.ContentValues.TAG;

public class QuickSearchFragment1 extends Fragment {


    private Context context;
    private Snackbar snackbar;
    private ProgressDialog pDialog;
    SharedPreferences pref;
    SharedPreferences.Editor editor;
    JSONParser jsonParserc = new JSONParser();
    private String uniqID,userdataID,name,age,sex,sub_Caste,mtongue,sub_Sect,photo,photo1,photo2,dob,lastlogin,membertype,dop,gotra="";
    private String uSsex="",uSmstatus="",uSchild="",uSagefrom="",uSageto="",uSheightfr="1",uSheightto="25",uSspecialcase="",uSreligion="",uScaste="",uSqualification="",
            uSoccupation="",uSCountry="",uSstar="",uSemployedin="",uSgotra ="",uSphoto="",uSparameater="",uSkeyword="",uSpage="1";

    private String uSsex1="",uSmstatus1="",uSchild1="",uSagefrom1="",uSageto1="",uSheightfr1="1",uSheightto1="25",uSspecialcase1="",uSreligion1="",uScaste1="",uSqualification1="",
            uSoccupation1="",uSCountry1="",uSstar1="",uSemployedin1="",uSgotra1 ="",uSphoto1="",uSparameater1="",uSkeyword1="";

    private EditText txtgender,txtMinimum,txtMaximum,txtHeightTo,txtHeightFrom,txtSubCaste,txtSubSect,txtMarital_Status;
    private EditText txt_education,txt_Occuption,txt_Employed,txt_CountryLivingin,txtstar,txtchildStus;
    private CheckBox chkIos,chkGotra;
    private LinearLayout linearchild;
    private TextView button_Search,txtphy_status,button_Save_Search;
    private int miniAge,maxAge;

    private int textlength=0;
    private ArrayList<String> arr_sort= new ArrayList<String>();
    ArrayList<String> itemAge = new ArrayList<>();
    private ArrayList<String> h_no= new ArrayList<String>();
    private ArrayList<String> h_text= new ArrayList<String>();
    private ArrayList<String> h_no1= new ArrayList<String>();
    private ArrayList<String> h_text1= new ArrayList<String>();
    private ArrayList<String> arr_rid= new ArrayList<String>();
    private ArrayList<String> arr_religion= new ArrayList<String>();
    private ArrayList<String> arr_CasteId= new ArrayList<String>();
    private ArrayList<String> arr_Caste= new ArrayList<String>();
    private ArrayList<String> arr_cid= new ArrayList<String>();
    private ArrayList<String> arr_countryname= new ArrayList<String>();

    ArrayList<SubCaste>   sub_CasteR;
    ArrayList<SubSectCaste>   subsect;
    ArrayList<MaritalStatus>   marital_Status;
    ArrayList<EmployedIn>   employe_id;
    ArrayList<Edu_Occupational>   marital_Edu;
    ArrayList<Star_list>   list_Star;
    ArrayList<Occ_Occupational>   marital_Occut;
    ArrayList<Country_Living_In>   country_Livingin;
    MaritalStatusAdapter maritalAdapter = null;
    EduAdapter eduAdapter = null;
    StarAdapter starAdapter = null;
    OccuptionAdapter occupAdapter = null;
    EmployeinAdapter emploAdapter = null;
    CountryLivingAdapter countryAdapter = null;
    SubCasteAdapter subCasteAdapter = null;
    SubsectAdapter subsectAdapter = null;

    StringBuffer respoMstatus,respoEdu,respoOccu,respoEmp,respoCountry,respoSubcaste,respoSubsect,respoStar;
    private String castID,message;
    int toheight,formheight;
    private String member_idS;
    //    added by VN 27-june
    private ArrayList<String> arr_list= new ArrayList<String>();
    private ArrayList<String> arr_list1= new ArrayList<String>();
    //    ends..
    public QuickSearchFragment1() {
    }

    @Override
    public void onAttach(Context context) {
        super.onAttach(context);
        this.context = context;
    }

    @Nullable
    @Override
    public View onCreateView(LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        return inflater.inflate(R.layout.quicksearchfragment1, container, false);
    }

    @Override
    public void onViewCreated(View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
        loadListView(view);
    }

    private void loadListView(final View view_layout) {
        try {
            pref = getActivity().getSharedPreferences("LoginDetails", Context.MODE_PRIVATE);
            editor = pref.edit();
            uniqID = pref.getString("uniq_ID", null);
            if(uniqID != null && !uniqID.isEmpty()){
                new Profile_View().execute();
            }else{
                getActivity().getSupportFragmentManager().popBackStack();
            }

            txtgender =(EditText)view_layout.findViewById(R.id.txtgender);
            txtMinimum =(EditText)view_layout.findViewById(R.id.txtMinimum);
            txtMaximum =(EditText)view_layout.findViewById(R.id.txtMaximum);
            txtHeightTo =(EditText)view_layout.findViewById(R.id.txtHeightTo);
            txtHeightFrom =(EditText)view_layout.findViewById(R.id.txtHeightFrom);
            txtSubCaste =(EditText)view_layout.findViewById(R.id.txtSubCaste);
            txtSubSect =(EditText)view_layout.findViewById(R.id.txtSubSect);
            txtMarital_Status =(EditText)view_layout.findViewById(R.id.txtMarital_Status);
            txt_education =(EditText)view_layout.findViewById(R.id.txt_education);
            txt_Occuption =(EditText)view_layout.findViewById(R.id.txt_Occuption);
            txt_Employed =(EditText)view_layout.findViewById(R.id.txt_Employed);
            txt_CountryLivingin =(EditText)view_layout.findViewById(R.id.txt_CountryLivingin);
            txtstar =(EditText)view_layout.findViewById(R.id.txtstar);
            txtchildStus =(EditText)view_layout.findViewById(R.id.txtchildStus);
            linearchild =(LinearLayout)view_layout.findViewById(R.id.linearchild);
            chkIos  =(CheckBox)view_layout.findViewById(R.id.chkIos);
            chkGotra =(CheckBox)view_layout.findViewById(R.id.chkGotra);
            button_Search =(TextView)view_layout.findViewById(R.id.button_Search);
            txtphy_status =(TextView)view_layout.findViewById(R.id.txtphy_status);
            button_Save_Search =(TextView)view_layout.findViewById(R.id.button_Save_Search);

            linearchild.setVisibility(linearchild.GONE);



            marital_Status = new ArrayList<>();
            marital_Edu = new ArrayList<>();
            list_Star = new ArrayList<>();
            marital_Occut = new ArrayList<>();
            employe_id = new ArrayList<>();
            country_Livingin = new ArrayList<>();
            sub_CasteR = new ArrayList<>();
            subsect  = new ArrayList<>();
            new education().execute();//Added by VN 27june for education.php
            txtphy_status.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    SimpleSearchDialogCompat dialog = new SimpleSearchDialogCompat(getActivity(), getResources().getString(R.string.hint_PhysicalStatus),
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

            txtchildStus.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {

                    SimpleSearchDialogCompat dialog = new SimpleSearchDialogCompat(getActivity(), getResources().getString(R.string.hint_havechild),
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

            txtMinimum.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    SimpleSearchDialogCompat dialog = new SimpleSearchDialogCompat(getActivity(), getResources().getString(R.string.hint_Minimum),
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
                    SimpleSearchDialogCompat dialog = new SimpleSearchDialogCompat(getActivity(), getResources().getString(R.string.hint_Maximum),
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

            txtHeightTo.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    SimpleSearchDialogCompat dialog = new SimpleSearchDialogCompat(getActivity(), "Select Height.",
                            "Please enter ..", null, hirghtto(),
                            new SearchResultListener<SampleModel>() {
                                @Override
                                public void onSelected(BaseSearchDialogCompat dialog,
                                                       SampleModel item, int position) {
                                    toheight =position + 1;
//                                    txtHeightTo.setText(item.getTitle());
//                                    uSheightfr = String.valueOf(toheight);
                                    formheight = Integer.parseInt(uSheightto);
                                    if(formheight < toheight){
                                        final BottomSheetDialog dialog1 = new BottomSheetDialog(getActivity());
                                        dialog1.setContentView(R.layout.bottomdialogbox);
                                        dialog1.setCancelable(true);
                                        TextView txt_messges = (TextView) dialog1.findViewById(R.id.txt_messges);
                                        txt_messges.setText("Wrong Selection : To or Selection From To should not be possible. ! ");
                                        CardView crdSubmit =(CardView)dialog1.findViewById(R.id.declineButton);
                                        crdSubmit.setOnClickListener(new View.OnClickListener() {
                                            @Override
                                            public void onClick(View view) {
                                                dialog1.dismiss();

                                            }
                                        });
                                        dialog1.show();
                                        // Toast.makeText(getActivity(),"Wrong Selection : To or Selection From To should not be possible. !",Toast.LENGTH_LONG).show();
//                                        txtHeightFrom.setText("");
                                    }else{
                                        txtHeightTo.setText(item.getTitle());
                                        uSheightfr = String.valueOf(toheight);
                                        uSheightfr1 = String.valueOf(toheight);
                                        dialog.dismiss();
                                    }



                                    dialog.dismiss();
                                }
                            });
                    dialog.show();
                    dialog.getSearchBox().setTypeface(Typeface.SERIF);
                }
            });

            txtHeightFrom.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    SimpleSearchDialogCompat dialog = new SimpleSearchDialogCompat(getActivity(), "Select Height.",
                            "Please enter ..", null, hirghtto(),
                            new SearchResultListener<SampleModel>() {
                                @Override
                                public void onSelected(BaseSearchDialogCompat dialog,
                                                       SampleModel item, int position) {
                                    formheight =position + 1;//,formheight
//                                    int garTO = Integer.parseInt(toheight);
//                                    int garFORM = Integer.parseInt(formheight);
                                    if(formheight < toheight){
                                        final BottomSheetDialog dialog1 = new BottomSheetDialog(getActivity());
                                        dialog1.setContentView(R.layout.bottomdialogbox);
                                        dialog1.setCancelable(true);
                                        TextView txt_messges = (TextView) dialog1.findViewById(R.id.txt_messges);
                                        txt_messges.setText("Wrong Selection : To or Selection From To should not be possible. ! ");
                                        CardView crdSubmit =(CardView)dialog1.findViewById(R.id.declineButton);
                                        crdSubmit.setOnClickListener(new View.OnClickListener() {
                                            @Override
                                            public void onClick(View view) {
                                                dialog1.dismiss();

                                            }
                                        });
                                        dialog1.show();

                                        // Toast.makeText(getActivity(),"Wrong Selection : To or Selection From To should not be possible. !",Toast.LENGTH_LONG).show();
//                                        txtHeightFrom.setText("");
                                    }else{
                                        txtHeightFrom.setText(item.getTitle());
                                        uSheightto = String.valueOf(formheight);
                                        uSheightto1 = String.valueOf(formheight);
                                        dialog.dismiss();
                                    }
                                }
                            });
                    dialog.show();
                    dialog.getSearchBox().setTypeface(Typeface.SERIF);
                }
            });

            txtSubCaste.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    try{
                        subCasteAdapter = new SubCasteAdapter(sub_CasteR, getActivity());
                        final Dialog dialog = new Dialog(getActivity(), R.style.theme_dialog);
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
//                        added by RM 14 oct 22 for any option on subcaste ===>
//                                sub_CasteR.add(new SubCaste("Any",false));
//                     End
                                ArrayList<SubCaste> res1= sub_CasteR;
                                for(int i=0;i<res1.size();i++){
                                    SubCaste coy1 = sub_CasteR.get(i);
                                    if(coy1.isChecked()){
//Commented & added by RM 8 sep 22 for subcaste ===>

                                        respoSubcaste.append(","+coy1.getName());
//                                        respoSubcaste.append(","+"'"+coy1.getName()+"'");
//  End
                                    }
                                    Log.e("respoSubcaste", String.valueOf(respoSubcaste));

                                }
                                String st6 = String.valueOf(respoSubcaste);
                                if(st6 != null && !st6.isEmpty()){
                                    String st7 = respoSubcaste.substring(1);
                                    Log.e("S7",st7);
                                    txtSubCaste.setText(st7.toString());
                                    if(st7.equals("Iyer")){
                                        txtSubCaste.setText("Iyer");
                                        subsect.clear();
                                        castID ="1";
                                        Log.e("SubCasteIyer",st7);
                                        new Get_subSect1().execute();
                                    }else if(st7.equals("Madhwa")){
                                        txtSubCaste.setText("Madhwa");
                                        subsect.clear();
                                        castID ="2";
                                        Log.e("SubCasteMadhwa",st7);
                                        new Get_subSect1().execute();
                                    }else if(st7.equals("Others")){
                                        txtSubCaste.setText("Others");
                                        subsect.clear();
                                        castID ="5";
                                        Log.e("SubCasteOthers",st7);
                                        new Get_subSect1().execute();
                                    }else if(st7.equals("Smartha")){
                                        txtSubCaste.setText("Smartha");
                                        subsect.clear();
                                        castID ="3";
                                        Log.e("SubCasteSamarth",st7);
                                        new Get_subSect1().execute();
                                    }else if(st7.equals("Sri Vaishnava / Iyengar")){
                                        txtSubCaste.setText("Sri Vaishnava / Iyengar");
                                        subsect.clear();
                                        castID ="4";
                                        Log.e("SubCaste",st7);
                                        new Get_subSect1().execute();
                                    }else{

                                    }

                                }else {
                                    txtSubCaste.setText("");
                                    Log.e("SubCasteelse", String.valueOf(txtSubCaste));
                                }
                                dialog.dismiss();
                            }
                        });

                        txt_title.setOnClickListener(new View.OnClickListener() {
                            @Override
                            public void onClick(View v) {
                                dialog.dismiss();
                                txtSubCaste.setText("");
                            }
                        });

                        smsListView.setOnItemClickListener(new AdapterView.OnItemClickListener() {
                            @Override
                            public void onItemClick(AdapterView<?> adapterView, View view, int itemIndex, long l) {
                                SubCaste csd= sub_CasteR.get(itemIndex);
                                csd.checked = !csd.checked;
                                subCasteAdapter.notifyDataSetChanged();
                                castID = arr_rid.get(itemIndex);
                                Log.e("CasteId",castID);
                                if(castID != null && !castID.isEmpty()){
                                    Log.e("Tag","Inn casteId if");
                                    new Get_subSect().execute();
                                }else{
                                    castID ="1";
                                    Log.e("Tag","Inn casteId else");
                                    new Get_subSect().execute();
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

            txtSubSect.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    try{
                        if(subsect != null && !subsect.isEmpty()){
                            subsectAdapter = new SubsectAdapter(subsect, getActivity());
                            final Dialog dialog = new Dialog(getActivity(), R.style.theme_dialog);
                            dialog.requestWindowFeature(Window.FEATURE_NO_TITLE);
                            dialog.setCancelable(false);
                            dialog.setContentView(R.layout.activity_popup_window);
                            TextView txt_title =(TextView) dialog.findViewById(R.id.txttitle);
                            txt_title.setText(getResources().getString(R.string.hint_userSubSect));
                            final ListView smsListView = (ListView) dialog.findViewById(R.id.listViewstations);
                            TextView btnok = (TextView) dialog.findViewById(R.id.btnok);
                            smsListView.setAdapter(subsectAdapter);

                            btnok.setOnClickListener(new View.OnClickListener() {
                                @Override
                                public void onClick(View v) {

                                    respoSubsect = new StringBuffer();
                                    ArrayList<SubSectCaste> res1= subsect;
                                    for(int i=0;i<res1.size();i++){
                                        SubSectCaste coy1 = subsect.get(i);
                                        if(coy1.isChecked()){
//                                       Commented & added by RM 8 sep 22 for subsect ===>
//                                            respoSubsect.append(","+coy1.getName());
                                            respoSubsect.append(","+"'"+coy1.getName()+"'");
//                                            End
                                        }
                                        Log.e("respoSubsect", String.valueOf(respoSubsect));
                                    }
                                    String st6 = String.valueOf(respoSubsect);
                                    if(st6 != null && !st6.isEmpty()){
                                        String st7 = respoSubsect.substring(1);
                                        String strNew = st7.replace("'", "");
//                                        txtSubSect.setText(st7.toString());
                                        txtSubSect.setText(strNew.toString());
                                        Log.e("subsect",strNew);
                                            txtSubSect.setText(strNew.toString());
                                    }else {
                                        txtSubSect.setText("Any");
                                    }
                                    dialog.dismiss();
                                }
                            });

                            txt_title.setOnClickListener(new View.OnClickListener() {
                                @Override
                                public void onClick(View v) {
                                    dialog.dismiss();
                                    txtSubCaste.setText("Any");
                                }
                            });

                            smsListView.setOnItemClickListener(new AdapterView.OnItemClickListener() {
                                @Override
                                public void onItemClick(AdapterView<?> adapterView, View view, int itemIndex, long l) {
                                    SubSectCaste csd= subsect.get(itemIndex);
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
                            subsectAdapter = new SubsectAdapter(subsect, getActivity());
                            final Dialog dialog = new Dialog(getActivity(), R.style.theme_dialog);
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
                                            respoSubsect.append("," + coy1.getName());
                                        }
                                    }
                                    String st6 = String.valueOf(respoSubsect);
                                    if (st6 != null && !st6.isEmpty()) {
                                        String st7 = respoSubsect.substring(1);
                                        String strNew = st7.replace("'", "");
//                                        txtSubSect.setText(st7.toString());
                                        txtSubSect.setText(strNew.toString());
                                        Log.e("subsect",strNew);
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

        }catch (Exception ex){
            ex.printStackTrace();
        }

        marital_Status.add(new MaritalStatus("Unmarried",true));
        marital_Status.add(new MaritalStatus("Widowed",false));
        marital_Status.add(new MaritalStatus("Divorced",false));
        marital_Status.add(new MaritalStatus("Separated",false));
        marital_Status.add(new MaritalStatus("Any",false));
        txtMarital_Status.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                try {
                    maritalAdapter = new MaritalStatusAdapter(marital_Status, getActivity());
                    final Dialog dialog = new Dialog(getActivity(), R.style.theme_dialog);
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
                                txtMarital_Status.setText(st7.toString());
                            }else {
                                txtMarital_Status.setText("");
                            }
                            String sts = String.valueOf(respoMstatus);
                            sts = respoMstatus.substring(1);
                            if(sts.equals("Unmarried")){
                                linearchild.setVisibility(linearchild.GONE);
                            }else {
                                linearchild.setVisibility(linearchild.VISIBLE);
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
        txtstar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                try{
                    list_Star.clear();
                    h_text.clear();
                    String[] number;
                    String s1,s2;
                    number = getResources().getStringArray(R.array.sp_star);
//                    Added by RM for Any option in occupation list  ===>
                    list_Star.add(new Star_list("Any",false));
//                    End
                    for (int i = 0;i<number.length; i++){
                        String currentString = number[i];
                        h_text.add(currentString);
                        list_Star.add(new Star_list(currentString,false));
                    }
                    starAdapter = new StarAdapter(list_Star, getActivity());
                    final Dialog dialog = new Dialog(getActivity(), R.style.theme_dialog);
                    dialog.requestWindowFeature(Window.FEATURE_NO_TITLE);
                    dialog.setCancelable(false);
                    dialog.setContentView(R.layout.activity_popup_window);
                    TextView txt_title =(TextView) dialog.findViewById(R.id.txttitle);
                    final ListView smsListView = (ListView) dialog.findViewById(R.id.listViewstations);
                    TextView btnok = (TextView) dialog.findViewById(R.id.btnok);
                    smsListView.setAdapter(starAdapter);
                    txt_title.setText("Star");
                    btnok.setOnClickListener(new View.OnClickListener() {
                        @Override
                        public void onClick(View v) {
                            respoStar = new StringBuffer();
                            ArrayList<Star_list> res1= list_Star;
                            for(int i=0;i<res1.size();i++){
                                Star_list coy1 = list_Star.get(i);
                                if(coy1.isChecked()){
                                    respoStar.append(","+coy1.getName());
                                }
                            }
                            String st6 = String.valueOf(respoStar);
                            if(st6 != null && !st6.isEmpty()){
                                String st7 = respoStar.substring(1);
                                txtstar.setText(st7.toString());
                            }else {
                                txtstar.setText("");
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
                            Star_list csd= list_Star.get(itemIndex);
                            csd.checked = !csd.checked;
                            starAdapter.notifyDataSetChanged();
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
//  Commented by VN 27-june Starts
//        txt_education.setOnClickListener(new View.OnClickListener() {
//            @Override
//            public void onClick(View v) {
//                try{
////                    marital_Edu.clear();
//                    h_text.clear();
//                    String[] number;
//                    String s1,s2;
//                    number = getResources().getStringArray(R.array.sp_Education);
//                    for (int i = 0;i<number.length; i++){
//                        String currentString = number[i];
//                        h_text.add(currentString);
//                        marital_Edu.add(new Edu_Occupational(currentString,false));
//                    }
//                    eduAdapter = new EduAdapter(marital_Edu, getActivity());
//                    final Dialog dialog = new Dialog(getActivity(), R.style.theme_dialog);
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
//                                txt_education.setText("");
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
//        Added by VN 27-june for education .php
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
                        h_text.add(currentString);
                        marital_Edu.add(new Edu_Occupational(currentString,false));
                    }
                    eduAdapter = new EduAdapter(marital_Edu, getActivity());
                    final Dialog dialog = new Dialog(getActivity(), R.style.theme_dialog);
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
                                txt_education.setText("");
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
//        ends..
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
                    occupAdapter = new OccuptionAdapter(marital_Occut, getActivity());
                    final Dialog dialog = new Dialog(getActivity(), R.style.theme_dialog);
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
                                txt_Occuption.setText("");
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
//                    Added by RM for Any option in occupation list  ===>
                    employe_id.add(new EmployedIn("Any",false));
//                    End
                    for (int i = 0;i<number.length; i++){
                        String currentString = number[i];
                        employe_id.add(new EmployedIn(currentString,false));
                    }
                    emploAdapter = new EmployeinAdapter(employe_id, getActivity());
                    final Dialog dialog = new Dialog(getActivity(), R.style.theme_dialog);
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
                                txt_Employed.setText("");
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
                    marital_Occut.clear();
                    h_text.clear();
                    String[] number;
                    String s1,s2;
                    number = getResources().getStringArray(R.array.sp_Country1);
//                    Added by RM for Any option in occupation list  ===>
                    marital_Occut.add(new Occ_Occupational("Any",false));
//                    End
                    for (int i = 0;i<number.length; i++){
                        String currentString = number[i];
                        h_text.add(currentString);
                        marital_Occut.add(new Occ_Occupational(currentString,false));
                    }
                    occupAdapter = new OccuptionAdapter(marital_Occut, getActivity());
                    final Dialog dialog = new Dialog(getActivity(), R.style.theme_dialog);
                    dialog.requestWindowFeature(Window.FEATURE_NO_TITLE);
                    dialog.setCancelable(false);
                    dialog.setContentView(R.layout.activity_popup_window);
                    TextView txt_title =(TextView) dialog.findViewById(R.id.txttitle);
                    final ListView smsListView = (ListView) dialog.findViewById(R.id.listViewstations);
                    TextView btnok = (TextView) dialog.findViewById(R.id.btnok);
                    smsListView.setAdapter(occupAdapter);
                    txt_title.setText(getResources().getString(R.string.hint_Occupation1));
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
                                txt_CountryLivingin.setText(st7.toString());
                            }else {
                                txt_CountryLivingin.setText("");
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


//        txt_CountryLivingin.setOnClickListener(new View.OnClickListener() {
//            @Override
//            public void onClick(View v) {
//                try{
//
//                    final Dialog dialog = new Dialog(getActivity(), R.style.theme_dialog);
//                    dialog.requestWindowFeature(Window.FEATURE_NO_TITLE);
//                    dialog.setCancelable(false);
//                    dialog.setContentView(R.layout.search_dialogbox);
//                    AppCompatTextView txt_title =(AppCompatTextView) dialog.findViewById(R.id.txt_title);
//                    final ListView stations = (ListView) dialog.findViewById(R.id.listViewstations);
//                    final EditText ed =(EditText) dialog.findViewById(R.id.editTextSearch);
//                    ed.setHint("Please enter Country Livingin....");
//                    txt_title.setText(getResources().getString(R.string.hint_CountryLivingin));
//                    stations.setAdapter(new ArrayAdapter<String>(getActivity(),R.layout.simple_list_item01, arr_countryname));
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
//                            for(int i=0;i<arr_countryname.size();i++)
//                            {
//                                if(textlength<=arr_countryname.get(i).length())
//                                {
//                                    if (arr_countryname.get(i).toUpperCase().trim().contains(str))
//                                    {
//                                        arr_sort.add(arr_countryname.get(i));
//                                    }
//                                }
//                            }
//                            stations.setAdapter(new ArrayAdapter<String>(getActivity(),R.layout.simple_list_item01 , arr_sort));
//                        }
//                    });
//                    stations.setOnItemClickListener(new AdapterView.OnItemClickListener()
//                    {
//                        @Override
//                        public void onItemClick(AdapterView<?> parent, View view, int position, long id) {
//                            try  {
//                                InputMethodManager imm = (InputMethodManager)getActivity().getSystemService(getActivity().INPUT_METHOD_SERVICE);
//                                imm.hideSoftInputFromWindow(getActivity().getCurrentFocus().getWindowToken(), 0);
//                            } catch (Exception e) {
//                            }
//
//                            int itemPosition     = position;
//                            String  itemValue    = (String) stations.getItemAtPosition(position);
//                            ed.setText(itemValue);
//                            txt_CountryLivingin.setText(itemValue);
//                            dialog.dismiss();
//                        }
//                    });
//                    txt_title.setOnClickListener(new View.OnClickListener() {
//                        @Override
//                        public void onClick(View v) {
//                            dialog.dismiss();
//                            txt_CountryLivingin.setText("India");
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

        TextView txtrefresh =(TextView)view_layout.findViewById(R.id.txtrefresh);

        txtrefresh.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                new Profile_View().execute();
            }
        });



        button_Search.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if(chkIos.isChecked()){
                    uSphoto ="Yes";
                }else{
                    uSphoto ="";
                }
                if(chkGotra.isChecked()){

                }else{
                    uSgotra ="";
                }
                uSsex = txtgender.getText().toString().trim();
                uSagefrom = txtMinimum.getText().toString().trim();
                uSageto = txtMaximum.getText().toString().trim();
                txtHeightTo.getText().toString().trim();
                txtHeightFrom.getText().toString().trim();
                uSreligion = txtSubCaste.getText().toString().trim();
                uScaste = txtSubSect.getText().toString().trim();
                uSmstatus = txtMarital_Status.getText().toString().trim();
                uSqualification = txt_education.getText().toString().trim();
                uSoccupation = txt_Occuption.getText().toString().trim();
                uSCountry = txt_CountryLivingin.getText().toString().trim();
                uSstar = txtstar.getText().toString().trim();
                uSemployedin = txt_Employed.getText().toString().trim();
                uSspecialcase = txtphy_status.getText().toString().trim();

                uSparameater="Advance";
                Intent inst = new Intent(getActivity(), SearchResultActivity.class);
                inst.putExtra("uSsex",uSsex);
                inst.putExtra("uSmstatus",uSmstatus);
                inst.putExtra("uSchild",uSchild);
                inst.putExtra("uSagefrom",uSagefrom);
                inst.putExtra("uSageto",uSageto);
                inst.putExtra("uSheightfr",uSheightfr);
                inst.putExtra("uSheightto",uSheightto);
                inst.putExtra("uSspecialcase",uSspecialcase);
                inst.putExtra("uSreligion",uSreligion);
                inst.putExtra("uScaste",uScaste);
                inst.putExtra("uSqualification",uSqualification);
                inst.putExtra("uSoccupation",uSoccupation);
                inst.putExtra("uSCountry",uSCountry);
                inst.putExtra("uSstar",uSstar);
                inst.putExtra("uSemployedin",uSemployedin);
                inst.putExtra("uSgotra",uSgotra);
                inst.putExtra("uSphoto",uSphoto);
                inst.putExtra("uSparameater",uSparameater);
                inst.putExtra("uSkeyword",uSkeyword);
                startActivity(inst);

            }
        });
        button_Save_Search.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if(chkIos.isChecked()){
                    uSphoto ="Yes";
                }else{
                    uSphoto ="";
                }
                if(chkGotra.isChecked()){

                }else{
                    uSgotra ="";
                }
                uSsex = txtgender.getText().toString().trim();
                uSagefrom = txtMinimum.getText().toString().trim();
                uSageto = txtMaximum.getText().toString().trim();
                txtHeightTo.getText().toString().trim();
                txtHeightFrom.getText().toString().trim();
                uSreligion = txtSubCaste.getText().toString().trim();
                uScaste = txtSubSect.getText().toString().trim();
                uSmstatus = txtMarital_Status.getText().toString().trim();
                uSqualification = txt_education.getText().toString().trim();
                uSoccupation = txt_Occuption.getText().toString().trim();
                uSCountry = txt_CountryLivingin.getText().toString().trim();
                uSstar = txtstar.getText().toString().trim();
                uSemployedin = txt_Employed.getText().toString().trim();
                uSspecialcase = txtphy_status.getText().toString().trim();
                uSparameater="Savesearch";

                Log.e("UsReligion",uSreligion);
                Log.e("uScaste",uScaste);
                if(chkIos.isChecked()){
                    uSphoto1 ="Yes";
                }else{
                    uSphoto1 ="";
                }
                if(chkGotra.isChecked()){

                }else{
                    uSgotra1 ="";
                }
                uSsex1 = txtgender.getText().toString().trim();
                uSagefrom1 = txtMinimum.getText().toString().trim();
                uSageto1 = txtMaximum.getText().toString().trim();
                txtHeightTo.getText().toString().trim();
                txtHeightFrom.getText().toString().trim();
                uSreligion1 = txtSubCaste.getText().toString().trim();
                uScaste1 = txtSubSect.getText().toString().trim();
                uSmstatus1 = txtMarital_Status.getText().toString().trim();
                uSqualification1 = txt_education.getText().toString().trim();
                uSoccupation1 = txt_Occuption.getText().toString().trim();
                uSCountry1 = txt_CountryLivingin.getText().toString().trim();
                uSstar1 = txtstar.getText().toString().trim();
                uSemployedin1 = txt_Employed.getText().toString().trim();
                uSspecialcase1 = txtphy_status.getText().toString().trim();
                uSparameater1="Savesearch";
                new CreateSearchResult().execute();

            }
        });

    }

    private ArrayList<SampleModel> createAge() {
        ArrayList<SampleModel> items = new ArrayList<>();
        for (int i = 0; i < itemAge.size(); i++) {
            items.add(new SampleModel(itemAge.get(i)));
        }
        return items;
    }
    private ArrayList<SampleModel> hirghtto() {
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

        ArrayList<SampleModel> items = new ArrayList<>();
        for (int i = 0; i < h_text.size(); i++) {
            items.add(new SampleModel(h_text.get(i)));
        }
        return items;
    }

    private void showProgressDialog() {
        if (pDialog == null) {
            pDialog = new ProgressDialog(getActivity());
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
    public void onDestroy() {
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
                        if (data.has("gotra")) {
                            if (!data.isNull("gotra")) {
                                gotra = data.getString("gotra");
                                uSgotra = data.getString("gotra");
                                uSgotra1 = data.getString("gotra");
                            }else{
                                gotra="";
                                uSgotra ="";
                                uSgotra1 = "";
                            }
                        }else{
                            gotra="";
                            uSgotra ="";
                            uSgotra1 = "";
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
            if(userdataID != null && !uniqID.isEmpty()){
                new Get_subcaste().execute();
                if(sex.equals("Male")){
                    txtgender.setText(getResources().getString(R.string.radio_female));
                }else{
                    txtgender.setText(getResources().getString(R.string.radio_male));
                }
                if(age != null && !age.isEmpty()){
                    if(sex.equals("Male")){
                        int ages = Integer.parseInt(age);
                        int to = ages -7;
                        for (int i = to ; i <= ages; i++){
                            itemAge.add(String.valueOf(i));
                        }
                        txtMinimum.setText(String.valueOf(to));
                        txtMaximum.setText(String.valueOf(ages));
                    }else{
                        int ages = Integer.parseInt(age);
                        int to = ages + 7;
                        for (int i = ages ; i <= to; i++){
                            itemAge.add(String.valueOf(i));
                        }
                        txtMinimum.setText(String.valueOf(ages));
                        txtMaximum.setText(String.valueOf(to));
                    }
                }else{
                    for (int i = 19 ; i <= 75; i++){
                        itemAge.add(String.valueOf(i));
                    }
                    txtMinimum.setText(String.valueOf("19"));
                    txtMaximum.setText(String.valueOf("29"));
                }






            }else{
                try {
                    USERDATALogOut.logout(getActivity(), "Logout Successfully");
                    Intent intent = new Intent(getActivity(), LoginActivity.class);
                    startActivity(intent);
                    getActivity().finishAffinity();
                } catch (Exception ex) {
                    ex.printStackTrace();
                }
            }

        }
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
//                        added by RM 6 sep 22 for any option on subcaste ===>
//                    sub_CasteR.add(new SubCaste("Any",false));

//                     End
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
//            if (getActivity().isDestroyed()) {
//                return;
//            }
//            dismissProgressDialog();
            new Get_subCitizin().execute();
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
            if (getActivity().isDestroyed()) {
                return;
            }
            dismissProgressDialog();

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
            if (getActivity().isDestroyed()) {
                return;
            }
            dismissProgressDialog();

        }
    }

//ends..

    private class Get_subSect1 extends AsyncTask<Void, Void, Void> {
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
                subsect.clear();

                String url_01 = Api.App_URL+ ApiClass.url_subsect+castID;
                HttpHandler sh = new HttpHandler();
                String  jsonStr = sh.makeServiceCall(url_01);
                Log.d("Create Response", jsonStr.toString());
                try{
                    JSONObject jsonObj = new JSONObject(jsonStr);
                    if (jsonObj != null) {
                        JSONArray cast = jsonObj.getJSONArray("Caste");
//                        added by RM 6 sep 22 for any option on subcaste ===>
//                        subsect.add(new SubSectCaste("Any",false));
//                     End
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
            if (getActivity().isDestroyed()) {
                return;
            }
            dismissProgressDialog();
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

            new Get_saveserach().execute();
        }
    }
    private class Get_saveserach extends AsyncTask<Void, Void, Void> {
        @Override
        protected Void doInBackground(Void... voids) {
            try{
                h_no1.clear();
                h_text1.clear();
                HttpHandler sh = new HttpHandler();
                pref = getActivity().getSharedPreferences("LoginDetails", Context.MODE_PRIVATE);
                editor = pref.edit();
                uniqID = pref.getString("uniq_ID", null);
                uniqID = URLEncoder.encode(uniqID, "utf-8");
                String url_01 ="https://www.anuragamatrimony.com/json/pages/savesearch.php?uniqID="+uniqID;
                String  jsonStr = sh.makeServiceCall(url_01);
                Log.d("Create Response", jsonStr.toString());
                JSONObject jsonObj = new JSONObject(jsonStr);
                if (jsonObj != null) {
                    JSONArray view_Profile = jsonObj.getJSONArray("savesearch");
                    for (int i = 0; i < view_Profile.length(); i++) {
                        JSONObject data = view_Profile.getJSONObject(i);

                        if (data.has("member_id")) {
                            if (!data.isNull("member_id")) {
                                member_idS = data.getString("member_id");
                            }else{
                                member_idS="";
                            }
                        }else{
                            member_idS="";
                        }
                        if (data.has("profile_with")) {
                            if (!data.isNull("profile_with")) {
                                uSphoto = data.getString("profile_with");
                                uSphoto1 = data.getString("profile_with");
                            }else{
                                uSphoto="";
                                uSphoto1="";
                            }
                        }else{
                            uSphoto="";
                            uSphoto1="";
                        }

//                        if (data.has("othergotra")) {
//                            if (!data.isNull("othergotra")) {
//                                uSgotra = data.getString("othergotra");
//                                uSgotra1 = data.getString("othergotra");
//                            }else{
//                                uSgotra ="";
//                                uSgotra1 ="";
//                            }
//                        }else{
//                            uSgotra ="";
//                            uSgotra1 ="";
//                        }

                        if (data.has("employedin")) {
                            if (!data.isNull("employedin")) {
                                uSemployedin = data.getString("employedin");
                            }else{
                                uSemployedin="";
                            }
                        }else{
                            uSemployedin="";
                        }
                        if (data.has("star")) {
                            if (!data.isNull("star")) {
                                uSstar = data.getString("star");
                            }else{
                                uSstar="";
                            }
                        }else{
                            uSstar="";
                        }
                        if (data.has("livein")) {
                            if (!data.isNull("livein")) {
                                uSCountry = data.getString("livein");
                            }else{
                                uSCountry="";
                            }
                        }else{
                            uSCountry="";
                        }
                        if (data.has("occupation")) {
                            if (!data.isNull("occupation")) {
                                uSoccupation = data.getString("occupation");
                            }else{
                                uSoccupation="";
                            }
                        }else{
                            uSoccupation="";
                        }
                        if (data.has("education")) {
                            if (!data.isNull("education")) {
                                uSqualification = data.getString("education");
                            }else{
                                uSqualification="";
                            }
                        }else{
                            uSqualification="";
                        }
                        if (data.has("caste")) {
                            if (!data.isNull("caste")) {
                                uScaste = data.getString("caste");
                            }else{
                                uScaste="";
                            }
                        }else{
                            uScaste="";
                        }
                        if (data.has("religion")) {
                            if (!data.isNull("religion")) {
                                uSreligion = data.getString("religion");
                            }else{
                                uSreligion="";
                            }
                        }else{
                            uSreligion="";
                        }
                        if (data.has("physical_status")) {
                            if (!data.isNull("physical_status")) {
                                uSspecialcase = data.getString("physical_status");
                            }else{
                                uSspecialcase="";
                            }
                        }else{
                            uSspecialcase="";
                        }
                        if (data.has("height_to")) {
                            if (!data.isNull("height_to")) {
                                uSheightto = data.getString("height_to");
                                uSheightto1 = data.getString("height_to");
                            }else{
                                uSheightto="";
                            }
                        }else{
                            uSheightto="";
                        }
                        if (data.has("height_from")) {
                            if (!data.isNull("height_from")) {
                                uSheightfr = data.getString("height_from");
                                uSheightfr1 = data.getString("height_from");
                            }else{
                                uSheightfr="";
                            }
                        }else{
                            uSheightfr="";
                        }

                        if (data.has("age_to")) {
                            if (!data.isNull("age_to")) {
                                uSageto = data.getString("age_to");
                            }else{
                                uSageto="";
                            }
                        }else{
                            uSageto="";
                        }
                        if (data.has("age_from")) {
                            if (!data.isNull("age_from")) {
                                uSagefrom = data.getString("age_from");
                            }else{
                                uSagefrom="";
                            }
                        }else{
                            uSagefrom="";
                        }
                        if (data.has("have_children")) {
                            if (!data.isNull("have_children")) {
                                uSchild = data.getString("have_children");
                            }else{
                                uSchild="";
                            }
                        }else{
                            uSchild="";
                        }
                        if (data.has("marital_status")) {
                            if (!data.isNull("marital_status")) {
                                uSmstatus = data.getString("marital_status");
                            }else{
                                uSmstatus="";
                            }
                        }else{
                            uSmstatus="";
                        }
                        if (data.has("gender")) {
                            if (!data.isNull("gender")) {
                                uSsex = data.getString("gender");
                            }else{
                                uSsex="";
                            }
                        }else{
                            uSsex="";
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
            if (getActivity().isDestroyed()) {
                return;
            }
            dismissProgressDialog();
            String[] number;
            String s1,s2;
            number = getResources().getStringArray(R.array.Height);
            for (int i = 0;i<number.length; i++){
                String currentString = number[i];
                String[] separated = currentString.split("/");
                s1 = separated[0];
                s2 = separated[1];
                h_text1.add(s2);
                h_no1.add(s1);
            }

            if(uSsex != null && !uSsex.isEmpty()){
                txtgender.setText(uSsex);
            } else{
                if(sex.equals("Male")){
                    txtgender.setText("Female");
                }else{
                    txtgender.setText("Male");
                }
            }

            if(uSmstatus != null && !uSmstatus.isEmpty()){
                txtMarital_Status.setText(uSmstatus);
            } else{

            }
            if(uSchild != null && !uSchild.isEmpty()){
                txtchildStus.setText(uSchild);
            } else{

            }
            if(uSagefrom != null && !uSagefrom.isEmpty()){
                txtMinimum.setText(uSagefrom);
            } else{

            }
            if(uSageto != null && !uSageto.isEmpty()){
                txtMaximum.setText(uSageto);
            } else{

            }
            if(uSheightfr != null && !uSheightfr.isEmpty()){
                int tos =Integer.parseInt(uSheightfr);
                tos = tos - 1;
                txtHeightTo.setText(h_text1.get(tos));
            } else{
                uSheightfr="1";
                uSheightfr1="1";
                txtHeightTo.setText("4ft-122cm");
            }
            if(uSheightto != null && !uSheightto.isEmpty()){
                int tos1 =Integer.parseInt(uSheightto);
                tos1 = tos1 - 1;
                txtHeightFrom.setText(h_text1.get(tos1));
            } else{
                uSheightto="25";
                uSheightto1="25";
                txtHeightTo.setText("6ft-182cm");
            }
            if(uSspecialcase != null && !uSspecialcase.isEmpty()){
                txtphy_status.setText(uSspecialcase);
            } else{
                txtphy_status.setText("Normal");
            }
            if(uSreligion != null && !uSreligion.isEmpty()){
                txtSubCaste.setText(uSreligion);
                if(uSreligion.equals("Iyer")){
                    txtSubCaste.setText("Iyer");
//                        subsect.clear();
                    castID ="1";
                    new Get_subSect1().execute();
                }else if(uSreligion.equals("Madhwa")){
                    txtSubCaste.setText("Madhwa");
//                        subsect.clear();
                    castID ="2";
                    new Get_subSect1().execute();
                }else if(uSreligion.equals("Others")){
                    txtSubCaste.setText("Others");
//                        subsect.clear();
                    castID ="5";
                    new Get_subSect1().execute();
                }else if(uSreligion.equals("Smartha")){
                    txtSubCaste.setText("Smartha");
//                        subsect.clear();
                    castID ="3";
                    new Get_subSect1().execute();
                }else if(uSreligion.equals("Sri Vaishnava / Iyengar")){
                    txtSubCaste.setText("Sri Vaishnava / Iyengar");
//                        subsect.clear();
                    castID ="4";
                    new Get_subSect1().execute();
                }else{
//                        subsect.clear();
                    castID ="1";
                    new Get_subSect1().execute();
                }

            } else{
                txtSubCaste.setText("Any");
            }
            if(uScaste != null && !uScaste.isEmpty()){
                String strNew = uScaste.replace("'", "");
//                                        txtSubSect.setText(st7.toString());
                txtSubSect.setText(strNew.toString());
//                txtSubSect.setText(uScaste);
            } else{
                txtSubSect.setText("Any");
            }
            if(uSqualification != null && !uSqualification.isEmpty()){
                txt_education.setText(uSqualification);
            } else{
                txt_education.setText("Any");
            }
            if(uSoccupation != null && !uSoccupation.isEmpty()){
                txt_Occuption.setText(uSoccupation);
            } else{
                txt_Occuption.setText("Any");
            }
            if(uSCountry != null && !uSCountry.isEmpty()){
                txt_CountryLivingin.setText(uSCountry);
            } else{
                txt_CountryLivingin.setText("India");
            }
            if(uSstar != null && !uSstar.isEmpty()){
                txtstar.setText(uSstar);
            } else{
                txtstar.setText("Any");
            }
            if(uSemployedin != null && !uSemployedin.isEmpty()){
                txt_Employed.setText(uSemployedin);
            } else{
                txt_Employed.setText("Any");
            }

            if (uSphoto1.equals("Yes")) {
                chkIos.setChecked(true);
            } else{
                uSphoto1="";
                uSphoto="";
                chkIos.setChecked(false);
            }

        }

    }

    private ArrayList<SampleModel> createChild() {
        ArrayList<SampleModel> items = new ArrayList<>();
        String[] number;
        number = getResources().getStringArray(R.array.spchilds1);
        for (int i = 0; i < number.length; i++) {
            items.add(new SampleModel(number[i]));
        }
        return items;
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
    private class CreateSearchResult extends AsyncTask<Void, Void, Void> {
        @Override
        protected void onPreExecute() {
            super.onPreExecute();
            showProgressDialog();
        }
        @Override
        protected Void doInBackground(Void... voids) {
            try{
                if(uSmstatus.equals("Any")){
                    uSmstatus="";
                }else{

                }
                pref = getActivity().getSharedPreferences("LoginDetails", Context.MODE_PRIVATE);
                editor = pref.edit();
                String userIdsearch = pref.getString("uniq_ID", null);
                HttpHandler sh = new HttpHandler();
                userIdsearch = URLEncoder.encode(userIdsearch, "utf-8");
                uSsex = URLEncoder.encode(uSsex, "utf-8");
                uSmstatus = URLEncoder.encode(uSmstatus, "utf-8");
                uSchild = URLEncoder.encode(uSchild, "utf-8");
                uSagefrom = URLEncoder.encode(uSagefrom, "utf-8");
                uSageto = URLEncoder.encode(uSageto, "utf-8");
                uSheightfr = URLEncoder.encode(uSheightfr, "utf-8");
                uSheightto = URLEncoder.encode(uSheightto, "utf-8");
                uSspecialcase = URLEncoder.encode(uSspecialcase, "utf-8");
                uSreligion = URLEncoder.encode(uSreligion, "utf-8");
                uScaste = URLEncoder.encode(uScaste, "utf-8");
                uSqualification = URLEncoder.encode(uSqualification, "utf-8");
                uSoccupation = URLEncoder.encode(uSoccupation, "utf-8");
                uSCountry = URLEncoder.encode(uSCountry, "utf-8");
                uSstar = URLEncoder.encode(uSstar, "utf-8");
                uSemployedin = URLEncoder.encode(uSemployedin, "utf-8");
                uSgotra1 = URLEncoder.encode(uSgotra1, "utf-8");
                uSphoto1 = URLEncoder.encode(uSphoto1, "utf-8");

                String url_01 ="https://www.anuragamatrimony.com/json/pages/ssavesearch.php?sex="+uSsex+"&mstatus="+uSmstatus+"&child="+uSchild
                        +"&agefrom="+uSagefrom+"&ageto="+uSageto+"&heightfr="+uSheightfr+"&heightto="+uSheightto+"&specialcase="+uSspecialcase
                        +"&religion="+uSreligion+"&caste="+uScaste+"&qualification="+uSqualification+"&occupation="+uSoccupation+"&Country="+uSCountry
                        +"&star="+uSstar+"&employedin="+uSemployedin+"&gotra="+uSgotra1+"&photo="+uSphoto1+"&uniqID="+userIdsearch;
                Log.e("UrlQSearch",url_01);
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
                    }catch (Exception e){
                        e.printStackTrace();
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
            if (getActivity().isDestroyed()) {
                return;
            }
            dismissProgressDialog();
            if(message != null && !message.isEmpty()){
                Intent inst = new Intent(getActivity(), SearchResultActivity.class);
                inst.putExtra("uSsex",uSsex1);
                inst.putExtra("uSmstatus",uSmstatus1);
                inst.putExtra("uSchild",uSchild1);
                inst.putExtra("uSagefrom",uSagefrom1);
                inst.putExtra("uSageto",uSageto1);
                inst.putExtra("uSheightfr",uSheightfr1);
                inst.putExtra("uSheightto",uSheightto1);
                inst.putExtra("uSspecialcase",uSspecialcase1);
                inst.putExtra("uSreligion",uSreligion1);
                inst.putExtra("uScaste",uScaste1);
                inst.putExtra("uSqualification",uSqualification1);
                inst.putExtra("uSoccupation",uSoccupation1);
                inst.putExtra("uSCountry",uSCountry1);
                inst.putExtra("uSstar",uSstar1);
                inst.putExtra("uSemployedin",uSemployedin1);
                inst.putExtra("uSgotra",uSgotra1);
                inst.putExtra("uSphoto",uSphoto1);
                inst.putExtra("uSparameater",uSparameater);
                inst.putExtra("uSkeyword",uSkeyword);
                startActivity(inst);

            }else{
//                Intent inst = new Intent(getActivity(), SearchResultActivity.class);
//                inst.putExtra("uSsex",uSsex1);
//                inst.putExtra("uSmstatus",uSmstatus1);
//                inst.putExtra("uSchild",uSchild1);
//                inst.putExtra("uSagefrom",uSagefrom1);
//                inst.putExtra("uSageto",uSageto1);
//                inst.putExtra("uSheightfr",uSheightfr1);
//                inst.putExtra("uSheightto",uSheightto1);
//                inst.putExtra("uSspecialcase",uSspecialcase1);
//                inst.putExtra("uSreligion",uSreligion1);
//                inst.putExtra("uScaste",uScaste1);
//                inst.putExtra("uSqualification",uSqualification1);
//                inst.putExtra("uSoccupation",uSoccupation1);
//                inst.putExtra("uSCountry",uSCountry1);
//                inst.putExtra("uSstar",uSstar1);
//                inst.putExtra("uSemployedin",uSemployedin1);
//                inst.putExtra("uSgotra",uSgotra1);
//                inst.putExtra("uSphoto",uSphoto1);
//                inst.putExtra("uSparameater",uSparameater);
//                inst.putExtra("uSkeyword",uSkeyword);
//                startActivity(inst);
            }


        }
    }

}