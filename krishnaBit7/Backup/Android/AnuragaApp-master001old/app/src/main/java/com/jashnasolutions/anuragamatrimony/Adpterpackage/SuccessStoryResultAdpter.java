package com.jashnasolutions.anuragamatrimony.Adpterpackage;

import android.content.Context;

import androidx.recyclerview.widget.RecyclerView;
import android.text.Html;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;

import com.jashnasolutions.anuragamatrimony.R;
import com.squareup.picasso.Picasso;

import java.util.ArrayList;

public class SuccessStoryResultAdpter extends RecyclerView.Adapter<SuccessStoryResultAdpter.ViewHolder> {


    Context context;
    private ArrayList<String> s_id = new ArrayList<String>();
    private ArrayList<String> s_brideid = new ArrayList<String>();
    private ArrayList<String> s_groomid = new ArrayList<String>();
    private ArrayList<String> s_bridepicture = new ArrayList<String>();
    private ArrayList<String> s_groompicture = new ArrayList<String>();
    private ArrayList<String> s_message = new ArrayList<String>();
    private ArrayList<String> s_timestamp = new ArrayList<String>();
    private ArrayList<String> s_status = new ArrayList<String>();
    private ArrayList<String> s_commanpicture = new ArrayList<String>();

    public SuccessStoryResultAdpter(Context context, ArrayList<String> s_id, ArrayList<String> s_brideid, ArrayList<String> s_groomid,
                                    ArrayList<String> s_bridepicture, ArrayList<String> s_groompicture, ArrayList<String> s_message,
                                    ArrayList<String> s_timestamp, ArrayList<String> s_status, ArrayList<String> s_commanpicture) {

        this.context = context;
        this.s_id = s_id;
        this.s_brideid = s_brideid;
        this.s_groomid = s_groomid;
        this.s_bridepicture = s_bridepicture;
        this.s_groompicture = s_groompicture;
        this.s_message = s_message;
        this.s_timestamp = s_timestamp;
        this.s_status = s_status;
        this.s_commanpicture = s_commanpicture;
    }

    @Override
    public ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        View v = LayoutInflater.from(viewGroup.getContext())
                .inflate(R.layout.successstoryadpter, viewGroup, false);
        ViewHolder viewHolder = new ViewHolder(v);
        return viewHolder;
    }

    @Override
    public void onBindViewHolder(final ViewHolder viewHolder, final int position) {
        try {
            viewHolder.linPh1.setVisibility(viewHolder.linPh1.GONE);
            viewHolder.linPh2.setVisibility(viewHolder.linPh2.GONE);


            if (s_bridepicture.get(position) != null && !s_bridepicture.get(position).isEmpty()
                    && s_groompicture.get(position) != null && !s_groompicture.get(position).isEmpty()) {
                viewHolder.linPh1.setVisibility(viewHolder.linPh1.VISIBLE);
                viewHolder.linPh2.setVisibility(viewHolder.linPh2.GONE);
                Picasso.with(context).load("https://www.anuragamatrimony.com/success_story/" + s_bridepicture.get(position)).into(viewHolder.femaleimg);
                Picasso.with(context).load("https://www.anuragamatrimony.com/success_story/" + s_groompicture.get(position)).into(viewHolder.maleimg);

            } else if (s_commanpicture.get(position) != null && !s_commanpicture.get(position).isEmpty()){
                viewHolder.linPh1.setVisibility(viewHolder.linPh1.GONE);
                viewHolder.linPh2.setVisibility(viewHolder.linPh2.VISIBLE);
                String imgs = "";
                imgs = s_commanpicture.get(position);
                Picasso.with(context).load("https://www.anuragamatrimony.com/success_story/" + imgs).into(viewHolder.commansss);
            }
            String sMS =s_brideid.get(position)+ "<b>" + "&nbsp;&&nbsp;" + "</b> " + s_groomid.get(position);
            viewHolder.txtuseId.setText(Html.fromHtml(sMS));

            viewHolder.readmove.setVisibility(viewHolder.readmove.GONE);

            if(s_message.get(position) != null && !s_message.get(position).isEmpty()){
                viewHolder.txtread.setVisibility(viewHolder.readmove.VISIBLE);
            }else{
                viewHolder.txtread.setVisibility(viewHolder.readmove.GONE);
            }

            viewHolder.txtread.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                 if(s_message.get(position) != null && !s_message.get(position).isEmpty()){
                     viewHolder.readmove.setVisibility(viewHolder.readmove.VISIBLE);
                     viewHolder.txtmessa.setText(s_message.get(position));
                    }else{
                     viewHolder.readmove.setVisibility(viewHolder.readmove.GONE);
                 }


            }
         });

        } catch (Exception e) {
            e.printStackTrace();
        }

    }

    @Override
    public int getItemCount() {
        return s_id.size();
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {

        public ImageView maleimg,femaleimg,commansss;
        public TextView txtuseId,txtmessa,txtread;
        public LinearLayout linPh1,linPh2,readmove;

        public ViewHolder(View itemView) {
            super(itemView);
            maleimg = (ImageView) itemView.findViewById(R.id.maleimg);
            femaleimg = (ImageView) itemView.findViewById(R.id.femaleimg);
            commansss = (ImageView) itemView.findViewById(R.id.commansss);
            txtmessa = (TextView) itemView.findViewById(R.id.txtuseIdmss);
            txtuseId = (TextView) itemView.findViewById(R.id.txtmale);
            txtread = (TextView) itemView.findViewById(R.id.txtread);
            linPh1 =(LinearLayout)itemView.findViewById(R.id.linPh1);
            linPh2 =(LinearLayout)itemView.findViewById(R.id.linPh2);
            readmove =(LinearLayout)itemView.findViewById(R.id.readmove);





        }

    }

}

