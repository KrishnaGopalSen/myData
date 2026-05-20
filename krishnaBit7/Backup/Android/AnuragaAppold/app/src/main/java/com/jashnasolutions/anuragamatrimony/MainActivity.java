package com.jashnasolutions.anuragamatrimony;

import android.app.Dialog;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.app.ProgressDialog;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.IntentSender;
import android.content.SharedPreferences;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.net.Uri;
import android.os.AsyncTask;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.provider.Settings;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.core.app.NotificationCompat;
import androidx.localbroadcastmanager.content.LocalBroadcastManager;
import androidx.appcompat.app.AppCompatActivity;
import android.text.TextUtils;
import android.util.Log;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import android.widget.TextView;
import android.widget.Toast;

import com.google.android.gms.tasks.OnSuccessListener;
import com.google.android.gms.tasks.Task;
import com.google.android.material.snackbar.Snackbar;
import com.google.android.play.core.appupdate.AppUpdateInfo;
import com.google.android.play.core.appupdate.AppUpdateManager;
import com.google.android.play.core.appupdate.AppUpdateManagerFactory;
import com.google.android.play.core.install.InstallState;
import com.google.android.play.core.install.InstallStateUpdatedListener;
import com.google.android.play.core.install.model.AppUpdateType;
import com.google.android.play.core.install.model.InstallStatus;
import com.google.android.play.core.install.model.UpdateAvailability;
import com.jashnasolutions.anuragamatrimony.HelperClass.PrefManager;
import com.jashnasolutions.anuragamatrimony.LoginPackage.LoginActivity;
import com.jashnasolutions.anuragamatrimony.Notifactions.app.Config;
import com.jashnasolutions.anuragamatrimony.Notifactions.util.NotificationUtils;
import com.google.firebase.iid.FirebaseInstanceId;
import com.google.firebase.messaging.FirebaseMessaging;

import org.jsoup.Jsoup;
import org.jsoup.nodes.Document;
import org.jsoup.select.Elements;

