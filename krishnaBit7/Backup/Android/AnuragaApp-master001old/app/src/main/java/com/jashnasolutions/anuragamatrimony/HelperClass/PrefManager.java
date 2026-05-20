package com.jashnasolutions.anuragamatrimony.HelperClass;

import android.content.Context;
import android.content.SharedPreferences;


    public class PrefManager {

        Context context;
        public PrefManager(Context context) {
                this.context = context;
        }


        public void saveLoginDetails(String uniqID, String emailID) {
            SharedPreferences sharedPreferences = context.getSharedPreferences("LoginDetails", Context.MODE_PRIVATE);
            SharedPreferences.Editor editor = sharedPreferences.edit();
            editor.putString("uniq_ID", uniqID);
            editor.putString("email_ID", emailID);
            editor.commit();
        }

        public String uniq_ID() {
            SharedPreferences sharedPreferences = context.getSharedPreferences("LoginDetails", Context.MODE_PRIVATE);
            return sharedPreferences.getString("uniq_ID", "");
        }

        public boolean isUserLogedOut() {
            SharedPreferences sharedPreferences = context.getSharedPreferences("LoginDetails", Context.MODE_PRIVATE);
            boolean isEmailEmpty = sharedPreferences.getString("uniq_ID", "").isEmpty();
            boolean isPasswordEmpty = sharedPreferences.getString("email_ID", "").isEmpty();
            return isEmailEmpty || isPasswordEmpty;
        }
        public void saveFamilyDetails(String familyId,String familyValues,String familyStatus,String fName,String fAlive,String aboutf,
                                      String fOccupation,String mName,String mAlive,String mOccupation,String bMarried,String cperson,
                                      String sElder,String sYounger,String sMarried,String familyType,String ancestralOrigin,String bElder,String bYounger) {
            SharedPreferences sharedPreferences = context.getSharedPreferences("LoginDetails", Context.MODE_PRIVATE);
            SharedPreferences.Editor editor = sharedPreferences.edit();
            editor.putString("familyId", familyId);
            editor.putString("familyValues", familyValues);
            editor.putString("familyStatus", familyStatus);
            editor.putString("fName", fName);
            editor.putString("fAlive", fAlive);
            editor.putString("aboutf", aboutf);
            editor.putString("fOccupation", fOccupation);
            editor.putString("mName", mName);
            editor.putString("mAlive", mAlive);
            editor.putString("mOccupation", mOccupation);
            editor.putString("bMarried", bMarried);
            editor.putString("cperson", cperson);
            editor.putString("bElder", bElder);
            editor.putString("bYounger", bYounger);
            editor.putString("sElder", sElder);
            editor.putString("sYounger", sYounger);
            editor.putString("sMarried", sMarried);
            editor.putString("familyType", familyType);
            editor.putString("ancestralOrigin", ancestralOrigin);
            editor.commit();
        }

        public void refreshedPushToken(String refreshedToken) {
            SharedPreferences sharedPreferences = context.getSharedPreferences("LoginDetails", Context.MODE_PRIVATE);
            SharedPreferences.Editor editor = sharedPreferences.edit();
            editor.putString("refreshedToken", refreshedToken);
            editor.commit();
        }


}