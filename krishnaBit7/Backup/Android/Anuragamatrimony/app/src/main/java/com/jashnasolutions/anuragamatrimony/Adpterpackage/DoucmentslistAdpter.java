package com.jashnasolutions.anuragamatrimony.Adpterpackage;

import android.app.ProgressDialog;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.TextView;

import com.jashnasolutions.anuragamatrimony.R;

import java.util.ArrayList;


public class DoucmentslistAdpter extends BaseAdapter {

    Context ctx;
    private LayoutInflater inflater;
    ProgressDialog pDialog;
    private ArrayList<String> docdocid = new ArrayList<String>();
    private ArrayList<String> docdoc_type = new ArrayList<String>();
    private ArrayList<String> docdoc_file = new ArrayList<String>();



    public DoucmentslistAdpter(Context ctx, ArrayList<String> docdocid, ArrayList<String> docdoc_type, ArrayList<String> docdoc_file) {

        this.ctx = ctx;
        this.docdocid = docdocid;
        this.docdoc_type = docdoc_type;
        this.docdoc_file = docdoc_file;
    }

    @Override

    public int getCount() {
        return docdocid.size();
    }

    @Override
    public Object getItem(int position) {
        return position;
    }

    @Override
    public long getItemId(int position) {
        return position;
    }

    @Override
    public View getView(final int position, View convertView, ViewGroup parent) {
        if (inflater == null)
            inflater = (LayoutInflater) ctx.getSystemService(Context.LAYOUT_INFLATER_SERVICE);
        if (convertView == null)
            convertView = inflater.inflate(R.layout.adptordocumlist, null);
        try {
            TextView txtage =(TextView)convertView.findViewById(R.id.txtage);
            TextView linerView =(TextView)convertView.findViewById(R.id.linerView);

            txtage.setText(docdoc_type.get(position));


            linerView.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    String CurrentString = docdoc_file.get(position);
                    String[] separated = CurrentString.split("Proof.");
                    String  s1 = separated[0];
                    String s2 = separated[1];
                    String file_url ="https://www.anuragamatrimony.com/"+ docdoc_file.get(position);
                    if(s2.equals("jpg")){
                        file_url ="https://www.anuragamatrimony.com/"+ docdoc_file.get(position);
                        Intent browserIntent = new Intent(Intent.ACTION_VIEW, Uri.parse(file_url));
                        ctx.startActivity(browserIntent);
                    }else {
                        file_url ="https://www.anuragamatrimony.com/"+ docdoc_file.get(position);
                        Intent intent = new Intent(Intent.ACTION_VIEW);
                        intent.setDataAndType(Uri.parse( "http://docs.google.com/viewer?url=" + file_url), "text/html");
                        ctx.startActivity(intent);
                    }
                }
            });



        }catch (Exception ex) {
            ex.printStackTrace();
        }

        return convertView;
    }



}