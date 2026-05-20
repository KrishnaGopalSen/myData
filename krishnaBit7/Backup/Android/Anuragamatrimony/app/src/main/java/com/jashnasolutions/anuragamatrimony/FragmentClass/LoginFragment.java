package com.jashnasolutions.anuragamatrimony.FragmentClass;

import android.animation.ValueAnimator;
import android.annotation.SuppressLint;
import android.app.Activity;
import android.app.Dialog;
import android.app.ProgressDialog;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.graphics.drawable.Drawable;
import android.os.AsyncTask;
import android.os.Build;
import android.os.Bundle;
import android.provider.ContactsContract;
import androidx.annotation.RequiresApi;
import com.google.android.material.bottomsheet.BottomSheetDialog;

import androidx.core.content.ContextCompat;
import androidx.fragment.app.Fragment;
import androidx.appcompat.widget.AppCompatCheckBox;
import androidx.cardview.widget.CardView;

import android.text.InputType;
import android.text.TextUtils;
import android.text.method.HideReturnsTransformationMethod;
import android.text.method.PasswordTransformationMethod;
import android.util.DisplayMetrics;
import android.util.Log;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.OvershootInterpolator;
import android.view.inputmethod.EditorInfo;
import android.widget.CompoundButton;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import android.widget.Toast;
import com.jashnasolutions.anuragamatrimony.EditProfilePackage.ForgotPasswordActivity;
import com.jashnasolutions.anuragamatrimony.HelperClass.Api;
import com.jashnasolutions.anuragamatrimony.HelperClass.HttpHandler;
import com.jashnasolutions.anuragamatrimony.HelperClass.PrefManager;
import com.jashnasolutions.anuragamatrimony.HomePackage.DashboardActivity;
import com.jashnasolutions.anuragamatrimony.LoginPackage.Registration01;
import com.jashnasolutions.anuragamatrimony.R;
import com.flaviofaria.kenburnsview.KenBurnsView;
import com.flaviofaria.kenburnsview.RandomTransitionGenerator;

import org.json.JSONArray;
import org.json.JSONObject;

import java.net.URLEncoder;

import static android.content.ContentValues.TAG;

public class LoginFragment  extends Fragment
{

    View form_login, imglogo, label_signup, darkoverlay,button_login,button_login12,txtRegistration;
    KenBurnsView kbv;
    private DisplayMetrics dm;
    private EditText ed_userid,edpassword;
    private String UserId,Pass_word;
    private ProgressDialog pDialog;
    private String uniqID,lastlogin,mobile_verify,verified;
    SharedPreferences pref;
    SharedPreferences.Editor editor;
    private AppCompatCheckBox checkshow;
    public static final String MyPREFERENCES = "MyPrefs";
    String  saveUserId1,savePass_word1,saveName,PhoneNo,messageSendotp;
    SharedPreferences sharedpreferences;
    SharedPreferences.Editor editorSave;
    boolean isPasswordVisible = false;

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        View v=inflater.inflate(R.layout.fragment_loginpage, container, false);
        dm=getResources().getDisplayMetrics();
        form_login=v.findViewById(R.id.form_login);

