package com.jashnasolutions.anuragamatrimony.EditProfilePackage;

import android.annotation.SuppressLint;
import android.app.ProgressDialog;
import android.content.Context;
import android.content.SharedPreferences;
import android.os.AsyncTask;
import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import android.text.Html;
import android.util.Log;
import android.view.Window;
import android.widget.TextView;

import com.jashnasolutions.anuragamatrimony.HelperClass.HttpHandler;
import com.jashnasolutions.anuragamatrimony.HelperClass.JSONParser;
import com.jashnasolutions.anuragamatrimony.R;

import org.json.JSONArray;
import org.json.JSONObject;

import java.util.StringTokenizer;

public class MymembershipPaidActivity extends AppCompatActivity {

    private ProgressDialog pDialog;
    SharedPreferences pref;
    SharedPreferences.Editor editor;
    JSONParser jsonParserc = new JSONParser();
    String userdataIDuser,membertype,totalContact,mdatefrom,mdateto,paidamt,dop,viewedcon,dayleft;

    private TextView txtmember,txtallot,txtallotview,txtpakcost,txtmembershipfrom,txtmembershipto;
    private TextView txtdayeleft,txtdops,txtsha;

    private String matData = "" ;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        requestWindowFeature(Window.FEATURE_NO_TITLE);
        setContentView(R.layout.activity_paidmymembership);
        try {

            txtmember =(TextView)findViewById(R.id.txtmember);
            txtallot =(TextView)findViewById(R.id.txtallot);
            txtallotview =(TextView)findViewById(R.id.txtallotview);
            txtpakcost =(TextView)findViewById(R.id.txtpakcost);
            txtmembershipfrom =(TextView)findViewById(R.id.txtmembershipfrom);
            txtmembershipto =(TextView)findViewById(R.id.txtmembershipto);
            txtdayeleft =(TextView)findViewById(R.id.txtdayeleft);
            txtdops =(TextView)findViewById(R.id.txtdops);
            txtsha =(TextView)findViewById(R.id.txtsha);

            new Profile_ViewUser().execute();

//            String mat = "Your membership will continue as <b><font color=#E20101> Free Member </font></b> after the valid date if not renewed. " ;
            matData = "Your membership will continue as <b><font color=#E20101> Free Member </font></b> if not renewed before. " ;
            txtsha.setText(Html.fromHtml(matData));



        }catch (Exception ex){
            ex.printStackTrace();
        }
    }

    @Override
    public void onBackPressed() {
        super.onBackPressed();
        finish();
    }
    private void showProgressDialog() {
        if (pDialog == null) {
            pDialog = new ProgressDialog(MymembershipPaidActivity.this);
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

    private class Profile_ViewUser extends AsyncTask<Void, Void, Void> {

        @Override
        protected void onPreExecute() {
            super.onPreExecute();
            showProgressDialog();
        }

        @Override
        protected Void doInBackground(Void... voids) {
            try{
                SharedPreferences pref = MymembershipPaidActivity.this.getSharedPreferences("LoginDetails", Context.MODE_PRIVATE);
                SharedPreferences.Editor editor = pref.edit();
                String uniqIDuserd = pref.getString("uniq_ID", null);
                HttpHandler sh = new HttpHandler();
                String url_01 ="https://www.anuragamatrimony.com/json/pages/usermembership.php?uniqID="+uniqIDuserd;
                String  jsonStr = sh.makeServiceCall(url_01);
                Log.d("Create Response", jsonStr.toString());
                JSONObject jsonObj = new JSONObject(jsonStr);
                if (jsonObj != null) {
                    JSONArray view_Profile = jsonObj.getJSONArray("usermermbership");
                    for (int i = 0; i < view_Profile.length(); i++) {
                        JSONObject data = view_Profile.getJSONObject(i);

                        if (data.has("uniqID")) {
                            if (!data.isNull("uniqID")) {
                                userdataIDuser = data.getString("uniqID");
                            }
                        }
                            if (data.has("membertype")) {
                                if (!data.isNull("membertype")) {
                                    membertype = data.getString("membertype");
                                }
                            }
                        if (data.has("totalContact")) {
                            if (!data.isNull("totalContact")) {
                                totalContact = data.getString("totalContact");
                            }
                        }
                        if (data.has("mdatefrom")) {
                            if (!data.isNull("mdatefrom")) {
                                mdatefrom = data.getString("mdatefrom");
                            }
                        }
                        if (data.has("mdateto")) {
                            if (!data.isNull("mdateto")) {
                                mdateto = data.getString("mdateto");
                            }
                        }
                        if (data.has("paidamt")) {
                            if (!data.isNull("paidamt")) {
                                paidamt = data.getString("paidamt");
                            }
                        }
                        if (data.has("dop")) {
                            if (!data.isNull("dop")) {
                                dop = data.getString("dop");
                            }
                        }
                        if (data.has("viewedcon")) {
                            if (!data.isNull("viewedcon")) {
                                viewedcon = data.getString("viewedcon");
                            }
                        }
                        if (data.has("dayleft")) {
                            if (!data.isNull("dayleft")) {
                                dayleft = data.getString("dayleft");
                            }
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
            if (MymembershipPaidActivity.this.isDestroyed()) {
                return;
            }


            dismissProgressDialog();
            if(userdataIDuser != null && !userdataIDuser.isEmpty()){

                txtmember.setText(membertype);
                txtallot.setText(totalContact);
                txtallotview.setText(viewedcon);
                txtpakcost.setText("Rs "+paidamt+" /-");
//                txtmembershipfrom.setText(mdatefrom);
//                txtmembershipto.setText(mdateto);
                txtdayeleft.setText("Paid Membership Lapses in "+dayleft+"  days.");

                if(mdatefrom != null && !mdatefrom.isEmpty()){
                    if(mdatefrom.equals("0000-00-00 00:00:00")){
                        txtmembershipfrom.setText("");
                    }else{
                        txtmembershipfrom.setText("");
                        StringTokenizer tokens = new StringTokenizer(mdatefrom, " ");
                        String first = tokens.nextToken();
                        String second = tokens.nextToken();
                        StringTokenizer tokens1 = new StringTokenizer(first, "-");
                        String first1 = tokens1.nextToken();
                        String second1 = tokens1.nextToken();
                        String thered = tokens1.nextToken();
                        txtmembershipfrom.setText(thered+"-"+monthShow11(second1)+"-"+first1);
                    }
                }else{
                    txtmembershipfrom.setText("");
                }

                if(mdateto != null && !mdateto.isEmpty()){
                    if(mdateto.equals("0000-00-00 00:00:00")){
                        txtmembershipto.setText("");
                    }else{
                        txtmembershipto.setText("");
                        StringTokenizer tokens = new StringTokenizer(mdateto, " ");
                        String first = tokens.nextToken();
                        String second = tokens.nextToken();
                        StringTokenizer tokens1 = new StringTokenizer(first, "-");
                        String first1 = tokens1.nextToken();
                        String second1 = tokens1.nextToken();
                        String thered = tokens1.nextToken();
                        txtmembershipto.setText(thered+"-"+monthShow11(second1)+"-"+first1);
                        matData = "Your membership will continue as <b><font color=#E20101> Free Member </font></b> if not renewed before "+thered+"-"+monthShow11(second1)+"-"+first1+". " ;
                    }
                }else{
                    txtmembershipto.setText("");
                }




                if (dop != null && !dop.isEmpty()) {
                    String[] separated = dop.split(" ");
                    String day = separated[0];
                    String mon = separated[1];
                    if (day != null && !day.isEmpty()) {
                        String[] separated1 = day.split("-");
                        String y = separated1[0];
                        String m = separated1[1];
                        String h = separated1[2];
                        day = h + "-" + monthShow11(m) + "-" + y;
                        txtdops.setText(day);
                    } else {
                        txtdops.setText("");
                    }
                } else {
                    txtdops.setText("");
                }
//                String mat = "Your membership will continue as <b><font color=#E20101> Free Member </font></b> if not renewed before. " ;
                txtsha.setText(Html.fromHtml(matData));

            }else{

            }

        }
    }

    public String monthShow11(String mont){
        String mo1 = mont;
        if(mo1.equals("01")){
            mo1="Jan";
        }else if(mo1.equals("02")){
            mo1="Feb";
        }else if(mo1.equals("03")){
            mo1="Mar";
        }else if(mo1.equals("04")){
            mo1="Apr";
        }else if(mo1.equals("05")){
            mo1="May";
        }else if(mo1.equals("06")){
            mo1="Jun";
        }else if(mo1.equals("07")){
            mo1="Jul";
        }else if(mo1.equals("08")){
            mo1="Aug";
        }else if(mo1.equals("09")){
            mo1="Sep";
        }else if(mo1.equals("1")){
            mo1="Jan";
        }else if(mo1.equals("2")){
            mo1="Feb";
        }else if(mo1.equals("3")){
            mo1="Mar";
        }else if(mo1.equals("4")){
            mo1="Apr";
        }else if(mo1.equals("5")){
            mo1="May";
        }else if(mo1.equals("6")){
            mo1="Jun";
        }else if(mo1.equals("7")){
            mo1="Jul";
        }else if(mo1.equals("8")){
            mo1="Aug";
        }else if(mo1.equals("9")){
            mo1="Sep";
        }else if(mo1.equals("10")){
            mo1="Oct";
        }else if(mo1.equals("11")){
            mo1="Nov";
        }else if(mo1.equals("12")){
            mo1="Dec";
        }
        return mo1;
    }
}
