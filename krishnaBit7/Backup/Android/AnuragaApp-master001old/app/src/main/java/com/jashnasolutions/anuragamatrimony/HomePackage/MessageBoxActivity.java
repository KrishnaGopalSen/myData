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
import com.google.android.material.floatingactionbutton.FloatingActionButton;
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
import com.jashnasolutions.anuragamatrimony.HelperClass.CircleImageView;
import com.jashnasolutions.anuragamatrimony.HelperClass.HttpHandler;
import com.jashnasolutions.anuragamatrimony.HelperClass.JSONParser;
import com.jashnasolutions.anuragamatrimony.HelperClass.USERDATALogOut;
import com.jashnasolutions.anuragamatrimony.LoginPackage.LoginActivity;
import com.jashnasolutions.anuragamatrimony.R;

import org.json.JSONArray;
import org.json.JSONObject;

import java.io.InputStream;
import java.net.URLEncoder;

import static android.content.ContentValues.TAG;

public class MessageBoxActivity extends AppCompatActivity
        implements NavigationView.OnNavigationItemSelectedListener {

    private AppBarLayout mAppBarLayout;
    private Toolbar mToolbar;
    private DrawerLayout drawer;
    private FloatingActionButton fab;
    private ActionBarDrawerToggle toggle;
    private NavigationView navigationView;

    private String uniqID,userdataID,dop,membertype,lastlogin,sub_Caste,mtongue,sub_Sect,emailID,name,age,sex;
    private String photo,photo1,photo2,dob,userdataviewID,useruniqID,mstatus,uSpage="1",photo_approval;

    private Snackbar snackbar;
    private ProgressDialog pDialog;
    SharedPreferences pref;
    SharedPreferences.Editor editor;
    JSONParser jsonParserc = new JSONParser();
    private final Handler handler = new Handler();

    private CircleImageView hederImg;
    private View hView;
    private TextView txtHeder_ID,textViewYear,textViewYear1,intPending,intView,intAccepted,intDeclined;
    private TextView receivedDeclined,receivedView,receivedPending,receivedAccepted,msgreceivedPen,msgreceivedView;
    private TextView msgreceivedReplied,msgreceivedDeclined,msgviewPending,msgviewViewed,msgviewReplied,msgviewDeclined;
    private LinearLayout linearIntRecPending,linearmsgr;

    String intrestsendpending,intrestsendviewed,intrestsendaccept,intrestsenddecline;
    String intrestreceivedpending,intrestreceivedviewed,intrestreceivedaccept,intrestreceiveddecline;
    String messagesendpending,messagesendviewed,messagesendaccept,messagesenddecline;
    String messagereceivedpending,messagereceivedviewed,messagereceivedaccept,messagereceiveddecline;



    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.navigation_messagebox);
        mToolbar = (Toolbar) findViewById(R.id.mainToolbar);
        setSupportActionBar(mToolbar);

        pref = MessageBoxActivity.this.getSharedPreferences("LoginDetails", Context.MODE_PRIVATE);
        editor = pref.edit();
        uniqID = pref.getString("uniq_ID", null);
        if(uniqID != null && !uniqID.isEmpty()){
            new Profile_View().execute();
        }else{
            onBackPressed();
        }
        reload();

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
        navigationView.setVisibility(navigationView.VISIBLE);
        hView =  navigationView.getHeaderView(0);
        txtHeder_ID =(TextView)hView.findViewById(R.id.txtHeder_ID);
        textViewYear =(TextView)hView.findViewById(R.id.textViewYear);
        textViewYear1 =(TextView)hView.findViewById(R.id.textViewYear1);
        hederImg  =(CircleImageView)hView.findViewById(R.id.hederImg);

        intPending =(TextView)findViewById(R.id.intPending);
        intView =(TextView)findViewById(R.id.intView);
        intAccepted =(TextView)findViewById(R.id.intAccepted);
        intDeclined =(TextView)findViewById(R.id.intDeclined);

        receivedPending =(TextView)findViewById(R.id.receivedPending);
        receivedView =(TextView)findViewById(R.id.receivedView);
        receivedAccepted =(TextView)findViewById(R.id.receivedAccepted);
        receivedDeclined =(TextView)findViewById(R.id.receivedDeclined);

        msgreceivedPen =(TextView)findViewById(R.id.msgreceivedPen);
        msgreceivedView =(TextView)findViewById(R.id.msgreceivedView);
        msgreceivedReplied =(TextView)findViewById(R.id.msgreceivedReplied);
        msgreceivedDeclined =(TextView)findViewById(R.id.msgreceivedDeclined);

        msgviewPending =(TextView)findViewById(R.id.msgviewPending);
        msgviewViewed =(TextView)findViewById(R.id.msgviewViewed);
        msgviewReplied =(TextView)findViewById(R.id.msgviewReplied);
        msgviewDeclined =(TextView)findViewById(R.id.msgviewDeclined);

        linearIntRecPending =(LinearLayout)findViewById(R.id.linearIntRecPending);
        linearmsgr =(LinearLayout)findViewById(R.id.linearmsgr);


        TextView viewData1 = (TextView) MenuItemCompat.getActionView(navigationView.getMenu().findItem(R.id.menu_memb));
        viewData1.setText(" Manage My Forms");
        TextView viewData = (TextView) MenuItemCompat.getActionView(navigationView.getMenu().findItem(R.id.menu_task));
        viewData.setText(" My Tasks");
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

        linearIntRecPending.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                try{
                    String sts =receivedPending.getText().toString().trim();
                    if(sts.equals("0")){
                        receivedPending.setText("0");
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
        LinearLayout linearIntRecViewed =(LinearLayout)findViewById(R.id.linearIntRecViewed);
        linearIntRecViewed.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                try{
                    String sts =receivedView.getText().toString().trim();
                    if(sts.equals("0")){
                        receivedView.setText("0");
                    }else{
                        int intValue = 1;
                        Intent ints = new Intent(getApplicationContext(), InterestReceivedActivity.class);
                        ints.putExtra("set", intValue);
                        startActivity(ints);
                    }

                }catch (Exception e){
                    e.printStackTrace();
                }
            }
        });
        LinearLayout linearIntRecAccepted =(LinearLayout)findViewById(R.id.linearIntRecAccepted);
        linearIntRecAccepted.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                try{
                    String sts =receivedAccepted.getText().toString().trim();
                    if(sts.equals("0")){
                        receivedAccepted.setText("0");
                    }else{
                        int intValue = 2;
                        Intent ints = new Intent(getApplicationContext(), InterestReceivedActivity.class);
                        ints.putExtra("set", intValue);
                        startActivity(ints);
                    }

                }catch (Exception e){
                    e.printStackTrace();
                }
            }
        });
        LinearLayout linearIntRecDeclined =(LinearLayout)findViewById(R.id.linearIntRecDeclined);
        linearIntRecDeclined.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                try{
                    String sts =receivedDeclined.getText().toString().trim();
                    if(sts.equals("0")){
                        receivedDeclined.setText("0");
                    }else{
                        int intValue = 3;
                        Intent ints = new Intent(getApplicationContext(), InterestReceivedActivity.class);
                        ints.putExtra("set", intValue);
                        startActivity(ints);
                    }

                }catch (Exception e){
                    e.printStackTrace();
                }
            }
        });
        LinearLayout linearIntSendPen =(LinearLayout)findViewById(R.id.linearIntSendPen);
        linearIntSendPen.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                try{
                    String sts =intPending.getText().toString().trim();
                    if(sts.equals("0")){
                        intPending.setText("0");
                    }else{
                        int intValue = 0;
                        Intent ints = new Intent(getApplicationContext(), InterestSendActivity.class);
                        ints.putExtra("set", intValue);
                        startActivity(ints);
                    }

                }catch (Exception e){
                    e.printStackTrace();
                }
            }
        });
        LinearLayout linearIntSendPen1 =(LinearLayout)findViewById(R.id.linearIntSendPen1);
        linearIntSendPen1.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                try{
                    String sts =intView.getText().toString().trim();
                    if(sts.equals("0")){
                        intView.setText("0");
                    }else{
                        int intValue = 1;
                        Intent ints = new Intent(getApplicationContext(), InterestSendActivity.class);
                        ints.putExtra("set", intValue);
                        startActivity(ints);
                    }

                }catch (Exception e){
                    e.printStackTrace();
                }
            }
        });
        LinearLayout linearIntSendPen2 =(LinearLayout)findViewById(R.id.linearIntSendPen2);
        linearIntSendPen2.setOnClickListener(new View.OnClickListener() {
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
        LinearLayout linearIntSendPen3 =(LinearLayout)findViewById(R.id.linearIntSendPen3);
        linearIntSendPen3.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                try{
                    String sts =intDeclined.getText().toString().trim();
                    if(sts.equals("0")){
                        intDeclined.setText("0");
                    }else{
                        int intValue = 3;
                        Intent ints = new Intent(getApplicationContext(), InterestSendActivity.class);
                        ints.putExtra("set", intValue);
                        startActivity(ints);
                    }

                }catch (Exception e){
                    e.printStackTrace();
                }
            }
        });
