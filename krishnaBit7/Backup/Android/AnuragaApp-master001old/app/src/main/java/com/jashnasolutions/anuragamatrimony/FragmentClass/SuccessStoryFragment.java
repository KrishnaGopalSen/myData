package com.jashnasolutions.anuragamatrimony.FragmentClass;


import android.annotation.SuppressLint;
import android.app.ProgressDialog;
import android.os.AsyncTask;
import android.os.Bundle;
import android.os.Handler;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import androidx.cardview.widget.CardView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import com.jashnasolutions.anuragamatrimony.Adpterpackage.SuccessStoryResultAdpter;
import com.jashnasolutions.anuragamatrimony.HelperClass.BaseFragment;
import com.jashnasolutions.anuragamatrimony.HelperClass.JSONParser;
import com.jashnasolutions.anuragamatrimony.R;

import org.apache.http.NameValuePair;
import org.json.JSONArray;
import org.json.JSONObject;
import org.json.JSONTokener;

import java.util.ArrayList;
import java.util.List;

import static android.content.ContentValues.TAG;

public class SuccessStoryFragment extends BaseFragment {


    private ProgressDialog pDialog;
    JSONParser jsonParserc = new JSONParser();
    private final Handler handler = new Handler();
    private RecyclerView recycler_viewResult;
    private RecyclerView.LayoutManager mLayoutManagerviewResult;
    private RecyclerView.Adapter mAdapterviewResult;

    private ArrayList<String> s_id = new ArrayList<String>();
    private ArrayList<String> s_brideid = new ArrayList<String>();
    private ArrayList<String> s_groomid = new ArrayList<String>();
    private ArrayList<String> s_bridepicture = new ArrayList<String>();
    private ArrayList<String> s_groompicture = new ArrayList<String>();
    private ArrayList<String> s_message = new ArrayList<String>();
    private ArrayList<String> s_timestamp = new ArrayList<String>();
    private ArrayList<String> s_status = new ArrayList<String>();
    private ArrayList<String> s_commanpicture = new ArrayList<String>();

