package com.jashnasolutions.anuragamatrimony.HomePackage;

import android.annotation.SuppressLint;
import android.app.Dialog;
import android.app.ProgressDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.SharedPreferences;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Color;
import android.net.Uri;
import android.os.AsyncTask;
import android.os.Build;
import android.os.Bundle;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import com.google.android.material.appbar.AppBarLayout;
import com.google.android.material.bottomnavigation.BottomNavigationView;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.google.android.material.navigation.NavigationView;
import com.google.android.material.snackbar.Snackbar;
import androidx.core.content.ContextCompat;
import androidx.core.view.GravityCompat;
import androidx.core.view.MenuItemCompat;
import androidx.drawerlayout.widget.DrawerLayout;
import androidx.appcompat.app.ActionBarDrawerToggle;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;
import androidx.appcompat.widget.Toolbar;
import android.text.Html;
import android.util.Log;
import android.view.Gravity;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.animation.AlphaAnimation;
import android.view.inputmethod.InputMethodManager;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;

import com.jashnasolutions.anuragamatrimony.Adpterpackage.SerachResultAdpterIntRec12;
import com.jashnasolutions.anuragamatrimony.Adpterpackage.ViewPagerAdapter;
import com.jashnasolutions.anuragamatrimony.EditProfilePackage.DeleteMyProfileActivity;
import com.jashnasolutions.anuragamatrimony.EditProfilePackage.EditChangePassword;
import com.jashnasolutions.anuragamatrimony.EditProfilePackage.EditHoroscopeDetails;
import com.jashnasolutions.anuragamatrimony.EditProfilePackage.EditManageDocument;
import com.jashnasolutions.anuragamatrimony.EditProfilePackage.ExpressInterestActivity;
import com.jashnasolutions.anuragamatrimony.EditProfilePackage.ForwardProfiles;
import com.jashnasolutions.anuragamatrimony.EditProfilePackage.MymembershipActivity;
import com.jashnasolutions.anuragamatrimony.EditProfilePackage.MymembershipPaidActivity;
import com.jashnasolutions.anuragamatrimony.EditProfilePackage.NewMyMembershipActivity;
import com.jashnasolutions.anuragamatrimony.EditProfilePackage.PhotoUploadActivity;
import com.jashnasolutions.anuragamatrimony.FragmentClass.IntReceAcceptedFragment;
import com.jashnasolutions.anuragamatrimony.FragmentClass.IntReceDeclinedFragment;
import com.jashnasolutions.anuragamatrimony.FragmentClass.IntRecePendingFragment;
import com.jashnasolutions.anuragamatrimony.FragmentClass.IntReceViewedFragment;
import com.jashnasolutions.anuragamatrimony.FragmentClass.IntSendAcceptedFragment;
import com.jashnasolutions.anuragamatrimony.FragmentClass.IntSendDeclinedFragment;
import com.jashnasolutions.anuragamatrimony.FragmentClass.IntSendPendingFragment;
import com.jashnasolutions.anuragamatrimony.FragmentClass.IntSendViewedFragment;
import com.jashnasolutions.anuragamatrimony.FragmentClass.MessgesDeclinedPendingFragment;
import com.jashnasolutions.anuragamatrimony.FragmentClass.MessgesDeclinedViewsFragment;
import com.jashnasolutions.anuragamatrimony.FragmentClass.MessgesRecviedPendingFragment;
import com.jashnasolutions.anuragamatrimony.FragmentClass.MessgesReplieViewsFragment;
import com.jashnasolutions.anuragamatrimony.FragmentClass.MessgesRepliedPendingFragment;
import com.jashnasolutions.anuragamatrimony.FragmentClass.MessgesSendPendingFragment;
import com.jashnasolutions.anuragamatrimony.FragmentClass.MessgesSendViewsFragment;
import com.jashnasolutions.anuragamatrimony.FragmentClass.MessgesViewsPendingFragment;
import com.jashnasolutions.anuragamatrimony.HelperClass.Age;
import com.jashnasolutions.anuragamatrimony.HelperClass.AgeCalculator;
import com.jashnasolutions.anuragamatrimony.HelperClass.Api;
import com.jashnasolutions.anuragamatrimony.HelperClass.CircleImageView;
import com.jashnasolutions.anuragamatrimony.HelperClass.Constantss;
import com.jashnasolutions.anuragamatrimony.HelperClass.HttpHandler;
import com.jashnasolutions.anuragamatrimony.HelperClass.JSONParser;
import com.jashnasolutions.anuragamatrimony.HelperClass.USERDATALogOut;
import com.jashnasolutions.anuragamatrimony.LoginPackage.LoginActivity;
import com.jashnasolutions.anuragamatrimony.R;
import com.github.florent37.arclayout.ArcLayout;
import com.squareup.picasso.Picasso;

import org.apache.http.NameValuePair;
import org.apache.http.message.BasicNameValuePair;
import org.json.JSONArray;
import org.json.JSONObject;
import org.json.JSONTokener;

import java.io.InputStream;
import java.net.URLEncoder;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.StringTokenizer;

import static android.content.ContentValues.TAG;

public class ViewProfile extends AppCompatActivity
        implements NavigationView.OnNavigationItemSelectedListener,AppBarLayout.OnOffsetChangedListener {

    private static final float PERCENTAGE_TO_SHOW_TITLE_AT_TOOLBAR = 0.9f;
    private static final float PERCENTAGE_TO_HIDE_TITLE_DETAILS = 0.3f;
    private static final int ALPHA_ANIMATIONS_DURATION = 200;
    private boolean mIsTheTitleVisible = false;
    private boolean mIsTheTitleContainerVisible = true;
    private RelativeLayout mTitleContainer;
    private TextView textToolBarUserName;
    private TextView textUserName;
    private TextView textFileTitle;
    private TextView textCategory;
    private TextView textcityss;
    private TextView profileby;
    private TextView txtmembership;
    private String txtnotes1;
    private TextView txtlastlogin;
    private CircleImageView imageProfile, imageToolBar;
    private AppBarLayout mAppBarLayout;
    private Toolbar mToolbar;
    private ArcLayout crescentoContainer;

    ViewPagerAdapter adapter16;



    private BottomNavigationView navigation,navigationaButton;
    private DrawerLayout drawer;
    private ActionBarDrawerToggle toggle;
    private NavigationView navigationView;
    private LinearLayout linearPP,linearFD,linearAboutMe,linear2,linearpersonalnotes;
    private LinearLayout linearReportprofile;
    private TextView v_txtmstatus,v_txtheight,v_txtphystatus,v_livingloc,v_aboutme,v_txtpaada,v_txtHoroscope, view_Horoscope;
    private TextView v_txtmTone,v_txtsubcast,v_txtsubsect,v_txtDOB,v_txtDOBtime,v_txtDOBplace,v_txtgotram,v_txtstar,v_txtrashi,v_txtUserAge;
    private TextView v_txteduction,v_txteductionDet,v_txtoccuption,v_txtoccuptionDet,v_txtEmpIn,v_txtanuuicome;
    private TextView v_txtbodytype,v_txtwt,v_txtcomplesx,v_txtboaadgroup,v_txteatingHab,v_txtsmoke,v_txtdrink,v_txthobbies,v_txtInterests;
    private TextView v_aboutF,v_NosisterMag,v_NobrotherMag,v_NoYbrother,v_NoYsister,v_NoelderSis,v_NoelderBro,v_motherlivs,v_fatherlivs,
                     v_motherOcc,v_fatherOcc,v_ancestral,v_familytype,v_familystatus,v_familyvalue;
    private TextView vP_txtages,vP_txtmstatus,vP_txtheght,vP_txtchild,vP_txtchild1,vP_txtsubcaste,vP_txtsubsect,vP_txtedus,vP_txtoccus,
                     vP_txtemp,vP_txtcuntry,vP_txtExtion;


    private String userdataID,uniqID,emailID,name,age,sex,mstatus,child,childLiving,employedin,height,heightNo,wt;
    private String bodytype,complexion,specialcase,bloodgroup,qualification,qdetail,occupation,occudetail,income;
    private String mtongue,pincode,subcaste,gotra,star,rasi,horoscope,manglik,state1,city,address,mobile,aboutme;
    private String postedby,photo,dob,f2,f3,photo1,photo2,Citizenship,Country,foodpref,incomeno,empid,birthplace,birthtime;
    private String gan,nadi,nri,smoke,drink,paada,other_mtongue,birthbaldasa,hobby,otherhobby,interests,otherinterest,lastlogin;
    private String sub_Caste,sub_Sect,membertype,dop,message,photo_protect,photo_approval;
    private String familyId,familyValues,familyStatus,fName,fAlive,fOccupation,mName,mAlive,mOccupation,bMarried,
                   sElder,sYounger,sMarried,familyType,ancestralOrigin,aboutf,cperson,bElder,bYounger;
    private String PartnerID,agex,agey,heightx,heighty,pmstatus,pchild,ppchild,preligion,pcaste,peducation,poccupation,pemployedin,pCountry,pexpectation;
    private ProgressDialog pDialog;
    private  Snackbar snackbar;
    private String viewPhone,viewMobile,viewaddress,viewemailID,viewRemCon,totalContact,Massageview,sendsubject,sendmsga,success
                   ,expsta,smssta,vconsta,srtpro,messageviewa,passw_photo,remark,matchastro;


    SharedPreferences pref;
    SharedPreferences.Editor editor;
    JSONParser jsonParserc = new JSONParser();

    private CircleImageView hederImg;
    private View hView;
    private TextView txtHeder_ID,textViewYear,textViewYear1;
    private String userdataIDuser,uniqIDuser,nameuser,sexuser,ageuser,membertypeuser,mstatususer,photouser,messageinfo;
    LinearLayout linsShortlisted,linsExpressInt,linearsendmessges,linearviewcont,linearPhotoRequest,horo_match;
    LinearLayout linsShortlisted1,linsExpressInt1,linearsendmessges1,linearviewcont1;
    ImageView img_shotlist,img_ExpressInt,img_Sendmeg,img_viewcontac;
//    Added by VN 22-june for new feature checked not interested
    TextView chkNotInterested;
    private String lv_Interested = "0",interested;
    LinearLayout linsInterested1,linsInterested;
//    ends..
    /*Added by Vn 22-Nov-22 to show view horoscope*/
    private String horo_approval;
    private String file_url,s1,s2;
//    ends...
    private String calledFrom;//Added by VN 20-Jan23 to know previous activity for view profile
    private String uSpage;//Added uSpage to return the view profile back to same page no.

    private LinearLayout mlinearblockprofile; //Added By VN7Feb23 to block profile.
    private  String block,lv_block = "0";//Added By VN7Feb23 to block profile.
    private  String report,lv_report = "0";//Added By RM 9 Feb23 to block profile.
    private TextView mTVBlockProfile;//Added By VN7Feb23 to block profile.

    //Added by RM 31-july-23 to call webview horo
    private LinearLayout mLLWebViewHoro;
    private TextView mv_txtWebViewHoroscope;
    private WebView mwebViewHoro;
    private String url;
//    End
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_viewprofile);
        mToolbar = (Toolbar) findViewById(R.id.mainToolbar);
        setSupportActionBar(mToolbar);

        linearReportprofile = (LinearLayout) findViewById(R.id.linearReportprofile);

        navigation = (BottomNavigationView) findViewById(R.id.navigation);
        navigationaButton = (BottomNavigationView) findViewById(R.id.navigationaButton);
        navigation.setOnNavigationItemSelectedListener(mOnNavigationItemSelectedListener);
        navigationaButton.setOnNavigationItemSelectedListener(mOnNavigationItemSelectedListener);

//        navigationaButton.setOnNavigationItemSelectedListener(new BottomNavigationView.OnNavigationItemSelectedListener() {
//            @Override
//            public boolean onNavigationItemSelected(@NonNull MenuItem item) {
//                return false;
//            }
//        });

        drawer = (DrawerLayout) findViewById(R.id.drawer_layout);
        toggle = new ActionBarDrawerToggle(
                this, drawer, mToolbar, R.string.navigation_drawer_open, R.string.navigation_drawer_close);
        drawer.addDrawerListener(toggle);
        toggle.syncState();

        navigationView = (NavigationView) findViewById(R.id.nav_view);
        navigationView.setNavigationItemSelectedListener(this);
        navigationView.setVisibility(navigationView.VISIBLE);
        hView =  navigationView.getHeaderView(0);
        txtHeder_ID =(TextView)hView.findViewById(R.id.txtHeder_ID);
        textViewYear =(TextView)hView.findViewById(R.id.textViewYear);
        textViewYear1 =(TextView)hView.findViewById(R.id.textViewYear1);
        hederImg  =(CircleImageView)hView.findViewById(R.id.hederImg);

        textToolBarUserName = (TextView) findViewById(R.id.textToolBarUserName);
        textUserName = (TextView) findViewById(R.id.textUserName);
        textFileTitle = (TextView) findViewById(R.id.textFileTitle);
        txtlastlogin = (TextView) findViewById(R.id.txtlastlogin);
        txtmembership = (TextView) findViewById(R.id.txtmembership);
        profileby =  (TextView) findViewById(R.id.profileby);
        textcityss = (TextView) findViewById(R.id.textcityss);
        textCategory = (TextView) findViewById(R.id.textCategory);
        imageToolBar = (CircleImageView) findViewById(R.id.imageToolBar);
        imageProfile = (CircleImageView) findViewById(R.id.imageProfile);
        mTitleContainer = (RelativeLayout) findViewById(R.id.relativeLayoutTitle);
        mAppBarLayout = (AppBarLayout) findViewById(R.id.mainAppbar);
        crescentoContainer =(ArcLayout)findViewById(R.id.crescentoContainer);
        mAppBarLayout.addOnOffsetChangedListener(this);
        startAlphaAnimation(textToolBarUserName, 0, View.INVISIBLE);
        startAlphaAnimation(imageToolBar, 0, View.INVISIBLE);
        mToolbar.setVisibility(mToolbar.GONE);

        v_txtmstatus =(TextView)findViewById(R.id.v_txtmstatus);
        v_txtheight =(TextView)findViewById(R.id.v_txtheight);
        v_txtphystatus =(TextView)findViewById(R.id.v_txtphystatus);
        v_livingloc =(TextView)findViewById(R.id.v_livingloc);
        v_aboutme =(TextView)findViewById(R.id.v_aboutme);
        v_txtmTone =(TextView)findViewById(R.id.v_txtmTone);
        v_txtsubcast =(TextView)findViewById(R.id.v_txtsubcast);
        v_txtsubsect =(TextView)findViewById(R.id.v_txtsubsect);
        v_txtDOB =(TextView)findViewById(R.id.v_txtDOB);
        v_txtDOBtime =(TextView)findViewById(R.id.v_txtDOBtime);
        v_txtDOBplace =(TextView)findViewById(R.id.v_txtDOBplace);
        v_txtUserAge = (TextView)findViewById(R.id.v_txtUserAge);
        v_txtgotram =(TextView)findViewById(R.id.v_txtgotram);
        v_txtstar =(TextView)findViewById(R.id.v_txtstar);
        v_txtrashi =(TextView)findViewById(R.id.v_txtrashi);
        v_txtpaada =(TextView)findViewById(R.id.v_txtpaada);
        v_txtHoroscope =(TextView)findViewById(R.id.v_txtHoroscope);
        v_txteduction =(TextView)findViewById(R.id.v_txteduction);
        v_txteductionDet =(TextView)findViewById(R.id.v_txteductionDet);
        v_txtoccuption =(TextView)findViewById(R.id.v_txtoccuption);
        v_txtoccuptionDet =(TextView)findViewById(R.id.v_txtoccuptionDet);
        v_txtEmpIn =(TextView)findViewById(R.id.v_txtEmpIn);
        v_txtanuuicome =(TextView)findViewById(R.id.v_txtanuuicome);
        v_txtbodytype =(TextView)findViewById(R.id.v_txtbodytype);
        v_txtwt =(TextView)findViewById(R.id.v_txtwt);
        v_txtcomplesx =(TextView)findViewById(R.id.v_txtcomplesx);
        v_txtboaadgroup =(TextView)findViewById(R.id.v_txtboaadgroup);
        v_txteatingHab =(TextView)findViewById(R.id.v_txteatingHab);
        v_txtsmoke =(TextView)findViewById(R.id.v_txtsmoke);
        v_txtdrink =(TextView)findViewById(R.id.v_txtdrink);
        v_txthobbies =(TextView)findViewById(R.id.v_txthobbies);
        v_txtInterests =(TextView)findViewById(R.id.v_txtInterests);


        v_aboutF =(TextView)findViewById(R.id.v_aboutF);
        v_NosisterMag =(TextView)findViewById(R.id.v_NosisterMag);
        v_NobrotherMag =(TextView)findViewById(R.id.v_NobrotherMag);
        v_NoYbrother =(TextView)findViewById(R.id.v_NoYbrother);
        v_NoYsister =(TextView)findViewById(R.id.v_NoYsister);
        v_NoelderSis =(TextView)findViewById(R.id.v_NoelderSis);
        v_NoelderBro =(TextView)findViewById(R.id.v_NoelderBro);
        v_motherlivs =(TextView)findViewById(R.id.v_motherlivs);
        v_fatherlivs =(TextView)findViewById(R.id.v_fatherlivs);
        v_motherOcc =(TextView)findViewById(R.id.v_motherOcc);
        v_fatherOcc =(TextView)findViewById(R.id.v_fatherOcc);
        v_ancestral =(TextView)findViewById(R.id.v_ancestral);
        v_familytype =(TextView)findViewById(R.id.v_familytype);
        v_familystatus =(TextView)findViewById(R.id.v_familystatus);
        v_familyvalue =(TextView)findViewById(R.id.v_familyvalue);

        vP_txtages =(TextView)findViewById(R.id.vP_txtages);
        vP_txtmstatus =(TextView)findViewById(R.id.vP_txtmstatus);
        vP_txtheght =(TextView)findViewById(R.id.vP_txtheght);
        vP_txtchild =(TextView)findViewById(R.id.vP_txtchild);
        vP_txtchild1 =(TextView)findViewById(R.id.vP_txtchild1);
        vP_txtsubcaste =(TextView)findViewById(R.id.vP_txtsubcaste);
        vP_txtsubsect =(TextView)findViewById(R.id.vP_txtsubsect);
        vP_txtedus =(TextView)findViewById(R.id.vP_txtedus);
        vP_txtoccus =(TextView)findViewById(R.id.vP_txtoccus);
        vP_txtemp =(TextView)findViewById(R.id.vP_txtemp);
        vP_txtcuntry =(TextView)findViewById(R.id.vP_txtcuntry);
        vP_txtExtion =(TextView)findViewById(R.id.vP_txtExtion);
        img_shotlist =(ImageView)findViewById(R.id.img_shotlist);
        img_ExpressInt =(ImageView)findViewById(R.id.img_ExpressInt);
        img_Sendmeg =(ImageView)findViewById(R.id.img_Sendmeg);
        img_viewcontac =(ImageView)findViewById(R.id.img_viewcontac);
        linearPhotoRequest =(LinearLayout)findViewById(R.id.linearPhotoRequest);
        linsShortlisted =(LinearLayout)findViewById(R.id.linsShortlisted);
        linearviewcont =(LinearLayout)findViewById(R.id.linearviewcont);
        linsExpressInt =(LinearLayout)findViewById(R.id.linsExpressInt);
        linearsendmessges =(LinearLayout)findViewById(R.id.linearsendmessges);
        linsShortlisted1 =(LinearLayout)findViewById(R.id.linsShortlisted1);
        linearviewcont1 =(LinearLayout)findViewById(R.id.linearviewcont1);
        linsExpressInt1 =(LinearLayout)findViewById(R.id.linsExpressInt1);
        linearsendmessges1 =(LinearLayout)findViewById(R.id.linearsendmessges1);
        horo_match =(LinearLayout)findViewById(R.id.horo_match);

        linearFD = (LinearLayout)findViewById(R.id.linearFD);
        linearPP = (LinearLayout)findViewById(R.id.linearPP);
        linearAboutMe = (LinearLayout)findViewById(R.id.linearAboutMe);
        linear2 = (LinearLayout)findViewById(R.id.linear2);
        linearpersonalnotes = (LinearLayout)findViewById(R.id.linearpersonalnotes);
