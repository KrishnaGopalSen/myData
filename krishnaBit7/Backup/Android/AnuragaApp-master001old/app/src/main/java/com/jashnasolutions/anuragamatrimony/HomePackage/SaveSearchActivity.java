package com.jashnasolutions.anuragamatrimony.HomePackage;

import android.annotation.SuppressLint;
import android.app.ProgressDialog;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.os.AsyncTask;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import androidx.annotation.RequiresApi;
import com.google.android.material.appbar.AppBarLayout;
import com.google.android.material.navigation.NavigationView;
import com.google.android.material.snackbar.Snackbar;
import androidx.core.view.GravityCompat;
import androidx.core.view.MenuItemCompat;
import androidx.drawerlayout.widget.DrawerLayout;
import androidx.appcompat.app.ActionBarDrawerToggle;
import androidx.appcompat.app.AppCompatActivity;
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
import android.widget.Toast;

import com.jashnasolutions.anuragamatrimony.Adpterpackage.SerachResultAdpter2;
import com.jashnasolutions.anuragamatrimony.EditProfilePackage.DeleteMyProfileActivity;
import com.jashnasolutions.anuragamatrimony.EditProfilePackage.EditChangePassword;
import com.jashnasolutions.anuragamatrimony.EditProfilePackage.EditHoroscopeDetails;
import com.jashnasolutions.anuragamatrimony.EditProfilePackage.EditManageDocument;
import com.jashnasolutions.anuragamatrimony.EditProfilePackage.MymembershipActivity;
import com.jashnasolutions.anuragamatrimony.EditProfilePackage.MymembershipPaidActivity;
import com.jashnasolutions.anuragamatrimony.EditProfilePackage.NewMyMembershipActivity;
import com.jashnasolutions.anuragamatrimony.EditProfilePackage.PhotoUploadActivity;
import com.jashnasolutions.anuragamatrimony.HelperClass.CircleImageView;
import com.jashnasolutions.anuragamatrimony.HelperClass.Constantss;
import com.jashnasolutions.anuragamatrimony.HelperClass.HttpHandler;
import com.jashnasolutions.anuragamatrimony.HelperClass.JSONParser;
import com.jashnasolutions.anuragamatrimony.HelperClass.USERDATALogOut;
import com.jashnasolutions.anuragamatrimony.LoginPackage.LoginActivity;
import com.jashnasolutions.anuragamatrimony.R;

import org.apache.http.NameValuePair;
import org.apache.http.message.BasicNameValuePair;
import org.json.JSONArray;
import org.json.JSONObject;
import org.json.JSONTokener;

import java.io.InputStream;
import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.List;

import static android.content.ContentValues.TAG;

public class SaveSearchActivity extends AppCompatActivity
        implements NavigationView.OnNavigationItemSelectedListener {

    private AppBarLayout mAppBarLayout;
    private Toolbar mToolbar;
    private DrawerLayout drawer;
    private ActionBarDrawerToggle toggle;
    private NavigationView navigationView;

    private String uniqID,userdataID,dop,membertype,lastlogin,sub_Caste,mtongue,sub_Sect,emailID,name,age,sex,mstatus;
    private String photo,photo1,photo2,dob;
    private String uSsex="",uSpage="1",suSex,photo_approval;
    String numcouunt = "";

    private Snackbar snackbar;
    private ProgressDialog pDialog;
    SharedPreferences pref;
    SharedPreferences.Editor editor;
    JSONParser jsonParserc = new JSONParser();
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
    private ArrayList<String> sR_intrested= new ArrayList<String>();//Added by VN 22-june for new requirement to interested or not
    private ArrayList<String> sR_blocksta= new ArrayList<String>();//Added sR_blocksta By VN 17July23 for showing if profile is BLOCKED
    private RecyclerView recycler_viewResult;
    private RecyclerView.LayoutManager mLayoutManagerviewResult;
    private RecyclerView.Adapter mAdapterviewResult;


    private Button btnLoadMore,btnLoadMore1;
    private Button btn1;
    int sizes1,sizes2 = 1;


    private CircleImageView hederImg;
    private View hView;
    private TextView txtHeder_ID,textViewYear,textViewYear1,txttotalno,txtpages;
    private String nextP;
    private EditText enter_page;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_saveserachresult);
        mToolbar = (Toolbar) findViewById(R.id.mainToolbar);
        setSupportActionBar(mToolbar);

        pref = SaveSearchActivity.this.getSharedPreferences("LoginDetails", Context.MODE_PRIVATE);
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
        btn1 =(Button)findViewById(R.id.btn1);
        enter_page= findViewById(R.id.enter_page);
