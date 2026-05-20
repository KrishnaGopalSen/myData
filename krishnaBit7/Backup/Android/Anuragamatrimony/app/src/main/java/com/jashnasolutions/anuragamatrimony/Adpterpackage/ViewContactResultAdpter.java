package com.jashnasolutions.anuragamatrimony.Adpterpackage;

import android.Manifest;
import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.net.Uri;
import androidx.core.app.ActivityCompat;
import androidx.recyclerview.widget.RecyclerView;
import android.text.Html;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import com.jashnasolutions.anuragamatrimony.HomePackage.ViewProfile;
import com.jashnasolutions.anuragamatrimony.R;
import com.squareup.picasso.Picasso;

import java.util.ArrayList;
import java.util.List;

public class ViewContactResultAdpter extends RecyclerView.Adapter<ViewContactResultAdpter.ViewHolder> {


    Context context;
    private ArrayList<String> v_proid = new ArrayList<String>();
    private ArrayList<String> v_sex = new ArrayList<String>();
    private ArrayList<String> v_name = new ArrayList<String>();
    private ArrayList<String> v_age = new ArrayList<String>();
    private ArrayList<String> v_caste = new ArrayList<String>();
    private ArrayList<String> v_location = new ArrayList<String>();
    private ArrayList<String> v_photo = new ArrayList<String>();
    private ArrayList<String> v_photo1 = new ArrayList<String>();
    private ArrayList<String> v_address = new ArrayList<String>();
    private ArrayList<String> v_phone = new ArrayList<String>();
    private ArrayList<String> v_Cdate1 = new ArrayList<String>();
    private ArrayList<String> v_fname = new ArrayList<String>();
    private ArrayList<String> v_mname = new ArrayList<String>();
    private ArrayList<String> v_mobile = new ArrayList<String>();
    private ArrayList<String> v_emailID = new ArrayList<String>();
    private ArrayList<String> v_contactID = new ArrayList<String>();
    private String uSsex;

    public ViewContactResultAdpter(Context context, ArrayList<String> v_proid, ArrayList<String> v_sex, ArrayList<String> v_name, ArrayList<String> v_age,
                                   ArrayList<String> v_caste, ArrayList<String> v_location, ArrayList<String> v_photo, ArrayList<String> v_photo1, ArrayList<String> v_address,
                                   ArrayList<String> v_phone, ArrayList<String> v_Cdate1, ArrayList<String> v_fname, ArrayList<String> v_mname, ArrayList<String> v_mobile,
                                   ArrayList<String> v_emailID, ArrayList<String> v_contactID, String uSsex) {
        super();
        this.context = context;
        this.v_proid = v_proid;
        this.v_sex = v_sex;
        this.v_name = v_name;
        this.v_age = v_age;
        this.v_caste = v_caste;
        this.v_location = v_location;
        this.v_photo = v_photo;
        this.v_photo1 = v_photo1;
        this.v_address = v_address;
        this.v_phone = v_phone;
        this.v_Cdate1 = v_Cdate1;
        this.v_fname = v_fname;
        this.v_mname = v_mname;
        this.v_mobile = v_mobile;
        this.v_emailID = v_emailID;
        this.v_contactID = v_contactID;
        this.uSsex = uSsex;
    }

