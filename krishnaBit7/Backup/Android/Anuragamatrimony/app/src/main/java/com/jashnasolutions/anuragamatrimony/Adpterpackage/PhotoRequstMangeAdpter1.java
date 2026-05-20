package com.jashnasolutions.anuragamatrimony.Adpterpackage;

import android.annotation.SuppressLint;
import android.app.ProgressDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.AsyncTask;
import android.os.Build;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import androidx.appcompat.app.AlertDialog;
import androidx.cardview.widget.CardView;
import androidx.recyclerview.widget.RecyclerView;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import com.jashnasolutions.anuragamatrimony.HelperClass.Api;
import com.jashnasolutions.anuragamatrimony.HelperClass.JSONParser;
import com.jashnasolutions.anuragamatrimony.HomePackage.ViewPhotorequest;
import com.jashnasolutions.anuragamatrimony.HomePackage.ViewProfile;
import com.jashnasolutions.anuragamatrimony.R;

import org.apache.http.NameValuePair;
import org.apache.http.message.BasicNameValuePair;
import org.json.JSONObject;

import java.util.ArrayList;
import java.util.List;
import java.util.StringTokenizer;

import static android.content.ContentValues.TAG;

public class PhotoRequstMangeAdpter1 extends RecyclerView.Adapter<PhotoRequstMangeAdpter1.ViewHolder> {


    Context context;
    private ArrayList<String> sR_id= new ArrayList<String>();
    private ArrayList<String> sR_senderID= new ArrayList<String>();
    private ArrayList<String> sR_receiverID= new ArrayList<String>();
    private ArrayList<String> sR_date= new ArrayList<String>();
    private ArrayList<String> sR_update_date= new ArrayList<String>();

    private ProgressDialog pDialog;
    SharedPreferences pref;
    SharedPreferences.Editor editor;
    JSONParser jsonParserc = new JSONParser();
    String message,RecId,message1,senderID;

    public PhotoRequstMangeAdpter1(Context context, ArrayList<String> sR_id, ArrayList<String> sR_senderID, ArrayList<String> sR_receiverID,
                                   ArrayList<String> sR_date, ArrayList<String> sR_update_date) {
        super();
        this.context = context;
        this.sR_id = sR_id;
        this.sR_senderID = sR_senderID;
        this.sR_receiverID = sR_receiverID;
        this.sR_date = sR_date;
        this.sR_update_date = sR_update_date;
    }

