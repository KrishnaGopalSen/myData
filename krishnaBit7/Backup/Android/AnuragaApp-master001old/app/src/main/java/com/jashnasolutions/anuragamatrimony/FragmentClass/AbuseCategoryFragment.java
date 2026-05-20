package com.jashnasolutions.anuragamatrimony.FragmentClass;


import android.annotation.SuppressLint;
import android.app.ProgressDialog;
import android.graphics.Color;
import android.graphics.Typeface;
import android.os.AsyncTask;
import android.os.Bundle;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import androidx.cardview.widget.CardView;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.WebView;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

import com.jashnasolutions.anuragamatrimony.HelperClass.BaseFragment;
import com.jashnasolutions.anuragamatrimony.HelperClass.HttpHandler;
import com.jashnasolutions.anuragamatrimony.HelperClass.JSONParser;
import com.jashnasolutions.anuragamatrimony.HelperClass.SampleModel;
import com.jashnasolutions.anuragamatrimony.R;

import org.apache.http.NameValuePair;
import org.apache.http.message.BasicNameValuePair;
import org.json.JSONArray;
import org.json.JSONObject;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import ir.mirrajabi.searchdialog.SimpleSearchDialogCompat;
import ir.mirrajabi.searchdialog.core.BaseSearchDialogCompat;
import ir.mirrajabi.searchdialog.core.SearchResultListener;

import static android.content.ContentValues.TAG;

public class AbuseCategoryFragment extends BaseFragment {

    private WebView webView1;
    private EditText txtselect,txtMatriID,txtemailidID,txtyouremailidID,txtyourSubject,txtComplaintDet;
    private Button buttonUpload;
    private String c_type,compl_id,compl_email,myemail,subject,message,compl_date,messageshow;
    private ProgressDialog pDialog;
    JSONParser jsonParserc = new JSONParser();
    private String htmlContent;
    private ProgressDialog progressDialog;

    public AbuseCategoryFragment() {
    }
    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        final View rootView = inflater.inflate(R.layout.aboutusfragment, container, false);
        try {
            getActivity().setTitle("Abuse Category");
            TextView tsttitles =(TextView)rootView.findViewById(R.id.tsttitles);
            tsttitles.setText("Abuse Category");
            tsttitles.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    getActivity().getSupportFragmentManager().popBackStack();
                }
            });

            webView1 =(WebView)rootView.findViewById(R.id.webView1);
            webView1.setBackgroundColor(Color.TRANSPARENT);
            //            static data removed and dynamic linked added for this 20-jun-24==>Starts
//            String htmlText = " %s ";
//            String myData = "<p style='text-align: justify;'> We have stringent policies against those members who misuse our services. For us to act and stop any abuse or violation," +
//                    " we need all your support and extended co-operation.  <br><br> Alert us by writing to us  : &nbsp;<b> info@anuragamatrimony.com </b>" +
//                    "for us to initiate necessary action against the offender.<br><br>Also, while reporting such complaints, please provide all evidence including any e-mail (Full header of the e-mail)" +
//                    " you may have received.<br><br><b>Note&nbsp;: Your personal details will not be disclosed.</b> <br><br>" +
//                    "<b> The following are considered as abuse of our services :</b>" +
//                    "<br><br>1).  If a member sends obscene or unfitting e-mails." +
//                    "<br>2). If a member seeks marriage proposal with a fraudulent or obscene profile." +
//                    "<br>3). If a member provokes you with harassing email remarks." +
//                    "<br>4). If a photograph of a member is miss-represented or not real." +
//                    "<br>5). If a member found to be using our services for private business purposes with advertisements or other business material. Please Report Anything Offensive, " +
//                    "Fraudulent or Suspicious with proper evidence to us by sending mail to <b>info@anuragamatrimony.com</b>" +
//                    "<br><br></p>";
//            webView1.loadData(String.format(htmlText, myData), "text/html", "utf-8");
//            old code commented till here==>20-jun-24

//            New code
            new get_data().execute();