    @Override
    public ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        View v = LayoutInflater.from(viewGroup.getContext())
                .inflate(R.layout.viewcontatadpter12, viewGroup, false);
        ViewHolder viewHolder = new ViewHolder(v);
        return viewHolder;
    }

    @Override
    public void onBindViewHolder(ViewHolder viewHolder, @SuppressLint("RecyclerView") final int position) {
        try {
            if (v_photo.get(position) != null && !v_photo.get(position).isEmpty()) {
                Picasso.with(context).load("https://www.anuragamatrimony.com/" + v_photo.get(position)).into(viewHolder.imagwes);
            } else if (v_photo1.get(position) != null && !v_photo1.get(position).isEmpty()) {
                Picasso.with(context).load("https://www.anuragamatrimony.com/" + v_photo1.get(position)).into(viewHolder.imagwes);
            } else {
                if (uSsex.equals("Male")) {
                    viewHolder.imagwes.setImageResource(R.mipmap.girlimage);
                } else {
                    viewHolder.imagwes.setImageResource(R.mipmap.boyimage);
                }

            }

            if(v_age.get(position) == null || v_age.get(position) == ""){
                Log.d("========", v_age.get(position).toString());
                Log.d("========", v_name.get(position).toString());
                Log.d("========", v_proid.get(position).toString());
                viewHolder.txtmessges.setVisibility(View.GONE);
                viewHolder.txtcall.setVisibility(View.GONE);
                viewHolder.txtemail.setVisibility(View.GONE);
                viewHolder.linearViewProfile.setVisibility(View.GONE);
                viewHolder.txtage.setVisibility(View.GONE);
                viewHolder.txtmstates.setVisibility(View.GONE);

               viewHolder.txtuseId.setText("  " + v_name.get(position) + " (" + v_proid.get(position) + ")");
                String fat = "<b>" + "This Profile has been deleted" + "</b> " ;
                viewHolder.txtfathername.setText(Html.fromHtml(fat));
//                String dates = "<b>" + "Contact Viewed On  (" + v_Cdate1.get(position) + ")" + "</b> ";
//                viewHolder.txtdates.setText(Html.fromHtml(dates));

            }else{

                viewHolder.txtuseId.setText("  " + v_name.get(position) + " (" + v_proid.get(position) + ")");
//            viewHolder.txtuseId.setText(v_proid.get(position));
                String sMS = "<b>" + "Subsect &nbsp;&nbsp;&nbsp;  :&nbsp; " + "</b> " + v_caste.get(position);
                viewHolder.txtmstates.setText(Html.fromHtml(sMS));
                String sage = "<b>" + "Age &nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;:&nbsp; " + "</b> " + v_age.get(position) + "  Year ";
                viewHolder.txtage.setText(Html.fromHtml(sage));
                String sadd = "<b>" + "Locations &nbsp;:&nbsp; " + "</b> " + v_location.get(position);
                viewHolder.txtadd.setText(Html.fromHtml(sadd));

                String emilsa = "<b>" + "Email &nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;:&nbsp; " + "</b><font color=#fe3e01><u>" + v_emailID.get(position) + "</font></u>";
                viewHolder.txtemail.setText(Html.fromHtml(emilsa));

//            String mat = "Your membership will continue as <b><font color=#E20101> Free Member </font></b> after the valid date if not renewed. " ;
//            viewHolder.txtemail.setText(Html.fromHtml(mat));


                String fat = "<b>" + "Father's Name &nbsp;&nbsp;:&nbsp; " + "</b> " + v_fname.get(position);
                viewHolder.txtfathername.setText(Html.fromHtml(fat));
                String mat = "<b>" + "Mother's Name &nbsp;:&nbsp; " + "</b> " + v_mname.get(position);
                viewHolder.txtmathername.setText(Html.fromHtml(mat));
                String pho = "<b>" + "Phone No&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp; &nbsp;&nbsp; :&nbsp; " + "</b> " + v_phone.get(position);
                viewHolder.txtphoneno.setText(Html.fromHtml(pho));
                String mobilesa = "<b>" + "Mobile No &nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;  :&nbsp; " + "</b> " + v_mobile.get(position);
                viewHolder.txtmobiles.setText(Html.fromHtml(mobilesa));
                String addd = "<b>" + "Address &nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;  :&nbsp;" + "</b> " + v_address.get(position) + "   " + v_location.get(position);
                viewHolder.txtaddressa.setText(Html.fromHtml(addd));
                String dates = "<b>" + "Contact Viewed On  (" + v_Cdate1.get(position) + ")" + "</b> ";
                viewHolder.txtdates.setText(Html.fromHtml(dates));
            }


            viewHolder.linearViewProfile.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    try {
                        Intent intView = new Intent(context, ViewProfile.class);
                        intView.putExtra("profileID", v_proid.get(position).toString());
                        intView.putExtra("calledFrom","VCR");
                        context.startActivity(intView);

                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                }
            });

            viewHolder.txtemail.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    try {
                        String ems = v_emailID.get(position);
                        String isd = v_proid.get(position);
                        Intent i = new Intent(Intent.ACTION_SEND);
                        i.setType("message/rfc822");
                        i.putExtra(Intent.EXTRA_EMAIL, new String[]{ems});
                        i.putExtra(Intent.EXTRA_SUBJECT, "Anuraga Matrimony");
                        i.putExtra(Intent.EXTRA_TEXT, "Hello..");
                        try {
                            final PackageManager pm = context.getPackageManager();
                            final List<ResolveInfo> matches = pm.queryIntentActivities(i, 0);
                            ResolveInfo best = null;
                            for (final ResolveInfo info : matches)
                                if (info.activityInfo.packageName.endsWith(".gm") || info.activityInfo.name.toLowerCase().contains("gmail"))
                                    best = info;
                            if (best != null)
                                i.setClassName(best.activityInfo.packageName, best.activityInfo.name);
                            context.startActivity(Intent.createChooser(i, "Send mail..."));
                        } catch (android.content.ActivityNotFoundException ex) {
                            Toast.makeText(context, "There are no email clients installed.", Toast.LENGTH_SHORT).show();
                        }

                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                }
            });

            viewHolder.txtmessges.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    try {
                        String smsNumber = v_mobile.get(position);
                        String isd = v_proid.get(position);
                        String smsText = "Anuraga Matrimony";
                        Uri uri = Uri.parse("smsto:" + smsNumber);
                        Intent intent = new Intent(Intent.ACTION_SENDTO, uri);
                        intent.putExtra("sms_body", smsText);
                        context.startActivity(intent);

                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                }
            });
            viewHolder.txtcall.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    try {
                        String smsNumber = v_mobile.get(position);
                        String isd = v_proid.get(position);
                        Intent callIntent = new Intent(Intent.ACTION_CALL);
                        callIntent.setData(Uri.parse("tel:"+smsNumber));
                        if (ActivityCompat.checkSelfPermission(context, Manifest.permission.CALL_PHONE) != PackageManager.PERMISSION_GRANTED) {
                            ActivityCompat.requestPermissions((Activity) context,
                                    new String[]{Manifest.permission.CALL_PHONE},   //request specific permission from user
                                    10);
                            return;
                        }else {
                            try{
                                context.startActivity(callIntent);
                            }
                            catch (android.content.ActivityNotFoundException ex){
                                Toast.makeText(context,"yourActivity is not founded",Toast.LENGTH_SHORT).show();
                            }
                        }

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
        return v_proid.size();
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {

        public ImageView imagwes;
        public TextView txtuseId, txtmstates,txtemail,txtfathername,txtmessges;
        public TextView txtadd,txtage,linearViewProfile,txtmathername,txtcall;
        public TextView txtphoneno,txtmobiles,txtaddressa,txtdates;


        public ViewHolder(View itemView) {
            super(itemView);
            imagwes = (ImageView) itemView.findViewById(R.id.imagwes);
            txtuseId = (TextView) itemView.findViewById(R.id.txtuseId);
            txtmstates = (TextView) itemView.findViewById(R.id.txtmstates);
            txtage = (TextView) itemView.findViewById(R.id.txtage);
            txtadd = (TextView) itemView.findViewById(R.id.txtadd);
            txtemail = (TextView) itemView.findViewById(R.id.txtemail);
            txtfathername = (TextView) itemView.findViewById(R.id.txtfathername);
            txtmathername = (TextView) itemView.findViewById(R.id.txtmathername);
            txtphoneno = (TextView) itemView.findViewById(R.id.txtphoneno);
            txtmobiles = (TextView) itemView.findViewById(R.id.txtmobiles);
            txtaddressa = (TextView) itemView.findViewById(R.id.txtaddressa);
            txtdates = (TextView) itemView.findViewById(R.id.txtdates);
            txtmessges = (TextView) itemView.findViewById(R.id.txtmessges);
            txtcall = (TextView) itemView.findViewById(R.id.txtcall);
            linearViewProfile = (TextView) itemView.findViewById(R.id.linearViewProfile);





        }

    }

}

