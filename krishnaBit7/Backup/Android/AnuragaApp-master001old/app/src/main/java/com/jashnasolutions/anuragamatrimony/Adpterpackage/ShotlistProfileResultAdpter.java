package com.jashnasolutions.anuragamatrimony.Adpterpackage;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.app.ProgressDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.AsyncTask;
import android.os.Build;
import androidx.appcompat.app.AlertDialog;
import androidx.recyclerview.widget.RecyclerView;
import android.text.Html;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;

import com.jashnasolutions.anuragamatrimony.HelperClass.Api;
import com.jashnasolutions.anuragamatrimony.HelperClass.JSONParser;
import com.jashnasolutions.anuragamatrimony.HomePackage.ViewProfile;
import com.jashnasolutions.anuragamatrimony.R;
import com.squareup.picasso.Picasso;

import org.apache.http.NameValuePair;
import org.apache.http.message.BasicNameValuePair;
import org.json.JSONObject;

import java.util.ArrayList;
import java.util.List;

import static android.content.ContentValues.TAG;

public class ShotlistProfileResultAdpter extends RecyclerView.Adapter<ShotlistProfileResultAdpter.ViewHolder> {


    Context context;
    private ArrayList<String> sR_uniqID= new ArrayList<String>();
    private ArrayList<String> sR_mstatus= new ArrayList<String>();
    private ArrayList<String> sR_age= new ArrayList<String>();
    private ArrayList<String> sR_city= new ArrayList<String>();
    private ArrayList<String> sR_photo= new ArrayList<String>();
    //Added by VN 4-jan-23 not to show photo if protected
    private ArrayList<String> sR_pprotect= new ArrayList<String>();

    //ends..
    private ArrayList<String> sR_blocksta= new ArrayList<String>();//Added sR_blocksta By VN 17July23 for showing if profile is BLOCKED
    private String uSsex ,sR_mstatus1 = "";;

    private ProgressDialog pDialog;
    SharedPreferences pref;
    SharedPreferences.Editor editor;
    JSONParser jsonParserc = new JSONParser();
    String message,RecId;
    private LinearLayout linear05,lin;
//    TextView linearViewProfile,cardDelecte,txtage;

    private String uSpage;//Added uSpage to return the view profile back to same page no.
    public ShotlistProfileResultAdpter(Context context, ArrayList<String> sR_uniqID, ArrayList<String> sR_mstatus,
                                       ArrayList<String> sR_age, ArrayList<String> sR_city,
                                       ArrayList<String> sR_photo, String uSsex, ArrayList<String> sR_pprotect,
                                       String uSpage, ArrayList<String> sR_blocksta) {//Added sR_blocksta By VN 17July23 for showing if profile is BLOCKED

        super();
        this.context = context;
        this.sR_uniqID = sR_uniqID;
        this.sR_mstatus = sR_mstatus;
        this.sR_age = sR_age;
        this.sR_city = sR_city;
        this.sR_photo = sR_photo;
        this.uSsex = uSsex;
        this.sR_pprotect = sR_pprotect;//Added By VN 4-jan-23 not to show photo if protected
        this.uSpage=uSpage;//Added uSpage to return the view profile back to same page no.
        this.sR_blocksta = sR_blocksta;//Added sR_blocksta By VN 17July23 for showing if profile is BLOCKED
    }

    @Override
    public ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        View v = LayoutInflater.from(viewGroup.getContext())
                .inflate(R.layout.shotlistedprofileadpter, viewGroup, false);


