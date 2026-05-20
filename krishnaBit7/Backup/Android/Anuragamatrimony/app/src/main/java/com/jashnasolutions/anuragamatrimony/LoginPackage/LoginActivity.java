package com.jashnasolutions.anuragamatrimony.LoginPackage;

import android.Manifest;
import android.annotation.SuppressLint;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.os.Bundle;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import com.google.android.material.navigation.NavigationView;
import androidx.core.app.ActivityCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.core.content.ContextCompat;
import androidx.core.view.GravityCompat;
import androidx.core.view.MenuItemCompat;
import androidx.drawerlayout.widget.DrawerLayout;
import androidx.appcompat.app.ActionBarDrawerToggle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;
import androidx.appcompat.widget.Toolbar;
import android.util.DisplayMetrics;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;

import com.jashnasolutions.anuragamatrimony.FragmentClass.AboutusFragment;
import com.jashnasolutions.anuragamatrimony.FragmentClass.AbuseCategoryFragment;
import com.jashnasolutions.anuragamatrimony.FragmentClass.ContactUsFragment;
import com.jashnasolutions.anuragamatrimony.FragmentClass.DeliveryPolicyFragment;
import com.jashnasolutions.anuragamatrimony.FragmentClass.LoginFragment;
import com.jashnasolutions.anuragamatrimony.FragmentClass.MembershipFragment;
import com.jashnasolutions.anuragamatrimony.FragmentClass.PaymentOptionsFragment;
import com.jashnasolutions.anuragamatrimony.FragmentClass.PostSuccessStoryFragment;
import com.jashnasolutions.anuragamatrimony.FragmentClass.PrivacyPolicyFragment;
import com.jashnasolutions.anuragamatrimony.FragmentClass.RefundPolicyFragment;
import com.jashnasolutions.anuragamatrimony.FragmentClass.SuccessStoryFragment;
import com.jashnasolutions.anuragamatrimony.R;

import java.util.ArrayList;
import java.util.List;

public class LoginActivity extends AppCompatActivity implements NavigationView.OnNavigationItemSelectedListener{

    private  FloatingActionButton fab;
    private  Toolbar toolbar;
    Fragment frag_login;
    private View button_label;
    private DisplayMetrics dm;
    private TextView txtviewmarq1;
    private DrawerLayout drawer;
    private ActionBarDrawerToggle toggle;
    private NavigationView navigationView;
    private LinearLayout Linearmenu;
    public static final int REQUEST_ID_MULTIPLE_PERMISSIONS = 1;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_login);
        toolbar = (Toolbar) findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);
        toolbar.setVisibility(toolbar.GONE);

        checkAndRequestPermissions();

        drawer = (DrawerLayout) findViewById(R.id.drawer_layout);
        toggle = new ActionBarDrawerToggle(
                this, drawer, toolbar, R.string.navigation_drawer_open, R.string.navigation_drawer_close);
        drawer.addDrawerListener(toggle);
        toggle.syncState();
        navigationView = (NavigationView) findViewById(R.id.nav_view);
        navigationView.setNavigationItemSelectedListener(this);
        Linearmenu = (LinearLayout) findViewById(R.id.Linearmenu);

        fab = (FloatingActionButton) findViewById(R.id.fab);
        fab.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                final BottomSheetDialog dialog = new BottomSheetDialog(LoginActivity.this);
                dialog.setContentView(R.layout.bottomdialog);
                dialog.setCancelable(true);
                TextView txt_messges = (TextView) dialog.findViewById(R.id.txt_messges);
                CardView crdSubmit =(CardView)dialog.findViewById(R.id.submit);
                crdSubmit.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public void onClick(View view) {
                        dialog.dismiss();
                    }
                });
                CardView cardRefister =(CardView)dialog.findViewById(R.id.cardRefister);
                cardRefister.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public void onClick(View view) {
                        Intent intent = new Intent(LoginActivity.this, Registration01.class);
                        startActivity(intent);
                        dialog.dismiss();
                    }
                });
                dialog.show();
            }
        });
        txtviewmarq1 =(TextView)findViewById(R.id.txtviewmarq1);
        txtviewmarq1.setSelected(true);

        button_label=findViewById(R.id.button_label);
        dm=getResources().getDisplayMetrics();
        StatusBarUtil.immersive(this);
        frag_login = new LoginFragment();
        getSupportFragmentManager().beginTransaction().replace(R.id.frag_container, frag_login).commit();

        Linearmenu.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                drawer.openDrawer(GravityCompat.END);
            }
        });
        TextView viewData1 = (TextView) MenuItemCompat.getActionView(navigationView.getMenu().findItem(R.id.menu_memb));
        viewData1.setText("  Quick Links");
        TextView viewData = (TextView) MenuItemCompat.getActionView(navigationView.getMenu().findItem(R.id.menu_task));
        viewData.setText(" Whatsapp Help 08105626363");


    }


    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        // Inflate the menu; this adds items to the action bar if it is present.
        getMenuInflater().inflate(R.menu.menu_main, menu);
        return true;
    }

