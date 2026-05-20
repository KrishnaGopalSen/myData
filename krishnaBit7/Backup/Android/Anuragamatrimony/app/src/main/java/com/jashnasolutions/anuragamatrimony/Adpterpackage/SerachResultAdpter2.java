package com.jashnasolutions.anuragamatrimony.Adpterpackage;

import static android.content.ContentValues.TAG;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.app.Dialog;
import android.app.ProgressDialog;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.AsyncTask;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import androidx.core.content.ContextCompat;
import androidx.cardview.widget.CardView;
import androidx.recyclerview.widget.RecyclerView;
import android.text.Html;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.inputmethod.InputMethodManager;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;

import com.jashnasolutions.anuragamatrimony.HelperClass.Age;
import com.jashnasolutions.anuragamatrimony.HelperClass.AgeCalculator;
import com.jashnasolutions.anuragamatrimony.HelperClass.Api;
import com.jashnasolutions.anuragamatrimony.HelperClass.HttpHandler;
import com.jashnasolutions.anuragamatrimony.HelperClass.JSONParser;
import com.jashnasolutions.anuragamatrimony.HomePackage.ViewProfile;
import com.jashnasolutions.anuragamatrimony.R;
import com.squareup.picasso.Picasso;

import org.apache.http.NameValuePair;
import org.apache.http.message.BasicNameValuePair;
import org.json.JSONArray;
import org.json.JSONObject;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.StringTokenizer;

public class SerachResultAdpter2 extends RecyclerView.Adapter<SerachResultAdpter2.ViewHolder> {


    Context context;
    private ArrayList<String> sR_userdataID= new ArrayList<String>();
    private ArrayList<String> sR_uniqID= new ArrayList<String>();
    private ArrayList<String> sR_mstatus= new ArrayList<String>();
    private ArrayList<String> sR_age= new ArrayList<String>();
    private ArrayList<String> sR_dob= new ArrayList<String>();
    private ArrayList<String> sR_religion= new ArrayList<String>();
    private ArrayList<String> sR_caste= new ArrayList<String>();
    private ArrayList<String> sR_gotra= new ArrayList<String>();
    private ArrayList<String> sR_star= new ArrayList<String>();
    private ArrayList<String> sR_height= new ArrayList<String>();
    private ArrayList<String> sR_qualification= new ArrayList<String>();
    private ArrayList<String> sR_country= new ArrayList<String>();
    private ArrayList<String> sR_state1= new ArrayList<String>();
    private ArrayList<String> sR_city= new ArrayList<String>();
    private ArrayList<String> sR_lastlogin= new ArrayList<String>();
    private ArrayList<String> sR_photo= new ArrayList<String>();
    private ArrayList<String> sR_photo1= new ArrayList<String>();
    private ArrayList<String> sR_photo2= new ArrayList<String>();
    private ArrayList<String> sR_child= new ArrayList<String>();
    private ArrayList<String> sR_expsta= new ArrayList<String>();
    private ArrayList<String> sR_smssta= new ArrayList<String>();
    private ArrayList<String> sR_vconsta= new ArrayList<String>();
    private ArrayList<String> sR_srtpro= new ArrayList<String>();
    private ArrayList<String> sR_photo_protect= new ArrayList<String>();
    private String uSsex,photoprotect;
    private ArrayList<String> sR_intrested= new ArrayList<String>();
    private ArrayList<String> sR_blocksta= new ArrayList<String>();//Added sR_blocksta By VN 17July23 for showing if profile is BLOCKED
    private ProgressDialog pDialog;
    SharedPreferences pref;
    SharedPreferences.Editor editor;
    JSONParser jsonParserc = new JSONParser();
    String message,RecId,membertypeuser,sendsubject,sendmsga,success,nameuser,uniqIDuser,shots,ageCount;
    private String uSpage;//Added uSpage to return the view profile back to same page no.
    public SerachResultAdpter2(Context context, ArrayList<String> sR_userdataID, ArrayList<String> sR_uniqID, ArrayList<String> sR_mstatus, ArrayList<String> sR_age,
                               ArrayList<String> sR_dob, ArrayList<String> sR_religion, ArrayList<String> sR_caste, ArrayList<String> sR_gotra, ArrayList<String> sR_star,
                               ArrayList<String> sR_height, ArrayList<String> sR_qualification, ArrayList<String> sR_country, ArrayList<String> sR_state1,
                               ArrayList<String> sR_city, ArrayList<String> sR_lastlogin, ArrayList<String> sR_photo, ArrayList<String> sR_photo1, ArrayList<String> sR_photo2,
                               ArrayList<String> sR_child, ArrayList<String> sR_expsta, ArrayList<String> sR_smssta, ArrayList<String> sR_vconsta, ArrayList<String> sR_srtpro,
                               ArrayList<String> sR_photo_protect, String uSsex, ArrayList<String> sR_intrested,
                               ArrayList<String> sR_blocksta, String uSpage) {//Added sR_blocksta By VN 17July23 for showing if profile is BLOCKED
        super();
        this.context = context;
        this.sR_userdataID = sR_userdataID;
        this.sR_uniqID = sR_uniqID;
        this.sR_mstatus = sR_mstatus;
        this.sR_age = sR_age;
        this.sR_dob = sR_dob;
        this.sR_religion = sR_religion;
        this.sR_caste = sR_caste;
        this.sR_gotra = sR_gotra;
        this.sR_star = sR_star;
        this.sR_height = sR_height;
        this.sR_qualification = sR_qualification;
        this.sR_country = sR_country;
        this.sR_state1 = sR_state1;
        this.sR_city = sR_city;
        this.sR_lastlogin = sR_lastlogin;
        this.sR_photo = sR_photo;
        this.sR_photo1 = sR_photo1;
        this.sR_photo2 = sR_photo2;
        this.sR_child = sR_child;
        this.sR_expsta = sR_expsta;
        this.sR_smssta = sR_smssta;
        this.sR_vconsta = sR_vconsta;
        this.sR_srtpro = sR_srtpro;
        this.sR_photo_protect = sR_photo_protect;
        this.uSsex = uSsex;
        this.sR_intrested = sR_intrested;
        this.sR_blocksta = sR_blocksta;//Added sR_blocksta By VN 17July23 for showing if profile is BLOCKED
        this.uSpage=uSpage;//Added uSpage to return the view profile back to same page no.
    }