    public SuccessStoryFragment() {
    }
    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        final View rootView = inflater.inflate(R.layout.successstoryfragment, container, false);
        try {
//            getActivity().setTitle("Success Story");
            TextView tsttitles =(TextView)rootView.findViewById(R.id.tsttitles);
            tsttitles.setText("Success Story");
            tsttitles.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    getActivity().getSupportFragmentManager().popBackStack();
                }
            });
            recycler_viewResult =(RecyclerView)rootView.findViewById(R.id.recycler_viewResult);

            recycler_viewResult.setHasFixedSize(true);
            mLayoutManagerviewResult = new LinearLayoutManager(getActivity(), LinearLayoutManager.VERTICAL, false);
            recycler_viewResult.setLayoutManager(mLayoutManagerviewResult);

            new CreateSearchResult().execute();

        }catch (Exception ex){
            ex.printStackTrace();
        }
        return rootView;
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
    private class CreateSearchResult extends AsyncTask<Void, Void, Void> {
        @Override
        protected void onPreExecute() {
            super.onPreExecute();
            showProgressDialog();
        }

        @Override
        protected Void doInBackground(Void... voids) {
            try{

                String url_01 ="https://www.anuragamatrimony.com/json/pages/successstory.php";
                List<NameValuePair> params = new ArrayList<NameValuePair>();
                JSONObject json = jsonParserc.makeHttpRequest( url_01,"POST", params);
                Log.d("Create Response", json.toString());
                if (json != null) {
                    String addcont =json.getString("successstory");
                    Object jsonResult = new JSONTokener(addcont).nextValue();
                    if(jsonResult instanceof JSONObject){
                        JSONObject jsonObj5 = new JSONObject(addcont);

                        String useruniqID = "";
                        if (jsonObj5.has("id")) {
                            if (!jsonObj5.isNull("id")) {
                                useruniqID = jsonObj5.getString("id");
                            }
                        }
                        String brideid = "";
                        if (jsonObj5.has("brideid")) {
                            if (!jsonObj5.isNull("brideid")) {
                                brideid = jsonObj5.getString("brideid");
                            }
                        }
                        String groomid = "";
                        if (jsonObj5.has("groomid")) {
                            if (!jsonObj5.isNull("groomid")) {
                                groomid = jsonObj5.getString("groomid");
                            }
                        }
                        String bridepicture = "";
                        if (jsonObj5.has("bridepicture")) {
                            if (!jsonObj5.isNull("bridepicture")) {
                                bridepicture = jsonObj5.getString("bridepicture");
                            }
                        }
                        String groompicture = "";
                        if (jsonObj5.has("groompicture")) {
                            if (!jsonObj5.isNull("groompicture")) {
                                groompicture = jsonObj5.getString("groompicture");
                            }
                        }
                        String message = "";
                        if (jsonObj5.has("message")) {
                            if (!jsonObj5.isNull("message")) {
                                message = jsonObj5.getString("message");
                            }
                        }
                        String timestamp = "";
                        if (jsonObj5.has("timestamp")) {
                            if (!jsonObj5.isNull("timestamp")) {
                                timestamp = jsonObj5.getString("timestamp");
                            }
                        }
                        String status = "";
                        if (jsonObj5.has("status")) {
                            if (!jsonObj5.isNull("status")) {
                                status = jsonObj5.getString("status");
                            }
                        }
                        String commanpicture = "";
                        if (jsonObj5.has("commanpicture")) {
                            if (!jsonObj5.isNull("commanpicture")) {
                                commanpicture = jsonObj5.getString("commanpicture");
                            }
                        }

                        s_id.add(useruniqID);
                        s_brideid.add(brideid);
                        s_groomid.add(groomid);
                        s_bridepicture.add(bridepicture);
                        s_groompicture.add(groompicture);
                        s_message.add(message);
                        s_timestamp.add(timestamp);
                        s_status.add(status);
                        s_commanpicture.add(commanpicture);

                    }else {
                        JSONArray rel = json.getJSONArray("successstory");
                        for (int i = 0; i < rel.length(); i++) {
                            JSONObject jsonObj5 = rel.getJSONObject(i);

                            String useruniqID = "";
                            if (jsonObj5.has("id")) {
                                if (!jsonObj5.isNull("id")) {
                                    useruniqID = jsonObj5.getString("id");
                                }
                            }
                            String brideid = "";
                            if (jsonObj5.has("brideid")) {
                                if (!jsonObj5.isNull("brideid")) {
                                    brideid = jsonObj5.getString("brideid");
                                }
                            }
                            String groomid = "";
                            if (jsonObj5.has("groomid")) {
                                if (!jsonObj5.isNull("groomid")) {
                                    groomid = jsonObj5.getString("groomid");
                                }
                            }
                            String bridepicture = "";
                            if (jsonObj5.has("bridepicture")) {
                                if (!jsonObj5.isNull("bridepicture")) {
                                    bridepicture = jsonObj5.getString("bridepicture");
                                }
                            }
                            String groompicture = "";
                            if (jsonObj5.has("groompicture")) {
                                if (!jsonObj5.isNull("groompicture")) {
                                    groompicture = jsonObj5.getString("groompicture");
                                }
                            }
                            String message = "";
                            if (jsonObj5.has("message")) {
                                if (!jsonObj5.isNull("message")) {
                                    message = jsonObj5.getString("message");
                                }
                            }
                            String timestamp = "";
                            if (jsonObj5.has("timestamp")) {
                                if (!jsonObj5.isNull("timestamp")) {
                                    timestamp = jsonObj5.getString("timestamp");
                                }
                            }
                            String status = "";
                            if (jsonObj5.has("status")) {
                                if (!jsonObj5.isNull("status")) {
                                    status = jsonObj5.getString("status");
                                }
                            }
                            String commanpicture = "";
                            if (jsonObj5.has("commanpicture")) {
                                if (!jsonObj5.isNull("commanpicture")) {
                                    commanpicture = jsonObj5.getString("commanpicture");
                                }
                            }
                            s_id.add(useruniqID);
                            s_brideid.add(brideid);
                            s_groomid.add(groomid);
                            s_bridepicture.add(bridepicture);
                            s_groompicture.add(groompicture);
                            s_message.add(message);
                            s_timestamp.add(timestamp);
                            s_status.add(status);
                            s_commanpicture.add(commanpicture);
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
            if(s_id != null && !s_id.isEmpty()){
                mAdapterviewResult = new SuccessStoryResultAdpter(getActivity(),s_id,s_brideid,s_groomid,s_bridepicture,s_groompicture,s_message,s_timestamp,s_status,s_commanpicture);
                recycler_viewResult.setAdapter(mAdapterviewResult);
            }else{
                final BottomSheetDialog dialog = new BottomSheetDialog(getActivity());
                dialog.setContentView(R.layout.bottomdialogbox);
                dialog.setCancelable(true);
                TextView txt_messges = (TextView) dialog.findViewById(R.id.txt_messges);
                txt_messges.setText("No Profiles found!!");
                CardView crdSubmit = (CardView) dialog.findViewById(R.id.declineButton);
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

}