//        Added by RM 21 - nov for view horoscope link ===>
//        view_Horoscope = (TextView) findViewById(R.id.view_Horoscope);
//        End

//        Added By RM 31-july 23 for webviewhoro ===>
        mLLWebViewHoro = (LinearLayout) findViewById(R.id.LLWebViewHoro);
        mv_txtWebViewHoroscope = (TextView) findViewById(R.id.v_txtWebViewHoroscope);
//        mwebViewHoro = (WebView) findViewById(R.id.webViewHoro);
//        mv_txtWebViewHoroscope.setOnClickListener(this);
//        End


        linearPP.setVisibility(linearPP.GONE);
        linearFD.setVisibility(linearFD.GONE);
        linearAboutMe.setVisibility(linearAboutMe.VISIBLE);
        linearPhotoRequest.setVisibility(linearPhotoRequest.GONE);
        linearpersonalnotes.setVisibility(linearpersonalnotes.VISIBLE);
        horo_match.setVisibility(horo_match.VISIBLE);

        new Status().execute();
        uniqID = getIntent().getStringExtra("profileID");
        //Added by VN 20-Jan23 to know previous activity for view profile
        calledFrom = getIntent().getStringExtra("calledFrom");
        Log.e("calledFrom: ", calledFrom);
        uSpage = getIntent().getStringExtra("page");//Added uSpage to return the view profile back to same page no.
        if(uSpage==null || uSpage.isEmpty()){
            uSpage = "1";
        }

//        if(calledFrom.equals(null)&&calledFrom.isEmpty())
//            calledFrom = "V";
        //Ends..
        if(uniqID != null && !uniqID.isEmpty()){
            new Profile_View().execute();
        }
//            Added by VN 22-june for new feature checked not interested
//        commented By VN 17July23 for changing Remove Button “Mark as Not Interested”
//        chkNotInterested = (TextView) findViewById(R.id.chkNotInterested);
//        linsInterested1 = (LinearLayout)findViewById(R.id.linsInterested1);
//        linsInterested = (LinearLayout)findViewById(R.id.linsInterested);
//        ends..
         new CreateViewCont  ().execute();
//         ends..
        //Added By VN 7Feb23 to block profile
        mlinearblockprofile = (LinearLayout)findViewById(R.id.linearblockprofile);
        mTVBlockProfile = (TextView)findViewById(R.id.TVBlockProfile);
        //Ends..

            horo_match.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {

                    try{
                        if (matchastro != null && !matchastro.isEmpty())
                        {
                            Intent intView = new Intent(getApplicationContext(), Astro.class);
                            intView.putExtra("RecId",uniqID.toString());
                            startActivity(intView);
                        }
                       else{
                            Intent intView = new Intent(getApplicationContext(), MainPaymentsActivity1.class);
                            startActivity(intView);
                        }
                    }catch (Exception e){
                        e.printStackTrace();
                    }
                }
            });

        linearpersonalnotes.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                final BottomSheetDialog dialog = new BottomSheetDialog(ViewProfile.this);
                dialog.setContentView(R.layout.bottomdialogboxphotoprivace2);
                dialog.setCancelable(true);
                final EditText txtnotes =(EditText)dialog.findViewById(R.id.txtnotes);
                TextView txtclose =(TextView)dialog.findViewById(R.id.txtclose);
                txtnotes.setText(txtnotes1);
