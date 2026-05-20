package com.jashnasolutions.anuragamatrimony.HomePackage;

import static android.view.View.GONE;
import static android.view.View.VISIBLE;

import android.annotation.SuppressLint;
import android.app.Dialog;
import android.app.ProgressDialog;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.net.Uri;
import android.os.AsyncTask;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;

import com.github.florent37.arclayout.ArcLayout;
import com.google.android.material.appbar.AppBarLayout;
import com.google.android.material.bottomnavigation.BottomNavigationView;
import com.google.android.material.navigation.NavigationView;
import com.google.android.material.snackbar.Snackbar;
import androidx.core.view.GravityCompat;
import androidx.core.view.MenuItemCompat;
import androidx.drawerlayout.widget.DrawerLayout;
import androidx.appcompat.app.ActionBarDrawerToggle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import android.util.Log;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.animation.AlphaAnimation;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;

import com.jashnasolutions.anuragamatrimony.EditProfilePackage.DeleteMyProfileActivity;
import com.jashnasolutions.anuragamatrimony.EditProfilePackage.EditAbout_FamilyMe;
import com.jashnasolutions.anuragamatrimony.EditProfilePackage.EditAstrologicalDetails;
import com.jashnasolutions.anuragamatrimony.EditProfilePackage.EditBrideGroomLiving;
import com.jashnasolutions.anuragamatrimony.EditProfilePackage.EditChangePassword;
import com.jashnasolutions.anuragamatrimony.EditProfilePackage.EditContactDetails;
import com.jashnasolutions.anuragamatrimony.EditProfilePackage.EditFamilyDetails;
import com.jashnasolutions.anuragamatrimony.EditProfilePackage.EditHobbiesDetails;
import com.jashnasolutions.anuragamatrimony.EditProfilePackage.EditHoroscopeDetails;
import com.jashnasolutions.anuragamatrimony.EditProfilePackage.EditManageDocument;
import com.jashnasolutions.anuragamatrimony.EditProfilePackage.EditParentsDetails;
import com.jashnasolutions.anuragamatrimony.EditProfilePackage.EditPartnerPreference;
import com.jashnasolutions.anuragamatrimony.EditProfilePackage.EditPhysicalAttributes;
import com.jashnasolutions.anuragamatrimony.EditProfilePackage.EditProfessionalDetails;
import com.jashnasolutions.anuragamatrimony.EditProfilePackage.EditpersonalDetails;
import com.jashnasolutions.anuragamatrimony.EditProfilePackage.MymembershipActivity;
import com.jashnasolutions.anuragamatrimony.EditProfilePackage.MymembershipPaidActivity;
import com.jashnasolutions.anuragamatrimony.EditProfilePackage.NewMyMembershipActivity;
import com.jashnasolutions.anuragamatrimony.EditProfilePackage.PhotoUploadActivity;
import com.jashnasolutions.anuragamatrimony.HelperClass.Age;
import com.jashnasolutions.anuragamatrimony.HelperClass.AgeCalculator;
import com.jashnasolutions.anuragamatrimony.HelperClass.CircleImageView;
import com.jashnasolutions.anuragamatrimony.HelperClass.HttpHandler;
import com.jashnasolutions.anuragamatrimony.HelperClass.JSONParser;
import com.jashnasolutions.anuragamatrimony.HelperClass.USERDATALogOut;
import com.jashnasolutions.anuragamatrimony.LoginPackage.LoginActivity;
import com.jashnasolutions.anuragamatrimony.R;
import com.squareup.picasso.Picasso;

import org.json.JSONArray;
import org.json.JSONObject;
import org.w3c.dom.Text;

import java.io.InputStream;
import java.net.URLEncoder;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.StringTokenizer;

