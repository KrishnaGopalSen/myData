package com.jashnasolutions.anuragamatrimony.Adpterpackage;

import android.annotation.SuppressLint;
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

public class SerachResultAdpterIntRec12 extends RecyclerView.Adapter<SerachResultAdpterIntRec12.ViewHolder> {


    Context context;
    private ArrayList<String> intsRe_proid = new ArrayList<String>();
    private ArrayList<String> intsRe_sex = new ArrayList<String>();
    private ArrayList<String> intsRe_name = new ArrayList<String>();
    private ArrayList<String> intsRe_photo = new ArrayList<String>();
    private ArrayList<String> intsRe_age = new ArrayList<String>();
    private ArrayList<String> intsRe_caste = new ArrayList<String>();
    private ArrayList<String> intsRe_location = new ArrayList<String>();
    private ArrayList<String> intsRe_SendSub = new ArrayList<String>();
    private ArrayList<String> intsRe_IRId = new ArrayList<String>();
    private ArrayList<String> intsRe_Cdate1 = new ArrayList<String>();
    private ArrayList<String> intsRe_pprotect = new ArrayList<String>();//Added By VN 4-jan-23 not to show photo if protected

    private ProgressDialog pDialog;
    SharedPreferences pref;
    SharedPreferences.Editor editor;
    JSONParser jsonParserc = new JSONParser();
    String message,RecId;
    private String calledFrom;//Added by VN 20-Jan23 to know previous activity for view profile"IRV"



    public SerachResultAdpterIntRec12(Context context, ArrayList<String> intsRe_proid, ArrayList<String> intsRe_sex, ArrayList<String> intsRe_name,
                                      ArrayList<String> intsRe_photo, ArrayList<String> intsRe_age, ArrayList<String> intsRe_caste, ArrayList<String> intsRe_location,
                                      ArrayList<String> intsRe_SendSub, ArrayList<String> intsRe_IRId, ArrayList<String> intsRe_Cdate1, ArrayList<String> intsRe_pprotect, String calledFrom) {

        super();
        this.context = context;
        this.intsRe_proid = intsRe_proid;
        this.intsRe_sex = intsRe_sex;
        this.intsRe_name = intsRe_name;
        this.intsRe_photo = intsRe_photo;
        this.intsRe_age = intsRe_age;
        this.intsRe_caste = intsRe_caste;
        this.intsRe_location = intsRe_location;
        this.intsRe_SendSub = intsRe_SendSub;
        this.intsRe_IRId = intsRe_IRId;
        this.intsRe_Cdate1 = intsRe_Cdate1;
        this.intsRe_pprotect = intsRe_pprotect;//Added By VN 4-jan-23 not to show photo if protected
        this.calledFrom = calledFrom;//Added by VN 20-Jan23 to know previous activity for view profile
    }