        imglogo=v.findViewById(R.id.fragmentloginLogo);
        kbv=(KenBurnsView) v.findViewById(R.id.fragmentloginKenBurnsView1);
        darkoverlay=v.findViewById(R.id.fragmentloginView1);
        label_signup=v.findViewById(R.id.label_signup);
        button_login=v.findViewById(R.id.button_login);
        button_login12=v.findViewById(R.id.button_login12);
        ed_userid=v.findViewById(R.id.mainEditText1);
        edpassword=v.findViewById(R.id.mainEditText2);
        txtRegistration =v.findViewById(R.id.txtRegistration);
        checkshow =v.findViewById(R.id.checkshow);
        return v;
    }

    @RequiresApi(api = Build.VERSION_CODES.JELLY_BEAN)
    @Override
    public void onViewCreated(View view, Bundle savedInstanceState) {
        RandomTransitionGenerator generator = new RandomTransitionGenerator(14000, new AccelerateDecelerateInterpolator());
        kbv.setTransitionGenerator(generator);
        button_login.setTag(0);
        button_login12.setTag(0);
        final ValueAnimator va=new ValueAnimator();
        va.setDuration(1500);
        va.setInterpolator(new DecelerateInterpolator());
        va.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(){
            @Override
            public void onAnimationUpdate(ValueAnimator p1) {
                RelativeLayout.LayoutParams button_login_lp= (RelativeLayout.LayoutParams) button_login.getLayoutParams();
                button_login_lp.width=Math.round((Float) p1.getAnimatedValue());
                button_login.setLayoutParams(button_login_lp);
                button_login12.setLayoutParams(button_login_lp);
            }
        });
        button_login.animate().translationX(dm.widthPixels+button_login.getMeasuredWidth()).setDuration(0).setStartDelay(0).start();
        button_login.animate().translationX(0).setStartDelay(1000).setDuration(500).setInterpolator(new OvershootInterpolator()).start();
        button_login12.animate().translationX(dm.widthPixels+button_login12.getMeasuredWidth()).setDuration(0).setStartDelay(0).start();
        button_login12.animate().translationX(0).setStartDelay(1000).setDuration(500).setInterpolator(new OvershootInterpolator()).start();

        imglogo.animate().setStartDelay(1000).setDuration(1000).alpha(1).start();
        darkoverlay.animate().setStartDelay(50).setDuration(50).alpha(0.2f).start();
        label_signup.animate().setStartDelay(1000).setDuration(500).alpha(1).start();
        form_login.animate().translationY(dm.heightPixels).setStartDelay(0).setDuration(0).start();
        form_login.animate().translationY(0).setDuration(1000).alpha(1).setStartDelay(500).start();

        updatePasswordIcon();
        edpassword.setOnEditorActionListener(new TextView.OnEditorActionListener() {
            @Override
            public boolean onEditorAction(TextView textView, int id, KeyEvent keyEvent) {
                if (id == R.id.login || id == EditorInfo.IME_NULL) {
                    attemptLogin();
                    return true;
                }
                return false;
            }
        });

        if (!new PrefManager(getActivity()).isUserLogedOut()) {
            startHomeActivity();
        }


        txtRegistration.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(getActivity(), Registration01.class);
