package com.jashnasolutions.anuragamatrimony.HelperClass;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;

import com.jashnasolutions.anuragamatrimony.LoginPackage.LoginActivity;

public class USERDATALogOut {

    public static void logout(Context context, String msg)
    {
        SharedPreferences pref;
        SharedPreferences.Editor editor;
        pref = context.getSharedPreferences("LoginDetails", Context.MODE_PRIVATE);
        editor = pref.edit();
        editor.remove("uniq_ID");
        editor.remove("email_ID");
        editor.remove("familyId");
        editor.remove("familyValues");
        editor.remove("familyStatus");
        editor.remove("fName");
        editor.remove("fAlive");
        editor.remove("aboutf");
        editor.remove("fOccupation");
        editor.remove("mName");
        editor.remove("mAlive");
        editor.remove("mOccupation");
        editor.remove("bMarried");
        editor.remove("cperson");
        editor.remove("bElder");
        editor.remove("bYounger");
        editor.remove("sElder");
        editor.remove("sYounger");
        editor.remove("sMarried");
        editor.remove("familyType");
        editor.remove("ancestralOrigin");
        editor.clear();
        editor.commit();
        editor.apply();
        Intent intent = new Intent(context, LoginActivity.class);
        intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
        intent.putExtra("msg", msg);
        context.startActivity(intent);
    }
}