    @Override
    public ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        View v = LayoutInflater.from(viewGroup.getContext())
                .inflate(R.layout.intspendingaadpterviews, viewGroup, false);
        ViewHolder viewHolder = new ViewHolder(v);
        return viewHolder;
    }

    @Override
    public void onBindViewHolder(final ViewHolder viewHolder, @SuppressLint("RecyclerView") final int position) {
        try {
            //Commented as show photo if interest is received
//            //Added By VN 4-jan-23 not to show photo if protected
//            if(intsRe_pprotect.get(position) != null && !intsRe_pprotect.get(position).isEmpty()) {
//
//                if (intsRe_sex.equals("Male")) {
//                    viewHolder.imagwes.setImageResource(R.mipmap.boyimagep);
//
//                } else {
//                    viewHolder.imagwes.setImageResource(R.mipmap.girlimagep);
//
//                }
//            }
//            //ends..
//            else
                if (intsRe_photo.get(position) != null && !intsRe_photo.get(position).isEmpty()) {
                Picasso.with(context).load("https://www.anuragamatrimony.com/" + intsRe_photo.get(position)).into(viewHolder.imagwes);
            } else {
                if(intsRe_sex.get(position).equals("Male")){
                    viewHolder.imagwes.setImageResource(R.mipmap.boyimage);
                }else{
                    viewHolder.imagwes.setImageResource(R.mipmap.girlimage);
                }

            }

            if(intsRe_age.get(position) == null || intsRe_age.get(position) == "")
            {
                viewHolder.layer.setVisibility(View.GONE);
                viewHolder.layer1.setVisibility(View.GONE);

                viewHolder.txtuseId.setText(" " +intsRe_proid.get(position));
                String scastesect1 = "<b>" + "This Profile has been deleted." + "</b> ";
                viewHolder.txtdates.setText(Html.fromHtml(scastesect1));
            }else
            {
                viewHolder.txtuseId.setText(" " +intsRe_proid.get(position));
                String sage = "<b>" + "Age : " + "</b> " + intsRe_age.get(position)+"  Year ";
                viewHolder.txtage.setText(Html.fromHtml(sage));
                String sadd = "<b>" + "Location : " + "</b> " + intsRe_location.get(position);
                viewHolder.txtadd.setText(Html.fromHtml(sadd));
                String scastesect = "<b>" + "Sub Sect : " + "</b> " + intsRe_caste.get(position);
                viewHolder.txtcasteSect.setText(Html.fromHtml(scastesect));
                String scastesect1 = "<b>" + "Expression of Interest  :  "+intsRe_Cdate1.get(position)+ "</b> ";
                viewHolder.txtdates.setText(Html.fromHtml(scastesect1));
                viewHolder.txtmessa.setText(intsRe_SendSub.get(position));
                String ds = "<b>" + "Click to View Details  ("+intsRe_Cdate1.get(position)+ ")</b> ";
                viewHolder.txtviewdetils.setText(Html.fromHtml(ds));

                viewHolder.linearlayoutss.setVisibility(View.GONE);
                viewHolder.txtviewdetils.setVisibility(View.VISIBLE);
                viewHolder.cardView.setVisibility(View.GONE);
                viewHolder.txtviewdetils.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public void onClick(View v) {
                        RecId =intsRe_proid.get(position).toString();
                        if(RecId != null && !RecId.isEmpty()){
                            new CreateDelete().execute();
                            viewHolder.linearlayoutss.setVisibility(View.VISIBLE);
                            viewHolder.cardView.setVisibility(View.VISIBLE);
                            viewHolder.txtviewdetils.setVisibility(View.GONE);

                        }else{
                        }
                    }
                });

            }
            if(intsRe_age.get(position) == null || intsRe_age.get(position) == "")
            {
                viewHolder.txtviewdetils.setVisibility(View.GONE);
            }else{

            }


