package com.jashnasolutions.anuragamatrimony.HomePackage;

import android.annotation.SuppressLint;
import android.app.Dialog;
import android.app.ProgressDialog;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.AsyncTask;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.provider.Settings;
import androidx.annotation.RequiresApi;
import com.google.android.material.appbar.AppBarLayout;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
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
import android.text.TextUtils;
import android.util.Log;
import android.view.KeyEvent;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

import com.jashnasolutions.anuragamatrimony.EditProfilePackage.DeleteMyProfileActivity;
import com.jashnasolutions.anuragamatrimony.EditProfilePackage.EditChangePassword;
import com.jashnasolutions.anuragamatrimony.EditProfilePackage.EditHoroscopeDetails;
import com.jashnasolutions.anuragamatrimony.EditProfilePackage.EditManageDocument;
import com.jashnasolutions.anuragamatrimony.EditProfilePackage.MymembershipActivity;
import com.jashnasolutions.anuragamatrimony.EditProfilePackage.MymembershipPaidActivity;
import com.jashnasolutions.anuragamatrimony.EditProfilePackage.NewMyMembershipActivity;
import com.jashnasolutions.anuragamatrimony.EditProfilePackage.PhotoUploadActivity;
import com.jashnasolutions.anuragamatrimony.EditProfilePackage.Privatephoto;
import com.jashnasolutions.anuragamatrimony.HelperClass.Age;
import com.jashnasolutions.anuragamatrimony.HelperClass.AgeCalculator;
import com.jashnasolutions.anuragamatrimony.HelperClass.Api;
import com.jashnasolutions.anuragamatrimony.HelperClass.ApiClass;
import com.jashnasolutions.anuragamatrimony.HelperClass.CircleImageView;
import com.jashnasolutions.anuragamatrimony.HelperClass.HttpHandler;
import com.jashnasolutions.anuragamatrimony.HelperClass.JSONParser;
import com.jashnasolutions.anuragamatrimony.HelperClass.PrefManager;
import com.jashnasolutions.anuragamatrimony.HelperClass.USERDATALogOut;
import com.jashnasolutions.anuragamatrimony.LoginPackage.LoginActivity;
import com.jashnasolutions.anuragamatrimony.R;
import com.google.firebase.iid.FirebaseInstanceId;
import com.squareup.picasso.Picasso;

import org.apache.http.NameValuePair;
import org.apache.http.message.BasicNameValuePair;
import org.json.JSONArray;
import org.json.JSONObject;

import java.io.File;
import java.io.InputStream;
import java.net.URLEncoder;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.StringTokenizer;

import static android.content.ContentValues.TAG;

public class DashboardActivity extends AppCompatActivity
        implements NavigationView.OnNavigationItemSelectedListener {


    private AppBarLayout mAppBarLayout;
    private Toolbar mToolbar;
    private FloatingActionButton fab;
    private DrawerLayout drawer;
    private ActionBarDrawerToggle toggle;
    private NavigationView navigationView;
    private View hView;
    private TextView txtHeder_ID,textViewYear,textViewYear1,txtmembershipshow;
    private TextView lin_profileSuggest;
    String passphotoprivce,messageviewa,Comment;


    private TextView txtviewmarq,txtviewmarq1,txtmatchingViewAll,txtSuggestViewAll,txtnames,txtnames1,txtprofilecomp,txtfreemembership;
    private TextView txtupgredmember1,txtmembersine,txtlastlogin,txtupgredmemberdate,intAccepted,intView,txtshotlistprofile,txtphoto,btn_viewastrodetail;
    int counts =0;
    private TextView txtmembershipshow11;
    Button btnnew;

    private String userdataID,uniqID,emailID,name,age,sex,mstatus,child,childLiving,employedin,height,heightNo,wt,regtype;
    private String bodytype,complexion,specialcase,bloodgroup,qualification,qdetail,occupation,occudetail,income,mobilenovier;
    private String mtongue,pincode,subcaste,gotra,star,rasi,horoscope,manglik,state1,city,address,mobile,aboutme,messageSendotp;
    private String postedby,photo,dob,f2,f3,photo1,photo2,Citizenship,Country,foodpref,incomeno,empid,birthplace,birthtime;
    private String gan,nadi,nri,smoke,drink="No",paada,other_mtongue,birthbaldasa,hobby,otherhobby,interests,otherinterest,lastlogin,LastLogin;
    private String sub_Caste,sub_Sect,membertype,dop,message,rstatus,suSex,uSpage="1",mdateto,familyId,PartnerID,aboutf,mobile_verify,count;
    private String photo_approval,passw,verified,phone,matchastro;
    private Snackbar snackbar;
    private ProgressDialog pDialog;
    SharedPreferences pref;
    SharedPreferences.Editor editor;
    JSONParser jsonParserc = new JSONParser();
    private CircleImageView hederImg,imageProfile,img_Memship;

    //    private RecyclerView recycler_SuggAdmin;
    private RecyclerView.LayoutManager mLayoutManagerSuggAdmin;
    private RecyclerView.Adapter mAdapterSuggAdmin;

    private RecyclerView recycler_matchingProfile;
    private RecyclerView.LayoutManager mLayoutManagermatchingProfile;
    private RecyclerView.Adapter mAdaptermatchingProfile;
    private LinearLayout linerviewcontact,linarbtn,lin_astrological;
    private final Handler handler = new Handler();

    private CardView cardfree,cardpaid;
    String  intrestsendaccept,intrestreceivedpending,intrestreceivedviewed;;


    private ArrayList<String> SuAdminuserdataID = new ArrayList<String>();
    private ArrayList<String> SuAdminuniqID = new ArrayList<String>();
    private ArrayList<String> SuAdminmstatus = new ArrayList<String>();
    private ArrayList<String> SuAdminage = new ArrayList<String>();
    private ArrayList<String> SuAdminreligion = new ArrayList<String>();
    private ArrayList<String> SuAdmincaste = new ArrayList<String>();
    private ArrayList<String> SuAdminphoto = new ArrayList<String>();
    private ArrayList<String> SuAdminphoto1 = new ArrayList<String>();

    private ArrayList<String> mpAdminuserdataID = new ArrayList<String>();
    private ArrayList<String> mpAdminuniqID = new ArrayList<String>();
    private ArrayList<String> mpAdminmstatus = new ArrayList<String>();
    private ArrayList<String> mpAdminage = new ArrayList<String>();
    private ArrayList<String> mpAdminreligion = new ArrayList<String>();
    private ArrayList<String> mpAdmincaste = new ArrayList<String>();
    private ArrayList<String> mpAdminphoto = new ArrayList<String>();
    private ArrayList<String> mpAdminphoto1 = new ArrayList<String>();

    private ArrayList<String> ints_acceptedPid = new ArrayList<String>();
    private ArrayList<String> ints_PendingPid = new ArrayList<String>();
    private ArrayList<String> ints_ViewPid = new ArrayList<String>();
    private ArrayList<String> arr_profile= new ArrayList<String>();
    private ArrayList<String> arr_profileper= new ArrayList<String>();
    private ArrayList<String> arr_profileper1= new ArrayList<String>();

    String refreshedToken;


    @SuppressWarnings("deprecation")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_dashboard);
        mToolbar = (Toolbar) findViewById(R.id.mainToolbar);
        setSupportActionBar(mToolbar);

        if (isOnline()) {
            Toast.makeText(DashboardActivity.this, "Connected to Internet", Toast.LENGTH_SHORT).show();



            pref = DashboardActivity.this.getSharedPreferences("LoginDetails", Context.MODE_PRIVATE);
            editor = pref.edit();
            uniqID = pref.getString("uniq_ID", null);
            if(uniqID != null && !uniqID.isEmpty()){
                new Profile_View().execute();
                new Viewmessagedecline().execute();
                new Get_1().execute();
                new Get_percent1().execute();
            }else{
                onBackPressed();
            }
            fab = (FloatingActionButton) findViewById(R.id.fab);
            fab.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View view) {
                    Intent intents = new Intent(getApplicationContext(),SearchActivity.class);
                    startActivity(intents);
                }
            });
            drawer = (DrawerLayout) findViewById(R.id.drawer_layout);
            toggle = new ActionBarDrawerToggle(
                    this, drawer, mToolbar, R.string.navigation_drawer_open, R.string.navigation_drawer_close);
            drawer.addDrawerListener(toggle);
            toggle.syncState();
            navigationView = (NavigationView) findViewById(R.id.nav_viewdashbord);
            navigationView.setNavigationItemSelectedListener(this);

            hView =  navigationView.getHeaderView(0);
            txtHeder_ID =(TextView)hView.findViewById(R.id.txtHeder_ID);
            txtphoto =(TextView)findViewById(R.id.txtphoto);
            textViewYear =(TextView)hView.findViewById(R.id.textViewYear);
            textViewYear1 =(TextView)hView.findViewById(R.id.textViewYear1);
            hederImg  =(CircleImageView)hView.findViewById(R.id.hederImg);
            txtviewmarq =(TextView)findViewById(R.id.txtviewmarq);
            txtviewmarq1 =(TextView)findViewById(R.id.txtviewmarq1);
            txtupgredmember1 =(TextView)findViewById(R.id.txtupgredmember1);
            txtmembersine =(TextView)findViewById(R.id.txtmembersine);
            txtlastlogin =(TextView)findViewById(R.id.txtlastlogin);
            imageProfile =(CircleImageView)findViewById(R.id.imageProfile);
            img_Memship=(CircleImageView)findViewById(R.id.img_Memship);
            txtmatchingViewAll =(TextView)findViewById(R.id.txtmatchingViewAll);
            txtSuggestViewAll =(TextView)findViewById(R.id.txtSuggestViewAll);
            txtupgredmemberdate =(TextView)findViewById(R.id.txtupgredmemberdate);
            txtnames =(TextView)findViewById(R.id.txtnames);
            txtnames1 =(TextView)findViewById(R.id.txtnames1);
            intAccepted =(TextView)findViewById(R.id.intAccepted);
            intView =(TextView)findViewById(R.id.intView);
            txtprofilecomp =(TextView)findViewById(R.id.txtprofilecomp);
            txtshotlistprofile =(TextView)findViewById(R.id.txtshotlistprofile);
            txtmembershipshow =(TextView)findViewById(R.id.txtmembershipshow);
            txtfreemembership =(TextView)findViewById(R.id.txtfreemembership);
            txtmembershipshow11 =(TextView)findViewById(R.id.txtmembershipshow11);
            linerviewcontact =(LinearLayout)findViewById(R.id.linerviewcontact);
            linarbtn =(LinearLayout)findViewById(R.id.linarbtn);
            cardfree =(CardView)findViewById(R.id.cardfree);
            cardpaid =(CardView)findViewById(R.id.cardpaid);
//        recycler_SuggAdmin =(RecyclerView)findViewById(R.id.recycler_SuggAdmin);
            recycler_matchingProfile =(RecyclerView)findViewById(R.id.recycler_matchingProfile);
            txtviewmarq1.setVisibility(txtviewmarq1.GONE);
            linerviewcontact.setVisibility(linerviewcontact.GONE);
            txtmembershipshow.setVisibility(txtmembershipshow.GONE);
            txtfreemembership.setVisibility(txtfreemembership.GONE);
            cardfree.setVisibility(cardfree.GONE);
            cardpaid.setVisibility(cardpaid.GONE);

            txtviewmarq.setSelected(true);
            txtviewmarq.setEllipsize(TextUtils.TruncateAt.MARQUEE);
            txtviewmarq.setSingleLine(true);
            txtviewmarq1.setSelected(true);
            txtviewmarq1.setEllipsize(TextUtils.TruncateAt.MARQUEE);
            txtviewmarq1.setSingleLine(true);
            btnnew =(Button) findViewById(R.id.btnnew);
//            Commented By VN to hide Buy Astro pack and view detail Button
//            btn_viewastrodetail =(Button)findViewById(R.id.btn_viewastrodetail);
//            lin_astrological =(LinearLayout)findViewById(R.id.lin_astrological);
//            lin_astrological.setVisibility(View.GONE);
//            Ends..





            
//        recycler_SuggAdmin.setHasFixedSize(true);
//        mLayoutManagerSuggAdmin = new LinearLayoutManager(DashboardActivity.this, LinearLayoutManager.HORIZONTAL, false);
//        recycler_SuggAdmin.setLayoutManager(mLayoutManagerSuggAdmin);

            recycler_matchingProfile.setHasFixedSize(true);
            mLayoutManagermatchingProfile = new LinearLayoutManager(DashboardActivity.this, LinearLayoutManager.HORIZONTAL, false);
            recycler_matchingProfile.setLayoutManager(mLayoutManagermatchingProfile);
////            btnnew.setVisibility(View.GONE);


//            if(membertype.equals("free") == false && matchastro == "" ){
//                lin_astrological =(LinearLayout)findViewById(R.id.lin_astrological);
//                lin_astrological.setVisibility(lin_astrological.VISIBLE);
//            }else{
////                    lin_astrological.setVisibility(View.GONE);
//            }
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
//Commented By VN to hide Buy Astro pack and view detail Button
//            btn_viewastrodetail.setOnClickListener(new View.OnClickListener() {
//                @Override
//                public void onClick(View v) {
//                    try{
//                        Intent ints = new Intent(getApplicationContext(), MainPaymentsActivity1.class);
//                        startActivity(ints);
//                    }catch (Exception e){
//                        e.printStackTrace();
//                    }
//                }
//            });
//Ends..
            txtmatchingViewAll.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    Intent ints = new Intent(getApplicationContext(), MatchingProfileActivity.class);
                    startActivity(ints);

//                    try{
//                        if(mpAdminuserdataID.size() == 0){
//
//                        }else {
//                            Intent ints = new Intent(getApplicationContext(), MatchingProfileActivity.class);
//                            startActivity(ints);
//                        }
//
//                    }catch (Exception e){
//                        e.printStackTrace();
//                    }
                }
            });

            TextView txtmatchingViewAll1 =(TextView)findViewById(R.id.txtmatchingViewAll1);
            txtmatchingViewAll1.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    Intent ints = new Intent(getApplicationContext(), MatchingProfileActivity.class);
                    startActivity(ints);
//                    try{
//                        if(mpAdminuserdataID.size() == 0){
//                        }else {
//                            Intent ints = new Intent(getApplicationContext(), MatchingProfileActivity.class);
//                            startActivity(ints);
//                        }
//                    }catch (Exception e){
//                        e.printStackTrace();
//                    }
                }
            });
