package com.jashnasolutions.anuragamatrimony.EditProfilePackage;

import android.annotation.SuppressLint;
import android.app.ProgressDialog;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.graphics.Color;
import android.os.AsyncTask;
import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;
import android.text.Html;
import android.util.Log;
import android.view.View;
import android.view.Window;
import android.webkit.WebView;
import android.widget.CheckBox;
import android.widget.TextView;

import com.jashnasolutions.anuragamatrimony.HelperClass.HttpHandler;
import com.jashnasolutions.anuragamatrimony.HelperClass.JSONParser;
import com.jashnasolutions.anuragamatrimony.HomePackage.MainPaymentsActivity;
import com.jashnasolutions.anuragamatrimony.HomePackage.MainPaymentsActivity1;
import com.jashnasolutions.anuragamatrimony.R;

import org.json.JSONArray;
import org.json.JSONObject;

import java.net.URLEncoder;

public class MymembershipActivity extends AppCompatActivity {

    private WebView webView1,webView2,webView3,webView4;
    private TextView txtPlatinium,txtGold,txtsilver;
    private TextView txt1,txt2,txt3,txt4,txt5,txt6,txt7,txt8,txt9,txt10,txt12,txt13,txtastrodetail,txtastrodetail1,txtastrodetail2;
    private  CheckBox chkastro,chkastro1,chkastro2;

