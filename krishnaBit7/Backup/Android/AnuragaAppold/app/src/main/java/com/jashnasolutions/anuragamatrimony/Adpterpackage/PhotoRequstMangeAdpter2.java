package com.jashnasolutions.anuragamatrimony.Adpterpackage;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.Intent;
import androidx.recyclerview.widget.RecyclerView;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import com.jashnasolutions.anuragamatrimony.HomePackage.ViewProfile;
import com.jashnasolutions.anuragamatrimony.R;

import java.util.ArrayList;
import java.util.StringTokenizer;

public class PhotoRequstMangeAdpter2 extends RecyclerView.Adapter<PhotoRequstMangeAdpter2.ViewHolder> {


    Context context;
    private ArrayList<String> sR_id= new ArrayList<String>();
    private ArrayList<String> sR_senderID= new ArrayList<String>();
    private ArrayList<String> sR_receiverID= new ArrayList<String>();
    private ArrayList<String> sR_date= new ArrayList<String>();
    private ArrayList<String> sR_update_date= new ArrayList<String>();
    private ArrayList<String> sR_photo_protect= new ArrayList<String>();

    public PhotoRequstMangeAdpter2(Context context, ArrayList<String> sR_id, ArrayList<String> sR_senderID, ArrayList<String> sR_receiverID,
                                   ArrayList<String> sR_date, ArrayList<String> sR_update_date,ArrayList<String> sR_photo_protect) {
        super();
        this.context = context;
        this.sR_id = sR_id;
        this.sR_senderID = sR_senderID;
        this.sR_receiverID = sR_receiverID;
        this.sR_date = sR_date;
        this.sR_update_date = sR_update_date;
        this.sR_photo_protect =sR_photo_protect;
    }

    @Override
    public ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        View v = LayoutInflater.from(viewGroup.getContext())
                .inflate(R.layout.photorequstadpter2, viewGroup, false);
        ViewHolder viewHolder = new ViewHolder(v);
        return viewHolder;
    }

    @Override
    public void onBindViewHolder(ViewHolder viewHolder, @SuppressLint("RecyclerView") final int position) {
        try {

            viewHolder.txtuseId.setText(sR_receiverID.get(position));
            viewHolder.txtpasswords.setText(sR_photo_protect.get(position));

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

            if(sR_update_date.get(position) != null && !sR_update_date.get(position).isEmpty()){
                String currentString = sR_update_date.get(position);
                StringTokenizer tokens = new StringTokenizer(currentString, "-");
                String first = tokens.nextToken();
                String second = tokens.nextToken();
                String thard = tokens.nextToken();
                viewHolder.txtstatus.setText(thard+"-"+second+"-"+first);
            }else{
                viewHolder.txtstatus.setText(sR_update_date.get(position));
            }

            viewHolder.txtuseId.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    try{
                        Intent intView = new Intent(context, ViewProfile.class);
                        intView.putExtra("profileID",sR_receiverID.get(position).toString());
                        intView.putExtra("calledFrom","PRM2");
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
        return sR_id.size();
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {


        public TextView txtuseId,txtdates,txtstatus,txtpasswords;


        public ViewHolder(View itemView) {
            super(itemView);
            txtuseId = (TextView) itemView.findViewById(R.id.txtuseId);
            txtdates = (TextView) itemView.findViewById(R.id.txtdates);
            txtstatus =(TextView)itemView.findViewById(R.id.txtstatus);
            txtpasswords =(TextView)itemView.findViewById(R.id.txtpasswords);



        }

    }

}
