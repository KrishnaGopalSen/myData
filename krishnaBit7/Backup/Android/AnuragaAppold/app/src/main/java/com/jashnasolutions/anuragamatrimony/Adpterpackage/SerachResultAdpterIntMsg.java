package com.jashnasolutions.anuragamatrimony.Adpterpackage;

import android.content.Context;
import androidx.recyclerview.widget.RecyclerView;
import android.text.Html;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.jashnasolutions.anuragamatrimony.R;
import com.squareup.picasso.Picasso;

import java.util.ArrayList;

public class SerachResultAdpterIntMsg extends RecyclerView.Adapter<SerachResultAdpterIntMsg.ViewHolder> {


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

    public SerachResultAdpterIntMsg(Context context, ArrayList<String> intsRe_proid, ArrayList<String> intsRe_sex, ArrayList<String> intsRe_name,
                                    ArrayList<String> intsRe_photo, ArrayList<String> intsRe_age, ArrayList<String> intsRe_caste, ArrayList<String> intsRe_location,
                                    ArrayList<String> intsRe_SendSub, ArrayList<String> intsSendDt, ArrayList<String> intsSendMsg, ArrayList<String> intsMessageId) {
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
    }

    @Override
    public ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        View v = LayoutInflater.from(viewGroup.getContext())
                .inflate(R.layout.intspendingaadpter1, viewGroup, false);
        ViewHolder viewHolder = new ViewHolder(v);
        return viewHolder;
    }

    @Override
    public void onBindViewHolder(ViewHolder viewHolder, final int position) {
        try {
            if (intsRe_photo.get(position) != null && !intsRe_photo.get(position).isEmpty()) {
                Picasso.with(context).load("https://www.anuragamatrimony.com/" + intsRe_photo.get(position)).into(viewHolder.imagwes);
            } else {
                if(intsRe_sex.get(position).equals("Male")){
                    viewHolder.imagwes.setImageResource(R.mipmap.boyimage);
                }else{
                    viewHolder.imagwes.setImageResource(R.mipmap.girlimage);
                }

            }

//            viewHolder.txtuseId.setText(intsRe_name.get(position)+"("+intsRe_proid.get(position)+")");
            viewHolder.txtuseId.setText(" " +intsRe_proid.get(position));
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
        public TextView txtuseId,txtdates,txtmessa,txtmessatxt;
        public TextView txtadd,txtage,txtcasteSect;


        public ViewHolder(View itemView) {
            super(itemView);
            imagwes = (ImageView) itemView.findViewById(R.id.imagwes);
            txtuseId = (TextView) itemView.findViewById(R.id.txtuseId);
            txtadd = (TextView) itemView.findViewById(R.id.txtadd);
            txtage = (TextView) itemView.findViewById(R.id.txtage);
            txtdates = (TextView) itemView.findViewById(R.id.txtdates);
            txtmessa = (TextView) itemView.findViewById(R.id.txtmessa);
            txtcasteSect  = (TextView) itemView.findViewById(R.id.txtcasteSect);
            txtmessatxt = (TextView) itemView.findViewById(R.id.txtmessatxt);


        }

    }

}

