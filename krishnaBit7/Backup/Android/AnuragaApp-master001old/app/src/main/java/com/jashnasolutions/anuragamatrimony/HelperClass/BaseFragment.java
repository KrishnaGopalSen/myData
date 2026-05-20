package com.jashnasolutions.anuragamatrimony.HelperClass;

import android.annotation.SuppressLint;
import android.app.ProgressDialog;
import android.content.Context;
import android.os.Bundle;
import android.os.Handler;
import androidx.fragment.app.Fragment;
import androidx.appcompat.app.AppCompatActivity;
import android.view.View;
import android.view.View.OnClickListener;
import android.widget.Toast;

import com.jashnasolutions.anuragamatrimony.R;

import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.text.DateFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

public class BaseFragment extends Fragment implements OnClickListener {

	protected ProgressDialog dialog;
	protected Context context;
	private Handler handler = new Handler();

	@Override
	public void onCreate(Bundle savedInstanceState) {
		super.onCreate(savedInstanceState);
		context = getActivity();
		
		// prepare for a progress bar dialog
		dialog = new ProgressDialog(context);
		dialog.setMessage(getString(R.string.loading_msg));
		dialog.setCancelable(false);
		dialog.setIndeterminate(true);
		
	}

	public void onBackClick(View view) {
		Anim.runAlphaAnimation((AppCompatActivity) getActivity(), view);
		//finish();
	}
	
	public void showProgressBar() {
		try {
			handler.postDelayed(new Runnable() {
				@Override
				public void run() {
					if (dialog != null && !dialog.isShowing())
						dialog.show();
				}
			}, 0);
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	public void dismissProgressBar() {
		runOnUiThread(new Runnable() {
			@Override
			public void run() {
				try {
					if (dialog != null && dialog.isShowing()) {
						dialog.dismiss();
					}
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}
	
	private void runOnUiThread(Runnable runnable) {
		// TODO Auto-generated method stub
		if (dialog != null && dialog.isShowing()) {
			dialog.dismiss();
		}
	}

	@Override
	public void onClick(View view) {
		try {
			Anim.runAlphaAnimation((AppCompatActivity) getActivity(), view);
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

		public void showToast(String string) {
		Toast.makeText(getActivity(), string, Toast.LENGTH_SHORT).show();
	}
	
	@SuppressLint("SimpleDateFormat")
	public String getDateInFormat(String str) throws ParseException {
		String result="";
		DateFormat targetFormat;
		Date date;
		try {
			DateFormat originalFormat = new SimpleDateFormat("yyyy-MM-dd", Locale.ENGLISH);
			targetFormat = new SimpleDateFormat("dd/MM/yyyy");
			date = originalFormat.parse(str);
			result = targetFormat.format(date);
		} catch (ParseException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return result;  // 21/08/2012
	}

	@SuppressLint("SimpleDateFormat")
	public String getDateInFormatYear(String str) throws ParseException {
		String result="";
		DateFormat targetFormat;
		Date date;
		try {
			DateFormat originalFormat = new SimpleDateFormat("yyyy-MM-dd", Locale.ENGLISH);
			targetFormat = new SimpleDateFormat("yyyy");
			date = originalFormat.parse(str);
			result = targetFormat.format(date);
		} catch (ParseException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return result;  // 21/08/2012
	}

		public static final String md5(final String s) {
			final String MD5 = "MD5";
			try {
				// Create MD5 Hash
				MessageDigest digest = MessageDigest
						.getInstance(MD5);
				digest.update(s.getBytes());
				byte messageDigest[] = digest.digest();

				// Create Hex String
				StringBuilder hexString = new StringBuilder();
				for (byte aMessageDigest : messageDigest) {
					String h = Integer.toHexString(0xFF & aMessageDigest);
					while (h.length() < 2)
						h = "0" + h;
					hexString.append(h);
				}
				return hexString.toString();

			} catch (NoSuchAlgorithmException e) {
				e.printStackTrace();
			}
			return "";
		}
			
}
