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
import android.text.Html;
import android.util.Log;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;

import com.jashnasolutions.anuragamatrimony.Adpterpackage.ViewContactResultAdpter;
import com.jashnasolutions.anuragamatrimony.EditProfilePackage.DeleteMyProfileActivity;
import com.jashnasolutions.anuragamatrimony.EditProfilePackage.EditChangePassword;
import com.jashnasolutions.anuragamatrimony.EditProfilePackage.EditHoroscopeDetails;
import com.jashnasolutions.anuragamatrimony.EditProfilePackage.EditManageDocument;
import com.jashnasolutions.anuragamatrimony.EditProfilePackage.MymembershipActivity;
import com.jashnasolutions.anuragamatrimony.EditProfilePackage.MymembershipPaidActivity;
import com.jashnasolutions.anuragamatrimony.EditProfilePackage.NewMyMembershipActivity;
import com.jashnasolutions.anuragamatrimony.EditProfilePackage.PhotoUploadActivity;
import com.jashnasolutions.anuragamatrimony.HelperClass.CircleImageView;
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

public class ViewContactActivity extends AppCompatActivity
        implements NavigationView.OnNavigationItemSelectedListener {

    private AppBarLayout mAppBarLayout;
    private Toolbar mToolbar;
    private DrawerLayout drawer;
    private ActionBarDrawerToggle toggle;
    private NavigationView navigationView;

    private String uniqID,userdataID,dop,membertype,lastlogin,sub_Caste,mtongue,sub_Sect,emailID,name,age,sex;
    private String photo,photo1,photo2,dob,uSpage="1",mstatus,photo_approval,useruniqID,count,message;

    private Snackbar snackbar;
    private ProgressDialog pDialog;
    SharedPreferences pref;
    SharedPreferences.Editor editor;
    JSONParser jsonParserc = new JSONParser();
    private final Handler handler = new Handler();


    private RecyclerView recycler_viewResult;
    private RecyclerView.LayoutManager mLayoutManagerviewResult;
    private RecyclerView.Adapter mAdapterviewResult;
    private RecyclerView.Adapter mAdapterviewResult1;
    private RecyclerView recycler_viewResul1;

    private ArrayList<String> v_proid= new ArrayList<String>();
    private ArrayList<String> v_proid1= new ArrayList<String>();
    private ArrayList<String> v_sex= new ArrayList<String>();
    private ArrayList<String> v_name= new ArrayList<String>();
    private ArrayList<String> v_age= new ArrayList<String>();
    private ArrayList<String> v_caste= new ArrayList<String>();
    private ArrayList<String> v_location= new ArrayList<String>();
    private ArrayList<String> v_photo= new ArrayList<String>();
    private ArrayList<String> v_photo1= new ArrayList<String>();
    private ArrayList<String> v_address= new ArrayList<String>();
    private ArrayList<String> v_phone= new ArrayList<String>();
    private ArrayList<String> v_Cdate1= new ArrayList<String>();
    private ArrayList<String> v_fname= new ArrayList<String>();
    private ArrayList<String> v_mname= new ArrayList<String>();
    private ArrayList<String> v_mobile= new ArrayList<String>();
    private ArrayList<String> v_emailID= new ArrayList<String>();
    private ArrayList<String> v_contactID= new ArrayList<String>();
    private ArrayList<String> arr_profileper1= new ArrayList<String>();


    private CircleImageView hederImg;
    private View hView;
    private TextView txtHeder_ID,textViewYear,textViewYear1,txtCurrent;
    Button btnPrevious;
    LinearLayout lin;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_viewcontact);
        mToolbar = (Toolbar) findViewById(R.id.mainToolbar);
        setSupportActionBar(mToolbar);

        pref = ViewContactActivity.this.getSharedPreferences("LoginDetails", Context.MODE_PRIVATE);
        editor = pref.edit();
        uniqID = pref.getString("uniq_ID", null);
        if(uniqID != null && !uniqID.isEmpty()){
            new Profile_View().execute();
            new CreateSearchResult1().execute();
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
        hView =  navigationView.getHeaderView(0);
        txtHeder_ID =(TextView)hView.findViewById(R.id.txtHeder_ID);
        textViewYear =(TextView)hView.findViewById(R.id.textViewYear);
        textViewYear1 =(TextView)hView.findViewById(R.id.textViewYear1);
        btnPrevious =(Button) findViewById(R.id.btnPrevious);
        hederImg  =(CircleImageView)hView.findViewById(R.id.hederImg);
        txtCurrent =(TextView)findViewById(R.id.txtCurrent);
        lin =(LinearLayout) findViewById(R.id.lin);



        recycler_viewResult =(RecyclerView)findViewById(R.id.recycler_viewResult);

        recycler_viewResult.setHasFixedSize(true);
        mLayoutManagerviewResult = new LinearLayoutManager(ViewContactActivity.this, LinearLayoutManager.VERTICAL, false);
        recycler_viewResult.setLayoutManager(mLayoutManagerviewResult);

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
        lin.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                try {
                    Intent ints = new Intent(getApplicationContext(), ViewContactActivity1.class);
                    startActivity(ints);
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        });
//        Added on 20-june By VN to call previous contacts on click of text button -Starts
        btnPrevious.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                try {
                    Intent ints = new Intent(getApplicationContext(), ViewContactActivity1.class);
                    startActivity(ints);
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        });
//        Ends..





        TextView viewData1 = (TextView) MenuItemCompat.getActionView(navigationView.getMenu().findItem(R.id.menu_memb));
        viewData1.setText(" Manage My Forms");
        TextView viewData = (TextView) MenuItemCompat.getActionView(navigationView.getMenu().findItem(R.id.menu_task));
        viewData.setText(" My Tasks");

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
//            Intent intents = new Intent(getApplicationContext(), ShortlistedProfilesActivity.class);
//            startActivity(intents);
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
//            Intent intents = new Intent(getApplicationContext(), ViewContactActivity.class);
//            startActivity(intents);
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
            pDialog = new ProgressDialog(ViewContactActivity.this);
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

            if(userdataID != null && membertype != null && !membertype.isEmpty()){
                new CreateSearchResult().execute();
                if(photo_approval.equals("0")){
                    if(photo != null && !photo.isEmpty()){
                        // Picasso.with(ViewContactActivity.this).load("https://www.anuragamatrimony.com/" + photo).into(hederImg);
                        String uri = "https://www.anuragamatrimony.com/" + photo.trim();
                        new DownloadImageTask().execute(uri);
                    }else {
                        if(sex.equals("Male")){
                            hederImg.setImageResource(R.mipmap.boyimage);
                        }else{
                            hederImg.setImageResource(R.mipmap.girlimage);
                        }
                    }
                }else{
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

    private class CreateSearchResult1 extends AsyncTask<Void, Void, Void> {
        @Override
        protected void onPreExecute() {
            super.onPreExecute();
            showProgressDialog();
        }
        @Override
        protected Void doInBackground(Void... voids) {
            try{

                HttpHandler sh = new HttpHandler();
                pref = ViewContactActivity.this.getSharedPreferences("LoginDetails", Context.MODE_PRIVATE);
                String uniqIDs = pref.getString("uniq_ID", null);
                editor = pref.edit();
                String url_01 = "https://www.anuragamatrimony.com/json/pages/previouscontactlist.php?uniqID="+uniqIDs+"&page="+uSpage;
                String  jsonStr = sh.makeServiceCall(url_01);
                Log.d("Create Response", jsonStr.toString());
                JSONObject jsonObj = new JSONObject(jsonStr);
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
            if (ViewContactActivity.this.isDestroyed()) {
                return;
            }
            dismissProgressDialog();
            try {
                if (message != null && !message.isEmpty()) {
                    lin.setVisibility(lin.GONE);
                } else {
                    lin.setVisibility(lin.VISIBLE);
                }
            }catch (Exception e){
                e.printStackTrace();
            }

        }
    }

//
//    private class CreateSearchResult1 extends AsyncTask<Void, Void, Void> {
//
//        @Override
//        protected Void doInBackground(Void... voids) {
//            try{
//
//                pref = ViewContactActivity.this.getSharedPreferences("LoginDetails", Context.MODE_PRIVATE);
//                editor = pref.edit();
//                String uniqIDs = pref.getString("uniq_ID", null);
//
//                String url_01 ="https://www.anuragamatrimony.com/json/pages/previouscontactlist.php";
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
//
//                        v_proid1.add(useruniqID);
//                        v_sex.add(sex);
//                        v_name.add(name);
//                        v_age.add(age);
//                        v_caste.add(caste);
//                        v_location.add(location);
//                        v_photo.add(photo);
//                        v_photo1.add(photo1);
//                        v_address.add(address);
//                        v_phone.add(phone);
//                        v_Cdate1.add(Cdate1);
//                        v_fname.add(fname);
//                        v_mname.add(mname);
//                        v_mobile.add(mobile);
//                        v_emailID.add(emailID);
//                        v_contactID.add(contactID);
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
//                            v_proid1.add(useruniqID);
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
//        }
//    }


    private class CreateSearchResult extends AsyncTask<Void, Void, Void> {

        @Override
        protected Void doInBackground(Void... voids) {
            try{

                pref = ViewContactActivity.this.getSharedPreferences("LoginDetails", Context.MODE_PRIVATE);
                editor = pref.edit();
                String uniqIDs = pref.getString("uniq_ID", null);

                String url_01 ="https://www.anuragamatrimony.com/json/pages/viewcontactlist.php";
                List<NameValuePair> params = new ArrayList<NameValuePair>();
                params.add(new BasicNameValuePair("uniqID", uniqIDs.toString().trim()));
                params.add(new BasicNameValuePair("page", uSpage.toString().trim()));
                JSONObject json = jsonParserc.makeHttpRequest( url_01,"POST", params);
                Log.d("Create Response", json.toString());
                if (json != null) {
                    String addcont =json.getString("Reccontactview");
                    Object jsonResult = new JSONTokener(addcont).nextValue();
                    if(jsonResult instanceof JSONObject){
                        JSONObject jsonObj5 = new JSONObject(addcont);

                        String useruniqID = "";
                        if (jsonObj5.has("proid")) {
                            if (!jsonObj5.isNull("proid")) {
                                useruniqID = jsonObj5.getString("proid");
                            }
                        }
                        String sex = "";
                        if (jsonObj5.has("sex")) {
                            if (!jsonObj5.isNull("sex")) {
                                sex = jsonObj5.getString("sex");
                            }
                        }
                        String name = "";
                        if (jsonObj5.has("name")) {
                            if (!jsonObj5.isNull("name")) {
                                name = jsonObj5.getString("name");
                            }
                        }
                        String age = "";
                        if (jsonObj5.has("age")) {
                            if (!jsonObj5.isNull("age")) {
                                age = jsonObj5.getString("age");
                            }
                        }
                        String caste = "";
                        if (jsonObj5.has("caste")) {
                            if (!jsonObj5.isNull("caste")) {
                                caste = jsonObj5.getString("caste");
                            }
                        }
                        String location = "";
                        if (jsonObj5.has("location")) {
                            if (!jsonObj5.isNull("location")) {
                                location = jsonObj5.getString("location");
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
                        String contactID = "";
                        if (jsonObj5.has("contactID")) {
                            if (!jsonObj5.isNull("contactID")) {
                                contactID = jsonObj5.getString("contactID");
                            }
                        }
                        String address = "";
                        if (jsonObj5.has("address")) {
                            if (!jsonObj5.isNull("address")) {
                                address = jsonObj5.getString("address");
                            }
                        }
                        String phone = "";
                        if (jsonObj5.has("phone")) {
                            if (!jsonObj5.isNull("phone")) {
                                phone = jsonObj5.getString("phone");
                            }
                        }
                        String Cdate1 = "";
                        if (jsonObj5.has("Cdate1")) {
                            if (!jsonObj5.isNull("Cdate1")) {
                                Cdate1 = jsonObj5.getString("Cdate1");
                            }
                        }
                        String fname = "";
                        if (jsonObj5.has("fname")) {
                            if (!jsonObj5.isNull("fname")) {
                                fname = jsonObj5.getString("fname");
                            }
                        }
                        String mname = "";
                        if (jsonObj5.has("mname")) {
                            if (!jsonObj5.isNull("mname")) {
                                mname = jsonObj5.getString("mname");
                            }
                        }
                        String mobile = "";
                        if (jsonObj5.has("mobile")) {
                            if (!jsonObj5.isNull("mobile")) {
                                mobile = jsonObj5.getString("mobile");
                            }
                        }
                        String emailID = "";
                        if (jsonObj5.has("emailID")) {
                            if (!jsonObj5.isNull("emailID")) {
                                emailID = jsonObj5.getString("emailID");
                            }
                        }

                        v_proid.add(useruniqID);
                        v_sex.add(sex);
                        v_name.add(name);
                        v_age.add(age);
                        v_caste.add(caste);
                        v_location.add(location);
                        v_photo.add(photo);
                        v_photo1.add(photo1);
                        v_address.add(address);
                        v_phone.add(phone);
                        v_Cdate1.add(Cdate1);
                        v_fname.add(fname);
                        v_mname.add(mname);
                        v_mobile.add(mobile);
                        v_emailID.add(emailID);
                        v_contactID.add(contactID);



                    }else {
                        JSONArray rel = json.getJSONArray("Reccontactview");
                        for (int i = 0; i < rel.length(); i++) {
                            JSONObject jsonObj5 = rel.getJSONObject(i);

                            String useruniqID = "";
                            if (jsonObj5.has("proid")) {
                                if (!jsonObj5.isNull("proid")) {
                                    useruniqID = jsonObj5.getString("proid");
                                }
                            }
                            String sex = "";
                            if (jsonObj5.has("sex")) {
                                if (!jsonObj5.isNull("sex")) {
                                    sex = jsonObj5.getString("sex");
                                }
                            }
                            String name = "";
                            if (jsonObj5.has("name")) {
                                if (!jsonObj5.isNull("name")) {
                                    name = jsonObj5.getString("name");
                                }
                            }
                            String age = "";
                            if (jsonObj5.has("age")) {
                                if (!jsonObj5.isNull("age")) {
                                    age = jsonObj5.getString("age");
                                }
                            }
                            String caste = "";
                            if (jsonObj5.has("caste")) {
                                if (!jsonObj5.isNull("caste")) {
                                    caste = jsonObj5.getString("caste");
                                }
                            }
                            String location = "";
                            if (jsonObj5.has("location")) {
                                if (!jsonObj5.isNull("location")) {
                                    location = jsonObj5.getString("location");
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
                            String contactID = "";
                            if (jsonObj5.has("contactID")) {
                                if (!jsonObj5.isNull("contactID")) {
                                    contactID = jsonObj5.getString("contactID");
                                }
                            }
                            String address = "";
                            if (jsonObj5.has("address")) {
                                if (!jsonObj5.isNull("address")) {
                                    address = jsonObj5.getString("address");
                                }
                            }
                            String phone = "";
                            if (jsonObj5.has("phone")) {
                                if (!jsonObj5.isNull("phone")) {
                                    phone = jsonObj5.getString("phone");
                                }
                            }
                            String Cdate1 = "";
                            if (jsonObj5.has("Cdate1")) {
                                if (!jsonObj5.isNull("Cdate1")) {
                                    Cdate1 = jsonObj5.getString("Cdate1");
                                }
                            }
                            String fname = "";
                            if (jsonObj5.has("fname")) {
                                if (!jsonObj5.isNull("fname")) {
                                    fname = jsonObj5.getString("fname");
                                }
                            }
                            String mname = "";
                            if (jsonObj5.has("mname")) {
                                if (!jsonObj5.isNull("mname")) {
                                    mname = jsonObj5.getString("mname");
                                }
                            }
                            String mobile = "";
                            if (jsonObj5.has("mobile")) {
                                if (!jsonObj5.isNull("mobile")) {
                                    mobile = jsonObj5.getString("mobile");
                                }
                            }
                            String emailID = "";
                            if (jsonObj5.has("emailID")) {
                                if (!jsonObj5.isNull("emailID")) {
                                    emailID = jsonObj5.getString("emailID");
                                }
                            }

                            v_proid.add(useruniqID);
                            v_sex.add(sex);
                            v_name.add(name);
                            v_age.add(age);
                            v_caste.add(caste);
                            v_location.add(location);
                            v_photo.add(photo);
                            v_photo1.add(photo1);
                            v_address.add(address);
                            v_phone.add(phone);
                            v_Cdate1.add(Cdate1);
                            v_fname.add(fname);
                            v_mname.add(mname);
                            v_mobile.add(mobile);
                            v_emailID.add(emailID);
                            v_contactID.add(contactID);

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
            if (ViewContactActivity.this.isDestroyed()) {
                return;
            }
            dismissProgressDialog();

            if(v_proid != null && !v_proid.isEmpty()){

                String sizes = String.valueOf(v_proid.size());

                String sage = "Current membership Contacts<br><b>" + sizes+ "&nbsp;&nbsp;Contacts Found" + "</b> " ;
                txtCurrent.setText(Html.fromHtml(sage));

                mAdapterviewResult = new ViewContactResultAdpter(ViewContactActivity.this, v_proid,v_sex,v_name,v_age,v_caste,v_location,v_photo,v_photo1,v_address,v_phone,v_Cdate1,v_fname,v_mname,v_mobile,v_emailID,v_contactID,sex);
                recycler_viewResult.setAdapter(mAdapterviewResult);
            }else{
                final BottomSheetDialog dialog = new BottomSheetDialog(ViewContactActivity.this);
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
                        finish();
                    }
                });
                dialog.show();
            }

        }
    }

}