//            viewHolder.txtuseId.setText(intsRe_name.get(position)+"("+intsRe_proid.get(position)+")");
            if(intsRe_age.get(position) == null || intsRe_age.get(position) == "")
            {
                viewHolder.cardDeclined.setVisibility(View.GONE);
            }else{
                viewHolder.cardDeclined.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public void onClick(View v) {
                        RecId =intsRe_proid.get(position).toString();
                        if(RecId != null && !RecId.isEmpty()){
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
                                            intsRe_proid.remove(position);
                                            intsRe_sex.remove(position);
                                            intsRe_name.remove(position);
                                            intsRe_photo.remove(position);
                                            intsRe_age.remove(position);
                                            intsRe_caste.remove(position);
                                            intsRe_location.remove(position);
                                            intsRe_SendSub.remove(position);
                                            intsRe_IRId.remove(position);
                                            intsRe_Cdate1.remove(position);
                                            new CreateDelete1().execute();

                                        }
                                    })
                                    .setNegativeButton(android.R.string.no, new DialogInterface.OnClickListener() {
                                        public void onClick(DialogInterface dialog, int which) {
                                            // do nothing
                                        }
                                    })
                                    .setIcon(android.R.drawable.ic_dialog_alert)
                                    .show();
                        }else{
                        }

                    }
                });

            }

            if(intsRe_age.get(position) == null || intsRe_age.get(position) == "")
            {
                viewHolder.cardView.setVisibility(View.GONE);
            }else{
                viewHolder.cardView.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public void onClick(View v) {
                        try{
                            Intent intView = new Intent(context, ViewProfile.class);
                            intView.putExtra("profileID",intsRe_proid.get(position).toString());
                            intView.putExtra("calledFrom",calledFrom);//Added by VN 20-Jan23 to know previous activity for view profile
                            context.startActivity(intView);
                        }catch(Exception e){
                            e.printStackTrace();
                        }
                    }
                });

            }



            if(intsRe_age.get(position) == null || intsRe_age.get(position) == "")
            {
                viewHolder.cardAccept.setVisibility(View.GONE);
            }else{
                viewHolder.cardAccept.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public void onClick(View v) {
                        RecId =intsRe_proid.get(position).toString();
                        if(RecId != null && !RecId.isEmpty()){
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
                                            intsRe_proid.remove(position);
                                            intsRe_sex.remove(position);
                                            intsRe_name.remove(position);
                                            intsRe_photo.remove(position);
                                            intsRe_age.remove(position);
                                            intsRe_caste.remove(position);
                                            intsRe_location.remove(position);
                                            intsRe_SendSub.remove(position);
                                            intsRe_IRId.remove(position);
                                            intsRe_Cdate1.remove(position);
                                            new CreateDelete2().execute();

                                        }
                                    })
                                    .setNegativeButton(android.R.string.no, new DialogInterface.OnClickListener() {
                                        public void onClick(DialogInterface dialog, int which) {
                                            // do nothing
                                        }
                                    })
                                    .setIcon(android.R.drawable.ic_dialog_alert)
                                    .show();
                        }else{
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
        return intsRe_proid.size();
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {

        public ImageView imagwes;
        public TextView txtuseId,txtdates,txtmessa;
        public TextView txtadd,txtage,txtcasteSect,txtviewdetils;
        public LinearLayout linearlayoutss,layer,layer1;
        public TextView cardDeclined,cardView,cardAccept;


        public ViewHolder(View itemView) {
            super(itemView);
            imagwes = (ImageView) itemView.findViewById(R.id.imagwes);
            txtuseId = (TextView) itemView.findViewById(R.id.txtuseId);
            txtadd = (TextView) itemView.findViewById(R.id.txtadd);
            txtage = (TextView) itemView.findViewById(R.id.txtage);
            txtdates = (TextView) itemView.findViewById(R.id.txtdates);
            txtmessa = (TextView) itemView.findViewById(R.id.txtmessa);
            txtcasteSect  = (TextView) itemView.findViewById(R.id.txtcasteSect);
            txtviewdetils = (TextView) itemView.findViewById(R.id.txtviewdetils);
            linearlayoutss  = (LinearLayout) itemView.findViewById(R.id.linearlayoutss);
            layer = (LinearLayout) itemView.findViewById(R.id.layer);
            layer1 = (LinearLayout) itemView.findViewById(R.id.layer1);
            cardDeclined =(TextView)itemView.findViewById(R.id.cardDeclined);
            cardAccept =(TextView)itemView.findViewById(R.id.cardAccept);
            cardView =(TextView)itemView.findViewById(R.id.cardView);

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
                String type="view";

                String url_01 = Api.App_URL +"recintupdate.php";
                List<NameValuePair> params = new ArrayList<NameValuePair>();
                params.add(new BasicNameValuePair("uniqID", uniqID.toString().trim()));
                params.add(new BasicNameValuePair("RecId", RecId.toString().trim()));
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
                String type="accepted";

                String url_01 = Api.App_URL +"recintupdate.php";
                List<NameValuePair> params = new ArrayList<NameValuePair>();
                params.add(new BasicNameValuePair("uniqID", uniqID.toString().trim()));
                params.add(new BasicNameValuePair("RecId", RecId.toString().trim()));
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

            } else {
            }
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
                String type="declined";

                String url_01 = Api.App_URL +"recintupdate.php";
                List<NameValuePair> params = new ArrayList<NameValuePair>();
                params.add(new BasicNameValuePair("uniqID", uniqID.toString().trim()));
                params.add(new BasicNameValuePair("RecId", RecId.toString().trim()));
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

            } else {
            }
        }
    }

}



