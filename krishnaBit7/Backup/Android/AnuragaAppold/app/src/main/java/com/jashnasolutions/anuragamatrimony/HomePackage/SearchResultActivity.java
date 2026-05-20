package com.jashnasolutions.anuragamatrimony.HomePackage;

import android.annotation.SuppressLint;
import android.app.ProgressDialog;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Typeface;
import android.os.AsyncTask;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import androidx.annotation.RequiresApi;
import com.google.android.material.appbar.AppBarLayout;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.google.android.material.navigation.NavigationView;
import com.google.android.material.snackbar.Snackbar;
import androidx.core.view.GravityCompat;
import androidx.core.view.MenuItemCompat;
import androidx.drawerlayout.widget.DrawerLayout;
import androidx.appcompat.app.ActionBarDrawerToggle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.appcompat.widget.Toolbar;

import android.util.Log;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

import com.jashnasolutions.anuragamatrimony.Adpterpackage.SerachResultAdpter;
import com.jashnasolutions.anuragamatrimony.EditProfilePackage.DeleteMyProfileActivity;
import com.jashnasolutions.anuragamatrimony.EditProfilePackage.EditChangePassword;
import com.jashnasolutions.anuragamatrimony.EditProfilePackage.EditHoroscopeDetails;
import com.jashnasolutions.anuragamatrimony.EditProfilePackage.MymembershipPaidActivity;
import com.jashnasolutions.anuragamatrimony.EditProfilePackage.NewMyMembershipActivity;
import com.jashnasolutions.anuragamatrimony.EditProfilePackage.PhotoUploadActivity;
import com.jashnasolutions.anuragamatrimony.HelperClass.CircleImageView;
import com.jashnasolutions.anuragamatrimony.HelperClass.Constantss;
import com.jashnasolutions.anuragamatrimony.HelperClass.HttpHandler;
import com.jashnasolutions.anuragamatrimony.HelperClass.JSONParser;
import com.jashnasolutions.anuragamatrimony.HelperClass.SampleModel;
import com.jashnasolutions.anuragamatrimony.HelperClass.USERDATALogOut;
import com.jashnasolutions.anuragamatrimony.LoginPackage.LoginActivity;
import com.jashnasolutions.anuragamatrimony.R;

import org.json.JSONArray;
import org.json.JSONObject;
import org.json.JSONTokener;

import java.io.InputStream;
import java.net.URLEncoder;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;

import static android.content.ContentValues.TAG;

import ir.mirrajabi.searchdialog.SimpleSearchDialogCompat;
import ir.mirrajabi.searchdialog.core.BaseSearchDialogCompat;
import ir.mirrajabi.searchdialog.core.SearchResultListener;

public class SearchResultActivity extends AppCompatActivity
        implements NavigationView.OnNavigationItemSelectedListener {

    private AppBarLayout mAppBarLayout;
    private Toolbar mToolbar;
    private DrawerLayout drawer;
    private ActionBarDrawerToggle toggle;
    private NavigationView navigationView;

    private String uniqID,userdataID,dop,membertype,lastlogin,sub_Caste,mtongue,sub_Sect,emailID,name,age,sex,mstatus;
    private String photo,photo1,photo2,dob;
    private String uSsex="",uSmstatus="",uSchild="",uSagefrom="",uSageto="",uSheightfr="1",uSheightto="25",uSspecialcase="",uSreligion="",uScaste="",uSqualification="",
            uSoccupation="",uSCountry="",uSstar="",uSemployedin="",uSgotra="",uSphoto="",uSparameater="",uSkeyword="",uSpage="1",userIdsearch;
    String numcouunt = "";


    private Snackbar snackbar;
    private ProgressDialog pDialog;
    SharedPreferences pref;
    SharedPreferences.Editor editor;
    JSONParser jsonParserc = new JSONParser();
    JSONParser jsonParserc101 = new JSONParser();
    private final Handler handler = new Handler();

    private ArrayList<String> sR_userdataID= new ArrayList<String>();
    private ArrayList<String> sR_uniqID= new ArrayList<String>();
    private ArrayList<String> sR_mstatus= new ArrayList<String>();
    private ArrayList<String> sR_age= new ArrayList<String>();
    private ArrayList<String> sR_dob= new ArrayList<String>();
    private ArrayList<String> sR_religion= new ArrayList<String>();
    private ArrayList<String> sR_caste= new ArrayList<String>();
    private ArrayList<String> sR_gotra= new ArrayList<String>();
    private ArrayList<String> sR_star= new ArrayList<String>();
    private ArrayList<String> sR_height= new ArrayList<String>();
    private ArrayList<String> sR_qualification= new ArrayList<String>();
    private ArrayList<String> sR_country= new ArrayList<String>();
    private ArrayList<String> sR_state1= new ArrayList<String>();
    private ArrayList<String> sR_city= new ArrayList<String>();
    private ArrayList<String> sR_lastlogin= new ArrayList<String>();
    private ArrayList<String> sR_photo= new ArrayList<String>();
    private ArrayList<String> sR_photo1= new ArrayList<String>();
    private ArrayList<String> sR_photo2= new ArrayList<String>();
    private ArrayList<String> sR_child= new ArrayList<String>();
    private ArrayList<String> sR_expsta= new ArrayList<String>();
    private ArrayList<String> sR_smssta= new ArrayList<String>();
    private ArrayList<String> sR_vconsta= new ArrayList<String>();
    private ArrayList<String> sR_srtpro= new ArrayList<String>();
    private ArrayList<String> sR_photo_protect= new ArrayList<String>();
//    Added by VN for sorting 22june
    private ArrayList<String>sR_blocksta = new ArrayList<>();//Added sR_blocksta By VN 17July23 for showing if profile is BLOCKED
    private ArrayList<String> sR_dop = new ArrayList<String>();

    private ArrayList<String> sorted_userdataID= new ArrayList<String>();
    private ArrayList<String> sorted_uniqID= new ArrayList<String>();
    private ArrayList<String> sorted_mstatus= new ArrayList<String>();
    private ArrayList<String> sorted_age= new ArrayList<String>();
    private ArrayList<String> sorted_dob= new ArrayList<String>();
    private ArrayList<String> sorted_religion= new ArrayList<String>();
    private ArrayList<String> sorted_caste= new ArrayList<String>();
    private ArrayList<String> sorted_gotra= new ArrayList<String>();
    private ArrayList<String> sorted_star= new ArrayList<String>();
    private ArrayList<String> sorted_height= new ArrayList<String>();
    private ArrayList<String> sorted_qualification= new ArrayList<String>();
    private ArrayList<String> sorted_country= new ArrayList<String>();
    private ArrayList<String> sorted_state1= new ArrayList<String>();
    private ArrayList<String> sorted_city= new ArrayList<String>();
    private ArrayList<String> sorted_lastlogin= new ArrayList<String>();
    private ArrayList<String> sorted_photo= new ArrayList<String>();
    private ArrayList<String> sorted_photo1= new ArrayList<String>();
    private ArrayList<String> sorted_photo2= new ArrayList<String>();
    private ArrayList<String> sorted_child= new ArrayList<String>();
    private ArrayList<String> sorted_expsta= new ArrayList<String>();
    private ArrayList<String> sorted_smssta= new ArrayList<String>();
    private ArrayList<String> sorted_vconsta= new ArrayList<String>();
    private ArrayList<String> sorted_srtpro= new ArrayList<String>();
    private ArrayList<String> sorted_photo_protect= new ArrayList<String>();
    private ArrayList<String> sorted_dop = new ArrayList<String>();
    private ArrayList<String> sorted_blocksta= new ArrayList<String>();//Added sR_blocksta By VN 17July23 for showing if profile is BLOCKED
//End of VN added

    private RecyclerView recycler_viewResult;
    private RecyclerView.LayoutManager mLayoutManagerviewResult;
    private RecyclerView.Adapter mAdapterviewResult;

    private Button btnLoadMore,btnLoadMore1;
    //Newly Added for Go To pg no. Logic by VN
    private Button btnGoToPg;
    private EditText enter_page;
    private EditText txt_sort;//sorting datasorting
    private String sortCriteria="All";
    private long lv_sort = 0;
//    ends..
    int sizes1,sizes2 = 1;


    private CircleImageView hederImg;
    private View hView;
    private TextView txtHeder_ID,textViewYear,textViewYear1,txttotalno,txtpages;
    private String nextP;

//    Added by RM 22-nov 22(For paging on random click )
private String intent_uSsex="",intent_uSmstatus="",intent_uSchild="",intent_uSagefrom="",intent_uSageto="",
        intent_uSheightfr="1",intent_uSheightto="25",intent_uSspecialcase="",intent_uSreligion="",intent_uScaste="",
        intent_uSqualification="", intent_uSoccupation="",intent_uSCountry="",intent_uSstar="",intent_uSemployedin="",
        intent_uSgotra="",intent_uSphoto="",intent_uSparameater="",intent_uSkeyword="",intent_uSpage="1",intent_userIdsearch;

//    End

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_search_result);
        mToolbar = (Toolbar) findViewById(R.id.mainToolbar);
        setSupportActionBar(mToolbar);

        pref = SearchResultActivity.this.getSharedPreferences("LoginDetails", Context.MODE_PRIVATE);
        editor = pref.edit();
        uniqID = pref.getString("uniq_ID", null);
        if(uniqID != null && !uniqID.isEmpty()){
            new Profile_View().execute();
        }else{
            onBackPressed();
        }


        drawer = (DrawerLayout) findViewById(R.id.drawer_layout);
        toggle = new ActionBarDrawerToggle(
                this, drawer, mToolbar, R.string.navigation_drawer_open, R.string.navigation_drawer_close);
        drawer.addDrawerListener(toggle);
        toggle.syncState();
        navigationView = (NavigationView) findViewById(R.id.nav_viewdashbord);
        navigationView.setNavigationItemSelectedListener(this);
        navigationView.setVisibility(navigationView.VISIBLE);
        hView =  navigationView.getHeaderView(0);
        txtHeder_ID =(TextView)hView.findViewById(R.id.txtHeder_ID);
        textViewYear =(TextView)hView.findViewById(R.id.textViewYear);
        textViewYear1 =(TextView)hView.findViewById(R.id.textViewYear1);
        hederImg  =(CircleImageView)hView.findViewById(R.id.hederImg);
        recycler_viewResult =(RecyclerView)findViewById(R.id.recycler_viewResult);
        txttotalno  =(TextView)findViewById(R.id.txttotalno);
        txtpages  =(TextView)findViewById(R.id.txtpages);

        btnLoadMore =(Button)findViewById(R.id.btnLoadMore);
        btnLoadMore1 =(Button)findViewById(R.id.btnLoadMore1);