    private ProgressDialog pDialog;
    SharedPreferences pref;
    SharedPreferences.Editor editor;
    JSONParser jsonParserc = new JSONParser();
    String  uniqID,mobile,name,emailID,userdataID,membership_amt,membership_amt1,membership_amt2;
    private TextView viewsilver,viewGOLD,viewPlatinium,paysilver,payGolds,payplatim;
    private CardView cardviewsilver,cardviewGold,cardviewPlatinium,cardviewFree;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        requestWindowFeature(Window.FEATURE_NO_TITLE);
        setContentView(R.layout.activity_mymembership);
        try {

            new Profile_View().execute();

            webView1 =(WebView)findViewById(R.id.webView1);
            webView2 =(WebView)findViewById(R.id.webView2);
            webView3 =(WebView)findViewById(R.id.webView3);
            webView4 =(WebView)findViewById(R.id.webView4);
            viewsilver =(TextView)findViewById(R.id.viewsilver);
            viewGOLD =(TextView)findViewById(R.id.viewGOLD);
            viewPlatinium =(TextView)findViewById(R.id.viewPlatinium);
            paysilver =(TextView)findViewById(R.id.paysilver);
            payGolds =(TextView)findViewById(R.id.payGolds);
            payplatim =(TextView)findViewById(R.id.payplatim);
            cardviewsilver =(CardView)findViewById(R.id.cardviewsilver);
            cardviewGold =(CardView)findViewById(R.id.cardviewGold);
            cardviewPlatinium =(CardView)findViewById(R.id.cardviewPlatinium);
            cardviewFree=(CardView)findViewById(R.id.cardviewFree);
            cardviewsilver.setVisibility(cardviewsilver.GONE);
            cardviewGold.setVisibility(cardviewGold.GONE);
            cardviewPlatinium.setVisibility(cardviewPlatinium.GONE);
            cardviewFree.setVisibility(cardviewFree.VISIBLE);
            chkastro =(CheckBox) findViewById(R.id.chkastro);
            chkastro1 =(CheckBox) findViewById(R.id.chkastro1);
            chkastro2 =(CheckBox) findViewById(R.id.chkastro2);
            txtastrodetail =(TextView) findViewById(R.id.txtastrodetail);
            txtastrodetail1 =(TextView) findViewById(R.id.txtastrodetail1);
            txtastrodetail2 =(TextView) findViewById(R.id.txtastrodetail2);



            txt1 =(TextView)findViewById(R.id.txt1);
            txt2 =(TextView)findViewById(R.id.txt2);
            txt3 =(TextView)findViewById(R.id.txt3);
            txt4 =(TextView)findViewById(R.id.txt4);
            txt5 =(TextView)findViewById(R.id.txt5);
            txt6 =(TextView)findViewById(R.id.txt6);
            txt7 =(TextView)findViewById(R.id.txt7);
            txt8 =(TextView)findViewById(R.id.txt8);
            txt9 =(TextView)findViewById(R.id.txt9);
            txt10 =(TextView)findViewById(R.id.txt10);
            txt12 =(TextView)findViewById(R.id.txt12);
            txt13 =(TextView)findViewById(R.id.txt13);

            txtPlatinium =(TextView)findViewById(R.id.txtPlatinium);
            txtGold =(TextView)findViewById(R.id.txtGold);
            txtsilver =(TextView)findViewById(R.id.txtsilver);
            txt10.setVisibility(txt10.GONE);
            txt12.setVisibility(txt12.GONE);
            txt13.setVisibility(txt13.GONE);



            String sMS = "Subscription Period &nbsp;:<b>&nbsp;&nbsp;2 years</b>";
            txt1.setText(Html.fromHtml(sMS));
            String sMS2 = "Package Cost &nbsp;:<b>&nbsp;&nbsp;Rs 5000/- </b>";
            txt2.setText(Html.fromHtml(sMS2));
            String sMS3 = "Allowed Contacts/Address&nbsp;:<b>&nbsp;&nbsp;200 </b>";
            txt3.setText(Html.fromHtml(sMS3));
            String sMS13 = "Astro Match Plan &nbsp;:<b>&nbsp;&nbsp;Rs 500/- </b>";
            txt13.setText(Html.fromHtml(sMS13));

            final CheckBox chk3 = (CheckBox) findViewById(R.id.chkastro2);
            chk3.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    boolean checked = ((CheckBox) v).isChecked();
                    // Check which checkbox was clicked
                    if (checked){
                        txt13.setVisibility(txt13.VISIBLE);
                        membership_amt="1";
                    }
                    else{
                        txt13.setVisibility(txt13.GONE);
                        membership_amt="0";
                    }
                }
            });


            webView1.setBackgroundColor(Color.TRANSPARENT);
            String htmlText = " %s ";
            String myData =
                    "<p style='text-align: justify;'> "+
                            "*&nbsp; Profile Registration & Management.<br>"+
                            "*&nbsp; Upload your Photograph & Horoscope.<br>"+
                            "*&nbsp; Building profile and Selecting of<br>&nbsp;&nbsp;&nbsp;&nbsp;photographs.<br>"+
                            "*&nbsp; Use various options to Search Suitable<br>&nbsp;&nbsp;&nbsp;&nbsp;Profiles.<br>"+
                            "*&nbsp; Personal Filtering options with matching<br>&nbsp;&nbsp;&nbsp;&nbsp;Gotra and Star.<br>"+
                            "*&nbsp; Shortlist & Manage Suitable Profiles.<br>"+
                            "*&nbsp; Express Interest to other Members.<br>"+
                            "*&nbsp; Profile Display to other Suitable Members.<br>"+
                            "*&nbsp; Receive Interest from other Members.<br>"+
                            "*&nbsp; Accept or Decline Interests received from<br>&nbsp;&nbsp;&nbsp;&nbsp;members.<br>"+
                            "*&nbsp; Access to Verified Phone Numbers and<br>&nbsp;&nbsp;&nbsp;&nbsp;other contact details.<br>"+
                            "*&nbsp; Send and Receive Personalized Messages.<br>"+
                            "*&nbsp; Personalised Match making Service.<br>"+
                            "*&nbsp; Profile reference to other members.<br>"+
                            "*&nbsp; Meeting Co-ordination among families.<br>"+
                            "*&nbsp; Free Suggestion and Guidance.<br>"+
                            "*&nbsp; Compulsory Counselling to Brides,<br>&nbsp;&nbsp;&nbsp;&nbsp;Bridegrooms, Parents /Guardians.<br></p>";
            webView1.loadData(String.format(htmlText, myData), "text/html", "utf-8");

            TextView txtviews =(TextView)findViewById(R.id.txtviews);
            String mat = "Please discuss with us on <b><font color=#E20101> 8105626363 </font></b> before option this package. " ;
            txtviews.setText(Html.fromHtml(mat));

            txtPlatinium.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    try{
                        Intent int1 = new Intent(getApplicationContext(), MainPaymentsActivity.class);
                        int1.putExtra("userdataID",userdataID);
                        int1.putExtra("membership_id","3");
                        int1.putExtra("membership_name","Platinium");
                        int1.putExtra("membership_contact","200");
                        int1.putExtra("membership_days","730");
                        int1.putExtra("membership_months","24");
                        int1.putExtra("membership_amount","5000");
                        int1.putExtra("membership_amt",membership_amt);
                        int1.putExtra("member_id",uniqID);
                        int1.putExtra("member_name",name);
                        int1.putExtra("member_email",emailID);
                        int1.putExtra("member_mobile",mobile);
                        int1.putExtra("txn_amount","5000");
                        startActivity(int1);
                    }catch (Exception e){
                        finish();
                    }
                }
            });

            String sMS4 = "Subscription Period &nbsp;:<b>&nbsp;&nbsp;360 Days</b>";
            txt4.setText(Html.fromHtml(sMS4));
            String sMS5 = "Package Cost &nbsp;:<b>&nbsp;&nbsp;Rs 1500/- </b>";
            txt5.setText(Html.fromHtml(sMS5));
            String sMS6 = "Allowed Contacts/Address&nbsp;:<b>&nbsp;&nbsp;100 </b>";
            txt6.setText(Html.fromHtml(sMS6));
            String sMS12 = "Astro Match Plan &nbsp;:<b>&nbsp;&nbsp;Rs 500/- </b>";
            txt12.setText(Html.fromHtml(sMS12));

            final CheckBox chk1 = (CheckBox) findViewById(R.id.chkastro1);
            chk1.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    boolean checked = ((CheckBox) v).isChecked();
                    // Check which checkbox was clicked
                    if (checked){
                        txt12.setVisibility(txt12.VISIBLE);
                        membership_amt="1";
                    }
                    else{
                        txt12.setVisibility(txt12.GONE);
                        membership_amt="0";
                    }
                }
            });


            webView2.setBackgroundColor(Color.TRANSPARENT);
            String htmlText1 = " %s ";
            String myData1 =
                    "<p style='text-align: justify;'> "+
                            "*&nbsp; Profile Registration & Management.<br>"+
                            "*&nbsp; Upload your Photograph & Horoscope.<br>"+
                            "*&nbsp; Use various options to Search Suitable<br>&nbsp;&nbsp;&nbsp;&nbsp;Profiles.<br>"+
                            "*&nbsp; Personal Filtering options with matching<br>&nbsp;&nbsp;&nbsp;&nbsp;Gotra and Star.<br>"+
                            "*&nbsp; Shortlist & Manage Suitable Profiles.<br>"+
                            "*&nbsp; Express Interest to other Members.<br>"+
                            "*&nbsp; Profile Display to other Suitable Members.<br>"+
                            "*&nbsp; Receive Interest from other Members.<br>"+
                            "*&nbsp; Accept or Decline Interests received from<br>&nbsp;&nbsp;&nbsp;&nbsp;members.<br>"+
                            "*&nbsp; Access to Verified Phone Numbers and<br>&nbsp;&nbsp;&nbsp;&nbsp;other contact details.<br>"+
                            "*&nbsp; Send and Receive Personalized Messages.<br>"+
                            "*&nbsp; Free Suggestion and Guidance.<br>"+
                            "*&nbsp; Free Counselling to Brides, Bridegrooms,<br>&nbsp;&nbsp;&nbsp;&nbsp;Parents /Guardians.<br></p>";
            webView2.loadData(String.format(htmlText1, myData1), "text/html", "utf-8");

            txtGold.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    try{
                        Intent int1 = new Intent(getApplicationContext(), MainPaymentsActivity.class);
                        int1.putExtra("userdataID",userdataID);
                        int1.putExtra("membership_id","2");
                        int1.putExtra("membership_name","Gold");
                        int1.putExtra("membership_contact","100");
                        int1.putExtra("membership_days","360");
                        int1.putExtra("membership_months","12");
                        int1.putExtra("membership_amount","1500");
                        int1.putExtra("membership_amt",membership_amt);
                        int1.putExtra("member_id",uniqID);
                        int1.putExtra("member_name",name);
                        int1.putExtra("member_email",emailID);
                        int1.putExtra("member_mobile",mobile);
                        int1.putExtra("txn_amount","1500");
                        startActivity(int1);
                    }catch (Exception e){
                        finish();
                    }
                }
            });

            txtastrodetail.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    try{
                        Intent ints = new Intent(getApplicationContext(), MainPaymentsActivity1.class);
                        startActivity(ints);
                    }catch (Exception e){
                        e.printStackTrace();
                    }
                }
            });
            txtastrodetail1.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    try{
                        Intent ints = new Intent(getApplicationContext(), MainPaymentsActivity1.class);
                        startActivity(ints);
                    }catch (Exception e){
                        e.printStackTrace();
                    }
                }
            });
            txtastrodetail2.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    try{
                        Intent ints = new Intent(getApplicationContext(), MainPaymentsActivity1.class);
                        startActivity(ints);
                    }catch (Exception e){
                        e.printStackTrace();
                    }
                }
            });

            String sMS7 = "Subscription Period &nbsp;:<b>&nbsp;&nbsp;180 Days</b>";
            txt7.setText(Html.fromHtml(sMS7));
            String sMS8 = "Package Cost &nbsp;:<b>&nbsp;&nbsp;Rs 1000/- </b>";
            txt8.setText(Html.fromHtml(sMS8));
            String sMS9 = "Allowed Contacts/Address&nbsp;:<b>&nbsp;&nbsp;75 </b>";
            txt9.setText(Html.fromHtml(sMS9));
            String sMS10 = "Astro Match Plan &nbsp;:<b>&nbsp;&nbsp;Rs 500/- </b>";
            txt10.setText(Html.fromHtml(sMS10));