public class EditPageProfile extends AppCompatActivity
        implements NavigationView.OnNavigationItemSelectedListener, AppBarLayout.OnOffsetChangedListener, View.OnClickListener {

    private static final float PERCENTAGE_TO_SHOW_TITLE_AT_TOOLBAR = 0.9f;
    private static final float PERCENTAGE_TO_HIDE_TITLE_DETAILS = 0.3f;
    private static final int ALPHA_ANIMATIONS_DURATION = 200;
    private boolean mIsTheTitleVisible = false;
    private boolean mIsTheTitleContainerVisible = true;
    private RelativeLayout mTitleContainer;
    private TextView textToolBarUserName, textUserName,textFileTitle,profileby,txtmembership;
    private TextView txtlastlogin;
    private CircleImageView imageProfile, imageToolBar;
    private AppBarLayout mAppBarLayout;
    private Toolbar mToolbar;
    private ArcLayout crescentoContainer;

    private BottomNavigationView navigation;
    private DrawerLayout drawer;
    private ActionBarDrawerToggle toggle;
    private NavigationView navigationView;
    private LinearLayout linearPP,linearFD,linearAboutMe,linearSubcaste;
    private TextView v_txtmstatus,v_txtheight,v_txtphystatus,v_livingloc,v_aboutme,v_txtpaada,v_txtHoroscope,v_txtage,v_txtGender;
    private TextView v_txtmTone,v_txtsubcast,v_txtsubsect,v_txtDOB,v_txtDOBtime,v_txtDOBplace,v_txtgotram,v_txtstar,v_txtrashi;
    private TextView v_txteduction,v_txteductionDet,v_txtoccuption,v_txtoccuptionDet,v_txtEmpIn,v_txtanuuicome,v_txtnames,v_txtOtherssubsect;
    private TextView v_txtbodytype,v_txtwt,v_txtcomplesx,v_txtboaadgroup,v_txteatingHab,v_txtsmoke,v_txtdrink,v_txthobbies,v_txtInterests;
    private TextView v_aboutF,v_NosisterMag,v_NobrotherMag,v_NoYbrother,v_NoYsister,v_NoelderSis,v_NoelderBro,v_motherlivs,v_fatherlivs;
    private TextView v_motherOcc,v_fatherOcc,v_ancestral,v_familytype,v_familystatus,v_familyvalue,v_txtEmailID,v_txtMobile;
    private TextView vP_txtages,vP_txtmstatus,vP_txtheght,vP_txtchild,vP_txtsubcaste,vP_txtsubsect,vP_txtedus,vP_txtoccus;
    private TextView vP_txtemp,vP_txtcuntry,vP_txtExtion,v_txtcitizenship,v_txtCountry,v_txtState,v_txtcitys,v_txtrstatus;
    private TextView v_txtContactAddress,v_txtPincode,v_txtContactPhone,txt_personalD,txt_bridegromliv,txt_upContact,txt_phyattributes;
    private TextView txt_proDetails,txt_AstroDetails,txt_HobbiesDetails,v_txtotherhobbies,v_txtOtherInterest,txt_familyDetails;
    private TextView txt_perentsDetails,v_fathername,v_mothername,txt_partnerprefer,txt_aboutUsme,txt_aboutUsfamily,v_txtDateOfbirth;

    private String userdataID,uniqID,emailID,name,age,sex,mstatus,child,childLiving,employedin,height,heightNo,wt;
    private String bodytype,complexion,specialcase,bloodgroup,qualification,qdetail,occupation,occudetail,income;
    private String mtongue,pincode,subcaste,gotra,star,rasi,horoscope,manglik,state1,city,address,mobile,aboutme,phone;//added by VN 4-jan-23;
    private String postedby,photo,dob,f2,f3,photo1,photo2,Citizenship,Country,foodpref,incomeno,empid,birthplace,birthtime;
    private String gan,nadi,nri,smoke,drink,paada,other_mtongue,birthbaldasa,hobby,otherhobby,interests,otherinterest,lastlogin;
    private String sub_Caste,sub_Sect,membertype,dop,message,rstatus,photo_approval;
    private String familyId,familyValues,familyStatus,fName,fAlive,fOccupation,mName,mAlive,mOccupation,bMarried,
                   sElder,sYounger,sMarried,familyType,ancestralOrigin,aboutf,cperson,bElder,bYounger;
    private String PartnerID,agex,agey,heightx,heighty,pmstatus,pchild,preligion,pcaste,peducation,poccupation,pemployedin,pCountry,pexpectation;
    private ProgressDialog pDialog;
    private  Snackbar snackbar;
    private ImageView imghomepage;

    SharedPreferences pref;
    SharedPreferences.Editor editor;
    JSONParser jsonParserc = new JSONParser();

    private CircleImageView hederImg;
    private View hView;
    private TextView txtHeder_ID,textViewYear,textViewYear1;
//    Added by RM

    private TextView mtxt_ViewHoroscope, v_Horoscope;
    String file_url,s1,s2,first,second,ImageSizepath1;
    private String matchastro;

//    End
//    Added by VN 27-jan-23 to show no. of children and their living status
    private TextView mnoOfChildren,mchildrenLvgStatus;
    private LinearLayout mLLEdtProfChild,mLLEdtProfChildLvg;

//    Ends..

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_editprofile);
        mToolbar = (Toolbar) findViewById(R.id.mainToolbar);
        setSupportActionBar(mToolbar);

        navigation = (BottomNavigationView) findViewById(R.id.navigation);
        navigation.setOnNavigationItemSelectedListener(mOnNavigationItemSelectedListener);

        drawer = (DrawerLayout) findViewById(R.id.drawer_layout);
        toggle = new ActionBarDrawerToggle(
                this, drawer, mToolbar, R.string.navigation_drawer_open, R.string.navigation_drawer_close);
        drawer.addDrawerListener(toggle);
        toggle.syncState();

        navigationView = (NavigationView) findViewById(R.id.nav_view);
        navigationView.setNavigationItemSelectedListener(this);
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
        imageToolBar = (CircleImageView) findViewById(R.id.imageToolBar);
        imageProfile = (CircleImageView) findViewById(R.id.imageProfile);
        mTitleContainer = (RelativeLayout) findViewById(R.id.relativeLayoutTitle);
        mAppBarLayout = (AppBarLayout) findViewById(R.id.mainAppbar);
        crescentoContainer =(ArcLayout)findViewById(R.id.crescentoContainer);
        mAppBarLayout.addOnOffsetChangedListener(this);
        startAlphaAnimation(textToolBarUserName, 0, View.INVISIBLE);
        startAlphaAnimation(imageToolBar, 0, View.INVISIBLE);
        mToolbar.setVisibility(GONE);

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
        v_txtotherhobbies =(TextView)findViewById(R.id.v_txtotherhobbies);
        v_txtInterests =(TextView)findViewById(R.id.v_txtInterests);
        v_txtOtherInterest =(TextView)findViewById(R.id.v_txtOtherInterest);
        v_txtnames =(TextView)findViewById(R.id.v_txtnames);
        v_txtage =(TextView)findViewById(R.id.v_txtage);
        v_txtGender =(TextView)findViewById(R.id.v_txtGender);
        v_txtOtherssubsect =(TextView)findViewById(R.id.v_txtOtherssubsect);
        linearSubcaste = (LinearLayout)findViewById(R.id.linearSubcaste);
        v_txtcitizenship =(TextView)findViewById(R.id.v_txtcitizenship);
        v_txtCountry =(TextView)findViewById(R.id.v_txtCountry);
        v_txtState =(TextView)findViewById(R.id.v_txtState);
        v_txtcitys =(TextView)findViewById(R.id.v_txtcitys);
        v_txtrstatus =(TextView)findViewById(R.id.v_txtrstatus);
        v_txtEmailID =(TextView)findViewById(R.id.v_txtEmailID);
        v_txtMobile =(TextView)findViewById(R.id.v_txtMobile);
        v_txtContactAddress =(TextView)findViewById(R.id.v_txtContactAddress);
        v_txtPincode =(TextView)findViewById(R.id.v_txtPincode);
        v_txtContactPhone=(TextView)findViewById(R.id.v_txtContactPhone);
        txt_personalD =(TextView)findViewById(R.id.txt_personalD);
        txt_bridegromliv =(TextView)findViewById(R.id.txt_bridegromliv);
        txt_upContact =(TextView)findViewById(R.id.txt_upContact);
        txt_phyattributes  =(TextView)findViewById(R.id.txt_phyattributes);
        txt_proDetails =(TextView)findViewById(R.id.txt_proDetails);
        txt_AstroDetails =(TextView)findViewById(R.id.txt_AstroDetails);
        txt_HobbiesDetails =(TextView)findViewById(R.id.txt_HobbiesDetails);
        txt_partnerprefer =(TextView)findViewById(R.id.txt_partnerprefer);
        txt_aboutUsme =(TextView)findViewById(R.id.txt_aboutUsme);
        imghomepage =(ImageView) findViewById(R.id.imghomepage);
        v_txtDateOfbirth =(TextView)findViewById(R.id.v_txtDateOfbirth);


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
        txt_familyDetails =(TextView)findViewById(R.id.txt_familyDetails);
        txt_perentsDetails =(TextView)findViewById(R.id.txt_perentsDetails);
        v_fathername =(TextView)findViewById(R.id.v_fathername);
        v_mothername =(TextView)findViewById(R.id.v_mothername);
        txt_aboutUsfamily =(TextView)findViewById(R.id.txt_aboutUsfamily);

        vP_txtages =(TextView)findViewById(R.id.vP_txtages);
        vP_txtmstatus =(TextView)findViewById(R.id.vP_txtmstatus);
        vP_txtheght =(TextView)findViewById(R.id.vP_txtheght);
        vP_txtchild =(TextView)findViewById(R.id.vP_txtchild);
        vP_txtsubcaste =(TextView)findViewById(R.id.vP_txtsubcaste);
        vP_txtsubsect =(TextView)findViewById(R.id.vP_txtsubsect);
        vP_txtedus =(TextView)findViewById(R.id.vP_txtedus);
        vP_txtoccus =(TextView)findViewById(R.id.vP_txtoccus);
        vP_txtemp =(TextView)findViewById(R.id.vP_txtemp);
        vP_txtcuntry =(TextView)findViewById(R.id.vP_txtcuntry);
        vP_txtExtion =(TextView)findViewById(R.id.vP_txtExtion);
        //    Added by VN 27-jan-23 to show no. of children and their living status
        mnoOfChildren = (TextView)findViewById(R.id.noOfChildren);
        mchildrenLvgStatus = (TextView)findViewById(R.id.childrenLvgStatus);
        mLLEdtProfChild = (LinearLayout)findViewById(R.id.LLEdtProfChild);
        mLLEdtProfChildLvg = (LinearLayout)findViewById(R.id.LLEdtProfChildLvg);
        mLLEdtProfChild.setVisibility(GONE);
        mLLEdtProfChildLvg.setVisibility(GONE);

//        Ends..

//        Added by RM

            mtxt_ViewHoroscope = (TextView) findViewById(R.id.txt_ViewHoroscope);
            v_Horoscope = (TextView) findViewById(R.id.v_Horoscope);
            v_Horoscope.setOnClickListener(this);

//        End

        linearSubcaste.setVisibility(GONE);

        pref = EditPageProfile.this.getSharedPreferences("LoginDetails", Context.MODE_PRIVATE);
        editor = pref.edit();
        uniqID = pref.getString("uniq_ID", null);
        if(uniqID != null && !uniqID.isEmpty()){
            new Profile_View().execute();
        }else{
            onBackPressed();
        }
        reload();


        linearFD = (LinearLayout)findViewById(R.id.linearFD);
        linearPP = (LinearLayout)findViewById(R.id.linearPP);
        linearAboutMe = (LinearLayout)findViewById(R.id.linearAboutMe);
        linearPP.setVisibility(GONE);
        linearFD.setVisibility(GONE);
        linearAboutMe.setVisibility(VISIBLE);

//        Added by RM

        v_Horoscope.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String CurrentString = f3;

                String[] separated = CurrentString.split("\\.");
                s1 = separated[0];
                s2 = separated[1];
                file_url ="https://www.anuragamatrimony.com/"+f3;
//                Replcae if condition for jpeg download horo==>
//                                    if (s2.equals("jpg")) {
                if (s2.equals("jpg") || s2.equals("jpeg")){

                    file_url ="https://www.anuragamatrimony.com/"+f3;
                    Intent browserIntent = new Intent(Intent.ACTION_VIEW, Uri.parse(file_url));
                    startActivity(browserIntent);
//                    new DownloadFileFromURL().execute(file_url);
                }else {
                    file_url ="https://www.anuragamatrimony.com/"+f3;
                    Intent intent = new Intent(Intent.ACTION_VIEW);
                    intent.setDataAndType(Uri.parse( "http://docs.google.com/viewer?url=" + file_url), "text/html");
                    startActivity(intent);
//                    new DownloadFileFromURL1().execute(file_url);
                }

            }
        });

