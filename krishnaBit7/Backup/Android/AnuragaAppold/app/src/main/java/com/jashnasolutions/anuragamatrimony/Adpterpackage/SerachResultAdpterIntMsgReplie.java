package com.jashnasolutions.anuragamatrimony.Adpterpackage;

import android.annotation.SuppressLint;
import android.app.ProgressDialog;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.AsyncTask;
import androidx.recyclerview.widget.RecyclerView;
import android.text.Html;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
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
import java.util.StringTokenizer;

import static android.content.ContentValues.TAG;

public class SerachResultAdpterIntMsgReplie extends RecyclerView.Adapter<SerachResultAdpterIntMsgReplie.ViewHolder> {


    Context context;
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

    private ProgressDialog pDialog;
    SharedPreferences pref;
    SharedPreferences.Editor editor;
    JSONParser jsonParserc = new JSONParser();
    String message,RecId,message1="";
    private String calledFrom;//Added by VN 20-Jan23 to know previous activity for view profile
    public  SerachResultAdpterIntMsgReplie(Context context, ArrayList<String> intsRe_proid, ArrayList<String> intsRe_sex, ArrayList<String> intsRe_name,
                                           ArrayList<String> intsRe_photo, ArrayList<String> intsRe_age, ArrayList<String> intsRe_caste, ArrayList<String> intsRe_location,
                                           ArrayList<String> intsRe_SendSub, ArrayList<String> intsSendDt, ArrayList<String> intsSendMsg, ArrayList<String> intsMessageId,
                                           ArrayList<String> intsResDt, ArrayList<String> intsResMsg,
                                           ArrayList<String> intsRe_pprotect, String calledFrom) {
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
        this.intsSendDt = intsSendDt;
        this.intsSendMsg = intsSendMsg;
        this.intsMessageId = intsMessageId;
        this.intsResDt = intsResDt;
        this.intsResMsg = intsResMsg;
        this.intsRe_pprotect = intsRe_pprotect;//Added By VN 4-jan-23 not to show photo if protected
        this.calledFrom = calledFrom;//Added by VN 20-Jan23 to know previous activity for view profile
    }

