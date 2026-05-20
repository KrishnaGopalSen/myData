package com.jashnasolutions.anuragamatrimony.FragmentClass;


import android.Manifest;
import android.app.ProgressDialog;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.provider.MediaStore;
import androidx.annotation.NonNull;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;
import androidx.cardview.widget.CardView;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import com.jashnasolutions.anuragamatrimony.HelperClass.BaseFragment;
import com.jashnasolutions.anuragamatrimony.HelperClass.FilePath;
import com.jashnasolutions.anuragamatrimony.HelperClass.ImageResize;
import com.jashnasolutions.anuragamatrimony.HelperClass.JSONParser;
import com.jashnasolutions.anuragamatrimony.LoginPackage.LoginActivity;
import com.jashnasolutions.anuragamatrimony.R;

import net.gotev.uploadservice.MultipartUploadRequest;

import java.io.IOException;
import java.util.UUID;

public class PostSuccessStoryFragment extends BaseFragment {


    private ProgressDialog pDialog;
    JSONParser jsonParserc = new JSONParser();
    private int PICK_IMAGE_REQUEST = 1;
    private static final int STORAGE_PERMISSION_CODE = 123;

    String ImageSizepath1;
    private Bitmap bitmap;
    private Uri filePath;
    TextView ed;
    String path =null;
    String messgess;
    private int finalHeight;
    private int finalWidth;
    ImageResize re_size = new ImageResize();
    Button buttonChoose,buttonUpload;
    ImageView imageViewbit;
    EditText txtbrideid,txtgroomid,txtmessage;
    String brideid,groomid,message;

    public PostSuccessStoryFragment() {
    }
    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        final View rootView = inflater.inflate(R.layout.postsuccessstoryfragment, container, false);
//        try {
//            getActivity().setTitle("Submit Success Story");

        requestStoragePermission();
            TextView tsttitles =(TextView)rootView.findViewById(R.id.tsttitles);
            tsttitles.setText("Submit Success Story");
            tsttitles.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    getActivity().getSupportFragmentManager().popBackStack();
                }
            });
            ed =(TextView)rootView.findViewById(R.id.ed);
            buttonUpload = (Button)rootView.findViewById(R.id.buttonUpload);
            imageViewbit = (ImageView)rootView.findViewById(R.id.imageViewbit);
            txtbrideid =(EditText)rootView.findViewById(R.id.txtbrideid);
            txtgroomid =(EditText)rootView.findViewById(R.id.txtgroomid);
            txtmessage =(EditText)rootView.findViewById(R.id.txtmessage);
            imageViewbit.setVisibility(imageViewbit.GONE);

            buttonChoose =(Button)rootView.findViewById(R.id.buttonChoose);
            buttonChoose.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    showFileChooser();
                }
            });


            buttonUpload.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    brideid =txtbrideid.getText().toString().trim();
                    groomid =txtgroomid.getText().toString().trim();
                    message =txtmessage.getText().toString().trim();
                    if(brideid != null && !brideid.isEmpty()){
                        if(brideid != null && !brideid.isEmpty()){
                            String gate =  ed.getText().toString().trim();
                            if(gate != null && !gate.isEmpty()){
                                try {
                                    finalHeight =imageViewbit.getDrawable().getIntrinsicHeight();
                                    finalWidth =imageViewbit.getDrawable().getIntrinsicWidth();
                                    path =re_size.resizeAndCompressImageBeforeSend1(getActivity(), ImageSizepath1, "Image.jpg",finalHeight,finalWidth);
                                    uploadMultipart();
                                } catch (Exception e) {
                                    e.printStackTrace();
                                }
                            }else{
                                final BottomSheetDialog dialog = new BottomSheetDialog(getActivity());
                                dialog.setContentView(R.layout.bottomdialogbox);
                                dialog.setCancelable(true);
                                TextView txt_messges = (TextView) dialog.findViewById(R.id.txt_messges);
                                txt_messges.setText("Please choose a file to upload!");
                                CardView crdSubmit = (CardView) dialog.findViewById(R.id.declineButton);
                                crdSubmit.setOnClickListener(new View.OnClickListener() {
                                    @Override
                                    public void onClick(View view) {
                                        dialog.dismiss();
                                        txtgroomid.requestFocus();
                                    }
                                });
                                dialog.show();
                                //Toast.makeText(getActivity(),"Please choose a file to upload",Toast.LENGTH_LONG).show();
                            }

                        }else{
                            final BottomSheetDialog dialog = new BottomSheetDialog(getActivity());
                            dialog.setContentView(R.layout.bottomdialogbox);
                            dialog.setCancelable(true);
                            TextView txt_messges = (TextView) dialog.findViewById(R.id.txt_messges);
                            txt_messges.setText("Enter Groom Id!!");
                            CardView crdSubmit = (CardView) dialog.findViewById(R.id.declineButton);
                            crdSubmit.setOnClickListener(new View.OnClickListener() {
                                @Override
                                public void onClick(View view) {
                                    dialog.dismiss();
                                    txtgroomid.requestFocus();
                                }
                            });
                            dialog.show();
                        }
                    }else{
                        final BottomSheetDialog dialog = new BottomSheetDialog(getActivity());
                        dialog.setContentView(R.layout.bottomdialogbox);
                        dialog.setCancelable(true);
                        TextView txt_messges = (TextView) dialog.findViewById(R.id.txt_messges);
                        txt_messges.setText("Enter Brided Id!!");
                        CardView crdSubmit = (CardView) dialog.findViewById(R.id.declineButton);
                        crdSubmit.setOnClickListener(new View.OnClickListener() {
                            @Override
                            public void onClick(View view) {
                                dialog.dismiss();
                                txtbrideid.requestFocus();
                            }
                        });
                        dialog.show();
                    }

                }
            });