import java.io.IOException;
import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {

    private static final String TAG = MainActivity.class.getSimpleName();
    private BroadcastReceiver mRegistrationBroadcastReceiver;
    private TextView txtRegId, txtMessage;

    TextView  txtviewmarq1;
    String message;
    public static final int REQUEST_ID_MULTIPLE_PERMISSIONS = 1;
    private final Handler handler = new Handler();
    private ProgressDialog mProgressDialog;
    private String url;
    private ArrayList<String> mAuthorNameList = new ArrayList<>();
    private ArrayList<String> mBlogUploadDateList = new ArrayList<>();
    private ArrayList<String> mBlogTitleList = new ArrayList<>();
    TextView txtdata;
    String mAuthorName,resultss,Stringstr;
    String version;
    //  New Declaration for update App ===>Starts 17-Apr-23
    private AppUpdateManager appUpdateManager ;
    private final int APP_UPDATE = 100;
//    New Declaration for update App == >Ends

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        requestWindowFeature(Window.FEATURE_NO_TITLE);
        setContentView(R.layout.content_main);

        if (isOnline()) {
            txtviewmarq1 =(TextView)findViewById(R.id.txtviewmarq1);
            txtviewmarq1.setSelected(true);

            String PACKAGE_NAME = getApplicationContext().getPackageName();
//            Corrected the URL - 17-Apr-23 ===>Starts
//            url = "https://play.google.com/store/apps/details?id=com.bit7informatics.anuragamatrimony";
            url = "https://play.google.com/store/apps/details?id=com.jashnasolutions.anuragamatrimony";
//            Ends..
//            new Description().execute();

            UpdateApp();

//            new Handler().postDelayed(new Runnable() {
//                public void run() {
//                    Intent i = new Intent(MainActivity.this, LoginActivity.class);
//                    startActivity(i);
//                    finish();
//                }
//            }, 5000);

            Toast.makeText(MainActivity.this, "Connected to Internet", Toast.LENGTH_SHORT).show();
        } else {

            final Dialog dialog = new Dialog(MainActivity.this);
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

        mRegistrationBroadcastReceiver = new BroadcastReceiver() {
            @Override
            public void onReceive(Context context, Intent intent) {
                if (intent.getAction().equals(Config.REGISTRATION_COMPLETE)) {
                    FirebaseMessaging.getInstance().subscribeToTopic(Config.TOPIC_GLOBAL);

                    displayFirebaseRegId();

                } else if (intent.getAction().equals(Config.PUSH_NOTIFICATION)) {
                    // new push notification is received
                    message = intent.getStringExtra("message");
                    addNotification();
                    Toast.makeText(getApplicationContext(), message, Toast.LENGTH_LONG).show();

                }
            }
        };
        String refreshedToken = FirebaseInstanceId.getInstance().getToken();
        refreshedPushToken(refreshedToken);
        displayFirebaseRegId();

    }

    private void UpdateApp() {
        //                New Code Starts =>>>>
        appUpdateManager = AppUpdateManagerFactory.create(getApplicationContext());
        Log.e( "appUpdateManager: ", String.valueOf(appUpdateManager));
        Task<AppUpdateInfo> appUpdateInfoTask = appUpdateManager.getAppUpdateInfo();
        Log.e( "AppInfo: ", String.valueOf(appUpdateManager.getAppUpdateInfo()));

        appUpdateInfoTask.addOnSuccessListener(new OnSuccessListener<AppUpdateInfo>() {
            @Override
            public void onSuccess(AppUpdateInfo appUpdateInfo) {
                Log.e( "UpdateAvailability: ", String.valueOf(appUpdateInfo.updateAvailability()));
                Log.e( "UpdateAvailability: ", String.valueOf(UpdateAvailability.UPDATE_AVAILABLE));
                if (appUpdateInfo.updateAvailability() == UpdateAvailability.UPDATE_AVAILABLE
                        && appUpdateInfo.isUpdateTypeAllowed(AppUpdateType.FLEXIBLE)) {
                    Log.e( "In UpdateAvailability: ", String.valueOf(UpdateAvailability.UPDATE_AVAILABLE));
                    // Request an immediate update.
                    try {
                        appUpdateManager.startUpdateFlowForResult(appUpdateInfo,AppUpdateType.FLEXIBLE,MainActivity.this,
                                APP_UPDATE);
                    } catch (IntentSender.SendIntentException e) {
                        throw new RuntimeException(e);
                    }
                }
                else {
                    Log.e( "else: ", "else of update available");
                    Intent i = new Intent(MainActivity.this, LoginActivity.class);
                    startActivity(i);
                    finish();
                }
            }
        });
        appUpdateManager.registerListener(installStateUpdatedListener);
//                New code Ends...===>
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

    private class Description extends AsyncTask<Void, Void, Void> {
        String desc;

        @Override
        protected void onPreExecute() {
            super.onPreExecute();
            mProgressDialog = new ProgressDialog(MainActivity.this);
            mProgressDialog.setMessage("Loading...");
            mProgressDialog.setIndeterminate(false);
            mProgressDialog.show();
        }

        @Override
        protected Void doInBackground(Void... params) {
            try {
                Document mBlogDocument = Jsoup.connect(url).userAgent("Opera").get();
                Elements mElementDataSize = mBlogDocument.select("div[class=BgcNfc]");
                int mElementSize = mElementDataSize.size();
                Log.e("mElementSize", String.valueOf(mElementSize));
                for (int i = 0; i < mElementSize; i++) {
                    Elements mElementAuthorName = mBlogDocument.select("span[class=htlgb]").select("span").eq(i);
                    mAuthorName = mElementAuthorName.text();
                    Log.e("mAuthorName", mAuthorName);
                    Elements mElementBlogUploadDate = mBlogDocument.select("div[class=BgcNfc]").eq(i);
                    String mBlogUploadDate = mElementBlogUploadDate.text();
                    mBlogUploadDateList.add(mBlogUploadDate);

                    boolean flag = false;
                    for (int ii = 0; ii < mAuthorNameList.size(); ii++) {
                        String mAuthorName1 = mAuthorNameList.get(ii);
                        Log.e("flag in for", String.valueOf(flag));
                        if (mAuthorName1.equals(mAuthorName)) {
                            flag = true;
                            break;
                        }
                    }
                    Log.e("flag after for", String.valueOf(flag));
                    if (flag == false) {
                        mAuthorNameList.add(mAuthorName);
                        flag = false;
                    }
                    Log.e("mAuthorNameList size", String.valueOf(mAuthorNameList.size()));

                }
            } catch (IOException e) {
                e.printStackTrace();
            }
            return null;
        }

        @Override
        protected void onPostExecute(Void result) {
            mProgressDialog.dismiss();
            for (int w = 0; w < mAuthorNameList.size(); w++) {
                mBlogTitleList.add(mBlogUploadDateList.get(w) + " - " + mAuthorNameList.get(w));
            }
            try {
                PackageInfo pInfo = MainActivity.this.getPackageManager().getPackageInfo(getPackageName(), 0);
                version = pInfo.versionName;
                for (String curVal : mAuthorNameList) {
                    Log.e("mAuthorNameList",curVal);
                    if (curVal.contains(version)) {
                        Stringstr = curVal.toString().trim();
                        Log.e("Stringstr",Stringstr);
                        Log.e("version",version);
                    }
                }
                //                Commented By VN 17-Apr-23 to correct logic of App Update
//                if (version.equals(Stringstr)) {
//                    new Handler().postDelayed(new Runnable() {
//                        @RequiresApi(api = Build.VERSION_CODES.JELLY_BEAN)
//                        public void run() {
//                            Intent i = new Intent(MainActivity.this, LoginActivity.class);
//                            startActivity(i);
//                            finishAffinity();
//                        }
//                    }, 000);
//                } else {
////                    Commented By VN 4-july-22 Starts
//                    final Dialog dialog = new Dialog(MainActivity.this,android.R.style.Theme_Translucent_NoTitleBar_Fullscreen);
//                    dialog.requestWindowFeature(Window.FEATURE_NO_TITLE);
//                    dialog.setCancelable(false);
//                    dialog.setContentView(R.layout.dialoginternerupdate);
//                    TextView txtupdate = (TextView) dialog.findViewById(R.id.txtupdate);
//                    txtupdate.setText(Stringstr);
//                    TextView txtcureent = (TextView) dialog.findViewById(R.id.txtcureent);
//                    txtcureent.setText(version);
//                    TextView update = (TextView) dialog.findViewById(R.id.Settings);
//                    update.setOnClickListener(new View.OnClickListener() {
//                        @Override
//                        public void onClick(View v) {
//                            Intent intent = new Intent(android.content.Intent.ACTION_VIEW);
//                            intent.setData(Uri.parse(url));
//                            startActivity(intent);
//                        }
//                    });
//                    TextView ok = (TextView) dialog.findViewById(R.id.ok);
//                    ok.setOnClickListener(new View.OnClickListener() {
//                        @Override
//                        public void onClick(View v) {
//                            new Handler().postDelayed(new Runnable() {
//                                @RequiresApi(api = Build.VERSION_CODES.JELLY_BEAN)
//                                public void run() {
//                                    Intent i = new Intent(MainActivity.this, LoginActivity.class);
//                                    startActivity(i);
//                                    finishAffinity();
//                                }
//                            }, 500);
//                            dialog.dismiss();
//                        }
//                    });
//                    dialog.show();
//                    dialog.getWindow().setLayout(WindowManager.LayoutParams.MATCH_PARENT, WindowManager.LayoutParams.WRAP_CONTENT);
////              Added By VN 4-july-22 Do not show Update Notification popup just call login activity
//                     new Handler().postDelayed(new Runnable() {
//                        @RequiresApi(api = Build.VERSION_CODES.JELLY_BEAN)
//                        public void run() {
//                            Intent i = new Intent(MainActivity.this, LoginActivity.class);
//                            startActivity(i);
//                            finishAffinity();
//                        }
//                    }, 2000);
////               Ends..
//                }

                //                Commented End===>

            } catch (PackageManager.NameNotFoundException e) {
                e.printStackTrace();
            }

        }
    }
    //New code for App update
    private InstallStateUpdatedListener installStateUpdatedListener = new InstallStateUpdatedListener() {
        @Override
        public void onStateUpdate(@NonNull InstallState installState) {
            Log.e( "install status ", String.valueOf(installState.installStatus()));
            Log.e( "Downloaded status ", String.valueOf(InstallStatus.DOWNLOADED));
            if(installState.installStatus()== InstallStatus.DOWNLOADED){
                showCompletedStatus();
            }
            if (installState.installStatus() == InstallStatus.INSTALLED){
                Intent i = new Intent(MainActivity.this, LoginActivity.class);
                startActivity(i);
                finish();
            }
            if (installState.installStatus() == InstallStatus.FAILED){
                Toast.makeText(MainActivity.this,"Installation Failed", Toast.LENGTH_SHORT).show();
                Intent i = new Intent(MainActivity.this, LoginActivity.class);
                startActivity(i);
                finish();
                int errorCode = installState.installErrorCode();
                // Handle the installation failure and notify the user
                Log.e("Install failed", "Error code: " + errorCode);
            }

        }
    };
    @Override
    protected void onStop() {
        if(appUpdateManager!=null)
            appUpdateManager.unregisterListener(installStateUpdatedListener);
        super.onStop();
    }

    private void showCompletedStatus() {
        Log.e( "showCompletedStatus: ", "ComplteStatus" );
        Snackbar snackbar = Snackbar.make(findViewById(android.R.id.content),
                "New App is ready!!",Snackbar.LENGTH_INDEFINITE);
        snackbar.setAction("Install", new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                appUpdateManager.completeUpdate();
                Log.e( "getintent ", String.valueOf(getIntent()));
                // Restart the app
//                Intent intent = getIntent();
//                finish();
//                startActivity(intent);
//                Intent i = new Intent(MainActivity.this, LoginActivity.class);
//                startActivity(i);
//                finish();
            }
        });
        snackbar.show();

    }

    @Override
    protected void onActivityResult(int requestCode, int resultCode, @Nullable Intent data) {
        Log.e( "result code ", String.valueOf(resultCode));
        if(requestCode== APP_UPDATE && resultCode !=RESULT_OK)
        {
            Toast.makeText(MainActivity.this,"You have canceled the Update",Toast.LENGTH_SHORT).show();
            Intent i = new Intent(MainActivity.this, LoginActivity.class);
            startActivity(i);
            finish();
        }
//        Intent i = new Intent(MainActivity.this, LoginActivity.class);
//        startActivity(i);
//        finish();
        super.onActivityResult(requestCode, resultCode, data);

    }
