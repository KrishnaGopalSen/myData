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
import android.widget.ListView;
import android.widget.TextView;
import android.widget.Toast;

import com.jashnasolutions.anuragamatrimony.Adpterpackage.MaritalStatusAdapter;
import com.jashnasolutions.anuragamatrimony.Adpterpackage.SubCasteAdapter;
import com.jashnasolutions.anuragamatrimony.Adpterpackage.SubsectAdapter;
import com.jashnasolutions.anuragamatrimony.HelperClass.Api;
import com.jashnasolutions.anuragamatrimony.HelperClass.ApiClass;
import com.jashnasolutions.anuragamatrimony.HelperClass.HttpHandler;
import com.jashnasolutions.anuragamatrimony.HelperClass.JSONParser;
import com.jashnasolutions.anuragamatrimony.HelperClass.MaritalStatus;
import com.jashnasolutions.anuragamatrimony.HelperClass.SampleModel;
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

import ir.mirrajabi.searchdialog.SimpleSearchDialogCompat;
import ir.mirrajabi.searchdialog.core.BaseSearchDialogCompat;
import ir.mirrajabi.searchdialog.core.SearchResultListener;

public class QuickSearchFragment extends Fragment {


    private Context context;
    private Snackbar snackbar;
    private ProgressDialog pDialog;
    SharedPreferences pref;
    SharedPreferences.Editor editor;
    JSONParser jsonParserc = new JSONParser();
    private String uniqID,userdataID,name,age,sex,sub_Caste,mtongue,sub_Sect,photo,photo1,photo2,dob,lastlogin,membertype,dop;
    private String uSsex="",uSmstatus="",uSchild="",uSagefrom="",uSageto="",uSheightfr="13",uSheightto="25",uSspecialcase="",uSreligion="",uScaste="",uSqualification="",
                   uSoccupation="",uSCountry="",uSstar="",uSemployedin="",uSgotra="",uSphoto="Yes",uSparameater="",uSkeyword="",uSpage="1";

    private EditText txtgender,txtMinimum,txtMaximum,txtHeightTo,txtHeightFrom,txtSubCaste,txtSubSect,txtMarital_Status;
    private CheckBox chkIos;
    private TextView button_Search;
    private int miniAge,maxAge;

    private int textlength=0;
    private ArrayList<String> arr_sort= new ArrayList<String>();
    ArrayList<String> itemAge = new ArrayList<>();
    private ArrayList<String> h_no= new ArrayList<String>();
    private ArrayList<String> h_text= new ArrayList<String>();
    private ArrayList<String> arr_rid= new ArrayList<String>();
    private ArrayList<String> arr_religion= new ArrayList<String>();
    private ArrayList<String> arr_CasteId= new ArrayList<String>();
    private ArrayList<String> arr_Caste= new ArrayList<String>();
    ArrayList<SubCaste>   sub_CasteR;
    ArrayList<SubSectCaste>   subsect;
    ArrayList<MaritalStatus>   marital_Status;
    SubCasteAdapter subCasteAdapter = null;
    SubsectAdapter subsectAdapter = null;
    MaritalStatusAdapter maritalAdapter = null;
    int toheight,formheight;

    StringBuffer respoMstatus,respoEdu,respoOccu,respoEmp,respoCountry,respoSubcaste,respoSubsect;
    private String castID;

    public QuickSearchFragment() {
    }

    @Override
    public void onAttach(Context context) {
        super.onAttach(context);
        this.context = context;
    }

    @Nullable
    @Override
    public View onCreateView(LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        return inflater.inflate(R.layout.quicksearchfragment, container, false);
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
            chkIos  =(CheckBox)view_layout.findViewById(R.id.chkIos);
            button_Search =(TextView)view_layout.findViewById(R.id.button_Search);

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
                                        dialog.dismiss();
                                    }