//            new Get_1().execute();
//            if(arr_profileper1.size() == 0){
//                linarbtn.setVisibility(linarbtn.VISIBLE);
//            } else{
//                linarbtn.setVisibility(linarbtn.GONE);
//            }
            txtSuggestViewAll.setOnClickListener(new View.OnClickListener() {

                @Override
                public void onClick(View v) {
                    linarbtn.setVisibility(linarbtn.GONE);
                    Intent ints = new Intent(getApplicationContext(), ProfileSuggestedActivity.class);
                    startActivity(ints);
//                    try{
//                        if(SuAdminuserdataID.size() == 0){
//
//                        }else {
//                            Intent ints = new Intent(getApplicationContext(), ProfileSuggestedActivity.class);
//                            startActivity(ints);
//                        }
//                    }catch (Exception e){
//                        e.printStackTrace();
//                    }
                }
            });

            lin_profileSuggest = (TextView)findViewById(R.id.lin_profileSuggest);
            lin_profileSuggest.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    try{
                        if(SuAdminuserdataID.size() == 0){

                        }else {
                            Intent ints = new Intent(getApplicationContext(), ProfileSuggestedActivity.class);
                            startActivity(ints);
                        }
                    }catch (Exception e){
                        e.printStackTrace();
                    }
                }
            });

            TextView lin_messbox =(TextView)findViewById(R.id.lin_messbox);
            lin_messbox.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    try{
                        Intent ints = new Intent(getApplicationContext(), MessageBoxActivity.class);
                        startActivity(ints);
                    }catch (Exception e){
                        e.printStackTrace();
                    }
                }
            });

            TextView txtviewcont =(TextView)findViewById(R.id.txtviewcont);
            txtviewcont.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    try{
                        Intent ints = new Intent(getApplicationContext(), ViewContactActivity.class);
                        startActivity(ints);
                    }catch (Exception e){
                        e.printStackTrace();
                    }
                }
            });
            TextView txtviewcont1 =(TextView)findViewById(R.id.txtviewcont1);
            txtviewcont1.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    try{
                        Intent ints = new Intent(getApplicationContext(), ViewContactActivity.class);
                        startActivity(ints);
                    }catch (Exception e){
                        e.printStackTrace();
                    }
                }
            });

            TextView txtsaveserach =(TextView)findViewById(R.id.txtsaveserach);
            txtsaveserach.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    try{
                        Intent ints = new Intent(getApplicationContext(), SaveSearchActivity.class);
                        startActivity(ints);
                    }catch (Exception e){
                        e.printStackTrace();
                    }
                }
            });

            TextView txtsaveserach1 =(TextView)findViewById(R.id.txtsaveserach1);
            txtsaveserach1.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    try{
                        Intent ints = new Intent(getApplicationContext(), SaveSearchActivity.class);
                        startActivity(ints);
                    }catch (Exception e){
                        e.printStackTrace();
                    }
                }
            });

            txtshotlistprofile.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    try{
                        Intent ints = new Intent(getApplicationContext(), ShortlistedProfilesActivity.class);
                        startActivity(ints);
                    }catch (Exception e){
                        e.printStackTrace();
                    }
                }
            });
//            TextView txtshotlistprofile1 =(TextView)findViewById(R.id.txtshotlistprofile1);
//            txtshotlistprofile1.setOnClickListener(new View.OnClickListener() {
//                @Override
//                public void onClick(View v) {
//                    try{
//                        Intent ints = new Intent(getApplicationContext(), ShortlistedProfilesActivity.class);
//                        startActivity(ints);
//                    }catch (Exception e){
//                        e.printStackTrace();
//                    }
//                }
//            });

            txtmembershipshow.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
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
            });

            txtupgredmember1.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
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
            });

            img_Memship.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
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
            });

            txtmembershipshow11.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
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
            });

            TextView txtshow111 = (TextView)findViewById(R.id.txtshow111);
            txtshow111.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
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
            });
            CircleImageView imgicon =(CircleImageView)findViewById(R.id.imgicon);
            imgicon.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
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
            });



            LinearLayout linintrestrecive =(LinearLayout)findViewById(R.id.linintrestrecive);
            linintrestrecive.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    try{
                        String sts =intView.getText().toString().trim();
                        if(sts.equals("0")){
                            intView.setText("0");
                        }else{
                            int intValue = 0;
                            Intent ints = new Intent(getApplicationContext(), InterestReceivedActivity.class);
                            ints.putExtra("set", intValue);
                            startActivity(ints);
                        }

                    }catch (Exception e){
                        e.printStackTrace();
                    }
                }
            });
            LinearLayout linintrestrecive1 =(LinearLayout)findViewById(R.id.linintrestrecive1);
            linintrestrecive1.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    try{
                        String sts =intAccepted.getText().toString().trim();
                        if(sts.equals("0")){
                            intAccepted.setText("0");
                        }else{
                            int intValue = 2;
                            Intent ints = new Intent(getApplicationContext(), InterestSendActivity.class);
                            ints.putExtra("set", intValue);
                            startActivity(ints);
                        }

                    }catch (Exception e){
                        e.printStackTrace();
                    }
                }
            });

            TextView viewData1 = (TextView) MenuItemCompat.getActionView(navigationView.getMenu().findItem(R.id.menu_memb));
            viewData1.setText(" Manage My Forms");
            TextView viewData = (TextView) MenuItemCompat.getActionView(navigationView.getMenu().findItem(R.id.menu_task));
            viewData.setText(" My Tasks");


//            TextView viewData2 = (TextView) MenuItemCompat.getActionView(navigationView.getMenu().findItem(R.id.nav_priphoto));
//            viewData2.setOnClickListener(new View.OnClickListener() {
//                @Override
//                public void onClick(View v) {
//                    final BottomSheetDialog dialog = new BottomSheetDialog(DashboardActivity.this);
//                    dialog.setContentView(R.layout.bottomdialogboxphotoprivace);
//                    dialog.setCancelable(true);
//                    final EditText txtpassword =(EditText)dialog.findViewById(R.id.txtpassword);
//                    TextView closetxt =(TextView)dialog.findViewById(R.id.closetxt);
//                    CardView crdSubmit =(CardView)dialog.findViewById(R.id.declineButton);
//                    crdSubmit.setOnClickListener(new View.OnClickListener() {
//                        @Override
//                        public void onClick(View view) {
//                            passphotoprivce =txtpassword.getText().toString();
//                            if(passphotoprivce != null && !passphotoprivce.isEmpty()){
//                                new DashboardActivity.Viewmessagedecline1().execute();
//                                dialog.dismiss();
//                            }else{
//                                txtpassword.requestFocus();
//                            }
//
//                        }
//                    });
//                    closetxt.setOnClickListener(new View.OnClickListener() {
//                        @Override
//                        public void onClick(View view) {
//                            dialog.dismiss();
//                        }
//                    });
//                    dialog.show();
//                }
//            });


            imageProfile.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    try{
                        if(photo_approval.equals("0")){
                            if (photo != null && !photo.isEmpty()) {
                                final Dialog dialog = new Dialog(DashboardActivity.this, R.style.theme_dialog);
                                dialog.requestWindowFeature(Window.FEATURE_NO_TITLE);
                                dialog.setCancelable(false);
                                dialog.setContentView(R.layout.dialogboxviewphoto);
                                ImageView crdSubmit = (ImageView) dialog.findViewById(R.id.declineButton);
                                ImageView imge1 = (ImageView) dialog.findViewById(R.id.imge1);
                                ImageView imge2 = (ImageView) dialog.findViewById(R.id.imge2);
                                ImageView imge3 = (ImageView) dialog.findViewById(R.id.imge3);
                                imge1.setVisibility(imge1.GONE);
                                imge2.setVisibility(imge2.GONE);
                                imge3.setVisibility(imge3.GONE);
                                if (photo != null && !photo.isEmpty()) {
                                    imge1.setVisibility(imge1.VISIBLE);
                                    Picasso.with(DashboardActivity.this).load("https://www.anuragamatrimony.com/" + photo).into(imge1);
                                } else {
                                    imge1.setVisibility(imge1.GONE);
                                }
                                if (photo1 != null && !photo1.isEmpty()) {
                                    imge2.setVisibility(imge2.VISIBLE);
                                    Picasso.with(DashboardActivity.this).load("https://www.anuragamatrimony.com/" + photo1).into(imge2);
                                } else {
                                    imge2.setVisibility(imge2.GONE);
                                }
                                if (photo2 != null && !photo2.isEmpty()) {
                                    imge3.setVisibility(imge3.VISIBLE);
                                    Picasso.with(DashboardActivity.this).load("https://www.anuragamatrimony.com/" + photo2).into(imge3);
                                } else {
                                    imge3.setVisibility(imge3.GONE);
                                }
                                crdSubmit.setOnClickListener(new View.OnClickListener() {
                                    @Override
                                    public void onClick(View view) {
                                        dialog.dismiss();
                                    }
                                });
                                Window window = dialog.getWindow();
                                window.setLayout(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT);
                                dialog.show();
                            }else{
                                Intent intent = new Intent(getApplicationContext(),PhotoUploadActivity.class);
                                startActivity(intent);
                            }
                        }else{


                        }


                    }catch(Exception e){
                        e.printStackTrace();
                    }
                }
            });

            refreshedToken = pref.getString("refreshedToken", null);
            if(refreshedToken != null && !refreshedToken.isEmpty()){
                new Get_firbase().execute();
            }else{
                refreshedToken = FirebaseInstanceId.getInstance().getToken();
                refreshedPushToken(refreshedToken);
                new Get_firbase().execute();
            }



        } else {

            final Dialog dialog = new Dialog(DashboardActivity.this);
            dialog.requestWindowFeature(Window.FEATURE_NO_TITLE);
            dialog.setCancelable(false);
            dialog.setContentView(R.layout.dialoginterner);
            TextView Settings1 = (TextView) dialog.findViewById(R.id.Settings);
            Settings1.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    Intent intent = new Intent(Settings.ACTION_SETTINGS);
                    startActivity(intent);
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
            dialog.show();

        }
        doTheAutoRefresh();

    }

    private void doTheAutoRefresh() {
        handler.postDelayed(new Runnable() {
            @Override
            public void run() {
                doTheAutoRefresh();
                new Profile_View1().execute();
            }
        }, 30000);
    }
    private void refreshedPushToken(String refreshedToken) {
        new PrefManager(this).refreshedPushToken(refreshedToken);
    }



    private class Get_firbase extends AsyncTask<Void, Void, Void> {


        @Override
        protected Void doInBackground(Void... voids) {

            try{
                pref = DashboardActivity.this.getSharedPreferences("LoginDetails", Context.MODE_PRIVATE);
                editor = pref.edit();
                String uniq_ID1 = pref.getString("uniq_ID", null);
                HttpHandler sh = new HttpHandler();
                String url ="https://www.anuragamatrimony.com/json/pages/fire_baseid.php?uniqID="+uniq_ID1+"&firebaseid="+refreshedToken;
                String jsonStr = sh.makeServiceCall(url);
                Log.d("Create Response", jsonStr.toString());

            }catch (Exception e){
                e.printStackTrace();
                finish();
            }
            return null;
        }
    }
