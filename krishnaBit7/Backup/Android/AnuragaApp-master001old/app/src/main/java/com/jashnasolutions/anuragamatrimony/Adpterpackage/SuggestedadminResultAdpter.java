package com.jashnasolutions.anuragamatrimony.Adpterpackage;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import androidx.recyclerview.widget.RecyclerView;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import com.jashnasolutions.anuragamatrimony.HomePackage.ViewProfile;
import com.jashnasolutions.anuragamatrimony.R;
import com.squareup.picasso.Picasso;

import java.util.ArrayList;

public class SuggestedadminResultAdpter extends RecyclerView.Adapter<SuggestedadminResultAdpter.ViewHolder> {


    Context context;
    private ArrayList<String> suAdminuserdataID = new ArrayList<String>();
    private ArrayList<String> suAdminuniqID = new ArrayList<String>();
    private ArrayList<String> suAdminmstatus = new ArrayList<String>();
    private ArrayList<String> suAdminage = new ArrayList<String>();
    private ArrayList<String> suAdminreligion = new ArrayList<String>();
    private ArrayList<String> suAdmincaste = new ArrayList<String>();
    private ArrayList<String> suAdminphoto = new ArrayList<String>();
    private ArrayList<String> suAdminphoto1 = new ArrayList<String>();
    String sex;

    public SuggestedadminResultAdpter(Context context, ArrayList<String> suAdminuserdataID, ArrayList<String> suAdminuniqID, ArrayList<String> suAdminmstatus,
                                      ArrayList<String> suAdminage, ArrayList<String> suAdminreligion, ArrayList<String> suAdmincaste, ArrayList<String> suAdminphoto,
                                      ArrayList<String> suAdminphoto1,String sex) {
        super();
        this.context = context;
        this.suAdminuserdataID = suAdminuserdataID;
        this.suAdminuniqID = suAdminuniqID;
        this.suAdminmstatus = suAdminmstatus;
        this.suAdminage = suAdminage;
        this.suAdminreligion = suAdminreligion;
        this.suAdmincaste = suAdmincaste;
        this.suAdminphoto = suAdminphoto;
        this.suAdminphoto1 = suAdminphoto1;
        this.sex =sex;
    }

    @Override
    public ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        View v = LayoutInflater.from(viewGroup.getContext())
                .inflate(R.layout.suggestprofileadpter, viewGroup, false);
        ViewHolder viewHolder = new ViewHolder(v);
        return viewHolder;
    }

    @Override
    public void onBindViewHolder(ViewHolder viewHolder, @SuppressLint("RecyclerView") final int position) {
        try {
            if (suAdminphoto.get(position) != null && !suAdminphoto.get(position).isEmpty()) {
                Picasso.with(context).load("https://www.anuragamatrimony.com/" + suAdminphoto.get(position)).into(viewHolder.imagwes);
            }else if (suAdminphoto1.get(position) != null && !suAdminphoto1.get(position).isEmpty()) {
                Picasso.with(context).load("https://www.anuragamatrimony.com/" + suAdminphoto1.get(position)).into(viewHolder.imagwes);
            } else {
                if(sex.equals("Male")){
                    viewHolder.imagwes.setImageResource(R.mipmap.girlimage);
                }else{
                    viewHolder.imagwes.setImageResource(R.mipmap.boyimage);
                }
            }

            viewHolder.txtuseId.setText(suAdminuniqID.get(position));
            viewHolder.txtage.setText(suAdminage.get(position)+" Year/"+suAdminmstatus.get(position));
            viewHolder.txtmstates.setText(suAdminreligion.get(position));

            viewHolder.linearViewProfile.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    try{
                        Intent intView = new Intent(context, ViewProfile.class);
                        intView.putExtra("profileID",suAdminuniqID.get(position).toString());
                        intView.putExtra("calledFrom","ASP");//Added by VN 20-Jan23 to know previous activity for view profile
                        context.startActivity(intView);
                        ((Activity)context).finish();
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
        return suAdminuniqID.size();
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {

        public ImageView imagwes;
        public TextView txtuseId, txtmstates;
        public TextView txtadd,txtage,linearViewProfile;


        public ViewHolder(View itemView) {
            super(itemView);
            imagwes = (ImageView) itemView.findViewById(R.id.imagwes);
            txtuseId = (TextView) itemView.findViewById(R.id.txtuseId);
            txtmstates = (TextView) itemView.findViewById(R.id.txtmstates);
            txtage = (TextView) itemView.findViewById(R.id.txtage);
            linearViewProfile = (TextView) itemView.findViewById(R.id.linearViewProfile);





        }

    }

}