//            if(chkastro.isChecked()){
//                txt10.setVisibility(txt10.VISIBLE);
//            }else{
//                txt10.setVisibility(txt10.GONE);
//            }
            final CheckBox chk = (CheckBox) findViewById(R.id.chkastro);
            chk.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    boolean checked = ((CheckBox) v).isChecked();
                    // Check which checkbox was clicked
                    if (checked){
                        txt10.setVisibility(txt10.VISIBLE);
                        membership_amt="1";
                    }
                    else{
                        txt10.setVisibility(txt10.GONE);
                        membership_amt="0";
                    }
                }
            });

            webView3.setBackgroundColor(Color.TRANSPARENT);
            String htmlText2 = " %s ";
            String myData2 =
                    "<p style='text-align: justify;'> "+
                            "*&nbsp; Profile Registration & Management.<br>"+
                            "*&nbsp; Upload your Photograph & Horoscope.<br>"+
                            "*&nbsp; Use various options to Search Suitable<br>&nbsp;&nbsp;&nbsp;&nbsp;Profiles.<br>"+
                            "*&nbsp; Personal Filtering options with matching<br>&nbsp;&nbsp;&nbsp;&nbsp;Gotra and Star.<br>"+
                            "*&nbsp; Shortlist & Manage Suitable Profiles.<br>"+
                            "*&nbsp; Express Interest to other Members.<br>"+
                            "*&nbsp; Profile Display to other Suitable Members.<br>"+
                            "*&nbsp; Receive Interest from other Members.<br>"+
                            "*&nbsp; Accept or Decline Interests received from<br>&nbsp;&nbsp;&nbsp;&nbsp;members.<br>"+
                            "*&nbsp; Access to Verified Phone Numbers and<br>&nbsp;&nbsp;&nbsp;&nbsp;other contact details.<br>"+
                            "*&nbsp; Send and Receive Personalized Messages.<br>"+
                            "*&nbsp; Free Suggestion and Guidance.<br>"+
                            "*&nbsp; Free Counselling to Brides, Bridegrooms,<br>&nbsp;&nbsp;&nbsp;&nbsp;Parents /Guardians.<br></p>";
            webView3.loadData(String.format(htmlText2, myData2), "text/html", "utf-8");



            txtsilver.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    try{
                        final Intent int1 = new Intent(getApplicationContext(), MainPaymentsActivity.class);
                        int1.putExtra("userdataID",userdataID);
                        int1.putExtra("membership_id","1");
                        int1.putExtra("membership_name","Silver");
                        int1.putExtra("membership_contact","75");
                        int1.putExtra("membership_days","180");
                        int1.putExtra("membership_months","6");
                        int1.putExtra("membership_amount","1000");
                        int1.putExtra("membership_amt",membership_amt);
                        int1.putExtra("member_id",uniqID);
                        int1.putExtra("member_name",name);
                        int1.putExtra("member_email",emailID);
                        int1.putExtra("member_mobile",mobile);
                        int1.putExtra("txn_amount","1000");
                        startActivity(int1);
                    }catch (Exception e){
                        finish();
                    }
                }
            });

            webView4.setBackgroundColor(Color.TRANSPARENT);
            String htmlText3 = " %s ";
            String myData3 =
                    "<p style='text-align: justify;'> "+
                            "*&nbsp; Profile Registration & Management.<br>"+
                            "*&nbsp; Upload your Photograph & Horoscope.<br>"+
                            "*&nbsp; Use various options to Search Suitable<br>&nbsp;&nbsp;&nbsp;&nbsp;Profiles.<br>"+
                            "*&nbsp; Personal Filtering options with matching<br>&nbsp;&nbsp;&nbsp;&nbsp;Gotra and Star.<br>"+
                            "*&nbsp; Shortlist & Manage Suitable Profiles.<br>"+
                            "*&nbsp; Express Interest to other Members.<br>"+
                            "*&nbsp; Profile Display to other Suitable Members.<br>"+
                            "*&nbsp; Receive Interest from other Members.<br>"+
                            "*&nbsp; Accept or Decline Interests received from<br>&nbsp;&nbsp;&nbsp;&nbsp;members.<br>"+
                            "*&nbsp; Free Suggestion and Guidance.<br>"+
                            "*&nbsp; Free Counselling to Brides, Bridegrooms,<br>&nbsp;&nbsp;&nbsp;&nbsp;Parents /Guardians.<br></p>";

            webView4.loadData(String.format(htmlText3, myData3), "text/html", "utf-8");