//    private class Get_1 extends AsyncTask<Void, Void, Void> {
//        @Override
//        protected Void doInBackground(Void... voids) {
//            try{
//                arr_profileper1.clear();
//                String url_01 ="https://www.anuragamatrimony.com/json/pages/newsuggestsearch.php?uniqID="+ uniqID;
//                HttpHandler sh = new HttpHandler();
//                String  jsonStr = sh.makeServiceCall(url_01);
//                Log.d("Create Response", jsonStr.toString());
//
//                try{
//                    JSONObject jsonObj = new JSONObject(jsonStr);
//                    if (jsonObj != null) {
//                        JSONArray cast = jsonObj.getJSONArray("count");
//                        for (int i = 0; i < cast.length(); i++) {
//                            JSONObject c1 = cast.getJSONObject(i);
//
//                            String percent = "";
//                            if (!c1.isNull("count")) {
//                                percent = c1.getString("count");
//                            }
//                            arr_profileper1.add(percent);
//
//                        }
//                    }
//                }catch (Exception e){
//                    e.printStackTrace();
//                }
//            }catch (Exception e){
//                e.printStackTrace();
//            }
//            return null;
//        }
//    }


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
//                Intent intent = new Intent(getApplicationContext(), DashboardActivity.class);
//                startActivity(intent);
//                finishAffinity();
            }catch (Exception ex){
                ex.printStackTrace();
            }
            return true;
        }

        return super.onOptionsItemSelected(item);
    }

    protected boolean isOnline() {
        ConnectivityManager cm = (ConnectivityManager) getSystemService(Context.CONNECTIVITY_SERVICE);
        NetworkInfo netInfo = cm.getActiveNetworkInfo();
        if (netInfo != null && netInfo.isConnectedOrConnecting()) {
            return true;
        } else {
            return false;
        }
    }

    @SuppressWarnings("StatementWithEmptyBody")
    @Override
    public boolean onNavigationItemSelected(MenuItem item) {
        int id = item.getItemId();
        if (id == R.id.nav_viewProfile) {
            Intent intent = new Intent(getApplicationContext(), EditPageProfile.class);
            startActivity(intent);
        }else if (id == R.id.nav_search) {
//            try{
//                if(membertype.equals("Free") || membertype.equals("free")){
//                    Intent intents = new Intent(getApplicationContext(), MymembershipActivity.class);
//                    startActivity(intents);
//                }else{
//                    Intent intents = new Intent(getApplicationContext(), MymembershipPaidActivity.class);
//                    startActivity(intents);
//                }
//            }catch (Exception e){
//                e.printStackTrace();
//            }
            Intent intent = new Intent(getApplicationContext(),SearchActivity.class);
            startActivity(intent);
//        }else if (id == R.id.nav_searchbyid) {
//            Intent intents = new Intent(getApplicationContext(),SearchByIDActivity.class);
//            startActivity(intents);
        }else if (id == R.id.nav_addphoto) {
            Intent intents = new Intent(getApplicationContext(), PhotoUploadActivity.class);
            startActivity(intents);
        }else if (id == R.id.nav_priphoto) {
            Intent intents = new Intent(getApplicationContext(), Privatephoto.class);
            startActivity(intents);
        }
        else if (id == R.id.nav_Horoscope) {
            Intent intents = new Intent(getApplicationContext(), EditHoroscopeDetails.class);
            startActivity(intents);
        }
//        Commented By VN 17July23 to Remove Add Document Page
//        else if (id == R.id.nav_Addressidproof) {
//            Intent intents = new Intent(getApplicationContext(), EditManageDocument.class);
//            startActivity(intents);
//        }
//        Ends..
        else if (id == R.id.nav_shotlist) {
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
                    Intent intents = new Intent(getApplicationContext(), MainPaymentsActivity1.class);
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
            pDialog = new ProgressDialog(DashboardActivity.this);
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


    private class Get_percent extends AsyncTask<Void, Void, Void> {
        @Override
        protected Void doInBackground(Void... voids) {
            try{
                arr_profile.clear();
                arr_profileper.clear();
                String url_01 ="https://www.anuragamatrimony.com/json/pages/pcomper.php?uniqID="+ uniqID;
                HttpHandler sh = new HttpHandler();
                String  jsonStr = sh.makeServiceCall(url_01);
                Log.d("Create Response", jsonStr.toString());
                try{
                    JSONObject jsonObj = new JSONObject(jsonStr);
                    if (jsonObj != null) {
                        JSONArray cast = jsonObj.getJSONArray("Details");
                        for (int i = 0; i < cast.length(); i++) {
                            JSONObject c1 = cast.getJSONObject(i);

                            String percent = "";
                            if (!c1.isNull("per")) {
                                percent = c1.getString("per");
                            }
                            arr_profileper.add(percent);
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

    private class Get_percent1 extends AsyncTask<Void, Void, Void> {
        @Override
        protected Void doInBackground(Void... voids) {
            try{

                String url_01 ="https://www.anuragamatrimony.com/json/pages/appaccessbility.php?uniqID="+ uniqID;
                HttpHandler sh = new HttpHandler();
                String  jsonStr = sh.makeServiceCall(url_01);
                Log.d("Create Response", jsonStr.toString());
//                try{
//                    JSONObject jsonObj = new JSONObject(jsonStr);
//                    if (jsonObj != null) {
//                        JSONArray cast = jsonObj.getJSONArray("Details");
//                        for (int i = 0; i < cast.length(); i++) {
//                            JSONObject c1 = cast.getJSONObject(i);
//
//                            String percent = "";
//                            if (!c1.isNull("per")) {
//                                percent = c1.getString("per");
//                            }
//                            arr_profileper.add(percent);
//                        }
//                    }
//                }catch (Exception e){
//                    e.printStackTrace();
//                }
            }catch (Exception e){
                e.printStackTrace();
            }
            return null;
        }
    }

//    private class Viewmessagedecline1 extends AsyncTask<Void, Void, Void> {
//        @Override
//        protected void onPreExecute() {
//            super.onPreExecute();
//            showProgressDialog();
//        }
//        @Override
//        protected Void doInBackground(Void... voids) {
//            try{
//
//                HttpHandler sh = new HttpHandler();
//                pref = DashboardActivity.this.getSharedPreferences("LoginDetails", Context.MODE_PRIVATE);
//                editor = pref.edit();
//                String uniqID = pref.getString("uniq_ID", null);
//                String url_01 = "https://www.anuragamatrimony.com/json/pages/photoprotected.php?uniqID="+uniqID+"&photo_password="+passphotoprivce;
//                String  jsonStr = sh.makeServiceCall(url_01);
//                Log.d("Create Response", jsonStr.toString());
//                JSONObject jsonObj = new JSONObject(jsonStr);
//                if (jsonObj != null) {
//                    if (jsonObj.has("message")) {
//                        if (!jsonObj.isNull("message")) {
//                            messageviewa = jsonObj.getString("message");
//                        }else{
//                            messageviewa="";
//                        }
//                    }
//
//                } else {
//                    Log.e(TAG, "server. busy");
//                }
//            }catch (Exception e){
//                e.printStackTrace();
//            }
//            return null;
//        }
//        @SuppressLint("NewApi")
//        protected void onPostExecute(Void aVoid) {
//            super.onPostExecute(aVoid);
//            if (DashboardActivity.this.isDestroyed()) {
//                return;
//            }
//            dismissProgressDialog();
//            try {
//                if (messageviewa != null && !messageviewa.isEmpty()) {
//                    final BottomSheetDialog dialog = new BottomSheetDialog(DashboardActivity.this);
//                    dialog.setContentView(R.layout.bottomdialogbox);
//                    dialog.setCancelable(true);
//                    TextView txt_messges = (TextView) dialog.findViewById(R.id.txt_messges);
//                    txt_messges.setText(messageviewa);
//                    CardView crdSubmit = (CardView) dialog.findViewById(R.id.declineButton);
//                    crdSubmit.setOnClickListener(new View.OnClickListener() {
//                        @Override
//                        public void onClick(View view) {
//                            dialog.dismiss();
//                        }
//                    });
//                    dialog.show();
//                } else {
//                }
//            }catch (Exception e){
//                e.printStackTrace();
//            }
//
//        }
//    }

    private class last_login extends AsyncTask<Void, Void, Void> {

        @Override
        protected Void doInBackground(Void... voids) {
            try{
                HttpHandler sh = new HttpHandler();
                uniqID = URLEncoder.encode(uniqID, "utf-8");
                String url_01 ="https://www.anuragamatrimony.com/json/pages/lastlogin.php?userid="+uniqID;
                String  jsonStr = sh.makeServiceCall(url_01);
                Log.d("Create Response", jsonStr.toString());
                JSONObject jsonObj = new JSONObject(jsonStr);
                if (jsonObj != null) {
                    if (jsonObj.has("LastLogin")) {
                        if (!jsonObj.isNull("LastLogin")) {
                            LastLogin = jsonObj.getString("LastLogin");
                        }else{
                            LastLogin="";
                        }
                    }else{
                        LastLogin="";
                    }

//                    JSONArray view_Profile = jsonObj.getJSONArray("lastlogin");
//                    for (int i = 0; i < view_Profile.length(); i++) {
//                        JSONObject data = view_Profile.getJSONObject(i);
//
//                        if (jsonObj.has("LastLogin")) {
//                            if (!jsonObj.isNull("LastLogin")) {
//                                LastLogin = jsonObj.getString("LastLogin");
//                            }else{
//                                LastLogin="";
//                            }
//                        }else{
//                            LastLogin="";
//                        }
//
//                    }
                }
            }catch (Exception e){
                e.printStackTrace();
            }
            return null;
        }
        @SuppressLint("NewApi")
        protected void onPostExecute(Void aVoid) {
            super.onPostExecute(aVoid);
            new Profile_Viewpatner().execute();
            saveLoginDetails(uniqID, lastlogin);
            pref = DashboardActivity.this.getSharedPreferences("lastlogin", Context.MODE_PRIVATE);
            editor = pref.edit();
            String lastuniqID = pref.getString("email_ID", null);
            if(lastuniqID != null && !lastuniqID.isEmpty()){
                txtlastlogin.setText("Last Login :  "+lastuniqID);
            }else{
                txtlastlogin.setText("Last Login :  "+lastlogin);
            }
        }
    }


    private void saveLoginDetails(String uniqID, String emailID) {
        new PrefManager(DashboardActivity.this).saveLoginDetails(uniqID, emailID);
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
                                mstatus ="Unmarried";
                            }
                        }else{
                            mstatus ="Unmarried";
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
                        if (data.has("mdateto")) {
                            if (!data.isNull("mdateto")) {
                                mdateto = data.getString("mdateto");
                            }else{
                                mdateto="";
                            }
                        }else{
                            mdateto="";
                        }
                        if (data.has("regtype")) {
                            if (!data.isNull("regtype")) {
                                regtype = data.getString("regtype");
                            }else{
                                regtype="";
                            }
                        }else{
                            regtype="";
                        }
                        if (data.has("mobile_verify")) {
                            if (!data.isNull("mobile_verify")) {
                                mobile_verify = data.getString("mobile_verify");
                            }else{
                                mobile_verify="";
                            }
                        }else{
                            mobile_verify="";
                        }
                        if (data.has("photo_approval")) {
                            if (!data.isNull("photo_approval")) {
                                photo_approval = data.getString("photo_approval");
                            }else{
                                photo_approval="";
                            }
                        }else{
                            photo_approval="";
                        }

                        if (data.has("passw")) {
                            if (!data.isNull("passw")) {
                                passw = data.getString("passw");
                            }else{
                                passw = "";
                            }
                        }else{
                            passw = "";
                        }

                        if (data.has("verified")) {
                            if (!data.isNull("verified")) {
                                verified = data.getString("verified");
                                Log.e("Verified",verified);
                            }else{
                                verified = "";
                            }
                        }else{
                            verified = "";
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
                        if (data.has("matchastro")) {
                            if (!data.isNull("matchastro")) {
                                matchastro = data.getString("matchastro");
                            }else{
                                matchastro="";
                            }
                        }else{
                            matchastro="";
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
//            if (DashboardActivity.this.isDestroyed()) {
//                return;
//            }
//            dismissProgressDialog();
//            membertype="Free";
//Commented By VN to hide Buy Astro pack and view detail Button
//            if(membertype !="free" && matchastro.isEmpty() ){
//                lin_astrological =(LinearLayout)findViewById(R.id.lin_astrological);
//                lin_astrological.setVisibility(lin_astrological.VISIBLE);
//            }else{
//                    lin_astrological.setVisibility(View.GONE);
//            }
//            Ends..
            if(userdataID != null && membertype != null && !membertype.isEmpty()){

//                if(birthplace != null && !birthplace.isEmpty()){
//                    counts = counts  + 5;
//                }else{
//
//                }
//                if(birthtime != null && !birthtime.isEmpty()){
//                    counts = counts  + 5;
//                }else{
//
//                }
//                if(aboutme != null && !aboutme.isEmpty()){
//                    counts = counts  + 10;
//                }else{
//
//                }
//                if(f3 != null && !f3.isEmpty()){
//                    counts = counts  + 5;
//                }else{
//
//                }

//                if(photo_approval.equals("0")){
                if(photo != null && !photo.isEmpty()){
//                    counts = counts +10;
//                    Picasso.with(DashboardActivity.this).load("https://www.anuragamatrimony.com/" + photo).into(hederImg);
//                    Picasso.with(DashboardActivity.this).load("https://www.anuragamatrimony.com/" + photo).into(imageProfile);

                    new DownloadImageTask().execute("https://www.anuragamatrimony.com/" + photo);


                }else {
                    if(sex.equals("Male")){
                        hederImg.setImageResource(R.mipmap.boyimage);
                        imageProfile.setImageResource(R.mipmap.boyimage);
                    }else{
                        imageProfile.setImageResource(R.mipmap.girlimage);
                        hederImg.setImageResource(R.mipmap.girlimage);
                    }
                }
                try{

                    SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
                    Date birthDate = null;
                    birthDate = sdf.parse(dob);
                    Age age01 = AgeCalculator.calculateAge(birthDate);
                    String ageTotal = String.valueOf(age01);
                    StringTokenizer tokens = new StringTokenizer(ageTotal, "-");
                    age = tokens.nextToken();
                    String second = tokens.nextToken();
                    String thered = tokens.nextToken();
                } catch (ParseException e) {
                    e.printStackTrace();
                }catch (ArrayIndexOutOfBoundsException e){
                    e.printStackTrace();
                }
                if(mstatus != null && !mstatus.isEmpty()){

                }else {
                    mstatus ="Unmarried";
                }
                if(height != null && !height.isEmpty()){

                }else {
                    height = "5ft-152cm";
                    heightNo = "13";
                }

                txtnames.setText(name+" ("+uniqID+")");
                txtnames1.setText(age+" Years /"+mstatus+"/"+sub_Caste+"/"+sub_Sect);
                txtHeder_ID.setText(uniqID);
                textViewYear.setText(age+" Years/"+mstatus);
                txtupgredmember1.setText(membertype+"\n Member");
                try{
                    if (dop != null && !dop.isEmpty()) {
                        String[] separated = dop.split(" ");
                        String day = separated[0];
                        String mon = separated[1];
                        if (day != null && !day.isEmpty()) {
                            String[] separated1 = day.split("-");
                            String y = separated1[0];
                            String m = separated1[1];
                            String h = separated1[2];
                            day = h + "-" + monthShow11(m) + "-" + y;
                            txtmembersine.setText("Member Since  :  "+day);
                        } else {
                            txtmembersine.setText("Member Since  : ");
                        }
                    } else {
                        txtmembersine.setText("Member Since : ");
                    }
                }catch (ArrayIndexOutOfBoundsException e){
                    e.printStackTrace();
                }catch (Exception e){
                    e.printStackTrace();
                }


                if(membertype.equals("Silver") || membertype.equals("silver")){
                    img_Memship.setImageResource(R.mipmap.sliver);
                } else if(membertype.equals("Gold") || membertype.equals("gold")){
                    img_Memship.setImageResource(R.mipmap.golden);
                } else if(membertype.equals("Platinium") || membertype.equals("Platinium")){
                    img_Memship.setImageResource(R.mipmap.platinimu);
                }else{
                    img_Memship.setImageResource(R.mipmap.membershipicon);


                }


                if(membertype.equals("free") || membertype.equals("Free")){
                    txtfreemembership.setText("Member type  :  "+membertype);
                    txtmembershipshow.setVisibility(txtmembershipshow.VISIBLE);
                    txtviewmarq1.setVisibility(txtviewmarq1.VISIBLE);
                    linerviewcontact.setVisibility(linerviewcontact.GONE);
                    txtfreemembership.setVisibility(txtfreemembership.VISIBLE);
                    cardfree.setVisibility(cardfree.VISIBLE);
                    cardpaid.setVisibility(cardpaid.GONE);
                }else{
                    txtfreemembership.setVisibility(txtfreemembership.GONE);
                    txtviewmarq1.setVisibility(txtviewmarq1.GONE);
                    linerviewcontact.setVisibility(linerviewcontact.VISIBLE);
                    txtmembershipshow.setVisibility(txtmembershipshow.VISIBLE);
                    cardfree.setVisibility(cardfree.GONE);
                    cardpaid.setVisibility(cardpaid.VISIBLE);
                }

                if(mdateto != null && !mdateto.isEmpty()){
                    if(mdateto.equals("0000-00-00 00:00:00")){
                        txtupgredmemberdate.setVisibility(txtupgredmemberdate.GONE);
                    }else{
                        txtupgredmemberdate.setVisibility(txtupgredmemberdate.VISIBLE);
                        StringTokenizer tokens = new StringTokenizer(mdateto, " ");
                        String first = tokens.nextToken();
                        String second = tokens.nextToken();
                        StringTokenizer tokens1 = new StringTokenizer(first, "-");
                        String first1 = tokens1.nextToken();
                        String second1 = tokens1.nextToken();
                        String thered = tokens1.nextToken();
                        txtupgredmemberdate.setText("Valid till  :  "+thered+"-"+monthShow1(second1)+"-"+first1);
                    }
                }else{
                    txtupgredmemberdate.setVisibility(txtupgredmemberdate.GONE);
                }
                new Get_percent().execute();
//              txtprofilecomp.setText("Profile Completed –  "+String.valueOf(arr_profileper)+" %");
                txtprofilecomp.setText("Profile Completed  :  "+arr_profileper+" %");


                new last_login().execute();
            }else{
                if (DashboardActivity.this.isDestroyed()) {
                    return;
                }
                dismissProgressDialog();
                try{
                    USERDATALogOut.logout(getApplicationContext(), "Logout Successfully");
                    Intent intent = new Intent(getApplicationContext(), LoginActivity.class);
                    startActivity(intent);
                    finishAffinity();
                }catch (Exception ex){
                    ex.printStackTrace();
                }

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
            imageProfile.setImageBitmap(result);
            hederImg.setImageBitmap(result);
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

//    private class CreatesSuggestsearch extends AsyncTask<Void, Void, Void> {
//
//        @Override
//        protected Void doInBackground(Void... voids) {
//            try{
//
//                pref = DashboardActivity.this.getSharedPreferences("LoginDetails", Context.MODE_PRIVATE);
//                editor = pref.edit();
//                String uniqIDs = pref.getString("uniq_ID", null);
//                if(sex.equals("Male")){
//                    suSex ="Female";
//                }else{
//                    suSex ="Male";
//                }
//                String url_01 ="https://www.anuragamatrimony.com/json/pages/suggestsearch.php";
//                List<NameValuePair> params = new ArrayList<NameValuePair>();
//                params.add(new BasicNameValuePair("uniqID", uniqIDs.toString().trim()));
//                params.add(new BasicNameValuePair("sex", suSex.toString().trim()));
//                params.add(new BasicNameValuePair("page", uSpage.toString().trim()));
//                JSONObject json = jsonParserc.makeHttpRequest( url_01,"POST", params);
//                Log.d("Create Response", json.toString());
//                if (json != null) {
//                    String addcont =json.getString("suggestsearch");
//                    Object jsonResult = new JSONTokener(addcont).nextValue();
//                    if(jsonResult instanceof JSONObject){
//                        JSONObject jsonObj5 = new JSONObject(addcont);
//
//                        String userdataIDS = "";
//                        if (jsonObj5.has("userdataID")) {
//                            if (!jsonObj5.isNull("userdataID")) {
//                                userdataIDS = jsonObj5.getString("userdataID");
//                            }
//                        }
//                        String uniqIDS = "";
//                        if (jsonObj5.has("uniqID")) {
//                            if (!jsonObj5.isNull("uniqID")) {
//                                uniqIDS = jsonObj5.getString("uniqID");
//                            }
//                        }
//                        String mstatusS = "";
//                        if (jsonObj5.has("mstatus")) {
//                            if (!jsonObj5.isNull("mstatus")) {
//                                mstatusS = jsonObj5.getString("mstatus");
//                            }
//                        }
//                        String ageS = "";
//                        if (jsonObj5.has("age")) {
//                            if (!jsonObj5.isNull("age")) {
//                                ageS = jsonObj5.getString("age");
//                            }
//                        }
//                        String religionS = "";
//                        if (jsonObj5.has("religion")) {
//                            if (!jsonObj5.isNull("religion")) {
//                                religionS = jsonObj5.getString("religion");
//                            }
//                        }
//                        String casteS = "";
//                        if (jsonObj5.has("caste")) {
//                            if (!jsonObj5.isNull("caste")) {
//                                casteS = jsonObj5.getString("caste");
//                            }
//                        }
//                        String photoS = "";
//                        if (jsonObj5.has("photo")) {
//                            if (!jsonObj5.isNull("photo")) {
//                                photoS = jsonObj5.getString("photo");
//                            }
//                        }
//                        String photo1S = "";
//                        if (jsonObj5.has("photo1")) {
//                            if (!jsonObj5.isNull("photo1")) {
//                                photo1S = jsonObj5.getString("photo1");
//                            }
//                        }
//
//                        SuAdminuserdataID.add(userdataIDS);
//                        SuAdminuniqID.add(uniqIDS);
//                        SuAdminmstatus.add(mstatusS);
//                        SuAdminage.add(ageS);
//                        SuAdminreligion.add(religionS);
//                        SuAdmincaste.add(casteS);
//                        SuAdminphoto.add(photoS);
//                        SuAdminphoto1.add(photo1S);
//
//
//                    }else {
//                        JSONArray rel = json.getJSONArray("suggestsearch");
//                        for (int i = 0; i < rel.length(); i++) {
//                            JSONObject jsonObj5 = rel.getJSONObject(i);
//
//                            String userdataIDS = "";
//                            if (jsonObj5.has("userdataID")) {
//                                if (!jsonObj5.isNull("userdataID")) {
//                                    userdataIDS = jsonObj5.getString("userdataID");
//                                }
//                            }
//                            String uniqIDS = "";
//                            if (jsonObj5.has("uniqID")) {
//                                if (!jsonObj5.isNull("uniqID")) {
//                                    uniqIDS = jsonObj5.getString("uniqID");
//                                }
//                            }
//                            String mstatusS = "";
//                            if (jsonObj5.has("mstatus")) {
//                                if (!jsonObj5.isNull("mstatus")) {
//                                    mstatusS = jsonObj5.getString("mstatus");
//                                }
//                            }
//                            String ageS = "";
//                            if (jsonObj5.has("age")) {
//                                if (!jsonObj5.isNull("age")) {
//                                    ageS = jsonObj5.getString("age");
//                                }
//                            }
//                            String religionS = "";
//                            if (jsonObj5.has("religion")) {
//                                if (!jsonObj5.isNull("religion")) {
//                                    religionS = jsonObj5.getString("religion");
//                                }
//                            }
//                            String casteS = "";
//                            if (jsonObj5.has("caste")) {
//                                if (!jsonObj5.isNull("caste")) {
//                                    casteS = jsonObj5.getString("caste");
//                                }
//                            }
//                            String photoS = "";
//                            if (jsonObj5.has("photo")) {
//                                if (!jsonObj5.isNull("photo")) {
//                                    photoS = jsonObj5.getString("photo");
//                                }
//                            }
//                            String photo1S = "";
//                            if (jsonObj5.has("photo1")) {
//                                if (!jsonObj5.isNull("photo1")) {
//                                    photo1S = jsonObj5.getString("photo1");
//                                }
//                            }
//
//                            SuAdminuserdataID.add(userdataIDS);
//                            SuAdminuniqID.add(uniqIDS);
//                            SuAdminmstatus.add(mstatusS);
//                            SuAdminage.add(ageS);
//                            SuAdminreligion.add(religionS);
//                            SuAdmincaste.add(casteS);
//                            SuAdminphoto.add(photoS);
//                            SuAdminphoto1.add(photo1S);
//
//                        }
//                    }
//
//                } else {
//                    Log.e(TAG, "server. busy");
//                }
//            }catch (Exception e){
//                e.printStackTrace();
//            }
//            return null;
//        }
//        @SuppressLint("NewApi")
//        protected void onPostExecute(Void aVoid) {
//            super.onPostExecute(aVoid);
//            try{
//                new CreatesMatchingProfile().execute();
//                if(SuAdminuserdataID.size() == 0){
//
//                }else {
////                    mAdapterSuggAdmin = new SuggestedadminResultAdpter(DashboardActivity.this,SuAdminuserdataID,SuAdminuniqID,SuAdminmstatus,SuAdminage,
////                            SuAdminreligion,SuAdmincaste,SuAdminphoto,SuAdminphoto1,sex);
////                    recycler_SuggAdmin.setAdapter(mAdapterSuggAdmin);
//
//                }
//            }catch (Exception ex){
//                ex.printStackTrace();
//            }
//
//        }
//    }

//    private class CreatesMatchingProfile extends AsyncTask<Void, Void, Void> {
//
//        @Override
//        protected Void doInBackground(Void... voids) {
//            try{
//
//                pref = DashboardActivity.this.getSharedPreferences("LoginDetails", Context.MODE_PRIVATE);
//                editor = pref.edit();
//                String uniqIDs = pref.getString("uniq_ID", null);
//
//                String url_01 ="https://www.anuragamatrimony.com/json/pages/machingprofile.php";
//                List<NameValuePair> params = new ArrayList<NameValuePair>();
//                params.add(new BasicNameValuePair("uniqID", uniqIDs.toString().trim()));
//                params.add(new BasicNameValuePair("sex", sex.toString().trim()));
//                params.add(new BasicNameValuePair("age", age.toString().trim()));
//                params.add(new BasicNameValuePair("religion", sub_Caste.toString().trim()));
//                params.add(new BasicNameValuePair("caste", sub_Sect.toString().trim()));
//                params.add(new BasicNameValuePair("mstatus", mstatus.toString().trim()));
//                params.add(new BasicNameValuePair("page", uSpage.toString().trim()));
//                JSONObject json = jsonParserc.makeHttpRequest( url_01,"POST", params);
//                Log.d("Create Response", json.toString());
//                if (json != null) {
//                    String addcont =json.getString("MeachingProfile");
//                    Object jsonResult = new JSONTokener(addcont).nextValue();
//                    if(jsonResult instanceof JSONObject){
//                        JSONObject jsonObj5 = new JSONObject(addcont);
//
//                        String userdataIDS = "";
//                        if (jsonObj5.has("userdataID")) {
//                            if (!jsonObj5.isNull("userdataID")) {
//                                userdataIDS = jsonObj5.getString("userdataID");
//                            }
//                        }
//                        String uniqIDS = "";
//                        if (jsonObj5.has("uniqID")) {
//                            if (!jsonObj5.isNull("uniqID")) {
//                                uniqIDS = jsonObj5.getString("uniqID");
//                            }
//                        }
//                        String mstatusS = "";
//                        if (jsonObj5.has("mstatus")) {
//                            if (!jsonObj5.isNull("mstatus")) {
//                                mstatusS = jsonObj5.getString("mstatus");
//                            }
//                        }
//                        String ageS = "";
//                        if (jsonObj5.has("age")) {
//                            if (!jsonObj5.isNull("age")) {
//                                ageS = jsonObj5.getString("age");
//                            }
//                        }
//                        String religionS = "";
//                        if (jsonObj5.has("religion")) {
//                            if (!jsonObj5.isNull("religion")) {
//                                religionS = jsonObj5.getString("religion");
//                            }
//                        }
//                        String casteS = "";
//                        if (jsonObj5.has("caste")) {
//                            if (!jsonObj5.isNull("caste")) {
//                                casteS = jsonObj5.getString("caste");
//                            }
//                        }
//                        String photoS = "";
//                        if (jsonObj5.has("photo")) {
//                            if (!jsonObj5.isNull("photo")) {
//                                photoS = jsonObj5.getString("photo");
//                            }
//                        }
//                        String photo1S = "";
//                        if (jsonObj5.has("photo1")) {
//                            if (!jsonObj5.isNull("photo1")) {
//                                photo1S = jsonObj5.getString("photo1");
//                            }
//                        }
//
//                        mpAdminuserdataID.add(userdataIDS);
//                        mpAdminuniqID.add(uniqIDS);
//                        mpAdminmstatus.add(mstatusS);
//                        mpAdminage.add(ageS);
//                        mpAdminreligion.add(religionS);
//                        mpAdmincaste.add(casteS);
//                        mpAdminphoto.add(photoS);
//                        mpAdminphoto1.add(photo1S);
//
//
//                    }else {
//                        JSONArray rel = json.getJSONArray("MeachingProfile");
//                        for (int i = 0; i < rel.length(); i++) {
//                            JSONObject jsonObj5 = rel.getJSONObject(i);
//
//                            String userdataIDS = "";
//                            if (jsonObj5.has("userdataID")) {
//                                if (!jsonObj5.isNull("userdataID")) {
//                                    userdataIDS = jsonObj5.getString("userdataID");
//                                }
//                            }
//                            String uniqIDS = "";
//                            if (jsonObj5.has("uniqID")) {
//                                if (!jsonObj5.isNull("uniqID")) {
//                                    uniqIDS = jsonObj5.getString("uniqID");
//                                }
//                            }
//                            String mstatusS = "";
//                            if (jsonObj5.has("mstatus")) {
//                                if (!jsonObj5.isNull("mstatus")) {
//                                    mstatusS = jsonObj5.getString("mstatus");
//                                }
//                            }
//                            String ageS = "";
//                            if (jsonObj5.has("age")) {
//                                if (!jsonObj5.isNull("age")) {
//                                    ageS = jsonObj5.getString("age");
//                                }
//                            }
//                            String religionS = "";
//                            if (jsonObj5.has("religion")) {
//                                if (!jsonObj5.isNull("religion")) {
//                                    religionS = jsonObj5.getString("religion");
//                                }
//                            }
//                            String casteS = "";
//                            if (jsonObj5.has("caste")) {
//                                if (!jsonObj5.isNull("caste")) {
//                                    casteS = jsonObj5.getString("caste");
//                                }
//                            }
//                            String photoS = "";
//                            if (jsonObj5.has("photo")) {
//                                if (!jsonObj5.isNull("photo")) {
//                                    photoS = jsonObj5.getString("photo");
//                                }
//                            }
//                            String photo1S = "";
//                            if (jsonObj5.has("photo1")) {
//                                if (!jsonObj5.isNull("photo1")) {
//                                    photo1S = jsonObj5.getString("photo1");
//                                }
//                            }
//
//                            mpAdminuserdataID.add(userdataIDS);
//                            mpAdminuniqID.add(uniqIDS);
//                            mpAdminmstatus.add(mstatusS);
//                            mpAdminage.add(ageS);
//                            mpAdminreligion.add(religionS);
//                            mpAdmincaste.add(casteS);
//                            mpAdminphoto.add(photoS);
//                            mpAdminphoto1.add(photo1S);
//
//                        }
//                    }
//
//                } else {
//                    Log.e(TAG, "server. busy");
//                }
//            }catch (Exception e){
//                e.printStackTrace();
//            }
//            return null;
//        }
//        @SuppressLint("NewApi")
//        protected void onPostExecute(Void aVoid) {
//            super.onPostExecute(aVoid);
//            new Profile_ViewFamily().execute();
//            try{
//                if(mpAdminuserdataID.size() == 0){
//                }else {
//                    mAdaptermatchingProfile = new SuggestedadminResultAdpter(DashboardActivity.this,mpAdminuserdataID,mpAdminuniqID,mpAdminmstatus,mpAdminage,
//                            mpAdminreligion,mpAdmincaste,mpAdminphoto,mpAdminphoto1,sex);
//                    recycler_matchingProfile.setAdapter(mAdaptermatchingProfile);
//
//                }
//            }catch (Exception ex){
//                ex.printStackTrace();
//            }
//
//        }
//    }

//    private class CreateSearchResult extends AsyncTask<Void, Void, Void> {
//
//        @Override
//        protected Void doInBackground(Void... voids) {
//            try{
//
//                pref = DashboardActivity.this.getSharedPreferences("LoginDetails", Context.MODE_PRIVATE);
//                editor = pref.edit();
//                String uniqIDs = pref.getString("uniq_ID", null);
//
//                String url_01 ="https://www.anuragamatrimony.com/json/pages/viewcontactlist.php";
//                List<NameValuePair> params = new ArrayList<NameValuePair>();
//                params.add(new BasicNameValuePair("uniqID", uniqIDs.toString().trim()));
//                params.add(new BasicNameValuePair("page", uSpage.toString().trim()));
//                JSONObject json = jsonParserc.makeHttpRequest( url_01,"POST", params);
//                Log.d("Create Response", json.toString());
//                if (json != null) {
//                    String addcont =json.getString("Reccontactview");
//                    Object jsonResult = new JSONTokener(addcont).nextValue();
//                    if(jsonResult instanceof JSONObject){
//                        JSONObject jsonObj5 = new JSONObject(addcont);
//
//                        String useruniqID = "";
//                        if (jsonObj5.has("proid")) {
//                            if (!jsonObj5.isNull("proid")) {
//                                useruniqID = jsonObj5.getString("proid");
//                            }
//                        }
//                        String sex = "";
//                        if (jsonObj5.has("sex")) {
//                            if (!jsonObj5.isNull("sex")) {
//                                sex = jsonObj5.getString("sex");
//                            }
//                        }
//                        String name = "";
//                        if (jsonObj5.has("name")) {
//                            if (!jsonObj5.isNull("name")) {
//                                name = jsonObj5.getString("name");
//                            }
//                        }
//                        String age = "";
//                        if (jsonObj5.has("age")) {
//                            if (!jsonObj5.isNull("age")) {
//                                age = jsonObj5.getString("age");
//                            }
//                        }
//                        String caste = "";
//                        if (jsonObj5.has("caste")) {
//                            if (!jsonObj5.isNull("caste")) {
//                                caste = jsonObj5.getString("caste");
//                            }
//                        }
//                        String location = "";
//                        if (jsonObj5.has("location")) {
//                            if (!jsonObj5.isNull("location")) {
//                                location = jsonObj5.getString("location");
//                            }
//                        }
//                        String photo = "";
//                        if (jsonObj5.has("photo")) {
//                            if (!jsonObj5.isNull("photo")) {
//                                photo = jsonObj5.getString("photo");
//                            }
//                        }
//                        String photo1 = "";
//                        if (jsonObj5.has("photo1")) {
//                            if (!jsonObj5.isNull("photo1")) {
//                                photo1 = jsonObj5.getString("photo1");
//                            }
//                        }
//                        String contactID = "";
//                        if (jsonObj5.has("contactID")) {
//                            if (!jsonObj5.isNull("contactID")) {
//                                contactID = jsonObj5.getString("contactID");
//                            }
//                        }
//                        String address = "";
//                        if (jsonObj5.has("address")) {
//                            if (!jsonObj5.isNull("address")) {
//                                address = jsonObj5.getString("address");
//                            }
//                        }
//                        String phone = "";
//                        if (jsonObj5.has("phone")) {
//                            if (!jsonObj5.isNull("phone")) {
//                                phone = jsonObj5.getString("phone");
//                            }
//                        }
//                        String Cdate1 = "";
//                        if (jsonObj5.has("Cdate1")) {
//                            if (!jsonObj5.isNull("Cdate1")) {
//                                Cdate1 = jsonObj5.getString("Cdate1");
//                            }
//                        }
//                        String fname = "";
//                        if (jsonObj5.has("fname")) {
//                            if (!jsonObj5.isNull("fname")) {
//                                fname = jsonObj5.getString("fname");
//                            }
//                        }
//                        String mname = "";
//                        if (jsonObj5.has("mname")) {
//                            if (!jsonObj5.isNull("mname")) {
//                                mname = jsonObj5.getString("mname");
//                            }
//                        }
//                        String mobile = "";
//                        if (jsonObj5.has("mobile")) {
//                            if (!jsonObj5.isNull("mobile")) {
//                                mobile = jsonObj5.getString("mobile");
//                            }
//                        }
//                        String emailID = "";
//                        if (jsonObj5.has("emailID")) {
//                            if (!jsonObj5.isNull("emailID")) {
//                                emailID = jsonObj5.getString("emailID");
//                            }
//                        }
//                       mpAdminuserdataIDv.add(useruniqID);
//                       mpAdminuniqIDv.add(useruniqID);
//                       mpAdminmstatusv.add(contactID);
//                       mpAdminagev.add(age);
//                       mpAdminreligionv.add(contactID);
//                       mpAdmincastev.add(caste);
//                       mpAdminphotov.add(photo);
//                       mpAdminphoto1v.add(photo1);
//
//
//
//                    }else {
//                        JSONArray rel = json.getJSONArray("Reccontactview");
//                        for (int i = 0; i < rel.length(); i++) {
//                            JSONObject jsonObj5 = rel.getJSONObject(i);
//
//                            String useruniqID = "";
//                            if (jsonObj5.has("proid")) {
//                                if (!jsonObj5.isNull("proid")) {
//                                    useruniqID = jsonObj5.getString("proid");
//                                }
//                            }
//                            String sex = "";
//                            if (jsonObj5.has("sex")) {
//                                if (!jsonObj5.isNull("sex")) {
//                                    sex = jsonObj5.getString("sex");
//                                }
//                            }
//                            String name = "";
//                            if (jsonObj5.has("name")) {
//                                if (!jsonObj5.isNull("name")) {
//                                    name = jsonObj5.getString("name");
//                                }
//                            }
//                            String age = "";
//                            if (jsonObj5.has("age")) {
//                                if (!jsonObj5.isNull("age")) {
//                                    age = jsonObj5.getString("age");
//                                }
//                            }
//                            String caste = "";
//                            if (jsonObj5.has("caste")) {
//                                if (!jsonObj5.isNull("caste")) {
//                                    caste = jsonObj5.getString("caste");
//                                }
//                            }
//                            String location = "";
//                            if (jsonObj5.has("location")) {
//                                if (!jsonObj5.isNull("location")) {
//                                    location = jsonObj5.getString("location");
//                                }
//                            }
//                            String photo = "";
//                            if (jsonObj5.has("photo")) {
//                                if (!jsonObj5.isNull("photo")) {
//                                    photo = jsonObj5.getString("photo");
//                                }
//                            }
//                            String photo1 = "";
//                            if (jsonObj5.has("photo1")) {
//                                if (!jsonObj5.isNull("photo1")) {
//                                    photo1 = jsonObj5.getString("photo1");
//                                }
//                            }
//                            String contactID = "";
//                            if (jsonObj5.has("contactID")) {
//                                if (!jsonObj5.isNull("contactID")) {
//                                    contactID = jsonObj5.getString("contactID");
//                                }
//                            }
//                            String address = "";
//                            if (jsonObj5.has("address")) {
//                                if (!jsonObj5.isNull("address")) {
//                                    address = jsonObj5.getString("address");
//                                }
//                            }
//                            String phone = "";
//                            if (jsonObj5.has("phone")) {
//                                if (!jsonObj5.isNull("phone")) {
//                                    phone = jsonObj5.getString("phone");
//                                }
//                            }
//                            String Cdate1 = "";
//                            if (jsonObj5.has("Cdate1")) {
//                                if (!jsonObj5.isNull("Cdate1")) {
//                                    Cdate1 = jsonObj5.getString("Cdate1");
//                                }
//                            }
//                            String fname = "";
//                            if (jsonObj5.has("fname")) {
//                                if (!jsonObj5.isNull("fname")) {
//                                    fname = jsonObj5.getString("fname");
//                                }
//                            }
//                            String mname = "";
//                            if (jsonObj5.has("mname")) {
//                                if (!jsonObj5.isNull("mname")) {
//                                    mname = jsonObj5.getString("mname");
//                                }
//                            }
//                            String mobile = "";
//                            if (jsonObj5.has("mobile")) {
//                                if (!jsonObj5.isNull("mobile")) {
//                                    mobile = jsonObj5.getString("mobile");
//                                }
//                            }
//                            String emailID = "";
//                            if (jsonObj5.has("emailID")) {
//                                if (!jsonObj5.isNull("emailID")) {
//                                    emailID = jsonObj5.getString("emailID");
//                                }
//                            }
//
//                            v_proid.add(useruniqID);
//                            v_sex.add(sex);
//                            v_name.add(name);
//                            v_age.add(age);
//                            v_caste.add(caste);
//                            v_location.add(location);
//                            v_photo.add(photo);
//                            v_photo1.add(photo1);
//                            v_address.add(address);
//                            v_phone.add(phone);
//                            v_Cdate1.add(Cdate1);
//                            v_fname.add(fname);
//                            v_mname.add(mname);
//                            v_mobile.add(mobile);
//                            v_emailID.add(emailID);
//                            v_contactID.add(contactID);
//
//                        }
//                    }
//
//                } else {
//                    Log.e(TAG, "server. busy");
//                }
//            }catch (Exception e){
//                e.printStackTrace();
//            }
//            return null;
//        }
//        @SuppressLint("NewApi")
//        protected void onPostExecute(Void aVoid) {
//            super.onPostExecute(aVoid);
//            if (ViewContactActivity.this.isDestroyed()) {
//                return;
//            }
//            dismissProgressDialog();
//
//            if(v_proid != null && !v_proid.isEmpty()){
//                mAdapterviewResult = new ViewContactResultAdpter(ViewContactActivity.this, v_proid,v_sex,v_name,v_age,v_caste,v_location,v_photo,v_photo1,v_address,v_phone,v_Cdate1,v_fname,v_mname,v_mobile,v_emailID,v_contactID,sex);
//                recycler_viewResult.setAdapter(mAdapterviewResult);
//            }else{
//                final BottomSheetDialog dialog = new BottomSheetDialog(ViewContactActivity.this);
//                dialog.setContentView(R.layout.bottomdialogbox);
//                dialog.setCancelable(true);
//                TextView txt_messges = (TextView) dialog.findViewById(R.id.txt_messges);
//                txt_messges.setText("No Profiles found!!");
//                CardView crdSubmit = (CardView) dialog.findViewById(R.id.declineButton);
//                crdSubmit.setOnClickListener(new View.OnClickListener() {
//                    @Override
//                    public void onClick(View view) {
//                        dialog.dismiss();
//                        onBackPressed();
//                        finish();
//                    }
//                });
//                dialog.show();
//            }
//
//        }
//    }

    public String monthShow11(String mont){
        String mo1 = mont;
        if(mo1.equals("01")){
            mo1="Jan";
        }else if(mo1.equals("02")){
            mo1="Feb";
        }else if(mo1.equals("03")){
            mo1="Mar";
        }else if(mo1.equals("04")){
            mo1="Apr";
        }else if(mo1.equals("05")){
            mo1="May";
        }else if(mo1.equals("06")){
            mo1="Jun";
        }else if(mo1.equals("07")){
            mo1="Jul";
        }else if(mo1.equals("08")){
            mo1="Aug";
        }else if(mo1.equals("09")){
            mo1="Sep";
        }else if(mo1.equals("1")){
            mo1="Jan";
        }else if(mo1.equals("2")){
            mo1="Feb";
        }else if(mo1.equals("3")){
            mo1="Mar";
        }else if(mo1.equals("4")){
            mo1="Apr";
        }else if(mo1.equals("5")){
            mo1="May";
        }else if(mo1.equals("6")){
            mo1="Jun";
        }else if(mo1.equals("7")){
            mo1="Jul";
        }else if(mo1.equals("8")){
            mo1="Aug";
        }else if(mo1.equals("9")){
            mo1="Sep";
        }else if(mo1.equals("10")){
            mo1="Oct";
        }else if(mo1.equals("11")){
            mo1="Nov";
        }else if(mo1.equals("12")){
            mo1="Dec";
        }
        return mo1;
    }
//    private class CreateIntrestAccepted extends AsyncTask<Void, Void, Void> {
//        @Override
//        protected Void doInBackground(Void... voids) {
//            try{
//                ints_acceptedPid.clear();
//
//                pref = DashboardActivity.this.getSharedPreferences("LoginDetails", Context.MODE_PRIVATE);
//                editor = pref.edit();
//                String uniqID = pref.getString("uniq_ID", null);
//                String url_01 = "https://www.anuragamatrimony.com/json/pages/viewintrestaccepted.php";
//                List<NameValuePair> params = new ArrayList<NameValuePair>();
//                params.add(new BasicNameValuePair("uniqID", uniqID.toString().trim()));
//                params.add(new BasicNameValuePair("page", uSpage.toString().trim()));
//                JSONObject json = jsonParserc.makeHttpRequest( url_01,"POST", params);
//                Log.d("Create Response", json.toString());
//                if (json != null) {
//                    String addcont =json.getString("Viewcontactaccepted");
//                    Object jsonResult = new JSONTokener(addcont).nextValue();
//                    if(jsonResult instanceof JSONObject){
//                        JSONObject jsonObj5 = new JSONObject(addcont);
//                        String proid = "";
//                        if (jsonObj5.has("proid")) {
//                            if (!jsonObj5.isNull("proid")) {
//                                proid = jsonObj5.getString("proid");
//                            }
//                        }
//                        ints_acceptedPid.add(proid);
//
//
//                    }else {
//                        JSONArray rel = json.getJSONArray("Viewcontactaccepted");
//                        for (int i = 0; i < rel.length(); i++) {
//                            JSONObject jsonObj5 = rel.getJSONObject(i);
//
//                            String proid = "";
//                            if (jsonObj5.has("proid")) {
//                                if (!jsonObj5.isNull("proid")) {
//                                    proid = jsonObj5.getString("proid");
//                                }
//                            }
//                            ints_acceptedPid.add(proid);
//                        }
//                    }
//
//                } else {
//                    Log.e(TAG, "server. busy");
//                }
//            }catch (Exception e){
//                e.printStackTrace();
//            }
//            return null;
//        }
//        @SuppressLint("NewApi")
//        protected void onPostExecute(Void aVoid) {
//            super.onPostExecute(aVoid);
//            int insta = ints_acceptedPid.size();
//            new CreateIntrestpending().execute();
//            if(insta == 0){
//                intAccepted.setText("0");
//            }else{
//                intAccepted.setText(String.valueOf(ints_acceptedPid.size()));
//            }
//
//        }
//    }
//    private class CreateIntrestpending extends AsyncTask<Void, Void, Void> {
//        @Override
//        protected Void doInBackground(Void... voids) {
//            try{
//                ints_PendingPid.clear();
//
//                pref = DashboardActivity.this.getSharedPreferences("LoginDetails", Context.MODE_PRIVATE);
//                editor = pref.edit();
//                String uniqID = pref.getString("uniq_ID", null);
//                String url_01 = "https://www.anuragamatrimony.com/json/pages/recintrestpending.php";
//                List<NameValuePair> params = new ArrayList<NameValuePair>();
//                params.add(new BasicNameValuePair("uniqID", uniqID.toString().trim()));
//                params.add(new BasicNameValuePair("page", uSpage.toString().trim()));
//                JSONObject json = jsonParserc.makeHttpRequest( url_01,"POST", params);
//                Log.d("Create Response", json.toString());
//                if (json != null) {
//                    String addcont =json.getString("Reccontactpending");
//                    Object jsonResult = new JSONTokener(addcont).nextValue();
//                    if(jsonResult instanceof JSONObject){
//                        JSONObject jsonObj5 = new JSONObject(addcont);
//                        String proid = "";
//                        if (jsonObj5.has("proid")) {
//                            if (!jsonObj5.isNull("proid")) {
//                                proid = jsonObj5.getString("proid");
//                            }
//                        }
//                        ints_PendingPid.add(proid);
//
//
//                    }else {
//                        JSONArray rel = json.getJSONArray("Reccontactpending");
//                        for (int i = 0; i < rel.length(); i++) {
//                            JSONObject jsonObj5 = rel.getJSONObject(i);
//
//                            String proid = "";
//                            if (jsonObj5.has("proid")) {
//                                if (!jsonObj5.isNull("proid")) {
//                                    proid = jsonObj5.getString("proid");
//                                }
//                            }
//                            ints_PendingPid.add(proid);
//                        }
//                    }
//
//                } else {
//                    Log.e(TAG, "server. busy");
//                }
//            }catch (Exception e){
//                e.printStackTrace();
//            }
//            return null;
//        }
//        @SuppressLint("NewApi")
//        protected void onPostExecute(Void aVoid) {
//            super.onPostExecute(aVoid);
//
//            new CreateIntrestView().execute();
//            int insta = ints_PendingPid.size();
//            if(insta == 0){
//
//            }else{
//
//            }
//
//        }
//    }
//    private class CreateIntrestView extends AsyncTask<Void, Void, Void> {
//        @Override
//        protected Void doInBackground(Void... voids) {
//            try{
//                ints_ViewPid.clear();
//
//                pref = DashboardActivity.this.getSharedPreferences("LoginDetails", Context.MODE_PRIVATE);
//                editor = pref.edit();
//                String uniqID = pref.getString("uniq_ID", null);
//                String url_01 = "https://www.anuragamatrimony.com/json/pages/recintrestview.php";
//                List<NameValuePair> params = new ArrayList<NameValuePair>();
//                params.add(new BasicNameValuePair("uniqID", uniqID.toString().trim()));
//                params.add(new BasicNameValuePair("page", uSpage.toString().trim()));
//                JSONObject json = jsonParserc.makeHttpRequest( url_01,"POST", params);
//                Log.d("Create Response", json.toString());
//                if (json != null) {
//                    String addcont =json.getString("Reccontactview");
//                    Object jsonResult = new JSONTokener(addcont).nextValue();
//                    if(jsonResult instanceof JSONObject){
//                        JSONObject jsonObj5 = new JSONObject(addcont);
//                        String proid = "";
//                        if (jsonObj5.has("proid")) {
//                            if (!jsonObj5.isNull("proid")) {
//                                proid = jsonObj5.getString("proid");
//                            }
//                        }
//                        ints_ViewPid.add(proid);
//
//
//                    }else {
//                        JSONArray rel = json.getJSONArray("Reccontactview");
//                        for (int i = 0; i < rel.length(); i++) {
//                            JSONObject jsonObj5 = rel.getJSONObject(i);
//
//                            String proid = "";
//                            if (jsonObj5.has("proid")) {
//                                if (!jsonObj5.isNull("proid")) {
//                                    proid = jsonObj5.getString("proid");
//                                }
//                            }
//                            ints_ViewPid.add(proid);
//                        }
//                    }
//
//                } else {
//                    Log.e(TAG, "server. busy");
//                }
//            }catch (Exception e){
//                e.printStackTrace();
//            }
//            return null;
//        }
//        @SuppressLint("NewApi")
//        protected void onPostExecute(Void aVoid) {
//            super.onPostExecute(aVoid);
//;
//            int inV = ints_ViewPid.size();
//            int inP = ints_PendingPid.size();
//            if(inP == 0){
//                intView.setText("0");
//            }else{
//                int as = inP + inV;
//                intView.setText(String.valueOf(as));
//            }
//
//        }
//    }

    private class Viewmessagedecline extends AsyncTask<Void, Void, Void> {
        @Override
        protected Void doInBackground(Void... voids) {
            try{

                HttpHandler sh = new HttpHandler();
                pref = DashboardActivity.this.getSharedPreferences("LoginDetails", Context.MODE_PRIVATE);
                editor = pref.edit();
                String uniqID = pref.getString("uniq_ID", null);
                String url_01 = "https://www.anuragamatrimony.com/json/pages/requestcountdb.php?uniqID="+uniqID;
                String  jsonStr = sh.makeServiceCall(url_01);
                Log.d("Create Response", jsonStr.toString());
                JSONObject jsonObj = new JSONObject(jsonStr);
                if (jsonObj != null) {
                    JSONArray view_Profile = jsonObj.getJSONArray("MassegeReceive");
                    for (int i = 0; i < view_Profile.length(); i++) {
                        JSONObject jsonObj5 = view_Profile.getJSONObject(i);

                        //  intrestsendaccept,intrestreceivedpending,intrestreceivedviewed;

                        if (jsonObj5.has("intrestsendaccept")) {
                            if (!jsonObj5.isNull("intrestsendaccept")) {
                                intrestsendaccept = jsonObj5.getString("intrestsendaccept");
                            }
                        }


                        if (jsonObj5.has("intrestreceivedpending")) {
                            if (!jsonObj5.isNull("intrestreceivedpending")) {
                                intrestreceivedpending = jsonObj5.getString("intrestreceivedpending");
                            }
                        }
                        if (jsonObj5.has("intrestreceivedviewed")) {
                            if (!jsonObj5.isNull("intrestreceivedviewed")) {
                                intrestreceivedviewed = jsonObj5.getString("intrestreceivedviewed");
                            }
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
            if(intrestsendaccept != null && !intrestsendaccept.isEmpty()){
                intAccepted.setText(intrestsendaccept);
            }else{
                intAccepted.setText("0");
            }
            if(intrestreceivedpending != null && intrestreceivedviewed != null ){
                int inV = Integer.parseInt(intrestreceivedpending);
                int inP = Integer.parseInt(intrestreceivedviewed);
                int as = inP + inV;
                intView.setText(String.valueOf(as));
            }else{
                intView.setText("0");
            }

        }
    }


//    private class Profile_ViewFamily extends AsyncTask<Void, Void, Void> {
//
//        @Override
//        protected Void doInBackground(Void... voids) {
//            try{
//                HttpHandler sh = new HttpHandler();
//                uniqID = URLEncoder.encode(uniqID, "utf-8");
//                String url_01 ="https://www.anuragamatrimony.com/json/pages/familydetails.php?uniqID="+uniqID;
//                String  jsonStr = sh.makeServiceCall(url_01);
//                Log.d("Create Response", jsonStr.toString());
//                JSONObject jsonObj = new JSONObject(jsonStr);
//                if (jsonObj != null) {
//                    JSONArray view_Profile = jsonObj.getJSONArray("FamilyDetails");
//                    for (int i = 0; i < view_Profile.length(); i++) {
//                        JSONObject data = view_Profile.getJSONObject(i);
//
//                        if (data.has("familyId")) {
//                            if (!data.isNull("familyId")) {
//                                familyId = data.getString("familyId");
//                            }else{
//                                familyId="";
//                            }
//                        }else{
//                            familyId="";
//                        }
//                        if (data.has("aboutf")) {
//                            if (!data.isNull("aboutf")) {
//                                aboutf = data.getString("aboutf");
//                            }else{
//                                aboutf="";
//                            }
//                        }else{
//                            aboutf="";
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
//            new Profile_Viewpatner().execute();
//
//        }
//    }


    private class Profile_Viewpatner extends AsyncTask<Void, Void, Void> {

        @Override
        protected Void doInBackground(Void... voids) {
            try {
                HttpHandler sh = new HttpHandler();
                uniqID = URLEncoder.encode(uniqID, "utf-8");
                String url_01 = "https://www.anuragamatrimony.com/json/pages/partnerdetails.php?uniqID=" + uniqID;
                String jsonStr = sh.makeServiceCall(url_01);
                Log.d("Create Response", jsonStr.toString());
                JSONObject jsonObj = new JSONObject(jsonStr);
                if (jsonObj != null) {
                    JSONArray view_Profile = jsonObj.getJSONArray("PartnerDetails");
                    for (int i = 0; i < view_Profile.length(); i++) {
                        JSONObject data = view_Profile.getJSONObject(i);

                        if (data.has("PartnerID")) {
                            if (!data.isNull("PartnerID")) {
                                PartnerID = data.getString("PartnerID");
                            } else {
                                PartnerID = "";
                            }
                        } else {
                            PartnerID = "";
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
//            if (DashboardActivity.this.isDestroyed()) {
//                return;
//            }
//            dismissProgressDialog();
            new CreateUpdateProfile().execute();
//            if(familyId != null && !familyId.isEmpty()){
//                counts = counts  + 10;
//            }else{
//
//            }
//            if(aboutf != null && !aboutf.isEmpty()){
//                counts = counts  + 10;
//            }else{
//
//            }
//            if(PartnerID != null && !PartnerID.isEmpty()){
//                counts = counts  + 10;
//            }else{
//
//            }
            new Get_percent().execute();
//            txtprofilecomp.setText("Profile Completed –  "+String.valueOf(arr_profileper)+" %");
            txtprofilecomp.setText("Profile Completed :  "+arr_profileper+" %");



            if(mobile_verify.equals("1")){
//             Added by Rm 6   sep 22 for logout if prof is not verified===>
                showdilog();

//                End


            }else{
                final Dialog dialog = new Dialog(DashboardActivity.this, R.style.theme_dialog);
                dialog.requestWindowFeature(Window.FEATURE_NO_TITLE);
                dialog.setCancelable(false);
                dialog.setContentView(R.layout.dialogboxsendmessges4);
                TextView txtnameview =(TextView)dialog.findViewById(R.id.txtnameview);
                TextView txtsendbtn =(TextView)dialog.findViewById(R.id.txtsendbtn);
                final EditText txtmobilenos =(EditText)dialog.findViewById(R.id.txtmobilenos);
                txtmobilenos.setText(mobile);
                if(mobile_verify.equals("1")){
                    txtnameview.setText("Verified");
                }else{
                    txtnameview.setText("Unverified");
                }

                txtsendbtn.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public void onClick(View v) {
                        mobilenovier = txtmobilenos.getText().toString().trim();
                        if(mobilenovier != null && !mobilenovier.isEmpty()){
                            new Profile_sendotp().execute();
                            dialog.dismiss();
                        }else{
                            txtmobilenos.requestFocus();
                        }

                    }
                });

                Window window = dialog.getWindow();
                window.setLayout(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT);
                dialog.show();

            }

            if (photo != null && !photo.isEmpty()) {


            }else{
                final Dialog dialog = new Dialog(DashboardActivity.this, R.style.theme_dialog);
                dialog.requestWindowFeature(Window.FEATURE_NO_TITLE);
                dialog.setCancelable(false);
                dialog.setContentView(R.layout.dialogboxsendmessges7);
                TextView txtphoto =(TextView)dialog.findViewById(R.id.txtphoto);
                ImageView crdSubmit = (ImageView) dialog.findViewById(R.id.declineButton);
                crdSubmit.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public void onClick(View view) {
                        USERDATALogOut.logout(getApplicationContext(), "Logout Successfully");
                        Intent intent = new Intent(getApplicationContext(), LoginActivity.class);
                        startActivity(intent);
                        finishAffinity();
                    }
                });






//                TextView txtphoto =(TextView)dialog.findViewById(R.id.txtphoto);
//                txtphoto.setOnClickListener(new View.OnClickListener() {
//                    @Override
//                    public void onClick(View v) {
//
//                        if (photo != null && !photo.isEmpty()) {
//                            try{
//                                Intent ints = new Intent(getApplicationContext(), PhotoUploadActivity.class);
//                                startActivity(ints);
//                            }catch (Exception e){
//                                e.printStackTrace();
//                            }
//
//                        }else{
//                        }
//
//                    }
//                });
                txtphoto.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public void onClick(View v) {
                        try{
                            Intent ints = new Intent(getApplicationContext(), PhotoUploadActivity.class);
                            startActivity(ints);
                        }catch (Exception e){
                            e.printStackTrace();
                        }


                    }
                });

                Window window = dialog.getWindow();
                window.setLayout(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT);
                dialog.show();

            }
        }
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
                pref = DashboardActivity.this.getSharedPreferences("LoginDetails", Context.MODE_PRIVATE);
                editor = pref.edit();
                String  uniqID11 = pref.getString("uniq_ID", null);

                HttpHandler sh = new HttpHandler();
                uniqID11 = URLEncoder.encode(uniqID11, "utf-8");
                String url_01 ="https://www.anuragamatrimony.com/json/pages/mobile_verify_sms.php?uniqID="+uniqID11+"&mobileno="+mobilenovier;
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
            if (DashboardActivity.this.isDestroyed()) {
                return;
            }
            dismissProgressDialog();
            if(messageSendotp.equals("Success")){
                mobilenovier="";
                final Dialog dialog = new Dialog(DashboardActivity.this, R.style.theme_dialog);
                dialog.requestWindowFeature(Window.FEATURE_NO_TITLE);
                dialog.setCancelable(false);
                dialog.setContentView(R.layout.dialogboxsendmessges2);
                ImageView crdSubmit = (ImageView) dialog.findViewById(R.id.declineButton);
                TextView txtsendbtn =(TextView)dialog.findViewById(R.id.txtotp);
                final EditText txtOTP =(EditText)dialog.findViewById(R.id.txtOTP);

                crdSubmit.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public void onClick(View view) {
                        showdilog();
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
                pref = DashboardActivity.this.getSharedPreferences("LoginDetails", Context.MODE_PRIVATE);
                editor = pref.edit();
                String  uniqID11 = pref.getString("uniq_ID", null);

                HttpHandler sh = new HttpHandler();
                uniqID11 = URLEncoder.encode(uniqID11, "utf-8");
                String url_01 ="https://www.anuragamatrimony.com/json/pages/mobile_otp_verify.php?uniqID="+uniqID11+"&otp="+mobilenovier;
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
            if (DashboardActivity.this.isDestroyed()) {
                return;
            }
            dismissProgressDialog();
            if(messageSendotp.equals("Success")){
                showdilog();

            }else{

//                Added by RM 25 Aug ===> Invalid OTP code
                final BottomSheetDialog dialog = new BottomSheetDialog(DashboardActivity.this);
                dialog.setContentView(R.layout.bottomdialogbox10);
                dialog.setCancelable(true);
                TextView txt_messges = (TextView) dialog.findViewById(R.id.txt_messges);
                txt_messges.setText(messageSendotp);
                CardView crdSubmit = (CardView) dialog.findViewById(R.id.declineButton);
                crdSubmit.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public void onClick(View view) {
//                        added by RM (26 Aug 22) logout if invalid OTP ==>
                        try{
                            USERDATALogOut.logout(getApplicationContext(), "Logout Successfully");
                            Intent intent = new Intent(getApplicationContext(), LoginActivity.class);
                            startActivity(intent);
                            finishAffinity();
                        }catch (Exception ex){
                            ex.printStackTrace();
                        }
//                       End

                        dialog.dismiss();
                    }
                });
                dialog.show();
//                End  Added by RM 25 Aug

//                mobilenovier="";
//                final Dialog dialog = new Dialog(DashboardActivity.this, R.style.theme_dialog);
//                dialog.requestWindowFeature(Window.FEATURE_NO_TITLE);
//                dialog.setCancelable(false);
//                dialog.setContentView(R.layout.dialogboxsendmessges2);
//                ImageView crdSubmit = (ImageView) dialog.findViewById(R.id.declineButton);
//                TextView txtsendbtn =(TextView)dialog.findViewById(R.id.txtotp);
//                final EditText txtOTP =(EditText)dialog.findViewById(R.id.txtOTP);
//
//                crdSubmit.setOnClickListener(new View.OnClickListener() {
//                    @Override
//                    public void onClick(View view) {
//                        dialog.dismiss();
//                    }
//                });
//                txtsendbtn.setOnClickListener(new View.OnClickListener() {
//                    @Override
//                    public void onClick(View v) {
//                        mobilenovier = txtOTP.getText().toString().trim();
//                        if(mobilenovier != null && !mobilenovier.isEmpty()){
//                            new Profile_sendotp1().execute();
//                            dialog.dismiss();
//                        }else{
//                            txtOTP.requestFocus();
//                        }
//
//                    }
//                });
//
//                Window window = dialog.getWindow();
//                window.setLayout(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT);
//                dialog.show();

            }

        }
    }

    public  void showdilog(){
        if(verified.equals("1")){

        }else{
            final Dialog dialog = new Dialog(DashboardActivity.this, R.style.theme_dialog);
            dialog.requestWindowFeature(Window.FEATURE_NO_TITLE);
            dialog.setCancelable(false);
            dialog.setContentView(R.layout.dialogboxsendmessges3);
            ImageView crdSubmit = (ImageView) dialog.findViewById(R.id.declineButton);
//            added by RM (5 july 22) ===>
            crdSubmit.setVisibility(View.GONE);
//            End
            TextView txtsendbtn =(TextView)dialog.findViewById(R.id.txtotp);
            TextView txtuseridshow = (TextView)dialog.findViewById(R.id.txtuseridshow);
            TextView txtuserpassshow = (TextView)dialog.findViewById(R.id.txtuserpassshow);
            txtuseridshow.setText("Id : "+uniqID);
            txtuserpassshow.setText("Password : "+passw);
            crdSubmit.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View view) {
                    dialog.dismiss();
                }
            });
            txtsendbtn.setOnClickListener(new View.OnClickListener() {
                @SuppressLint("NewApi")
                @Override
                public void onClick(View v) {
                    dialog.dismiss();
//                        added by RM (5 july 22) logout if profile not verified ==>
                    try{
                        USERDATALogOut.logout(getApplicationContext(), "Logout Successfully");
                        Intent intent = new Intent(getApplicationContext(), LoginActivity.class);
                        startActivity(intent);
                        finishAffinity();
                    }catch (Exception ex){
                        ex.printStackTrace();
                    }
//                       End

                }
            });
            Window window = dialog.getWindow();
            window.setLayout(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT);
            dialog.show();
        }
    }
    @Override
    public boolean onKeyDown(int keyCode, KeyEvent event) {
        //Handle the back button
        if(keyCode == KeyEvent.KEYCODE_BACK) {
            Intent intents = new Intent(getApplicationContext(),Keycodeback.class);
            startActivity(intents);

        }
        else {
            return super.onKeyDown(keyCode, event);
        }

        return false;
    }

    private class Get_1 extends AsyncTask<Void, Void, Void> {
        @Override
        protected void onPreExecute() {
            super.onPreExecute();
            showProgressDialog();
        }
        @Override
        protected Void doInBackground(Void... voids) {
            try{

                HttpHandler sh = new HttpHandler();
                pref = DashboardActivity.this.getSharedPreferences("LoginDetails", Context.MODE_PRIVATE);
                String uniqIDs = pref.getString("uniq_ID", null);
                editor = pref.edit();
                String url_01 = "https://www.anuragamatrimony.com/json/pages/newsuggestsearch.php?uniqID="+uniqIDs;
                String  jsonStr = sh.makeServiceCall(url_01);
                Log.d("Create Response", jsonStr.toString());
                JSONObject jsonObj = new JSONObject(jsonStr);
                if (jsonObj != null) {
                    if (jsonObj.has("count")) {
                        if (!jsonObj.isNull("count")) {
                            count = jsonObj.getString("count");
                        }else{
                            count="";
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
            if (DashboardActivity.this.isDestroyed()) {
                return;
            }
            dismissProgressDialog();
            try {
                if (count.equals("0")) {
                    linarbtn.setVisibility(linarbtn.GONE);
                } else {
                    linarbtn.setVisibility(linarbtn.VISIBLE);
                }
            }catch (Exception e){
                e.printStackTrace();
            }

        }
    }

    private class CreateUpdateProfile extends AsyncTask<Void, Void, Void> {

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
            if (DashboardActivity.this.isDestroyed()) {
                return;
            }
            dismissProgressDialog();
        }
    }

    public static void deleteCache(Context context) {
        try {
            File dir = context.getCacheDir();
            deleteDir(dir);
        } catch (Exception e) { e.printStackTrace();}
    }
    public static boolean deleteDir(File dir) {
        if (dir != null && dir.isDirectory()) {
            String[] children = dir.list();
            for (int i = 0; i < children.length; i++) {
                boolean success = deleteDir(new File(dir, children[i]));
                if (!success) {
                    return false;
                }
            }
            return dir.delete();
        } else if(dir!= null && dir.isFile()) {
            return dir.delete();
        } else {
            return false;
        }
    }

    private class Profile_View1 extends AsyncTask<Void, Void, Void> {

        @Override
        protected Void doInBackground(Void... voids) {
            try {
                HttpHandler sh = new HttpHandler();
                uniqID = URLEncoder.encode(uniqID, "utf-8");
                String url_01 = "https://www.anuragamatrimony.com/json/pages/profile.php?uniqID=" + uniqID;
                String jsonStr = sh.makeServiceCall(url_01);
                Log.d("Create Response", jsonStr.toString());
                JSONObject jsonObj = new JSONObject(jsonStr);
                if (jsonObj != null) {
                    JSONArray view_Profile = jsonObj.getJSONArray("Details");
                    for (int i = 0; i < view_Profile.length(); i++) {
                        JSONObject data = view_Profile.getJSONObject(i);

                        if (data.has("userdataID")) {
                            if (!data.isNull("userdataID")) {
                                userdataID = data.getString("userdataID");
                            } else {
                                userdataID = "";
                            }
                        } else {
                            userdataID = "";
                        }
                        if (data.has("uniqID")) {
                            if (!data.isNull("uniqID")) {
                                uniqID = data.getString("uniqID");
                            } else {
                                uniqID = "";
                            }
                        } else {
                            uniqID = "";
                        }
                        if (data.has("emailID")) {
                            if (!data.isNull("emailID")) {
                                emailID = data.getString("emailID");
                            } else {
                                emailID = "";
                            }
                        } else {
                            emailID = "";
                        }
                        if (data.has("name")) {
                            if (!data.isNull("name")) {
                                name = data.getString("name");
                            } else {
                                name = "";
                            }
                        } else {
                            name = "";
                        }
                        if (data.has("age")) {
                            if (!data.isNull("age")) {
                                age = data.getString("age");
                            } else {
                                age = "";
                            }
                        } else {
                            age = "";
                        }
                        if (data.has("sex")) {
                            if (!data.isNull("sex")) {
                                sex = data.getString("sex");
                            } else {
                                sex = "";
                            }
                        } else {
                            sex = "";
                        }
                        if (data.has("religion")) {
                            if (!data.isNull("religion")) {
                                sub_Caste = data.getString("religion");
                            } else {
                                sub_Caste = "";
                            }
                        } else {
                            sub_Caste = "";
                        }
                        if (data.has("mstatus")) {
                            if (!data.isNull("mstatus")) {
                                mstatus = data.getString("mstatus");
                            } else {
                                mstatus = "";
                            }
                        } else {
                            mstatus = "";
                        }
                        if (data.has("child")) {
                            if (!data.isNull("child")) {
                                child = data.getString("child");
                            } else {
                                child = "";
                            }
                        } else {
                            child = "";
                        }
                        if (data.has("childLiving")) {
                            if (!data.isNull("childLiving")) {
                                childLiving = data.getString("childLiving");
                            } else {
                                childLiving = "";
                            }
                        } else {
                            childLiving = "";
                        }
                        if (data.has("employedin")) {
                            if (!data.isNull("employedin")) {
                                employedin = data.getString("employedin");
                            } else {
                                employedin = "";
                            }
                        } else {
                            employedin = "";
                        }
                        if (data.has("height")) {
                            if (!data.isNull("height")) {
                                height = data.getString("height");
                            } else {
                                height = "";
                            }
                        } else {
                            height = "";
                        }
                        if (data.has("heightNo")) {
                            if (!data.isNull("heightNo")) {
                                heightNo = data.getString("heightNo");
                                if (heightNo.equals("0")) {
                                    heightNo = "";
                                }
                            } else {
                                heightNo = "";
                            }
                        } else {
                            heightNo = "";
                        }
                        if (data.has("wt")) {
                            if (!data.isNull("wt")) {
                                wt = data.getString("wt");
                            } else {
                                wt = "";
                            }
                        } else {
                            wt = "";
                        }
                        if (data.has("bodytype")) {
                            if (!data.isNull("bodytype")) {
                                bodytype = data.getString("bodytype");
                            } else {
                                bodytype = "";
                            }
                        } else {
                            bodytype = "";
                        }
                        if (data.has("complexion")) {
                            if (!data.isNull("complexion")) {
                                complexion = data.getString("complexion");
                            } else {
                                complexion = "";
                            }
                        } else {
                            complexion = "";
                        }
                        if (data.has("specialcase")) {
                            if (!data.isNull("specialcase")) {
                                specialcase = data.getString("specialcase");
                            } else {
                                specialcase = "";
                            }
                        } else {
                            specialcase = "";
                        }
                        if (data.has("bloodgroup")) {
                            if (!data.isNull("bloodgroup")) {
                                bloodgroup = data.getString("bloodgroup");
                            } else {
                                bloodgroup = "";
                            }
                        } else {
                            bloodgroup = "";
                        }
                        if (data.has("qualification")) {
                            if (!data.isNull("qualification")) {
                                qualification = data.getString("qualification");
                            } else {
                                qualification = "";
                            }
                        } else {
                            qualification = "";
                        }
                        if (data.has("qdetail")) {
                            if (!data.isNull("qdetail")) {
                                qdetail = data.getString("qdetail");
                            } else {
                                qdetail = "";
                            }
                        } else {
                            qdetail = "";
                        }
                        if (data.has("occupation")) {
                            if (!data.isNull("occupation")) {
                                occupation = data.getString("occupation");
                            } else {
                                occupation = "";
                            }
                        } else {
                            occupation = "";
                        }
                        if (data.has("occudetail")) {
                            if (!data.isNull("occudetail")) {
                                occudetail = data.getString("occudetail");
                            } else {
                                occudetail = "";
                            }
                        } else {
                            occudetail = "";
                        }
                        if (data.has("income")) {
                            if (!data.isNull("income")) {
                                income = data.getString("income");
                            } else {
                                income = "";
                            }
                        } else {
                            income = "";
                        }
                        if (data.has("mtongue")) {
                            if (!data.isNull("mtongue")) {
                                mtongue = data.getString("mtongue");
                            } else {
                                mtongue = "Hindi";
                            }
                        } else {
                            mtongue = "Hindi";
                        }
                        if (data.has("caste")) {
                            if (!data.isNull("caste")) {
                                sub_Sect = data.getString("caste");
                            } else {
                                sub_Sect = "";
                            }
                        } else {
                            sub_Sect = "";
                        }
                        if (data.has("pincode")) {
                            if (!data.isNull("pincode")) {
                                pincode = data.getString("pincode");
                                if (pincode.equals("0")) {
                                    pincode = "";
                                }
                            } else {
                                pincode = "";
                            }
                        } else {
                            pincode = "";
                        }
                        if (data.has("subcaste")) {
                            if (!data.isNull("subcaste")) {
                                subcaste = data.getString("subcaste");
                            } else {
                                subcaste = "";
                            }
                        } else {
                            subcaste = "";
                        }
                        if (data.has("gotra")) {
                            if (!data.isNull("gotra")) {
                                gotra = data.getString("gotra");
                            } else {
                                gotra = "";
                            }
                        } else {
                            gotra = "";
                        }
                        if (data.has("star")) {
                            if (!data.isNull("star")) {
                                star = data.getString("star");
                            } else {
                                star = "";
                            }
                        } else {
                            star = "";
                        }
                        if (data.has("rasi")) {
                            if (!data.isNull("rasi")) {
                                rasi = data.getString("rasi");
                            } else {
                                rasi = "";
                            }
                        } else {
                            rasi = "";
                        }
                        if (data.has("horoscope")) {
                            if (!data.isNull("horoscope")) {
                                horoscope = data.getString("horoscope");
                            } else {
                                horoscope = "";
                            }
                        } else {
                            horoscope = "";
                        }
                        if (data.has("manglik")) {
                            if (!data.isNull("manglik")) {
                                manglik = data.getString("manglik");
                            } else {
                                manglik = "";
                            }
                        } else {
                            manglik = "";
                        }
                        if (data.has("state1")) {
                            if (!data.isNull("state1")) {
                                state1 = data.getString("state1");
                            } else {
                                state1 = "";
                            }
                        } else {
                            state1 = "";
                        }
                        if (data.has("city")) {
                            if (!data.isNull("city")) {
                                city = data.getString("city");
                            } else {
                                city = "";
                            }
                        } else {
                            city = "";
                        }
                        if (data.has("address")) {
                            if (!data.isNull("address")) {
                                address = data.getString("address");
                            } else {
                                address = "";
                            }
                        } else {
                            address = "";
                        }
                        if (data.has("mobile")) {
                            if (!data.isNull("mobile")) {
                                mobile = data.getString("mobile");
                            } else {
                                mobile = "";
                            }
                        } else {
                            mobile = "";
                        }
                        if (data.has("aboutme")) {
                            if (!data.isNull("aboutme")) {
                                aboutme = data.getString("aboutme");
                            } else {
                                aboutme = "";
                            }
                        } else {
                            aboutme = "";
                        }
                        if (data.has("Country")) {
                            if (!data.isNull("Country")) {
                                Country = data.getString("Country");
                            } else {
                                Country = "";
                            }
                        } else {
                            Country = "";
                        }
                        if (data.has("Citizenship")) {
                            if (!data.isNull("Citizenship")) {
                                Citizenship = data.getString("Citizenship");
                            } else {
                                Citizenship = "";
                            }
                        } else {
                            Citizenship = "";
                        }
                        if (data.has("postedby")) {
                            if (!data.isNull("postedby")) {
                                postedby = data.getString("postedby");
                            } else {
                                postedby = "";
                            }
                        } else {
                            postedby = "";
                        }
                        if (data.has("photo")) {
                            if (!data.isNull("photo")) {
                                photo = data.getString("photo");
                            } else {
                                photo = "";
                            }
                        } else {
                            photo = "";
                        }
                        if (data.has("photo1")) {
                            if (!data.isNull("photo1")) {
                                photo1 = data.getString("photo1");
                            } else {
                                photo1 = "";
                            }
                        } else {
                            photo1 = "";
                        }
                        if (data.has("photo2")) {
                            if (!data.isNull("photo2")) {
                                photo2 = data.getString("photo2");
                            } else {
                                photo2 = "";
                            }
                        } else {
                            photo2 = "";
                        }
                        if (data.has("dob")) {
                            if (!data.isNull("dob")) {
                                dob = data.getString("dob");
                            } else {
                                dob = "";
                            }
                        } else {
                            dob = "";
                        }
                        if (data.has("f2")) {
                            if (!data.isNull("f2")) {
                                f2 = data.getString("f2");
                                if (f2.equals("0")) {
                                    f2 = "";
                                }
                            } else {
                                f2 = "";
                            }
                        } else {
                            f2 = "";
                        }
                        if (data.has("f3")) {
                            if (!data.isNull("f3")) {
                                f3 = data.getString("f3");
                            } else {
                                f3 = "";
                            }
                        } else {
                            f3 = "";
                        }
                        if (data.has("smoke")) {
                            if (!data.isNull("smoke")) {
                                smoke = data.getString("smoke");
                            } else {
                                smoke = "No";
                            }
                        } else {
                            smoke = "No";
                        }
                        if (data.has("nri")) {
                            if (!data.isNull("nri")) {
                                nri = data.getString("nri");
                            } else {
                                nri = "";
                            }
                        } else {
                            nri = "";
                        }
                        if (data.has("nadi")) {
                            if (!data.isNull("nadi")) {
                                nadi = data.getString("nadi");
                            } else {
                                nadi = "";
                            }
                        } else {
                            nadi = "";
                        }
                        if (data.has("foodpref")) {
                            if (!data.isNull("foodpref")) {
                                foodpref = data.getString("foodpref");
                            } else {
                                foodpref = "";
                            }
                        } else {
                            foodpref = "";
                        }
                        if (data.has("incomeno")) {
                            if (!data.isNull("incomeno")) {
                                incomeno = data.getString("incomeno");
                                if (incomeno.equals("0")) {
                                    incomeno = "";
                                }
                            } else {
                                incomeno = "";
                            }
                        } else {
                            incomeno = "";
                        }
                        if (data.has("empid")) {
                            if (!data.isNull("empid")) {
                                empid = data.getString("empid");
                                if (empid.equals("0")) {
                                    empid = "";
                                }
                            } else {
                                empid = "";
                            }
                        } else {
                            empid = "";
                        }
                        if (data.has("birthplace")) {
                            if (!data.isNull("birthplace")) {
                                birthplace = data.getString("birthplace");
                            } else {
                                birthplace = "";
                            }
                        } else {
                            birthplace = "";
                        }
                        if (data.has("birthtime")) {
                            if (!data.isNull("birthtime")) {
                                birthtime = data.getString("birthtime");
                            } else {
                                birthtime = "";
                            }
                        } else {
                            birthtime = "";
                        }
                        if (data.has("gan")) {
                            if (!data.isNull("gan")) {
                                gan = data.getString("gan");
                            } else {
                                gan = "";
                            }
                        } else {
                            gan = "";
                        }
                        if (data.has("otherinterest")) {
                            if (!data.isNull("otherinterest")) {
                                otherinterest = data.getString("otherinterest");
                            } else {
                                otherinterest = "";
                            }
                        } else {
                            otherinterest = "";
                        }
                        if (data.has("interests")) {
                            if (!data.isNull("interests")) {
                                interests = data.getString("interests");
                            } else {
                                interests = "";
                            }
                        } else {
                            interests = "";
                        }
                        if (data.has("otherhobby")) {
                            if (!data.isNull("otherhobby")) {
                                otherhobby = data.getString("otherhobby");
                            } else {
                                otherhobby = "";
                            }
                        } else {
                            otherhobby = "";
                        }
                        if (data.has("hobby")) {
                            if (!data.isNull("hobby")) {
                                hobby = data.getString("hobby");
                            } else {
                                hobby = "";
                            }
                        } else {
                            hobby = "";
                        }
                        if (data.has("birthbaldasa")) {
                            if (!data.isNull("birthbaldasa")) {
                                birthbaldasa = data.getString("birthbaldasa");
                            } else {
                                birthbaldasa = "";
                            }
                        } else {
                            birthbaldasa = "";
                        }
                        if (data.has("other_mtongue")) {
                            if (!data.isNull("other_mtongue")) {
                                other_mtongue = data.getString("other_mtongue");
                            } else {
                                other_mtongue = "";
                            }
                        } else {
                            other_mtongue = "";
                        }
                        if (data.has("paada")) {
                            if (!data.isNull("paada")) {
                                paada = data.getString("paada");
                            } else {
                                paada = "";
                            }
                        } else {
                            paada = "";
                        }
                        if (data.has("drink")) {
                            if (!data.isNull("drink")) {
                                drink = data.getString("drink");
                            } else {
                                drink = "No";
                            }
                        } else {
                            drink = "No";
                        }


                        if (data.has("lastlogin")) {
                            if (!data.isNull("lastlogin")) {
                                lastlogin = data.getString("lastlogin");
                            } else {
                                lastlogin = "";
                            }
                        } else {
                            lastlogin = "";
                        }
                        if (data.has("membertype")) {
                            if (!data.isNull("membertype")) {
                                membertype = data.getString("membertype");
                            } else {
                                membertype = "";
                            }
                        } else {
                            membertype = "";
                        }
                        if (data.has("dop")) {
                            if (!data.isNull("dop")) {
                                dop = data.getString("dop");
                            } else {
                                dop = "";
                            }
                        } else {
                            dop = "";
                        }
                        if (data.has("rstatus")) {
                            if (!data.isNull("rstatus")) {
                                rstatus = data.getString("rstatus");
                            } else {
                                rstatus = "";
                            }
                        } else {
                            rstatus = "";
                        }
                        if (data.has("mdateto")) {
                            if (!data.isNull("mdateto")) {
                                mdateto = data.getString("mdateto");
                            } else {
                                mdateto = "";
                            }
                        } else {
                            mdateto = "";
                        }
                        if (data.has("regtype")) {
                            if (!data.isNull("regtype")) {
                                regtype = data.getString("regtype");
                            } else {
                                regtype = "";
                            }
                        } else {
                            regtype = "";
                        }
                        if (data.has("mobile_verify")) {
                            if (!data.isNull("mobile_verify")) {
                                mobile_verify = data.getString("mobile_verify");
                            } else {
                                mobile_verify = "";
                            }
                        } else {
                            mobile_verify = "";
                        }
                        if (data.has("photo_approval")) {
                            if (!data.isNull("photo_approval")) {
                                photo_approval = data.getString("photo_approval");
                            } else {
                                photo_approval = "";
                            }
                        } else {
                            photo_approval = "";
                        }

                        if (data.has("passw")) {
                            if (!data.isNull("passw")) {
                                passw = data.getString("passw");
                            } else {
                                passw = "";
                            }
                        } else {
                            passw = "";
                        }

                        if (data.has("verified")) {
                            if (!data.isNull("verified")) {
                                verified = data.getString("verified");
                            } else {
                                verified = "";
                            }
                        } else {
                            verified = "";
                        }
                        if (data.has("phone")) {
                            if (!data.isNull("phone")) {
                                phone = data.getString("phone");
                            } else {
                                phone = "";
                            }
                        } else {
                            phone = "";
                        }
                        if (data.has("matchastro")) {
                            if (!data.isNull("matchastro")) {
                                matchastro = data.getString("matchastro");
                            } else {
                                matchastro = "";
                            }
                        } else {
                            matchastro = "";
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
            try{

                txtupgredmember1.setText(membertype+"\n Member");
                try{
                    if (dop != null && !dop.isEmpty()) {
                        String[] separated = dop.split(" ");
                        String day = separated[0];
                        String mon = separated[1];
                        if (day != null && !day.isEmpty()) {
                            String[] separated1 = day.split("-");
                            String y = separated1[0];
                            String m = separated1[1];
                            String h = separated1[2];
                            day = h + "-" + monthShow11(m) + "-" + y;
                            txtmembersine.setText("Member Since  :  "+day);
                        } else {
                            txtmembersine.setText("Member Since  : ");
                        }
                    } else {
                        txtmembersine.setText("Member Since : ");
                    }
                }catch (ArrayIndexOutOfBoundsException e){
                    e.printStackTrace();
                }catch (Exception e){
                    e.printStackTrace();
                }

//                 if(membertype.equals("free") == false && matchastro == "" ){
//                    lin_astrological.setVisibility(View.VISIBLE);
//                }else{
////                    lin_astrological.setVisibility(View.GONE);
//                }

                if(membertype.equals("Silver") || membertype.equals("silver")){
                    img_Memship.setImageResource(R.mipmap.sliver);
                } else if(membertype.equals("Gold") || membertype.equals("gold")){
                    img_Memship.setImageResource(R.mipmap.golden);
                } else if(membertype.equals("Platinium") || membertype.equals("Platinium")){
                    img_Memship.setImageResource(R.mipmap.platinimu);
                }else{
                    img_Memship.setImageResource(R.mipmap.membershipicon);
//                    if(matchastro == ""){
//
//                        lin_astrological =(LinearLayout)findViewById(R.id.lin_astrological);
//                        lin_astrological.setVisibility(lin_astrological.VISIBLE);
//                    }
                }

                if(membertype.equals("free") || membertype.equals("Free")){
                    txtfreemembership.setText("Member type  :  "+membertype);
                    txtmembershipshow.setVisibility(txtmembershipshow.VISIBLE);
                    txtviewmarq1.setVisibility(txtviewmarq1.VISIBLE);
                    linerviewcontact.setVisibility(linerviewcontact.GONE);
                    txtfreemembership.setVisibility(txtfreemembership.VISIBLE);
                    cardfree.setVisibility(cardfree.VISIBLE);
                    cardpaid.setVisibility(cardpaid.GONE);
                }else{
                    txtfreemembership.setVisibility(txtfreemembership.GONE);
                    txtviewmarq1.setVisibility(txtviewmarq1.GONE);
                    linerviewcontact.setVisibility(linerviewcontact.VISIBLE);
                    txtmembershipshow.setVisibility(txtmembershipshow.VISIBLE);
                    cardfree.setVisibility(cardfree.GONE);
                    cardpaid.setVisibility(cardpaid.VISIBLE);
                }

                if(mdateto != null && !mdateto.isEmpty()){
                    if(mdateto.equals("0000-00-00 00:00:00")){
                        txtupgredmemberdate.setVisibility(txtupgredmemberdate.GONE);
                    }else{
                        txtupgredmemberdate.setVisibility(txtupgredmemberdate.VISIBLE);
                        StringTokenizer tokens = new StringTokenizer(mdateto, " ");
                        String first = tokens.nextToken();
                        String second = tokens.nextToken();
                        StringTokenizer tokens1 = new StringTokenizer(first, "-");
                        String first1 = tokens1.nextToken();
                        String second1 = tokens1.nextToken();
                        String thered = tokens1.nextToken();
                        txtupgredmemberdate.setText("Valid till  :  "+thered+"-"+monthShow1(second1)+"-"+first1);
                    }
                }else{
                    txtupgredmemberdate.setVisibility(txtupgredmemberdate.GONE);
                }
            }catch (Exception e){
                e.printStackTrace();
            }

        }
    }

}