//Ends..

            txtselect = (EditText)rootView.findViewById(R.id.txtselect);
            txtMatriID = (EditText)rootView.findViewById(R.id.txtMatriID);
            txtemailidID = (EditText)rootView.findViewById(R.id.txtemailidID);
            txtyouremailidID = (EditText)rootView.findViewById(R.id.txtyouremailidID);
            txtyourSubject = (EditText)rootView.findViewById(R.id.txtyourSubject);
            txtComplaintDet = (EditText)rootView.findViewById(R.id.txtComplaintDet);
            buttonUpload = (Button)rootView.findViewById(R.id.buttonUpload);



            txtselect.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    SimpleSearchDialogCompat dialog = new SimpleSearchDialogCompat(getActivity(), "Select",
                            "Please enter ..", null, createChild(),
                            new SearchResultListener<SampleModel>() {
                                @Override
                                public void onSelected(BaseSearchDialogCompat dialog,
                                                       SampleModel item, int position) {
                                    txtselect.setText(item.getTitle());
                                    dialog.dismiss();
                                }
                            });
                    dialog.show();
                    dialog.getSearchBox().setTypeface(Typeface.SERIF);
                }
            });


            buttonUpload.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {

                    c_type = txtselect.getText().toString().trim();
                    compl_id = txtMatriID.getText().toString().trim();
                    compl_email = txtemailidID.getText().toString().trim();
                    myemail = txtyouremailidID.getText().toString().trim();
                    subject = txtyourSubject.getText().toString().trim();
                    message = txtComplaintDet.getText().toString().trim();

                    if(c_type != null && !c_type.isEmpty()){
                        if(compl_id != null && !compl_id.isEmpty()){
                            if(compl_email != null && !compl_email.isEmpty()){
                                if(myemail != null && !myemail.isEmpty()){
                                    if(subject != null && !subject.isEmpty()){
                                        if(message != null && !message.isEmpty()){
                                            Date cDate = new Date();
                                            compl_date = new SimpleDateFormat("yyyy-MM-dd").format(cDate);
                                            new CreateUpdateProfile().execute();
                                        }else{
                                            final BottomSheetDialog dialog = new BottomSheetDialog(getActivity());
                                            dialog.setContentView(R.layout.bottomdialogbox);
                                            dialog.setCancelable(true);
                                            TextView txt_messges = (TextView) dialog.findViewById(R.id.txt_messges);
                                            txt_messges.setText("Please enter Complaint Details!");
                                            CardView crdSubmit = (CardView) dialog.findViewById(R.id.declineButton);
                                            crdSubmit.setOnClickListener(new View.OnClickListener() {
                                                @Override
                                                public void onClick(View view) {
                                                    dialog.dismiss();
                                                    txtComplaintDet.requestFocus();
                                                }
                                            });
                                            dialog.show();
                                        }
                                    }else{
                                        final BottomSheetDialog dialog = new BottomSheetDialog(getActivity());
                                        dialog.setContentView(R.layout.bottomdialogbox);
                                        dialog.setCancelable(true);
                                        TextView txt_messges = (TextView) dialog.findViewById(R.id.txt_messges);
                                        txt_messges.setText("Please enter Subject!");
                                        CardView crdSubmit = (CardView) dialog.findViewById(R.id.declineButton);
                                        crdSubmit.setOnClickListener(new View.OnClickListener() {
                                            @Override
                                            public void onClick(View view) {
                                                dialog.dismiss();
                                                txtyourSubject.requestFocus();
                                            }
                                        });
                                        dialog.show();
                                    }
                                }else{
                                    final BottomSheetDialog dialog = new BottomSheetDialog(getActivity());
                                    dialog.setContentView(R.layout.bottomdialogbox);
                                    dialog.setCancelable(true);
                                    TextView txt_messges = (TextView) dialog.findViewById(R.id.txt_messges);
                                    txt_messges.setText("Please enter Your Email ID!");
                                    CardView crdSubmit = (CardView) dialog.findViewById(R.id.declineButton);
                                    crdSubmit.setOnClickListener(new View.OnClickListener() {
                                        @Override
                                        public void onClick(View view) {
                                            dialog.dismiss();
                                            txtyouremailidID.requestFocus();
                                        }
                                    });
                                    dialog.show();
                                }
                            }else{
                                final BottomSheetDialog dialog = new BottomSheetDialog(getActivity());
                                dialog.setContentView(R.layout.bottomdialogbox);
                                dialog.setCancelable(true);
                                TextView txt_messges = (TextView) dialog.findViewById(R.id.txt_messges);
                                txt_messges.setText("Please enter (His / Her) Email ID!");
                                CardView crdSubmit = (CardView) dialog.findViewById(R.id.declineButton);
                                crdSubmit.setOnClickListener(new View.OnClickListener() {
                                    @Override
                                    public void onClick(View view) {
                                        dialog.dismiss();
                                        txtemailidID.requestFocus();
                                    }
                                });
                                dialog.show();
                            }
                        }else{
                            final BottomSheetDialog dialog = new BottomSheetDialog(getActivity());
                            dialog.setContentView(R.layout.bottomdialogbox);
                            dialog.setCancelable(true);
                            TextView txt_messges = (TextView) dialog.findViewById(R.id.txt_messges);
                            txt_messges.setText("Please enter Complaint against Matri ID!");
                            CardView crdSubmit = (CardView) dialog.findViewById(R.id.declineButton);
                            crdSubmit.setOnClickListener(new View.OnClickListener() {
                                @Override
                                public void onClick(View view) {
                                    dialog.dismiss();
                                    txtMatriID.requestFocus();
                                }
                            });
                            dialog.show();
                        }
                    }else{
                        final BottomSheetDialog dialog = new BottomSheetDialog(getActivity());
                        dialog.setContentView(R.layout.bottomdialogbox);
                        dialog.setCancelable(true);
                        TextView txt_messges = (TextView) dialog.findViewById(R.id.txt_messges);
                        txt_messges.setText("Please select!");
                        CardView crdSubmit = (CardView) dialog.findViewById(R.id.declineButton);
                        crdSubmit.setOnClickListener(new View.OnClickListener() {
                            @Override
                            public void onClick(View view) {
                                dialog.dismiss();
                                txtselect.requestFocus();
                            }
                        });
                        dialog.show();
                    }
                }
            });






        }catch (Exception ex){
            ex.printStackTrace();
        }
        return rootView;
    }

    private ArrayList<SampleModel> createChild() {
        ArrayList<SampleModel> items = new ArrayList<>();
        String[] number;
        number = getResources().getStringArray(R.array.sp_child11);
        for (int i = 0; i < number.length; i++) {
            items.add(new SampleModel(number[i]));
        }
        return items;
    }
    private class CreateUpdateProfile extends AsyncTask<Void, Void, Void> {
        @Override
        protected void onPreExecute() {
            super.onPreExecute();
            showProgressDialog();
        }
        @Override
        protected Void doInBackground(Void... voids) {
            try{

                String url_view ="https://www.anuragamatrimony.com/json/pages/abuse.php";
                List<NameValuePair> params = new ArrayList<NameValuePair>();
                params.add(new BasicNameValuePair("c_type", c_type.toString().trim()));
                params.add(new BasicNameValuePair("compl_id", compl_id.toString().trim()));
                params.add(new BasicNameValuePair("compl_email", compl_email.toString().trim()));
                params.add(new BasicNameValuePair("myemail", myemail.toString().trim()));
                params.add(new BasicNameValuePair("subject", subject.toString().trim()));
                params.add(new BasicNameValuePair("message", message.toString().trim()));
                params.add(new BasicNameValuePair("compl_date", compl_date.toString().trim()));
                JSONObject json = jsonParserc.makeHttpRequest( url_view,"POST", params);
                Log.d("Create Response", json.toString());
                if (json != null) {
                    if (json.has("message")) {
                        if (!json.isNull("message")) {
                            messageshow = json.getString("message");
                        }else{
                            messageshow="";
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
            if (getActivity().isDestroyed()) {
                return;
            }
            dismissProgressDialog();
            if(messageshow != null && !messageshow.isEmpty()){
                final BottomSheetDialog dialog = new BottomSheetDialog(getActivity());
                dialog.setContentView(R.layout.bottomdialogbox);
                dialog.setCancelable(true);
                TextView txt_messges = (TextView) dialog.findViewById(R.id.txt_messges);
                txt_messges.setText(messageshow);
                CardView crdSubmit =(CardView)dialog.findViewById(R.id.declineButton);
                crdSubmit.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public void onClick(View view) {
                        dialog.dismiss();

                    }
                });
                dialog.show();
            }else{
                final BottomSheetDialog dialog = new BottomSheetDialog(getActivity());
                dialog.setContentView(R.layout.bottomdialogbox);
                dialog.setCancelable(true);
                TextView txt_messges = (TextView) dialog.findViewById(R.id.txt_messges);
                txt_messges.setText(messageshow);
                CardView crdSubmit =(CardView)dialog.findViewById(R.id.declineButton);
                crdSubmit.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public void onClick(View view) {
                        dialog.dismiss();

                    }
                });
                dialog.show();
            }
        }
    }
    private void showProgressDialog() {
        if (pDialog == null) {
            pDialog = new ProgressDialog(getActivity());
            pDialog.setMessage("Please wait...");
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
    public void onDestroy() {
        dismissProgressDialog();
        super.onDestroy();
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
                String url_01 = "https://www.anuragamatrimony.com/json/pages/getsupportpages.php?pagename=abuse";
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