//                Intent intent = new Intent(getActivity(), PartnerPreference09.class);
                startActivity(intent);
            }
        });  // devenbpl@gmail.com 111111

        button_login.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                attemptLogin();
            }
        });


        label_signup.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(getActivity(), ForgotPasswordActivity.class);
                startActivity(intent);
            }
        });

        sharedpreferences = getActivity().getSharedPreferences(MyPREFERENCES, Context.MODE_PRIVATE);
        editorSave = sharedpreferences.edit();
        saveUserId1 = sharedpreferences.getString("login", null);
        savePass_word1 = sharedpreferences.getString("Pass", null);
        saveName = sharedpreferences.getString("saveName", null);
        PhoneNo = sharedpreferences.getString("PhoneNo", null);
        if(saveUserId1 != null && !saveUserId1.isEmpty() && savePass_word1 != null && !savePass_word1.isEmpty()){
           ed_userid.setText(saveUserId1);
           edpassword.setText(savePass_word1);
        }else{


        }

        checkshow.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() {
            @Override
            public void onCheckedChanged(CompoundButton buttonView, boolean isChecked) {
                if(isChecked){
                    edpassword.setTransformationMethod(HideReturnsTransformationMethod.getInstance());
                }else{
                    edpassword.setTransformationMethod(PasswordTransformationMethod.getInstance());
                }
            }
        });

        if(saveName != null && !saveName.isEmpty() && PhoneNo != null && !PhoneNo.isEmpty()){


        }else{

            saveName = "Anuraga Matrimony";
            PhoneNo = "8105626363";
            sharedpreferences = getActivity().getSharedPreferences(MyPREFERENCES, Context.MODE_PRIVATE);
            editorSave = sharedpreferences.edit();
            editorSave.putString("saveName", saveName);
            editorSave.putString("PhoneNo",PhoneNo );
            editorSave.commit();
            Intent contactIntent = new Intent(ContactsContract.Intents.Insert.ACTION);
            contactIntent.setType(ContactsContract.RawContacts.CONTENT_TYPE);
            contactIntent.putExtra(ContactsContract.Intents.Insert.NAME, saveName)
                    .putExtra(ContactsContract.Intents.Insert.PHONE, PhoneNo);
            startActivityForResult(contactIntent, 1);

        }


        edpassword.setOnTouchListener(new View.OnTouchListener() {
            @Override
            public boolean onTouch(View v, MotionEvent event) {
                final int DRAWABLE_END = 2;
                if (event.getAction() == MotionEvent.ACTION_UP) {
                    if (event.getRawX() >= (edpassword.getRight() - edpassword.getCompoundDrawables()[DRAWABLE_END].getBounds().width())) {
                        // Toggle password visibility
                        isPasswordVisible = !isPasswordVisible;
                        updatePasswordVisibility();
                        updatePasswordIcon();
                        return true;
                    }
                }
                return false;
            }
        });

   }

    private void updatePasswordVisibility() {
        if (isPasswordVisible) {
            edpassword.setInputType(InputType.TYPE_CLASS_TEXT | InputType.TYPE_TEXT_VARIATION_VISIBLE_PASSWORD);
        } else {
            edpassword.setInputType(InputType.TYPE_CLASS_TEXT | InputType.TYPE_TEXT_VARIATION_PASSWORD);
        }
        edpassword.setSelection(edpassword.getText().length());
    }
    private void updatePasswordIcon() {
        Drawable icon = ContextCompat.getDrawable(getActivity(),
                isPasswordVisible ? R.drawable.ic_visibility : R.drawable.ic_visibility_off);
        edpassword.setCompoundDrawablesWithIntrinsicBounds(null, null, icon, null);
    }
    private void attemptLogin() {

        ed_userid.setError(null);
        edpassword.setError(null);
        UserId =ed_userid.getText().toString().trim();
        Pass_word =edpassword.getText().toString().trim();

        boolean cancel = false;
        View focusView = null;
        if (!TextUtils.isEmpty(Pass_word) && !isPasswordValid(Pass_word)) {
            edpassword.setError(getString(R.string.error_invalid_password));
            focusView = edpassword;
            cancel = true;
            edpassword.setText("");
        }
        if (TextUtils.isEmpty(UserId)) {
            ed_userid.setError(getString(R.string.error_field_required));
            focusView = ed_userid;
            cancel = true;
        }
        if (cancel) {
            focusView.requestFocus();
        }
        String ss ="Yes";
        if(ss.equals("Yes")){
            if(UserId != null && !UserId.isEmpty()) {
                if (Pass_word != null && !Pass_word.isEmpty()) {
                    new CreateNewReg().execute();
                } else {
                    Toast.makeText(getActivity(),"Plese Enter Password...!",Toast.LENGTH_LONG).show();
                }
            }else {
                Toast.makeText(getActivity(),"Plese Enter User Id & Email ...!",Toast.LENGTH_LONG).show();
            }
        }

    }

    @Override
    public void onActivityResult(int requestCode, int resultCode, Intent intent) {
        super.onActivityResult(requestCode, resultCode, intent);

        if (requestCode == 1)
        {
            if (resultCode == Activity.RESULT_OK) {
            }
            if (resultCode == Activity.RESULT_CANCELED) {
            }
        }
    }
    public void saves(){
        sharedpreferences = getActivity().getSharedPreferences(MyPREFERENCES, Context.MODE_PRIVATE);
        editorSave = sharedpreferences.edit();
        editorSave.putString("saveName", saveName);
        editorSave.putString("PhoneNo",PhoneNo );
        editorSave.commit();
    }
    public void saves1(){
        sharedpreferences = getActivity().getSharedPreferences(MyPREFERENCES, Context.MODE_PRIVATE);
        editorSave = sharedpreferences.edit();
        editorSave.remove("saveName");
        editorSave.remove("PhoneNo");
        editor.clear();
        editor.commit();
        editor.apply();
    }
    private boolean isPasswordValid(String password) {
        //TODO: Replace this with your own logic
        return password.length() > 4;
    }

    @RequiresApi(api = Build.VERSION_CODES.JELLY_BEAN)
    private void startHomeActivity() {
        Intent intent = new Intent(getActivity(), DashboardActivity.class);
//        Intent intent = new Intent(getActivity(), EditHoroscopeDetails11.class);
        startActivity(intent);
        getActivity().finishAffinity();
    }

    private class CreateNewReg extends AsyncTask<Void, Void, Void> {
        @Override
        protected void onPreExecute() {
            super.onPreExecute();
            showProgressDialog();
        }
        @Override
        protected Void doInBackground(Void... voids) {
            try{
                HttpHandler sh = new HttpHandler();

                UserId = URLEncoder.encode(UserId, "utf-8");
                Pass_word = URLEncoder.encode(Pass_word, "utf-8");

                String url_01 = Api.App_URL+"login.php?userid="+UserId+"&password="+Pass_word;
                String  jsonStr = sh.makeServiceCall(url_01);
                Log.d("Create Response", jsonStr.toString());
                System.out.println(jsonStr.toString());
                if (jsonStr != null) {
                    JSONObject jsonObj1 = new JSONObject(jsonStr);
                    if (jsonObj1.has("message")) {
                        if (!jsonObj1.isNull("message")) {
                                messageSendotp = jsonObj1.getString("message");
                        } else {
                            messageSendotp = "";
                        }
                    }

                    JSONArray cast = jsonObj1.getJSONArray("Login");
                    for (int i = 0; i < cast.length(); i++) {
                        JSONObject c1 = cast.getJSONObject(i);

                         if (c1.has("uniqID")) {
                            if (!c1.isNull("uniqID")) {
                                uniqID = c1.getString("uniqID");
                            }
                        }
                        if (c1.has("lastlogin")) {
                            if (!c1.isNull("lastlogin")) {
                                lastlogin = c1.getString("lastlogin");
                            }
                        }
                        if (c1.has("verified")) {
                            if (!c1.isNull("verified")) {
                                verified = c1.getString("verified");
                            }
                        }
                    }
                } else {
                    Log.e(TAG, "server. busy");
                }
            }catch (Exception e){
                e.printStackTrace();
            }
            return null;
        }
        @SuppressLint("NewApi")
        protected void onPostExecute(Void aVoid) {
            super.onPostExecute(aVoid);
            if (getActivity().isDestroyed()) {
                return;
            }
            dismissProgressDialog();
            if(uniqID != null && !uniqID.isEmpty() && lastlogin != null && !lastlogin.isEmpty()){
                saveLoginDetails(uniqID, lastlogin);
                saveUserId1 =ed_userid.getText().toString().trim();
                savePass_word1 =edpassword.getText().toString().trim();
                sharedpreferences = getActivity().getSharedPreferences(MyPREFERENCES, Context.MODE_PRIVATE);
                editorSave = sharedpreferences.edit();
                editorSave.putString("login", saveUserId1);
                editorSave.putString("Pass", savePass_word1);
                editorSave.commit();
                startHomeActivity();
            }else {
                edpassword.setText("");
                edpassword.requestFocus();
                if (!messageSendotp.equals("")) {
                    final Dialog dialog = new Dialog(getActivity(), R.style.theme_dialog);
                    dialog.requestWindowFeature(Window.FEATURE_NO_TITLE);
                    dialog.setCancelable(false);
                    dialog.setContentView(R.layout.dialogboxsendmessges5);
                    TextView txt_messges = (TextView) dialog.findViewById(R.id.txt_messges);
                    txt_messges.setText(messageSendotp);
                    ImageView crdSubmit = (ImageView) dialog.findViewById(R.id.declineButton);
                    TextView txtsendbtn =(TextView)dialog.findViewById(R.id.txtotp);
                    crdSubmit.setOnClickListener(new View.OnClickListener() {
                        @Override
                        public void onClick(View view) {
                            dialog.dismiss();
                        }
                    });
                    txtsendbtn.setOnClickListener(new View.OnClickListener() {
                        @Override
                        public void onClick(View v) {
                            dialog.dismiss();

                        }
                    });
                    Window window = dialog.getWindow();
                    window.setLayout(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT);
                    dialog.show();
                }else if (messageSendotp.equals("Enter correct Id and password ")){
                    final BottomSheetDialog dialog = new BottomSheetDialog(getActivity());
                    dialog.setContentView(R.layout.bottomdialogbox);
                    dialog.setCancelable(true);
                    TextView txt_messges = (TextView) dialog.findViewById(R.id.txt_messges);
                    txt_messges.setText(messageSendotp);
                    CardView crdSubmit = (CardView) dialog.findViewById(R.id.declineButton);
                    crdSubmit.setOnClickListener(new View.OnClickListener() {
                        @Override
                        public void onClick(View view) {
                            dialog.dismiss();
                        }
                    });
                    dialog.show();

                }
//                Toast.makeText(getActivity()," 'You are not valid user for this app..!'",Toast.LENGTH_LONG).show();

            }


        }
    }
    private void saveLoginDetails(String uniqID, String emailID) {
        new PrefManager(getActivity()).saveLoginDetails(uniqID, emailID);
    }
    private void showProgressDialog() {
        if (pDialog == null) {
            pDialog = new ProgressDialog(getActivity());
            pDialog.setMessage("Please wait...");
            pDialog.setIndeterminate(false);
            pDialog.setCancelable(false);
        }
        pDialog.show();
    }

    private void dismissProgressDialog() {
        if (pDialog != null && pDialog.isShowing()) {
            pDialog.dismiss();
        }
    }

    @Override
    public void onDestroy() {
        dismissProgressDialog();
        super.onDestroy();
    }
    private class Profile_View extends AsyncTask<Void, Void, Void> {
        @Override
        protected void onPreExecute() {
            super.onPreExecute();
        }
        @Override
        protected Void doInBackground(Void... voids) {
            try{
                pref = getActivity().getSharedPreferences("LoginDetails", Context.MODE_PRIVATE);
                editor = pref.edit();
                String  uniqID11 = pref.getString("uniq_ID", null);

                HttpHandler sh = new HttpHandler();
                uniqID11 = URLEncoder.encode(uniqID11, "utf-8");
                String url_01 ="https://www.anuragamatrimony.com/json/pages/profile.php?uniqID="+uniqID11;
                String  jsonStr = sh.makeServiceCall(url_01);
                Log.d("Create Response", jsonStr.toString());
                JSONObject jsonObj = new JSONObject(jsonStr);
                if (jsonObj != null) {
                    JSONArray view_Profile = jsonObj.getJSONArray("Details");
                    for (int i = 0; i < view_Profile.length(); i++) {
                        JSONObject data = view_Profile.getJSONObject(i);

                        if (data.has("mobile_verify")) {
                            if (!data.isNull("mobile_verify")) {
                                mobile_verify = data.getString("mobile_verify");
                            }else{
                                mobile_verify="";
                            }
                        }else{
                            mobile_verify="";
                        }
                        if (data.has("uniqID")) {
                            if (!data.isNull("uniqID")) {
                                uniqID = data.getString("uniqID");
                            }else{
                                uniqID="";
                            }
                        }else{
                            uniqID="";
                        }

                    }
                }
            }catch (Exception e){
                e.printStackTrace();
            }
            return null;
        }
        @SuppressLint("NewApi")
        protected void onPostExecute(Void aVoid) {
            super.onPostExecute(aVoid);



//        Intent intent = new Intent(getActivity(), DashboardActivity.class);
//        startActivity(intent);
        }
    }

}