//        Added by VN 17-june
        txt_sort = (EditText)findViewById(R.id.txt_sort);//Added to sort
        btnGoToPg = (Button)findViewById(R.id.btnGoToPg);//newly added for go to page no logic
        enter_page= findViewById(R.id.enter_page);//newly added for go to page no logic
        txt_sort.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                SimpleSearchDialogCompat dialog = new SimpleSearchDialogCompat(SearchResultActivity.this, "Select Filter for Sorting",
                        "Please enter ..", null, CreatSortLst(),
                        new SearchResultListener<SampleModel>() {
                            @Override
                            public void onSelected(BaseSearchDialogCompat dialog,
                                                   SampleModel item, int position) {
                                 txt_sort.setText(item.getTitle());
                                sortCriteria = txt_sort.getText().toString();
                                if(sortCriteria.equals("Registered in 30 days")) {
                                    lv_sort = 30;
                                }else if(sortCriteria.equals("Registered in 90 days")) {
                                    lv_sort = 90;
                                } else {
                                    lv_sort = 0;
                                }
                                new CreateSearchResult().execute();
                                dialog.dismiss();
                            }
                        });
                dialog.show();
                dialog.getSearchBox().setTypeface(Typeface.SERIF);
            }
        });
//        Log.e("lv_sort: ",lv_sort );

//      ends...
        recycler_viewResult.setHasFixedSize(true);
        mLayoutManagerviewResult = new LinearLayoutManager(SearchResultActivity.this, LinearLayoutManager.VERTICAL, false);
        recycler_viewResult.setLayoutManager(mLayoutManagerviewResult);


//Commnted and added by RM 22-nov22 (for Paging on Random click )===>
//        uSsex = getIntent().getStringExtra("uSsex");
//        uSmstatus  = getIntent().getStringExtra("uSmstatus");
//        uSchild = getIntent().getStringExtra("uSchild");
//        uSagefrom = getIntent().getStringExtra("uSagefrom");
//        uSageto = getIntent().getStringExtra("uSageto");
//        uSheightfr = getIntent().getStringExtra("uSheightfr");
//        uSheightto = getIntent().getStringExtra("uSheightto");
//        uSspecialcase = getIntent().getStringExtra("uSspecialcase");
//        uSreligion = getIntent().getStringExtra("uSreligion");
//        uScaste = getIntent().getStringExtra("uScaste");
//        uSqualification = getIntent().getStringExtra("uSqualification");
//        uSoccupation = getIntent().getStringExtra("uSoccupation");
//        uSCountry = getIntent().getStringExtra("uSCountry");
//        uSstar = getIntent().getStringExtra("uSstar");
//        uSemployedin  = getIntent().getStringExtra("uSemployedin");
//        uSgotra = getIntent().getStringExtra("uSgotra");
//        uSphoto  = getIntent().getStringExtra("uSphoto");
//        uSparameater = getIntent().getStringExtra("uSparameater");
//        uSkeyword  = getIntent().getStringExtra("uSkeyword");
//        Added ==>
        intent_uSsex = getIntent().getStringExtra("uSsex");
        intent_uSmstatus  = getIntent().getStringExtra("uSmstatus");
        intent_uSchild = getIntent().getStringExtra("uSchild");
        intent_uSagefrom = getIntent().getStringExtra("uSagefrom");
        intent_uSageto = getIntent().getStringExtra("uSageto");
        intent_uSheightfr = getIntent().getStringExtra("uSheightfr");
        intent_uSheightto = getIntent().getStringExtra("uSheightto");
        intent_uSspecialcase = getIntent().getStringExtra("uSspecialcase");
        intent_uSreligion = getIntent().getStringExtra("uSreligion");
        intent_uScaste = getIntent().getStringExtra("uScaste");
        intent_uSqualification = getIntent().getStringExtra("uSqualification");
        intent_uSoccupation = getIntent().getStringExtra("uSoccupation");
        intent_uSCountry = getIntent().getStringExtra("uSCountry");
        intent_uSstar = getIntent().getStringExtra("uSstar");
        intent_uSemployedin  = getIntent().getStringExtra("uSemployedin");
        intent_uSgotra = getIntent().getStringExtra("uSgotra");
        intent_uSphoto  = getIntent().getStringExtra("uSphoto");
        intent_uSparameater = getIntent().getStringExtra("uSparameater");
        intent_uSkeyword  = getIntent().getStringExtra("uSkeyword");

        //Added uSpage to return the view profile back to same page no.
        uSpage = getIntent().getStringExtra("page");
        if(uSpage==null || uSpage.isEmpty()){
            uSpage = "1";
        }
        else{
            sizes1 = (Integer.parseInt(uSpage) )* 10 ;
            Log.e( "intentSize1: ", String.valueOf(sizes1));
            sizes2 = (Integer.parseInt(uSpage) - 1)* 10  + 1;
            int lastRecCnt = ((Integer.parseInt(uSpage) - 1)* 10) + (Integer.parseInt(Constantss.numcount)%10);
            Log.e( "lastRecCnt: ", String.valueOf(lastRecCnt));
            if (Integer.parseInt(Constantss.numcount)==lastRecCnt){
                Log.e("Constantss.numcount: ", Constantss.numcount);
                sizes1 = (Integer.parseInt(Constantss.numcount));
            }
        }
        Log.e("intent Page: ", uSpage);
