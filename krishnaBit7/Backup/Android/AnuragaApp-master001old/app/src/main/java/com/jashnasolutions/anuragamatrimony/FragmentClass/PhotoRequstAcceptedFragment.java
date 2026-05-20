package com.jashnasolutions.anuragamatrimony.FragmentClass;

import android.annotation.SuppressLint;
import android.app.ProgressDialog;
import android.content.Context;
import android.content.SharedPreferences;
import android.os.AsyncTask;
import android.os.Bundle;
import androidx.annotation.Nullable;
import com.google.android.material.snackbar.Snackbar;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import com.jashnasolutions.anuragamatrimony.Adpterpackage.PhotoRequstMangeAdpter2;
import com.jashnasolutions.anuragamatrimony.HelperClass.JSONParser;
import com.jashnasolutions.anuragamatrimony.R;

import org.apache.http.NameValuePair;
import org.apache.http.message.BasicNameValuePair;
import org.json.JSONArray;
import org.json.JSONObject;
import org.json.JSONTokener;

import java.util.ArrayList;
import java.util.List;

import static android.content.ContentValues.TAG;

public class PhotoRequstAcceptedFragment extends Fragment {


    private Context context;
    private Snackbar snackbar;
    private ProgressDialog pDialog;
    SharedPreferences pref;
    SharedPreferences.Editor editor;
    JSONParser jsonParserc = new JSONParser();
    private String uniqID,uSpage="1";

    private ArrayList<String> sR_id= new ArrayList<String>();
    private ArrayList<String> sR_senderID= new ArrayList<String>();
    private ArrayList<String> sR_receiverID= new ArrayList<String>();
    private ArrayList<String> sR_date= new ArrayList<String>();
    private ArrayList<String> sR_update_date= new ArrayList<String>();
    private ArrayList<String> sR_photo_protect= new ArrayList<String>();

    private RecyclerView recycler_viewResult;
    private RecyclerView.LayoutManager mLayoutManagerviewResult;
    private RecyclerView.Adapter mAdapterviewResult;
    private TextView txtIntsPending,title;


    public PhotoRequstAcceptedFragment() {
    }

    @Override
    public void onAttach(Context context) {
        super.onAttach(context);
        this.context = context;
    }

    @Nullable
    @Override
    public View onCreateView(LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        return inflater.inflate(R.layout.photorequstreceivedfragment, container, false);
    }

    @Override
    public void onViewCreated(View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
        loadListView(view);
    }

