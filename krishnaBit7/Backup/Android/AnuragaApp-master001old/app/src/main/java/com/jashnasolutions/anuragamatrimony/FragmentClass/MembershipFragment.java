package com.jashnasolutions.anuragamatrimony.FragmentClass;


import android.graphics.Color;
import android.os.Bundle;
import androidx.cardview.widget.CardView;
import android.text.Html;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.WebView;
import android.widget.TextView;

import com.jashnasolutions.anuragamatrimony.HelperClass.BaseFragment;
import com.jashnasolutions.anuragamatrimony.R;

public class MembershipFragment extends BaseFragment {

    private WebView webView1,webView2,webView3,webView4;
    private TextView viewsilver,viewGOLD,viewPlatinium,paysilver,payGolds,payplatim;
    private CardView cardviewsilver,cardviewGold,cardviewPlatinium,cardviewFree;
    public MembershipFragment() {
    }
    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        final View rootView = inflater.inflate(R.layout.membershipfragment, container, false);
        try {
            getActivity().setTitle("Membership");
            TextView tsttitles =(TextView)rootView.findViewById(R.id.tsttitles);
            tsttitles.setText("Membership");
            tsttitles.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    getActivity().getSupportFragmentManager().popBackStack();
                }
            });
            webView1 =(WebView)rootView.findViewById(R.id.webView1);
            webView2 =(WebView)rootView.findViewById(R.id.webView2);
            webView3 =(WebView)rootView.findViewById(R.id.webView3);
            webView4 =(WebView)rootView.findViewById(R.id.webView4);
            viewsilver =(TextView)rootView.findViewById(R.id.viewsilver);
            viewGOLD =(TextView)rootView.findViewById(R.id.viewGOLD);
            viewPlatinium =(TextView)rootView.findViewById(R.id.viewPlatinium);
            paysilver =(TextView)rootView.findViewById(R.id.paysilver);
            payGolds =(TextView)rootView.findViewById(R.id.payGolds);
            payplatim =(TextView)rootView.findViewById(R.id.payplatim);
            cardviewsilver =(CardView)rootView.findViewById(R.id.cardviewsilver);
            cardviewGold =(CardView)rootView.findViewById(R.id.cardviewGold);
            cardviewPlatinium =(CardView)rootView.findViewById(R.id.cardviewPlatinium);
            cardviewFree=(CardView)rootView.findViewById(R.id.cardviewFree);
            cardviewsilver.setVisibility(cardviewsilver.GONE);
            cardviewGold.setVisibility(cardviewGold.GONE);
            cardviewPlatinium.setVisibility(cardviewPlatinium.GONE);
            cardviewFree.setVisibility(cardviewFree.VISIBLE);




            webView1.setBackgroundColor(Color.TRANSPARENT);
            String htmlText = " %s ";
            String myData =
                    "<p style='text-align: justify;'> "+
                    "*&nbsp; Profile Registration & Management.<br>"+
                            "*&nbsp; Upload your Photograph & Horoscope.<br>"+
                            "*&nbsp; Building profile and Selecting of<br>&nbsp;&nbsp;&nbsp;&nbsp;photographs.<br>"+
                            "*&nbsp; Use various options to Search Suitable<br>&nbsp;&nbsp;&nbsp;&nbsp;Profiles.<br>"+
                            "*&nbsp; Personal Filtering options with matching<br>&nbsp;&nbsp;&nbsp;&nbsp;Gotra and Star.<br>"+
                            "*&nbsp; Shortlist & Manage Suitable Profiles.<br>"+
                            "*&nbsp; Express Interest to other Members.<br>"+
                            "*&nbsp; Profile Display to other Suitable Members.<br>"+
                            "*&nbsp; Receive Interest from other Members.<br>"+
                            "*&nbsp; Accept or Decline Interests received from<br>&nbsp;&nbsp;&nbsp;&nbsp;members.<br>"+
                            "*&nbsp; Access to Verified Phone Numbers and<br>&nbsp;&nbsp;&nbsp;&nbsp;other contact details.<br>"+
                            "*&nbsp; Send and Receive Personalized Messages.<br>"+
                            "*&nbsp; Personalised Match making Service.<br>"+
                            "*&nbsp; Profile reference to other members.<br>"+
                            "*&nbsp; Meeting Co-ordination among families.<br>"+
                            "*&nbsp; Free Suggestion and Guidance.<br>"+
                            "*&nbsp; Compulsory Counselling to Brides,<br>&nbsp;&nbsp;&nbsp;&nbsp;Bridegrooms, Parents /Guardians.<br></p>";
            webView1.loadData(String.format(htmlText, myData), "text/html", "utf-8");

            TextView txtviews =(TextView)rootView.findViewById(R.id.txtviews);
            String mat = "Please discuss with us on <b><font color=#E20101> 8105626363 </font></b> before option this package. " ;
            txtviews.setText(Html.fromHtml(mat));

            webView2.setBackgroundColor(Color.TRANSPARENT);
            String htmlText1 = " %s ";
            String myData1 =
                    "<p style='text-align: justify;'> "+
                            "*&nbsp; Profile Registration & Management.<br>"+
                            "*&nbsp; Upload your Photograph & Horoscope.<br>"+
                            "*&nbsp; Use various options to Search Suitable<br>&nbsp;&nbsp;&nbsp;&nbsp;Profiles.<br>"+
                            "*&nbsp; Personal Filtering options with matching<br>&nbsp;&nbsp;&nbsp;&nbsp;Gotra and Star.<br>"+
                            "*&nbsp; Shortlist & Manage Suitable Profiles.<br>"+
                            "*&nbsp; Express Interest to other Members.<br>"+
                            "*&nbsp; Profile Display to other Suitable Members.<br>"+
                            "*&nbsp; Receive Interest from other Members.<br>"+
                            "*&nbsp; Accept or Decline Interests received from<br>&nbsp;&nbsp;&nbsp;&nbsp;members.<br>"+
                            "*&nbsp; Access to Verified Phone Numbers and<br>&nbsp;&nbsp;&nbsp;&nbsp;other contact details.<br>"+
                            "*&nbsp; Send and Receive Personalized Messages.<br>"+
                            "*&nbsp; Free Suggestion and Guidance.<br>"+
                            "*&nbsp; Free Counselling to Brides, Bridegrooms,<br>&nbsp;&nbsp;&nbsp;&nbsp;Parents /Guardians.<br></p>";
            webView2.loadData(String.format(htmlText1, myData1), "text/html", "utf-8");

            webView3.setBackgroundColor(Color.TRANSPARENT);
            String htmlText2 = " %s ";
            String myData2 =
                    "<p style='text-align: justify;'> "+
                            "*&nbsp; Profile Registration & Management.<br>"+
                            "*&nbsp; Upload your Photograph & Horoscope.<br>"+
                            "*&nbsp; Use various options to Search Suitable<br>&nbsp;&nbsp;&nbsp;&nbsp;Profiles.<br>"+
                            "*&nbsp; Personal Filtering options with matching<br>&nbsp;&nbsp;&nbsp;&nbsp;Gotra and Star.<br>"+
                            "*&nbsp; Shortlist & Manage Suitable Profiles.<br>"+
                            "*&nbsp; Express Interest to other Members.<br>"+
                            "*&nbsp; Profile Display to other Suitable Members.<br>"+
                            "*&nbsp; Receive Interest from other Members.<br>"+
                            "*&nbsp; Accept or Decline Interests received from<br>&nbsp;&nbsp;&nbsp;&nbsp;members.<br>"+
                            "*&nbsp; Access to Verified Phone Numbers and<br>&nbsp;&nbsp;&nbsp;&nbsp;other contact details.<br>"+
                            "*&nbsp; Send and Receive Personalized Messages.<br>"+
                            "*&nbsp; Free Suggestion and Guidance.<br>"+
                            "*&nbsp; Free Counselling to Brides, Bridegrooms,<br>&nbsp;&nbsp;&nbsp;&nbsp;Parents /Guardians.<br></p>";
            webView3.loadData(String.format(htmlText2, myData2), "text/html", "utf-8");

            webView4.setBackgroundColor(Color.TRANSPARENT);
            String htmlText3 = " %s ";
            String myData3 =
                    "<p style='text-align: justify;'> "+
                            "*&nbsp; Profile Registration & Management.<br>"+
                            "*&nbsp; Upload your Photograph & Horoscope.<br>"+
                            "*&nbsp; Use various options to Search Suitable<br>&nbsp;&nbsp;&nbsp;&nbsp;Profiles.<br>"+
                            "*&nbsp; Personal Filtering options with matching<br>&nbsp;&nbsp;&nbsp;&nbsp;Gotra and Star.<br>"+
                            "*&nbsp; Shortlist & Manage Suitable Profiles.<br>"+
                            "*&nbsp; Express Interest to other Members.<br>"+
                            "*&nbsp; Profile Display to other Suitable Members.<br>"+
                            "*&nbsp; Receive Interest from other Members.<br>"+
                            "*&nbsp; Accept or Decline Interests received from<br>&nbsp;&nbsp;&nbsp;&nbsp;members.<br>"+
                            "*&nbsp; Free Suggestion and Guidance.<br>"+
                            "*&nbsp; Free Counselling to Brides, Bridegrooms,<br>&nbsp;&nbsp;&nbsp;&nbsp;Parents /Guardians.<br></p>";

                    webView4.loadData(String.format(htmlText3, myData3), "text/html", "utf-8");

            paysilver.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    getActivity().getSupportFragmentManager().popBackStack();
                }
            });
            payGolds.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    getActivity().getSupportFragmentManager().popBackStack();
                }
            });
            payplatim.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    getActivity().getSupportFragmentManager().popBackStack();
                }
            });

            viewsilver.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    cardviewsilver.setVisibility(cardviewsilver.VISIBLE);
                    cardviewGold.setVisibility(cardviewGold.GONE);
                    cardviewPlatinium.setVisibility(cardviewPlatinium.GONE);
                    cardviewFree.setVisibility(cardviewFree.GONE);
                }
            });

            viewGOLD.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    cardviewsilver.setVisibility(cardviewsilver.GONE);
                    cardviewGold.setVisibility(cardviewGold.VISIBLE);
                    cardviewPlatinium.setVisibility(cardviewPlatinium.GONE);
                    cardviewFree.setVisibility(cardviewFree.GONE);
                }
            });
            viewPlatinium.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    cardviewsilver.setVisibility(cardviewsilver.GONE);
                    cardviewGold.setVisibility(cardviewGold.GONE);
                    cardviewPlatinium.setVisibility(cardviewPlatinium.VISIBLE);
                    cardviewFree.setVisibility(cardviewFree.GONE);
                }
            });




        }catch (Exception ex){
            ex.printStackTrace();
        }
        return rootView;
    }


}