//        End

        txt_personalD.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                try{
                   Intent ints = new Intent(getApplicationContext(), EditpersonalDetails.class);
                   startActivity(ints);
                }catch (Exception e){
                    e.printStackTrace();
                }
            }
        });
        txt_bridegromliv.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                try{
                    Intent ints = new Intent(getApplicationContext(), EditBrideGroomLiving.class);
                    startActivity(ints);
                }catch (Exception e){
                    e.printStackTrace();
                }
            }
        });
        txt_upContact.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                try{
                    Intent ints = new Intent(getApplicationContext(), EditContactDetails.class);
                    startActivity(ints);
                }catch (Exception e){
                    e.printStackTrace();
                }
            }
        });
        txt_phyattributes.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                try{
                    Intent ints = new Intent(getApplicationContext(), EditPhysicalAttributes.class);
                    startActivity(ints);
                }catch (Exception e){
                    e.printStackTrace();
                }
            }
        });
        txt_proDetails.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                try{
                    Intent ints = new Intent(getApplicationContext(), EditProfessionalDetails.class);
                    startActivity(ints);
                }catch (Exception e){
                    e.printStackTrace();
                }
            }
        });
        txt_AstroDetails.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                try{
                    Intent ints = new Intent(getApplicationContext(), EditAstrologicalDetails.class);
                    startActivity(ints);
                }catch (Exception e){
                    e.printStackTrace();
                }
            }
        });
        txt_HobbiesDetails.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                try{
                    Intent ints = new Intent(getApplicationContext(), EditHobbiesDetails.class);
                    startActivity(ints);
                }catch (Exception e){
                    e.printStackTrace();
                }
            }
        });
        txt_familyDetails.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                try{
                    Intent ints = new Intent(getApplicationContext(), EditFamilyDetails.class);
                    startActivity(ints);
                }catch (Exception e){
                    e.printStackTrace();
                }
            }
        });
        txt_perentsDetails.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                try{
                    Intent ints = new Intent(getApplicationContext(), EditParentsDetails.class);
                    startActivity(ints);
                }catch (Exception e){
                    e.printStackTrace();
                }
            }
        });
        txt_partnerprefer.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                try{
                    Intent ints = new Intent(getApplicationContext(), EditPartnerPreference.class);
                    startActivity(ints);
                }catch (Exception e){
                    e.printStackTrace();
                }
            }
        });
        txt_aboutUsme.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                try{
                    Intent ints = new Intent(getApplicationContext(), EditAbout_FamilyMe.class);
                    startActivity(ints);
                }catch (Exception e){
                    e.printStackTrace();
                }
            }
        });
        txt_aboutUsme.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                try{
                    Intent ints = new Intent(getApplicationContext(), EditAbout_FamilyMe.class);
                    startActivity(ints);
                }catch (Exception e){
                    e.printStackTrace();
                }
            }
        });
        txt_aboutUsfamily.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                try{
                    Intent ints = new Intent(getApplicationContext(), EditAbout_FamilyMe.class);
                    startActivity(ints);
                }catch (Exception e){
                    e.printStackTrace();
                }
            }
        });

        textViewYear1.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                try{
//                    Intent ints = new Intent(getApplicationContext(), EditPageProfile.class);
//                    startActivity(ints);
                }catch (Exception e){
                    e.printStackTrace();
                }
            }
        });
        imghomepage.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                try{
                    Intent ints = new Intent(getApplicationContext(), DashboardActivity.class);
                    startActivity(ints);
                    finish();
                }catch (Exception e){
                    e.printStackTrace();
                }
            }
        });


        imageProfile.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                try{
//                    if(photo_approval.equals("0")){

                    if (photo != null && !photo.isEmpty()) {
                        final Dialog dialog = new Dialog(EditPageProfile.this, R.style.theme_dialog);
                        dialog.requestWindowFeature(Window.FEATURE_NO_TITLE);
                        dialog.setCancelable(false);
                        dialog.setContentView(R.layout.dialogboxviewphoto);
                        ImageView crdSubmit = (ImageView) dialog.findViewById(R.id.declineButton);
                        ImageView imge1 = (ImageView) dialog.findViewById(R.id.imge1);
                        ImageView imge2 = (ImageView) dialog.findViewById(R.id.imge2);
                        ImageView imge3 = (ImageView) dialog.findViewById(R.id.imge3);
                        imge1.setVisibility(GONE);
                        imge2.setVisibility(GONE);
                        imge3.setVisibility(GONE);
                        if (photo != null && !photo.isEmpty()) {
                            imge1.setVisibility(VISIBLE);
                            Picasso.with(EditPageProfile.this).load("https://www.anuragamatrimony.com/" + photo).into(imge1);
                        } else {
                            imge1.setVisibility(GONE);
                        }
                        if (photo1 != null && !photo1.isEmpty()) {
                            imge2.setVisibility(VISIBLE);
                            Picasso.with(EditPageProfile.this).load("https://www.anuragamatrimony.com/" + photo1).into(imge2);
                        } else {
                            imge2.setVisibility(GONE);
                        }
                        if (photo2 != null && !photo2.isEmpty()) {
                            imge3.setVisibility(VISIBLE);
                            Picasso.with(EditPageProfile.this).load("https://www.anuragamatrimony.com/" + photo2).into(imge3);
                        } else {
                            imge3.setVisibility(GONE);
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
                        Intent intent = new Intent(getApplicationContext(),PhotoUploadActivity.class);
                        startActivity(intent);
                    }
//                }else{
//
//
//                }

                }catch(Exception e){
                    e.printStackTrace();
                }
            }
        });


        TextView viewData1 = (TextView) MenuItemCompat.getActionView(navigationView.getMenu().findItem(R.id.menu_memb));
        viewData1.setText(" Manage My Forms");
        TextView viewData = (TextView) MenuItemCompat.getActionView(navigationView.getMenu().findItem(R.id.menu_task));
        viewData.setText(" My Tasks");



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
//            Intent intent = new Intent(getApplicationContext(), EditPageProfile.class);
//            startActivity(intent);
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
//            Ends..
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
                mToolbar.setVisibility(VISIBLE);
                startAlphaAnimation(textToolBarUserName, ALPHA_ANIMATIONS_DURATION, VISIBLE);
                startAlphaAnimation(imageToolBar, ALPHA_ANIMATIONS_DURATION, VISIBLE);
                mIsTheTitleVisible = true;
            }
        } else {
            if (mIsTheTitleVisible) {
                startAlphaAnimation(textToolBarUserName, ALPHA_ANIMATIONS_DURATION, View.INVISIBLE);
                startAlphaAnimation(imageToolBar, ALPHA_ANIMATIONS_DURATION, View.INVISIBLE);
                mIsTheTitleVisible = false;
                mToolbar.setVisibility(VISIBLE);
            }
        }
    }

    private void handleAlphaOnTitle(float percentage) {
        if (percentage >= PERCENTAGE_TO_HIDE_TITLE_DETAILS) {
            if (mIsTheTitleContainerVisible) {
                startAlphaAnimation(mTitleContainer, ALPHA_ANIMATIONS_DURATION, View.INVISIBLE);
                mIsTheTitleContainerVisible = false;
                mToolbar.setVisibility(VISIBLE);
            }
        } else {
            if (!mIsTheTitleContainerVisible) {
                startAlphaAnimation(mTitleContainer, ALPHA_ANIMATIONS_DURATION, VISIBLE);
                mIsTheTitleContainerVisible = true;
                mToolbar.setVisibility(GONE);
            }
        }
    }

    public static void startAlphaAnimation(View v, long duration, int visibility) {
        AlphaAnimation alphaAnimation = (visibility == VISIBLE)
                ? new AlphaAnimation(0f, 1f)
                : new AlphaAnimation(1f, 0f);
        alphaAnimation.setDuration(duration);
        alphaAnimation.setFillAfter(true);
        v.startAnimation(alphaAnimation);
    }