    @Override
    public ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        View v = LayoutInflater.from(viewGroup.getContext())
                .inflate(R.layout.intspendingaadpterrep3, viewGroup, false);
        ViewHolder viewHolder = new ViewHolder(v);
        return viewHolder;
    }

    @Override
    public void onBindViewHolder(final ViewHolder viewHolder, @SuppressLint("RecyclerView") final int position) {
        try {
            //Commented as show photo if Message is received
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
                viewHolder.txtuseId.setText(" " +intsRe_proid.get(position));
                viewHolder.layer.setVisibility(View.GONE);
                String Messages = "<b>" + "This Profile has been deleted.  ";
                viewHolder.txtmessatxt.setText(Html.fromHtml(Messages));
            }else
            {
                String sage = "<b>" + "Age : " + "</b> " + intsRe_age.get(position)+"  Year ";
                viewHolder.txtage.setText(Html.fromHtml(sage));
                String sadd = "<b>" + "Location : " + "</b> " + intsRe_location.get(position);
                viewHolder.txtadd.setText(Html.fromHtml(sadd));
                String scastesect = "<b>" + "Sub Sect : " + "</b> " + intsRe_caste.get(position);
                viewHolder.txtcasteSect.setText(Html.fromHtml(scastesect));
                String scastesect1 = "<b>" + "Dates  :  "+ "</b> "+intsSendDt.get(position);
                viewHolder.txtdates.setText(Html.fromHtml(scastesect1));
                String sub = "<b>" + "Subject  :  "+ "</b> "+intsRe_SendSub.get(position);
                viewHolder.txtmessa.setText(Html.fromHtml(sub));
                String Messages = "<b>" + "Messages  :  "+ "</b> "+intsSendMsg.get(position);
                viewHolder.txtmessatxt.setText(Html.fromHtml(Messages));
                String ds = "<b>" + "Click to View Details  ("+intsSendDt.get(position)+ ")</b> ";
                viewHolder.txtviewdetils.setText(Html.fromHtml(ds));
                viewHolder.editreplys.setText(intsResMsg.get(position));

                String currentString =intsResDt.get(position);
                if(currentString != null && !currentString.isEmpty()) {
                    StringTokenizer tokens = new StringTokenizer(currentString, " ");
                    String first = tokens.nextToken();
                    String second = tokens.nextToken();
                    StringTokenizer tokens1 = new StringTokenizer(first, "-");
                    String first1 = tokens1.nextToken();
                    String first2 = tokens1.nextToken();
                    String first3 = tokens1.nextToken();
                    String second1 =first3+"-"+monthShow1(first2)+"-"+first1 ;
                    String ds1 = "<b>" + "" + second1 + "</b> " ;
                    viewHolder.editreplysdate.setText(Html.fromHtml(ds1));
                }else{
                    String ds1 = "<b>" + "" + "" + "</b> ";
                    viewHolder.editreplysdate.setText(Html.fromHtml(ds1));
                }





                viewHolder.linearlayoutss.setVisibility(View.VISIBLE);
                viewHolder.cardView.setVisibility(View.VISIBLE);
                viewHolder.txtviewdetils.setVisibility(View.GONE);
            }

//            viewHolder.txtuseId.setText(intsRe_name.get(position)+"("+intsRe_proid.get(position)+")");



//            viewHolder.txtviewdetils.setOnClickListener(new View.OnClickListener() {
//                @Override
//                public void onClick(View v) {
//                    RecId =intsRe_proid.get(position).toString();
//                    if(RecId != null && !RecId.isEmpty()){
//                        new CreateView().execute();
//                        viewHolder.linearlayoutss.setVisibility(View.VISIBLE);
//                        viewHolder.cardView.setVisibility(View.VISIBLE);
//                        viewHolder.txtviewdetils.setVisibility(View.GONE);
//
//                    }else{
//                    }
//                }
//            });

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
        public TextView txtuseId,txtdates,txtmessa,txtmessatxt,txtviewdetils;
        public TextView txtadd,txtage,txtcasteSect,cardView;
        public LinearLayout linearlayoutss,layer;
        private EditText editreplys,editreplysdate;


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
            txtmessatxt = (TextView) itemView.findViewById(R.id.txtmessatxt);
            cardView =(TextView)itemView.findViewById(R.id.cardView);
            editreplys =(EditText)itemView.findViewById(R.id.editreplys);
            editreplysdate =(EditText)itemView.findViewById(R.id.editreplysdate);
            linearlayoutss  = (LinearLayout) itemView.findViewById(R.id.linearlayoutss);
            layer = (LinearLayout) itemView.findViewById(R.id.layer);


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

    private class CreateView extends AsyncTask<Void, Void, Void> {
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

                String url_01 = Api.App_URL +"recmsgupdate.php";
                List<NameValuePair> params = new ArrayList<NameValuePair>();
                params.add(new BasicNameValuePair("uniqID", uniqID.toString().trim()));
                params.add(new BasicNameValuePair("RecId", RecId.toString().trim()));
                params.add(new BasicNameValuePair("type", type.toString().trim()));
                params.add(new BasicNameValuePair("message", message1.toString().trim()));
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

    private class CreateReply extends AsyncTask<Void, Void, Void> {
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
                String type="reply";

                String url_01 = Api.App_URL +"recmsgupdate.php";
                List<NameValuePair> params = new ArrayList<NameValuePair>();
                params.add(new BasicNameValuePair("uniqID", uniqID.toString().trim()));
                params.add(new BasicNameValuePair("RecId", RecId.toString().trim()));
                params.add(new BasicNameValuePair("type", type.toString().trim()));
                params.add(new BasicNameValuePair("message", message1.toString().trim()));
                JSONObject jsonObj = jsonParserc.makeHttpRequest(url_01, "POST", params);
                Log.d("Create Response", jsonObj.toString());
                if (jsonObj != null) {
                    message ="";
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
    private class CreateReply1 extends AsyncTask<Void, Void, Void> {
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

                String url_01 = Api.App_URL +"recmsgupdate.php";
                List<NameValuePair> params = new ArrayList<NameValuePair>();
                params.add(new BasicNameValuePair("uniqID", uniqID.toString().trim()));
                params.add(new BasicNameValuePair("RecId", RecId.toString().trim()));
                params.add(new BasicNameValuePair("type", type.toString().trim()));
                params.add(new BasicNameValuePair("message", message1.toString().trim()));
                JSONObject jsonObj = jsonParserc.makeHttpRequest(url_01, "POST", params);
                Log.d("Create Response", jsonObj.toString());
                if (jsonObj != null) {
                    message ="";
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
    public String monthShow1(String mont){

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

