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

import com.jashnasolutions.anuragamatrimony.Adpterpackage.SerachResultAdpterIntMsgRepl;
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

public class MessgesReplieViewsFragment extends Fragment {


    private Context context;
    private Snackbar snackbar;
    private ProgressDialog pDialog;
    SharedPreferences pref;
    SharedPreferences.Editor editor;
    JSONParser jsonParserc = new JSONParser();

    private ArrayList<String> intsRe_proid = new ArrayList<String>();
    private ArrayList<String> intsRe_sex = new ArrayList<String>();
    private ArrayList<String> intsRe_name = new ArrayList<String>();
    private ArrayList<String> intsRe_photo = new ArrayList<String>();
    private ArrayList<String> intsRe_age = new ArrayList<String>();
    private ArrayList<String> intsRe_caste = new ArrayList<String>();
    private ArrayList<String> intsRe_location = new ArrayList<String>();
    private ArrayList<String> intsRe_SendSub = new ArrayList<String>();
    private ArrayList<String> intsSendDt = new ArrayList<String>();
    private ArrayList<String> intsSendMsg = new ArrayList<String>();
    private ArrayList<String> intsMessageId = new ArrayList<String>();
    private ArrayList<String> intsResDt = new ArrayList<String>();
    private ArrayList<String> intsResMsg = new ArrayList<String>();
    private ArrayList<String> intsRe_pprotect = new ArrayList<String>();//Added By VN 4-jan-23 not to show photo if protected

    private RecyclerView recycler_viewResult;
    private RecyclerView.LayoutManager mLayoutManagerviewResult;
    private RecyclerView.Adapter mAdapterviewResult;

    private String uniqID,uSpage="1";
    TextView txtIntsPending,txtes;


    public MessgesReplieViewsFragment() {
    }

    @Override
    public void onAttach(Context context) {
        super.onAttach(context);
        this.context = context;
    }

    @Nullable
    @Override
    public View onCreateView(LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        return inflater.inflate(R.layout.intsendpendingfragment, container, false);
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
                new CreateReceivedpending().execute();
            }else{
                getActivity().getSupportFragmentManager().popBackStack();
            }
            recycler_viewResult =(RecyclerView)view_layout.findViewById(R.id.recycler_viewResult);
            txtIntsPending  =(TextView) view_layout.findViewById(R.id.txtIntsPending);
            txtes =(TextView) view_layout.findViewById(R.id.txtes);
            txtes.setText("Replied");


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


