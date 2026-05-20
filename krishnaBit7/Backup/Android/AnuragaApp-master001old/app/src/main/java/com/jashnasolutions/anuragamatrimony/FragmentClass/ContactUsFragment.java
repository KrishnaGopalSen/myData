package com.jashnasolutions.anuragamatrimony.FragmentClass;


import android.annotation.SuppressLint;
import android.app.ProgressDialog;
import android.graphics.Color;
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

import com.jashnasolutions.anuragamatrimony.HelperClass.BaseFragment;
import com.jashnasolutions.anuragamatrimony.HelperClass.HttpHandler;
import com.jashnasolutions.anuragamatrimony.HomePackage.MainPaymentsActivity;
import com.jashnasolutions.anuragamatrimony.R;

import org.json.JSONArray;
import org.json.JSONObject;

public class ContactUsFragment extends BaseFragment {

    private WebView webView1,webView4,webView7,webView8;
    public ContactUsFragment() {
    }
    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        final View rootView = inflater.inflate(R.layout.contactusfragment, container, false);
        try {
            getActivity().setTitle("Contact Us");
            TextView tsttitles =(TextView)rootView.findViewById(R.id.tsttitles);
            tsttitles.setText("Contact Us");
            tsttitles.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    getActivity().getSupportFragmentManager().popBackStack();
                }
            });

            webView1 =(WebView)rootView.findViewById(R.id.webView1);
            webView1.setBackgroundColor(Color.TRANSPARENT);
            //            static data removed and dynamic linked added for this 20-jun-24==>Starts
            webView4 =(WebView)rootView.findViewById(R.id.webView4);
            webView7 =(WebView)rootView.findViewById(R.id.webView7);
            webView8 =(WebView)rootView.findViewById(R.id.webView8);

            webView1.setBackgroundColor(Color.TRANSPARENT);
            String htmlText = " %s ";
//            corrected the string
//            String myData = "<p style='text-align: justify; color:white;'> <b>" + "#&nbsp;&nbsp; " + "</b> "+"21 (Old No.619/A), 4th Cross, 5th Main, <br>Dr.Shivarama Karanth Road,Hanumanthnagar, Bangalore - 560019.<br><br>" +
//                    "<b>"+"Ph : 080 -&nbsp;&nbsp;&nbsp; "+"</b> "+"+91-8105626363.<br><b>"+
//                    "Working Hours&nbsp; :&nbsp;"+"</b>"+"10 AM - 7 PM<br>&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;" +
//                    "&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;( Sunday Holiday )<br>  <a href=\"https://www.google.com/maps/dir/23.2873984,77.4373376/21+(old+No.619%2FA),4th+Cross,5th+Main,Dr,Shivarama+karanth+Road+,Hanumanth+Nagar,Bangalore-560019/@17.8617663,74.5305164,6z/data=!3m1!4b1!4m9!4m8!1m1!4e1!1m5!1m1!1s0x3bae15f551e0d73b:0xd691fa3203e2122!2m2!1d77.5626383!2d12.9434871\">Location</a> <br></p>";
//            New String
            String myData = "<p style='text-align: justify; color:white;font-size:15px'<br>"+
                    "#21 (Old No.619/A), 4th Cross, 5th Main,<br>"+"Dr. Shivarama Karanth Road,<br>"+
                    "Hanumanthnagar,</br>"+"Bangalore - 560019.<br>"+"Ph: +91-8105626363.<br>"+
                    "Working Hours: 10 AM - 7 PM<br>"+"(Sunday Holiday)";
            webView1.getSettings().setJavaScriptEnabled(true);//added
//            webView1.loadData(String.format(htmlText, myData), "text/html", "utf-8");//Commented
            webView1.loadDataWithBaseURL(null, myData, "text/html", "UTF-8", null);//added
//            Ends..
            webView4.setBackgroundColor(Color.TRANSPARENT);
            String htmlText4 = " %s ";
//            corrected the string
//            String myData4 = "<p style='text-align: justify; color:white;'> <b>" + "#&nbsp;&nbsp; " + "</b> "+"No.35, 18th Main, Kamakshi Hospital Road,<br>" +
//                    "Saraswathipuram, Mysore - 570 009.<br><br><b>"+"Ph&nbsp;&nbsp; : -&nbsp;&nbsp;&nbsp; "+"</b>"+"8277246431<br>"+
//                    " <b>"+"Working Hours&nbsp;&nbsp; :&nbsp;"+"</b> "+"11 AM to 1.30 PM <br>" +
//                    "&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;" +
//                    "&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;( Sunday Holiday)<br> <a href=\"  https://g.page/Anuragamatrimony?share\">Location</a><br></p>";
//            webView4.loadData(String.format(htmlText4, myData4), "text/html", "utf-8");
//            New String
            String myData4 = "<p style='text-align: justify; color:white;font-size:15px'<br>"+
                    "No. 35, Ist Cross (18th Main),<br>"+"Kamakshi Hospital Road,<br>"+
                    "Saraswathipuram, </br>"+"Mysore - 570009.\n<br>"+"Ph: +91-8277246431.<br>"+
                    "_____________________________<br><br>" + "No. 79, IInd Floor, Satellite<br>"+
                    "Tower Complex, Koppikar<br>"+"Road,<br>"+"Hubli - 580020.<br>"+
                    "Ph: +91-8105624636.<br>"+"Working Hours:<br> 11 AM - 1.30 PM";
            webView4.getSettings().setJavaScriptEnabled(true);
            webView4.loadDataWithBaseURL(null, myData4, "text/html", "UTF-8", null);
//            Ends..
            webView7.setBackgroundColor(Color.TRANSPARENT);
            String htmlText7 = " %s ";
//            Corrected the string
//            String myData7 = "<p style='text-align: justify; color:white;'> <b>" + "Email : -&nbsp;&nbsp; " + "</b> "+"info@anuragamatrimony.com</p>";
//            webView7.loadData(String.format(htmlText7, myData7), "text/html", "utf-8");
//            New String
            String myData7 = "<p style='text-align: justify; color:white;font-size:15px'<br>"+
                    "info@anuragamatrimony.com";
            webView7.getSettings().setJavaScriptEnabled(true);
            webView7.loadDataWithBaseURL(null, myData7, "text/html", "UTF-8", null);
//            Ends..
            webView8.setBackgroundColor(Color.TRANSPARENT);
            String htmlText8 = " %s ";
//            Corrected the string
//            String myData8 = "<p style='text-align: justify; color:white;'> <b>" + "Help Line &nbsp; :&nbsp;" + "</b> "+"+91-8105626363 ( 9AM - 9PM )</p>";
//            webView8.loadData(String.format(htmlText8, myData8), "text/html", "utf-8");
//            New String
            String myData8 = "<p style='text-align: justify; color:white;font-size:15px'<br>"+
                    "Help Line :<br>"+"+91-8105626363 <br>( 9 AM - 9 PM )";
            webView8.getSettings().setJavaScriptEnabled(true);
            webView8.loadDataWithBaseURL(null, myData8, "text/html", "UTF-8", null);
//Ends..
        }catch (Exception ex){
            ex.printStackTrace();
        }
        return rootView;
    }

}
