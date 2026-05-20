package com.jashnasolutions.anuragamatrimony.FragmentClass;


import android.annotation.SuppressLint;
import android.app.ProgressDialog;
import android.content.Intent;
import android.graphics.Color;
import android.net.Uri;
import android.os.AsyncTask;
import android.os.Bundle;
import android.util.Log;
import android.view.Gravity;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.TextView;

import com.jashnasolutions.anuragamatrimony.HelperClass.Age;
import com.jashnasolutions.anuragamatrimony.HelperClass.AgeCalculator;
import com.jashnasolutions.anuragamatrimony.HelperClass.BaseFragment;
import com.jashnasolutions.anuragamatrimony.HelperClass.HttpHandler;
import com.jashnasolutions.anuragamatrimony.HomePackage.HoroscopeWebViewActivity;
import com.jashnasolutions.anuragamatrimony.HomePackage.MainPaymentsActivity;
import com.jashnasolutions.anuragamatrimony.HomePackage.ViewProfile;
import com.jashnasolutions.anuragamatrimony.MainActivity;
import com.jashnasolutions.anuragamatrimony.R;
import com.squareup.picasso.Picasso;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.net.URLEncoder;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.StringTokenizer;

public class AboutusFragment extends BaseFragment {

    private WebView webView1;
    private String htmlContent;
    private ProgressDialog progressDialog;

    public AboutusFragment() {
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        final View rootView = inflater.inflate(R.layout.aboutus_fragment, container, false);
        try {
            getActivity().setTitle("About us");
            TextView tsttitles = (TextView) rootView.findViewById(R.id.tsttitles);
            tsttitles.setText("About us");
            tsttitles.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    getActivity().getSupportFragmentManager().popBackStack();
                }
            });

            webView1 = (WebView) rootView.findViewById(R.id.webView1);
            webView1.setBackgroundColor(Color.TRANSPARENT);
//            static data removed and dynamic linked added for this 20-jun-24==>Starts
//            String htmlText = " %s ";
//            String myData = "<p style='text-align: justify;'> <b>" + "Anuraga Matrimonial Center, Mysore" + "</b> "+"is a marriage counseling center serving all sets of Brahmin community for the past 25 years. " +
//                    "It got started as a hobby by Smt.Sreemathi Dattathry with no other intention than a social service to her circle of relatives and friends. Supported by " +
//                    "family and friends, she found immense pleasure to work for the society establishing large database over a period of time <br><br> With her restless attitude, " +
//                    "she started counseling people with dedication and  devotion to enliven marital relationship. Further, it was important for her to understand the pattern " +
//                    "of distress among the parents and the expectations of the present generation of aspirants.<br><br>Being a Branch Manager in State Bank of Mysore," +
//                    " Sri.N Dattathry supported her wife for this movement. After retirement from his service in 2001, he also joined her to serve the society in full time. " +
//                    "With great enthusiasm he maintained all customer details with utmost care.<br><br>Smt. & Sri.N Dattathry have listened to, respected, understood and facilitated " +
//                    "better relationship between those involved in the matrimonial search.<br><br> A thought towards serving the community beyond the geographical limits has led to the" +
//                    " development of this online portal. M/s Millenium Services will facilitate making their dream by development, maintenance and support of this " +
//                    "website www.anuragamatrimony.com<br><br> M/s Millenium Services serving IT industry since 2003, with various activities such as Back Office Process, turnkey " +
//                    "Networking, Web portal development and maintenance, CCTV installations, Data Collection and reporting.<br><br>The purpose of this website is to extend the " +
//                    "services of Anuraga Matrimonial Center to go on-line and help the Community on one platform to find desired life partner. It is solely the vision of our mentors" +
//                    " that drives our team to work.<br><br>Apart from providing the matchmaking platform to the entire community, it extends the services to bring in the various value " +
//                    "based contents to the site & spread knowledge." +
//                    "<br><br><b>1). Exclusive Online Matrimonial Portal for Brahmin Community. </b>" +
//                    "<br><b>2). 100% screening of all customer Profiles.</b>" +
//                    "<br><b>3). First ever Matrimony search across all sections of Brahmin Community.</b>" +
//                    "<br><b>4). SMS & Email Support, Security of Profiles and much more.</b>" +
//                    "<br><br><b>www.anuragamatrimony.com will strive to work towards understanding and building a better society.</b><br><br></p>";
//            webView1.loadData(String.format(htmlText, myData), "text/html", "utf-8");
//            old code commented till here==>20-jun-24

//            New code
            new get_data().execute();
//Ends..
        } catch (Exception ex) {
            ex.printStackTrace();
        }
        return rootView;
    }
    //            New code==>Strats
    private class get_data extends AsyncTask<Void, Void, Void> {
        @Override
        protected void onPreExecute() {
            super.onPreExecute();
            progressDialog = new ProgressDialog(context);
            progressDialog.setMessage("Loading...");
            progressDialog.setIndeterminate(false);
            progressDialog.show();
        }

        @Override
        protected Void doInBackground(Void... voids) {
            try {

                HttpHandler sh = new HttpHandler();
                String url_01 = "https://www.anuragamatrimony.com/json/pages/getsupportpages.php?pagename=about";
                String jsonStr = sh.makeServiceCall(url_01);
                Log.d("CreateResponse", jsonStr.toString());
                JSONObject jsonObj = new JSONObject(jsonStr);
                if (jsonObj != null) {
//                    JSONObject jsonObject = new JSONObject(jsonObj);
                    JSONArray pageContentArray = jsonObj.getJSONArray("pagecontent");
                    StringBuilder htmlContentBuilder = new StringBuilder();
                    for (int i = 0; i < pageContentArray.length(); i++) {
                        JSONObject contentObject = pageContentArray.getJSONObject(i);
                        String content = contentObject.getString("content");
                        // Decode the HTML entities
                        content = android.text.Html.fromHtml(content).toString();
                        htmlContentBuilder.append(content);
                    }
                    htmlContent = htmlContentBuilder.toString();
                }
            } catch (Exception e) {
                e.printStackTrace();
                progressDialog.dismiss();
            }
            return null;
        }

        @SuppressLint("NewApi")
        protected void onPostExecute(Void aVoid) {
            super.onPostExecute(aVoid);
            progressDialog.dismiss();
            webView1.getSettings().setJavaScriptEnabled(true);
            webView1.loadDataWithBaseURL(null, htmlContent, "text/html", "UTF-8", null);

        }
    }
//Ends...
}