//        linearmsgr.setOnClickListener(new View.OnClickListener() {
//            @Override
//            public void onClick(View v) {
//
//                try{
//                    if(membertype.equals("Free") || membertype.equals("free")){
//
//                        linearmsgr.setEnabled(false);
//                        Toast.makeText(MessageBoxActivity.this, "Only paid members can access ", Toast.LENGTH_SHORT).show();
//                    }else{
//
//                    }
//                }catch (Exception e){
//                    e.printStackTrace();
//                }
//            }
//        });

                LinearLayout linearIntSendPen4 =(LinearLayout)findViewById(R.id.linearIntSendPen4);
        linearIntSendPen4.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                try{
                    String sts =msgreceivedPen.getText().toString().trim();
                    if(sts.equals("0")){
                        msgreceivedPen.setText("0");
                    }
                    else if (membertype.equals("Free") || membertype.equals("free")) {
                        linearmsgr.setEnabled(false);
                        Toast.makeText(MessageBoxActivity.this, "Only paid members can access ", Toast.LENGTH_SHORT).show();
                    }
                    else{
                        int intValue = 0;
                        Intent ints = new Intent(getApplicationContext(), MessagesReceivedActivity.class);
                        ints.putExtra("set", intValue);
                        startActivity(ints);
                    }

                }catch (Exception e){
                    e.printStackTrace();
                }
            }
        });
        LinearLayout linearIntSendPen5 =(LinearLayout)findViewById(R.id.linearIntSendPen5);
        linearIntSendPen5.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                try{
                    String sts =msgreceivedView.getText().toString().trim();
                    if(sts.equals("0")){
                        msgreceivedView.setText("0");
                    }else if (membertype.equals("Free") || membertype.equals("free")) {
                        linearmsgr.setEnabled(false);
                        Toast.makeText(MessageBoxActivity.this, "Only paid members can access ", Toast.LENGTH_SHORT).show();
                    }else{
                        int intValue = 1;
                        Intent ints = new Intent(getApplicationContext(), MessagesReceivedActivity.class);
                        ints.putExtra("set", intValue);
                        startActivity(ints);
                    }
                }catch (Exception e){
                    e.printStackTrace();
                }
            }
        });
        LinearLayout linearIntSendPen6 =(LinearLayout)findViewById(R.id.linearIntSendPen6);
        linearIntSendPen6.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                try{
                    String sts =msgreceivedReplied.getText().toString().trim();
                    if(sts.equals("0")){
                        msgreceivedReplied.setText("0");
                    }else if (membertype.equals("Free") || membertype.equals("free")) {
                        linearmsgr.setEnabled(false);
                        Toast.makeText(MessageBoxActivity.this, "Only paid members can access ", Toast.LENGTH_SHORT).show();
                    }else{
                        int intValue = 2;
                        Intent ints = new Intent(getApplicationContext(), MessagesReceivedActivity.class);
                        ints.putExtra("set", intValue);
                        startActivity(ints);
                    }

                }catch (Exception e){
                    e.printStackTrace();
                }
            }
        });
        LinearLayout linearIntSendPen7 =(LinearLayout)findViewById(R.id.linearIntSendPen7);
        linearIntSendPen7.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                try{
                    String sts =msgreceivedDeclined.getText().toString().trim();
                    if(sts.equals("0")){
                        msgreceivedDeclined.setText("0");
//                    }else if (membertype.equals("Free") || membertype.equals("free")) {
//                        linearmsgr.setEnabled(false);
//                        Toast.makeText(MessageBoxActivity.this, "Only paid members can access ", Toast.LENGTH_SHORT).show();
                   }else{
                        int intValue = 3;
                        Intent ints = new Intent(getApplicationContext(), MessagesReceivedActivity.class);
                        ints.putExtra("set", intValue);
                        startActivity(ints);
                    }

                }catch (Exception e){
                    e.printStackTrace();
                }
            }
        });
        LinearLayout linearIntSendPen8 =(LinearLayout)findViewById(R.id.linearIntSendPen8);
        linearIntSendPen8.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                try{
                    String sts =msgviewPending.getText().toString().trim();
                    if(sts.equals("0")){
                        msgviewPending.setText("0");
                    }else{
                        int intValue = 0;
                        Intent ints = new Intent(getApplicationContext(), MessagesSendActivity.class);
                        ints.putExtra("set", intValue);
                        startActivity(ints);
                    }

                }catch (Exception e){
                    e.printStackTrace();
                }
            }
        });
        LinearLayout linearIntSendPen9 =(LinearLayout)findViewById(R.id.linearIntSendPen9);
        linearIntSendPen9.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                try{
                    String sts =msgviewViewed.getText().toString().trim();
                    if(sts.equals("0")){
                        msgviewViewed.setText("0");
                    }else{
                        int intValue = 1;
                        Intent ints = new Intent(getApplicationContext(), MessagesSendActivity.class);
                        ints.putExtra("set", intValue);
                        startActivity(ints);
                    }

                }catch (Exception e){
                    e.printStackTrace();
                }
            }
        });
        LinearLayout linearIntSendPen10 =(LinearLayout)findViewById(R.id.linearIntSendPen10);
        linearIntSendPen10.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                try{
                    String sts =msgviewReplied.getText().toString().trim();
                    if(sts.equals("0")){
                        msgviewReplied.setText("0");
                    }else{
                        int intValue = 2;
                        Intent ints = new Intent(getApplicationContext(), MessagesSendActivity.class);
                        ints.putExtra("set", intValue);
                        startActivity(ints);
                    }

                }catch (Exception e){
                    e.printStackTrace();
                }
            }
        });
        LinearLayout linearIntSendPen11 =(LinearLayout)findViewById(R.id.linearIntSendPen11);
        linearIntSendPen11.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                try{
                    String sts =msgviewDeclined.getText().toString().trim();
                    if(sts.equals("0")){
                        msgviewDeclined.setText("0");
                    }else{
                        int intValue = 3;
                        Intent ints = new Intent(getApplicationContext(), MessagesSendActivity.class);
                        ints.putExtra("set", intValue);
                        startActivity(ints);
                    }

                }catch (Exception e){
                    e.printStackTrace();
                }
            }
        });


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
//            Intent intents = new Intent(getApplicationContext(), MessageBoxActivity.class);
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
            pDialog = new ProgressDialog(MessageBoxActivity.this);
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
//            if (MessageBoxActivity.this.isDestroyed()) {
//                return;
//            }
//            dismissProgressDialog();

            if(userdataID != null && membertype != null && !membertype.isEmpty()){
                 new Viewmessagedecline().execute();

                if(photo_approval.equals("0")){
                if(photo != null && !photo.isEmpty()){
                   // Picasso.with(MessageBoxActivity.this).load("https://www.anuragamatrimony.com/" + photo).into(hederImg);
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


    private class Viewmessagedecline extends AsyncTask<Void, Void, Void> {
        @Override
        protected Void doInBackground(Void... voids) {
            try{

                HttpHandler sh = new HttpHandler();
                pref = MessageBoxActivity.this.getSharedPreferences("LoginDetails", Context.MODE_PRIVATE);
                editor = pref.edit();
                String uniqID = pref.getString("uniq_ID", null);
                String url_01 = "https://www.anuragamatrimony.com/json/pages/requestcount.php?uniqID="+uniqID;
                String  jsonStr = sh.makeServiceCall(url_01);
                Log.d("Create Response", jsonStr.toString());
                JSONObject jsonObj = new JSONObject(jsonStr);
                if (jsonObj != null) {
                    JSONArray view_Profile = jsonObj.getJSONArray("MassegeReceive");
                    for (int i = 0; i < view_Profile.length(); i++) {
                        JSONObject jsonObj5 = view_Profile.getJSONObject(i);

                        if (jsonObj5.has("intrestsendpending")) {
                            if (!jsonObj5.isNull("intrestsendpending")) {
                                intrestsendpending = jsonObj5.getString("intrestsendpending");
                            }
                        }
                        if (jsonObj5.has("intrestsendviewed")) {
                            if (!jsonObj5.isNull("intrestsendviewed")) {
                                intrestsendviewed = jsonObj5.getString("intrestsendviewed");
                            }
                        }
                        if (jsonObj5.has("intrestsendaccept")) {
                            if (!jsonObj5.isNull("intrestsendaccept")) {
                                intrestsendaccept = jsonObj5.getString("intrestsendaccept");
                            }
                        }
                        if (jsonObj5.has("intrestsenddecline")) {
                            if (!jsonObj5.isNull("intrestsenddecline")) {
                                intrestsenddecline = jsonObj5.getString("intrestsenddecline");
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
                        if (jsonObj5.has("intrestreceivedaccept")) {
                            if (!jsonObj5.isNull("intrestreceivedaccept")) {
                                intrestreceivedaccept = jsonObj5.getString("intrestreceivedaccept");
                            }
                        }
                        if (jsonObj5.has("intrestreceiveddecline")) {
                            if (!jsonObj5.isNull("intrestreceiveddecline")) {
                                intrestreceiveddecline = jsonObj5.getString("intrestreceiveddecline");
                            }
                        }

                        if (jsonObj5.has("messagesendpending")) {
                            if (!jsonObj5.isNull("messagesendpending")) {
                                messagesendpending = jsonObj5.getString("messagesendpending");
                            }
                        }
                        if (jsonObj5.has("messagesendviewed")) {
                            if (!jsonObj5.isNull("messagesendviewed")) {
                                messagesendviewed = jsonObj5.getString("messagesendviewed");
                            }
                        }
                        if (jsonObj5.has("messagesendaccept")) {
                            if (!jsonObj5.isNull("messagesendaccept")) {
                                messagesendaccept = jsonObj5.getString("messagesendaccept");
                            }
                        }
                        if (jsonObj5.has("messagesenddecline")) {
                            if (!jsonObj5.isNull("messagesenddecline")) {
                                messagesenddecline = jsonObj5.getString("messagesenddecline");
                            }
                        }

                        if (jsonObj5.has("messagereceivedpending")) {
                            if (!jsonObj5.isNull("messagereceivedpending")) {
                                messagereceivedpending = jsonObj5.getString("messagereceivedpending");
                            }
                        }
                        if (jsonObj5.has("messagereceivedviewed")) {
                            if (!jsonObj5.isNull("messagereceivedviewed")) {
                                messagereceivedviewed = jsonObj5.getString("messagereceivedviewed");
                            }
                        }
                        if (jsonObj5.has("messagereceivedaccept")) {
                            if (!jsonObj5.isNull("messagereceivedaccept")) {
                                messagereceivedaccept = jsonObj5.getString("messagereceivedaccept");
                            }
                        }
                        if (jsonObj5.has("messagereceiveddecline")) {
                            if (!jsonObj5.isNull("messagereceiveddecline")) {
                                messagereceiveddecline = jsonObj5.getString("messagereceiveddecline");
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
            if (MessageBoxActivity.this.isDestroyed()) {
                return;
            }
            dismissProgressDialog();

            if(intrestsendpending != null && !intrestsendpending.isEmpty()){
                intPending.setText(intrestsendpending);
            }else{
                intPending.setText("0");
            }
            if(intrestsendviewed != null && !intrestsendviewed.isEmpty()){
                intView.setText(intrestsendviewed);
            }else{
                intView.setText("0");
            }
            if(intrestsendaccept != null && !intrestsendaccept.isEmpty()){
                intAccepted.setText(intrestsendaccept);
            }else{
                intAccepted.setText("0");
            }
            if(intrestsenddecline != null && !intrestsenddecline.isEmpty()){
                intDeclined.setText(intrestsenddecline);
            }else{
                intDeclined.setText("0");
            }

            if(intrestreceivedpending != null && !intrestreceivedpending.isEmpty()){
                receivedPending.setText(intrestreceivedpending);
            }else{
                receivedPending.setText("0");
            }
            if(intrestreceivedviewed != null && !intrestreceivedviewed.isEmpty()){
                receivedView.setText(intrestreceivedviewed);
            }else{
                receivedView.setText("0");
            }
            if(intrestreceivedaccept != null && !intrestreceivedaccept.isEmpty()){
                receivedAccepted.setText(intrestreceivedaccept);
            }else{
                receivedAccepted.setText("0");
            }
            if(intrestreceiveddecline != null && !intrestreceiveddecline.isEmpty()){
                receivedDeclined.setText(intrestreceiveddecline);
            }else{
                receivedDeclined.setText("0");
            }
            if(messagesendpending != null && !messagesendpending.isEmpty()){
                msgviewPending.setText(messagesendpending);
            }else{
                msgviewPending.setText("0");
            }
            if(messagesendviewed != null && !messagesendviewed.isEmpty()){
                msgviewViewed.setText(messagesendviewed);
            }else{
                msgviewViewed.setText("0");
            }
            if(messagesendaccept != null && !messagesendaccept.isEmpty()){
                msgviewReplied.setText(messagesendaccept);
            }else{
                msgviewReplied.setText("0");
            }
            if(messagesenddecline != null && !messagesenddecline.isEmpty()){
                msgviewDeclined.setText(messagesenddecline);
            }else{
                msgviewDeclined.setText("0");
            }

            if(messagereceivedpending != null && !messagereceivedpending.isEmpty()){
                msgreceivedPen.setText(messagereceivedpending);
            }else{
                msgreceivedPen.setText("0");
            }
            if(messagereceivedviewed != null && !messagereceivedviewed.isEmpty()){
                msgreceivedView.setText(messagereceivedviewed);
            }else{
                msgreceivedView.setText("0");
            }
            if(messagereceivedaccept != null && !messagereceivedaccept.isEmpty()){
                msgreceivedReplied.setText(messagereceivedaccept);
            }else{
                msgreceivedReplied.setText("0");
            }
            if(messagereceiveddecline != null && !messagereceiveddecline.isEmpty()){
                msgreceivedDeclined.setText(messagereceiveddecline);
            }else{
                msgreceivedDeclined.setText("0");
            }


        }
    }

    public void reload() {
        final Handler handler = new Handler();
        handler.postDelayed(new Runnable() {
            @Override
            public void run() {
                new Viewmessagedecline1().execute();
                reload();
            }
        }, 8000);
    }
    private class Viewmessagedecline1 extends AsyncTask<Void, Void, Void> {
        @Override
        protected Void doInBackground(Void... voids) {
            try{

                HttpHandler sh = new HttpHandler();
                pref = MessageBoxActivity.this.getSharedPreferences("LoginDetails", Context.MODE_PRIVATE);
                editor = pref.edit();
                String uniqID = pref.getString("uniq_ID", null);
                String url_01 = "https://www.anuragamatrimony.com/json/pages/requestcount.php?uniqID="+uniqID;
                String  jsonStr = sh.makeServiceCall(url_01);
                Log.d("Create Response", jsonStr.toString());
                JSONObject jsonObj = new JSONObject(jsonStr);
                if (jsonObj != null) {
                    JSONArray view_Profile = jsonObj.getJSONArray("MassegeReceive");
                    for (int i = 0; i < view_Profile.length(); i++) {
                        JSONObject jsonObj5 = view_Profile.getJSONObject(i);

                        if (jsonObj5.has("intrestsendpending")) {
                            if (!jsonObj5.isNull("intrestsendpending")) {
                                intrestsendpending = jsonObj5.getString("intrestsendpending");
                            }
                        }
                        if (jsonObj5.has("intrestsendviewed")) {
                            if (!jsonObj5.isNull("intrestsendviewed")) {
                                intrestsendviewed = jsonObj5.getString("intrestsendviewed");
                            }
                        }
                        if (jsonObj5.has("intrestsendaccept")) {
                            if (!jsonObj5.isNull("intrestsendaccept")) {
                                intrestsendaccept = jsonObj5.getString("intrestsendaccept");
                            }
                        }
                        if (jsonObj5.has("intrestsenddecline")) {
                            if (!jsonObj5.isNull("intrestsenddecline")) {
                                intrestsenddecline = jsonObj5.getString("intrestsenddecline");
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
                        if (jsonObj5.has("intrestreceivedaccept")) {
                            if (!jsonObj5.isNull("intrestreceivedaccept")) {
                                intrestreceivedaccept = jsonObj5.getString("intrestreceivedaccept");
                            }
                        }
                        if (jsonObj5.has("intrestreceiveddecline")) {
                            if (!jsonObj5.isNull("intrestreceiveddecline")) {
                                intrestreceiveddecline = jsonObj5.getString("intrestreceiveddecline");
                            }
                        }

                        if (jsonObj5.has("messagesendpending")) {
                            if (!jsonObj5.isNull("messagesendpending")) {
                                messagesendpending = jsonObj5.getString("messagesendpending");
                            }
                        }
                        if (jsonObj5.has("messagesendviewed")) {
                            if (!jsonObj5.isNull("messagesendviewed")) {
                                messagesendviewed = jsonObj5.getString("messagesendviewed");
                            }
                        }
                        if (jsonObj5.has("messagesendaccept")) {
                            if (!jsonObj5.isNull("messagesendaccept")) {
                                messagesendaccept = jsonObj5.getString("messagesendaccept");
                            }
                        }
                        if (jsonObj5.has("messagesenddecline")) {
                            if (!jsonObj5.isNull("messagesenddecline")) {
                                messagesenddecline = jsonObj5.getString("messagesenddecline");
                            }
                        }

                        if (jsonObj5.has("messagereceivedpending")) {
                            if (!jsonObj5.isNull("messagereceivedpending")) {
                                messagereceivedpending = jsonObj5.getString("messagereceivedpending");
                            }
                        }
                        if (jsonObj5.has("messagereceivedviewed")) {
                            if (!jsonObj5.isNull("messagereceivedviewed")) {
                                messagereceivedviewed = jsonObj5.getString("messagereceivedviewed");
                            }
                        }
                        if (jsonObj5.has("messagereceivedaccept")) {
                            if (!jsonObj5.isNull("messagereceivedaccept")) {
                                messagereceivedaccept = jsonObj5.getString("messagereceivedaccept");
                            }
                        }
                        if (jsonObj5.has("messagereceiveddecline")) {
                            if (!jsonObj5.isNull("messagereceiveddecline")) {
                                messagereceiveddecline = jsonObj5.getString("messagereceiveddecline");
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


            if(intrestsendpending != null && !intrestsendpending.isEmpty()){
                intPending.setText(intrestsendpending);
            }else{
                intPending.setText("0");
            }
            if(intrestsendviewed != null && !intrestsendviewed.isEmpty()){
                intView.setText(intrestsendviewed);
            }else{
                intView.setText("0");
            }
            if(intrestsendaccept != null && !intrestsendaccept.isEmpty()){
                intAccepted.setText(intrestsendaccept);
            }else{
                intAccepted.setText("0");
            }
            if(intrestsenddecline != null && !intrestsenddecline.isEmpty()){
                intDeclined.setText(intrestsenddecline);
            }else{
                intDeclined.setText("0");
            }

            if(intrestreceivedpending != null && !intrestreceivedpending.isEmpty()){
                receivedPending.setText(intrestreceivedpending);
            }else{
                receivedPending.setText("0");
            }
            if(intrestreceivedviewed != null && !intrestreceivedviewed.isEmpty()){
                receivedView.setText(intrestreceivedviewed);
            }else{
                receivedView.setText("0");
            }
            if(intrestreceivedaccept != null && !intrestreceivedaccept.isEmpty()){
                receivedAccepted.setText(intrestreceivedaccept);
            }else{
                receivedAccepted.setText("0");
            }
            if(intrestreceiveddecline != null && !intrestreceiveddecline.isEmpty()){
                receivedDeclined.setText(intrestreceiveddecline);
            }else{
                receivedDeclined.setText("0");
            }
            if(messagesendpending != null && !messagesendpending.isEmpty()){
                msgviewPending.setText(messagesendpending);
            }else{
                msgviewPending.setText("0");
            }
            if(messagesendviewed != null && !messagesendviewed.isEmpty()){
                msgviewViewed.setText(messagesendviewed);
            }else{
                msgviewViewed.setText("0");
            }
            if(messagesendaccept != null && !messagesendaccept.isEmpty()){
                msgviewReplied.setText(messagesendaccept);
            }else{
                msgviewReplied.setText("0");
            }
            if(messagesenddecline != null && !messagesenddecline.isEmpty()){
                msgviewDeclined.setText(messagesenddecline);
            }else{
                msgviewDeclined.setText("0");
            }

            if(messagereceivedpending != null && !messagereceivedpending.isEmpty()){
                msgreceivedPen.setText(messagereceivedpending);
            }else{
                msgreceivedPen.setText("0");
            }
            if(messagereceivedviewed != null && !messagereceivedviewed.isEmpty()){
                msgreceivedView.setText(messagereceivedviewed);
            }else{
                msgreceivedView.setText("0");
            }
            if(messagereceivedaccept != null && !messagereceivedaccept.isEmpty()){
                msgreceivedReplied.setText(messagereceivedaccept);
            }else{
                msgreceivedReplied.setText("0");
            }
            if(messagereceiveddecline != null && !messagereceiveddecline.isEmpty()){
                msgreceivedDeclined.setText(messagereceiveddecline);
            }else{
                msgreceivedDeclined.setText("0");
            }


        }
    }
}