//        Log.e("Constantss.numcount: ", Constantss.numcount);
        Log.e( "intent Size1: ", String.valueOf(sizes1));
        //Ends..

//        End
//  Added By VN on 19July23 to correct the backpress from viewProfile ===>Starts
        setIntentConst();
        
//        Ends.. <====


        if(intent_uSparameater != null && !intent_uSparameater.isEmpty()){
            new CreateSearchResult().execute();
        }else{
            onBackPressed();
        }
        btnLoadMore.setVisibility(btnLoadMore.VISIBLE);
        btnLoadMore1.setVisibility(btnLoadMore1.VISIBLE);
        //newly added for go to page no logic Starts by VN - 14june
        btnGoToPg.setVisibility(btnGoToPg.VISIBLE);
        btnGoToPg.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                doTheAutoRefresh();
                uSpage = enter_page.getText().toString().trim();
                int page1 = Integer.parseInt(uSpage);
                uSpage = String.valueOf(page1);
                nextP ="";
                if(uSpage != null && !uSpage.isEmpty()){
                    sizes2 =0;
                    sizes2 = ((page1 - 1 ) * 10) +1;
                    if(page1 == 1)
                      sizes1 = page1 ;
                    else
                        sizes1 = page1 * 10;
                    Log.e("GoToPage: ", String.valueOf(sizes2));
                    Log.e("GoToMax: ", String.valueOf(sizes1));
                    new CreateSearchResult().execute();
                }else {
                    uSpage = enter_page.getText().toString().trim() ;
                    new CreateSearchResult().execute();
                }
            }
        });

        //newly added for go to page no logic ends
        btnLoadMore.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View arg0) {
                doTheAutoRefresh();
                int page1 = Integer.parseInt(uSpage);
                page1 = page1 + 1;
                uSpage = String.valueOf(page1);
                nextP ="Next";
                if(uSpage != null && !uSpage.isEmpty()){
                    sizes2 = sizes1;
                    new CreateSearchResult().execute();
                }else {
                    uSpage="1";
                    new CreateSearchResult().execute();
                }
            }
        });
        btnLoadMore1.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View arg0) {
                doTheAutoRefresh();
                int page1 = Integer.parseInt(uSpage);
                page1 = page1 - 1;
                uSpage = String.valueOf(page1);
                nextP ="Pext";
                if(uSpage.equals("0")){
                    uSpage="1";
                    new CreateSearchResult().execute();
                }else {
                    if(uSpage != null && !uSpage.isEmpty()){
                        new CreateSearchResult().execute();
                    }else {
                        uSpage="1";
                        new CreateSearchResult().execute();
                    }
                }


            }
        });
        textViewYear1.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                try{
                    Intent ints = new Intent(getApplicationContext(), EditPageProfile.class);
                    startActivity(ints);
                }catch (Exception e){
                    e.printStackTrace();
                }
            }
        });


        TextView viewData1 = (TextView) MenuItemCompat.getActionView(navigationView.getMenu().findItem(R.id.menu_memb));
        viewData1.setText(" Manage My Forms");
        TextView viewData = (TextView) MenuItemCompat.getActionView(navigationView.getMenu().findItem(R.id.menu_task));
        viewData.setText(" My Tasks");



    }

    private void setIntentConst() {
//        Constantss.uSsex = null;
//        Constantss.uSmstatus = null;
//        Constantss.uSchild = null;
//        Constantss.uSagefrom= null;
//        Constantss.uSageto= null;
//        Constantss.uSheightfr= null;
//        Constantss.uSheightto= null;
//        Constantss.uSspecialcase= null;
//        Constantss.uSreligion= null;
//        Constantss.uScaste= null;
//        Constantss.uSqualification= null;
//        Constantss.uSoccupation= null;
//        Constantss.uSCountry= null;
//        Constantss.uSstar= null;
//        Constantss.uSemployedin= null;
//        Constantss.uSgotra= null;
//        Constantss.uSphoto= null;
//        Constantss.uSparameater= null;
//        Constantss.uSkeyword= null;
        Constantss.uSsex = intent_uSsex;
        Constantss.uSmstatus = intent_uSmstatus;
        Constantss.uSchild = intent_uSchild;
        Constantss.uSagefrom = intent_uSagefrom;
        Constantss.uSageto = intent_uSageto;
        Constantss.uSheightfr = intent_uSheightfr;
        Constantss.uSheightto = intent_uSheightto;
        Constantss.uSspecialcase = intent_uSspecialcase;
        Constantss.uSreligion = intent_uSreligion;
        Constantss.uScaste = intent_uScaste;
        Constantss.uSqualification = intent_uSqualification;
        Constantss.uSoccupation = intent_uSoccupation;
        Constantss.uSCountry = intent_uSCountry;
        Constantss.uSstar = intent_uSstar;
        Constantss.uSemployedin = intent_uSemployedin;
        Constantss.uSgotra = intent_uSgotra;
        Constantss.uSphoto = intent_uSphoto;
        Constantss.uSparameater = intent_uSparameater;
        Constantss.uSkeyword = intent_uSkeyword;
    }

    //Added by VN 17-june for sorting Starts
    private ArrayList<SampleModel> CreatSortLst() {
        ArrayList<SampleModel> items = new ArrayList<>();
        String[] number;
        number = getResources().getStringArray(R.array.sp_sort);
        for (int i = 0; i < number.length; i++) {
            items.add(new SampleModel(number[i]));
        }
        return items;
    }