    @Override
    public ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        View v = LayoutInflater.from(viewGroup.getContext())
                .inflate(R.layout.serachresultadpter1, viewGroup, false);
        ViewHolder viewHolder = new ViewHolder(v);
        return viewHolder;
    }

    @Override
    public void onBindViewHolder(final ViewHolder viewHolder, @SuppressLint("RecyclerView") final int position) {
        try {

           photoprotect= sR_photo_protect.get(position);
//            if(sR_photo_protect.get(position) != null && !sR_photo_protect.get(position).isEmpty()){
                if(photoprotect != null && !photoprotect.isEmpty()){
                    if(uSsex.equals("Male")){
                        viewHolder.imagwes.setImageResource(R.mipmap.boyimagep);
                    }else{
                        viewHolder.imagwes.setImageResource(R.mipmap.girlimagep);
                    }
            }else{
                    if (sR_photo.get(position) != null && !sR_photo.get(position).isEmpty()) {
                        Picasso.with(context).load("https://www.anuragamatrimony.com/" + sR_photo.get(position)).into(viewHolder.imagwes);
                    }else if (sR_photo1.get(position) != null && !sR_photo1.get(position).isEmpty()) {
                        Picasso.with(context).load("https://www.anuragamatrimony.com/" + sR_photo1.get(position)).into(viewHolder.imagwes);
                    } else {
                        if(uSsex.equals("Male")){
                            viewHolder.imagwes.setImageResource(R.mipmap.boyimage);
                        }else{
                            viewHolder.imagwes.setImageResource(R.mipmap.girlimage);
                        }

                    }
            }




            viewHolder.txtuseId.setText(sR_uniqID.get(position));
            //Added sR_blocksta By VN 17July23 for showing if profile is BLOCKED
            if(sR_blocksta.get(position).equals("yes")) {
                viewHolder.txtblock.setVisibility(View.VISIBLE);
                viewHolder.txtblock.setText(" Blocked ");
//                Log.e("adapterBlockProfile: ", sR_uniqID.get(position) + "--" + sR_blocksta.get(position));
            }
            else
                viewHolder.txtblock.setVisibility(View.GONE);
//            Log.e("adapterBlockProfile: ", sR_uniqID.get(position) + "--" + sR_blocksta.get(position));
//                Ends..
            String sMS = "<b>" + "Marital Status : " + "</b> " + sR_mstatus.get(position);
            viewHolder.txtmstates.setText(Html.fromHtml(sMS));
            try{
                    ageCount = sR_dob.get(position);
                    SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
                    Date birthDate = null;
                    birthDate = sdf.parse(ageCount);
                    Age age01 = AgeCalculator.calculateAge(birthDate);
                    String ageTotal = String.valueOf(age01);
                    StringTokenizer tokens = new StringTokenizer(ageTotal, "-");
                    String age = tokens.nextToken();
                    String second = tokens.nextToken();
                    String thered = tokens.nextToken();
                    if (age != null && !age.isEmpty()) {
                        String sage = "<b>" + "Age : " + "</b> " + age+"  Year ";
                        viewHolder.txtage.setText(Html.fromHtml(sage));
                    } else {
                        String sage = "<b>" + "Age : " + "</b> " + sR_age.get(position)+"  Year ";
                        viewHolder.txtage.setText(Html.fromHtml(sage));
                    }
            } catch (ParseException e) {
                e.printStackTrace();
            }catch (ArrayIndexOutOfBoundsException e){
                e.printStackTrace();
            }

            String sheight = "<b>" + "Height : " + "</b> " + sR_height.get(position);
            viewHolder.txthiegt.setText(Html.fromHtml(sheight));
            String scaste = "<b>" + "Subcaste : " + "</b> " + sR_religion.get(position);
            viewHolder.txtcaste.setText(Html.fromHtml(scaste));
            String scastesect = "<b>" + "Subsect : " + "</b> " + sR_caste.get(position);
            viewHolder.txtcasteSect.setText(Html.fromHtml(scastesect));
            String sgotra = "<b>" + "Gotra : " + "</b> " + sR_gotra.get(position);
            viewHolder.txtUstar.setText(Html.fromHtml(sgotra));
            String sstar = "<b>" + "Star : " + "</b> " + sR_star.get(position);
            viewHolder.txtUstar1.setText(Html.fromHtml(sstar));
            String sadd = "<b>" + "Bride/Groom living locations : " + "</b> " + sR_city.get(position)+"/"+sR_state1.get(position)+"/"+sR_country.get(position);
            viewHolder.txtadd.setText(Html.fromHtml(sadd));
            String sourceString = "<b>" + "Education : " + "</b> " + sR_qualification.get(position);
            viewHolder.txteud.setText(Html.fromHtml(sourceString));
            viewHolder.txtlastlogin.setText("Lastlogin : "+sR_lastlogin.get(position));
//            Added by VN to show interested or not
            Log.e("Sr_interested", String.valueOf(sR_intrested));
            if(sR_intrested.get(position).equalsIgnoreCase("Yes")) {
                Log.e("in if Sr_interested", String.valueOf(sR_intrested));
                String txtinterest = "<b>" + "Marked Not Interested "  + "</b> ";
                viewHolder.txtInterestedOrNot.setText(Html.fromHtml(txtinterest));
            }



            if(sR_srtpro.get(position).equals("no")){

            }else {
                viewHolder.linshotlist.setBackgroundColor(ContextCompat.getColor(context, R.color.backgroundcolorwhite));
                viewHolder.imgshot.setImageResource(R.drawable.ic_check_black_26dp);

            }
            if(sR_smssta.get(position).equals("no")){

            }else {
                viewHolder.linearsendmessges.setBackgroundColor(ContextCompat.getColor(context, R.color.backgroundcolorwhite));
                viewHolder.imgsms.setImageResource(R.drawable.ic_mail_black_26dp);

            }

            if(sR_expsta.get(position).equals("no")){

            }else {
                viewHolder.linsintrest.setBackgroundColor(ContextCompat.getColor(context, R.color.backgroundcolorwhite));
                viewHolder.imgaa.setImageResource(R.drawable.ic_favorite_black_26dp);

            }

            viewHolder.linearViewProfile.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    try{
                        Intent intView = new Intent(context, ViewProfile.class);
                        intView.putExtra("profileID",sR_uniqID.get(position).toString());
                        intView.putExtra("calledFrom","SS");//Added by VN 20-Jan23 to know previous activity for view profile
                        intView.putExtra("page",uSpage);//Added uSpage to return the view profile back to same page no.
                        context.startActivity(intView);
                        ((Activity)context).finish();
                    }catch(Exception e){
                        e.printStackTrace();
                    }
                }
            });

            viewHolder.lin_view.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    try{
                        Intent intView = new Intent(context, ViewProfile.class);
                        intView.putExtra("profileID",sR_uniqID.get(position).toString());
                        intView.putExtra("calledFrom","SS");//Added by VN 20-Jan23 to know previous activity for view profile
                        intView.putExtra("page",uSpage);//Added uSpage to return the view profile back to same page no.
                        context.startActivity(intView);
                        ((Activity)context).finish();
                    }catch(Exception e){
                        e.printStackTrace();
                    }
                }
            });

            viewHolder.linearexpreesIntrest.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    try{
//                        viewHolder.linsintrest.setBackgroundColor(ContextCompat.getColor(context, R.color.backgroundcolorwhite));
//                        viewHolder.imgaa.setImageResource(R.drawable.ic_favorite_black_26dp);
//                        Intent intView = new Intent(context, ExpressInterestActivity.class);
//                        intView.putExtra("RecId",sR_uniqID.get(position).toString());
//                        context.startActivity(intView);
                        Intent intView = new Intent(context, ViewProfile.class);
                        intView.putExtra("profileID",sR_uniqID.get(position).toString());
                        intView.putExtra("calledFrom","SS");//Added by VN 20-Jan23 to know previous activity for view profile
                        intView.putExtra("page",uSpage);//Added uSpage to return the view profile back to same page no.
                        context.startActivity(intView);
                        ((Activity)context).finish();
                    }catch(Exception e){
                        e.printStackTrace();
                    }
                }
            });
            viewHolder.linearforwordProfile.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    try{
//                        Intent intView = new Intent(context, ForwardProfiles.class);
//                        intView.putExtra("RecId",sR_uniqID.get(position).toString());
//                        context.startActivity(intView);
                        Intent intView = new Intent(context, ViewProfile.class);
                        intView.putExtra("profileID",sR_uniqID.get(position).toString());
                        intView.putExtra("calledFrom","SS");//Added by VN 20-Jan23 to know previous activity for view profile
                        intView.putExtra("page",uSpage);//Added uSpage to return the view profile back to same page no.
                        context.startActivity(intView);
                        ((Activity)context).finish();
                    }catch(Exception e){
                        e.printStackTrace();
                    }
                }
            });
            viewHolder.linearShortlist.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    try{
                        RecId = sR_uniqID.get(position).toString();
                        if(RecId != null && !RecId.isEmpty()){
//                            viewHolder.linshotlist.setBackgroundColor(ContextCompat.getColor(context, R.color.backgroundcolorwhite));
//                            viewHolder.imgshot.setImageResource(R.drawable.ic_check_black_26dp);
//                            new CreateUpdatDetails().execute();
                            Intent intView = new Intent(context, ViewProfile.class);
                            intView.putExtra("profileID",sR_uniqID.get(position).toString());
                            intView.putExtra("calledFrom","SS");//Added by VN 20-Jan23 to know previous activity for view profile
                            intView.putExtra("page",uSpage);//Added uSpage to return the view profile back to same page no.
                            context.startActivity(intView);
                            ((Activity)context).finish();
                        }else{

                        }

                    }catch(Exception e){
                        e.printStackTrace();
                    }
                }
            });
            viewHolder.linearsendmessges.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    try{
                        RecId = sR_uniqID.get(position).toString();
                        if(RecId != null && !RecId.isEmpty()){
//                            new Profile_ViewUser().execute();
                            Intent intView = new Intent(context, ViewProfile.class);
                            intView.putExtra("profileID",sR_uniqID.get(position).toString());
                            intView.putExtra("calledFrom","SS");//Added by VN 20-Jan23 to know previous activity for view profile
                            intView.putExtra("page",uSpage);//Added uSpage to return the view profile back to same page no.
                            context.startActivity(intView);
                            ((Activity)context).finish();
                        }else{

                        }

                    }catch(Exception e){
                        e.printStackTrace();
                    }
                }
            });

            viewHolder.imagwes.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    try{
                        photoprotect= sR_photo_protect.get(position);

                        if(photoprotect != null && !photoprotect.isEmpty()){
                            if(uSsex.equals("Male")){
                                final Dialog dialog = new Dialog(context, R.style.theme_dialog);
                                dialog.requestWindowFeature(Window.FEATURE_NO_TITLE);
                                dialog.setCancelable(false);
                                dialog.setContentView(R.layout.dialogboxviewphoto1);
                                ImageView crdSubmit = (ImageView) dialog.findViewById(R.id.declineButton);
                                ImageView imge1 = (ImageView) dialog.findViewById(R.id.imge1);
                                imge1.setVisibility(imge1.VISIBLE);
                                imge1.setImageResource(R.mipmap.boyimagep);

                                crdSubmit.setOnClickListener(new View.OnClickListener() {
                                    @Override
                                    public void onClick(View view) {
                                        dialog.dismiss();
                                    }
                                });
                                Window window = dialog.getWindow();
                                window.setLayout(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT);
                                dialog.show();

                            }else{
                                final Dialog dialog = new Dialog(context, R.style.theme_dialog);
                                dialog.requestWindowFeature(Window.FEATURE_NO_TITLE);
                                dialog.setCancelable(false);
                                dialog.setContentView(R.layout.dialogboxviewphoto1);
                                ImageView crdSubmit = (ImageView) dialog.findViewById(R.id.declineButton);
                                ImageView imge1 = (ImageView) dialog.findViewById(R.id.imge1);
                                imge1.setVisibility(imge1.VISIBLE);
                                imge1.setImageResource(R.mipmap.girlimagep);

                                crdSubmit.setOnClickListener(new View.OnClickListener() {
                                    @Override
                                    public void onClick(View view) {
                                        dialog.dismiss();
                                    }
                                });
                                Window window = dialog.getWindow();
                                window.setLayout(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT);
                                dialog.show();
                            }
                        }else{
                            if (sR_photo.get(position) != null && !sR_photo.get(position).isEmpty()) {
                                final Dialog dialog = new Dialog(context, R.style.theme_dialog);
                                dialog.requestWindowFeature(Window.FEATURE_NO_TITLE);
                                dialog.setCancelable(false);
                                dialog.setContentView(R.layout.dialogboxviewphoto);
                                ImageView crdSubmit = (ImageView) dialog.findViewById(R.id.declineButton);
                                ImageView imge1 = (ImageView) dialog.findViewById(R.id.imge1);
                                ImageView imge2 = (ImageView) dialog.findViewById(R.id.imge2);
                                ImageView imge3 = (ImageView) dialog.findViewById(R.id.imge3);
                                imge1.setVisibility(imge1.GONE);
                                imge2.setVisibility(imge2.GONE);
                                imge3.setVisibility(imge3.GONE);
                                if (sR_photo.get(position) != null && !sR_photo.get(position).isEmpty()) {
                                    imge1.setVisibility(imge1.VISIBLE);
                                    Picasso.with(context).load("https://www.anuragamatrimony.com/" + sR_photo.get(position)).into(imge1);
                                } else {
                                    imge1.setVisibility(imge1.GONE);
                                }
                                if (sR_photo1.get(position) != null && !sR_photo1.get(position).isEmpty()) {
                                    imge2.setVisibility(imge2.VISIBLE);
                                    Picasso.with(context).load("https://www.anuragamatrimony.com/" + sR_photo1.get(position)).into(imge2);
                                } else {
                                    imge2.setVisibility(imge2.GONE);
                                }
                                if (sR_photo2.get(position) != null && !sR_photo2.get(position).isEmpty()) {
                                    imge3.setVisibility(imge3.VISIBLE);
                                    Picasso.with(context).load("https://www.anuragamatrimony.com/" + sR_photo2.get(position)).into(imge3);
                                } else {
                                    imge3.setVisibility(imge3.GONE);
                                }
                                crdSubmit.setOnClickListener(new View.OnClickListener() {
                                    @Override
                                    public void onClick(View view) {
                                        dialog.dismiss();
                                    }
                                });
                                Window window = dialog.getWindow();
                                window.setLayout(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT);
                                dialog.show();
                            } else {

                            }
                        }



                    }catch(Exception e){
                        e.printStackTrace();
                    }
                }
            });
            viewHolder.txtViewProfile.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View view) {
                    try{
                        Intent intView = new Intent(context, ViewProfile.class);
                        intView.putExtra("profileID",sR_uniqID.get(position).toString());
                        intView.putExtra("calledFrom","SS");//Added by VN 20-Jan23 to know previous activity for view profile
                        intView.putExtra("page",uSpage);//Added uSpage to return the view profile back to same page no.
                        context.startActivity(intView);
                    }catch(Exception e){
                        e.printStackTrace();
                    }

                }
            });





        } catch (Exception e) {
            e.printStackTrace();
        }

    }

    @Override
    public int getItemCount() {
        return sR_userdataID.size();
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {

        public ImageView imagwes,imgshot,imgaa,imgsms;
        public TextView txtuseId, txtmstates, txtcaste,txtUstar,txthiegt,txtblock;//Added txtblock By VN 17July23 for showing if profile is BLOCKED
        public TextView txtadd,txteud,txtage,txtcasteSect,txtUstar1,txtlastlogin;
        public LinearLayout linearViewProfile,linearexpreesIntrest,linearforwordProfile,linearShortlist,linearsendmessges;
        public LinearLayout linshotlist,linsintrest,lin_view;
        public TextView txtViewProfile,txtInterestedOrNot;


        public ViewHolder(View itemView) {
            super(itemView);
            imagwes = (ImageView) itemView.findViewById(R.id.imagwes);
            imgshot = (ImageView) itemView.findViewById(R.id.imgshot);
            imgaa = (ImageView) itemView.findViewById(R.id.imgaa);
            imgsms = (ImageView) itemView.findViewById(R.id.imgsms);
            txtuseId = (TextView) itemView.findViewById(R.id.txtuseId);
            txtmstates = (TextView) itemView.findViewById(R.id.txtmstates);
            txtcaste = (TextView) itemView.findViewById(R.id.txtcaste);
            txtUstar = (TextView) itemView.findViewById(R.id.txtUstar);
            txtadd = (TextView) itemView.findViewById(R.id.txtadd);
            txteud = (TextView) itemView.findViewById(R.id.txteud);
            txtage = (TextView) itemView.findViewById(R.id.txtage);
            txtcasteSect  = (TextView) itemView.findViewById(R.id.txtcasteSect);
            txtUstar1 = (TextView) itemView.findViewById(R.id.txtUstar1);
            txtlastlogin = (TextView) itemView.findViewById(R.id.txtlastlogin);
            txthiegt  = (TextView) itemView.findViewById(R.id.txthiegt);
            linearViewProfile =(LinearLayout)itemView.findViewById(R.id.linearViewProfile);
            linearexpreesIntrest =(LinearLayout)itemView.findViewById(R.id.linearexpreesIntrest);
            linearforwordProfile =(LinearLayout)itemView.findViewById(R.id.linearforwordProfile);
            linearShortlist =(LinearLayout)itemView.findViewById(R.id.linearShortlist);
            linearsendmessges =(LinearLayout)itemView.findViewById(R.id.linearsendmessges);
            linshotlist  =(LinearLayout)itemView.findViewById(R.id.linshotlist);
            linsintrest  =(LinearLayout)itemView.findViewById(R.id.linsintrest);
            lin_view =(LinearLayout)itemView.findViewById(R.id.lin_view);
//            changes reverted by VN remove view  profile and interested text
//            txtViewProfile = (TextView) itemView.findViewById(R.id.txtViewProfile);
            txtInterestedOrNot = (TextView) itemView.findViewById(R.id.txtInterestedOrNot);
            txtblock = (TextView) itemView.findViewById(R.id.txtblock);//Added txtblock By VN 17July23 for showing if profile is BLOCKED

        }

    }
    private class CreateUpdatDetails extends AsyncTask<Void, Void, Void> {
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
                String ptype="shortlisted";

                String url_01 = Api.App_URL +"likeignoreprofile.php";
                List<NameValuePair> params = new ArrayList<NameValuePair>();
                params.add(new BasicNameValuePair("uniqID", uniqID.toString().trim()));
                params.add(new BasicNameValuePair("RecId", RecId.toString().trim()));
                params.add(new BasicNameValuePair("ptype", ptype.toString().trim()));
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
    private class Profile_ViewUser extends AsyncTask<Void, Void, Void> {
        @Override
        protected void onPreExecute() {
            super.onPreExecute();
            showProgressDialog();
        }
        @Override
        protected Void doInBackground(Void... voids) {
            try{
                SharedPreferences pref = context.getSharedPreferences("LoginDetails", Context.MODE_PRIVATE);
                SharedPreferences.Editor editor = pref.edit();
                String uniqIDuserd = pref.getString("uniq_ID", null);
                HttpHandler sh = new HttpHandler();
                String url_01 ="https://www.anuragamatrimony.com/json/pages/profile.php?uniqID="+uniqIDuserd;
                String  jsonStr = sh.makeServiceCall(url_01);
                Log.d("Create Response", jsonStr.toString());
                JSONObject jsonObj = new JSONObject(jsonStr);
                if (jsonObj != null) {
                    JSONArray view_Profile = jsonObj.getJSONArray("Details");
                    for (int i = 0; i < view_Profile.length(); i++) {
                        JSONObject data = view_Profile.getJSONObject(i);

                        if (data.has("uniqID")) {
                            if (!data.isNull("uniqID")) {
                                uniqIDuser = data.getString("uniqID");
                            }else{
                                uniqIDuser="";
                            }
                        }else{
                            uniqIDuser="";
                        }
                        if (data.has("name")) {
                            if (!data.isNull("name")) {
                                nameuser = data.getString("name");
                            }else{
                                nameuser="";
                            }
                        }else{
                            nameuser="";
                        }

                        if (data.has("membertype")) {
                            if (!data.isNull("membertype")) {
                                membertypeuser = data.getString("membertype");
                            }else{
                                membertypeuser="";
                            }
                        }else{
                            membertypeuser="";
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
            if (pDialog != null && pDialog.isShowing()) {
                pDialog.dismiss();
            }
            try{
                if(membertypeuser != null && !membertypeuser.isEmpty()) {
                    if (membertypeuser.equals("free") || membertypeuser.equals("Free")) {
                        final BottomSheetDialog dialog = new BottomSheetDialog(context);
                        dialog.setContentView(R.layout.bottomdialogbox);
                        dialog.setCancelable(true);
                        TextView txt_messges = (TextView) dialog.findViewById(R.id.txt_messges);
                        txt_messges.setText("To Send Message please get your membership.");
                        CardView crdSubmit = (CardView) dialog.findViewById(R.id.declineButton);
                        crdSubmit.setOnClickListener(new View.OnClickListener() {
                            @Override
                            public void onClick(View view) {
                                dialog.dismiss();
                            }
                        });
                        dialog.show();
                    } else {
                        final Dialog dialog = new Dialog(context, R.style.theme_dialog);
                        dialog.requestWindowFeature(Window.FEATURE_NO_TITLE);
                        dialog.setCancelable(false);
                        dialog.setContentView(R.layout.dialogboxsendmessges);
                        EditText txtnameview = (EditText) dialog.findViewById(R.id.txtnameview);
                        EditText txtusernameview = (EditText) dialog.findViewById(R.id.txtusernameview);
                        final EditText txtsubject = (EditText) dialog.findViewById(R.id.txtsubject);
                        final EditText txtMessage = (EditText) dialog.findViewById(R.id.txtMessage);
                        TextView txtsendbtn =(TextView)dialog.findViewById(R.id.txtsendbtn);
                        TextView txtbtncancle =(TextView)dialog.findViewById(R.id.txtbtncancle);
                        ImageView crdSubmit = (ImageView) dialog.findViewById(R.id.declineButton);
                        txtnameview.setText(RecId);
                        txtusernameview.setText(uniqIDuser);
                        txtsendbtn.setOnClickListener(new View.OnClickListener() {
                            @Override
                            public void onClick(View view) {
                                sendsubject = txtsubject.getText().toString().trim();
                                sendmsga = txtMessage.getText().toString().trim();
                                if(sendsubject != null && !sendsubject.isEmpty()){
                                    if(sendmsga != null && !sendmsga.isEmpty()){
                                        new CreateViewSends().execute();
                                        dialog.dismiss();
                                    }else{
                                        final BottomSheetDialog dialog3 = new BottomSheetDialog(context);
                                        dialog3.setContentView(R.layout.bottomdialogbox);
                                        dialog3.setCancelable(true);
                                        TextView txt_messges = (TextView) dialog3.findViewById(R.id.txt_messges);
                                        txt_messges.setText("Please enter your message in the message field.");
                                        CardView crdSubmit = (CardView) dialog3.findViewById(R.id.declineButton);
                                        crdSubmit.setOnClickListener(new View.OnClickListener() {
                                            @Override
                                            public void onClick(View view) {
                                                dialog3.dismiss();
                                                txtMessage.requestFocus();
                                                InputMethodManager imm = (InputMethodManager) context.getSystemService(Context.INPUT_METHOD_SERVICE);
                                                imm.showSoftInput(txtMessage, InputMethodManager.SHOW_IMPLICIT);
                                            }
                                        });
                                        dialog3.show();
                                    }
                                }else{
                                    final BottomSheetDialog dialog2 = new BottomSheetDialog(context);
                                    dialog2.setContentView(R.layout.bottomdialogbox);
                                    dialog2.setCancelable(true);
                                    TextView txt_messges = (TextView) dialog2.findViewById(R.id.txt_messges);
                                    txt_messges.setText("Enter the subject of your message in the Subject field.");
                                    CardView crdSubmit = (CardView) dialog2.findViewById(R.id.declineButton);
                                    crdSubmit.setOnClickListener(new View.OnClickListener() {
                                        @Override
                                        public void onClick(View view) {
                                            dialog2.dismiss();
                                            txtsubject.requestFocus();
                                            InputMethodManager imm = (InputMethodManager)context.getSystemService(Context.INPUT_METHOD_SERVICE);
                                            imm.showSoftInput(txtsubject, InputMethodManager.SHOW_IMPLICIT);
                                        }
                                    });
                                    dialog2.show();
                                }
                            }
                        });
                        crdSubmit.setOnClickListener(new View.OnClickListener() {
                            @Override
                            public void onClick(View view) {
                                dialog.dismiss();
                            }
                        });
                        txtbtncancle.setOnClickListener(new View.OnClickListener() {
                            @Override
                            public void onClick(View view) {
                                dialog.dismiss();
                            }
                        });
                        Window window = dialog.getWindow();
                        window.setLayout(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT);
                        dialog.show();
                    }
                }else{
                    final BottomSheetDialog dialog = new BottomSheetDialog(context);
                    dialog.setContentView(R.layout.bottomdialogbox);
                    dialog.setCancelable(true);
                    TextView txt_messges = (TextView) dialog.findViewById(R.id.txt_messges);
                    txt_messges.setText("To Send Message please get your membership.");
                    CardView crdSubmit = (CardView) dialog.findViewById(R.id.declineButton);
                    crdSubmit.setOnClickListener(new View.OnClickListener() {
                        @Override
                        public void onClick(View view) {
                            dialog.dismiss();
                        }
                    });
                    dialog.show();
                }
            }catch (Exception e){
                e.printStackTrace();
            }

        }
    }

    private class CreateViewSends extends AsyncTask<Void, Void, Void> {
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
                String UseruniqID = pref.getString("uniq_ID", null);
                String url_01 = Api.App_URL +"sendmassege.php";
                List<NameValuePair> params = new ArrayList<NameValuePair>();
                params.add(new BasicNameValuePair("uniqID", UseruniqID.toString().trim()));
                params.add(new BasicNameValuePair("pid", RecId.toString().trim()));
                params.add(new BasicNameValuePair("sub", sendsubject.toString().trim()));
                params.add(new BasicNameValuePair("message", sendmsga.toString().trim()));
                JSONObject json = jsonParserc.makeHttpRequest( url_01,"POST", params);
                Log.d("Create Response", json.toString());
                if (json != null) {
                    if (json.has("success")) {
                        if (!json.isNull("success")) {
                            success = json.getString("success");
                        }else{
                            success="";
                        }
                    }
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
            if(success != null && !success.isEmpty()) {
                final BottomSheetDialog dialog = new BottomSheetDialog(context);
                dialog.setContentView(R.layout.bottomdialogbox);
                dialog.setCancelable(true);
                TextView txt_messges = (TextView) dialog.findViewById(R.id.txt_messges);
                txt_messges.setText(success);
                CardView crdSubmit =(CardView)dialog.findViewById(R.id.declineButton);
                crdSubmit.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public void onClick(View view) {
                        dialog.dismiss();
                    }
                });
                dialog.show();

            }else {
                final BottomSheetDialog dialog = new BottomSheetDialog(context);
                dialog.setContentView(R.layout.bottomdialogbox);
                dialog.setCancelable(true);
                TextView txt_messges = (TextView) dialog.findViewById(R.id.txt_messges);
                txt_messges.setText(success);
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


}
