package com.jashnasolutions.anuragamatrimony.HomePackage;

import androidx.appcompat.app.AppCompatActivity;

import android.app.ProgressDialog;
import android.os.Bundle;
import android.util.Log;
import android.view.Gravity;
import android.webkit.WebView;
import android.webkit.WebViewClient;

import com.jashnasolutions.anuragamatrimony.R;

public class HoroscopeWebViewActivity extends AppCompatActivity {

    private WebView mwebViewHoro;
    private String url;
    private String uniqID;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_horoscope_web_view);
        
        mwebViewHoro = (WebView) findViewById(R.id.webViewHoro);

        uniqID = getIntent().getStringExtra("profileID");
        Log.e("horoWebUniqueid", uniqID);
        url = "https://www.anuragamatrimony.com/webview_horoscope_svg.php?id="+uniqID;
        startWebView(url);
        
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
                    progressDialog = new ProgressDialog(HoroscopeWebViewActivity.this);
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
//        webView.getSettings().setLoadWithOverviewMode(true);
//        webView.getSettings().setUseWideViewPort(true);
        mwebViewHoro.setScrollBarStyle(WebView.SCROLLBARS_INSIDE_OVERLAY);
//        webView.setScrollbarFadingEnabled(false);
//        webView.setInitialScale(0);
        mwebViewHoro.loadUrl(url);
//
//
    }
}