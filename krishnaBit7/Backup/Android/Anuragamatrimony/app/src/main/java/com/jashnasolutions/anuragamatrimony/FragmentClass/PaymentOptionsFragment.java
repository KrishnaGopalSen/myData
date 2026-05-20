package com.jashnasolutions.anuragamatrimony.FragmentClass;


import android.graphics.Color;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.WebView;
import android.widget.TextView;

import com.jashnasolutions.anuragamatrimony.HelperClass.BaseFragment;
import com.jashnasolutions.anuragamatrimony.R;

public class PaymentOptionsFragment extends BaseFragment {

   private WebView webView1,webView2,webView3;

    public PaymentOptionsFragment() {
    }
    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        final View rootView = inflater.inflate(R.layout.paymentsfragment, container, false);
        try {
            getActivity().setTitle("Payment Options");
            TextView tsttitles =(TextView)rootView.findViewById(R.id.tsttitles);
            tsttitles.setText("Payment Options");
            tsttitles.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    getActivity().getSupportFragmentManager().popBackStack();
                }
            });
            webView1 =(WebView)rootView.findViewById(R.id.webView1);
            webView2 =(WebView)rootView.findViewById(R.id.webView2);
            webView3 =(WebView)rootView.findViewById(R.id.webView3);



            webView1.setBackgroundColor(Color.TRANSPARENT);
            String htmlText = " %s ";
            String myData = "<p style='text-align: justify;'> <b>" + "Current Account Number &nbsp;:&nbsp;54021256594" + "</b>"
                    +"<br><b>" + "Account Name &nbsp;:&nbsp;Millenium Services" + "</b>"
                    +"<br><b>" + "IFSCI  &nbsp;:&nbsp;SBIN0040014" + "</b>"
                    +"<br><b>" + "Branch Name  &nbsp;:&nbsp;Basavanagudi" + "</b>"
                    +"<br>" + "Alternatively, you can also make Electronics Funds Transfer (EFT) or NEFT via your online banking interface. " + "</p>";
            webView1.loadData(String.format(htmlText, myData), "text/html", "utf-8");

            webView2.setBackgroundColor(Color.TRANSPARENT);
            String htmlText1 = " %s ";
            String myData1 = "<p style='text-align: justify;'>"
                    +"<br>" + "You can make payment by sending personal cheque / demand draft in favour of MILLENIUM SERVICES payable @ Bangalore"
                    +"<br>" + "Courier the instrument to Millenium Services, 3448, 4th Main, Shastri Nagar, Bangalore - 560028 :"
                    +"<br>" + "Please Write your Login ID No and Phone No. behind the Cheque / Demand Draft</p>";
            webView2.loadData(String.format(htmlText1, myData1), "text/html", "utf-8");

            webView3.setBackgroundColor(Color.TRANSPARENT);
            String htmlText3 = " %s ";
            String myData3 = "<p style='text-align: justify;'>"
                    +"<br><b>" + "You can also make cash payment at Bangalore, Mysore & Hubli Centres."+"</b>"
                    +"<br><br><b>" + "Anuraga Matrimony"+"</b>"
                    +"<br><b>" + "No.619/A, 4th Cross, 5th Main,"+"</b>"
                    +"<br><b>" + "Hanumanthnagar, Bangalore."+"</b>"
                    +"<br><b>" + "Ph : 8105626363"+"</b>"
                    +"<br><b>" + "Working Hours : 10 AM to 7.30 PM"+"</b>"
                    +"<br><b>" + "&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;(Sunday Holiday)"+"</b>"
                    +"<br><br><b>" + "Anuraga Matrimony"+"</b>"
                    +"<br><b>" + "No.35, 1st Cross, (18th Main), Kamakshi"+"</b>"
                    +"<br><b>" + "Hospital Road, Saraswathipuram Mysore."+"</b>"
                    +"<br><b>" + "Ph.No - 8277246431"+"</b>"
                    +"<br><b>" + "Working Hours : 11 AM to 1.30 PM"+"</b>"
                    +"<br><b>" + "&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;(Sunday Holiday)"+"</b>"
                    +"<br><br><b>" + "Anuraga Matrimony"+"</b>"
                    +"<br><b>" + "79, 2nd Floor, Satellite Complex,"+"</b>"
                    +"<br><b>" + "Koppikar Road, Hubli."+"</b>"
                    +"<br><b>" + "Ph.No - 8105624636"+"</b>"
                    +"<br><br><b>" + "Please notify us after remitting the payment with the details of the amount, branch of deposit and the " +
                    "service you paid for. We will verify the payment online and the orders will be executed accordingly."+"</b></p>";
            webView3.loadData(String.format(htmlText3, myData3), "text/html", "utf-8");







        }catch (Exception ex){
            ex.printStackTrace();
        }
        return rootView;
    }


}