                                    dialog.dismiss();
                                }
                            });
                    dialog.show();
                    dialog.getSearchBox().setTypeface(Typeface.SERIF);
                }
            });

//            txtHeightTo.setOnClickListener(new View.OnClickListener() {
//                @Override
//                public void onClick(View v) {
//                    try{
//                        h_no.clear();
//                        h_text.clear();
//                        String[] number;
//                        String s1,s2;
//                        number = getResources().getStringArray(R.array.Height);
//                        for (int i = 0;i<number.length; i++){
//                            String currentString = number[i];
//                            String[] separated = currentString.split("/");
//                            s1 = separated[0];
//                            s2 = separated[1];
//                            h_text.add(s2);
//                            h_no.add(s1);
//                        }
//                        final Dialog dialog = new Dialog(getActivity(), R.style.theme_dialog);
//                        dialog.requestWindowFeature(Window.FEATURE_NO_TITLE);
//                        dialog.setCancelable(false);
//                        dialog.setContentView(R.layout.search_dialogbox);
//                        AppCompatTextView txt_title =(AppCompatTextView) dialog.findViewById(R.id.txt_title);
//                        LinearLayout lin32 =(LinearLayout)dialog.findViewById(R.id.lin32);
//                        final ListView stations = (ListView) dialog.findViewById(R.id.listViewstations);
//                        final EditText ed =(EditText) dialog.findViewById(R.id.editTextSearch);
//                        ed.setHint("Please enter height........");
//                        lin32.setVisibility(lin32.GONE);
//                        txt_title.setText("Select Minimum Age..");
//                        stations.setAdapter(new ArrayAdapter<String>(getActivity(),R.layout.simple_list_item01, h_text));
//                        ed.addTextChangedListener(new TextWatcher()
//                        {
//                            @Override
//                            public void afterTextChanged(Editable s)
//                            {
//                            }
//                            @Override
//                            public void beforeTextChanged(CharSequence s, int start, int count,int after)
//                            {
//                            }
//                            @Override
//                            public void onTextChanged(CharSequence s, int start, int before, int count)
//                            {
//                                textlength=ed.getText().length();
//                                arr_sort.clear();
//                                String str=ed.getText().toString().toUpperCase();
//                                for(int i=0;i<h_text.size();i++)
//                                {
//                                    if(textlength<=h_text.get(i).length())
//                                    {
//                                        if (h_text.get(i).toUpperCase().trim().contains(str))
//                                        {
//                                            uSheightfr =h_no.get(i);
//                                            arr_sort.add(h_text.get(i));
//                                        }
//                                    }
//                                }
//                                stations.setAdapter(new ArrayAdapter<String>(getActivity(),R.layout.simple_list_item01 , arr_sort));
//                            }
//                        });
//                        stations.setOnItemClickListener(new AdapterView.OnItemClickListener()
//                        {
//                            @Override
//                            public void onItemClick(AdapterView<?> parent, View view, int position, long id) {
//                                try  {
//                                    InputMethodManager imm = (InputMethodManager)getActivity().getSystemService(getActivity().INPUT_METHOD_SERVICE);
//                                    imm.hideSoftInputFromWindow(getActivity().getCurrentFocus().getWindowToken(), 0);
//                                } catch (Exception e) {
//                                }
//
//                                int itemPosition     = position;
//                                String  itemValue    = (String) stations.getItemAtPosition(position);
//                                ed.setText(itemValue);
//                                txtHeightTo.setText(itemValue);
//                                dialog.dismiss();
//                            }
//                        });
//                        txt_title.setOnClickListener(new View.OnClickListener() {
//                            @Override
//                            public void onClick(View v) {
//                                dialog.dismiss();
//                            }
//                        });
//
//                        Window window = dialog.getWindow();
//                        window.setLayout(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT);
//                        dialog.show();
//
//                    }catch (Exception e){
//                        e.printStackTrace();
//                    }
//                }
//            });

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
                                        dialog.dismiss();
                                    }
                                }
                            });
                    dialog.show();
                    dialog.getSearchBox().setTypeface(Typeface.SERIF);
                }
            });

            sub_CasteR = new ArrayList<>();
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
                                ArrayList<SubCaste> res1= sub_CasteR;
                                for(int i=0;i<res1.size();i++){
                                    SubCaste coy1 = sub_CasteR.get(i);
                                    if(coy1.isChecked()){
                                        respoSubcaste.append(","+coy1.getName());
                                    }
                                }
                                String st6 = String.valueOf(respoSubcaste);
                                if(st6 != null && !st6.isEmpty()){
                                    String st7 = respoSubcaste.substring(1);
                                    txtSubCaste.setText(st7.toString());
                                }else {
                                    txtSubCaste.setText("");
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
                                SubCaste csd= sub_CasteR.get(itemIndex);
                                csd.checked = !csd.checked;
                                subCasteAdapter.notifyDataSetChanged();
                                castID = arr_rid.get(itemIndex);
                                if(castID != null && !castID.isEmpty()){
                                    new Get_subSect().execute();
                                }else{
                                    castID ="1";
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
            subsect  = new ArrayList<>();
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
                        final ListView smsListView = (ListView) dialog.findViewById(R.id.listViewstations);
                        TextView btnok = (TextView) dialog.findViewById(R.id.btnok);
                        smsListView.setAdapter(subsectAdapter);
                        txt_title.setText(getResources().getString(R.string.hint_userSubSect));
                        btnok.setOnClickListener(new View.OnClickListener() {
                            @Override
                            public void onClick(View v) {

                                respoSubsect = new StringBuffer();
                                ArrayList<SubSectCaste> res1= subsect;
                                for(int i=0;i<res1.size();i++){
                                    SubSectCaste coy1 = subsect.get(i);
                                    if(coy1.isChecked()){
                                        respoSubsect.append(","+coy1.getName());
                                    }
                                }
                                String st6 = String.valueOf(respoSubsect);
                                if(st6 != null && !st6.isEmpty()){
                                    String st7 = respoSubsect.substring(1);
                                    txtSubSect.setText(st7.toString());
                                }else {
                                    txtSubSect.setText("");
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
                                SubSectCaste csd= subsect.get(itemIndex);
                                csd.checked = !csd.checked;
                                subsectAdapter.notifyDataSetChanged();

                            }
                        });
                        Window window = dialog.getWindow();
                        window.setLayout(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT);
                        dialog.show();
                        }else{
                        Toast.makeText(getActivity(),"Plese select Sub caste..!",Toast.LENGTH_LONG).show();
                        }
                    }catch (Exception e){
                        e.printStackTrace();
                    }
                }
            });

        }catch (Exception ex){
            ex.printStackTrace();
        }
        marital_Status = new ArrayList<>();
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
                                txtMarital_Status.setText("Any");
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

        button_Search.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if(chkIos.isChecked()){
                    uSphoto ="Yes";
                }else{
                    uSphoto ="";
                }
                uSsex = txtgender.getText().toString().trim();
                uSagefrom = txtMinimum.getText().toString().trim();
                uSageto = txtMaximum.getText().toString().trim();
                txtHeightTo.getText().toString().trim();
                txtHeightFrom.getText().toString().trim();
                uSreligion = txtSubCaste.getText().toString().trim();
                uScaste = txtSubSect.getText().toString().trim();
                uSmstatus = txtMarital_Status.getText().toString().trim();
                uSparameater="Quick";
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
                        if(age.equals("0")){
                            for (int i = 19 ; i <= 75; i++){
                                itemAge.add(String.valueOf(i));
                            }
                            txtMinimum.setText(String.valueOf("19"));
                            txtMaximum.setText(String.valueOf("29"));
                        }else{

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
                sub_CasteR.clear();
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
            if (getActivity().isDestroyed()) {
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
}