        ViewHolder viewHolder = new ViewHolder(v);
        return viewHolder;

    }


    @Override
    public void onBindViewHolder(ViewHolder viewHolder, @SuppressLint("RecyclerView") final int position) {


        try {
            //Added sR_blocksta By VN 17July23 for showing if profile is BLOCKED
            if(sR_blocksta.get(position).equals("yes"))
                viewHolder.txtblockprof.setText(" Blocked ");

            else
                viewHolder.txtblockprof.setVisibility(View.GONE);
//                Ends..
            //Added By VN 4-jan-23 not to show photo if protected
            if(sR_pprotect.get(position) != null && !sR_pprotect.get(position).isEmpty()) {

                if (uSsex.equals("Male")) {
                    viewHolder.imagwes.setImageResource(R.mipmap.boyimagep);

                } else {
                    viewHolder.imagwes.setImageResource(R.mipmap.girlimagep);

                }
            }
            //ends..
                else if (sR_photo.get(position) != null && !sR_photo.get(position).isEmpty()) {
                Picasso.with(context).load("https://www.anuragamatrimony.com/" + sR_photo.get(position)).into(viewHolder.imagwes);
            } else {
                if(uSsex.equals("Male")){
                    viewHolder.imagwes.setImageResource(R.mipmap.girlimage);
                }else{
                    viewHolder.imagwes.setImageResource(R.mipmap.boyimage);
                }

            }

            if(sR_age.get(position) == null || sR_age.get(position) == ""){
                viewHolder.txtuseId.setText(sR_uniqID.get(position));
                String sMS = "<b>" + "This Profile has been Deleted. " + "</b> ";
                viewHolder.txtmstates.setText(Html.fromHtml(sMS));
                String txtage = "";
                String sage = "";
                viewHolder.txtage.setText(Html.fromHtml(sage));

                String sadd = "";
                viewHolder.txtadd.setText(Html.fromHtml(sadd));

            }else{
            viewHolder.txtuseId.setText(sR_uniqID.get(position));
            String sMS = "<b>" + "Marital Status : " + "</b> " + sR_mstatus.get(position);
            viewHolder.txtmstates.setText(Html.fromHtml(sMS));
            String txtage = "";
            String sage = "<b>" + "Age : " + "</b> " + sR_age.get(position)+"  Year ";
            viewHolder.txtage.setText(Html.fromHtml(sage));

            String sadd = "<b>" + "Locations : " + "</b> " + sR_city.get(position);
            viewHolder.txtadd.setText(Html.fromHtml(sadd));
            }


//
//            if(sR_uniqID == null || sR_uniqID.isEmpty()){
//                viewHolder.txtage.setVisibility( viewHolder.txtage.GONE);
////                cardDelecte.setVisibility(cardDelecte.GONE);
//
//            }
            if(sR_age.get(position) == null || sR_age.get(position) == ""){
                viewHolder.linearViewProfile.setVisibility(View.GONE);
            }else {
                viewHolder.linearViewProfile.setVisibility(View.VISIBLE);//Changed by VN 20-jan-23 to make view profile button visible
                viewHolder.linearViewProfile.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public void onClick(View v) {
                        try {
                            Intent intView = new Intent(context, ViewProfile.class);
                            intView.putExtra("profileID", sR_uniqID.get(position).toString());
                            intView.putExtra("calledFrom","SP");//Added by VN 20-Jan23 to know previous activity for view profile
                            intView.putExtra("page",uSpage);//Added uSpage to return the view profile back to same page no.
                            context.startActivity(intView);
                            ((Activity)context).finish();
                        } catch (Exception e) {
                            e.printStackTrace();
                        }
                    }
                });
            }
            if(sR_age.get(position) == null || sR_age.get(position) == ""){
                viewHolder.cardDelecte.setVisibility(View.GONE);

            }else {
                viewHolder.cardDelecte.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public void onClick(View v) {
                        RecId = sR_uniqID.get(position).toString();
                        if (RecId != null && !RecId.isEmpty()) {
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
                                            sR_uniqID.remove(position);
                                            sR_mstatus.remove(position);
                                            sR_age.remove(position);
                                            sR_city.remove(position);
                                            sR_photo.remove(position);
                                            new CreateDelete().execute();

                                        }
                                    })
                                    .setNegativeButton(android.R.string.no, new DialogInterface.OnClickListener() {
                                        public void onClick(DialogInterface dialog, int which) {
                                            // do nothing
                                        }
                                    })
                                    .setIcon(android.R.drawable.ic_dialog_alert)
                                    .show();
                        } else {
//.setMessage("Are you sure you want to delete this entry?")
                        }

                    }
                });
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

    }

    @Override
    public int getItemCount() {
        return sR_uniqID.size();
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {

        public ImageView imagwes;
        public TextView txtuseId, txtmstates,cardDelecte,txtblockprof;//Added by VN 17July for showing blocked if profile is blocked
        public TextView txtadd,txtage,linearViewProfile;
        public LinearLayout linear05,lin;


        public ViewHolder(View itemView) {
            super(itemView);
            imagwes = (ImageView) itemView.findViewById(R.id.imagwes);
            txtuseId = (TextView) itemView.findViewById(R.id.txtuseId);
            txtmstates = (TextView) itemView.findViewById(R.id.txtmstates);
            txtage = (TextView) itemView.findViewById(R.id.txtage);
            txtadd = (TextView) itemView.findViewById(R.id.txtadd);
            cardDelecte = (TextView) itemView.findViewById(R.id.cardDelecte);
            linearViewProfile = (TextView) itemView.findViewById(R.id.linearViewProfile);
            linear05 =(LinearLayout)itemView.findViewById(R.id.linear05);
            lin =(LinearLayout)itemView.findViewById(R.id.lin);
            txtblockprof = (TextView) itemView.findViewById(R.id.txtblockprof);//Added by VN 17July for showing blocked if profile is blocked

//            if(sR_age.get(position) != null || sR_age.get(position) != ""){
//                linearViewProfile.setVisibility(View.GONE);
//                cardDelecte.setVisibility(View.GONE);
//            }

        }

    }

    private class CreateDelete extends AsyncTask<Void, Void, Void> {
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

                String url_01 = Api.App_URL +"removeshortlist.php";
                List<NameValuePair> params = new ArrayList<NameValuePair>();
                params.add(new BasicNameValuePair("uniqID", uniqID.toString().trim()));
                params.add(new BasicNameValuePair("resID", RecId.toString().trim()));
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
                notifyDataSetChanged();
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