//    private BottomNavigationView.OnNavigationItemSelectedListener mOnNavigationItemSelectedListener
//            = new BottomNavigationView.OnNavigationItemSelectedListener() {
//        @Override
//        public boolean onNavigationItemSelected(@NonNull MenuItem item) {
//            switch (item.getItemId()) {
//                case R.id.navigation_shop:
//                    linearAboutMe.setVisibility(VISIBLE);
//                    linearFD.setVisibility(GONE);
//                    linearPP.setVisibility(GONE);
////                    item.setIcon(R.drawable.icpersonblack_24dp);
//                    return true;
//                case R.id.navigation_gifts:
//                    linearFD.setVisibility(VISIBLE);
//                    linearPP.setVisibility(GONE);
//                    linearAboutMe.setVisibility(GONE);
//                    new Profile_ViewFamily().execute();
//                    return true;
//                case R.id.navigation_cart:
//                    linearFD.setVisibility(GONE);
//                    linearPP.setVisibility(VISIBLE);
//                    linearAboutMe.setVisibility(GONE);
//                    return true;
//            }
//            return false;
//        }
//    };


    private BottomNavigationView.OnNavigationItemSelectedListener mOnNavigationItemSelectedListener =
            new BottomNavigationView.OnNavigationItemSelectedListener() {
                @Override
                public boolean onNavigationItemSelected(@NonNull MenuItem item) {
                    int id = item.getItemId();

                    if (id == R.id.navigation_shop) {
                        linearAboutMe.setVisibility(View.VISIBLE);
                        linearFD.setVisibility(View.GONE);
                        linearPP.setVisibility(View.GONE);
                        return true;

                    } else if (id == R.id.navigation_gifts) {
                        linearFD.setVisibility(View.VISIBLE);
                        linearPP.setVisibility(View.GONE);
                        linearAboutMe.setVisibility(View.GONE);
                        new Profile_ViewFamily().execute();
                        return true;

                    } else if (id == R.id.navigation_cart) {
                        linearFD.setVisibility(View.GONE);
                        linearPP.setVisibility(View.VISIBLE);
                        linearAboutMe.setVisibility(View.GONE);
                        return true;
                    }

                    return false;
                }
            };

    @Override
    public void onClick(View view) {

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
//                uniqID ="AGM269292";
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
                        //Added by Vn 4-jan-23 to display the phone no.
                        if (data.has("phone")) {
                            if (!data.isNull("phone")) {
                                phone = data.getString("phone");
                            }else{
                                phone="";
                            }
                        }else{
                            phone="";
                        }
                        //ends..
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

                        if (data.has("photo_approval")) {
                            if (!data.isNull("photo_approval")) {
                                photo_approval = data.getString("photo_approval");
                            }else{
                                photo_approval="";
                            }
                        }else{
                            photo_approval="";
                            
//                            Added by RM
                        } if (data.has("matchastro")) {
                            if (!data.isNull("matchastro")) {
                                matchastro = data.getString("matchastro");
                            }else{
                                matchastro="";
                            }
                        }else{
                            matchastro="";
                        }
                        
//                        End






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
                if(userdataID != null && !uniqID.isEmpty()){
                new Profile_ViewFamily().execute();

                textUserName.setText(uniqID);
                v_txtnames.setText(name);
                v_txtGender.setText(sex);
                textToolBarUserName.setText(uniqID);
                textFileTitle.setText(sub_Caste+"/"+sub_Sect);
                txtmembership.setText("Account Type :  "+membertype);
                profileby.setText(postedby);
                txtlastlogin.setText("Last login  :  "+lastlogin);
                    //    Added by VN 27-jan-23 to show no. of children and their living status
                    if(mstatus.equals("Unmarried")){
                        mLLEdtProfChild.setVisibility(GONE);
                    }else{
                        mLLEdtProfChild.setVisibility(VISIBLE);
                        mnoOfChildren.setText(child);
                    }
                    if(child.equals("None")){
                        mLLEdtProfChildLvg.setVisibility(View.GONE);
                    }else{
                        mLLEdtProfChildLvg.setVisibility(View.VISIBLE);
                        mchildrenLvgStatus.setText(childLiving);
                    }
//                    End..

                if(dob != null && !dob.isEmpty()){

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

                    if(age != null && !age.isEmpty()){
                        v_txtage.setText(age+" Years, "+second+" Month, "+thered+" Day");
                        v_txtDateOfbirth.setText(thered0+"-"+monthShow1(second0)+"-"+first0);
                    }else{
                        v_txtDateOfbirth.setText(thered0+"-"+monthShow1(second0)+"-"+first0);
                    }
                }else{
                    v_txtage.setText(getResources().getString(R.string.hint_notfill));
                    v_txtage.setTextColor(getResources().getColor(R.color.colormenu));
                    v_txtDateOfbirth.setText(getResources().getString(R.string.hint_notfill));
                    v_txtDateOfbirth.setTextColor(getResources().getColor(R.color.colormenu));
                }

                if(sub_Sect.equals("Other") || sub_Sect.equals("other")){
                    linearSubcaste.setVisibility(VISIBLE);
                }else{
                    linearSubcaste.setVisibility(GONE);
                }
                if(pincode != null && !pincode.isEmpty()){
                    v_txtPincode.setText(pincode);
                }else{
                    v_txtPincode.setText(getResources().getString(R.string.hint_notfill));
                    v_txtPincode.setTextColor(getResources().getColor(R.color.colormenu));
                }
                if(address != null && !address.isEmpty()){
                    v_txtContactAddress.setText(address);
                }else{
                    v_txtContactAddress.setText(getResources().getString(R.string.hint_notfill));
                    v_txtContactAddress.setTextColor(getResources().getColor(R.color.colormenu));
                }
                if(mobile != null && !mobile.isEmpty()){
                    v_txtMobile.setText(mobile);
                }else{
                    v_txtMobile.setText(getResources().getString(R.string.hint_notfill));
                    v_txtMobile.setTextColor(getResources().getColor(R.color.colormenu));
                }
                //Added by VN 4-jan-23 to display contact no.
                    if(phone != null && !phone.isEmpty()){
                        v_txtContactPhone.setText(phone);
                    }else{
                        v_txtContactPhone.setText(getResources().getString(R.string.hint_notfill));
                        v_txtContactPhone.setTextColor(getResources().getColor(R.color.colormenu));
                    }
                    // ends..
                if(emailID != null && !emailID.isEmpty()){
                    v_txtEmailID.setText(emailID);
                }else{
                    v_txtEmailID.setText(getResources().getString(R.string.hint_notfill));
                    v_txtEmailID.setTextColor(getResources().getColor(R.color.colormenu));
                }
                if(subcaste != null && !subcaste.isEmpty()){
                    v_txtOtherssubsect.setText(subcaste);
                }else{
                    v_txtOtherssubsect.setText(getResources().getString(R.string.hint_notfill));
                    v_txtOtherssubsect.setTextColor(getResources().getColor(R.color.colormenu));
                }
                if(mstatus != null && !mstatus.isEmpty()){
                    v_txtmstatus.setText(mstatus);
                }else{
                    v_txtmstatus.setText(getResources().getString(R.string.hint_notfill));
                    v_txtmstatus.setTextColor(getResources().getColor(R.color.colormenu));
                }
                if(height != null && !height.isEmpty()){
                    v_txtheight.setText(height);
                }else{
                    v_txtheight.setText(getResources().getString(R.string.hint_notfill));
                    v_txtheight.setTextColor(getResources().getColor(R.color.colormenu));
                }
                if(specialcase != null && !specialcase.isEmpty()){
                    v_txtphystatus.setText(specialcase);
                }else{
                    v_txtphystatus.setText(getResources().getString(R.string.hint_notfill));
                    v_txtphystatus.setTextColor(getResources().getColor(R.color.colormenu));
                }
                if(city != null && !state1.isEmpty()){
                    v_livingloc.setText(city+" ("+state1+")");
                }else{
                    v_livingloc.setText(getResources().getString(R.string.hint_notfill));
                    v_livingloc.setTextColor(getResources().getColor(R.color.colormenu));
                }
                if(aboutme != null && !aboutme.isEmpty()){
                    v_aboutme.setText(aboutme);
                }else{
                    v_aboutme.setText(getResources().getString(R.string.hint_notfill));
                    v_aboutme.setTextColor(getResources().getColor(R.color.colormenu));
                }

                if(mtongue != null && !mtongue.isEmpty()){
                    if(other_mtongue != null && !other_mtongue.isEmpty()){
                        v_txtmTone.setText(mtongue+" ("+other_mtongue+")");
                    }else {
                        v_txtmTone.setText(mtongue);
                    }
                }else{
                    v_txtmTone.setText(getResources().getString(R.string.hint_notfill));
                    v_txtmTone.setTextColor(getResources().getColor(R.color.colormenu));
                }
                if(sub_Caste != null && !sub_Caste.isEmpty()){
                    v_txtsubcast.setText(sub_Caste);
                }else{
                    v_txtsubcast.setText(getResources().getString(R.string.hint_notfill));
                    v_txtsubcast.setTextColor(getResources().getColor(R.color.colormenu));
                }
                if(sub_Sect != null && !sub_Sect.isEmpty()){
                    v_txtsubsect.setText(sub_Sect);
                }else{
                    v_txtsubsect.setText(getResources().getString(R.string.hint_notfill));
                    v_txtsubsect.setTextColor(getResources().getColor(R.color.colormenu));
                }

                if(dob != null && !dob.isEmpty()){
                    StringTokenizer tokens01 = new StringTokenizer(dob, "-");
                    String first01 = tokens01.nextToken();
                    String second01 = tokens01.nextToken();
                    String thered01 = tokens01.nextToken();
                    v_txtDOB.setText(thered01+"-"+monthShow1(second01)+"-"+first01);
                }else{
                    v_txtDOB.setText(getResources().getString(R.string.hint_notfill));
                    v_txtDOB.setTextColor(getResources().getColor(R.color.colormenu));
                }
                if(birthtime != null && !birthtime.isEmpty()){
                    v_txtDOBtime.setText(birthtime);
                }else{
                    v_txtDOBtime.setText(getResources().getString(R.string.hint_notfill));
                    v_txtDOBtime.setTextColor(getResources().getColor(R.color.colormenu));
                }
                if(birthplace != null && !birthplace.isEmpty()){
                    v_txtDOBplace.setText(birthplace);
                }else{
                    v_txtDOBplace.setText(getResources().getString(R.string.hint_notfill));
                    v_txtDOBplace.setTextColor(getResources().getColor(R.color.colormenu));
                }
                if(gotra != null && !gotra.isEmpty()){
                    v_txtgotram.setText(gotra);
                }else{
                    v_txtgotram.setText(getResources().getString(R.string.hint_notfill));
                    v_txtgotram.setTextColor(getResources().getColor(R.color.colormenu));
                }
                if(star != null && !star.isEmpty()){
                    v_txtstar.setText(star);
                }else{
                    v_txtstar.setText(getResources().getString(R.string.hint_notfill));
                    v_txtstar.setTextColor(getResources().getColor(R.color.colormenu));
                }
                if(rasi != null && !rasi.isEmpty()){
                    v_txtrashi.setText(rasi);
                }else{
                    v_txtrashi.setText(getResources().getString(R.string.hint_notfill));
                    v_txtrashi.setTextColor(getResources().getColor(R.color.colormenu));
                }
                if(paada != null && !paada.isEmpty()){
                    v_txtpaada.setText(paada);
                }else{
                    v_txtpaada.setText(getResources().getString(R.string.hint_notfill));
                    v_txtpaada.setTextColor(getResources().getColor(R.color.colormenu));
                }
                if(horoscope != null && !horoscope.isEmpty()){
                    v_txtHoroscope.setText(horoscope);
                }else{
                    v_txtHoroscope.setText(getResources().getString(R.string.hint_notfill));
                    v_txtHoroscope.setTextColor(getResources().getColor(R.color.colormenu));
                }
                if(qualification != null && !qualification.isEmpty()){
                    v_txteduction.setText(qualification);
                }else{
                    v_txteduction.setText(getResources().getString(R.string.hint_notfill));
                    v_txteduction.setTextColor(getResources().getColor(R.color.colormenu));
                }
                if(qdetail != null && !qdetail.isEmpty()){
                    v_txteductionDet.setText(qdetail);
                }else{
                    v_txteductionDet.setText(getResources().getString(R.string.hint_notfill));
                    v_txteductionDet.setTextColor(getResources().getColor(R.color.colormenu));
                }
                if(occupation != null && !occupation.isEmpty()){
                    v_txtoccuption.setText(occupation);
                }else{
                    v_txtoccuption.setText(getResources().getString(R.string.hint_notfill));
                    v_txtoccuption.setTextColor(getResources().getColor(R.color.colormenu));
                }
                if(occudetail != null && !occudetail.isEmpty()){
                    v_txtoccuptionDet.setText(occudetail);
                }else{
                    v_txtoccuptionDet.setText(getResources().getString(R.string.hint_notfill));
                    v_txtoccuptionDet.setTextColor(getResources().getColor(R.color.colormenu));
                }
                if(employedin != null && !employedin.isEmpty()){
                    v_txtEmpIn.setText(employedin);
                }else{
                    v_txtEmpIn.setText(getResources().getString(R.string.hint_notfill));
                    v_txtEmpIn.setTextColor(getResources().getColor(R.color.colormenu));
                }

                if(income != null && !income.isEmpty()){
                    v_txtanuuicome.setText(income);
                }else{
                    v_txtanuuicome.setText(getResources().getString(R.string.hint_notfill));
                    v_txtanuuicome.setTextColor(getResources().getColor(R.color.colormenu));
                }

                if(bodytype != null && !bodytype.isEmpty()){
                    v_txtbodytype.setText(bodytype);
                }else{
                    v_txtbodytype.setText(getResources().getString(R.string.hint_notfill));
                    v_txtbodytype.setTextColor(getResources().getColor(R.color.colormenu));
                }
                if(wt != null && !wt.isEmpty()){
                    v_txtwt.setText(wt);
                }else{
                    v_txtwt.setText(getResources().getString(R.string.hint_notfill));
                    v_txtwt.setTextColor(getResources().getColor(R.color.colormenu));
                }
                if(complexion != null && !complexion.isEmpty()){
                    v_txtcomplesx.setText(complexion);
                }else{
                    v_txtcomplesx.setText(getResources().getString(R.string.hint_notfill));
                    v_txtcomplesx.setTextColor(getResources().getColor(R.color.colormenu));
                }
                if(bloodgroup != null && !bloodgroup.isEmpty()){
                    v_txtboaadgroup.setText(bloodgroup);
                }else{
                    v_txtboaadgroup.setText(getResources().getString(R.string.hint_notfill));
                    v_txtboaadgroup.setTextColor(getResources().getColor(R.color.colormenu));
                }
                if(foodpref != null && !foodpref.isEmpty()){
                    v_txteatingHab.setText(foodpref);
                }else{
                    v_txteatingHab.setText(getResources().getString(R.string.hint_notfill));
                    v_txteatingHab.setTextColor(getResources().getColor(R.color.colormenu));
                }
                if(smoke != null && !smoke.isEmpty()){
                    v_txtsmoke.setText(smoke);
                }else{
                    v_txtsmoke.setText(getResources().getString(R.string.hint_notfill));
                    v_txtsmoke.setTextColor(getResources().getColor(R.color.colormenu));
                }
                if(drink != null && !drink.isEmpty()){
                    v_txtdrink.setText(drink);
                }else{
                    v_txtdrink.setText(getResources().getString(R.string.hint_notfill));
                    v_txtdrink.setTextColor(getResources().getColor(R.color.colormenu));
                }
                if(hobby != null && !hobby.isEmpty()){
                        v_txthobbies.setText(hobby);
                }else{
                    v_txthobbies.setText(getResources().getString(R.string.hint_notfill));
                    v_txthobbies.setTextColor(getResources().getColor(R.color.colormenu));
                }
                if(otherhobby != null && !otherhobby.isEmpty()){
                        v_txtotherhobbies.setText(otherhobby);
                }else{
                        v_txtotherhobbies.setText(getResources().getString(R.string.hint_notfill));
                        v_txtotherhobbies.setTextColor(getResources().getColor(R.color.colormenu));
                }
                if(interests != null && !interests.isEmpty()){
                        v_txtInterests.setText(interests);
                }else{
                    v_txtInterests.setText(getResources().getString(R.string.hint_notfill));
                    v_txtInterests.setTextColor(getResources().getColor(R.color.colormenu));
                }
                if(otherinterest != null && !otherinterest.isEmpty()){
                        v_txtOtherInterest.setText(otherinterest);
                }else{
                    v_txtOtherInterest.setText(getResources().getString(R.string.hint_notfill));
                    v_txtOtherInterest.setTextColor(getResources().getColor(R.color.colormenu));
                }


                if(Citizenship != null && !Citizenship.isEmpty()){
                    v_txtcitizenship.setText(Citizenship);
                }else{
                    v_txtcitizenship.setText(getResources().getString(R.string.hint_notfill));
                    v_txtcitizenship.setTextColor(getResources().getColor(R.color.colormenu));
                }
                if(Country != null && !Country.isEmpty()){
                    v_txtCountry.setText(Country);
                }else{
                    v_txtCountry.setText(getResources().getString(R.string.hint_notfill));
                    v_txtCountry.setTextColor(getResources().getColor(R.color.colormenu));
                }
                if(state1 != null && !state1.isEmpty()){
                    v_txtState.setText(state1);
                }else{
                    v_txtState.setText(getResources().getString(R.string.hint_notfill));
                    v_txtState.setTextColor(getResources().getColor(R.color.colormenu));
                }
                if(city != null && !city.isEmpty()){
                    v_txtcitys.setText(city);
                }else{
                    v_txtcitys.setText(getResources().getString(R.string.hint_notfill));
                    v_txtcitys.setTextColor(getResources().getColor(R.color.colormenu));
                }
                if(rstatus != null && !rstatus.isEmpty()){
                    v_txtrstatus.setText(rstatus);
                }else{
                    v_txtrstatus.setText(getResources().getString(R.string.hint_notfill));
                    v_txtrstatus.setTextColor(getResources().getColor(R.color.colormenu));
                }

                if(photo_approval.equals("0")){
                if(photo != null && !photo.isEmpty()){
//                    Picasso.with(EditPageProfile.this).load("https://www.anuragamatrimony.com/" + photo).into(imageProfile);
//                    Picasso.with(EditPageProfile.this).load("https://www.anuragamatrimony.com/" + photo).into(imageToolBar);
//                    Picasso.with(EditPageProfile.this).load("https://www.anuragamatrimony.com/" + photo).into(hederImg);
                    String uri = "https://www.anuragamatrimony.com/" + photo.trim();
                    new DownloadImageTask().execute(uri);

                } else {
                    if(sex.equals("Male")){
                        hederImg.setImageResource(R.mipmap.boyimage);
                        imageProfile.setImageResource(R.mipmap.boyimage);
                        imageToolBar.setImageResource(R.mipmap.boyimage);
                    }else{
                        hederImg.setImageResource(R.mipmap.girlimage);
                        imageProfile.setImageResource(R.mipmap.girlimage);
                        imageToolBar.setImageResource(R.mipmap.girlimage);
                    }
                }
                }else{
                    if(sex.equals("Male")){
                        hederImg.setImageResource(R.mipmap.boyimage);
                        imageProfile.setImageResource(R.mipmap.boyimage);
                        imageToolBar.setImageResource(R.mipmap.boyimage);
                    }else{
                        hederImg.setImageResource(R.mipmap.girlimage);
                        imageProfile.setImageResource(R.mipmap.girlimage);
                        imageToolBar.setImageResource(R.mipmap.girlimage);
                    }
                }

                txtHeder_ID.setText(uniqID);
                textViewYear.setText(age+" Years/"+mstatus);
             }
            } catch (ParseException e) {
                e.printStackTrace();
            }catch (ArrayIndexOutOfBoundsException e){
                e.printStackTrace();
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
            imageProfile.setImageBitmap(result);
            imageToolBar.setImageBitmap(result);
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
//                        Commented by RM 14 oct ===>
//                        if (data.has("mName")) {
//                            if (!data.isNull("mName")) {
//                                mName = data.getString("mName");
//                            }else{
//                                mName="";
//                            }
//                        }else{
//                            mName="";
//                        }
//                      End
//                        Added by RM 14 oct for set MName
                        if (data.has("mNameMor")) {
                            if (!data.isNull("mNameMor")) {
                                mName = data.getString("mNameMor");
                            }else{
                                mName="";
                            }
                        }else{
                            mName="";
                        }
//                   End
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

                v_fathername.setText(fName);
                v_mothername.setText(mName);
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

                if(bElder != null && !bElder.isEmpty()){
                    if(bElder.equals("0")){
                        v_NoelderBro.setText("None");
                    }else{
                        v_NoelderBro.setText(bElder);
                    }
                }else{
                    v_NoelderBro.setText(getResources().getString(R.string.hint_notfill));
                    v_NoelderBro.setTextColor(getResources().getColor(R.color.colormenu));
                }
                if(sElder != null && !sElder.isEmpty()){
                    if(sElder.equals("0")){
                        v_NoelderSis.setText("None");
                    }else{
                        v_NoelderSis.setText(sElder);
                    }
                }else{
                    v_NoelderSis.setText(getResources().getString(R.string.hint_notfill));
                    v_NoelderSis.setTextColor(getResources().getColor(R.color.colormenu));
                }
                if(sYounger != null && !sYounger.isEmpty()){
                    if(sYounger.equals("0")){
                        v_NoYsister.setText("None");
                    }else{
                        v_NoYsister.setText(sYounger);
                    }
                }else{
                    v_NoYsister.setText(getResources().getString(R.string.hint_notfill));
                    v_NoYsister.setTextColor(getResources().getColor(R.color.colormenu));
                }

                if(bYounger != null && !bYounger.isEmpty()){
                    if(bYounger.equals("0")){
                        v_NoYbrother.setText("None");
                    }else{
                        v_NoYbrother.setText(bYounger);
                    }
                }else{
                    v_NoYbrother.setText(getResources().getString(R.string.hint_notfill));
                    v_NoYbrother.setTextColor(getResources().getColor(R.color.colormenu));
                }
                if(bMarried != null && !bMarried.isEmpty()){
                    if(bMarried.equals("0")){
                        v_NobrotherMag.setText("None");
                    }else{
                        v_NobrotherMag.setText(bMarried);
                    }
                }else{
                    v_NobrotherMag.setText(getResources().getString(R.string.hint_notfill));
                    v_NobrotherMag.setTextColor(getResources().getColor(R.color.colormenu));
                }
                if(sMarried != null && !sMarried.isEmpty()){
                    if(sMarried.equals("0")){
                        v_NosisterMag.setText("None");
                    }else{
                        v_NosisterMag.setText(sMarried);
                    }
                }else{
                    v_NosisterMag.setText(getResources().getString(R.string.hint_notfill));
                    v_NosisterMag.setTextColor(getResources().getColor(R.color.colormenu));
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
                            pchild="";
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
            if (EditPageProfile.this.isDestroyed()) {
                return;
            }
            dismissProgressDialog();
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
                if(pchild != null && !pchild.isEmpty()){
                    if(pchild.equals("No")){
                        pchild ="Without Issues";
                        vP_txtchild.setText(pchild);
                    }else if(pchild.equals("Yes")){
                        pchild ="With Issue OK";
                        vP_txtchild.setText(pchild);
                    }else{
                        vP_txtchild.setText(pchild);
                    }

                }else{
                    vP_txtchild.setText(getResources().getString(R.string.hint_notfill));
                    vP_txtchild.setTextColor(getResources().getColor(R.color.colormenu));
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
            pDialog = new ProgressDialog(EditPageProfile.this);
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
    public void reload() {
        final Handler handler = new Handler();
        handler.postDelayed(new Runnable() {
            @Override
            public void run() {
                new Viewmessagedecline1().execute();
                reload();
            }
        }, 12000);
    }
    private class Viewmessagedecline1 extends AsyncTask<Void, Void, Void> {
        @Override
        protected Void doInBackground(Void... voids) {
            try{
                HttpHandler sh = new HttpHandler();
//                uniqID ="AGM269292";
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

                        if (data.has("photo_approval")) {
                            if (!data.isNull("photo_approval")) {
                                photo_approval = data.getString("photo_approval");
                            }else{
                                photo_approval="";
                            }
                        }else{
                            photo_approval="";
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
            try {
            if(userdataID != null && !uniqID.isEmpty()){
                new Profile_ViewFamily1().execute();

                textUserName.setText(uniqID);
                v_txtnames.setText(name);
                v_txtGender.setText(sex);
                textToolBarUserName.setText(uniqID);
                textFileTitle.setText(sub_Caste+"/"+sub_Sect);
                txtmembership.setText("Account Type :  "+membertype);
                profileby.setText(postedby);
                txtlastlogin.setText("Last login  :  "+lastlogin);

                if(dob != null && !dob.isEmpty()){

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

                    if(age != null && !age.isEmpty()){
                        v_txtage.setText(age+" Years, "+second+" Month, "+thered+" Day");
                        v_txtDateOfbirth.setText(thered0+"-"+monthShow1(second0)+"-"+first0);
                    }else{
                        v_txtDateOfbirth.setText(thered0+"-"+monthShow1(second0)+"-"+first0);
                    }
                }else{
                    v_txtage.setText(getResources().getString(R.string.hint_notfill));
                    v_txtage.setTextColor(getResources().getColor(R.color.colormenu));
                    v_txtDateOfbirth.setText(getResources().getString(R.string.hint_notfill));
                    v_txtDateOfbirth.setTextColor(getResources().getColor(R.color.colormenu));
                }
                if(sub_Sect.equals("Other") || sub_Sect.equals("other")){
                    linearSubcaste.setVisibility(VISIBLE);
                }else{
                    linearSubcaste.setVisibility(GONE);
                }
                if(pincode != null && !pincode.isEmpty()){
                    v_txtPincode.setText(pincode);
                }else{
                    v_txtPincode.setText(getResources().getString(R.string.hint_notfill));
                    v_txtPincode.setTextColor(getResources().getColor(R.color.colormenu));
                }
                if(address != null && !address.isEmpty()){
                    v_txtContactAddress.setText(address);
                }else{
                    v_txtContactAddress.setText(getResources().getString(R.string.hint_notfill));
                    v_txtContactAddress.setTextColor(getResources().getColor(R.color.colormenu));
                }
                if(mobile != null && !mobile.isEmpty()){
                    v_txtMobile.setText(mobile);
                }else{
                    v_txtMobile.setText(getResources().getString(R.string.hint_notfill));
                    v_txtMobile.setTextColor(getResources().getColor(R.color.colormenu));
                }
                if(emailID != null && !emailID.isEmpty()){
                    v_txtEmailID.setText(emailID);
                }else{
                    v_txtEmailID.setText(getResources().getString(R.string.hint_notfill));
                    v_txtEmailID.setTextColor(getResources().getColor(R.color.colormenu));
                }
                if(subcaste != null && !subcaste.isEmpty()){
                    v_txtOtherssubsect.setText(subcaste);
                }else{
                    v_txtOtherssubsect.setText(getResources().getString(R.string.hint_notfill));
                    v_txtOtherssubsect.setTextColor(getResources().getColor(R.color.colormenu));
                }
                if(mstatus != null && !mstatus.isEmpty()){
                    v_txtmstatus.setText(mstatus);
                }else{
                    v_txtmstatus.setText(getResources().getString(R.string.hint_notfill));
                    v_txtmstatus.setTextColor(getResources().getColor(R.color.colormenu));
                }
                if(height != null && !height.isEmpty()){
                    v_txtheight.setText(height);
                }else{
                    v_txtheight.setText(getResources().getString(R.string.hint_notfill));
                    v_txtheight.setTextColor(getResources().getColor(R.color.colormenu));
                }
                if(specialcase != null && !specialcase.isEmpty()){
                    v_txtphystatus.setText(specialcase);
                }else{
                    v_txtphystatus.setText(getResources().getString(R.string.hint_notfill));
                    v_txtphystatus.setTextColor(getResources().getColor(R.color.colormenu));
                }
                if(city != null && !state1.isEmpty()){
                    v_livingloc.setText(city+" ("+state1+")");
                }else{
                    v_livingloc.setText(getResources().getString(R.string.hint_notfill));
                    v_livingloc.setTextColor(getResources().getColor(R.color.colormenu));
                }
                if(aboutme != null && !aboutme.isEmpty()){
                    v_aboutme.setText(aboutme);
                }else{
                    v_aboutme.setText(getResources().getString(R.string.hint_notfill));
                    v_aboutme.setTextColor(getResources().getColor(R.color.colormenu));
                }

                if(mtongue != null && !mtongue.isEmpty()){
                    if(other_mtongue != null && !other_mtongue.isEmpty()){
                        v_txtmTone.setText(mtongue+" ("+other_mtongue+")");
                    }else {
                        v_txtmTone.setText(mtongue);
                    }
                }else{
                    v_txtmTone.setText(getResources().getString(R.string.hint_notfill));
                    v_txtmTone.setTextColor(getResources().getColor(R.color.colormenu));
                }
                if(sub_Caste != null && !sub_Caste.isEmpty()){
                    v_txtsubcast.setText(sub_Caste);
                }else{
                    v_txtsubcast.setText(getResources().getString(R.string.hint_notfill));
                    v_txtsubcast.setTextColor(getResources().getColor(R.color.colormenu));
                }
                if(sub_Sect != null && !sub_Sect.isEmpty()){
                    v_txtsubsect.setText(sub_Sect);
                }else{
                    v_txtsubsect.setText(getResources().getString(R.string.hint_notfill));
                    v_txtsubsect.setTextColor(getResources().getColor(R.color.colormenu));
                }

                if(dob != null && !dob.isEmpty()){
                    StringTokenizer tokens = new StringTokenizer(dob, "-");
                    String first = tokens.nextToken();
                    String second = tokens.nextToken();
                    String thered = tokens.nextToken();
                    v_txtDOB.setText(thered+"-"+monthShow1(second)+"-"+first);
                }else{
                    v_txtDOB.setText(getResources().getString(R.string.hint_notfill));
                    v_txtDOB.setTextColor(getResources().getColor(R.color.colormenu));
                }
                if(birthtime != null && !birthtime.isEmpty()){
                    v_txtDOBtime.setText(birthtime);
                }else{
                    v_txtDOBtime.setText(getResources().getString(R.string.hint_notfill));
                    v_txtDOBtime.setTextColor(getResources().getColor(R.color.colormenu));
                }
                if(birthplace != null && !birthplace.isEmpty()){
                    v_txtDOBplace.setText(birthplace);
                }else{
                    v_txtDOBplace.setText(getResources().getString(R.string.hint_notfill));
                    v_txtDOBplace.setTextColor(getResources().getColor(R.color.colormenu));
                }
                if(gotra != null && !gotra.isEmpty()){
                    v_txtgotram.setText(gotra);
                }else{
                    v_txtgotram.setText(getResources().getString(R.string.hint_notfill));
                    v_txtgotram.setTextColor(getResources().getColor(R.color.colormenu));
                }
                if(star != null && !star.isEmpty()){
                    v_txtstar.setText(star);
                }else{
                    v_txtstar.setText(getResources().getString(R.string.hint_notfill));
                    v_txtstar.setTextColor(getResources().getColor(R.color.colormenu));
                }
                if(rasi != null && !rasi.isEmpty()){
                    v_txtrashi.setText(rasi);
                }else{
                    v_txtrashi.setText(getResources().getString(R.string.hint_notfill));
                    v_txtrashi.setTextColor(getResources().getColor(R.color.colormenu));
                }
                if(paada != null && !paada.isEmpty()){
                    v_txtpaada.setText(paada);
                }else{
                    v_txtpaada.setText(getResources().getString(R.string.hint_notfill));
                    v_txtpaada.setTextColor(getResources().getColor(R.color.colormenu));
                }
                if(horoscope != null && !horoscope.isEmpty()){
                    v_txtHoroscope.setText(horoscope);
                }else{
                    v_txtHoroscope.setText(getResources().getString(R.string.hint_notfill));
                    v_txtHoroscope.setTextColor(getResources().getColor(R.color.colormenu));
                }
                if(qualification != null && !qualification.isEmpty()){
                    v_txteduction.setText(qualification);
                }else{
                    v_txteduction.setText(getResources().getString(R.string.hint_notfill));
                    v_txteduction.setTextColor(getResources().getColor(R.color.colormenu));
                }
                if(qdetail != null && !qdetail.isEmpty()){
                    v_txteductionDet.setText(qdetail);
                }else{
                    v_txteductionDet.setText(getResources().getString(R.string.hint_notfill));
                    v_txteductionDet.setTextColor(getResources().getColor(R.color.colormenu));
                }
                if(occupation != null && !occupation.isEmpty()){
                    v_txtoccuption.setText(occupation);
                }else{
                    v_txtoccuption.setText(getResources().getString(R.string.hint_notfill));
                    v_txtoccuption.setTextColor(getResources().getColor(R.color.colormenu));
                }
                if(occudetail != null && !occudetail.isEmpty()){
                    v_txtoccuptionDet.setText(occudetail);
                }else{
                    v_txtoccuptionDet.setText(getResources().getString(R.string.hint_notfill));
                    v_txtoccuptionDet.setTextColor(getResources().getColor(R.color.colormenu));
                }
                if(employedin != null && !employedin.isEmpty()){
                    v_txtEmpIn.setText(employedin);
                }else{
                    v_txtEmpIn.setText(getResources().getString(R.string.hint_notfill));
                    v_txtEmpIn.setTextColor(getResources().getColor(R.color.colormenu));
                }

                if(income != null && !income.isEmpty()){
                    v_txtanuuicome.setText(income);
                }else{
                    v_txtanuuicome.setText(getResources().getString(R.string.hint_notfill));
                    v_txtanuuicome.setTextColor(getResources().getColor(R.color.colormenu));
                }

                if(bodytype != null && !bodytype.isEmpty()){
                    v_txtbodytype.setText(bodytype);
                }else{
                    v_txtbodytype.setText(getResources().getString(R.string.hint_notfill));
                    v_txtbodytype.setTextColor(getResources().getColor(R.color.colormenu));
                }
                if(wt != null && !wt.isEmpty()){
                    v_txtwt.setText(wt);
                }else{
                    v_txtwt.setText(getResources().getString(R.string.hint_notfill));
                    v_txtwt.setTextColor(getResources().getColor(R.color.colormenu));
                }
                if(complexion != null && !complexion.isEmpty()){
                    v_txtcomplesx.setText(complexion);
                }else{
                    v_txtcomplesx.setText(getResources().getString(R.string.hint_notfill));
                    v_txtcomplesx.setTextColor(getResources().getColor(R.color.colormenu));
                }
                if(bloodgroup != null && !bloodgroup.isEmpty()){
                    v_txtboaadgroup.setText(bloodgroup);
                }else{
                    v_txtboaadgroup.setText(getResources().getString(R.string.hint_notfill));
                    v_txtboaadgroup.setTextColor(getResources().getColor(R.color.colormenu));
                }
                if(foodpref != null && !foodpref.isEmpty()){
                    v_txteatingHab.setText(foodpref);
                }else{
                    v_txteatingHab.setText(getResources().getString(R.string.hint_notfill));
                    v_txteatingHab.setTextColor(getResources().getColor(R.color.colormenu));
                }
                if(smoke != null && !smoke.isEmpty()){
                    v_txtsmoke.setText(smoke);
                }else{
                    v_txtsmoke.setText(getResources().getString(R.string.hint_notfill));
                    v_txtsmoke.setTextColor(getResources().getColor(R.color.colormenu));
                }
                if(drink != null && !drink.isEmpty()){
                    v_txtdrink.setText(drink);
                }else{
                    v_txtdrink.setText(getResources().getString(R.string.hint_notfill));
                    v_txtdrink.setTextColor(getResources().getColor(R.color.colormenu));
                }
                if(hobby != null && !hobby.isEmpty()){
                    v_txthobbies.setText(hobby);
                }else{
                    v_txthobbies.setText(getResources().getString(R.string.hint_notfill));
                    v_txthobbies.setTextColor(getResources().getColor(R.color.colormenu));
                }
                if(otherhobby != null && !otherhobby.isEmpty()){
                    v_txtotherhobbies.setText(otherhobby);
                }else{
                    v_txtotherhobbies.setText(getResources().getString(R.string.hint_notfill));
                    v_txtotherhobbies.setTextColor(getResources().getColor(R.color.colormenu));
                }
                if(interests != null && !interests.isEmpty()){
                    v_txtInterests.setText(interests);
                }else{
                    v_txtInterests.setText(getResources().getString(R.string.hint_notfill));
                    v_txtInterests.setTextColor(getResources().getColor(R.color.colormenu));
                }
                if(otherinterest != null && !otherinterest.isEmpty()){
                    v_txtOtherInterest.setText(otherinterest);
                }else{
                    v_txtOtherInterest.setText(getResources().getString(R.string.hint_notfill));
                    v_txtOtherInterest.setTextColor(getResources().getColor(R.color.colormenu));
                }


                if(Citizenship != null && !Citizenship.isEmpty()){
                    v_txtcitizenship.setText(Citizenship);
                }else{
                    v_txtcitizenship.setText(getResources().getString(R.string.hint_notfill));
                    v_txtcitizenship.setTextColor(getResources().getColor(R.color.colormenu));
                }
                if(Country != null && !Country.isEmpty()){
                    v_txtCountry.setText(Country);
                }else{
                    v_txtCountry.setText(getResources().getString(R.string.hint_notfill));
                    v_txtCountry.setTextColor(getResources().getColor(R.color.colormenu));
                }
                if(state1 != null && !state1.isEmpty()){
                    v_txtState.setText(state1);
                }else{
                    v_txtState.setText(getResources().getString(R.string.hint_notfill));
                    v_txtState.setTextColor(getResources().getColor(R.color.colormenu));
                }
                if(city != null && !city.isEmpty()){
                    v_txtcitys.setText(city);
                }else{
                    v_txtcitys.setText(getResources().getString(R.string.hint_notfill));
                    v_txtcitys.setTextColor(getResources().getColor(R.color.colormenu));
                }
                if(rstatus != null && !rstatus.isEmpty()){
                    v_txtrstatus.setText(rstatus);
                }else{
                    v_txtrstatus.setText(getResources().getString(R.string.hint_notfill));
                    v_txtrstatus.setTextColor(getResources().getColor(R.color.colormenu));
                }

//                if(photo_approval.equals("0")){
                    if(photo != null && !photo.isEmpty()){
                        Picasso.with(EditPageProfile.this).load("https://www.anuragamatrimony.com/" + photo).into(imageProfile);
                        Picasso.with(EditPageProfile.this).load("https://www.anuragamatrimony.com/" + photo).into(imageToolBar);
                        Picasso.with(EditPageProfile.this).load("https://www.anuragamatrimony.com/" + photo).into(hederImg);
                    } else {
                        if(sex.equals("Male")){
                            hederImg.setImageResource(R.mipmap.boyimage);
                            imageProfile.setImageResource(R.mipmap.boyimage);
                            imageToolBar.setImageResource(R.mipmap.boyimage);
                        }else{
                            hederImg.setImageResource(R.mipmap.girlimage);
                            imageProfile.setImageResource(R.mipmap.girlimage);
                            imageToolBar.setImageResource(R.mipmap.girlimage);
                        }
                    }
//                }else{
//                    if(sex.equals("Male")){
//                        hederImg.setImageResource(R.mipmap.boyimage);
//                        imageProfile.setImageResource(R.mipmap.boyimage);
//                        imageToolBar.setImageResource(R.mipmap.boyimage);
//                    }else{
//                        hederImg.setImageResource(R.mipmap.girlimage);
//                        imageProfile.setImageResource(R.mipmap.girlimage);
//                        imageToolBar.setImageResource(R.mipmap.girlimage);
//                    }
//                }

                txtHeder_ID.setText(uniqID);
                textViewYear.setText(age+" Years/"+mstatus);
            }
            } catch (ParseException e) {
                e.printStackTrace();
            }catch (ArrayIndexOutOfBoundsException e){
                e.printStackTrace();
            }catch (Exception e){
                e.printStackTrace();
            }
        }
    }

    private class Profile_ViewFamily1 extends AsyncTask<Void, Void, Void> {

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
//                        Commented by RM 14 oct ===>
//                        if (data.has("mName")) {
//                            if (!data.isNull("mName")) {
//                                mName = data.getString("mName");
//                            }else{
//                                mName="";
//                            }
//                        }else{
//                            mName="";
//                        }
//                        End
//                        Added by Rm 14 oct ===>
                        if (data.has("mNameMor")) {
                            if (!data.isNull("mNameMor")) {
                                mName = data.getString("mNameMor");
                            }else{
                                mName="";
                            }
                        }else{
                            mName="";
                        }
//                        End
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

            new Profile_Viewpatner1().execute();
            if(familyId != null && !familyId.isEmpty()){

                v_fathername.setText(fName);
                v_mothername.setText(mName);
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

                if(bElder != null && !bElder.isEmpty()){
                    if(bElder.equals("0")){
                        v_NoelderBro.setText("None");
                    }else{
                        v_NoelderBro.setText(bElder);
                    }
                }else{
                    v_NoelderBro.setText(getResources().getString(R.string.hint_notfill));
                    v_NoelderBro.setTextColor(getResources().getColor(R.color.colormenu));
                }
                if(sElder != null && !sElder.isEmpty()){
                    if(sElder.equals("0")){
                        v_NoelderSis.setText("None");
                    }else{
                        v_NoelderSis.setText(sElder);
                    }
                }else{
                    v_NoelderSis.setText(getResources().getString(R.string.hint_notfill));
                    v_NoelderSis.setTextColor(getResources().getColor(R.color.colormenu));
                }
                if(sYounger != null && !sYounger.isEmpty()){
                    if(sYounger.equals("0")){
                        v_NoYsister.setText("None");
                    }else{
                        v_NoYsister.setText(sYounger);
                    }
                }else{
                    v_NoYsister.setText(getResources().getString(R.string.hint_notfill));
                    v_NoYsister.setTextColor(getResources().getColor(R.color.colormenu));
                }

                if(bYounger != null && !bYounger.isEmpty()){
                    if(bYounger.equals("0")){
                        v_NoYbrother.setText("None");
                    }else{
                        v_NoYbrother.setText(bYounger);
                    }
                }else{
                    v_NoYbrother.setText(getResources().getString(R.string.hint_notfill));
                    v_NoYbrother.setTextColor(getResources().getColor(R.color.colormenu));
                }
                if(bMarried != null && !bMarried.isEmpty()){
                    if(bMarried.equals("0")){
                        v_NobrotherMag.setText("None");
                    }else{
                        v_NobrotherMag.setText(bMarried);
                    }
                }else{
                    v_NobrotherMag.setText(getResources().getString(R.string.hint_notfill));
                    v_NobrotherMag.setTextColor(getResources().getColor(R.color.colormenu));
                }
                if(sMarried != null && !sMarried.isEmpty()){
                    if(sMarried.equals("0")){
                        v_NosisterMag.setText("None");
                    }else{
                        v_NosisterMag.setText(sMarried);
                    }
                }else{
                    v_NosisterMag.setText(getResources().getString(R.string.hint_notfill));
                    v_NosisterMag.setTextColor(getResources().getColor(R.color.colormenu));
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
    private class Profile_Viewpatner1 extends AsyncTask<Void, Void, Void> {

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
                            pchild="";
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
                if(pchild != null && !pchild.isEmpty()){
                    if(pchild.equals("No")){
                        pchild ="Without Issues";
                        vP_txtchild.setText(pchild);
                    }else if(pchild.equals("Yes")){
                        pchild ="With Issue OK";
                        vP_txtchild.setText(pchild);
                    }else{
                        vP_txtchild.setText(pchild);
                    }

                }else{
                    vP_txtchild.setText(getResources().getString(R.string.hint_notfill));
                    vP_txtchild.setTextColor(getResources().getColor(R.color.colormenu));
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

}