    private class CreateReceivedpending extends AsyncTask<Void, Void, Void> {
        @Override
        protected void onPreExecute() {
            super.onPreExecute();
            showProgressDialog();
        }
        @Override
        protected Void doInBackground(Void... voids) {
            try{

                intsRe_proid.clear();
                intsRe_sex.clear();
                intsRe_name.clear();
                intsRe_photo.clear();
                intsRe_age.clear();
                intsRe_caste.clear();
                intsRe_location.clear();
                intsRe_SendSub.clear();
                intsSendDt.clear();
                intsSendMsg.clear();
                intsMessageId.clear();
                intsResDt.clear();
                intsResMsg.clear();
                intsRe_pprotect.clear();//Added By VN 4-jan-23 not to show photo if protected

                pref = getActivity().getSharedPreferences("LoginDetails", Context.MODE_PRIVATE);
                editor = pref.edit();
                String uniqID = pref.getString("uniq_ID", null);
                String url_01 = "https://www.anuragamatrimony.com/json/pages/viewmessagereplied.php";
                List<NameValuePair> params = new ArrayList<NameValuePair>();
                params.add(new BasicNameValuePair("uniqID", uniqID.toString().trim()));
                params.add(new BasicNameValuePair("page", uSpage.toString().trim()));
                JSONObject json = jsonParserc.makeHttpRequest( url_01,"POST", params);
                Log.d("Create Response", json.toString());
                if (json != null) {
                    String addcont =json.getString("viewmessagereplied");
                    Object jsonResult = new JSONTokener(addcont).nextValue();
                    if(jsonResult instanceof JSONObject){
                        JSONObject jsonObj5 = new JSONObject(addcont);
                        String proid = "";
                        if (jsonObj5.has("proid")) {
                            if (!jsonObj5.isNull("proid")) {
                                proid = jsonObj5.getString("proid");
                            }
                        }
                        String sex = "";
                        if (jsonObj5.has("sex")) {
                            if (!jsonObj5.isNull("sex")) {
                                sex = jsonObj5.getString("sex");
                            }
                        }
                        String name = "";
                        if (jsonObj5.has("name")) {
                            if (!jsonObj5.isNull("name")) {
                                name = jsonObj5.getString("name");
                            }
                        }
                        String photo = "";
                        if (jsonObj5.has("photo")) {
                            if (!jsonObj5.isNull("photo")) {
                                photo = jsonObj5.getString("photo");
                            }
                        }
                        String age = "";
                        if (jsonObj5.has("age")) {
                            if (!jsonObj5.isNull("age")) {
                                age = jsonObj5.getString("age");
                            }
                        }
                        String caste = "";
                        if (jsonObj5.has("caste")) {
                            if (!jsonObj5.isNull("caste")) {
                                caste = jsonObj5.getString("caste");
                            }
                        }
                        String location = "";
                        if (jsonObj5.has("location")) {
                            if (!jsonObj5.isNull("location")) {
                                location = jsonObj5.getString("location");
                            }
                        }
                        String SendSub = "";
                        if (jsonObj5.has("SendSub")) {
                            if (!jsonObj5.isNull("SendSub")) {
                                SendSub = jsonObj5.getString("SendSub");
                            }
                        }
                        String SendMsg = "";
                        if (jsonObj5.has("SendMsg")) {
                            if (!jsonObj5.isNull("SendMsg")) {
                                SendMsg = jsonObj5.getString("SendMsg");
                            }
                        }
                        String SendDt = "";
                        if (jsonObj5.has("SendDt")) {
                            if (!jsonObj5.isNull("SendDt")) {
                                SendDt = jsonObj5.getString("SendDt");
                            }
                        }
                        String MessageId = "";
                        if (jsonObj5.has("MessageId")) {
                            if (!jsonObj5.isNull("MessageId")) {
                                MessageId = jsonObj5.getString("MessageId");
                            }
                        }
                        String ResDt = "";
                        if (jsonObj5.has("ResDt")) {
                            if (!jsonObj5.isNull("ResDt")) {
                                ResDt = jsonObj5.getString("ResDt");
                            }
                        }
                        String ResMsg = "";
                        if (jsonObj5.has("ResMsg")) {
                            if (!jsonObj5.isNull("ResMsg")) {
                                ResMsg = jsonObj5.getString("ResMsg");
                            }
                        }
                        //Added By VN 4-jan-23 not to show photo if protected
                        String pprotect = "";
                        if (jsonObj5.has("pprotect")) {
                            if (!jsonObj5.isNull("pprotect")) {
                                pprotect = jsonObj5.getString("pprotect");
                            }
                        }
                        //ends..
                        intsRe_proid.add(proid);
                        intsRe_sex.add(sex);
                        intsRe_name.add(name);
                        intsRe_photo.add(photo);
                        intsRe_age.add(age);
                        intsRe_caste.add(caste);
                        intsRe_location.add(location);
                        intsRe_SendSub.add(SendSub);
                        intsSendDt.add(SendDt);
                        intsSendMsg.add(SendMsg);
                        intsMessageId.add(MessageId);
                        intsResDt.add(ResDt);
                        intsResMsg.add(ResMsg);
                        intsRe_pprotect.add(pprotect); //Added By VN 4-jan-23 not to show photo if protected
                    }else {
                        JSONArray rel = json.getJSONArray("viewmessagereplied");
                        for (int i = 0; i < rel.length(); i++) {
                            JSONObject jsonObj5 = rel.getJSONObject(i);

                            String proid = "";
                            if (jsonObj5.has("proid")) {
                                if (!jsonObj5.isNull("proid")) {
                                    proid = jsonObj5.getString("proid");
                                }
                            }
                            String sex = "";
                            if (jsonObj5.has("sex")) {
                                if (!jsonObj5.isNull("sex")) {
                                    sex = jsonObj5.getString("sex");
                                }
                            }
                            String name = "";
                            if (jsonObj5.has("name")) {
                                if (!jsonObj5.isNull("name")) {
                                    name = jsonObj5.getString("name");
                                }
                            }
                            String photo = "";
                            if (jsonObj5.has("photo")) {
                                if (!jsonObj5.isNull("photo")) {
                                    photo = jsonObj5.getString("photo");
                                }
                            }
                            String age = "";
                            if (jsonObj5.has("age")) {
                                if (!jsonObj5.isNull("age")) {
                                    age = jsonObj5.getString("age");
                                }
                            }
                            String caste = "";
                            if (jsonObj5.has("caste")) {
                                if (!jsonObj5.isNull("caste")) {
                                    caste = jsonObj5.getString("caste");
                                }
                            }
                            String location = "";
                            if (jsonObj5.has("location")) {
                                if (!jsonObj5.isNull("location")) {
                                    location = jsonObj5.getString("location");
                                }
                            }
                            String SendSub = "";
                            if (jsonObj5.has("SendSub")) {
                                if (!jsonObj5.isNull("SendSub")) {
                                    SendSub = jsonObj5.getString("SendSub");
                                }
                            }
                            String SendMsg = "";
                            if (jsonObj5.has("SendMsg")) {
                                if (!jsonObj5.isNull("SendMsg")) {
                                    SendMsg = jsonObj5.getString("SendMsg");
                                }
                            }
                            String SendDt = "";
                            if (jsonObj5.has("SendDt")) {
                                if (!jsonObj5.isNull("SendDt")) {
                                    SendDt = jsonObj5.getString("SendDt");
                                }
                            }
                            String MessageId = "";
                            if (jsonObj5.has("MessageId")) {
                                if (!jsonObj5.isNull("MessageId")) {
                                    MessageId = jsonObj5.getString("MessageId");
                                }
                            }

                            String ResDt = "";
                            if (jsonObj5.has("ResDt")) {
                                if (!jsonObj5.isNull("ResDt")) {
                                    ResDt = jsonObj5.getString("ResDt");
                                }
                            }
                            String ResMsg = "";
                            if (jsonObj5.has("ResMsg")) {
                                if (!jsonObj5.isNull("ResMsg")) {
                                    ResMsg = jsonObj5.getString("ResMsg");
                                }
                            }
                            //Added By VN 4-jan-23 not to show photo if protected
                            String pprotect = "";
                            if (jsonObj5.has("pprotect")) {
                                if (!jsonObj5.isNull("pprotect")) {
                                    pprotect = jsonObj5.getString("pprotect");
                                }
                            }
                            //ends..
                            intsRe_proid.add(proid);
                            intsRe_sex.add(sex);
                            intsRe_name.add(name);
                            intsRe_photo.add(photo);
                            intsRe_age.add(age);
                            intsRe_caste.add(caste);
                            intsRe_location.add(location);
                            intsRe_SendSub.add(SendSub);
                            intsSendDt.add(SendDt);
                            intsSendMsg.add(SendMsg);
                            intsMessageId.add(MessageId);
                            intsResDt.add(ResDt);
                            intsResMsg.add(ResMsg);
                            intsRe_pprotect.add(pprotect); //Added By VN 4-jan-23 not to show photo if protected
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
           try{
               if(intsRe_proid != null && !intsRe_proid.isEmpty()){
                   //Commented and Added By VN 4-jan-23 not to show photo if protected
//                   mAdapterviewResult = new SerachResultAdpterIntMsgRepl(getActivity(), intsRe_proid,intsRe_sex,intsRe_name,intsRe_photo,intsRe_age,intsRe_caste,intsRe_location,intsRe_SendSub,intsSendDt,intsSendMsg,intsMessageId,intsResDt,intsResMsg);
                   mAdapterviewResult = new SerachResultAdpterIntMsgRepl(getActivity(), intsRe_proid,intsRe_sex,intsRe_name,intsRe_photo,intsRe_age,intsRe_caste,intsRe_location,intsRe_SendSub,intsSendDt,intsSendMsg,
                           intsMessageId,intsResDt,intsResMsg,intsRe_pprotect,"MSA");
                   //ends..
                   recycler_viewResult.setAdapter(mAdapterviewResult);
                   txtIntsPending.setText(String.valueOf(intsRe_proid.size())+"  Records Found");
               }else{
                   txtIntsPending.setText("0  Records Found");
               }


           }catch (Exception e){
               e.printStackTrace();
           }

        }
    }
}
