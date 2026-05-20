package com.jashnasolutions.anuragamatrimony.FragmentClass;


import android.annotation.SuppressLint;
import android.app.ProgressDialog;
import android.graphics.Color;
import android.os.AsyncTask;
import android.os.Bundle;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.WebView;
import android.widget.TextView;

import com.jashnasolutions.anuragamatrimony.HelperClass.BaseFragment;
import com.jashnasolutions.anuragamatrimony.HelperClass.HttpHandler;
import com.jashnasolutions.anuragamatrimony.R;

import org.json.JSONArray;
import org.json.JSONObject;

public class DeliveryPolicyFragment extends BaseFragment {

    private WebView webView1;
    private String htmlContent;
    private ProgressDialog progressDialog;

    public DeliveryPolicyFragment() {
    }
    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        final View rootView = inflater.inflate(R.layout.aboutus_fragment, container, false);
        try {
            getActivity().setTitle("Delivery Policy");
            TextView tsttitles =(TextView)rootView.findViewById(R.id.tsttitles);
            tsttitles.setText("Delivery Policy");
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
//            String myData = "<p style='text-align: justify;'> <b><u>" + "Delivery Policy" + "</u></b><br><br> "+"At Anuraga Matrimony all the services delivered online " +
//                    "through providing a platform for  matrimonial informations of prospective members who are registered with us online..</b><br><br></p>";
//            webView1.loadData(String.format(htmlText, myData), "text/html", "utf-8");

//            old code commented till here==>20-jun-24

//            New code
            new get_data().execute();
//Ends..
        }catch (Exception ex){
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
                String url_01 = "https://www.anuragamatrimony.com/json/pages/getsupportpages.php?pagename=delivery";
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