//    @Override
//    public boolean onOptionsItemSelected(MenuItem item) {
//        int id = item.getItemId();
//        if (id == R.id.action_home) {
//            return true;
//        }
//        return super.onOptionsItemSelected(item);
//    }
//    @Override
//    public void onBackPressed() {
//        if (drawer.isDrawerOpen(GravityCompat.END)) {
//            drawer.closeDrawer(GravityCompat.END);
//        } else {
//            super.onBackPressed();
//        }
//    }

    @SuppressLint("MissingSuperCall")
    @Override
    protected void onSaveInstanceState(Bundle outState) {

    }

    @SuppressWarnings("StatementWithEmptyBody")
    @Override
    public boolean onNavigationItemSelected(MenuItem item) {
        int id = item.getItemId();
        if (id == R.id.nav_Aboutus) {
            try{
                AboutusFragment fragment = new AboutusFragment();
                FragmentManager fragmentManager = getSupportFragmentManager();
                fragmentManager.beginTransaction().replace(R.id.frag_container, fragment).addToBackStack(null).commit();
            }catch (Exception e){
                e.printStackTrace();
            }
        }else if (id == R.id.nav_login) {
            try{
                frag_login=new LoginFragment();
                getSupportFragmentManager().beginTransaction().replace(R.id.frag_container, frag_login).commit();
//               Intent intent = new Intent(getApplicationContext(),LoginActivity.class);
//               startActivity(intent);
//               finish();
            }catch (Exception e){
                e.printStackTrace();
            }
        }else if (id == R.id.nav_Membership) {
            try{
                MembershipFragment fragment = new MembershipFragment();
                FragmentManager fragmentManager = getSupportFragmentManager();
                fragmentManager.beginTransaction().replace(R.id.frag_container, fragment).addToBackStack(null).commit();
            }catch (Exception e){
                e.printStackTrace();
            }
        }else if (id == R.id.nav_Payment) {
            try{
                PaymentOptionsFragment fragment = new PaymentOptionsFragment();
                FragmentManager fragmentManager = getSupportFragmentManager();
                fragmentManager.beginTransaction().replace(R.id.frag_container, fragment).addToBackStack(null).commit();
            }catch (Exception e){
                e.printStackTrace();
            }
        }else if (id == R.id.nav_Contactus) {
            try{
                ContactUsFragment fragment = new ContactUsFragment();
                FragmentManager fragmentManager = getSupportFragmentManager();
                fragmentManager.beginTransaction().replace(R.id.frag_container, fragment).addToBackStack(null).commit();
            }catch (Exception e){
                e.printStackTrace();
            }
        }else if (id == R.id.nav_SuccessStory) {
            try{
                SuccessStoryFragment fragment = new SuccessStoryFragment();
                FragmentManager fragmentManager = getSupportFragmentManager();
                fragmentManager.beginTransaction().replace(R.id.frag_container, fragment).addToBackStack(null).commit();
            }catch (Exception e){
                e.printStackTrace();
            }
        }else if (id == R.id.nav_RefundCancellation) {
            try{
                RefundPolicyFragment fragment = new RefundPolicyFragment();
                FragmentManager fragmentManager = getSupportFragmentManager();
                fragmentManager.beginTransaction().replace(R.id.frag_container, fragment).addToBackStack(null).commit();
            }catch (Exception e){
                e.printStackTrace();
            }
        }else if (id == R.id.nav_DeliveryPolicy) {
            try{
                DeliveryPolicyFragment fragment = new DeliveryPolicyFragment();
                FragmentManager fragmentManager = getSupportFragmentManager();
                fragmentManager.beginTransaction().replace(R.id.frag_container, fragment).addToBackStack(null).commit();
            }catch (Exception e){
                e.printStackTrace();
            }
        }else if (id == R.id.nav_AbuseCategory) {
            try{
                AbuseCategoryFragment fragment = new AbuseCategoryFragment();
                FragmentManager fragmentManager = getSupportFragmentManager();
                fragmentManager.beginTransaction().replace(R.id.frag_container, fragment).addToBackStack(null).commit();
            }catch (Exception e){
                e.printStackTrace();
            }
        }else if (id == R.id.nav_PostSuccessStory) {
            try{
                PostSuccessStoryFragment fragment = new PostSuccessStoryFragment();
                FragmentManager fragmentManager = getSupportFragmentManager();
                fragmentManager.beginTransaction().replace(R.id.frag_container, fragment).addToBackStack(null).commit();
            }catch (Exception e){
                e.printStackTrace();
            }
        }
        else if (id == R.id.nav_PrivacyPolicy) {
            try{
                PrivacyPolicyFragment fragment = new PrivacyPolicyFragment();
                FragmentManager fragmentManager = getSupportFragmentManager();
                fragmentManager.beginTransaction().replace(R.id.frag_container, fragment).addToBackStack(null).commit();
            }catch (Exception e){
                e.printStackTrace();
            }
        }
        drawer.closeDrawer(GravityCompat.END);
        return true;
    }


    private  boolean checkAndRequestPermissions() {
        int internet = ContextCompat.checkSelfPermission(this, Manifest.permission.INTERNET);
        int camera = ContextCompat.checkSelfPermission(this, android.Manifest.permission.CAMERA);
        int storage = ContextCompat.checkSelfPermission(this, android.Manifest.permission.WRITE_EXTERNAL_STORAGE);
        int loc = ContextCompat.checkSelfPermission(this, android.Manifest.permission.ACCESS_COARSE_LOCATION);
        int loc2 = ContextCompat.checkSelfPermission(this, android.Manifest.permission.ACCESS_FINE_LOCATION);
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
        if (!listPermissionsNeeded.isEmpty())
        {
            ActivityCompat.requestPermissions(this,listPermissionsNeeded.toArray
                    (new String[listPermissionsNeeded.size()]),REQUEST_ID_MULTIPLE_PERMISSIONS);
            return false;
        }
        return true;
    }
}