//        btn2 =(Button)findViewById(R.id.btn2);
//        btn3 =(Button)findViewById(R.id.btn3);

        recycler_viewResult.setHasFixedSize(true);
        mLayoutManagerviewResult = new LinearLayoutManager(SaveSearchActivity.this, LinearLayoutManager.VERTICAL, false);
        recycler_viewResult.setLayoutManager(mLayoutManagerviewResult);

        btnLoadMore.setVisibility(btnLoadMore.VISIBLE);
        btnLoadMore1.setVisibility(btnLoadMore1.VISIBLE);
        btn1.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View arg0) {
                doTheAutoRefresh();
                uSpage = enter_page.getText().toString().trim();
                int page1 = Integer.parseInt(uSpage);
                uSpage = String.valueOf(page1);
                if(uSpage != null && !uSpage.isEmpty()){
//                    Corrected by VN for goto
                    sizes2 =0;
                    sizes2 = ((page1 - 1 ) * 10) +1;
                    if(page1 == 1)
                        sizes1 = page1 ;
                    else
                        sizes1 = page1 * 10;
//                    ends..
                     new CreateSearchResult1().execute();
                }else {
                    uSpage = enter_page.getText().toString().trim();
                    new CreateSearchResult1().execute();
                }
            }
        });
//        btn2.setOnClickListener(new View.OnClickListener() {
//            @Override
//            public void onClick(View arg0) {
//                doTheAutoRefresh();
//                uSpage="2";
//                int page1 = Integer.parseInt(uSpage);
//                uSpage = String.valueOf(page1);
//                if(uSpage != null && !uSpage.isEmpty()){
//                    new CreateSearchResult1().execute();
//                }else {
//                    uSpage="2";
//                    new CreateSearchResult1().execute();
//                }
//            }
//        });
//        btn3.setOnClickListener(new View.OnClickListener() {
//            @Override
//            public void onClick(View arg0) {
//                doTheAutoRefresh();
//                uSpage="3";
//                int page1 = Integer.parseInt(uSpage);
//                uSpage = String.valueOf(page1);
//                if(uSpage != null && !uSpage.isEmpty()){
//                    new CreateSearchResult1().execute();
//                }else {
//                    uSpage="3";
//                    new CreateSearchResult1().execute();
//                }
//            }
//        });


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
                    new CreateSearchResult1().execute();
                }else {
                    uSpage="1";
                    new CreateSearchResult1().execute();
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
                    new CreateSearchResult1().execute();
                }else {
                    if(uSpage != null && !uSpage.isEmpty()){
                        new CreateSearchResult1().execute();
                    }else {
                        uSpage="1";
                        new CreateSearchResult1().execute();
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

//Added uSpage to return the view profile back to same page no.
        uSpage = getIntent().getStringExtra("page");
        if(uSpage==null || uSpage.isEmpty()){
            uSpage = "1";
        }else{
            sizes1 = (Integer.parseInt(uSpage) )* 10 ;
            Log.e( "intent Size1: ", String.valueOf(sizes1));
            sizes2 = (Integer.parseInt(uSpage) - 1)* 10  + 1;
            int lastRecCnt = ((Integer.parseInt(uSpage) - 1)* 10) + (Integer.parseInt(Constantss.numcount)%10);
            Log.e( "lastRecCnt: ", String.valueOf(lastRecCnt));
            if (Integer.parseInt(Constantss.numcount)==lastRecCnt){
                Log.e("Constantss.numcount: ", Constantss.numcount);
                sizes1 = (Integer.parseInt(Constantss.numcount));
            }
        }
//        Ends..
    }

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
//            Added by VN 23-june
            Intent intents = new Intent(getApplicationContext(), SaveSearchActivity.class);
            startActivity(intents);
//ends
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
            pDialog = new ProgressDialog(SaveSearchActivity.this);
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

           new CreateSearchResult().execute();
            if(userdataID != null && membertype != null && !membertype.isEmpty()){

                if(photo != null && !photo.isEmpty()){
                   // Picasso.with(SaveSearchActivity.this).load("https://www.anuragamatrimony.com/" + photo).into(hederImg);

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
                sR_photo_protect.clear();
                sR_intrested.clear();//Added by VN 22-jun for new logic interested/not
                sR_blocksta.clear();//Added sR_blocksta By VN 17July23 for showing if profile is BLOCKED

                pref = SaveSearchActivity.this.getSharedPreferences("LoginDetails", Context.MODE_PRIVATE);
                editor = pref.edit();
                String uniqIDs = pref.getString("uniq_ID", null);

                String url_01 ="https://www.anuragamatrimony.com/json/pages/savesearchlink.php";
                List<NameValuePair> params = new ArrayList<NameValuePair>();
                params.add(new BasicNameValuePair("uniqID", uniqIDs.toString().trim()));
                params.add(new BasicNameValuePair("page", uSpage.toString().trim()));
                JSONObject json = jsonParserc.makeHttpRequest( url_01,"POST", params);
                Log.d("Create Response", json.toString());
                Log.e("MySavedSearch", json.toString());

                if (json != null) {
                    String addcont =json.getString("savesearchlink");
                    Object jsonResult = new JSONTokener(addcont).nextValue();
                    if(jsonResult instanceof JSONObject){
                        JSONObject jsonObj5 = new JSONObject(addcont);
                        Log.e("mySavesearch json", jsonObj5.toString());
//                        Log.d("jsonObj5", jsonObj5.toString());
                        if (jsonObj5.has("rowcount")) {
                            if (!jsonObj5.isNull("rowcount")) {
                                numcouunt = jsonObj5.getString("rowcount");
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
////                        Added by VN 22-june for new logic interested/not
//                        String intrested = "";
//                        if (jsonObj5.has("intrested")) {
//                            if (!jsonObj5.isNull("intrested")) {
//                                intrested = jsonObj5.getString("intrested");
//                            }
//                        }
////                        ends..

//                  above commented n bellow  Added by RM 17 oct for ignore profile==>
                        String intrested = "";
                        if (jsonObj5.has("ignorepro")) {
                            if (!jsonObj5.isNull("ignorepro")) {
                                intrested = jsonObj5.getString("ignorepro");
                            }
                        }
//                        ends..
                        //Added sR_blocksta By VN 17July23 for showing if profile is BLOCKED
                        String blocksta = "";
                        if (jsonObj5.has("block")) {
                            if (!jsonObj5.isNull("block")) {
                                blocksta = jsonObj5.getString("block");
                            }
                        }
//                        end..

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
                        sR_intrested.add(intrested);//Added by VN 22-june for new logic interested/not
                        sR_blocksta.add(blocksta);//Added sR_blocksta By VN 17July23 for showing if profile is BLOCKED


                    }else {
                        JSONArray rel = json.getJSONArray("savesearchlink");
                        for (int i = 0; i < rel.length(); i++) {
                            JSONObject jsonObj5 = rel.getJSONObject(i);

                            if (jsonObj5.has("rowcount")) {
                                if (!jsonObj5.isNull("rowcount")) {
                                    numcouunt = jsonObj5.getString("rowcount");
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
//                            added by VN 22-june for new logic interested/not
//                            String intrested = "";
//                            if (jsonObj5.has("intrested")) {
//                                if (!jsonObj5.isNull("intrested")) {
//                                    intrested = jsonObj5.getString("intrested");
//                                }
//                            }
//                            Above Commented n bellow added by RM 17 oct 22 for ignore profile ===>
                            String intrested = "";
                            if (jsonObj5.has("ignorepro")) {
                                if (!jsonObj5.isNull("ignorepro")) {
                                    intrested = jsonObj5.getString("ignorepro");
                                }
                            }
//                            End 17 oct <===
//                            ends..
//Added sR_blocksta By VN 17July23 for showing if profile is BLOCKED
                            String blocksta = "";
                            if (jsonObj5.has("block")) {
                                if (!jsonObj5.isNull("block")) {
                                    blocksta = jsonObj5.getString("block");
                                }
                            }
//                            End..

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
                            sR_intrested.add(intrested);//Added by VN 22-june for new logic interested/not
                            sR_blocksta.add(blocksta);//Added sR_blocksta By VN 17July23 for showing if profile is BLOCKED

                        }
                    }

                } else {
                    //Added by VN 28Aug23 if no saved search found then call advance serach
                    Intent intent = new Intent(getApplicationContext(),SearchActivity.class);
                    startActivity(intent);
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
            if (SaveSearchActivity.this.isDestroyed()) {
                return;
            }
            dismissProgressDialog();
            int sizes = sR_userdataID.size();
            if(sex.equals("Male")){
                uSsex ="Female";
            }else{
                uSsex ="Male";
            }
            if(sR_userdataID != null && !sR_userdataID.isEmpty()){
                btnLoadMore1.setVisibility(btnLoadMore1.VISIBLE);
                btnLoadMore.setVisibility(btnLoadMore.VISIBLE);
                recycler_viewResult.getLayoutManager().scrollToPosition(0);

                int sizes01 = sR_userdataID.size();
                if(uSpage.equals("1")){
                    sizes1 = sizes01;
                    txtpages.setText("Showing  : "+sizes2+"  To "+String.valueOf(sizes01));
                }else{
//                    sizes1 = sizes1 + sizes01;Corrected for Go to page no. logic
                    txtpages.setText("Showing  : "+sizes2+"  To "+String.valueOf(sizes1));
                }

                txttotalno.setText("Matching Profiles  :  "+numcouunt);
                for(int i=0;i<sR_uniqID.size();i++){
                    Log.e("BlockProfile: ",sR_uniqID.get(i)+ "--" +sR_blocksta.get(i));
                }
//Added by VN 22-june for new logic interested/not
//                commenetd for above reason
                //                mAdapterviewResult = new SerachResultAdpter(SaveSearchActivity.this,sR_userdataID,sR_uniqID,sR_mstatus,sR_age,sR_dob,sR_religion,sR_caste,sR_gotra,sR_star,
//                        sR_height,sR_qualification,sR_country,sR_state1,sR_city,sR_lastlogin,sR_photo,sR_photo1,sR_photo2,sR_child,sR_expsta,sR_smssta,sR_vconsta,sR_srtpro,sR_photo_protect,uSsex);
        Log.e("Sr_interested", String.valueOf(sR_intrested));
                Constantss.numcount = numcouunt;//Added numcount and uSpage to return to same page after view profile
                mAdapterviewResult = new SerachResultAdpter2(SaveSearchActivity.this,sR_userdataID,sR_uniqID,sR_mstatus,sR_age,sR_dob,sR_religion,sR_caste,sR_gotra,sR_star,
                        sR_height,sR_qualification,sR_country,sR_state1,sR_city,sR_lastlogin,sR_photo,sR_photo1,sR_photo2,sR_child,sR_expsta,sR_smssta,sR_vconsta,sR_srtpro
                        ,sR_photo_protect,uSsex,sR_intrested,sR_blocksta,uSpage);//Added sR_blocksta By VN 17July23 for showing if profile is BLOCKED
//                ends
                recycler_viewResult.setAdapter(mAdapterviewResult);
            }else{
                onBackPressed();
                finish();
                Toast.makeText(getApplicationContext(),"No Profile ..!!",Toast.LENGTH_LONG).show();
            }

        }
    }
    private class CreateSearchResult1 extends AsyncTask<Void, Void, Void> {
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
                sR_photo_protect.clear();
                sR_intrested.clear();//Added by VN 22-june for new logic interested/not
                sR_blocksta.clear();//Added sR_blocksta By VN 17July23 for showing if profile is BLOCKED

                pref = SaveSearchActivity.this.getSharedPreferences("LoginDetails", Context.MODE_PRIVATE);
                editor = pref.edit();
                String uniqIDs = pref.getString("uniq_ID", null);


                String url_01 ="https://www.anuragamatrimony.com/json/pages/savesearchlink.php";
                List<NameValuePair> params = new ArrayList<NameValuePair>();
                params.add(new BasicNameValuePair("uniqID", uniqIDs.toString().trim()));
                params.add(new BasicNameValuePair("page", uSpage.toString().trim()));
                JSONObject json = jsonParserc.makeHttpRequest( url_01,"POST", params);
                Log.d("Create Response", json.toString());
                if (json != null) {
                    String addcont =json.getString("savesearchlink");
                    Object jsonResult = new JSONTokener(addcont).nextValue();
                    if(jsonResult instanceof JSONObject){
                        JSONObject jsonObj5 = new JSONObject(addcont);
                        Log.e("mySavesearch json", jsonObj5.toString());

                        if (jsonObj5.has("rowcount")) {
                            if (!jsonObj5.isNull("rowcount")) {
                                numcouunt = jsonObj5.getString("rowcount");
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
////                        Added by VN 22-june for new logic interested/not
//                        String intrested = "";
//                        if (jsonObj5.has("intrested")) {
//                            if (!jsonObj5.isNull("intrested")) {
//                                intrested = jsonObj5.getString("intrested");
//                            }
//                        }
////ends..

//                    Above commented n bellow Added by RN 17 oct for ignore profile ===>
                        String intrested = "";
                        if (jsonObj5.has("ignorepro")) {
                            if (!jsonObj5.isNull("ignorepro")) {
                                intrested = jsonObj5.getString("ignorepro");
                            }
                        }
//ends..
                        //Added sR_blocksta By VN 17July23 for showing if profile is BLOCKED
                        String blocksta = "";
                        if (jsonObj5.has("block")) {
                            if (!jsonObj5.isNull("block")) {
                                blocksta = jsonObj5.getString("block");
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
                        sR_intrested.add(intrested);//Added by VN 22-june for new logic interested/not
                        sR_blocksta.add(blocksta);//Added sR_blocksta By VN 17July23 for showing if profile is BLOCKED


                    }else {
                        JSONArray rel = json.getJSONArray("savesearchlink");
                        for (int i = 0; i < rel.length(); i++) {
                            JSONObject jsonObj5 = rel.getJSONObject(i);

                            if (jsonObj5.has("rowcount")) {
                                if (!jsonObj5.isNull("rowcount")) {
                                    numcouunt = jsonObj5.getString("rowcount");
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
////                            Added by VN 22-june for new logic interested/not
//                            String intrested = "";
//                            if (jsonObj5.has("intrested")) {
//                                if (!jsonObj5.isNull("intrested")) {
//                                    intrested = jsonObj5.getString("intrested");
//                                }
//                            }
////ends..

//                       above commentd n bellow Added by RM 17 oct for ignore profile===>
                            String intrested = "";
                            if (jsonObj5.has("ignorepro")) {
                                if (!jsonObj5.isNull("ignorepro")) {
                                    intrested = jsonObj5.getString("ignorepro");
                                }
                            }
//ends..
                            //Added sR_blocksta By VN 17July23 for showing if profile is BLOCKED
                            String blocksta = "";
                            if (jsonObj5.has("block")) {
                                if (!jsonObj5.isNull("block")) {
                                    blocksta = jsonObj5.getString("block");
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
                            sR_intrested.add(intrested);//Added by VN 22-june for new logic interested/not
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
            if (SaveSearchActivity.this.isDestroyed()) {
                return;
            }
            dismissProgressDialog();
            int sizes = sR_userdataID.size();
            if(sex.equals("Male")){
                uSsex ="Female";
            }else{
                uSsex ="Male";
            }

//            if(sR_userdataID != null && !sR_userdataID.isEmpty()){
//                int  sizes01 = sR_userdataID.size();
//                if(nextP != null && !nextP.isEmpty()) {
//                    if(nextP.equals("Next")){
//                        if(uSpage.equals("1")){
//                            sizes1 = sizes01;
//                            txtpages.setText("Showing  : "+sizes2+"  To "+String.valueOf(sizes01));
//                        }else{
//                            sizes1 = sizes1 + sizes01;
//                            txtpages.setText("Showing  : "+sizes2+"  To "+String.valueOf(sizes1));
//                        }
//                    }else if(nextP.equals("Pext")){
//                        if(uSpage.equals("1")){
//                            sizes2 = 1;
//                            txtpages.setText("Showing  : "+sizes2+"  To "+String.valueOf(sizes01));
//                        }else{
//                            sizes1 = sizes1 - sizes01;
//                            sizes2 = sizes2 - sizes01;
//                            txtpages.setText("Showing  : "+sizes2+"  To "+String.valueOf(sizes1));
//                        }
//                    }
//                }else{
//                    if(uSpage.equals("1")){
//                        sizes1 = sizes01;
//                        txtpages.setText("Showing  : "+sizes2+"  To "+String.valueOf(sizes01));
//                    }else{
//                        sizes1 = sizes1 + sizes01;
//                        txtpages.setText("Showing  : "+sizes2+"  To "+String.valueOf(sizes1));
//                    }
//                }
//
//                btnLoadMore1.setVisibility(btnLoadMore1.VISIBLE);
//                btnLoadMore.setVisibility(btnLoadMore.VISIBLE);
//                recycler_viewResult.getLayoutManager().scrollToPosition(0);
//
//
//                txttotalno.setText("Matching Profiles  :  "+numcouunt);
//                mAdapterviewResult = new SerachResultAdpter(SaveSearchActivity.this,sR_userdataID,sR_uniqID,sR_mstatus,sR_age,sR_dob,sR_religion,sR_caste,sR_gotra,sR_star,
//                        sR_height,sR_qualification,sR_country,sR_state1,sR_city,sR_lastlogin,sR_photo,sR_photo1,sR_photo2,sR_child,sR_expsta,sR_smssta,sR_vconsta,sR_srtpro,sR_photo_protect,uSsex);
//                recycler_viewResult.setAdapter(mAdapterviewResult);
//            }

            if(sR_userdataID != null && !sR_userdataID.isEmpty()){
                int  sizes01 = sR_userdataID.size();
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
                            sizes2 = sizes2 - 1;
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

//                        sizes1 = sizes1 + sizes01;Corrected for Go to page no. logic
                        txtpages.setText("Showing  : "+sizes2+"  To "+String.valueOf(sizes1));
                    }
                }

                btnLoadMore1.setVisibility(btnLoadMore1.VISIBLE);
                btnLoadMore.setVisibility(btnLoadMore.VISIBLE);
                //Commented By VN 4-jan-23 to correct the scrollposition
//                recycler_viewResult.getLayoutManager().scrollToPosition(1);
                recycler_viewResult.getLayoutManager().scrollToPosition(0);
                //ends..


                txttotalno.setText("Matching Profiles  :  "+numcouunt);
                Constantss.numcount = numcouunt;//Added numcount nad uSpage for returning to same page after viewprofile
//                Added and commented by VN 22-june for new logic interested/not
//                mAdapterviewResult = new SerachResultAdpter(SaveSearchActivity.this,sR_userdataID,sR_uniqID,sR_mstatus,sR_age,sR_dob,sR_religion,sR_caste,sR_gotra,sR_star,
//                        sR_height,sR_qualification,sR_country,sR_state1,sR_city,sR_lastlogin,sR_photo,sR_photo1,sR_photo2,sR_child,sR_expsta,sR_smssta,sR_vconsta,sR_srtpro,sR_photo_protect,uSsex);
                mAdapterviewResult = new SerachResultAdpter2(SaveSearchActivity.this,sR_userdataID,sR_uniqID,sR_mstatus,sR_age,sR_dob,sR_religion,sR_caste,sR_gotra,sR_star,
                        sR_height,sR_qualification,sR_country,sR_state1,sR_city,sR_lastlogin,sR_photo,sR_photo1,sR_photo2,sR_child,sR_expsta,sR_smssta,sR_vconsta,sR_srtpro,
                        sR_photo_protect,uSsex,sR_intrested, sR_blocksta,uSpage);
                Log.e("Shortlist", String.valueOf(sR_intrested));//Added sR_blocksta By VN 17July23 for showing if profile is BLOCKED
//                ends..
                recycler_viewResult.setAdapter(mAdapterviewResult);
            }

            else{

            }

        }
    }

}