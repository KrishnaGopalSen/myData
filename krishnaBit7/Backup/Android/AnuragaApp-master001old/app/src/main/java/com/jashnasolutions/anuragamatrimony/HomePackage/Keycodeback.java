package com.jashnasolutions.anuragamatrimony.HomePackage;

import android.content.ActivityNotFoundException;
import android.content.Intent;
import android.net.Uri;
import androidx.core.app.ActivityCompat;
import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;

import com.jashnasolutions.anuragamatrimony.R;

import static com.jashnasolutions.anuragamatrimony.HomePackage.DashboardActivity.deleteCache;

public class Keycodeback extends AppCompatActivity {
    ImageView img_Rate,img_Rate1,img_Rate2;
    TextView ok,Settings;
    String Comment;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_keycodeback);
        img_Rate = (ImageView)findViewById(R.id.img_Rate);
        img_Rate1 = (ImageView)findViewById(R.id.img_Rate1);
        img_Rate2 = (ImageView)findViewById(R.id.img_Rate2);
        ok = (TextView) findViewById(R.id.ok);
        Settings = (TextView) findViewById(R.id.Settings);

        img_Rate.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Uri uri = Uri.parse("market://details?id=" + Keycodeback.this.getPackageName());
                Intent goToMarket = new Intent(Intent.ACTION_VIEW, uri);
                goToMarket.addFlags(Intent.FLAG_ACTIVITY_NO_HISTORY |
                        Intent.FLAG_ACTIVITY_NEW_DOCUMENT |
                        Intent.FLAG_ACTIVITY_MULTIPLE_TASK);
                try {
                    startActivity(goToMarket);
                } catch (ActivityNotFoundException e) {
                    startActivity(new Intent(Intent.ACTION_VIEW,
                            Uri.parse("http://play.google.com/store/apps/details?id=" + Keycodeback.this.getPackageName())));
                }
//                dialog.dismiss();
            }
        });
        img_Rate1.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intents = new Intent(getApplicationContext(),Okrate.class);
                startActivity(intents);

            }
        });
        img_Rate2.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intents = new Intent(getApplicationContext(),Sadrate.class);
                startActivity(intents);
            }
        });
        Settings.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                deleteCache(Keycodeback.this);
                ActivityCompat.finishAffinity(Keycodeback.this);
                System.exit(0);
            }
        });
        ok.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                System.exit(0);
            }
        });

    }
}