//            paysilver.setOnClickListener(new View.OnClickListener() {
//                @Override
//                public void onClick(View v) {
//                    try{
//                        Intent int1 = new Intent(getApplicationContext(), MainPaymentsActivity.class);
//                        int1.putExtra("userdataID",userdataID);
//                        int1.putExtra("membership_id","1");
//                        int1.putExtra("membership_name","Silver");
//                        int1.putExtra("membership_contact","75");
//                        int1.putExtra("membership_days","180");
//                        int1.putExtra("membership_months","6");
//                        int1.putExtra("membership_amount","1000");
//                        int1.putExtra("member_id",uniqID);
//                        int1.putExtra("member_name",name);
//                        int1.putExtra("member_email",emailID);
//                        int1.putExtra("member_mobile",mobile);
//                        int1.putExtra("txn_amount","1000");
//                        startActivity(int1);
//                    }catch (Exception e){
//                        finish();
//                    }
//                }
//            });
//            payGolds.setOnClickListener(new View.OnClickListener() {
//                @Override
//                public void onClick(View v) {
//                    try{
//                        Intent int1 = new Intent(getApplicationContext(), MainPaymentsActivity.class);
//                        int1.putExtra("userdataID",userdataID);
//                        int1.putExtra("membership_id","2");
//                        int1.putExtra("membership_name","Gold");
//                        int1.putExtra("membership_contact","100");
//                        int1.putExtra("membership_days","360");
//                        int1.putExtra("membership_months","12");
//                        int1.putExtra("membership_amount","1500");
//                        int1.putExtra("member_id",uniqID);
//                        int1.putExtra("member_name",name);
//                        int1.putExtra("member_email",emailID);
//                        int1.putExtra("member_mobile",mobile);
//                        int1.putExtra("txn_amount","1500");
//                        startActivity(int1);
//                    }catch (Exception e){
//                        finish();
//                    }
//                }
//            });
//            payplatim.setOnClickListener(new View.OnClickListener() {
//                @Override
//                public void onClick(View v) {
//                    try{
//                        Intent int1 = new Intent(getApplicationContext(), MainPaymentsActivity.class);
//                        int1.putExtra("userdataID",userdataID);
//                        int1.putExtra("membership_id","3");
//                        int1.putExtra("membership_name","Platinium");
//                        int1.putExtra("membership_contact","200");
//                        int1.putExtra("membership_days","730");
//                        int1.putExtra("membership_months","24");
//                        int1.putExtra("membership_amount","5000");
//                        int1.putExtra("member_id",uniqID);
//                        int1.putExtra("member_name",name);
//                        int1.putExtra("member_email",emailID);
//                        int1.putExtra("member_mobile",mobile);
//                        int1.putExtra("txn_amount","5000");
//                        startActivity(int1);
//                    }catch (Exception e){
//                        finish();
//                    }
//                }
//            });

            viewsilver.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    cardviewsilver.setVisibility(cardviewsilver.VISIBLE);
                    cardviewGold.setVisibility(cardviewGold.GONE);
                    cardviewPlatinium.setVisibility(cardviewPlatinium.GONE);
                    cardviewFree.setVisibility(cardviewFree.GONE);
                }
            });

            viewGOLD.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    cardviewsilver.setVisibility(cardviewsilver.GONE);
                    cardviewGold.setVisibility(cardviewGold.VISIBLE);
                    cardviewPlatinium.setVisibility(cardviewPlatinium.GONE);
                    cardviewFree.setVisibility(cardviewFree.GONE);
                }
            });
            viewPlatinium.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    cardviewsilver.setVisibility(cardviewsilver.GONE);
                    cardviewGold.setVisibility(cardviewGold.GONE);
                    cardviewPlatinium.setVisibility(cardviewPlatinium.VISIBLE);
                    cardviewFree.setVisibility(cardviewFree.GONE);
                }
            });


        }catch (Exception ex){
            ex.printStackTrace();
        }
    }

    @Override
    public void onBackPressed() {
        super.onBackPressed();
        finish();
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
                pref = MymembershipActivity.this.getSharedPreferences("LoginDetails", Context.MODE_PRIVATE);
                editor = pref.edit();
                uniqID = pref.getString("uniq_ID", null);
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

                        if (data.has("mobile")) {
                            if (!data.isNull("mobile")) {
                                mobile = data.getString("mobile");
                            }else{
                                mobile="";
                            }
                        }else{
                            mobile="";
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
            if (MymembershipActivity.this.isDestroyed()) {
                return;
            }
            dismissProgressDialog();



            }
        }
    private void showProgressDialog() {
        if (pDialog == null) {
            pDialog = new ProgressDialog(MymembershipActivity.this);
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

}