//        }catch (Exception ex){
//            ex.printStackTrace();
//        }
        return rootView;
    }

    private void showFileChooser() {
        Intent intent = new Intent();
        intent.setType("image/*");
        intent.setAction(Intent.ACTION_GET_CONTENT);
        startActivityForResult(Intent.createChooser(intent, "Select Picture"), PICK_IMAGE_REQUEST);
        imageViewbit.setVisibility(imageViewbit.VISIBLE);
    }
    @Override
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);

        if (requestCode == PICK_IMAGE_REQUEST && resultCode == getActivity().RESULT_OK && data != null && data.getData() != null) {
            filePath = data.getData();
            try {
                ImageSizepath1 = FilePath.getPath(getActivity(), filePath);
                String path1 = FilePath.getPath(getActivity(), filePath);
                bitmap = MediaStore.Images.Media.getBitmap(getActivity().getContentResolver(), filePath);
                imageViewbit.setImageBitmap(bitmap);
                String idStr = path1.substring(path1.lastIndexOf('/') + 1);
                String pdfName = idStr.replace("/", "");
                ed.setText(pdfName);
            } catch (IOException e) {
                e.printStackTrace();
            }
        }

    }
    public void uploadMultipart() {
        {
            if (path == null) {

                Toast.makeText(getActivity(), "Please move your .pdf file to internal storage and retry", Toast.LENGTH_LONG).show();
            } else {
                //Uploading code
                try {
                    pDialog = new ProgressDialog(getActivity());
                    pDialog.setMessage("Uploading, please wait...");
                    pDialog.setCancelable(false);
                    pDialog.show();


                    String url_view ="https://www.anuragamatrimony.com/json/pages/poststory.php";
                    String uploadId = UUID.randomUUID().toString();
                    new MultipartUploadRequest(getActivity(), uploadId, url_view)
                            .addFileToUpload(path, "commanpicture")
                            .addParameter("brideid", brideid)
                            .addParameter("groomid", groomid)
                            .addParameter("message", message)
                            .setMaxRetries(4)
                            .startUpload(); //Starting the upload

                    new Handler().postDelayed(new Runnable() {
                        @Override
                        public void run() {
                            if (pDialog.isShowing()) {
                                pDialog.dismiss();
                            }
                            ed.setText("");
                            imageViewbit.setVisibility(imageViewbit.GONE);
                            final BottomSheetDialog dialog = new BottomSheetDialog(getActivity());
                            dialog.setContentView(R.layout.bottomdialogbox);
                            dialog.setCancelable(true);
                            TextView txt_messges = (TextView) dialog.findViewById(R.id.txt_messges);
                            txt_messges.setText("Submit Success Story Successfully...!");
                            CardView crdSubmit =(CardView)dialog.findViewById(R.id.declineButton);
                            crdSubmit.setOnClickListener(new View.OnClickListener() {
                                @Override
                                public void onClick(View view) {
                                    dialog.dismiss();
                                    Intent intent1 = new Intent(getActivity(), LoginActivity.class);
                                    startActivity(intent1);
                                    getActivity().finish();
                                }
                            });
                            dialog.show();


                        }
                    }, 25000);

                } catch (Exception exc) {
                    getActivity().finish();
                }
            }
        }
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
    private void requestStoragePermission() {
        if (ContextCompat.checkSelfPermission(getActivity(), Manifest.permission.READ_EXTERNAL_STORAGE) == PackageManager.PERMISSION_GRANTED)
            return;

        if (ActivityCompat.shouldShowRequestPermissionRationale(getActivity(), Manifest.permission.READ_EXTERNAL_STORAGE)) {

        }
        ActivityCompat.requestPermissions(getActivity(), new String[]{Manifest.permission.READ_EXTERNAL_STORAGE}, STORAGE_PERMISSION_CODE);
    }

    @Override
    public void onRequestPermissionsResult(int requestCode, @NonNull String[] permissions, @NonNull int[] grantResults) {


        if (requestCode == STORAGE_PERMISSION_CODE) {

            if (grantResults.length > 0 && grantResults[0] == PackageManager.PERMISSION_GRANTED) {
                Toast.makeText(getActivity(), "Permission granted now you can read the storage", Toast.LENGTH_LONG).show();
            } else {
                Toast.makeText(getActivity(), "Oops you just denied the permission", Toast.LENGTH_LONG).show();
            }
        }
    }
}