//New code for Update Status ==>Ends..

    private void displayFirebaseRegId() {
        SharedPreferences pref = getApplicationContext().getSharedPreferences(Config.SHARED_PREF, 0);
        String regId = pref.getString("regId", null);
        Log.e(TAG, "Firebase reg id: " + regId);
        if (!TextUtils.isEmpty(regId)){}
//            txtRegId.setText("Firebase Reg Id: " + regId);
//        else
//            txtRegId.setText("Firebase Reg Id is not received yet!");
    }

    @Override
    protected void onResume() {
        super.onResume();

        LocalBroadcastManager.getInstance(this).registerReceiver(mRegistrationBroadcastReceiver,
                new IntentFilter(Config.REGISTRATION_COMPLETE));
        LocalBroadcastManager.getInstance(this).registerReceiver(mRegistrationBroadcastReceiver,
                new IntentFilter(Config.PUSH_NOTIFICATION));
        NotificationUtils.clearNotifications(getApplicationContext());
    }

    @Override
    protected void onPause() {
        LocalBroadcastManager.getInstance(this).unregisterReceiver(mRegistrationBroadcastReceiver);
        super.onPause();
    }

    private void addNotification() {
        String ipAddress = getApplicationContext().getResources().getString(R.string.app_name);

        NotificationCompat.Builder builder =
                new NotificationCompat.Builder(this)
                        .setSmallIcon(R.mipmap.logo)
                        .setContentTitle(ipAddress)
                        .setContentText(message);

        Intent notificationIntent = new Intent(this, MainActivity.class);
        PendingIntent contentIntent = PendingIntent.getActivity(this, 0, notificationIntent,
                PendingIntent.FLAG_UPDATE_CURRENT);
        builder.setContentIntent(contentIntent);
        NotificationManager manager = (NotificationManager) getSystemService(Context.NOTIFICATION_SERVICE);
        manager.notify(0, builder.build());
    }

    private void refreshedPushToken(String refreshedToken) {
        new PrefManager(this).refreshedPushToken(refreshedToken);
    }
}

