package com.jashnasolutions.anuragamatrimony.Adpterpackage;

import android.content.Context;
import androidx.recyclerview.widget.RecyclerView;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import com.jashnasolutions.anuragamatrimony.R;

import java.util.ArrayList;

public class MenuAdpter extends RecyclerView.Adapter<MenuAdpter.ViewHolder> {


    Context context;
    ArrayList<Integer> myImageList = new ArrayList<>();
    ArrayList<String> menuTitlename = new ArrayList<String>();

    public MenuAdpter(Context context, ArrayList<Integer> myImageList, ArrayList<String> menuTitlename) {
        super();
        this.context = context;
        this.myImageList = myImageList;
        this.menuTitlename = menuTitlename;
    }

    @Override
    public ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        View v = LayoutInflater.from(viewGroup.getContext())
                .inflate(R.layout.menuitemadpteradpter, viewGroup, false);
        ViewHolder viewHolder = new ViewHolder(v);
        return viewHolder;
    }

    @Override
    public void onBindViewHolder(ViewHolder viewHolder, final int position) {
        try {
            if (myImageList != null && !myImageList.isEmpty()) {
                viewHolder.textToolBarUserName.setText(menuTitlename.get(position));
                viewHolder.imageToolBar.setImageResource(myImageList.get(position));
            } else {

            }

        } catch (Exception e) {
            e.printStackTrace();
        }

    }
    @Override
    public int getItemCount() {
        return myImageList.size();
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {

        public ImageView imageToolBar;
        public TextView textToolBarUserName;

        public ViewHolder(View itemView) {
            super(itemView);
            textToolBarUserName = (TextView) itemView.findViewById(R.id.textToolBarUserName);
            imageToolBar = (ImageView) itemView.findViewById(R.id.imageToolBar);

        }

    }

}
