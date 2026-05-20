package com.jashnasolutions.anuragamatrimony.Adpterpackage;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.Intent;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.cardview.widget.CardView;
import androidx.recyclerview.widget.RecyclerView;

import com.jashnasolutions.anuragamatrimony.HomePackage.MainPaymentsActivity;
import com.jashnasolutions.anuragamatrimony.R;
import com.squareup.picasso.Picasso;

import java.util.ArrayList;

public class MembershipAdapter extends RecyclerView.Adapter<MembershipAdapter.ViewHolder> {
    Context context;
    private ArrayList<String> sR_mshipid= new ArrayList<String>();
    private ArrayList<String> sR_mname= new ArrayList<String>();
    private ArrayList<String> sR_pmonth= new ArrayList<String>();
    private ArrayList<String> sR_pdays= new ArrayList<String>();
    private ArrayList<String> sR_amount= new ArrayList<String>();
    private ArrayList<String> sR_contact= new ArrayList<String>();
    private ArrayList<String> sR_features= new ArrayList<String>();
    private ArrayList<String> sR_discount= new ArrayList<String>();
    private ArrayList<String> sR_mimage= new ArrayList<String>();
    private int prevholder=-1;
    private String  uniqID,mobile,name,emailID,userdataID;

    public MembershipAdapter(Context context, ArrayList<String> sR_mshipid, ArrayList<String> sR_mname,
                             ArrayList<String> sR_pmonth, ArrayList<String> sR_pdays, ArrayList<String> sR_amount,
                             ArrayList<String> sR_contact, ArrayList<String> sR_features, ArrayList<String> sR_discount,
                             ArrayList<String> sR_mimage, String userdataID, String uniqID, String name, String emailID, String mobile) {
        super();
        this.context = context;
        this.sR_mshipid = sR_mshipid;
        this.sR_mname =sR_mname;
        this.sR_pmonth = sR_pmonth;
        this.sR_pdays = sR_pdays;
        this.sR_amount = sR_amount;
        this.sR_contact = sR_contact;
        this.sR_features = sR_features;
        this.sR_discount = sR_discount;
        this.sR_mimage = sR_mimage;
        this.userdataID = userdataID;
        this.uniqID = uniqID;
        this.name = name;
        this.emailID = emailID;
        this.mobile = mobile;


    }

    @NonNull
    @Override
    public MembershipAdapter.ViewHolder onCreateViewHolder(@NonNull ViewGroup viewGroup, int viewType) {
        View v = LayoutInflater.from(viewGroup.getContext())
                .inflate(R.layout.content_membership_detail, viewGroup, false);
        MembershipAdapter.ViewHolder viewHolder = new MembershipAdapter.ViewHolder(v);
        return viewHolder;
    }

    @Override
    public void onBindViewHolder(@NonNull final MembershipAdapter.ViewHolder holder, @SuppressLint("RecyclerView") final int position) {
        final int currholder = holder.getAdapterPosition();
        holder.mTVMemType.setText(sR_mname.get(position) + " Membership");
        holder.mTVMemCost.setText("Package Cost :" + "  Rs. "+sR_amount.get(position));
        holder.mTVMemSubscriptionPeriod.setText("Subscription Period : " + sR_pmonth.get(position) + "  Months");
        holder.mTVMemAllowContact.setText("Allowed Contacts/Address : " +  sR_contact.get(position));
        if(sR_mname.get(position).equals("Free")) {
            holder.mLlMemDetail.setVisibility(View.VISIBLE);
            holder.mBtnPayNow.setVisibility(View.GONE);
            holder.mviewdetail.setVisibility(View.GONE);
            Picasso.with(context).load("https://www.anuragamatrimony.com/" + sR_mimage.get(position)).into(holder.mIVMemDetail);
        }
        holder.mviewdetail.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                holder.mLlMemDetail.setVisibility(View.VISIBLE);
                Picasso.with(context).load("https://www.anuragamatrimony.com/" + sR_mimage.get(position)).into(holder.mIVMemDetail);
                if(sR_mname.get(position).equals("Platinium")) {
                    holder.mTVMemNotePlatMsg.setVisibility(View.VISIBLE);
                    holder.mTVMemNotePlatinum.setVisibility(View.VISIBLE);
                }
            }
        });
        holder.mBtnPayNow.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                try{
                    final Intent int1 = new Intent(context, MainPaymentsActivity.class);
                    int1.putExtra("userdataID",userdataID);
                    int1.putExtra("membership_id",sR_mshipid.get(position));
                    int1.putExtra("membership_name",sR_mname.get(position));
                    int1.putExtra("membership_contact",sR_contact.get(position));
                    int1.putExtra("membership_days",sR_pdays.get(position));
                    int1.putExtra("membership_months",sR_pmonth.get(position));
                    int1.putExtra("membership_amount",sR_amount.get(position));
                    int1.putExtra("membership_amt",sR_amount.get(position));
                    int1.putExtra("member_id",uniqID);
                    int1.putExtra("member_name",name);
                    int1.putExtra("member_email",emailID);
                    int1.putExtra("member_mobile",mobile);
                    int1.putExtra("txn_amount",sR_amount.get(position));
                    context.startActivity(int1);
                }catch (Exception e){

                }
            }
        });


    }

    @Override
    public int getItemCount() {
        Log.e( "getMembershipCnt: ", String.valueOf(sR_mshipid.size()));
        return sR_mshipid.size();
    }
    @Override
    public long getItemId(int position) {
        return position;
    }

    public class ViewHolder extends RecyclerView.ViewHolder {
        public final CardView mcardViewMembership;
        public final TextView mTVMemType,mTVMemCost,mviewdetail,mTVMemNotePlatinum,mTVMemNotePlatMsg,
                mTVMemSubscriptionPeriod, mTVMemAllowContact;
        public final ImageView mIVMemDetail;
        public final Button mBtnPayNow;
        public final LinearLayout mLlMemDetail;


        public ViewHolder(@NonNull View view) {
            super(view);
            mcardViewMembership = (CardView) view.findViewById(R.id.cardViewMembership);
            mTVMemType = (TextView) view.findViewById(R.id.TVMemType);
            mTVMemCost = (TextView) view.findViewById(R.id.TVMemCost);
            mTVMemSubscriptionPeriod = (TextView) view.findViewById(R.id.TVMemSubscriptionPeriod);
            mTVMemAllowContact = (TextView) view.findViewById(R.id.TVMemAllowContact);
            mviewdetail = (TextView) view.findViewById(R.id.viewdetail);
            mTVMemNotePlatinum = (TextView) view.findViewById(R.id.TVMemNotePlatinum);
            mTVMemNotePlatMsg = (TextView) view.findViewById(R.id.TVMemNotePlatMsg);
            mIVMemDetail = (ImageView) view.findViewById(R.id.IVMemDetail);
            mBtnPayNow = (Button) view.findViewById(R.id.BtnPayNow);
            mLlMemDetail = (LinearLayout) view.findViewById(R.id.LlMemDetail);
        }
    }
}