    @Override
    public ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        View v = LayoutInflater.from(viewGroup.getContext())
                .inflate(R.layout.photorequstadpter01, viewGroup, false);
        ViewHolder viewHolder = new ViewHolder(v);
        return viewHolder;
    }

    @Override
    public void onBindViewHolder(ViewHolder viewHolder, @SuppressLint("RecyclerView") final int position) {
        try {

            viewHolder.txtuseId.setText(sR_senderID.get(position));

            viewHolder.txtuseId.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    try{
                        Intent intView = new Intent(context, ViewProfile.class);
                        intView.putExtra("profileID",sR_senderID.get(position).toString());
                        intView.putExtra("calledFrom","PRM1");
                        context.startActivity(intView);
                    }catch(Exception e){
                        e.printStackTrace();
                    }
                }
            });


            if(sR_date.get(position) != null && !sR_date.get(position).isEmpty()){
                String currentString = sR_date.get(position);
                StringTokenizer tokens = new StringTokenizer(currentString, "-");
                String first = tokens.nextToken();
                String second = tokens.nextToken();
                String thard = tokens.nextToken();
                viewHolder.txtdates.setText(thard+"-"+second+"-"+first);
            }else{
                viewHolder.txtdates.setText(sR_date.get(position));
            }

            viewHolder.txtAccepts.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    senderID =sR_senderID.get(position).toString();
                    if(senderID != null && !senderID.isEmpty()){
                        AlertDialog.Builder builder;
                        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.LOLLIPOP) {
                            builder = new AlertDialog.Builder(context);
                        } else {
                            builder = new AlertDialog.Builder(context);
                        }
                        builder.setTitle("Are you sure ?")
                                .setMessage("")
                                .setPositiveButton(android.R.string.yes, new DialogInterface.OnClickListener() {
                                    public void onClick(DialogInterface dialog, int which) {
                                        sR_id.remove(position);
                                        sR_senderID.remove(position);
                                        sR_receiverID.remove(position);
                                        sR_date.remove(position);
                                        sR_update_date.remove(position);
                                        new CreateDelete1().execute();
                                    }
                                })
                                .setNegativeButton(android.R.string.no, new DialogInterface.OnClickListener() {
                                    public void onClick(DialogInterface dialog, int which) {
                                    }
                                })
                                .setIcon(android.R.drawable.ic_dialog_alert)
                                .show();
                    }else{

                    }

                }
            });
            viewHolder.txtdeline.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    senderID =sR_senderID.get(position).toString();
                    if(senderID != null && !senderID.isEmpty()){
                        AlertDialog.Builder builder;
                        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.LOLLIPOP) {
                            builder = new AlertDialog.Builder(context);
                        } else {
                            builder = new AlertDialog.Builder(context);
                        }
                        builder.setTitle("Are you sure ?")
                                .setMessage("")
                                .setPositiveButton(android.R.string.yes, new DialogInterface.OnClickListener() {
                                    public void onClick(DialogInterface dialog, int which) {
                                        sR_id.remove(position);
                                        sR_senderID.remove(position);
                                        sR_receiverID.remove(position);
                                        sR_date.remove(position);
                                        sR_update_date.remove(position);
//                                        new CreateDelete1().execute();
                                        new CreateDelete2().execute();//corrected by VN 20-jan-23 to update decline status
                                    }
                                })
                                .setNegativeButton(android.R.string.no, new DialogInterface.OnClickListener() {
                                    public void onClick(DialogInterface dialog, int which) {
                                    }
                                })
                                .setIcon(android.R.drawable.ic_dialog_alert)
                                .show();
                    }else{

                    }

                }
            });




        } catch (Exception e) {
            e.printStackTrace();
        }

    }

    @Override
    public int getItemCount() {
        return sR_id.size();
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {


        public TextView txtuseId,txtdates,txtAccepts,txtdeline;


        public ViewHolder(View itemView) {
            super(itemView);
            txtuseId = (TextView) itemView.findViewById(R.id.txtuseId);
            txtdates = (TextView) itemView.findViewById(R.id.txtdates);
            txtAccepts = (TextView) itemView.findViewById(R.id.txtAccepts);
            txtdeline = (TextView) itemView.findViewById(R.id.txtdeline);
        }

    }
    private class CreateDelete1 extends AsyncTask<Void, Void, Void> {
        @Override
        protected void onPreExecute() {
            super.onPreExecute();
            showProgressDialog();
        }

        @Override
        protected Void doInBackground(Void... voids) {
            try {
                pref = context.getSharedPreferences("LoginDetails", Context.MODE_PRIVATE);
                editor = pref.edit();
                String uniqID = pref.getString("uniq_ID", null);
                String type="accept";

                String url_01 = Api.App_URL +"photounprotecrequestupdate.php";
                List<NameValuePair> params = new ArrayList<NameValuePair>();
                params.add(new BasicNameValuePair("uniqID", uniqID.toString().trim()));
//                params.add(new BasicNameValuePair("RecId", RecId.toString().trim()));
                params.add(new BasicNameValuePair("senderID", senderID.toString().trim()));
                params.add(new BasicNameValuePair("type", type.toString().trim()));
                JSONObject jsonObj = jsonParserc.makeHttpRequest(url_01, "POST", params);
                Log.d("Create Response", jsonObj.toString());
                if (jsonObj != null) {
                    if (jsonObj.has("message")) {
                        if (!jsonObj.isNull("message")) {
                            message = jsonObj.getString("message");
                        } else {
                            message = "";
                        }
                    }
                } else {
                    Log.e(TAG, "server. busy");
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
            return null;
        }

        @SuppressLint("NewApi")
        protected void onPostExecute(Void aVoid) {
            super.onPostExecute(aVoid);
            if (pDialog != null && pDialog.isShowing()) {
                pDialog.dismiss();
            }
            if (message != null && !message.isEmpty()) {
                final BottomSheetDialog dialog = new BottomSheetDialog(context);
                dialog.setContentView(R.layout.bottomdialogbox);
                dialog.setCancelable(true);
                TextView txt_messges = (TextView) dialog.findViewById(R.id.txt_messges);
                txt_messges.setText(message);
                CardView crdSubmit = (CardView) dialog.findViewById(R.id.declineButton);
                crdSubmit.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public void onClick(View view) {
                        //Added By VN 20-jan-23 to update the photoRequest screen
                        Intent intents = new Intent(context, ViewPhotorequest.class);
                        context.startActivity(intents);
                        //ends..
                        dialog.dismiss();

                    }
                });
                dialog.show();
            } else {
            }
        }
    }
    private class CreateDelete2 extends AsyncTask<Void, Void, Void> {
        @Override
        protected void onPreExecute() {
            super.onPreExecute();
            showProgressDialog();
        }

        @Override
        protected Void doInBackground(Void... voids) {
            try {
                pref = context.getSharedPreferences("LoginDetails", Context.MODE_PRIVATE);
                editor = pref.edit();
                String uniqID = pref.getString("uniq_ID", null);
                String type="decline";

                String url_01 = Api.App_URL +"photounprotecrequestupdate.php";
                List<NameValuePair> params = new ArrayList<NameValuePair>();
                    params.add(new BasicNameValuePair("uniqID", uniqID.toString().trim()));
                params.add(new BasicNameValuePair("senderID", senderID.toString().trim()));
                params.add(new BasicNameValuePair("type", type.toString().trim()));
                JSONObject jsonObj = jsonParserc.makeHttpRequest(url_01, "POST", params);
                Log.d("Create Response", jsonObj.toString());
                if (jsonObj != null) {
                    if (jsonObj.has("message")) {
                        if (!jsonObj.isNull("message")) {
                            message1 = jsonObj.getString("message");
                        } else {
                            message1 = "";
                        }
                    }
                } else {
                    Log.e(TAG, "server. busy");
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
            return null;
        }

        @SuppressLint("NewApi")
        protected void onPostExecute(Void aVoid) {
            super.onPostExecute(aVoid);
            if (pDialog != null && pDialog.isShowing()) {
                pDialog.dismiss();
            }
            if (message1 != null && !message1.isEmpty()) {
                final BottomSheetDialog dialog = new BottomSheetDialog(context);
                dialog.setContentView(R.layout.bottomdialogbox);
                dialog.setCancelable(true);
                TextView txt_messges = (TextView) dialog.findViewById(R.id.txt_messges);
                txt_messges.setText(message1);
                CardView crdSubmit = (CardView) dialog.findViewById(R.id.declineButton);
                crdSubmit.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public void onClick(View view) {
                        //Added By VN 20-jan-23 to update the photoRequest screen
                        Intent intents = new Intent(context, ViewPhotorequest.class);
                        context.startActivity(intents);
                        //ends..
                        dialog.dismiss();

                    }
                });
                dialog.show();

            } else {
            }
        }
    }


    private void showProgressDialog() {
        if (pDialog == null) {
            pDialog = new ProgressDialog(context);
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

}