    private void loadListView(final View view_layout) {
        try {
            pref = getActivity().getSharedPreferences("LoginDetails", Context.MODE_PRIVATE);
            editor = pref.edit();
            uniqID = pref.getString("uniq_ID", null);
            if(uniqID != null && !uniqID.isEmpty()){
                new CreateSearchResult1().execute();
            }else{
                getActivity().getSupportFragmentManager().popBackStack();
            }

            recycler_viewResult =(RecyclerView)view_layout.findViewById(R.id.recycler_viewResult);
            txtIntsPending  =(TextView) view_layout.findViewById(R.id.txtIntsPending);
            title =(TextView) view_layout.findViewById(R.id.title);
            title.setText("Accepted By");


            recycler_viewResult.setHasFixedSize(true);
            mLayoutManagerviewResult = new LinearLayoutManager(getActivity(), LinearLayoutManager.VERTICAL, false);
            recycler_viewResult.setLayoutManager(mLayoutManagerviewResult);




        }catch (Exception ex){
            ex.printStackTrace();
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
    private class CreateSearchResult1 extends AsyncTask<Void, Void, Void> {
        @Override
        protected void onPreExecute() {
            super.onPreExecute();
            showProgressDialog();
        }

        @Override
        protected Void doInBackground(Void... voids) {
            try{
                sR_id.clear();
                sR_senderID.clear();
                sR_receiverID.clear();
                sR_date.clear();
                sR_update_date.clear();
                sR_photo_protect.clear();

                pref = getActivity().getSharedPreferences("LoginDetails", Context.MODE_PRIVATE);
                editor = pref.edit();
                String uniqIDs = pref.getString("uniq_ID", null);
                String  ptype ="Accept";

                String url_01 ="https://www.anuragamatrimony.com/json/pages/photorequestlist.php";
                List<NameValuePair> params = new ArrayList<NameValuePair>();
                params.add(new BasicNameValuePair("uniqID", uniqIDs.toString().trim()));
                params.add(new BasicNameValuePair("type", ptype.toString().trim()));
                params.add(new BasicNameValuePair("page", uSpage.toString().trim()));
                JSONObject json = jsonParserc.makeHttpRequest( url_01,"POST", params);
                Log.d("Create Response", json.toString());
                if (json != null) {
                    String addcont =json.getString("photorequestlist");
                    Object jsonResult = new JSONTokener(addcont).nextValue();
                    if(jsonResult instanceof JSONObject){
                        JSONObject jsonObj5 = new JSONObject(addcont);

                        String id = "";
                        if (jsonObj5.has("id")) {
                            if (!jsonObj5.isNull("id")) {
                                id = jsonObj5.getString("id");
                            }
                        }
                        String senderID = "";
                        if (jsonObj5.has("senderID")) {
                            if (!jsonObj5.isNull("senderID")) {
                                senderID = jsonObj5.getString("senderID");
                            }
                        }
                        String receiverID = "";
                        if (jsonObj5.has("receiverID")) {
                            if (!jsonObj5.isNull("receiverID")) {
                                receiverID = jsonObj5.getString("receiverID");
                            }
                        }
                        String date = "";
                        if (jsonObj5.has("date")) {
                            if (!jsonObj5.isNull("date")) {
                                date = jsonObj5.getString("date");
                            }
                        }
                        String update_date = "";
                        if (jsonObj5.has("update_date")) {
                            if (!jsonObj5.isNull("update_date")) {
                                update_date = jsonObj5.getString("update_date");
                            }
                        }
                        String photo_protect = "";
                        if (jsonObj5.has("photo_protect")) {
                            if (!jsonObj5.isNull("photo_protect")) {
                                photo_protect = jsonObj5.getString("photo_protect");
                            }
                        }

                        sR_id.add(id);
                        sR_senderID.add(senderID);
                        sR_receiverID.add(receiverID);
                        sR_date.add(date);
                        sR_update_date.add(update_date);
                        sR_photo_protect.add(photo_protect);

                    }else {
                        JSONArray rel = json.getJSONArray("photorequestlist");
                        for (int i = 0; i < rel.length(); i++) {
                            JSONObject jsonObj5 = rel.getJSONObject(i);

                            String id = "";
                            if (jsonObj5.has("id")) {
                                if (!jsonObj5.isNull("id")) {
                                    id = jsonObj5.getString("id");
                                }
                            }
                            String senderID = "";
                            if (jsonObj5.has("senderID")) {
                                if (!jsonObj5.isNull("senderID")) {
                                    senderID = jsonObj5.getString("senderID");
                                }
                            }
                            String receiverID = "";
                            if (jsonObj5.has("receiverID")) {
                                if (!jsonObj5.isNull("receiverID")) {
                                    receiverID = jsonObj5.getString("receiverID");
                                }
                            }
                            String date = "";
                            if (jsonObj5.has("date")) {
                                if (!jsonObj5.isNull("date")) {
                                    date = jsonObj5.getString("date");
                                }
                            }
                            String update_date = "";
                            if (jsonObj5.has("update_date")) {
                                if (!jsonObj5.isNull("update_date")) {
                                    update_date = jsonObj5.getString("update_date");
                                }
                            }
                            String photo_protect = "";
                            if (jsonObj5.has("photo_protect")) {
                                if (!jsonObj5.isNull("photo_protect")) {
                                    photo_protect = jsonObj5.getString("photo_protect");
                                }
                            }
                            sR_id.add(id);
                            sR_senderID.add(senderID);
                            sR_receiverID.add(receiverID);
                            sR_date.add(date);
                            sR_update_date.add(update_date);
                            sR_photo_protect.add(photo_protect);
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
            int sizes = sR_id.size();
            if(sR_id != null && !sR_id.isEmpty()){
                title.setText("Accepted By");
                txtIntsPending.setText(String.valueOf(sR_id.size())+"  Records Found");
                recycler_viewResult.getLayoutManager().scrollToPosition(0);
                mAdapterviewResult = new PhotoRequstMangeAdpter2(getActivity(),sR_id,sR_senderID,sR_receiverID,sR_date,sR_update_date,sR_photo_protect);
                recycler_viewResult.setAdapter(mAdapterviewResult);
            }else{
               // Toast.makeText(context,"No Profiles found!!",Toast.LENGTH_LONG).show();
            }
        }
    }
}