//                linearpersonalnotes.setBackgroundColor(ContextCompat.getColor(getApplicationContext(), R.color.iconbackground));
                LinearLayout crdSubmit =(LinearLayout)dialog.findViewById(R.id.linearsavenotes);
                LinearLayout crdSubmit1 =(LinearLayout)dialog.findViewById(R.id.lineardeletenotes);
                crdSubmit.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public void onClick(View view) {
                        txtnotes1 = txtnotes.getText().toString().trim();

                        if(txtnotes1 != null && !txtnotes1.isEmpty()){
                            new Noteadd().execute();
                            dialog.dismiss();
                        }else{

                            dialog.dismiss();
                        }

                    }
                });
                crdSubmit1.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public void onClick(View view) {
                        txtnotes1 ="";
                        txtnotes.setText(txtnotes1);
                        new Noteadd().execute();
                        dialog.dismiss();
//                        txtnotes1 = txtnotes.getText().toString().trim();
//                        if(txtnotes1 != null && !txtnotes1.isEmpty()){
//                            new Noteadd().execute();
//                            dialog.dismiss();
//                        }else{
//
//                            dialog.dismiss();
//                        }

                    }
                });



                txtclose.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public void onClick(View view) {
                        dialog.dismiss();
                    }
                });
                dialog.show();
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


        linsShortlisted.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                try{
                    if(uniqID != null && !uniqID.isEmpty()){
                        new CreateUpdatDetails().execute();
                    }else{

                    }
                }catch(Exception e){
                    e.printStackTrace();
                }
            }
        });



        linsExpressInt.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                try{
                    Intent intView = new Intent(getApplicationContext(), ExpressInterestActivity.class);
                    intView.putExtra("RecId",uniqID.toString());
                    intView.putExtra("calledFrom",calledFrom);//Added by VN 20-Jan23 to know previous activity for view profile
                    startActivity(intView);
                }catch(Exception e){
                    e.printStackTrace();
                }
            }
        });

        linearsendmessges.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                try{
                    if(membertypeuser != null && !membertypeuser.isEmpty()) {
                        if (membertypeuser.equals("free") || membertypeuser.equals("Free")) {
                            final BottomSheetDialog dialog = new BottomSheetDialog(ViewProfile.this);
                            dialog.setContentView(R.layout.bottomdialogbox);
                            dialog.setCancelable(true);
                            TextView txt_messges = (TextView) dialog.findViewById(R.id.txt_messges);
                            txt_messges.setText("To Send Message please get your membership.");
                            CardView crdSubmit = (CardView) dialog.findViewById(R.id.declineButton);
                            crdSubmit.setOnClickListener(new View.OnClickListener() {
                                @Override
                                public void onClick(View view) {
                                    dialog.dismiss();
                                }
                            });
                            dialog.show();
                        } else {
                            final Dialog dialog = new Dialog(ViewProfile.this, R.style.theme_dialog);
                            dialog.requestWindowFeature(Window.FEATURE_NO_TITLE);
                            dialog.setCancelable(false);
                            dialog.setContentView(R.layout.dialogboxsendmessges);
                            EditText txtnameview = (EditText) dialog.findViewById(R.id.txtnameview);
                            EditText txtusernameview = (EditText) dialog.findViewById(R.id.txtusernameview);
                            final EditText txtsubject = (EditText) dialog.findViewById(R.id.txtsubject);
                            final EditText txtMessage = (EditText) dialog.findViewById(R.id.txtMessage);
                            TextView txtsendbtn =(TextView)dialog.findViewById(R.id.txtsendbtn);
                            TextView txtbtncancle =(TextView)dialog.findViewById(R.id.txtbtncancle);
                            ImageView crdSubmit = (ImageView) dialog.findViewById(R.id.declineButton);
                            txtnameview.setText(uniqID);
                            txtusernameview.setText(uniqIDuser);
                            txtsendbtn.setOnClickListener(new View.OnClickListener() {
                                @Override
                                public void onClick(View view) {
                                    sendsubject = txtsubject.getText().toString().trim();
                                    sendmsga = txtMessage.getText().toString().trim();
                                    if(sendsubject != null && !sendsubject.isEmpty()){
                                        if(sendmsga != null && !sendmsga.isEmpty()){
                                            new CreateViewSends().execute();
                                            dialog.dismiss();
                                        }else{
                                            final BottomSheetDialog dialog3 = new BottomSheetDialog(ViewProfile.this);
                                            dialog3.setContentView(R.layout.bottomdialogbox);
                                            dialog3.setCancelable(true);
                                            TextView txt_messges = (TextView) dialog3.findViewById(R.id.txt_messges);
                                            txt_messges.setText("Please enter your message in the message field.");
                                            CardView crdSubmit = (CardView) dialog3.findViewById(R.id.declineButton);
                                            crdSubmit.setOnClickListener(new View.OnClickListener() {
                                                @Override
                                                public void onClick(View view) {
                                                    dialog3.dismiss();
                                                    txtMessage.requestFocus();
                                                    InputMethodManager imm = (InputMethodManager) getSystemService(Context.INPUT_METHOD_SERVICE);
                                                    imm.showSoftInput(txtMessage, InputMethodManager.SHOW_IMPLICIT);
                                                }
                                            });
                                            dialog3.show();
                                        }
                                    }else{
                                        final BottomSheetDialog dialog2 = new BottomSheetDialog(ViewProfile.this);
                                        dialog2.setContentView(R.layout.bottomdialogbox);
                                        dialog2.setCancelable(true);
                                        TextView txt_messges = (TextView) dialog2.findViewById(R.id.txt_messges);
                                        txt_messges.setText("Enter the subject of your message in the Subject field.");
                                        CardView crdSubmit = (CardView) dialog2.findViewById(R.id.declineButton);
                                        crdSubmit.setOnClickListener(new View.OnClickListener() {
                                            @Override
                                            public void onClick(View view) {
                                                dialog2.dismiss();
                                                txtsubject.requestFocus();
                                                InputMethodManager imm = (InputMethodManager) getSystemService(Context.INPUT_METHOD_SERVICE);
                                                imm.showSoftInput(txtsubject, InputMethodManager.SHOW_IMPLICIT);
                                            }
                                        });
                                        dialog2.show();
                                    }
                                }
                            });
                            crdSubmit.setOnClickListener(new View.OnClickListener() {
                                @Override
                                public void onClick(View view) {
                                    dialog.dismiss();
                                }
                            });
                            txtbtncancle.setOnClickListener(new View.OnClickListener() {
                                @Override
                                public void onClick(View view) {
                                    dialog.dismiss();
                                }
                            });
                            Window window = dialog.getWindow();
                            window.setLayout(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT);
                            dialog.show();
                        }
                    }else{
                        final BottomSheetDialog dialog = new BottomSheetDialog(ViewProfile.this);
                        dialog.setContentView(R.layout.bottomdialogbox);
                        dialog.setCancelable(true);
                        TextView txt_messges = (TextView) dialog.findViewById(R.id.txt_messges);
                        txt_messges.setText("You have already sent message to this member");
                        CardView crdSubmit = (CardView) dialog.findViewById(R.id.declineButton);
                        crdSubmit.setOnClickListener(new View.OnClickListener() {
                            @Override
                            public void onClick(View view) {
                                dialog.dismiss();
                            }
                        });
                        dialog.show();
                    }

                }catch (Exception e){
                    e.printStackTrace();
                }
            }
        });

        linearviewcont.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                try{
                    if(uniqID != null && !uniqID.isEmpty()){
//                        new CreateViewCont().execute();
                        Intent intView = new Intent(getApplicationContext(), ViewContSHow.class);
                        intView.putExtra("calledFrom",calledFrom);//Added by VN 20-Jan23 to know previous activity for view profile
                        intView.putExtra("pid",uniqID);
                        startActivity(intView);
                    }else{

                    }
                }catch(Exception e){
                    e.printStackTrace();
                }

            }
        });
        linearPhotoRequest.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                final BottomSheetDialog dialog = new BottomSheetDialog(ViewProfile.this);
                dialog.setContentView(R.layout.bottomdialogboxphotoprivace1);
                dialog.setCancelable(true);
                TextView txtpassword =(TextView)dialog.findViewById(R.id.txtpassword);
                TextView txtclose =(TextView)dialog.findViewById(R.id.txtclose);
                String mat = "Are You Sure You want send Request to <b><font color=#E20101>"+uniqID+"</font></b> for View Photo. " ;
                txtpassword.setText(Html.fromHtml(mat));
                LinearLayout crdSubmit =(LinearLayout)dialog.findViewById(R.id.lineardeclineButton);
                crdSubmit.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public void onClick(View view) {
                            new Viewmessagedecline().execute();
                            dialog.dismiss();
                     }
                });
                txtclose.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public void onClick(View view) {
                        dialog.dismiss();
                    }
                });
                dialog.show();
            }
        });

        imageProfile.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                try{
                    if(photo_protect != null && !photo_protect.isEmpty()){
                        if(calledFrom.equalsIgnoreCase("IRA") || calledFrom.equalsIgnoreCase("IRP")
                                ||calledFrom.equalsIgnoreCase("IRV")||calledFrom.equalsIgnoreCase("IRD")
                                ||calledFrom.equalsIgnoreCase("MRP") || calledFrom.equalsIgnoreCase("MRV")
                                ||calledFrom.equalsIgnoreCase("MRR")||calledFrom.equalsIgnoreCase("MRD")
                                ||calledFrom.equalsIgnoreCase("ISA")||calledFrom.equalsIgnoreCase("MSA")) {
                            {
                                linearPhotoRequest.setVisibility(linearPhotoRequest.GONE);
                                if (photo != null && !photo.isEmpty()) {
                                    final Dialog dialog = new Dialog(ViewProfile.this, R.style.theme_dialog);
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
                                        Picasso.with(ViewProfile.this).load("https://www.anuragamatrimony.com/" + photo).into(imge1);

                                    } else {
                                        imge1.setVisibility(imge1.GONE);
                                    }
                                    if (photo1 != null && !photo1.isEmpty()) {
                                        imge2.setVisibility(imge2.VISIBLE);
                                        Picasso.with(ViewProfile.this).load("https://www.anuragamatrimony.com/" + photo1).into(imge2);
                                    } else {
                                        imge2.setVisibility(imge2.GONE);
                                    }
                                    if (photo2 != null && !photo2.isEmpty()) {
                                        imge3.setVisibility(imge3.VISIBLE);
                                        Picasso.with(ViewProfile.this).load("https://www.anuragamatrimony.com/" + photo2).into(imge3);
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
                                }else {
//                        Intent intent = new Intent(getApplicationContext(),PhotoUploadActivity.class);
//                        startActivity(intent);
                                }
                            }
                        }
                        else{ linearPhotoRequest.setVisibility(linearPhotoRequest.VISIBLE);
                            if (sex.equals("Male")) {
                                imageProfile.setImageResource(R.mipmap.boyimagep);
                                imageToolBar.setImageResource(R.mipmap.boyimagep);
                            } else {
                                imageProfile.setImageResource(R.mipmap.girlimagep);
                                imageToolBar.setImageResource(R.mipmap.girlimagep);
                            }

                            final Dialog dialog = new Dialog(ViewProfile.this, R.style.theme_dialog);
                            dialog.requestWindowFeature(Window.FEATURE_NO_TITLE);
                            dialog.setCancelable(false);
                            dialog.setContentView(R.layout.dialogboxviewphotopass);
                            ImageView crdSubmit = (ImageView) dialog.findViewById(R.id.declineButton);
                            final EditText txtpasswordenter = (EditText) dialog.findViewById(R.id.txtpasswordenter);
                            TextView txtotp = (TextView) dialog.findViewById(R.id.txtotp);

                            txtotp.setOnClickListener(new View.OnClickListener() {
                                @Override
                                public void onClick(View v) {
                                    passw_photo = txtpasswordenter.getText().toString().trim();
                                    if (passw_photo != null) {
                                        new ViewmessagePhotoview().execute();
                                        dialog.dismiss();
                                    } else {

                                    }
                                }
                            });

                            crdSubmit.setOnClickListener(new View.OnClickListener() {
                                @Override
                                public void onClick(View view) {
                                    dialog.dismiss();
                                }
                            });
                            Window window = dialog.getWindow();
                            window.setLayout(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT);
                            dialog.show();
                        }

                    }else{
                        linearPhotoRequest.setVisibility(linearPhotoRequest.GONE);
                        if (photo != null && !photo.isEmpty()) {
                            final Dialog dialog = new Dialog(ViewProfile.this, R.style.theme_dialog);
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
                                Picasso.with(ViewProfile.this).load("https://www.anuragamatrimony.com/" + photo).into(imge1);

                            } else {
                                imge1.setVisibility(imge1.GONE);
                            }
                            if (photo1 != null && !photo1.isEmpty()) {
                                imge2.setVisibility(imge2.VISIBLE);
                                Picasso.with(ViewProfile.this).load("https://www.anuragamatrimony.com/" + photo1).into(imge2);
                            } else {
                                imge2.setVisibility(imge2.GONE);
                            }
                            if (photo2 != null && !photo2.isEmpty()) {
                                imge3.setVisibility(imge3.VISIBLE);
                                Picasso.with(ViewProfile.this).load("https://www.anuragamatrimony.com/" + photo2).into(imge3);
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
                        }else {
//                        Intent intent = new Intent(getApplicationContext(),PhotoUploadActivity.class);
//                        startActivity(intent);
                        }
                    }

                }catch(Exception e){
                    e.printStackTrace();
                }
            }
        });


    }
    private class Noteadd extends AsyncTask<Void, Void, Void> {
        @Override
        protected void onPreExecute() {
            super.onPreExecute();
            showProgressDialog();
        }
        @Override
        protected Void doInBackground(Void... voids) {
            try{

                HttpHandler sh = new HttpHandler();
                pref = ViewProfile.this.getSharedPreferences("LoginDetails", Context.MODE_PRIVATE);
                editor = pref.edit();
                String uniquserID = pref.getString("uniq_ID", null);
                String url_01 = "https://www.anuragamatrimony.com/json/pages/addnote.php?uniqID="+uniquserID+"&receiverID="+uniqID+"&remark="+txtnotes1;
                String  jsonStr = sh.makeServiceCall(url_01);
                Log.d("Create Response", jsonStr.toString());
                JSONObject jsonObj = new JSONObject(jsonStr);
                if (jsonObj != null) {
                    messageviewa = "";
                    if (jsonObj.has("message")) {
                        if (!jsonObj.isNull("message")) {
                            messageviewa = jsonObj.getString("message");
                        }else{
                            messageviewa="";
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
            if (ViewProfile.this.isDestroyed()) {
                return;
            }
            dismissProgressDialog();
            try {
                if (messageviewa != null && !messageviewa.isEmpty()) {
                    final BottomSheetDialog dialog = new BottomSheetDialog(ViewProfile.this);
                    dialog.setContentView(R.layout.bottomdialogbox);
                    dialog.setCancelable(true);
                    TextView txt_messges = (TextView) dialog.findViewById(R.id.txt_messges);
                    txt_messges.setText(messageviewa);
                    CardView crdSubmit = (CardView) dialog.findViewById(R.id.declineButton);
                    crdSubmit.setOnClickListener(new View.OnClickListener() {
                        @Override
                        public void onClick(View view) {
                            dialog.dismiss();
                        }
                    });
                    dialog.show();
                } else {
                }
            }catch (Exception e){
                e.printStackTrace();
            }

        }
    }



    private class Status extends AsyncTask<Void, Void, Void> {
        @Override
        protected void onPreExecute() {
            super.onPreExecute();
            showProgressDialog();
        }
        @Override
        protected Void doInBackground(Void... voids) {
            try{

                HttpHandler sh = new HttpHandler();
                pref = ViewProfile.this.getSharedPreferences("LoginDetails", Context.MODE_PRIVATE);
                editor = pref.edit();
                String uniquserID = pref.getString("uniq_ID", null);
                String url_01 = "https://www.anuragamatrimony.com/json/pages/profile.php?uniqID="+uniquserID;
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
 else {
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
            if (ViewProfile.this.isDestroyed()) {
                return;
            }
            dismissProgressDialog();
            try {
                if (matchastro != null && !matchastro.isEmpty()) {
                    horo_match.setVisibility(View.VISIBLE);
                } else {
//                    horo_match.setVisibility(View.GONE);

                }
            }catch (Exception e){
                e.printStackTrace();
            }

        }
    }


    private class Viewmessagedecline extends AsyncTask<Void, Void, Void> {
        @Override
        protected void onPreExecute() {
            super.onPreExecute();
            showProgressDialog();
        }
        @Override
        protected Void doInBackground(Void... voids) {
            try{

                HttpHandler sh = new HttpHandler();
                pref = ViewProfile.this.getSharedPreferences("LoginDetails", Context.MODE_PRIVATE);
                editor = pref.edit();
                String uniquserID = pref.getString("uniq_ID", null);
                String url_01 = "https://www.anuragamatrimony.com/json/pages/photounprotecrequest.php?uniqID="+uniquserID+"&RecId="+uniqID;
                String  jsonStr = sh.makeServiceCall(url_01);
                Log.d("Create Response", jsonStr.toString());
                JSONObject jsonObj = new JSONObject(jsonStr);
                if (jsonObj != null) {
                    if (jsonObj.has("message")) {
                        if (!jsonObj.isNull("message")) {
                            messageviewa = jsonObj.getString("message");
                        }else{
                            messageviewa="";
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
            if (ViewProfile.this.isDestroyed()) {
                return;
            }
            dismissProgressDialog();
            try {
                if (messageviewa != null && !messageviewa.isEmpty()) {
                    final BottomSheetDialog dialog = new BottomSheetDialog(ViewProfile.this);
                    dialog.setContentView(R.layout.bottomdialogbox);
                    dialog.setCancelable(true);
                    TextView txt_messges = (TextView) dialog.findViewById(R.id.txt_messges);
                    txt_messges.setText(messageviewa);
                    CardView crdSubmit = (CardView) dialog.findViewById(R.id.declineButton);
                    crdSubmit.setOnClickListener(new View.OnClickListener() {
                        @Override
                        public void onClick(View view) {
                            dialog.dismiss();
                        }
                    });
                    dialog.show();
                } else {
                }
            }catch (Exception e){
                e.printStackTrace();
            }

        }
    }

    @Override
    public void onBackPressed() {
        //Added by VN 20-Jan23 to call previous activity from view profile
        switch (calledFrom){

            case "SP":
                Intent intents = new Intent(getApplicationContext(), ShortlistedProfilesActivity.class);
                intents.putExtra("page",uSpage);//Added uSpage to return the view profile back to same page no.
                startActivity(intents);
                finish();
                break;
            case "PSA":
                Intent intent1 = new Intent(getApplicationContext(), ProfileSuggestedActivity.class);
                startActivity(intent1);
                finish();
                break;
            case "MP":
                Intent intent2 = new Intent(getApplicationContext(), MatchingProfileActivity.class);
                intent2.putExtra("page",uSpage);//Added uSpage to return the view profile back to same page no.
                startActivity(intent2);
                finish();
                break;
            case "SS":
                Intent intent3 = new Intent(getApplicationContext(), SaveSearchActivity.class);
                intent3.putExtra("page",uSpage);//Added uSpage to return the view profile back to same page no.
                startActivity(intent3);
                finish();
                break;
            case "S":
                Intent inst = new Intent(getApplicationContext(), SearchResultActivity.class);
                inst.putExtra("uSsex", Constantss.uSsex);
                inst.putExtra("uSmstatus",Constantss.uSmstatus);
                inst.putExtra("uSchild",Constantss.uSchild);
                inst.putExtra("uSagefrom",Constantss.uSagefrom);
                inst.putExtra("uSageto",Constantss.uSageto);
                inst.putExtra("uSheightfr",Constantss.uSheightfr);
                inst.putExtra("uSheightto",Constantss.uSheightto);
                inst.putExtra("uSspecialcase",Constantss.uSspecialcase);
                inst.putExtra("uSreligion",Constantss.uSreligion);
                inst.putExtra("uScaste",Constantss.uScaste);
                inst.putExtra("uSqualification",Constantss.uSqualification);
                inst.putExtra("uSoccupation",Constantss.uSoccupation);
                inst.putExtra("uSCountry",Constantss.uSCountry);
                inst.putExtra("uSstar",Constantss.uSstar);
                inst.putExtra("uSemployedin",Constantss.uSemployedin);
                inst.putExtra("uSgotra",Constantss.uSgotra);
                inst.putExtra("uSphoto",Constantss.uSphoto);
                inst.putExtra("uSparameater",Constantss.uSparameater);
                inst.putExtra("uSkeyword",Constantss.uSkeyword);
                inst.putExtra("page",uSpage);//Added uSpage to return the view profile back to same page no.
                startActivity(inst);
                finish();
                break;
            case "SID":
                Intent intent5 = new Intent(getApplicationContext(), SearchByIDActivity.class);
                startActivity(intent5);
                finish();
                break;
            case "IRP":
                ViewPagerAdapter adapter = new ViewPagerAdapter(getSupportFragmentManager());
                adapter.addFrag(new IntRecePendingFragment(), "Pending");
                finish();
                break;

            case "IRV":
                ViewPagerAdapter adapter1 = new ViewPagerAdapter(getSupportFragmentManager());
                adapter1.addFrag(new IntReceViewedFragment(), "Viewed");
                finish();
                break;
            case "IRA":
                ViewPagerAdapter adapter2 = new ViewPagerAdapter(getSupportFragmentManager());
                adapter2.addFrag(new IntReceAcceptedFragment(), "Accepted");
                finish();
                break;
            case "IRD":
                ViewPagerAdapter adapter3 = new ViewPagerAdapter(getSupportFragmentManager());
                adapter3.addFrag(new IntReceDeclinedFragment(), "Declined");
                finish();
                break;
            case "ISP":
                ViewPagerAdapter adapter4 = new ViewPagerAdapter(getSupportFragmentManager());
                adapter4.addFrag(new IntSendPendingFragment(), "Pending");
                finish();
                break;
            case "ISV":
                ViewPagerAdapter adapter5 = new ViewPagerAdapter(getSupportFragmentManager());
                adapter5.addFrag(new IntSendViewedFragment(), "Viewed");
                finish();
                break;
            case "ISA":
                ViewPagerAdapter adapter6 = new ViewPagerAdapter(getSupportFragmentManager());
                adapter6.addFrag(new IntSendAcceptedFragment(), "Accepted");
                finish();
                break;
            case "ISD":
                ViewPagerAdapter adapter7 = new ViewPagerAdapter(getSupportFragmentManager());
                adapter7.addFrag(new IntSendDeclinedFragment(), "Declined");
                finish();
                break;
            case "MRP":
                ViewPagerAdapter adapter8 = new ViewPagerAdapter(getSupportFragmentManager());
                adapter8.addFrag(new MessgesRecviedPendingFragment(), "Pending");
                finish();
                break;

            case "MRV":
                ViewPagerAdapter adapter9 = new ViewPagerAdapter(getSupportFragmentManager());
                adapter9.addFrag(new MessgesViewsPendingFragment(), "Viewed");
                finish();
                break;
            case "MRR":
                ViewPagerAdapter adapter10 = new ViewPagerAdapter(getSupportFragmentManager());
                adapter10.addFrag(new MessgesRepliedPendingFragment(), "Accepted");
                finish();
                break;
            case "MRD":
                ViewPagerAdapter adapter11 = new ViewPagerAdapter(getSupportFragmentManager());
                adapter11.addFrag(new MessgesDeclinedPendingFragment(), "Declined");
                finish();
                break;
            case "MSP":
                ViewPagerAdapter adapter12 = new ViewPagerAdapter(getSupportFragmentManager());
                adapter12.addFrag(new MessgesSendPendingFragment(), "Pending");
                finish();
                break;
            case "MSV":
                ViewPagerAdapter adapter13 = new ViewPagerAdapter(getSupportFragmentManager());
                adapter13.addFrag(new MessgesSendViewsFragment(), "Viewed");
                finish();
                break;
            case "MSA":
                ViewPagerAdapter adapter14 = new ViewPagerAdapter(getSupportFragmentManager());
                adapter14.addFrag(new MessgesReplieViewsFragment(), "Accepted");
                finish();
                break;
            case "MSD":
                ViewPagerAdapter adapter15 = new ViewPagerAdapter(getSupportFragmentManager());
                adapter15.addFrag(new MessgesDeclinedViewsFragment(), "Declined");
                finish();
                break;
            case "VCR":
                adapter16 = new ViewPagerAdapter(getSupportFragmentManager());
                adapter16.addFrag(new MessgesDeclinedViewsFragment(), "Declined");
                finish();
                break;
            case "PRM":
                adapter16 = new ViewPagerAdapter(getSupportFragmentManager());
                adapter16.addFrag(new MessgesDeclinedViewsFragment(), "Declined");
                finish();
                break;
            case "PRM1":
                adapter16 = new ViewPagerAdapter(getSupportFragmentManager());
                adapter16.addFrag(new MessgesDeclinedViewsFragment(), "Declined");
                finish();
                break;
            case "PRM2":
                adapter16 = new ViewPagerAdapter(getSupportFragmentManager());
                adapter16.addFrag(new MessgesDeclinedViewsFragment(), "Declined");
                finish();
                break;
            case "PRM3":
                adapter16 = new ViewPagerAdapter(getSupportFragmentManager());
                adapter16.addFrag(new MessgesDeclinedViewsFragment(), "Declined");
                finish();
                break;
            case "VCR1":
                adapter16 = new ViewPagerAdapter(getSupportFragmentManager());
                adapter16.addFrag(new MessgesDeclinedViewsFragment(), "Declined");
                finish();
                break;
        }

        //end..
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
                if(membertypeuser.equals("Free") || membertypeuser.equals("free")){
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

    @Override
    public void onOffsetChanged(AppBarLayout appBarLayout, int offset) {
        int maxScroll = appBarLayout.getTotalScrollRange();
        float percentage = (float) Math.abs(offset) / (float) maxScroll;
        handleAlphaOnTitle(percentage);
        handleToolbarTitleVisibility(percentage);
    }

    private void handleToolbarTitleVisibility(float percentage) {
        if (percentage >= PERCENTAGE_TO_SHOW_TITLE_AT_TOOLBAR) {
            if (!mIsTheTitleVisible) {
                mToolbar.setVisibility(mToolbar.VISIBLE);
                startAlphaAnimation(textToolBarUserName, ALPHA_ANIMATIONS_DURATION, View.VISIBLE);
                startAlphaAnimation(imageToolBar, ALPHA_ANIMATIONS_DURATION, View.VISIBLE);
                mIsTheTitleVisible = true;
            }
        } else {
            if (mIsTheTitleVisible) {
                startAlphaAnimation(textToolBarUserName, ALPHA_ANIMATIONS_DURATION, View.INVISIBLE);
                startAlphaAnimation(imageToolBar, ALPHA_ANIMATIONS_DURATION, View.INVISIBLE);
                mIsTheTitleVisible = false;
                mToolbar.setVisibility(mToolbar.VISIBLE);
            }
        }
    }

    private void handleAlphaOnTitle(float percentage) {
        if (percentage >= PERCENTAGE_TO_HIDE_TITLE_DETAILS) {
            if (mIsTheTitleContainerVisible) {
                startAlphaAnimation(mTitleContainer, ALPHA_ANIMATIONS_DURATION, View.INVISIBLE);
                mIsTheTitleContainerVisible = false;
                mToolbar.setVisibility(mToolbar.VISIBLE);
            }
        } else {
            if (!mIsTheTitleContainerVisible) {
                startAlphaAnimation(mTitleContainer, ALPHA_ANIMATIONS_DURATION, View.VISIBLE);
                mIsTheTitleContainerVisible = true;
                mToolbar.setVisibility(mToolbar.GONE);
            }
        }
    }

    public static void startAlphaAnimation(View v, long duration, int visibility) {
        AlphaAnimation alphaAnimation = (visibility == View.VISIBLE)
                ? new AlphaAnimation(0f, 1f)
                : new AlphaAnimation(1f, 0f);
        alphaAnimation.setDuration(duration);
        alphaAnimation.setFillAfter(true);
        v.startAnimation(alphaAnimation);
    }

    private BottomNavigationView.OnNavigationItemSelectedListener mOnNavigationItemSelectedListener
            = new BottomNavigationView.OnNavigationItemSelectedListener() {
        @Override
        public boolean onNavigationItemSelected(@NonNull MenuItem item) {
            switch (item.getItemId()) {
                case R.id.navigation_shop:
                    linearAboutMe.setVisibility(linearAboutMe.VISIBLE);
                    linearFD.setVisibility(linearFD.GONE);
                    linearPP.setVisibility(linearPP.GONE);
                    return true;
                case R.id.navigation_gifts:
                    linearFD.setVisibility(linearFD.VISIBLE);
                    linearPP.setVisibility(linearPP.GONE);
                    linearAboutMe.setVisibility(linearAboutMe.GONE);
                    new Profile_ViewFamily().execute();
                    return true;
                case R.id.navigation_cart:
                    linearFD.setVisibility(linearFD.GONE);
                    linearPP.setVisibility(linearPP.VISIBLE);
                    linearAboutMe.setVisibility(linearAboutMe.GONE);
                    return true;
                case R.id.navigation_viewContact:
                    try{
                        if(uniqID != null && !uniqID.isEmpty()){
                            Intent intView = new Intent(getApplicationContext(), ViewContSHow.class);
                            startActivity(intView);
                        }else{

                        }
                    }catch(Exception e){
                        e.printStackTrace();
                    }

                    return true;
                case R.id.navigation_shotProfile:
                    try{
                        if(uniqID != null && !uniqID.isEmpty()){
                            new CreateUpdatDetails().execute();
                        }else{

                        }
                    }catch(Exception e){
                        e.printStackTrace();
                    }
                    return true;
                case R.id.navigation_ExpressInt:
                    try{
                        Intent intView = new Intent(getApplicationContext(), ExpressInterestActivity.class);
                        intView.putExtra("RecId",uniqID.toString());
                        startActivity(intView);
                    }catch(Exception e){
                        e.printStackTrace();
                    }
                    return true;
                case R.id.navigation_SendMessage:
                   try{
                       if(membertypeuser != null && !membertypeuser.isEmpty()) {
                           if (membertypeuser.equals("free") || membertypeuser.equals("Free")) {
                               final BottomSheetDialog dialog = new BottomSheetDialog(ViewProfile.this);
                               dialog.setContentView(R.layout.bottomdialogbox);
                               dialog.setCancelable(true);
                               TextView txt_messges = (TextView) dialog.findViewById(R.id.txt_messges);
                               txt_messges.setText("To Send Message please get your membership.");
                               CardView crdSubmit = (CardView) dialog.findViewById(R.id.declineButton);
                               crdSubmit.setOnClickListener(new View.OnClickListener() {
                                   @Override
                                   public void onClick(View view) {
                                       dialog.dismiss();
                                   }
                               });
                               dialog.show();
                           } else {
                               final Dialog dialog = new Dialog(ViewProfile.this, R.style.theme_dialog);
                               dialog.requestWindowFeature(Window.FEATURE_NO_TITLE);
                               dialog.setCancelable(false);
                               dialog.setContentView(R.layout.dialogboxsendmessges);
                               EditText txtnameview = (EditText) dialog.findViewById(R.id.txtnameview);
                               EditText txtusernameview = (EditText) dialog.findViewById(R.id.txtusernameview);
                               final EditText txtsubject = (EditText) dialog.findViewById(R.id.txtsubject);
                               final EditText txtMessage = (EditText) dialog.findViewById(R.id.txtMessage);
                               TextView txtsendbtn =(TextView)dialog.findViewById(R.id.txtsendbtn);
                               TextView txtbtncancle =(TextView)dialog.findViewById(R.id.txtbtncancle);
                               ImageView crdSubmit = (ImageView) dialog.findViewById(R.id.declineButton);
                               txtnameview.setText(uniqID + " (" + name + ")");
                               txtusernameview.setText(uniqIDuser + " (" + nameuser + ")");
                               txtsendbtn.setOnClickListener(new View.OnClickListener() {
                                   @Override
                                   public void onClick(View view) {
                                       sendsubject = txtsubject.getText().toString().trim();
                                       sendmsga = txtMessage.getText().toString().trim();
                                       if(sendsubject != null && !sendsubject.isEmpty()){
                                           if(sendmsga != null && !sendmsga.isEmpty()){
                                               new CreateViewSends().execute();
                                               dialog.dismiss();
                                           }else{
                                               final BottomSheetDialog dialog3 = new BottomSheetDialog(ViewProfile.this);
                                               dialog3.setContentView(R.layout.bottomdialogbox);
                                               dialog3.setCancelable(true);
                                               TextView txt_messges = (TextView) dialog3.findViewById(R.id.txt_messges);
                                               txt_messges.setText("Please enter your message in the message field.");
                                               CardView crdSubmit = (CardView) dialog3.findViewById(R.id.declineButton);
                                               crdSubmit.setOnClickListener(new View.OnClickListener() {
                                                   @Override
                                                   public void onClick(View view) {
                                                       dialog3.dismiss();
                                                       txtMessage.requestFocus();
                                                       InputMethodManager imm = (InputMethodManager) getSystemService(Context.INPUT_METHOD_SERVICE);
                                                       imm.showSoftInput(txtMessage, InputMethodManager.SHOW_IMPLICIT);
                                                   }
                                               });
                                               dialog3.show();
                                           }
                                       }else{
                                           final BottomSheetDialog dialog2 = new BottomSheetDialog(ViewProfile.this);
                                           dialog2.setContentView(R.layout.bottomdialogbox);
                                           dialog2.setCancelable(true);
                                           TextView txt_messges = (TextView) dialog2.findViewById(R.id.txt_messges);
                                           txt_messges.setText("Enter the subject of your message in the Subject field.");
                                           CardView crdSubmit = (CardView) dialog2.findViewById(R.id.declineButton);
                                           crdSubmit.setOnClickListener(new View.OnClickListener() {
                                               @Override
                                               public void onClick(View view) {
                                                   dialog2.dismiss();
                                                   txtsubject.requestFocus();
                                                   InputMethodManager imm = (InputMethodManager) getSystemService(Context.INPUT_METHOD_SERVICE);
                                                   imm.showSoftInput(txtsubject, InputMethodManager.SHOW_IMPLICIT);
                                               }
                                           });
                                           dialog2.show();
                                       }
                                   }
                               });
                               crdSubmit.setOnClickListener(new View.OnClickListener() {
                                   @Override
                                   public void onClick(View view) {
                                       dialog.dismiss();
                                   }
                               });
                               txtbtncancle.setOnClickListener(new View.OnClickListener() {
                                   @Override
                                   public void onClick(View view) {
                                       dialog.dismiss();
                                   }
                               });
                               Window window = dialog.getWindow();
                               window.setLayout(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT);
                               dialog.show();
                           }
                       }else{
                           final BottomSheetDialog dialog = new BottomSheetDialog(ViewProfile.this);
                           dialog.setContentView(R.layout.bottomdialogbox);
                           dialog.setCancelable(true);
                           TextView txt_messges = (TextView) dialog.findViewById(R.id.txt_messges);
                           txt_messges.setText("To Send Message please get your membership.");
                           CardView crdSubmit = (CardView) dialog.findViewById(R.id.declineButton);
                           crdSubmit.setOnClickListener(new View.OnClickListener() {
                               @Override
                               public void onClick(View view) {
                                   dialog.dismiss();
                               }
                           });
                           dialog.show();
                       }
                   }catch (Exception e){
                       e.printStackTrace();
                   }
                    return true;
                case R.id.navigation_forward:
                    try{
                        Intent intView = new Intent(getApplicationContext(), ForwardProfiles.class);
                        intView.putExtra("RecId",uniqID.toString());
                        startActivity(intView);
                    }catch(Exception e){
                        e.printStackTrace();
                    }
                    return true;
            }
            return false;
        }
    };




    private class   Profile_View extends AsyncTask<Void, Void, Void> {
        @Override
        protected void onPreExecute() {
            super.onPreExecute();
            showProgressDialog();
        }
        @Override
        protected Void doInBackground(Void... voids) {
            try{
                HttpHandler sh = new HttpHandler();
//                uniqID ="AGM269369";
                uniqID = URLEncoder.encode(uniqID, "utf-8");
                    String url_01 ="https://www.anuragamatrimony.com/json/pages/profile.php?uniqID="+uniqID;
                String  jsonStr = sh.makeServiceCall(url_01);
                Log.d("Create Response", jsonStr.toString());
                JSONObject jsonObj = new JSONObject(jsonStr);
                if (jsonObj != null) {
                    JSONArray view_Profile = jsonObj.getJSONArray("Details");
                    Log.e("profile details: ", String.valueOf(view_Profile));
                    for (int i = 0; i < view_Profile.length(); i++) {
                        JSONObject data = view_Profile.getJSONObject(i);
                        Log.e("data: ", String.valueOf(data));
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
                                Log.e("horo_f3",f3);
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

                        if (data.has("photo_protect")) {
                            if (!data.isNull("photo_protect")) {
                                photo_protect = data.getString("photo_protect");
                            }else{
                                photo_protect="";
                            }
                        }else{
                            photo_protect="";
                        }
                        /*Added By VN 22-nov-22 - to show the view horoscope */
                        if (data.has("horo_approval")) {
                            if (!data.isNull("horo_approval")) {
                                horo_approval = data.getString("horo_approval");
                            }else{
                                horo_approval="";
                            }
                        }else{
                            horo_approval="";
                        }
                        /*Ends..*/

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
            try {
                if (userdataID != null && !uniqID.isEmpty()) {
                    new Profile_ViewFamily().execute();

                    textUserName.setText(uniqID);
                    textToolBarUserName.setText(uniqID);
                    textFileTitle.setText(age + " Years/" + sub_Caste + "/" + sub_Sect);
                    textCategory.setText(qualification);
                    textcityss.setText(city + " (" + state1 + ")");
                    profileby.setText(postedby);
                    txtmembership.setText(membertype);
                    txtlastlogin.setText(lastlogin);

                    if (mstatus != null && !mstatus.isEmpty()) {
                        v_txtmstatus.setText(mstatus);
                    } else {
                        v_txtmstatus.setText(getResources().getString(R.string.hint_notfill));
                        v_txtmstatus.setTextColor(getResources().getColor(R.color.colormenu));
                    }

                    if (height != null && !height.isEmpty()) {
                        v_txtheight.setText(height);
                    } else {
                        v_txtheight.setText(getResources().getString(R.string.hint_notfill));
                        v_txtheight.setTextColor(getResources().getColor(R.color.colormenu));
                    }
                    if (specialcase != null && !specialcase.isEmpty()) {
                        v_txtphystatus.setText(specialcase);
                    } else {
                        v_txtphystatus.setText(getResources().getString(R.string.hint_notfill));
                        v_txtphystatus.setTextColor(getResources().getColor(R.color.colormenu));
                    }
                    if (city != null && !state1.isEmpty()) {
                        v_livingloc.setText(city + " (" + state1 + ")");
                    } else {
                        v_livingloc.setText(getResources().getString(R.string.hint_notfill));
                        v_livingloc.setTextColor(getResources().getColor(R.color.colormenu));
                    }
                    if (aboutme != null && !aboutme.isEmpty()) {
                        Log.e("Insideaboutme: ", aboutme);
                        v_aboutme.setText(aboutme);
                    } else {
                        v_aboutme.setText(getResources().getString(R.string.hint_notfill));
                        v_aboutme.setTextColor(getResources().getColor(R.color.colormenu));
                    }

                    if (mtongue != null && !mtongue.isEmpty()) {
                        if (other_mtongue != null && !other_mtongue.isEmpty()) {
                            v_txtmTone.setText(mtongue + " (" + other_mtongue + ")");
                        } else {
                            v_txtmTone.setText(mtongue);
                        }
                    } else {
                        v_txtmTone.setText(getResources().getString(R.string.hint_notfill));
                        v_txtmTone.setTextColor(getResources().getColor(R.color.colormenu));
                    }
                    if (sub_Caste != null && !sub_Caste.isEmpty()) {
                        v_txtsubcast.setText(sub_Caste);
                    } else {
                        v_txtsubcast.setText(getResources().getString(R.string.hint_notfill));
                        v_txtsubcast.setTextColor(getResources().getColor(R.color.colormenu));
                    }
                    if (sub_Sect != null && !sub_Sect.isEmpty()) {
                        v_txtsubsect.setText(sub_Sect);
                    } else {
                        v_txtsubsect.setText(getResources().getString(R.string.hint_notfill));
                        v_txtsubsect.setTextColor(getResources().getColor(R.color.colormenu));
                    }


//                if(dob != null && !dob.isEmpty()){
//                    StringTokenizer tokens = new StringTokenizer(dob, "-");
//                    String first = tokens.nextToken();
//                    String second = tokens.nextToken();
//                    String thered = tokens.nextToken();
//                    v_txtDOB.setText(thered+"-"+monthShow1(second)+"-"+first);
//                }else{
//                    v_txtDOB.setText(getResources().getString(R.string.hint_notfill));
//                    v_txtDOB.setTextColor(getResources().getColor(R.color.colormenu));
//                }
                    try{

                    if (dob != null && !dob.isEmpty()) {

                        StringTokenizer tokens0 = new StringTokenizer(dob, "-");
                        String first0 = tokens0.nextToken();
                        String second0 = tokens0.nextToken();
                        String thered0 = tokens0.nextToken();

                        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
                        Date birthDate = null;
                        birthDate = sdf.parse(dob);
                        Age age01 = AgeCalculator.calculateAge(birthDate);
                        String ageTotal = String.valueOf(age01);
                        StringTokenizer tokens = new StringTokenizer(ageTotal, "-");
                        age = tokens.nextToken();
                        String second = tokens.nextToken();
                        String thered = tokens.nextToken();

                        if (age != null && !age.isEmpty()) {
                            v_txtUserAge.setText(age + " Years, " + second + " Month, " + thered + " Day");
                            v_txtDOB.setText(thered0 + "-" + monthShow1(second0) + "-" + first0);
                        } else {
                            v_txtDOB.setText(thered0 + "-" + monthShow1(second0) + "-" + first0);
                        }
                    } else {
                        v_txtUserAge.setText(getResources().getString(R.string.hint_notfill));
                        v_txtUserAge.setTextColor(getResources().getColor(R.color.colormenu));
                        v_txtDOB.setText(getResources().getString(R.string.hint_notfill));
                        v_txtDOB.setTextColor(getResources().getColor(R.color.colormenu));
                    }
                } catch (ParseException e) {
                    e.printStackTrace();
                }catch (ArrayIndexOutOfBoundsException e){
                    e.printStackTrace();
                }

                    if (birthtime != null && !birthtime.isEmpty()) {
                        v_txtDOBtime.setText(birthtime);
                    } else {
                        v_txtDOBtime.setText(getResources().getString(R.string.hint_notfill));
                        v_txtDOBtime.setTextColor(getResources().getColor(R.color.colormenu));
                    }
                    if (birthplace != null && !birthplace.isEmpty()) {
                        v_txtDOBplace.setText(birthplace);
                    } else {
                        v_txtDOBplace.setText(getResources().getString(R.string.hint_notfill));
                        v_txtDOBplace.setTextColor(getResources().getColor(R.color.colormenu));
                    }
                    if (gotra != null && !gotra.isEmpty()) {
                        v_txtgotram.setText(gotra);
                    } else {
                        v_txtgotram.setText(getResources().getString(R.string.hint_notfill));
                        v_txtgotram.setTextColor(getResources().getColor(R.color.colormenu));
                    }
                    if (star != null && !star.isEmpty()) {
                        v_txtstar.setText(star);
                    } else {
                        v_txtstar.setText(getResources().getString(R.string.hint_notfill));
                        v_txtstar.setTextColor(getResources().getColor(R.color.colormenu));
                    }
                    if (rasi != null && !rasi.isEmpty()) {
                        v_txtrashi.setText(rasi);
                    } else {
                        v_txtrashi.setText(getResources().getString(R.string.hint_notfill));
                        v_txtrashi.setTextColor(getResources().getColor(R.color.colormenu));
                    }
                    if (paada != null && !paada.isEmpty()) {
                        v_txtpaada.setText(paada);
                    } else {
                        v_txtpaada.setText(getResources().getString(R.string.hint_notfill));
                        v_txtpaada.setTextColor(getResources().getColor(R.color.colormenu));
                    }
//                    commented by VN 22-Nov-22 to set text as Required if yes,
//                    if No then NOte Required and else doesn't matter
//                    if (horoscope != null && !horoscope.isEmpty()) {
//                        v_txtHoroscope.setText(horoscope);
//
//                    } else {
//                        v_txtHoroscope.setText(getResources().getString(R.string.hint_notfill));
//                        v_txtHoroscope.setTextColor(getResources().getColor(R.color.colormenu));
//                    }
//                    Added by VN 22-Nov-22 to set text as Required if yes,
//                    if No then NOte Required and else doesn't matter
                    if (horoscope != null && !horoscope.isEmpty()) {
                        v_txtHoroscope.setText(horoscope);
                        if(horoscope.equals("Yes"))
                         v_txtHoroscope.setText("Required");
                        else if(horoscope.equals("No"))
                            v_txtHoroscope.setText("Not Required");
                        else if(horoscope.equals("Doesn't Matter") || horoscope.equals("Doesn?t Matter"))
                            v_txtHoroscope.setText("Doesn't Matter");

                    } else {
                        v_txtHoroscope.setText(getResources().getString(R.string.hint_notfill));
                        v_txtHoroscope.setTextColor(getResources().getColor(R.color.colormenu));
                    }
//                    Ends..
                    if (qualification != null && !qualification.isEmpty()) {
                        v_txteduction.setText(qualification);
                    } else {
                        v_txteduction.setText(getResources().getString(R.string.hint_notfill));
                        v_txteduction.setTextColor(getResources().getColor(R.color.colormenu));
                    }
                    if (qdetail != null && !qdetail.isEmpty()) {
                        v_txteductionDet.setText(qdetail);
                    } else {
                        v_txteductionDet.setText(getResources().getString(R.string.hint_notfill));
                        v_txteductionDet.setTextColor(getResources().getColor(R.color.colormenu));
                    }
                    if (occupation != null && !occupation.isEmpty()) {
                        v_txtoccuption.setText(occupation);
                    } else {
                        v_txtoccuption.setText(getResources().getString(R.string.hint_notfill));
                        v_txtoccuption.setTextColor(getResources().getColor(R.color.colormenu));
                    }
                    if (occudetail != null && !occudetail.isEmpty()) {
                        v_txtoccuptionDet.setText(occudetail);
                    } else {
                        v_txtoccuptionDet.setText(getResources().getString(R.string.hint_notfill));
                        v_txtoccuptionDet.setTextColor(getResources().getColor(R.color.colormenu));
                    }
                    if (employedin != null && !employedin.isEmpty()) {
                        v_txtEmpIn.setText(employedin);
                    } else {
                        v_txtEmpIn.setText(getResources().getString(R.string.hint_notfill));
                        v_txtEmpIn.setTextColor(getResources().getColor(R.color.colormenu));
                    }

                    if (income != null && !income.isEmpty()) {
                        v_txtanuuicome.setText(income);
                    } else {
                        v_txtanuuicome.setText(getResources().getString(R.string.hint_notfill));
                        v_txtanuuicome.setTextColor(getResources().getColor(R.color.colormenu));
                    }

                    if (bodytype != null && !bodytype.isEmpty()) {
                        v_txtbodytype.setText(bodytype);
                    } else {
                        v_txtbodytype.setText(getResources().getString(R.string.hint_notfill));
                        v_txtbodytype.setTextColor(getResources().getColor(R.color.colormenu));
                    }
                    if (wt != null && !wt.isEmpty()) {
                        v_txtwt.setText(wt);
                    } else {
                        v_txtwt.setText(getResources().getString(R.string.hint_notfill));
                        v_txtwt.setTextColor(getResources().getColor(R.color.colormenu));
                    }
                    if (complexion != null && !complexion.isEmpty()) {
                        v_txtcomplesx.setText(complexion);
                    } else {
                        v_txtcomplesx.setText(getResources().getString(R.string.hint_notfill));
                        v_txtcomplesx.setTextColor(getResources().getColor(R.color.colormenu));
                    }
                    if (bloodgroup != null && !bloodgroup.isEmpty()) {
                        v_txtboaadgroup.setText(bloodgroup);
                    } else {
                        v_txtboaadgroup.setText(getResources().getString(R.string.hint_notfill));
                        v_txtboaadgroup.setTextColor(getResources().getColor(R.color.colormenu));
                    }
                    if (foodpref != null && !foodpref.isEmpty()) {
                        v_txteatingHab.setText(foodpref);
                    } else {
                        v_txteatingHab.setText(getResources().getString(R.string.hint_notfill));
                        v_txteatingHab.setTextColor(getResources().getColor(R.color.colormenu));
                    }
                    if (smoke != null && !smoke.isEmpty()) {
                        v_txtsmoke.setText(smoke);
                    } else {
                        v_txtsmoke.setText(getResources().getString(R.string.hint_notfill));
                        v_txtsmoke.setTextColor(getResources().getColor(R.color.colormenu));
                    }
                    if (drink != null && !drink.isEmpty()) {
                        v_txtdrink.setText(drink);
                    } else {
                        v_txtdrink.setText(getResources().getString(R.string.hint_notfill));
                        v_txtdrink.setTextColor(getResources().getColor(R.color.colormenu));
                    }
                    if (hobby != null && !hobby.isEmpty()) {
                        if (otherhobby != null && !otherhobby.isEmpty()) {
                            v_txthobbies.setText(hobby + " (" + otherhobby + ")");
                        } else {
                            v_txthobbies.setText(hobby);
                        }

                    } else {
                        v_txthobbies.setText(getResources().getString(R.string.hint_notfill));
                        v_txthobbies.setTextColor(getResources().getColor(R.color.colormenu));
                    }
                    if (interests != null && !interests.isEmpty()) {
                        if (otherinterest != null && !otherinterest.isEmpty()) {
                            v_txtInterests.setText(interests + " (" + otherinterest + ")");
                        } else {
                            v_txtInterests.setText(interests);
                        }

                    } else {
                        v_txtInterests.setText(getResources().getString(R.string.hint_notfill));
                        v_txtInterests.setTextColor(getResources().getColor(R.color.colormenu));
                    }


//                if(photo != null && !photo.isEmpty()){
//                    Picasso.with(ViewProfile.this).load("https://www.anuragamatrimony.com/" + photo).into(imageProfile);
//                    Picasso.with(ViewProfile.this).load("https://www.anuragamatrimony.com/" + photo).into(imageToolBar);
//                } else {
//                    if(sex.equals("Male")){
//                        imageProfile.setImageResource(R.mipmap.boyimage);
//                        imageToolBar.setImageResource(R.mipmap.boyimage);
//                    }else{
//                        imageProfile.setImageResource(R.mipmap.girlimage);
//                        imageToolBar.setImageResource(R.mipmap.girlimage);
//                    }
//                }
                    if (photo_protect != null && !photo_protect.isEmpty()) {
//                        Log.e("photoprotect: " , calledFrom);
                        if(calledFrom.equalsIgnoreCase("IRA") || calledFrom.equalsIgnoreCase("IRP")
                                ||calledFrom.equalsIgnoreCase("IRV")||calledFrom.equalsIgnoreCase("IRD")
                        ||calledFrom.equalsIgnoreCase("MRP") || calledFrom.equalsIgnoreCase("MRV")
                                ||calledFrom.equalsIgnoreCase("MRR")||calledFrom.equalsIgnoreCase("MRD")
                                ||calledFrom.equalsIgnoreCase("ISA")||calledFrom.equalsIgnoreCase("MSA")) {
//                            imageProfile.setEnabled(false);
//                            Log.e("photoprotect:1 " , calledFrom);
                            //if profile view is called from Interest/Message received then show protected photo also added condition on 26june24
                            linearPhotoRequest.setVisibility(linearPhotoRequest.GONE);
                            if (photo != null && !photo.isEmpty()) {
//                                Log.e( "photoprotect:22 "+photo_protect, calledFrom);
                                Picasso.with(ViewProfile.this).load("https://www.anuragamatrimony.com/" + photo).into(imageProfile);
                                Picasso.with(ViewProfile.this).load("https://www.anuragamatrimony.com/" + photo).into(imageToolBar);
                            } else {
                                if (photo1 != null && !photo1.isEmpty()) {
//                                    Log.e( "photoprotect:23 "+photo_protect, calledFrom);
                                    Picasso.with(ViewProfile.this).load("https://www.anuragamatrimony.com/" + photo1).into(imageProfile);
                                    Picasso.with(ViewProfile.this).load("https://www.anuragamatrimony.com/" + photo1).into(imageToolBar);
                                }else{
                                    if (sex.equals("Male")) {
                                        imageProfile.setImageResource(R.mipmap.boyimage);
                                        imageToolBar.setImageResource(R.mipmap.boyimage);
                                    } else {
                                        imageProfile.setImageResource(R.mipmap.girlimage);
                                        imageToolBar.setImageResource(R.mipmap.girlimage);
                                    }
                                }

                            }
                        }

                        else {
//                            Log.e("photoprotect:21 ", calledFrom);
                            linearPhotoRequest.setVisibility(linearPhotoRequest.VISIBLE);
                            if (sex.equals("Male")) {
                                imageProfile.setImageResource(R.mipmap.boyimagep);
                                imageToolBar.setImageResource(R.mipmap.boyimagep);
                            } else {
                                imageProfile.setImageResource(R.mipmap.girlimagep);
                                imageToolBar.setImageResource(R.mipmap.girlimagep);
                            }
                        }
                    } else {
//                        Log.e( "photoprotect:2 "+photo_protect, calledFrom);
                        linearPhotoRequest.setVisibility(linearPhotoRequest.GONE);
                        if (photo != null && !photo.isEmpty()) {
//                            Log.e( "photoprotect:3 "+photo_protect, calledFrom);
                            Picasso.with(ViewProfile.this).load("https://www.anuragamatrimony.com/" + photo).into(imageProfile);
                            Picasso.with(ViewProfile.this).load("https://www.anuragamatrimony.com/" + photo).into(imageToolBar);
                        } else {
                            if (photo1 != null && !photo1.isEmpty()) {
//                                Log.e( "photoprotect:4 "+photo_protect, calledFrom);
                                Picasso.with(ViewProfile.this).load("https://www.anuragamatrimony.com/" + photo1).into(imageProfile);
                                Picasso.with(ViewProfile.this).load("https://www.anuragamatrimony.com/" + photo1).into(imageToolBar);
                            }else{
                                if (sex.equals("Male")) {
                                    imageProfile.setImageResource(R.mipmap.boyimage);
                                    imageToolBar.setImageResource(R.mipmap.boyimage);
                                } else {
                                    imageProfile.setImageResource(R.mipmap.girlimage);
                                    imageToolBar.setImageResource(R.mipmap.girlimage);
                                }
                            }

                        }

                    }


                    if (photo1 != null && !photo1.isEmpty() || photo2 != null && !photo2.isEmpty()) {
                        String std;
                        if (photo1 != null && !photo1.isEmpty()) {
                            std = photo1.toString().trim();
                        } else {
                            std = photo2.toString().trim();
                        }
//                    Picasso.with(ViewProfile.this).load("https://www.anuragamatrimony.com/"+std).into(new Target() {
//                        @Override
//                        public void onBitmapLoaded(Bitmap bitmap, Picasso.LoadedFrom from) {
//                            crescentoContainer.setBackground(new BitmapDrawable(bitmap));
//                        }
//                        @Override
//                        public void onBitmapFailed(Drawable errorDrawable) {
//                        }
//                        @Override
//                        public void onPrepareLoad(Drawable placeHolderDrawable) {
//                        }
//                    });
                    } else {
//                    Picasso.with(ViewProfile.this).load("https://www.anuragamatrimony.com/"+photo).into(new Target() {
//                        @Override
//                        public void onBitmapLoaded(Bitmap bitmap, Picasso.LoadedFrom from) {
//                            crescentoContainer.setBackground(new BitmapDrawable(bitmap));
//                        }
//                        @Override
//                        public void onBitmapFailed(Drawable errorDrawable) {
//                        }
//                        @Override
//                        public void onPrepareLoad(Drawable placeHolderDrawable) {
//                        }
//                    });
                    }
//      Added by VN 22-nov-22 to show view horoscope if f3 is not null and horo_approval flag is 0
//        Log.e( "horo_approval: ", horo_approval);
                    if(horo_approval!= null && !horo_approval.isEmpty()) {
                        if (horo_approval.equals("0") && !f3.isEmpty() && f3 != null) {
//                            view_Horoscope.setVisibility(View.VISIBLE);
                            mv_txtWebViewHoroscope.setOnClickListener(new View.OnClickListener() {
                                @Override
                                public void onClick(View v) {
                                    String CurrentString = f3;

                                    String[] separated = CurrentString.split("\\.");
                                    s1 = separated[0];
                                    s2 = separated[1];
                                    file_url = "https://www.anuragamatrimony.com/" + f3;
//                                    Replcae if condition for jpeg download horo==>
//                                    if (s2.equals("jpg")) {
                                    if (s2.equals("jpg") || s2.equals("jpeg")){

                                        file_url = "https://www.anuragamatrimony.com/" + f3;
                                        Intent browserIntent = new Intent(Intent.ACTION_VIEW, Uri.parse(file_url));
                                        startActivity(browserIntent);
                                        //                    new DownloadFileFromURL().execute(file_url);
                                    } else {
                                        file_url = "https://www.anuragamatrimony.com/" + f3;
                                        Intent intent = new Intent(Intent.ACTION_VIEW);
                                        intent.setDataAndType(Uri.parse("http://docs.google.com/viewer?url=" + file_url), "text/html");
                                        startActivity(intent);
                                        //                    new DownloadFileFromURL1().execute(file_url);
                                    }
                                }
                            });
                        }
                        else {
//                            view_Horoscope.setVisibility(View.INVISIBLE);
                            mLLWebViewHoro.setVisibility(View.VISIBLE);
                            mv_txtWebViewHoroscope.setOnClickListener(new View.OnClickListener() {
                                @Override
                                public void onClick(View view) {

                                    Intent intent = new Intent(ViewProfile.this,HoroscopeWebViewActivity.class);
                                    intent.putExtra("profileID",uniqID);
                                    startActivity(intent);

                                }
                            });
                        }
                    }
//        ends...

                }
            }catch (Exception e){
                e.printStackTrace();
            }


        }
    }

    private void startWebView(String url) {
        mwebViewHoro.setWebViewClient(new WebViewClient() {
            ProgressDialog progressDialog = null;

            public boolean shouldOverrideUrlLoading(WebView view, String url) {
                view.loadUrl(url);
                return true;
            }

            public void onLoadResource(WebView view, String url) {
                if (progressDialog == null) {
                    progressDialog = new ProgressDialog(ViewProfile.this);
                    progressDialog.getWindow().setGravity(Gravity.TOP);
                    progressDialog.setMessage("Please wait...");
                    progressDialog.show();
                }
            }

            public void onPageFinished(WebView view, String url) {
                try {
                    if (progressDialog.isShowing()) {
                        progressDialog.dismiss();
                    }
                } catch (Exception exception) {
                    exception.printStackTrace();
                }
            }

        });
        mwebViewHoro.getSettings().setJavaScriptEnabled(true);
        mwebViewHoro.getSettings().setLoadWithOverviewMode(true);
        mwebViewHoro.getSettings().setUseWideViewPort(true);
        mwebViewHoro.getSettings().setSupportZoom(false);
        mwebViewHoro.setBackgroundColor(Color.TRANSPARENT);
        mwebViewHoro.loadUrl(url);
    }

    private class Profile_ViewUser extends AsyncTask<Void, Void, Void> {

        @Override
        protected Void doInBackground(Void... voids) {
            try{
                SharedPreferences pref = ViewProfile.this.getSharedPreferences("LoginDetails", Context.MODE_PRIVATE);
                SharedPreferences.Editor editor = pref.edit();
                String uniqIDuserd = pref.getString("uniq_ID", null);
                HttpHandler sh = new HttpHandler();
                String url_01 ="https://www.anuragamatrimony.com/json/pages/profile.php?uniqID="+uniqIDuserd;
                String  jsonStr = sh.makeServiceCall(url_01);
                Log.d("Create Response", jsonStr.toString());
                JSONObject jsonObj = new JSONObject(jsonStr);
                if (jsonObj != null) {
                    JSONArray view_Profile = jsonObj.getJSONArray("Details");
                    for (int i = 0; i < view_Profile.length(); i++) {
                        JSONObject data = view_Profile.getJSONObject(i);

                        if (data.has("userdataID")) {
                            if (!data.isNull("userdataID")) {
                                userdataIDuser = data.getString("userdataID");
                            }else{
                                userdataIDuser="";
                            }
                        }else{
                            userdataIDuser="";
                        }
                        if (data.has("uniqID")) {
                            if (!data.isNull("uniqID")) {
                                uniqIDuser = data.getString("uniqID");
                            }else{
                                uniqIDuser="";
                            }
                        }else{
                            uniqIDuser="";
                        }
                        if (data.has("name")) {
                            if (!data.isNull("name")) {
                                nameuser = data.getString("name");
                            }else{
                                nameuser="";
                            }
                        }else{
                            nameuser="";
                        }
                        if (data.has("sex")) {
                            if (!data.isNull("sex")) {
                                sexuser = data.getString("sex");
                            }else{
                                sexuser="";
                            }
                        }else{
                            sexuser="";
                        }
                        if (data.has("membertype")) {
                            if (!data.isNull("membertype")) {
                                membertypeuser = data.getString("membertype");
                            }else{
                                membertypeuser="";
                            }
                        }else{
                            membertypeuser="";
                        }
                        if (data.has("mstatus")) {
                            if (!data.isNull("mstatus")) {
                                mstatususer = data.getString("mstatus");
                            }else{
                                mstatususer="";
                            }
                        }else{
                            mstatususer="";
                        }
                        if (data.has("photo")) {
                            if (!data.isNull("photo")) {
                                photouser = data.getString("photo");
                            }else{
                                photouser="";
                            }
                        }else{
                            photouser="";
                        }
                        if (data.has("age")) {
                            if (!data.isNull("age")) {
                                ageuser = data.getString("age");
                            }else{
                                ageuser="";
                            }
                        }else{
                            ageuser="";
                        }
                        if (data.has("totalContact")) {
                            if (!data.isNull("totalContact")) {
                                totalContact = data.getString("totalContact");
                            }else{
                                totalContact="";
                            }
                        }else{
                            totalContact="";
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
            if (ViewProfile.this.isDestroyed()) {
                return;
            }
            dismissProgressDialog();

            new Notefind().execute();


            if(userdataIDuser != null && membertypeuser != null && !membertypeuser.isEmpty()){
//                membertypeuser ="Free";
                if(photouser != null && !photouser.isEmpty()){
                   // Picasso.with(ViewProfile.this).load("https://www.anuragamatrimony.com/" + photouser).into(hederImg);

                    String uri = "https://www.anuragamatrimony.com/" + photouser.trim();
                    new DownloadImageTask().execute(uri);
                }else {
                    if(sexuser.equals("Male")){
                        hederImg.setImageResource(R.mipmap.boyimage);
                    }else{
                        hederImg.setImageResource(R.mipmap.girlimage);
                    }
                }

                txtHeder_ID.setText(uniqIDuser);
                textViewYear.setText(ageuser+" Years/"+mstatususer);

                if (membertypeuser.equals("Free") || membertypeuser.equals("free")) {
                    v_txtUserAge.setText(age + " Years");
                } else {

                }
            }
        }
    }

    private class  Notefind extends AsyncTask<Void, Void, Void> {

        @Override
        protected Void doInBackground(Void... voids) {
            try{

                HttpHandler sh = new HttpHandler();
                pref = ViewProfile.this.getSharedPreferences("LoginDetails", Context.MODE_PRIVATE);
                editor = pref.edit();
                String uniquserID = pref.getString("uniq_ID", null);
                String url_01 = "https://www.anuragamatrimony.com/json/pages/findnote.php?uniqID="+uniquserID+"&receiverID="+uniqID;//+"&remark="+txtnotes1;
                String  jsonStr = sh.makeServiceCall(url_01);
                Log.d("Create Response", jsonStr.toString());
                JSONObject jsonObj = new JSONObject(jsonStr);
                if (jsonObj != null) {
//                    messageviewa = "";
//                    if (jsonObj.has("message")) {
//                        if (!jsonObj.isNull("message")) {
//                            messageviewa = jsonObj.getString("message");
//                        }else{
//                            messageviewa="";
//                        }
//                    }
                    JSONArray view_Profile = jsonObj.getJSONArray("findnote");
                    for (int i = 0; i < view_Profile.length(); i++) {
                        JSONObject data = view_Profile.getJSONObject(i);

//                        txtnotes1 ="";
                        if (data.has("remark")) {
                            if (!data.isNull("remark")) {
                                txtnotes1 = data.getString("remark");
                                if(txtnotes1 != null && !txtnotes1.isEmpty()){
                                    linearpersonalnotes.setBackgroundColor(ContextCompat.getColor(getApplicationContext(), R.color.iconbackground));
                                }else {

                                }
//                                linearpersonalnotes.setBackgroundColor(ContextCompat.getColor(getApplicationContext(), R.color.colormenu));
//                                txtnotes1 = txtnotes1 +"Hellooknjkfjksfbskdbfskdbfsd";
                            }else{

                                txtnotes1="";
                            }
                        }else{
                            txtnotes1="";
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
            try {
                if (messageviewa != null && !messageviewa.isEmpty()) {
                    final BottomSheetDialog dialog = new BottomSheetDialog(ViewProfile.this);
                    dialog.setContentView(R.layout.bottomdialogbox);
                    dialog.setCancelable(true);
                    TextView txt_messges = (TextView) dialog.findViewById(R.id.txt_messges);
                    txt_messges.setText(messageviewa);
                    CardView crdSubmit = (CardView) dialog.findViewById(R.id.declineButton);
                    crdSubmit.setOnClickListener(new View.OnClickListener() {
                        @Override
                        public void onClick(View view) {
                            dialog.dismiss();
                        }
                    });
                    dialog.show();
                } else {


                }
            }catch (Exception e){
                e.printStackTrace();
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

    private class Profile_ViewFamily extends AsyncTask<Void, Void, Void> {

        @Override
        protected Void doInBackground(Void... voids) {
            try{
                HttpHandler sh = new HttpHandler();
                uniqID = URLEncoder.encode(uniqID, "utf-8");
                String url_01 ="https://www.anuragamatrimony.com/json/pages/familydetails.php?uniqID="+uniqID;
                String  jsonStr = sh.makeServiceCall(url_01);
                Log.d("Create Response", jsonStr.toString());
                JSONObject jsonObj = new JSONObject(jsonStr);
                if (jsonObj != null) {
                    JSONArray view_Profile = jsonObj.getJSONArray("FamilyDetails");
                    for (int i = 0; i < view_Profile.length(); i++) {
                        JSONObject data = view_Profile.getJSONObject(i);

                        if (data.has("familyId")) {
                            if (!data.isNull("familyId")) {
                                familyId = data.getString("familyId");
                            }else{
                                familyId="";
                            }
                        }else{
                            familyId="";
                        }
                        if (data.has("familyValues")) {
                            if (!data.isNull("familyValues")) {
                                familyValues = data.getString("familyValues");
                            }else{
                                familyValues="";
                            }
                        }else{
                            familyValues="";
                        }
                        if (data.has("familyStatus")) {
                            if (!data.isNull("familyStatus")) {
                                familyStatus = data.getString("familyStatus");
                            }else{
                                familyStatus="";
                            }
                        }else{
                            familyStatus="";
                        }
                        if (data.has("fName")) {
                            if (!data.isNull("fName")) {
                                fName = data.getString("fName");
                            }else{
                                fName="";
                            }
                        }else{
                            fName="";
                        }
                        if (data.has("fAlive")) {
                            if (!data.isNull("fAlive")) {
                                fAlive = data.getString("fAlive");
                            }else{
                                fAlive="";
                            }
                        }else{
                            fAlive="";
                        }
                        if (data.has("fOccupation")) {
                            if (!data.isNull("fOccupation")) {
                                fOccupation = data.getString("fOccupation");
                            }else{
                                fOccupation="";
                            }
                        }else{
                            fOccupation="";
                        }
                        if (data.has("mName")) {
                            if (!data.isNull("mName")) {
                                mName = data.getString("mName");
                            }else{
                                mName="";
                            }
                        }else{
                            mName="";
                        }
                        if (data.has("mAlive")) {
                            if (!data.isNull("mAlive")) {
                                mAlive = data.getString("mAlive");
                            }else{
                                mAlive="";
                            }
                        }else{
                            mAlive="";
                        }
                        if (data.has("mOccupation")) {
                            if (!data.isNull("mOccupation")) {
                                mOccupation = data.getString("mOccupation");
                            }else{
                                mOccupation="";
                            }
                        }else{
                            mOccupation="";
                        }
                        if (data.has("bMarried")) {
                            if (!data.isNull("bMarried")) {
                                bMarried = data.getString("bMarried");
                            }else{
                                bMarried="";
                            }
                        }else{
                            bMarried="";
                        }
                        if (data.has("sElder")) {
                            if (!data.isNull("sElder")) {
                                sElder = data.getString("sElder");
                            }else{
                                sElder="";
                            }
                        }else{
                            sElder="";
                        }
                        if (data.has("sYounger")) {
                            if (!data.isNull("sYounger")) {
                                sYounger = data.getString("sYounger");
                            }else{
                                sYounger="";
                            }
                        }else{
                            sYounger="";
                        }
                        if (data.has("sMarried")) {
                            if (!data.isNull("sMarried")) {
                                sMarried = data.getString("sMarried");
                            }else{
                                sMarried="";
                            }
                        }else{
                            sMarried="";
                        }
                        if (data.has("familyType")) {
                            if (!data.isNull("familyType")) {
                                familyType = data.getString("familyType");
                            }else{
                                familyType="";
                            }
                        }else{
                            familyType="";
                        }
                        if (data.has("ancestralOrigin")) {
                            if (!data.isNull("ancestralOrigin")) {
                                ancestralOrigin = data.getString("ancestralOrigin");
                            }else{
                                ancestralOrigin="";
                            }
                        }else{
                            ancestralOrigin="";
                        }
                        if (data.has("aboutf")) {
                            if (!data.isNull("aboutf")) {
                                aboutf = data.getString("aboutf");
                            }else{
                                aboutf="";
                            }
                        }else{
                            aboutf="";
                        }
                        if (data.has("cperson")) {
                            if (!data.isNull("cperson")) {
                                cperson = data.getString("cperson");
                            }else{
                                cperson="";
                            }
                        }else{
                            cperson="";
                        }
                        if (data.has("bElder")) {
                            if (!data.isNull("bElder")) {
                                bElder = data.getString("bElder");
                            }else{
                                bElder="";
                            }
                        }else{
                            bElder="";
                        }
                        if (data.has("bYounger")) {
                            if (!data.isNull("bYounger")) {
                                bYounger = data.getString("bYounger");
                            }else{
                                bYounger="";
                            }
                        }else{
                            bYounger="";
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

            new Profile_Viewpatner().execute();
            if(familyId != null && !familyId.isEmpty()){

                if(familyValues != null && !familyValues.isEmpty()){
                    v_familyvalue.setText(familyValues);
                }else{
                    v_familyvalue.setText(getResources().getString(R.string.hint_notfill));
                    v_familyvalue.setTextColor(getResources().getColor(R.color.colormenu));
                }
                if(familyStatus != null && !familyStatus.isEmpty()){
                    v_familystatus.setText(familyStatus);
                }else{
                    v_familystatus.setText(getResources().getString(R.string.hint_notfill));
                    v_familystatus.setTextColor(getResources().getColor(R.color.colormenu));
                }
                if(familyType != null && !familyType.isEmpty()){
                    v_familytype.setText(familyType);
                }else{
                    v_familytype.setText(getResources().getString(R.string.hint_notfill));
                    v_familytype.setTextColor(getResources().getColor(R.color.colormenu));
                }
                if(ancestralOrigin != null && !ancestralOrigin.isEmpty()){
                    v_ancestral.setText(ancestralOrigin);
                }else{
                    v_ancestral.setText(getResources().getString(R.string.hint_notfill));
                    v_ancestral.setTextColor(getResources().getColor(R.color.colormenu));
                }
                if(fOccupation != null && !fOccupation.isEmpty()){
                    v_fatherOcc.setText(fOccupation);
                }else{
                    v_fatherOcc.setText(getResources().getString(R.string.hint_notfill));
                    v_fatherOcc.setTextColor(getResources().getColor(R.color.colormenu));
                }
                if(mOccupation != null && !mOccupation.isEmpty()){
                    v_motherOcc.setText(mOccupation);
                }else{
                    v_motherOcc.setText(getResources().getString(R.string.hint_notfill));
                    v_motherOcc.setTextColor(getResources().getColor(R.color.colormenu));
                }
                if(fAlive != null && !fAlive.isEmpty()){
                    v_fatherlivs.setText(fAlive);
                }else{
                    v_fatherlivs.setText(getResources().getString(R.string.hint_notfill));
                    v_fatherlivs.setTextColor(getResources().getColor(R.color.colormenu));
                }
                if(mAlive != null && !mAlive.isEmpty()){
                    v_motherlivs.setText(mAlive);
                }else{
                    v_motherlivs.setText(getResources().getString(R.string.hint_notfill));
                    v_motherlivs.setTextColor(getResources().getColor(R.color.colormenu));
                }
                bElder = bElder.replace("-","");
                if(bElder != null && !bElder.isEmpty()){
                    if(bElder.equals("0")){
                        v_NoelderBro.setText("None");
                    }else{
                        v_NoelderBro.setText(bElder);
                    }
                }else{
                    v_NoelderBro.setText("None");
                }
                sElder = sElder.replace("-","");
                if(sElder != null && !sElder.isEmpty()){
                    if(sElder.equals("0")){
                        v_NoelderSis.setText("None");
                    }else{
                        v_NoelderSis.setText(sElder);
                    }
                }else{
                    v_NoelderSis.setText("None");
                }
                sYounger = sYounger.replace("-","");
                if(sYounger != null && !sYounger.isEmpty()){
                    if(sYounger.equals("0")){
                        v_NoYsister.setText("None");
                    }else{
                        v_NoYsister.setText(sYounger);
                    }
                }else{
                    v_NoYsister.setText("None");
                }
                bYounger = bYounger.replace("-","");
                if(bYounger != null && !bYounger.isEmpty()){
                    if(bYounger.equals("0")){
                        v_NoYbrother.setText("None");
                    }else{
                        v_NoYbrother.setText(bYounger);
                    }
                }else{
                    v_NoYbrother.setText("None");
                }
                bMarried = bMarried.replace("-","");
                if(bMarried != null && !bMarried.isEmpty()){
                    if(bMarried.equals("0")){
                        v_NobrotherMag.setText("None");
                    }else{
                        v_NobrotherMag.setText(bMarried);
                    }
                }else{
                    v_NobrotherMag.setText("None");
                }
                sMarried = sMarried.replace("-","");
                if(sMarried != null && !sMarried.isEmpty()){
                    if(sMarried.equals("0")){
                        v_NosisterMag.setText("None");
                    }else{
                        v_NosisterMag.setText(sMarried);
                    }
                }else{
                    v_NosisterMag.setText("None");
                }
                if(aboutf != null && !aboutf.isEmpty()){
                    v_aboutF.setText(aboutf);
                }else{
                    v_aboutF.setText(getResources().getString(R.string.hint_notfill));
                    v_aboutF.setTextColor(getResources().getColor(R.color.colormenu));
                }


            }
        }
    }
    private class Profile_Viewpatner extends AsyncTask<Void, Void, Void> {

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
                                pmstatus = data.getString("mstatus");
                            }else{
                                pmstatus="";
                            }
                        }else{
                            pmstatus="";
                        }
                        if (data.has("child")) {
                            if (!data.isNull("child")) {
                                pchild = data.getString("child");
                            }else{
                                pchild="";
                            }
                        }else{
                            ppchild="";
                        }
                        if (data.has("childLiving")) {
                            if (!data.isNull("childLiving")) {
                                ppchild = data.getString("childLiving");
                            }else{
                                ppchild="";
                            }
                        }else{
                            ppchild="";
                        }
                        if (data.has("religion")) {
                            if (!data.isNull("religion")) {
                                preligion = data.getString("religion");
                            }else{
                                preligion="";
                            }
                        }else{
                            preligion="";
                        }
                        if (data.has("caste")) {
                            if (!data.isNull("caste")) {
                                pcaste = data.getString("caste");
                            }else{
                                pcaste="";
                            }
                        }else{
                            pcaste="";
                        }
                        if (data.has("education")) {
                            if (!data.isNull("education")) {
                                peducation = data.getString("education");
                            }else{
                                peducation="";
                            }
                        }else{
                            peducation="";
                        }
                        if (data.has("occupation")) {
                            if (!data.isNull("occupation")) {
                                poccupation = data.getString("occupation");
                            }else{
                                poccupation="";
                            }
                        }else{
                            poccupation="";
                        }
                        if (data.has("employedin")) {
                            if (!data.isNull("employedin")) {
                                pemployedin = data.getString("employedin");
                            }else{
                                pemployedin="";
                            }
                        }else{
                            pemployedin="";
                        }
                        if (data.has("Country")) {
                            if (!data.isNull("Country")) {
                                pCountry = data.getString("Country");
                            }else{
                                pCountry="";
                            }
                        }else{
                            pCountry="";
                        }
                        if (data.has("expectation")) {
                            if (!data.isNull("expectation")) {
                                pexpectation = data.getString("expectation");
                            }else{
                                pexpectation="";
                            }
                        }else{
                            pexpectation="";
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

            new CreateViewCont().execute();
            if(PartnerID != null && !PartnerID.isEmpty()){

                if(pexpectation != null && !pexpectation.isEmpty()){
                    vP_txtExtion.setText(pexpectation);
                }else{
                    vP_txtExtion.setText(getResources().getString(R.string.hint_notfill));
                    vP_txtExtion.setTextColor(getResources().getColor(R.color.colormenu));
                }
                if(pCountry != null && !pCountry.isEmpty()){
                    vP_txtcuntry.setText(pCountry);
                }else{
                    vP_txtcuntry.setText(getResources().getString(R.string.hint_notfill));
                    vP_txtcuntry.setTextColor(getResources().getColor(R.color.colormenu));
                }
                if(pemployedin != null && !pemployedin.isEmpty()){
                    vP_txtemp.setText(pemployedin);
                }else{
                    vP_txtemp.setText(getResources().getString(R.string.hint_notfill));
                    vP_txtemp.setTextColor(getResources().getColor(R.color.colormenu));
                }
                if(poccupation != null && !poccupation.isEmpty()){
                    vP_txtoccus.setText(poccupation);
                }else{
                    vP_txtoccus.setText(getResources().getString(R.string.hint_notfill));
                    vP_txtoccus.setTextColor(getResources().getColor(R.color.colormenu));
                }
                if(peducation != null && !peducation.isEmpty()){
                    vP_txtedus.setText(peducation);
                }else{
                    vP_txtedus.setText(getResources().getString(R.string.hint_notfill));
                    vP_txtedus.setTextColor(getResources().getColor(R.color.colormenu));
                }
                if(pcaste != null && !pcaste.isEmpty()){
                    vP_txtsubsect.setText(pcaste);
                }else{
                    vP_txtsubsect.setText(getResources().getString(R.string.hint_notfill));
                    vP_txtsubsect.setTextColor(getResources().getColor(R.color.colormenu));
                }
                if(preligion != null && !preligion.isEmpty()){
                    vP_txtsubcaste.setText(preligion);
                }else{
                    vP_txtsubcaste.setText(getResources().getString(R.string.hint_notfill));
                    vP_txtsubcaste.setTextColor(getResources().getColor(R.color.colormenu));
                }
//                Added By VN 27-jan-23 show child and living status
//                if(pchild != null && !pchild.isEmpty()){
//                    vP_txtchild.setText(pchild+" , "+ppchild);
//                }else{
//                    linear2.setVisibility(linear2.GONE);
                if(child != null && !child.isEmpty()){
                    vP_txtchild.setText(child+" , "+childLiving);
                }else{
                    linear2.setVisibility(linear2.GONE);
//Ends..
//                    vP_txtchild.setText(getResources().getString(R.string.hint_notfill));
//                    vP_txtchild.setTextColor(getResources().getColor(R.color.colormenu));
                }


                if(agex != null && !agey.isEmpty()){
                    vP_txtages.setText(agex+" To "+agey+" Years");
                }else{
                    vP_txtages.setText(getResources().getString(R.string.hint_notfill));
                    vP_txtages.setTextColor(getResources().getColor(R.color.colormenu));
                }
                if(pmstatus != null && !pmstatus.isEmpty()){
                    vP_txtmstatus.setText(pmstatus);
                }else{
                    vP_txtmstatus.setText(getResources().getString(R.string.hint_notfill));
                    vP_txtmstatus.setTextColor(getResources().getColor(R.color.colormenu));
                }

                if(heightx != null && !heighty.isEmpty()){
                    vP_txtheght.setText(heightx+" To "+heighty);
                }else{
                    vP_txtheght.setText(getResources().getString(R.string.hint_notfill));
                    vP_txtheght.setTextColor(getResources().getColor(R.color.colormenu));
                }




            }
        }
    }

    private void showProgressDialog() {
        if (pDialog == null) {
            pDialog = new ProgressDialog(ViewProfile.this);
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
    private class CreateUpdatDetails extends AsyncTask<Void, Void, Void> {
        @Override
        protected void onPreExecute() {
            super.onPreExecute();
            showProgressDialog();
        }

        @Override
        protected Void doInBackground(Void... voids) {
            try {
                pref = ViewProfile.this.getSharedPreferences("LoginDetails", Context.MODE_PRIVATE);
                editor = pref.edit();
                String UseruniqID = pref.getString("uniq_ID", null);
                String ptype="shortlisted";

                String url_01 = Api.App_URL +"likeignoreprofile.php";
                List<NameValuePair> params = new ArrayList<NameValuePair>();
                params.add(new BasicNameValuePair("uniqID", UseruniqID.toString().trim()));
                params.add(new BasicNameValuePair("RecId", uniqID.toString().trim()));
                params.add(new BasicNameValuePair("ptype", ptype.toString().trim()));
                JSONObject jsonObj = jsonParserc.makeHttpRequest(url_01, "POST", params);
                Log.d("Create Response", jsonObj.toString());
                if (jsonObj != null) {
                    if (jsonObj.has("message")) {
                        if (!jsonObj.isNull("message")) {
                            message = jsonObj.getString("message");
                        } else {
                            message = "";
                        }
                    }
                } else {
                    Log.e(TAG, "server. busy");
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
            return null;
        }

        @SuppressLint("NewApi")
        protected void onPostExecute(Void aVoid) {
            super.onPostExecute(aVoid);
            if (ViewProfile.this.isDestroyed()) {
                return;
            }
            dismissProgressDialog();
            if (message.equals("Your profile is not verified")) {
                final BottomSheetDialog dialog = new BottomSheetDialog(ViewProfile.this);
                dialog.setContentView(R.layout.bottomdialogbox10);
                dialog.setCancelable(true);
                TextView txt_messges = (TextView) dialog.findViewById(R.id.txt_messges);
                txt_messges.setText(getString(R.string.title_virifiya));
                CardView crdSubmit = (CardView) dialog.findViewById(R.id.declineButton);
                crdSubmit.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public void onClick(View view) {
                        dialog.dismiss();
                    }
                });
                dialog.show();
            } else {
                final BottomSheetDialog dialog = new BottomSheetDialog(ViewProfile.this);
                dialog.setContentView(R.layout.bottomdialogbox);
                dialog.setCancelable(true);
                TextView txt_messges = (TextView) dialog.findViewById(R.id.txt_messges);
                txt_messges.setText(message);
                CardView crdSubmit = (CardView) dialog.findViewById(R.id.declineButton);
                crdSubmit.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public void onClick(View view) {
                        //Added by VN 20-jan-23 to change colour to green if Profile shortlisted
                        try{
                            Intent intView = new Intent(getApplicationContext(), ViewProfile.class);
                            intView.putExtra("profileID",uniqID);
                            intView.putExtra("calledFrom",calledFrom);
                            startActivity(intView);
                        }catch(Exception e){
                            e.printStackTrace();
                        }
                        //end..
                        finish();
                        dialog.dismiss();
                    }
                });
                dialog.show();

            }
        }
    }
    private class CreateViewCont extends AsyncTask<Void, Void, Void> {


        @Override
        protected Void doInBackground(Void... voids) {
            try {

                pref = ViewProfile.this.getSharedPreferences("LoginDetails", Context.MODE_PRIVATE);
                editor = pref.edit();
                String UseruniqID = pref.getString("uniq_ID", null);
                String url_01 = Api.App_URL +"viewstatus.php";
                List<NameValuePair> params = new ArrayList<NameValuePair>();
                params.add(new BasicNameValuePair("uniqID", UseruniqID.toString().trim()));
                params.add(new BasicNameValuePair("RecId", uniqID.toString().trim()));
                JSONObject json = jsonParserc.makeHttpRequest( url_01,"POST", params);
                Log.d("Create Response", json.toString());
                Log.e("Status:", json.toString());
                if (json != null) {

                    if (json.has("Massage")) {
                        if (!json.isNull("Massage")) {
                            Massageview = json.getString("Massage");
                        }else{
                            Massageview="";
                        }
                    }

                    String addcont = json.getString("Details");
                    Object jsonResult = new JSONTokener(addcont).nextValue();
                    if (jsonResult instanceof JSONObject) {
                        JSONObject jsonObj5 = new JSONObject(addcont);


                        if (jsonObj5.has("expsta")) {
                            if (!jsonObj5.isNull("expsta")) {
                                expsta = jsonObj5.getString("expsta");
                            }else{
                                expsta="";
                            }
                        }else{
                            expsta="";
                        }

                        if (jsonObj5.has("smssta")) {
                            if (!jsonObj5.isNull("smssta")) {
                                smssta = jsonObj5.getString("smssta");
                            }else{
                                smssta="";
                            }
                        }else{
                            smssta="";
                        }


                        if (jsonObj5.has("vconsta")) {
                            if (!jsonObj5.isNull("vconsta")) {
                                vconsta = jsonObj5.getString("vconsta");
                            }else{
                                vconsta="";
                            }
                        }else{
                            vconsta="";
                        }
                        if (jsonObj5.has("srtpro")) {
                            if (!jsonObj5.isNull("srtpro")) {
                                srtpro = jsonObj5.getString("srtpro");
                            }else{
                                srtpro="";
                            }
                        }else{
                            srtpro="";
                        }
//                            Added by RM (29 Aug 22) to show interested or not in profile
                        if (jsonObj5.has("ni")) {
                            if (!jsonObj5.isNull("ni")) {
                                interested = jsonObj5.getString("ni");
                            }else{
                                interested="";
                            }
                        }else{
                            interested="";
                        }
//                            ends..
  //                            Added by VN (7 Feb 23) to block profile
                        if (jsonObj5.has("block")) {
                            if (!jsonObj5.isNull("block")) {
                                block = jsonObj5.getString("block");
                            }else{
                                block="";
                            }
                        }else{
                            block="";
                        }
//                            ends..
//                            Added by RM (9 Feb 23) to block profile
                        if (jsonObj5.has("report")) {
                            if (!jsonObj5.isNull("report")) {
                                report = jsonObj5.getString("report");
                            }else{
                                report="";
                            }
                        }else{
                            report="";
                        }
//                            ends..

                    } else {
                        JSONArray rel = json.getJSONArray("Details");
                        for (int i = 0; i < rel.length(); i++) {
                            JSONObject jsonObj5 = rel.getJSONObject(i);

                            if (jsonObj5.has("expsta")) {
                                if (!jsonObj5.isNull("expsta")) {
                                    expsta = jsonObj5.getString("expsta");
                                }else{
                                    expsta="";
                                }
                            }else{
                                expsta="";
                            }

                            if (jsonObj5.has("smssta")) {
                                if (!jsonObj5.isNull("smssta")) {
                                    smssta = jsonObj5.getString("smssta");
                                }else{
                                    smssta="";
                                }
                            }else{
                                smssta="";
                            }


                            if (jsonObj5.has("vconsta")) {
                                if (!jsonObj5.isNull("vconsta")) {
                                    vconsta = jsonObj5.getString("vconsta");
                                }else{
                                    vconsta="";
                                }
                            }else{
                                vconsta="";
                            }
                            if (jsonObj5.has("srtpro")) {
                                if (!jsonObj5.isNull("srtpro")) {
                                    srtpro = jsonObj5.getString("srtpro");
                                }else{
                                    srtpro="";
                                }
                            }else{
                                srtpro="";
                            }
//                            Added by VN to show interested or not in profile
                            if (jsonObj5.has("ni")) {
                                if (!jsonObj5.isNull("ni")) {
                                    interested = jsonObj5.getString("ni");
                                }else{
                                    interested="";
                                }
                            }else{
                                interested="";
                            }
//                            ends..
                            //                            Added by VN (7 Feb 23) to block profile
                            if (jsonObj5.has("block")) {
                                if (!jsonObj5.isNull("block")) {
                                    block = jsonObj5.getString("block");
                                }else{
                                    block="";
                                }
                            }else{
                                block="";
                            }
//                            ends..

//                            Added by RM (9 Feb 23) to block profile
                            if (jsonObj5.has("report")) {
                                if (!jsonObj5.isNull("report")) {
                                    report = jsonObj5.getString("report");
                                }else{
                                    report="";
                                }
                            }else{
                                report="";
                            }
//                            ends..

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
            new Profile_ViewUser().execute();

            if(srtpro.equals("0")){

            }else {
                Log.e(TAG, "Changing color");
                linsShortlisted.setBackgroundColor(ContextCompat.getColor(getApplicationContext(), R.color.iconbackground));
                linsShortlisted1.setBackgroundColor(ContextCompat.getColor(getApplicationContext(), R.color.iconbackground));
//                img_shotlist.setImageResource(R.drawable.ic_insert_emoticon_black_24dp);

            }

            if(expsta.equals("0")){

            }else {
                linsExpressInt.setBackgroundColor(ContextCompat.getColor(getApplicationContext(), R.color.iconbackground));
                linsExpressInt1.setBackgroundColor(ContextCompat.getColor(getApplicationContext(), R.color.iconbackground));
//                img_ExpressInt.setImageResource(R.drawable.ic_favorite_black_26dp);

            }

            if(smssta.equals("0")){

            }else {
                linearsendmessges.setBackgroundColor(ContextCompat.getColor(getApplicationContext(), R.color.iconbackground));
                linearsendmessges1.setBackgroundColor(ContextCompat.getColor(getApplicationContext(), R.color.iconbackground));
//                img_Sendmeg.setImageResource(R.drawable.ic_mail_black_26dp);

            }
            if(vconsta.equals("0")){

            }else {
                linearviewcont.setBackgroundColor(ContextCompat.getColor(getApplicationContext(), R.color.iconbackground));
                linearviewcont1.setBackgroundColor(ContextCompat.getColor(getApplicationContext(), R.color.iconbackground));
//                img_viewcontac.setImageResource(R.drawable.ic_visibility_black_26dp);

            }
//            Commented By VN 17July23 for Remove Button “Mark as Not Interested”
//          added by VN to show interested or not in profile
//            if(interested.equals("0")){
//                Log.e("Shortlistvalue",srtpro);
//                Log.e("interesr",interested);
//                chkNotInterested.setText("Mark Profile as Not Interested");
//                chkNotInterested.setOnClickListener(new View.OnClickListener() {
//                    @Override
//                    public void onClick(View view) {
//                        final AlertDialog.Builder builder;
//                        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.LOLLIPOP) {
//                            builder = new androidx.appcompat.app.AlertDialog.Builder(ViewProfile.this, android.R.style.Theme_Material_Dialog_Alert);
//                        } else {
//                            builder = new AlertDialog.Builder(ViewProfile.this);
//                        }
//                        builder.setTitle("Mark Not Interested ")
//                                .setMessage("Are you sure to Mark the profile as not interested?")
//                                .setPositiveButton(android.R.string.yes, new DialogInterface.OnClickListener() {
//                                    public void onClick(DialogInterface dialog, int which) {
//                                        lv_Interested = "1";
//                                        new Not_Interested().execute();
//                                        new CreateViewCont().execute();
//                                        dialog.dismiss();
//
//                                    }
//                                })
//                                .setNegativeButton(android.R.string.no, new DialogInterface.OnClickListener() {
//                                    public void onClick(DialogInterface dialog, int which) {
//                                        //                                lv_Interested = "0";
//                                        //                                new Not_Interested().execute();
//                                        new CreateViewCont().execute();
//                                        dialog.dismiss();
//                                    }
//                                })
//                                .setIcon(android.R.drawable.ic_dialog_alert)
//                                .show();
//
//                    }
//                });
//                Log.e("Shortlistvalueelse",srtpro);
//
//            }else {
//                chkNotInterested.setText("Marked as Not Interested");
//                chkNotInterested.setOnClickListener(new View.OnClickListener() {
//                    @Override
//                    public void onClick(View view) {
//                        Log.e("elseinteresr",interested);
//                        final AlertDialog.Builder builder;
//                        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.LOLLIPOP) {
//                            builder = new androidx.appcompat.app.AlertDialog.Builder(ViewProfile.this, android.R.style.Theme_Material_Dialog_Alert);
//                        } else {
//                            builder = new AlertDialog.Builder(ViewProfile.this);
//                        }
//                        builder.setTitle("Unmarked Profile ")
//                                .setMessage("Are you sure to Mark the profile as interested?")
//                                .setPositiveButton(android.R.string.yes, new DialogInterface.OnClickListener() {
//                                    public void onClick(DialogInterface dialog, int which) {
//                                        lv_Interested = "0";
//                                        new Not_Interested().execute();
//                                        new CreateViewCont().execute();
//                                        dialog.dismiss();
//
//                                    }
//                                })
//                                .setNegativeButton(android.R.string.no, new DialogInterface.OnClickListener() {
//                                    public void onClick(DialogInterface dialog, int which) {
//                                        //                                lv_Interested = "0";
//                                        //                                new Not_Interested().execute();
//                                        new CreateViewCont().execute();
//                                        dialog.dismiss();
//                                    }
//                                })
//                                .setIcon(android.R.drawable.ic_dialog_alert)
//                                .show();
//
//                    }
//                });
////                linsInterested.setBackgroundColor(ContextCompat.getColor(getApplicationContext(), R.color.iconbackground));
////                linsInterested1.setBackgroundColor(ContextCompat.getColor(getApplicationContext(), R.color.iconbackground));
//
//            }
//            ends..
//            Commented End..
//          added by VN 7Feb23 to block/unblock profile
            if(block.equals("0")){
//                Log.e("Shortlistvalue",srtpro);
//                Log.e("interesr",interested);
                mTVBlockProfile.setText("Block Profile");
                mTVBlockProfile.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public void onClick(View view) {
                        final AlertDialog.Builder builder;
                        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.LOLLIPOP) {
                            builder = new androidx.appcompat.app.AlertDialog.Builder(ViewProfile.this, android.R.style.Theme_Material_Dialog_Alert);
                        } else {
                            builder = new AlertDialog.Builder(ViewProfile.this);
                        }
                        builder.setTitle("Block ")
                                .setMessage("Your profile will not be visible to this particular member.Are you sure to Block the Profile?")
                                .setPositiveButton(android.R.string.yes, new DialogInterface.OnClickListener() {
                                    public void onClick(DialogInterface dialog, int which) {
                                        lv_block = "1";
                                        new block_profile().execute();
                                        new CreateViewCont().execute();
                                        dialog.dismiss();

                                    }
                                })
                                .setNegativeButton(android.R.string.no, new DialogInterface.OnClickListener() {
                                    public void onClick(DialogInterface dialog, int which) {
                                        //                                lv_Interested = "0";
                                        //                                new Not_Interested().execute();
                                        new CreateViewCont().execute();
                                        dialog.dismiss();
                                    }
                                })
                                .setIcon(android.R.drawable.ic_dialog_alert)
                                .show();

                    }
                });
                Log.e("BlockedList",srtpro);

            }else {
                mTVBlockProfile.setText("Unblock");
                mTVBlockProfile.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public void onClick(View view) {
                        Log.e("elseinteresr",block);
                        final AlertDialog.Builder builder;
                        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.LOLLIPOP) {
                            builder = new androidx.appcompat.app.AlertDialog.Builder(ViewProfile.this, android.R.style.Theme_Material_Dialog_Alert);
                        } else {
                            builder = new AlertDialog.Builder(ViewProfile.this);
                        }
                        builder.setTitle("Unblock Profile ")
                                .setMessage("Are you sure to Unblock the Profile")
                                .setPositiveButton(android.R.string.yes, new DialogInterface.OnClickListener() {
                                    public void onClick(DialogInterface dialog, int which) {
                                        lv_block = "0";
                                        new unblock_profile().execute();
                                        new CreateViewCont().execute();
                                        dialog.dismiss();

                                    }
                                })
                                .setNegativeButton(android.R.string.no, new DialogInterface.OnClickListener() {
                                    public void onClick(DialogInterface dialog, int which) {
                                        //                                lv_Interested = "0";
                                        //                                new Not_Interested().execute();
                                        new CreateViewCont().execute();
                                        dialog.dismiss();
                                    }
                                })
                                .setIcon(android.R.drawable.ic_dialog_alert)
                                .show();

                    }
                });
//                mlinearblockprofile.setBackgroundColor(ContextCompat.getColor(getApplicationContext(), R.color.iconbackground));
//                linsInterested1.setBackgroundColor(ContextCompat.getColor(getApplicationContext(), R.color.iconbackground));

            }
//            ends..

//          added by RM 9 Feb23 to report profile
            if(report.equals("0")){
//                Log.e("Shortlistvalue",srtpro);
//                Log.e("interesr",interested);
//                mTVBlockProfile.setText("Report Profile");
                linearReportprofile.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public void onClick(View view) {
                        final AlertDialog.Builder builder;
                        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.LOLLIPOP) {
                            builder = new androidx.appcompat.app.AlertDialog.Builder(ViewProfile.this, android.R.style.Theme_Material_Dialog_Alert);
                        } else {
                            builder = new AlertDialog.Builder(ViewProfile.this);
                        }
                        builder.setTitle("Report Profile")
                                .setMessage("Are you sure to Report the Profile?")
                                .setPositiveButton(android.R.string.yes, new DialogInterface.OnClickListener() {
                                    public void onClick(DialogInterface dialog, int which) {
                                        lv_block = "1";
                                        new block_profile().execute();
                                        new CreateViewCont().execute();
                                        dialog.dismiss();

                                    }
                                })
                                .setNegativeButton(android.R.string.no, new DialogInterface.OnClickListener() {
                                    public void onClick(DialogInterface dialog, int which) {
                                        //                                lv_Interested = "0";
                                        //                                new Not_Interested().execute();
                                        new CreateViewCont().execute();
                                        dialog.dismiss();
                                    }
                                })
                                .setIcon(android.R.drawable.ic_dialog_alert)
                                .show();

                    }
                });
                Log.e("Shortlistvalueelse",srtpro);


            }

//            ends..
//


        }
    }

    private class CreateViewSends extends AsyncTask<Void, Void, Void> {
        @Override
        protected void onPreExecute() {
            super.onPreExecute();
            showProgressDialog();
        }

        @Override
        protected Void doInBackground(Void... voids) {
            try {
                pref = ViewProfile.this.getSharedPreferences("LoginDetails", Context.MODE_PRIVATE);
                editor = pref.edit();
                String UseruniqID = pref.getString("uniq_ID", null);
                String url_01 = Api.App_URL +"sendmassege.php";
                List<NameValuePair> params = new ArrayList<NameValuePair>();
                params.add(new BasicNameValuePair("uniqID", UseruniqID.toString().trim()));
                params.add(new BasicNameValuePair("pid", uniqID.toString().trim()));
                params.add(new BasicNameValuePair("sub", sendsubject.toString().trim()));
                params.add(new BasicNameValuePair("message", sendmsga.toString().trim()));
                JSONObject json = jsonParserc.makeHttpRequest( url_01,"POST", params);
                Log.d("Create Response", json.toString());
                if (json != null) {
                    if (json.has("success")) {
                        if (!json.isNull("success")) {
                            success = json.getString("success");
                        }else{
                            success="";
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
            if (ViewProfile.this.isDestroyed()) {
                return;
            }
            dismissProgressDialog();
           if(success != null && !success.isEmpty()) {
                final BottomSheetDialog dialog = new BottomSheetDialog(ViewProfile.this);
                dialog.setContentView(R.layout.bottomdialogbox);
                dialog.setCancelable(true);
                TextView txt_messges = (TextView) dialog.findViewById(R.id.txt_messges);
                txt_messges.setText(success);
                CardView crdSubmit =(CardView)dialog.findViewById(R.id.declineButton);
                crdSubmit.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public void onClick(View view) {
                        dialog.dismiss();
                    }
                });
                dialog.show();

            }else {
                final BottomSheetDialog dialog = new BottomSheetDialog(ViewProfile.this);
                dialog.setContentView(R.layout.bottomdialogbox);
                dialog.setCancelable(true);
                TextView txt_messges = (TextView) dialog.findViewById(R.id.txt_messges);
                txt_messges.setText("Server busy! please try again later..");
                CardView crdSubmit =(CardView)dialog.findViewById(R.id.declineButton);
                crdSubmit.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public void onClick(View view) {
                        dialog.dismiss();
                    }
                });
                dialog.show();

            }
        }
    }

    private class CreateViewinfo extends AsyncTask<Void, Void, Void> {
        @Override
        protected void onPreExecute() {
            super.onPreExecute();
            showProgressDialog();
        }

        @Override
        protected Void doInBackground(Void... voids) {
            try {
                pref = ViewProfile.this.getSharedPreferences("LoginDetails", Context.MODE_PRIVATE);
                editor = pref.edit();
                String UseruniqID = pref.getString("uniq_ID", null);
                String url_01 = Api.App_URL +"userreq.php";
                List<NameValuePair> params = new ArrayList<NameValuePair>();
                params.add(new BasicNameValuePair("uniqID", UseruniqID.toString().trim()));
                params.add(new BasicNameValuePair("reqID", uniqID.toString().trim()));
                JSONObject json = jsonParserc.makeHttpRequest( url_01,"POST", params);
                Log.d("Create Response", json.toString());
                if (json != null) {
                    if (json.has("message")) {
                        if (!json.isNull("message")) {
                            messageinfo = json.getString("message");
                        }else{
                            messageinfo="";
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
            if (ViewProfile.this.isDestroyed()) {
                return;
            }
            dismissProgressDialog();
            if(messageinfo.equals("Success")) {
               final BottomSheetDialog dialog = new BottomSheetDialog(ViewProfile.this);
                dialog.setContentView(R.layout.bottomdialogbox);
                dialog.setCancelable(true);
                TextView txt_messges = (TextView) dialog.findViewById(R.id.txt_messges);
                txt_messges.setText("Your request recieved successfully. We will get back to you once we get verify your request. ");
                CardView crdSubmit =(CardView)dialog.findViewById(R.id.declineButton);
                crdSubmit.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public void onClick(View view) {
                        dialog.dismiss();
                    }
                });
                dialog.show();

            }else {
                final BottomSheetDialog dialog = new BottomSheetDialog(ViewProfile.this);
                dialog.setContentView(R.layout.bottomdialogbox);
                dialog.setCancelable(true);
                TextView txt_messges = (TextView) dialog.findViewById(R.id.txt_messges);
                txt_messges.setText(messageinfo);
                CardView crdSubmit =(CardView)dialog.findViewById(R.id.declineButton);
                crdSubmit.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public void onClick(View view) {
                        dialog.dismiss();
                    }
                });
                dialog.show();

            }
        }
    }




    private class ViewmessagePhotoview extends AsyncTask<Void, Void, Void> {
        @Override
        protected void onPreExecute() {
            super.onPreExecute();
            showProgressDialog();
        }
        @Override
        protected Void doInBackground(Void... voids) {
            try{

                HttpHandler sh = new HttpHandler();
                String url_01 = "https://www.anuragamatrimony.com/json/pages/checkphotopassword.php?uniqID="+uniqID+"&passw="+passw_photo;
                String  jsonStr = sh.makeServiceCall(url_01);
                Log.d("Create Response", jsonStr.toString());
                JSONObject jsonObj = new JSONObject(jsonStr);
                if (jsonObj != null) {
                    if (jsonObj.has("message")) {
                        if (!jsonObj.isNull("message")) {
                            viewMobile = jsonObj.getString("message");
                        }else{
                            viewMobile="";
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
            if (ViewProfile.this.isDestroyed()) {
                return;
            }
            dismissProgressDialog();
            try {
                if (viewMobile.equals("Password Match")) {
                    Intent intsa = new Intent(getApplicationContext(),PhotoviewActivity.class);
                    intsa.putExtra("unid",uniqID);
                    startActivity(intsa);

                } else {

                }
            }catch (Exception e){
                e.printStackTrace();
            }

        }
    }
//Added by VN 23-june for new logic not interested
private class Not_Interested extends AsyncTask<Void, Void, Void> {
    @Override
    protected void onPreExecute() {
        super.onPreExecute();
        showProgressDialog();
    }

    @Override
    protected Void doInBackground(Void... voids) {
        try {
            pref = ViewProfile.this.getSharedPreferences("LoginDetails", Context.MODE_PRIVATE);
            editor = pref.edit();
            String UseruniqID = pref.getString("uniq_ID", null);

Log.e("ioption",lv_Interested.trim());
            String url_01 = Api.App_URL +"notintrested.php";
            List<NameValuePair> params = new ArrayList<NameValuePair>();
            params.add(new BasicNameValuePair("uniqID", UseruniqID.toString().trim()));
            params.add(new BasicNameValuePair("RecId", uniqID.toString().trim()));
            params.add(new BasicNameValuePair("ioption", lv_Interested.trim()));
            JSONObject jsonObj = jsonParserc.makeHttpRequest(url_01, "POST", params);
            Log.d("Create Response", jsonObj.toString());
            if (jsonObj != null) {
                if (jsonObj.has("message")) {
                    if (!jsonObj.isNull("message")) {
                        message = jsonObj.getString("message");
                    } else {
                        message = "";
                    }
                }
            } else {
                Log.e(TAG, "server. busy");
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return null;
    }

    @SuppressLint("NewApi")
    protected void onPostExecute(Void aVoid) {
        super.onPostExecute(aVoid);
        if (ViewProfile.this.isDestroyed()) {
            return;
        }

        dismissProgressDialog();
        if (message.equals("Your profile is not verified")) {
            final BottomSheetDialog dialog = new BottomSheetDialog(ViewProfile.this);
            dialog.setContentView(R.layout.bottomdialogbox10);
            dialog.setCancelable(true);
            TextView txt_messges = (TextView) dialog.findViewById(R.id.txt_messges);
            txt_messges.setText(getString(R.string.title_virifiya));
            CardView crdSubmit = (CardView) dialog.findViewById(R.id.declineButton);
            crdSubmit.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View view) {
                    dialog.dismiss();
                }
            });
            dialog.show();
        } else {
            final BottomSheetDialog dialog = new BottomSheetDialog(ViewProfile.this);
            dialog.setContentView(R.layout.bottomdialogbox);
            dialog.setCancelable(true);
            TextView txt_messges = (TextView) dialog.findViewById(R.id.txt_messges);
            txt_messges.setText(message);
            CardView crdSubmit = (CardView) dialog.findViewById(R.id.declineButton);
            crdSubmit.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View view) {
                    dialog.dismiss();
                }
            });
            dialog.show();
            new CreateViewCont().execute();

        }
    }
}
//Added By VN 7Feb23 To block or unblock the profile
    private class block_profile extends AsyncTask<Void, Void, Void> {
    @Override
    protected void onPreExecute() {
        super.onPreExecute();
        showProgressDialog();
    }

    @Override
    protected Void doInBackground(Void... voids) {
        try {
            pref = ViewProfile.this.getSharedPreferences("LoginDetails", Context.MODE_PRIVATE);
            editor = pref.edit();
            String UseruniqID = pref.getString("uniq_ID", null);
            String ptype = "block";

//            Log.e("ioption",lv_block.trim());
            String url_01 = Api.App_URL +"blockprofile.php";
            List<NameValuePair> params = new ArrayList<NameValuePair>();
            params.add(new BasicNameValuePair("uniqID", UseruniqID.toString().trim()));
            params.add(new BasicNameValuePair("RecId", uniqID.toString().trim()));
            params.add(new BasicNameValuePair("ptype", ptype.trim()));
            JSONObject jsonObj = jsonParserc.makeHttpRequest(url_01, "POST", params);
            Log.d("Create Response", jsonObj.toString());
            if (jsonObj != null) {
                if (jsonObj.has("message")) {
                    if (!jsonObj.isNull("message")) {
                        message = jsonObj.getString("message");
                    } else {
                        message = "";
                    }
                }
            } else {
                Log.e(TAG, "server. busy");
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return null;
    }

    @SuppressLint("NewApi")
    protected void onPostExecute(Void aVoid) {
        super.onPostExecute(aVoid);
        if (ViewProfile.this.isDestroyed()) {
            return;
        }

        dismissProgressDialog();
        if (message.equals("Your profile is not verified")) {
            final BottomSheetDialog dialog = new BottomSheetDialog(ViewProfile.this);
            dialog.setContentView(R.layout.bottomdialogbox10);
            dialog.setCancelable(true);
            TextView txt_messges = (TextView) dialog.findViewById(R.id.txt_messges);
            txt_messges.setText(getString(R.string.title_virifiya));
            CardView crdSubmit = (CardView) dialog.findViewById(R.id.declineButton);
            crdSubmit.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View view) {
                    dialog.dismiss();
                }
            });
            dialog.show();
        } else {
            final BottomSheetDialog dialog = new BottomSheetDialog(ViewProfile.this);
            dialog.setContentView(R.layout.bottomdialogbox);
            dialog.setCancelable(true);
            TextView txt_messges = (TextView) dialog.findViewById(R.id.txt_messges);
            txt_messges.setText(message);
            CardView crdSubmit = (CardView) dialog.findViewById(R.id.declineButton);
            crdSubmit.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View view) {
                    dialog.dismiss();
                }
            });
            dialog.show();
            new CreateViewCont().execute();

        }
    }
}

// Added By RM 9 feb 23
private class report_profile extends AsyncTask<Void, Void, Void> {
    @Override
    protected void onPreExecute() {
        super.onPreExecute();
        showProgressDialog();
    }

    @Override
    protected Void doInBackground(Void... voids) {
        try {
            pref = ViewProfile.this.getSharedPreferences("LoginDetails", Context.MODE_PRIVATE);
            editor = pref.edit();
            String UseruniqID = pref.getString("uniq_ID", null);
            String ptype = "report";

//            Log.e("ioption",lv_block.trim());
            String url_01 = Api.App_URL +"reportprofile.php";
            List<NameValuePair> params = new ArrayList<NameValuePair>();
            params.add(new BasicNameValuePair("uniqID", UseruniqID.toString().trim()));
            params.add(new BasicNameValuePair("RecId", uniqID.toString().trim()));
            params.add(new BasicNameValuePair("ptype", ptype.trim()));
            JSONObject jsonObj = jsonParserc.makeHttpRequest(url_01, "POST", params);
            Log.d("Create Response", jsonObj.toString());
            if (jsonObj != null) {
                if (jsonObj.has("message")) {
                    if (!jsonObj.isNull("message")) {
                        message = jsonObj.getString("message");
                    } else {
                        message = "";
                    }
                }
            } else {
                Log.e(TAG, "server. busy");
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return null;
    }

    @SuppressLint("NewApi")
    protected void onPostExecute(Void aVoid) {
        super.onPostExecute(aVoid);
        if (ViewProfile.this.isDestroyed()) {
            return;
        }

        dismissProgressDialog();
        if (message.equals("Your profile is not verified")) {
            final BottomSheetDialog dialog = new BottomSheetDialog(ViewProfile.this);
            dialog.setContentView(R.layout.bottomdialogbox10);
            dialog.setCancelable(true);
            TextView txt_messges = (TextView) dialog.findViewById(R.id.txt_messges);
            txt_messges.setText(getString(R.string.title_virifiya));
            CardView crdSubmit = (CardView) dialog.findViewById(R.id.declineButton);
            crdSubmit.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View view) {
                    dialog.dismiss();
                }
            });
            dialog.show();
        } else {
            final BottomSheetDialog dialog = new BottomSheetDialog(ViewProfile.this);
            dialog.setContentView(R.layout.bottomdialogbox);
            dialog.setCancelable(true);
            TextView txt_messges = (TextView) dialog.findViewById(R.id.txt_messges);
            txt_messges.setText(message);
            CardView crdSubmit = (CardView) dialog.findViewById(R.id.declineButton);
            crdSubmit.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View view) {
                    dialog.dismiss();
                }
            });
            dialog.show();
            new CreateViewCont().execute();

        }
    }
}
//    End by RM
    private class unblock_profile extends AsyncTask<Void, Void, Void> {
        @Override
        protected void onPreExecute() {
            super.onPreExecute();
            showProgressDialog();
        }

        @Override
        protected Void doInBackground(Void... voids) {
            try {
                pref = ViewProfile.this.getSharedPreferences("LoginDetails", Context.MODE_PRIVATE);
                editor = pref.edit();
                String UseruniqID = pref.getString("uniq_ID", null);
                String ptype = "unblock";
                Log.e("ioption",lv_block.trim());
                String url_01 = Api.App_URL +"removeblock.php";
                List<NameValuePair> params = new ArrayList<NameValuePair>();
                params.add(new BasicNameValuePair("uniqID", UseruniqID.toString().trim()));
                params.add(new BasicNameValuePair("resID", uniqID.toString().trim()));
//                params.add(new BasicNameValuePair("ptype", ptype.trim()));
                JSONObject jsonObj = jsonParserc.makeHttpRequest(url_01, "POST", params);
                Log.d("Create Response", jsonObj.toString());
                if (jsonObj != null) {
                    if (jsonObj.has("message")) {
                        if (!jsonObj.isNull("message")) {
                            message = jsonObj.getString("message");
                        } else {
                            message = "";
                        }
                    }
                } else {
                    Log.e(TAG, "server. busy");
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
            return null;
        }

        @SuppressLint("NewApi")
        protected void onPostExecute(Void aVoid) {
            super.onPostExecute(aVoid);
            if (ViewProfile.this.isDestroyed()) {
                return;
            }

            dismissProgressDialog();
            if (message.equals("Your profile is not verified")) {
                final BottomSheetDialog dialog = new BottomSheetDialog(ViewProfile.this);
                dialog.setContentView(R.layout.bottomdialogbox10);
                dialog.setCancelable(true);
                TextView txt_messges = (TextView) dialog.findViewById(R.id.txt_messges);
                txt_messges.setText(getString(R.string.title_virifiya));
                CardView crdSubmit = (CardView) dialog.findViewById(R.id.declineButton);
                crdSubmit.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public void onClick(View view) {
                        dialog.dismiss();
                    }
                });
                dialog.show();
            } else {
                final BottomSheetDialog dialog = new BottomSheetDialog(ViewProfile.this);
                dialog.setContentView(R.layout.bottomdialogbox);
                dialog.setCancelable(true);
                TextView txt_messges = (TextView) dialog.findViewById(R.id.txt_messges);
                txt_messges.setText(message);
                CardView crdSubmit = (CardView) dialog.findViewById(R.id.declineButton);
                crdSubmit.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public void onClick(View view) {
                        dialog.dismiss();
                    }
                });
                dialog.show();
                new CreateViewCont().execute();

            }
        }
    }
//    ends..

}