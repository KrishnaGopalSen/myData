package com.jashnasolutions.anuragamatrimony.Adpterpackage;

import android.content.Context;
import androidx.annotation.NonNull;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.CheckBox;
import android.widget.TextView;

import com.jashnasolutions.anuragamatrimony.HelperClass.Edu_Occupational;
import com.jashnasolutions.anuragamatrimony.R;

import java.util.ArrayList;

public class EduAdapter extends ArrayAdapter<Edu_Occupational> {

    private ArrayList<Edu_Occupational> dataSet;
    Context mContext;

    // View lookup cache
    private static class ViewHolder {
        TextView txtName;
        CheckBox checkBox;
    }

    public EduAdapter(ArrayList<Edu_Occupational> data, Context context) {
        super(context, R.layout.row_item1, data);
        this.dataSet = data;
        this.mContext = context;

    }

    @Override
    public int getCount() {
        return dataSet.size();
    }

    @Override
    public Edu_Occupational getItem(int position) {
        return dataSet.get(position);
    }


    @Override
    public View getView(int position, View convertView, @NonNull ViewGroup parent) {

        EduAdapter.ViewHolder viewHolder;
        final View result;

        if (convertView == null) {
            viewHolder = new EduAdapter.ViewHolder();
            convertView = LayoutInflater.from(parent.getContext()).inflate(R.layout.row_item1, parent, false);
            viewHolder.txtName = (TextView) convertView.findViewById(R.id.txtName);
            viewHolder.checkBox = (CheckBox) convertView.findViewById(R.id.checkBox);

            result = convertView;
            convertView.setTag(viewHolder);

        } else {
            viewHolder = (EduAdapter.ViewHolder) convertView.getTag();
            result = convertView;
        }

        Edu_Occupational item = getItem(position);


        viewHolder.txtName.setText(item.name);
        viewHolder.checkBox.setChecked(item.checked);


        return result;
    }
}