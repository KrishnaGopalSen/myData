package com.jashnasolutions.anuragamatrimony.HomePackage;

import android.app.ProgressDialog;
import android.content.ActivityNotFoundException;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;

import android.util.Log;
import android.view.Gravity;
import android.view.Window;
import android.webkit.WebResourceRequest;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.Toast;

import com.jashnasolutions.anuragamatrimony.R;

public class MainPaymentsActivity extends AppCompatActivity {
    String userdataID,membership_id,membership_name,membership_contact,membership_days;
    String membership_months,membership_amount,member_id,member_name,member_email,member_mobile,txn_amount,membership_amt;
    private WebView webView;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        requestWindowFeature(Window.FEATURE_NO_TITLE);
        setContentView(R.layout.activity_main2);

        userdataID = getIntent().getStringExtra("userdataID");
        membership_id = getIntent().getStringExtra("membership_id");
        membership_name = getIntent().getStringExtra("membership_name");
        membership_contact = getIntent().getStringExtra("membership_contact");
        membership_days = getIntent().getStringExtra("membership_days");
        membership_months = getIntent().getStringExtra("membership_months");
        membership_amount = getIntent().getStringExtra("membership_amount");
        membership_amt = getIntent().getStringExtra("membership_amt");
        member_id = getIntent().getStringExtra("member_id");
        member_name = getIntent().getStringExtra("member_name");
        member_email = getIntent().getStringExtra("member_email");
        member_mobile = getIntent().getStringExtra("member_mobile");
        txn_amount = getIntent().getStringExtra("txn_amount");
        webView = (WebView) findViewById(R.id.webView1);
//        Commented by VN on 22Aug23 for new buymembership activity
        Log.e("BuyMembership txn_Amt: ", txn_amount );
//        String url ="https://www.anuragamatrimony.com/json/payment/buymembership.php?membership_id=" +membership_id+"&membership_name="+membership_name+
//                "&membership_contact="+membership_contact+"&membership_days="+membership_days+"&membership_months="+membership_months+
//                "&membership_amount="+membership_amount+"&member_id="+member_id+"&member_name="+member_name+"&member_email="+member_email+
//                "&member_mobile=" +member_mobile+"&txn_amount="+txn_amount+"&membership_amt="+membership_amt;
        String url ="https://www.anuragamatrimony.com/json/payment/buymembershipnew.php?membership_id=" +membership_id+"&membership_name="+membership_name+
                "&membership_contact="+membership_contact+"&membership_days="+membership_days+"&membership_months="+membership_months+
                "&membership_amount="+membership_amount+"&member_id="+member_id+"&member_name="+member_name+"&member_email="+member_email+
                "&member_mobile=" +member_mobile+"&txn_amount="+txn_amount+"&membership_amt="+membership_amt;
        startWebView(url);
    }

    private void startWebView(String url) {

        webView.setWebViewClient(new WebViewClient() {

            ProgressDialog progressDialog = null;


            public boolean shouldOverrideUrlLoading(WebView view, WebResourceRequest request) {
                String requestUrl = request.getUrl().toString();
                return handleUrl(view, requestUrl);
            }


            @Override
            @SuppressWarnings("deprecation")
            public boolean shouldOverrideUrlLoading(WebView view, String url) {
                return handleUrl(view, url);
            }

            // ✅ Core UPI + normal URL handler
            private boolean handleUrl(WebView view, String url) {
                try {
                    // UPI app deep links — open external app
                    if (url.contains("phonepe://")
                            || url.contains("tez://")
                            || url.contains("paytmmp://")
                            || url.contains("upi://")
                            || url.contains("gpay://")
                            || url.contains("bhim://")) {

                        Intent intent = new Intent(Intent.ACTION_VIEW);
                        intent.setData(Uri.parse(url));

                        // Check if any UPI app can handle this
                        if (intent.resolveActivity(getPackageManager()) != null) {
                            startActivity(intent);
                        } else {
                            Toast.makeText(
                                    MainPaymentsActivity.this,
                                    "No UPI app found. Please install PhonePe, GPay or Paytm.",
                                    Toast.LENGTH_LONG
                            ).show();
                        }
                        return true; // don't load in WebView
                    }

                } catch (ActivityNotFoundException e) {
                    e.printStackTrace();
                    view.stopLoading();
                    Toast.makeText(
                            MainPaymentsActivity.this,
                            "UPI supported applications not found",
                            Toast.LENGTH_LONG
                    ).show();
                    return true;
                }
                view.loadUrl(url);
                return true;
            }

            @Override
            public void onLoadResource(WebView view, String url) {
                if (progressDialog == null) {
                    progressDialog = new ProgressDialog(MainPaymentsActivity.this);
                    progressDialog.getWindow().setGravity(Gravity.TOP);
                    progressDialog.setMessage("Please wait...");
                    progressDialog.show();
                }
            }

            @Override
            public void onPageFinished(WebView view, String url) {
                try {
                    if (progressDialog != null && progressDialog.isShowing()) {
                        progressDialog.dismiss();
                        progressDialog = null; // ✅ reset to avoid stale reference
                    }
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        });

        webView.getSettings().setJavaScriptEnabled(true);
        webView.getSettings().setLoadWithOverviewMode(true);
        webView.getSettings().setUseWideViewPort(true);
        webView.setScrollBarStyle(WebView.SCROLLBARS_OUTSIDE_OVERLAY);
        webView.setScrollbarFadingEnabled(false);
        webView.setInitialScale(10);
        webView.loadUrl(url);
    }

/*    private void startWebView(String url) {

        webView.setWebViewClient(new WebViewClient() {
            ProgressDialog progressDialog = null;
            public boolean shouldOverrideUrlLoading(WebView view, String url) {
                view.loadUrl(url);
                return true;
            }
            public void onLoadResource (WebView view, String url) {
                if (progressDialog == null) {
                    progressDialog = new ProgressDialog(MainPaymentsActivity.this);
                    progressDialog.getWindow().setGravity(Gravity.TOP);
                    progressDialog.setMessage("Please wait...");
                    progressDialog.show();
                }
            }
            public void onPageFinished(WebView view, String url) {
                try{
                    if (progressDialog.isShowing()) {
                        progressDialog.dismiss();
                    }
                }catch(Exception exception){
                    exception.printStackTrace();
                }
            }

        });
        webView.getSettings().setJavaScriptEnabled(true);
        webView.getSettings().setLoadWithOverviewMode(true);
        webView.getSettings().setUseWideViewPort(true);
        webView.setScrollBarStyle(WebView.SCROLLBARS_OUTSIDE_OVERLAY);
        webView.setScrollbarFadingEnabled(false);
        webView.setInitialScale(10);
        webView.loadUrl(url);


    }*/
    @Override
    public void onBackPressed() {
        if(webView.canGoBack()) {
            webView.goBack();
        } else {
            super.onBackPressed();
        }
    }
//    @RequiresApi(api = Build.VERSION_CODES.JELLY_BEAN)
//    @Override
//    public boolean onKeyDown(int keyCode, KeyEvent event) {
//        //Handle the back button
//        if(keyCode == KeyEvent.KEYCODE_BACK) {
//                    Intent intent1  = new Intent(getApplicationContext(), DashboardActivity.class);
//                    startActivity(intent1);
//                    finishAffinity();
//            return true;
//        }
//        else {
//            return super.onKeyDown(keyCode, event);
//        }
//
//    }
}