//    Ends..

    private void doTheAutoRefresh() {
        handler.postDelayed(new Runnable() {
            @Override
            public void run() {
                doTheAutoRefresh();
            }
        }, 500);
    }

    @Override
    public void onBackPressed() {
        drawer = (DrawerLayout) findViewById(R.id.drawer_layout);
        if (drawer.isDrawerOpen(GravityCompat.START)) {
            drawer.closeDrawer(GravityCompat.START);
        } else {
            super.onBackPressed();
        }
    }

    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        // Inflate the menu; this adds items to the action bar if it is present.
        getMenuInflater().inflate(R.menu.menu_main, menu);
        return true;
    }

    @RequiresApi(api = Build.VERSION_CODES.JELLY_BEAN)
    @Override
    public boolean onOptionsItemSelected(MenuItem item) {
        int id = item.getItemId();
        if (id == R.id.action_add) {
            try{
                USERDATALogOut.logout(getApplicationContext(), "Logout Successfully");
                Intent intent = new Intent(getApplicationContext(), LoginActivity.class);
                startActivity(intent);
                finishAffinity();
            }catch (Exception ex){
                ex.printStackTrace();
            }
            return true;
        }else if (id == R.id.action_home) {
            try{
                Intent intent = new Intent(getApplicationContext(), DashboardActivity.class);
                startActivity(intent);
                finishAffinity();
            }catch (Exception ex){
                ex.printStackTrace();
            }
            return true;
        }

        return super.onOptionsItemSelected(item);
    }

    @SuppressWarnings("StatementWithEmptyBody")
    @Override
    public boolean onNavigationItemSelected(MenuItem item) {
        int id = item.getItemId();
        if (id == R.id.nav_viewProfile) {
            Intent intent = new Intent(getApplicationContext(), EditPageProfile.class);
            startActivity(intent);
        }else if (id == R.id.nav_search) {
            Intent intent = new Intent(getApplicationContext(),SearchActivity.class);
            startActivity(intent);
//        }else if (id == R.id.nav_searchbyid) {
//            Intent intents = new Intent(getApplicationContext(),SearchByIDActivity.class);
//            startActivity(intents);
        }else if (id == R.id.nav_addphoto) {
            Intent intents = new Intent(getApplicationContext(), PhotoUploadActivity.class);
            startActivity(intents);
        }else if (id == R.id.nav_Horoscope) {
            Intent intents = new Intent(getApplicationContext(), EditHoroscopeDetails.class);
            startActivity(intents);
//            Commented By VN 17July23 to Remove Add Document Page
//        }else if (id == R.id.nav_Addressidproof) {
//            Intent intents = new Intent(getApplicationContext(), EditManageDocument.class);
//            startActivity(intents);
        }else if (id == R.id.nav_shotlist) {
            Intent intents = new Intent(getApplicationContext(), ShortlistedProfilesActivity.class);
            startActivity(intents);
        }else if (id == R.id.nav_changepassword) {
            Intent intents = new Intent(getApplicationContext(), EditChangePassword.class);
            startActivity(intents);
        }else if (id == R.id.nav_messageBox) {
            Intent intents = new Intent(getApplicationContext(), MessageBoxActivity.class);
            startActivity(intents);
        }else if (id == R.id.nav_adminsuggest) {
            Intent intents = new Intent(getApplicationContext(), ProfileSuggestedActivity.class);
            startActivity(intents);
        }else if (id == R.id.nav_ViewedContacts) {
            Intent intents = new Intent(getApplicationContext(), ViewContactActivity.class);
            startActivity(intents);
        }else if (id == R.id.nav_deleteMeProfile) {
            Intent intents = new Intent(getApplicationContext(), DeleteMyProfileActivity.class);
            startActivity(intents);
        }else if (id == R.id.nav_mysaveSerach) {
            Intent intents = new Intent(getApplicationContext(), SaveSearchActivity.class);
            startActivity(intents);
        }else if (id == R.id.nav_photorequst) {
            Intent intents = new Intent(getApplicationContext(), ViewPhotorequest.class);
            startActivity(intents);
        }else if (id == R.id.nav_mymembership) {
            try{
                if(membertype.equals("Free") || membertype.equals("free")){
                    //                            Commented & Added By VN 19July23 to add new activity
//                            Intent intents = new Intent(getApplicationContext(), MymembershipActivity.class);
//                            startActivity(intents);
                    Intent intents = new Intent(getApplicationContext(), NewMyMembershipActivity.class);
                    startActivity(intents);
                }else{
                    Intent intents = new Intent(getApplicationContext(), MymembershipPaidActivity.class);
                    startActivity(intents);
                }
            }catch (Exception e){
                e.printStackTrace();
            }

        }

        drawer = (DrawerLayout) findViewById(R.id.drawer_layout);
        drawer.closeDrawer(GravityCompat.START);
        return true;
    }

    private void showProgressDialog() {
        if (pDialog == null) {
            pDialog = new ProgressDialog(SearchResultActivity.this);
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
                        if (data.has("mstatus")) {
                            if (!data.isNull("mstatus")) {
                                mstatus = data.getString("mstatus");
                            }else{
                                mstatus="";
                            }
                        }else{
                            mstatus="";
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

            if(userdataID != null && membertype != null && !membertype.isEmpty()){
                if(photo != null && !photo.isEmpty()){
                   // Picasso.with(SearchResultActivity.this).load("https://www.anuragamatrimony.com/" + photo).into(hederImg);
                    String uri = "https://www.anuragamatrimony.com/" + photo.trim();
                    new DownloadImageTask().execute(uri);
                }else {
                    if(sex.equals("Male")){
                        hederImg.setImageResource(R.mipmap.boyimage);
                    }else{
                        hederImg.setImageResource(R.mipmap.girlimage);
                    }
                }
                txtHeder_ID.setText(uniqID);
                textViewYear.setText(age+" Years/"+mstatus);

            }
        }
    }

    private class DownloadImageTask extends AsyncTask<String, Void, Bitmap> {

        public DownloadImageTask() {

        }
        protected Bitmap doInBackground(String... urls) {
            String urldisplay = urls[0];
            Bitmap mIcon11 = null;
            try {
                InputStream in = new java.net.URL(urldisplay).openStream();
                mIcon11 = BitmapFactory.decodeStream(in);
            } catch (Exception e) {
                Log.e("Error", e.getMessage());
                e.printStackTrace();
            }
            return mIcon11;
        }
        protected void onPostExecute(Bitmap result) {
            hederImg.setImageBitmap(result);

        }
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
                sR_userdataID.clear();
                sR_uniqID.clear();
                sR_mstatus.clear();
                sR_age.clear();
                sR_dob.clear();
                sR_religion.clear();
                sR_caste.clear();
                sR_gotra.clear();
                sR_star.clear();
                sR_height.clear();
                sR_qualification.clear();
                sR_country.clear();
                sR_state1.clear();
                sR_city.clear();
                sR_lastlogin.clear();
                sR_photo.clear();
                sR_photo1.clear();
                sR_photo2.clear();
                sR_child.clear();
                sR_expsta.clear();
                sR_smssta.clear();
                sR_vconsta.clear();
                sR_srtpro.clear();
                sR_dop.clear();//Added by VN 22-june for sorting
//Added by VN to clear sorting list
                sorted_age.clear();
                sorted_caste.clear();
                sorted_child.clear();
                sorted_city.clear();
                sorted_country.clear();
                sorted_dob.clear();
                sorted_dop.clear();
                sorted_expsta.clear();
                sorted_gotra.clear();
                sorted_height.clear();
                sorted_lastlogin.clear();
                sorted_mstatus.clear();
                sorted_photo.clear();
                sorted_photo1.clear();
                sorted_photo2.clear();
                sorted_photo_protect.clear();
                sorted_qualification.clear();
                sorted_religion.clear();
                sorted_smssta.clear();
                sorted_srtpro.clear();
                sorted_star.clear();
                sorted_state1.clear();
                sorted_uniqID.clear();
                sorted_userdataID.clear();
                sorted_vconsta.clear();
                sorted_blocksta.clear();//Added sR_blocksta By VN 17July23 for showing if profile is BLOCKED
//                ends

                HttpHandler sh = new HttpHandler();
//                Commented  and added by RM 22-nov 22 ===>
//                uSsex = URLEncoder.encode(uSsex, "utf-8");
//                uSmstatus = URLEncoder.encode(uSmstatus, "utf-8");
//                uSchild = URLEncoder.encode(uSchild, "utf-8");
//                uSagefrom = URLEncoder.encode(uSagefrom, "utf-8");
//                uSageto = URLEncoder.encode(uSageto, "utf-8");
//                uSheightfr = URLEncoder.encode(uSheightfr, "utf-8");
//                uSheightto = URLEncoder.encode(uSheightto, "utf-8");
//                uSspecialcase = URLEncoder.encode(uSspecialcase, "utf-8");
//                uSreligion = URLEncoder.encode(uSreligion, "utf-8");
//                uScaste = URLEncoder.encode(uScaste, "utf-8");
//                uSqualification = URLEncoder.encode(uSqualification, "utf-8");
//                uSoccupation = URLEncoder.encode(uSoccupation, "utf-8");
//                uSCountry = URLEncoder.encode(uSCountry, "utf-8");
//                uSstar = URLEncoder.encode(uSstar, "utf-8");
//                uSemployedin = URLEncoder.encode(uSemployedin, "utf-8");
//                uSgotra = URLEncoder.encode(uSgotra, "utf-8");
//                uSphoto = URLEncoder.encode(uSphoto, "utf-8");
//                uSparameater = URLEncoder.encode(uSparameater, "utf-8");
//                uSkeyword = URLEncoder.encode(uSkeyword, "utf-8");
//                uSpage = URLEncoder.encode(uSpage, "utf-8");
//                Added ==>
                uSsex = null;
                uSmstatus = null;
                uSchild = null;
                uSagefrom = null;
                uSageto = null;
                uSheightfr = null;
                uSheightto = null;
                uSspecialcase = null;
                uSreligion = null;
                uScaste = null;
                uSqualification = null;
                uSoccupation = null;
                uSCountry = null;
                uSstar = null;
                uSemployedin = null;
                uSgotra = null;
                uSphoto = null;
                uSparameater = null;
                uSkeyword = null;
//                uSpage = null;
                uSsex = URLEncoder.encode(intent_uSsex, "utf-8");
                uSmstatus = URLEncoder.encode(intent_uSmstatus, "utf-8");
                uSchild = URLEncoder.encode(intent_uSchild, "utf-8");
                uSagefrom = URLEncoder.encode(intent_uSagefrom, "utf-8");
                uSageto = URLEncoder.encode(intent_uSageto, "utf-8");
                uSheightfr = URLEncoder.encode(intent_uSheightfr, "utf-8");
                uSheightto = URLEncoder.encode(intent_uSheightto, "utf-8");
                uSspecialcase = URLEncoder.encode(intent_uSspecialcase, "utf-8");
                uSreligion = URLEncoder.encode(intent_uSreligion, "utf-8");
                uScaste = URLEncoder.encode(intent_uScaste, "utf-8");
                uSqualification = URLEncoder.encode(intent_uSqualification, "utf-8");
                uSoccupation = URLEncoder.encode(intent_uSoccupation, "utf-8");
                uSCountry = URLEncoder.encode(intent_uSCountry, "utf-8");
                uSstar = URLEncoder.encode(intent_uSstar, "utf-8");
                uSemployedin = URLEncoder.encode(intent_uSemployedin, "utf-8");
                uSgotra = URLEncoder.encode(intent_uSgotra, "utf-8");
                uSphoto = URLEncoder.encode(intent_uSphoto, "utf-8");
                uSparameater = URLEncoder.encode(intent_uSparameater, "utf-8");
                uSkeyword = URLEncoder.encode(intent_uSkeyword, "utf-8");
                uSpage = URLEncoder.encode(uSpage, "utf-8");
//                End
//                String urls ="https://www.anuragamatrimony.com/json/pages/advancesearch.php?sex="+uSsex+"&mstatus="+uSmstatus+"&child="+uSchild+"&agefrom="+uSagefrom
//                             +"&ageto="+uSageto+"&heightfr="+uSheightfr+"&heightto="+uSheightto+"&specialcase="+uSspecialcase+"&religion="+uSreligion+"&caste="+uScaste
//                             +"&qualification="+uSqualification+"&occupation="+uSoccupation+"&Country="+uSCountry+"&star="+uSstar+"&employedin="+uSemployedin+"&gotra="+uSgotra
//                             +"&photo="+uSphoto+"&parameater="+uSparameater+"&keyword="+uSkeyword+"&page="+uSpage;

//                Added by RM 7 sep 22 for search result ===>

                if(uSparameater.equals("Savesearch")){
                    pref = SearchResultActivity.this.getSharedPreferences("LoginDetails", Context.MODE_PRIVATE);
                    editor = pref.edit();
                    userIdsearch = pref.getString("uniq_ID", null);
                }else{
                    pref = SearchResultActivity.this.getSharedPreferences("LoginDetails", Context.MODE_PRIVATE);
                    editor = pref.edit();
                    userIdsearch = pref.getString("uniq_ID", null);
                }
//                End
                String urls ="https://www.anuragamatrimony.com/json/pages/advancesearch.php?sex="+uSsex+"&mstatus="+uSmstatus+"&child="+uSchild+"&agefrom="+uSagefrom
                        +"&ageto="+uSageto+"&heightfr="+uSheightfr+"&heightto="+uSheightto+"&specialcase="+uSspecialcase+"&religion="+uSreligion+"&caste="+uScaste
                        +"&qualification="+uSqualification+"&occupation="+uSoccupation+"&Country="+uSCountry+"&star="+uSstar+"&employedin="+uSemployedin+"&gotra="+uSgotra
                        +"&photo="+uSphoto+"&parameater="+uSparameater+"&keyword="+uSkeyword+"&page="+uSpage+"&uniqID="+userIdsearch;
//                End
                Log.e("UrlSearchResult",urls);
               String responseJSON = sh.makeServiceCall(urls);
                Log.d("Create Response", responseJSON.toString());

                if(uSmstatus.equals("Any")){
                    uSmstatus="Any";
                }else{

                }
//                Commented by RM 7 sep 22 ===>
//                if(uSparameater.equals("Savesearch")){
//                    pref = SearchResultActivity.this.getSharedPreferences("LoginDetails", Context.MODE_PRIVATE);
//                    editor = pref.edit();
//                    userIdsearch = pref.getString("uniq_ID", null);
//                }else{
//                    pref = SearchResultActivity.this.getSharedPreferences("LoginDetails", Context.MODE_PRIVATE);
//                    editor = pref.edit();
//                    userIdsearch = pref.getString("uniq_ID", null);
//                }
//              End

//                Commented  by RM 9 sep 22 for correct advanced search ====>
//                String url_01 = Api.App_URL+ ApiClass.url_searchResult;
//                List<NameValuePair> params101 = new ArrayList<NameValuePair>();
//                params101.add(new BasicNameValuePair("sex", uSsex.toString().trim()));
//                params101.add(new BasicNameValuePair("mstatus", uSmstatus.toString().trim()));
//                params101.add(new BasicNameValuePair("child", uSchild.toString().trim()));
//                params101.add(new BasicNameValuePair("agefrom", uSagefrom.toString().trim()));
//                params101.add(new BasicNameValuePair("ageto", uSageto.toString().trim()));
//                params101.add(new BasicNameValuePair("heightfr", uSheightfr.toString().trim()));
//                params101.add(new BasicNameValuePair("heightto", uSheightto.toString().trim()));
//                params101.add(new BasicNameValuePair("specialcase", uSspecialcase.toString().trim()));
//                params101.add(new BasicNameValuePair("religion", uSreligion.toString().trim()));
//                params101.add(new BasicNameValuePair("caste", uScaste.toString().trim()));
//                params101.add(new BasicNameValuePair("qualification", uSqualification.toString().trim()));
//                params101.add(new BasicNameValuePair("occupation", uSoccupation.toString().trim()));
//                params101.add(new BasicNameValuePair("Country", uSCountry.toString().trim()));
//                params101.add(new BasicNameValuePair("star", uSstar.toString().trim()));
//                params101.add(new BasicNameValuePair("employedin", uSemployedin.toString().trim()));
//                params101.add(new BasicNameValuePair("gotra", uSgotra.toString().trim()));
//                params101.add(new BasicNameValuePair("photo", uSphoto.toString().trim()));
//                params101.add(new BasicNameValuePair("parameater", uSparameater.toString().trim()));
//                params101.add(new BasicNameValuePair("keyword", uSkeyword.toString().trim()));
//                params101.add(new BasicNameValuePair("page", uSpage.toString().trim()));
//                params101.add(new BasicNameValuePair("uniqID", userIdsearch.toString().trim()));
////                params101.add(new BasicNameValuePair("dop",uSdop.toString().trim()));//Added by VN 22-june for sorting
//                JSONObject json101 = jsonParserc101.makeHttpRequest( url_01,"POST", params101);
//                End

//      Added by RM 9 sep 22 for correct advanced search ===>
                JSONObject json101 = new JSONObject(responseJSON);
//          End
                Log.d("Create Response", json101.toString());
                Log.d("Searchjson", json101.toString());
//                Log.d("Url_01", url_01);
                if (json101 != null) {
                    String addcont =json101.getString("search");
                    Object jsonResult = new JSONTokener(addcont).nextValue();
                    if(jsonResult instanceof JSONObject){
                        JSONObject jsonObj5 = new JSONObject(addcont);

                        if (jsonObj5.has("num")) {
                            if (!jsonObj5.isNull("num")) {
                                numcouunt = jsonObj5.getString("num");
                            }
                        }

                        String userdataID = "";
                        if (jsonObj5.has("userdataID")) {
                            if (!jsonObj5.isNull("userdataID")) {
                                userdataID = jsonObj5.getString("userdataID");
                            }
                        }
                        String useruniqID = "";
                        if (jsonObj5.has("uniqID")) {
                            if (!jsonObj5.isNull("uniqID")) {
                                useruniqID = jsonObj5.getString("uniqID");
                            }
                        }
                        String mstatus = "";
                        if (jsonObj5.has("mstatus")) {
                            if (!jsonObj5.isNull("mstatus")) {
                                mstatus = jsonObj5.getString("mstatus");
                            }
                        }
                        String age = "";
                        if (jsonObj5.has("age")) {
                            if (!jsonObj5.isNull("age")) {
                                age = jsonObj5.getString("age");
                            }
                        }
                        String dob = "";
                        if (jsonObj5.has("dob")) {
                            if (!jsonObj5.isNull("dob")) {
                                dob = jsonObj5.getString("dob");
                            }
                        }
                        String religion = "";
                        if (jsonObj5.has("religion")) {
                            if (!jsonObj5.isNull("religion")) {
                                religion = jsonObj5.getString("religion");
                            }
                        }
                        String caste = "";
                        if (jsonObj5.has("caste")) {
                            if (!jsonObj5.isNull("caste")) {
                                caste = jsonObj5.getString("caste");
                            }
                        }
                        String gotra = "";
                        if (jsonObj5.has("gotra")) {
                            if (!jsonObj5.isNull("gotra")) {
                                gotra = jsonObj5.getString("gotra");
                            }
                        }
                        String star = "";
                        if (jsonObj5.has("star")) {
                            if (!jsonObj5.isNull("star")) {
                                star = jsonObj5.getString("star");
                            }
                        }
                        String height = "";
                        if (jsonObj5.has("height")) {
                            if (!jsonObj5.isNull("height")) {
                                height = jsonObj5.getString("height");
                            }
                        }
                        String qualification = "";
                        if (jsonObj5.has("qualification")) {
                            if (!jsonObj5.isNull("qualification")) {
                                qualification = jsonObj5.getString("qualification");
                            }
                        }
                        String country = "";
                        if (jsonObj5.has("country")) {
                            if (!jsonObj5.isNull("country")) {
                                country = jsonObj5.getString("country");
                            }
                        }
                        String state1 = "";
                        if (jsonObj5.has("state1")) {
                            if (!jsonObj5.isNull("state1")) {
                                state1 = jsonObj5.getString("state1");
                            }
                        }
                        String city = "";
                        if (jsonObj5.has("city")) {
                            if (!jsonObj5.isNull("city")) {
                                city = jsonObj5.getString("city");
                            }
                        }
                        String lastlogin = "";
                        if (jsonObj5.has("lastlogin")) {
                            if (!jsonObj5.isNull("lastlogin")) {
                                lastlogin = jsonObj5.getString("lastlogin");
                            }
                        }
                        String photo = "";
                        if (jsonObj5.has("photo")) {
                            if (!jsonObj5.isNull("photo")) {
                                photo = jsonObj5.getString("photo");
                            }
                        }
                        String photo1 = "";
                        if (jsonObj5.has("photo1")) {
                            if (!jsonObj5.isNull("photo1")) {
                                photo1 = jsonObj5.getString("photo1");
                            }
                        }
                        String photo2 = "";
                        if (jsonObj5.has("photo2")) {
                            if (!jsonObj5.isNull("photo2")) {
                                photo2 = jsonObj5.getString("photo2");
                            }
                        }
                        String child = "";
                        if (jsonObj5.has("child")) {
                            if (!jsonObj5.isNull("child")) {
                                child = jsonObj5.getString("child");
                            }
                        }
                        String expsta = "";
                        if (jsonObj5.has("expsta")) {
                            if (!jsonObj5.isNull("expsta")) {
                                expsta = jsonObj5.getString("expsta");
                            }
                        }

                        String smssta = "";
                        if (jsonObj5.has("smssta")) {
                            if (!jsonObj5.isNull("smssta")) {
                                smssta = jsonObj5.getString("smssta");
                            }
                        }

                        String vconsta = "";
                        if (jsonObj5.has("vconsta")) {
                            if (!jsonObj5.isNull("vconsta")) {
                                vconsta = jsonObj5.getString("vconsta");
                            }
                        }

                        String srtpro = "";
                        if (jsonObj5.has("srtpro")) {
                            if (!jsonObj5.isNull("srtpro")) {
                                srtpro = jsonObj5.getString("srtpro");
                            }
                        }

                        String photo_protect = "";
                        if (jsonObj5.has("photo_protect")) {
                            if (!jsonObj5.isNull("photo_protect")) {
                                photo_protect = jsonObj5.getString("photo_protect");
                            }
                        }
//                        Added by VN 22-june for sorting
                        String dop = "";
                        if(jsonObj5.has("dop")){
                            if(!jsonObj5.isNull("dop")){
                                dop = jsonObj5.getString("dop");
                            }
                        }
//                        Ends..
                        //Added sR_blocksta By VN 17July23 for showing if profile is BLOCKED
//                        commented By VN 25Aug23 to include new fieldname as blockstatus
//                        String blocksta = "";
//                        if(jsonObj5.has("block")){
//                            if(!jsonObj5.isNull("block")){
//                                blocksta = jsonObj5.getString("block");
//                            }
//                        }
                        String blocksta = "";
                        if(jsonObj5.has("blockstatus")){
                            if(!jsonObj5.isNull("blockstatus")){
                                blocksta = jsonObj5.getString("blockstatus");
                            }
                        }
                        //Ends..


                        sR_userdataID.add(userdataID);
                        sR_uniqID.add(useruniqID);
                        sR_mstatus.add(mstatus);
                        sR_age.add(age);
                        sR_dob.add(dob);
                        sR_religion.add(religion);
                        sR_caste.add(caste);
                        sR_gotra.add(gotra);
                        sR_star.add(star);
                        sR_height.add(height);
                        sR_qualification.add(qualification);
                        sR_country.add(country);
                        sR_state1.add(state1);
                        sR_city.add(city);
                        sR_lastlogin.add(lastlogin);
                        sR_photo.add(photo);
                        sR_photo1.add(photo1);
                        sR_photo2.add(photo2);
                        sR_child.add(child);
                        sR_expsta.add(expsta);
                        sR_smssta.add(smssta);
                        sR_vconsta.add(vconsta);
                        sR_srtpro.add(srtpro);
                        sR_photo_protect.add(photo_protect);
                        sR_dop.add(dop);
                        sR_blocksta.add(blocksta);//Added sR_blocksta By VN 17July23 for showing if profile is BLOCKED

                    }else {
                        JSONArray rel = json101.getJSONArray("search");
                        for (int i = 0; i < rel.length(); i++) {
                            JSONObject jsonObj5 = rel.getJSONObject(i);
                            Log.d("Search json5", jsonObj5.toString());
                            if (jsonObj5.has("num")) {
                                if (!jsonObj5.isNull("num")) {
                                    numcouunt = jsonObj5.getString("num");
                                }
                            }

                            String userdataID = "";
                            if (jsonObj5.has("userdataID")) {
                                if (!jsonObj5.isNull("userdataID")) {
                                    userdataID = jsonObj5.getString("userdataID");
                                }
                            }
                            String useruniqID = "";
                            if (jsonObj5.has("uniqID")) {
                                if (!jsonObj5.isNull("uniqID")) {
                                    useruniqID = jsonObj5.getString("uniqID");
                                }
                            }
                            String mstatus = "";
                            if (jsonObj5.has("mstatus")) {
                                if (!jsonObj5.isNull("mstatus")) {
                                    mstatus = jsonObj5.getString("mstatus");
                                }
                            }
                            String age = "";
                            if (jsonObj5.has("age")) {
                                if (!jsonObj5.isNull("age")) {
                                    age = jsonObj5.getString("age");
                                }
                            }
                            String dob = "";
                            if (jsonObj5.has("dob")) {
                                if (!jsonObj5.isNull("dob")) {
                                    dob = jsonObj5.getString("dob");
                                }
                            }
                            String religion = "";
                            if (jsonObj5.has("religion")) {
                                if (!jsonObj5.isNull("religion")) {
                                    religion = jsonObj5.getString("religion");
                                }
                            }
                            String caste = "";
                            if (jsonObj5.has("caste")) {
                                if (!jsonObj5.isNull("caste")) {
                                    caste = jsonObj5.getString("caste");
                                }
                            }
                            String gotra = "";
                            if (jsonObj5.has("gotra")) {
                                if (!jsonObj5.isNull("gotra")) {
                                    gotra = jsonObj5.getString("gotra");
                                }
                            }
                            String star = "";
                            if (jsonObj5.has("star")) {
                                if (!jsonObj5.isNull("star")) {
                                    star = jsonObj5.getString("star");
                                }
                            }
                            String height = "";
                            if (jsonObj5.has("height")) {
                                if (!jsonObj5.isNull("height")) {
                                    height = jsonObj5.getString("height");
                                }
                            }
                            String qualification = "";
                            if (jsonObj5.has("qualification")) {
                                if (!jsonObj5.isNull("qualification")) {
                                    qualification = jsonObj5.getString("qualification");
                                }
                            }
                            String country = "";
                            if (jsonObj5.has("country")) {
                                if (!jsonObj5.isNull("country")) {
                                    country = jsonObj5.getString("country");
                                }
                            }
                            String state1 = "";
                            if (jsonObj5.has("state1")) {
                                if (!jsonObj5.isNull("state1")) {
                                    state1 = jsonObj5.getString("state1");
                                }
                            }
                            String city = "";
                            if (jsonObj5.has("city")) {
                                if (!jsonObj5.isNull("city")) {
                                    city = jsonObj5.getString("city");
                                }
                            }
                            String lastlogin = "";
                            if (jsonObj5.has("lastlogin")) {
                                if (!jsonObj5.isNull("lastlogin")) {
                                    lastlogin = jsonObj5.getString("lastlogin");
                                }
                            }
                            String photo = "";
                            if (jsonObj5.has("photo")) {
                                if (!jsonObj5.isNull("photo")) {
                                    photo = jsonObj5.getString("photo");
                                }
                            }
                            String photo1 = "";
                            if (jsonObj5.has("photo1")) {
                                if (!jsonObj5.isNull("photo1")) {
                                    photo1 = jsonObj5.getString("photo1");
                                }
                            }
                            String photo2 = "";
                            if (jsonObj5.has("photo2")) {
                                if (!jsonObj5.isNull("photo2")) {
                                    photo2 = jsonObj5.getString("photo2");
                                }
                            }
                            String child = "";
                            if (jsonObj5.has("child")) {
                                if (!jsonObj5.isNull("child")) {
                                    child = jsonObj5.getString("child");
                                }
                            }
                            String expsta = "";
                            if (jsonObj5.has("expsta")) {
                                if (!jsonObj5.isNull("expsta")) {
                                    expsta = jsonObj5.getString("expsta");
                                }
                            }

                            String smssta = "";
                            if (jsonObj5.has("smssta")) {
                                if (!jsonObj5.isNull("smssta")) {
                                    smssta = jsonObj5.getString("smssta");
                                }
                            }

                            String vconsta = "";
                            if (jsonObj5.has("vconsta")) {
                                if (!jsonObj5.isNull("vconsta")) {
                                    vconsta = jsonObj5.getString("vconsta");
                                }
                            }

                            String srtpro = "";
                            if (jsonObj5.has("srtpro")) {
                                if (!jsonObj5.isNull("srtpro")) {
                                    srtpro = jsonObj5.getString("srtpro");
                                }
                            }
                            String photo_protect = "";
                            if (jsonObj5.has("photo_protect")) {
                                if (!jsonObj5.isNull("photo_protect")) {
                                    photo_protect = jsonObj5.getString("photo_protect");
                                }
                            }
//                            Added by VN 22june for sorting
                            String dop = "";
                            if(jsonObj5.has("dop")){
                                if(!jsonObj5.isNull("dop")){
                                    dop = jsonObj5.getString("dop");
                                }
                            }
//                            ends..
                            //Added sR_blocksta By VN 17July23 for showing if profile is BLOCKED
//                            changed By VN 25Aug23 field name from"block" to "blockstatus"
                            String blocksta = "";
                            if(jsonObj5.has("blockstatus")){
                                if(!jsonObj5.isNull("blockstatus")){
                                    blocksta = jsonObj5.getString("blockstatus");
                                }
                            }
                            //Ends..


                            sR_userdataID.add(userdataID);
                            sR_uniqID.add(useruniqID);
                            sR_mstatus.add(mstatus);
                            sR_age.add(age);
                            sR_dob.add(dob);
                            sR_religion.add(religion);
                            sR_caste.add(caste);
                            sR_gotra.add(gotra);
                            sR_star.add(star);
                            sR_height.add(height);
                            sR_qualification.add(qualification);
                            sR_country.add(country);
                            sR_state1.add(state1);
                            sR_city.add(city);
                            sR_lastlogin.add(lastlogin);
                            sR_photo.add(photo);
                            sR_photo1.add(photo1);
                            sR_photo2.add(photo2);
                            sR_child.add(child);
                            sR_expsta.add(expsta);
                            sR_smssta.add(smssta);
                            sR_vconsta.add(vconsta);
                            sR_srtpro.add(srtpro);
                            sR_photo_protect.add(photo_protect);
                            sR_dop.add(dop);
                            sR_blocksta.add(blocksta);//Added sR_blocksta By VN 17July23 for showing if profile is BLOCKED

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
            if (SearchResultActivity.this.isDestroyed()) {
                return;
            }
            dismissProgressDialog();
            if(sR_userdataID != null && !sR_userdataID.isEmpty()){
                int  sizes01=0;
//                comment start by RK
//              int  sizes01 = sR_userdataID.size();
//             if(nextP != null && !nextP.isEmpty()) {
//                 if(nextP.equals("Next")){
//                     if(uSpage.equals("1")){
//                         sizes1 = sizes01;
//                         txtpages.setText("Showing  : "+sizes2+"  To "+String.valueOf(sizes01));
//                     }else{
//                         sizes2 = sizes2 +1;
//                         sizes1 = sizes1 + sizes01;
//                         txtpages.setText("Showing  : "+sizes2+"  To "+String.valueOf(sizes1));
//                     }
//                 }else if(nextP.equals("Pext")){
//                     if(uSpage.equals("1")){
//                         sizes2 = 1;
//                         txtpages.setText("Showing  : "+sizes2+"  To "+String.valueOf(sizes01));
//                     }else{
//                         sizes2 = sizes2 - 1;
//                         sizes1 = sizes1 - sizes01;
//                         sizes2 = sizes2 - sizes01;
//                         txtpages.setText("Showing  : "+sizes2+"  To "+String.valueOf(sizes1));
//                     }
//                 }
//             }else{
//                 if(uSpage.equals("1")){
//                     sizes1 = sizes01;
//                     txtpages.setText("Showing  : "+sizes2+"  To "+String.valueOf(sizes01));
//                 }else{
//
////                     sizes1 = sizes1 + sizes01; Corrected for Go to page no. logic
//                     txtpages.setText("Showing  : "+sizes2+"  To "+String.valueOf(sizes1));
//                 }
//             }
//                comment end by RK

                btnLoadMore1.setVisibility(btnLoadMore1.VISIBLE);
                btnLoadMore.setVisibility(btnLoadMore.VISIBLE);
                //Commented By VN 4-jan-23 to correct the scrollposition
//                recycler_viewResult.getLayoutManager().scrollToPosition(1);
                recycler_viewResult.getLayoutManager().scrollToPosition(0);
//                end..

                txttotalno.setText("Matching Profiles  :  "+numcouunt);
                Constantss.numcount = numcouunt;
                Log.e("numcount: ", String.valueOf(numcouunt));
//                added by VN 22-june for sorting
                Log.e("lv_sort beforeIF: ", String.valueOf(lv_sort));
                if(lv_sort != 0){
                    Log.e("In if: ", String.valueOf(lv_sort));
                    Date d = new Date();
                    Log.e("BFor: ", String.valueOf(sR_uniqID.size()));
                    for (int i = 0 ;i < sR_uniqID.size(); i++){
                        Log.e("inFor: ", String.valueOf(sR_uniqID.size()));
                        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd hh:mm:ss");
                        SimpleDateFormat outsdf = new SimpleDateFormat("yyyy-MM-dd");
                        Date strDate = null, strEndDate = null;
                        String inDate;
                        try {
                            inDate= new SimpleDateFormat("yyyy-MM-dd").format(d);
                            strDate = outsdf.parse(inDate);
                            strEndDate = sdf.parse(sR_dop.get(i));
                            Log.e( "strDate: ", strDate.toString());
                            Log.e( "strEndDate: ", strEndDate.toString());
                            // Calucalte time difference in milliseconds
                            long time_difference = strDate.getTime() - strEndDate.getTime();
                            // Calucalte time difference in days
                            long days_difference = (time_difference / (1000*60*60*24)) % 365;
                            Log.e( "time_difference: ", String.valueOf(days_difference));
                            Log.e("onPostExecute: lvsort", String.valueOf(lv_sort));
                            if (days_difference <= lv_sort){
                                sorted_userdataID.add(sR_userdataID.get(i));
                                sorted_uniqID.add(sR_uniqID.get(i));
                                sorted_mstatus.add(sR_mstatus.get(i));
                                sorted_age.add(sR_age.get(i));
                                sorted_dob.add(sR_dob.get(i));
                                sorted_religion.add(sR_religion.get(i));
                                sorted_caste.add(sR_caste.get(i));
                                sorted_gotra.add(sR_gotra.get(i));
                                sorted_star.add(sR_star.get(i));
                                sorted_height.add(sR_height.get(i));
                                sorted_qualification.add(sR_qualification.get(i));
                                sorted_country.add(sR_country.get(i));
                                sorted_state1.add(sR_state1.get(i));
                                sorted_city.add(sR_city.get(i));
                                sorted_lastlogin.add(sR_lastlogin.get(i));
                                sorted_photo.add(sR_photo.get(i));
                                sorted_photo1.add(sR_photo1.get(i));
                                sorted_photo2.add(sR_photo2.get(i));
                                sorted_child.add(sR_child.get(i));
                                sorted_expsta.add(sR_expsta.get(i));
                                sorted_smssta.add(sR_smssta.get(i));
                                sorted_vconsta.add(sR_vconsta.get(i));
                                sorted_srtpro.add(sR_srtpro.get(i));
                                sorted_photo_protect.add(sR_photo_protect.get(i));
                                sorted_dop.add(sR_dop.get(i));
                                sorted_blocksta.add(sR_blocksta.get(i));//Added sR_blocksta By VN 17July23 for showing if profile is BLOCKED

                            }
                        } catch (ParseException e) {
                            Log.e( "onPostExecute: ", e.getMessage());
                            e.printStackTrace();
                        }
                    }
                    numcouunt = String.valueOf(sorted_uniqID.size());
                    txttotalno.setText("Matching Profiles  :  "+numcouunt);
                    Constantss.numcount = numcouunt;
                    sizes01 = sorted_userdataID.size();

                    mAdapterviewResult = new SerachResultAdpter(
                            SearchResultActivity.this,sorted_userdataID,sorted_uniqID,
                            sorted_mstatus,sorted_age,sorted_dob,sorted_religion,sorted_caste,sorted_gotra,
                            sorted_star, sorted_height,sorted_qualification,sorted_country,sorted_state1,sorted_city,
                            sorted_lastlogin,sorted_photo,sorted_photo1,sorted_photo2,sorted_child,sorted_expsta,
                            sorted_smssta,sorted_vconsta,sorted_srtpro,sorted_photo_protect,uSsex, uSpage, sR_blocksta,
                            "S");//Added sR_blocksta By VN 17July23 for showing if profile is BLOCKED

                } else {
                    sizes01 = sR_userdataID.size();

                    mAdapterviewResult = new SerachResultAdpter(SearchResultActivity.this, sR_userdataID, sR_uniqID, sR_mstatus, sR_age, sR_dob, sR_religion, sR_caste, sR_gotra, sR_star,
                            sR_height, sR_qualification, sR_country, sR_state1, sR_city, sR_lastlogin,
                            sR_photo, sR_photo1, sR_photo2, sR_child, sR_expsta, sR_smssta, sR_vconsta,
                            sR_srtpro, sR_photo_protect, uSsex, uSpage, sR_blocksta, "S");//Added sR_blocksta By VN 17July23 for showing if profile is BLOCKED
                }
//                added by RK

                if(nextP != null && !nextP.isEmpty()) {
                    if(nextP.equals("Next")){
                        if(uSpage.equals("1")){
                            sizes1 = sizes01;
                            txtpages.setText("Showing  : "+sizes2+"  To "+String.valueOf(sizes01));
                        }else{
                            sizes2 = sizes2 +1;
                            sizes1 = sizes1 + sizes01;
                            txtpages.setText("Showing  : "+sizes2+"  To "+String.valueOf(sizes1));
                        }
                    }else if(nextP.equals("Pext")){
                        if(uSpage.equals("1")){
                            sizes2 = 1;
                            txtpages.setText("Showing  : "+sizes2+"  To "+String.valueOf(sizes01));
                        }else{
//                            sizes2 = sizes2 - 1;
                            sizes1 = sizes1 - sizes01;
                            sizes2 = sizes2 - sizes01;
                            txtpages.setText("Showing  : "+sizes2+"  To "+String.valueOf(sizes1));
                        }
                    }
                }else{
                    if(uSpage.equals("1")){
                        sizes1 = sizes01;
                        txtpages.setText("Showing  : "+sizes2+"  To "+String.valueOf(sizes01));
                    }else{

//                     sizes1 = sizes1 + sizes01; Corrected for Go to page no. logic
                        txtpages.setText("Showing  : "+sizes2+"  To "+String.valueOf(sizes1));
                    }
                }
                Log.e("Size2", String.valueOf(sizes2));
                Log.e("Size1", String.valueOf(sizes1));
                recycler_viewResult.setAdapter(mAdapterviewResult);
            }else{
                final BottomSheetDialog dialog = new BottomSheetDialog(SearchResultActivity.this);
                dialog.setContentView(R.layout.bottomdialogbox);
                dialog.setCancelable(true);
                TextView txt_messges = (TextView) dialog.findViewById(R.id.txt_messges);
                txt_messges.setText("No Profiles found!!");
                CardView crdSubmit = (CardView) dialog.findViewById(R.id.declineButton);
                crdSubmit.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public void onClick(View view) {
                        dialog.dismiss();
                        onBackPressed();
                        SearchResultActivity.this.finish();

                    }
                });
                dialog.show();
            }

        }
    }

}