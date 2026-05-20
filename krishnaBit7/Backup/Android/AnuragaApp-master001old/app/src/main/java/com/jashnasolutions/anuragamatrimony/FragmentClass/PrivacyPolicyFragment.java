package com.jashnasolutions.anuragamatrimony.FragmentClass;


import android.annotation.SuppressLint;
import android.app.ProgressDialog;
import android.graphics.Color;
import android.os.AsyncTask;
import android.os.Bundle;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.WebView;
import android.widget.TextView;

import com.jashnasolutions.anuragamatrimony.HelperClass.BaseFragment;
import com.jashnasolutions.anuragamatrimony.HelperClass.HttpHandler;
import com.jashnasolutions.anuragamatrimony.R;

import org.json.JSONArray;
import org.json.JSONObject;

public class PrivacyPolicyFragment extends BaseFragment {

    private WebView webView1;
    private String htmlContent;
    private ProgressDialog progressDialog;

    public PrivacyPolicyFragment() {
    }
    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        final View rootView = inflater.inflate(R.layout.aboutusfragment01, container, false);
        try {
            getActivity().setTitle("Privacy Policy");
            TextView tsttitles =(TextView)rootView.findViewById(R.id.tsttitles);
            tsttitles.setText("Privacy Policy");
            tsttitles.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    getActivity().getSupportFragmentManager().popBackStack();
                }
            });

            webView1 =(WebView)rootView.findViewById(R.id.webView1);
            webView1.setBackgroundColor(Color.TRANSPARENT);
            //            static data removed and dynamic linked added for this 20-jun-24==>Starts
//            String htmlText = " %s ";
//            String myData = "<p style='text-align: justify;'> <br>M/s Millenium Services, Bangalore owns and manages the online website anuragamatrimony.com hereinafter referred as ‘Anuraga Matrimony’. We respect the privacy of every user / member and we strive to protect the privacy for each one of them.<br>" +
//                    "<br>With a view to offer most enriching and holistic internet experience to it's users Anuraga Matrimony offers a vast repository of Online Sites and variety of community services. The information about the user as collected by Anuraga Matrimony is: (a) information supplied by users and (b) information automatically tracked while navigation (Information)." +
//                    "<br><br><b>" + "By using Anuraga Matrimony’s website or its services, you agree with the terms and condition and the privacy policy in which you consent to collection, storage, and use of the personal information you provide (including any changes thereto as provided by you) for any of the services that we offer. " + "</b>" +
//                    "<br><br> "+"USER INFORMATION" +
//                    "<br>To avail certain sites / services on our websites, users are required to provide certain information for the registration  process namely:- a) your name, b) e-mail address, c) sex, d) age, e) PIN code, f) credit card or debit card details g) medical records and history h) sexual orientation,        i) biometric information, j) password etc., and / or your occupation, interests, and the like.. The Information as supplied by the users enables us to improve our sites and provide you the most user-friendly experience. If you establish a credit account with us to pay the fees we charge, some additional information, including a billing address, a credit card number and a credit card expiration date and tracking information from checks or money orders is collected." +
//                    "<br><br>All required information is service dependent and Anuraga Matrimony may use the above said User information to, maintain, protect, and improve its services (including advertising services) and for developing new services." +
//                    "<br><br>Such information will not be considered as sensitive if it is freely available and accessible in the public domain or is furnished under the Right to Information Act, 2005 or any other law for the time being in force." +
//                    "<br><br><b>"+"COOKIES" +"</b>"+
//                    "<br><br>To improve the responsiveness of the sites for our users, we may use \"cookies\", or similar electronic tools to collect information to assign each visitor a unique, random number as a User Identification (User ID) to understand the user's individual interests using the Identified Computer. Unless you voluntarily identify yourself (through registration, for example), we will have no way of knowing who you are, even if we assign a cookie to your computer. The only personal information a cookie can contain is information you supply (an example of this is when you ask for our Personalised Horoscope). A cookie cannot read data off your hard drive. Our advertisers may also assign their own cookies to your browser (if you click on their ads), process that we do not control." +
//                    "<br><br>Our web servers automatically collect limited information about your computer's connection to the Internet, including your IP address, when you visit our site. (Your IP address is a number that lets computers attached to the Internet know where to send you data -- such as the web pages you view.) Your IP address does not identify you personally. We use this information to deliver our web pages to you upon request, to tailor our site to the interests of our users, to measure traffic within our site and let advertisers know the geographic locations from where our visitors come." +
//                    "<br><br><b>"+"LINK TO THIRD PARTY SITES" +"</b>"+
//                    "<br><br>Anuraga Matrimony includes links to other websites. Such sites are governed by their respective privacy policies, which are beyond our control. Once you leave our servers (you can tell where you are by checking the URL in the location bar on your browser), use of any information you provide is governed by the privacy policy of the operator of the site that you are visiting. That policy may differ from ours. If you can't find the privacy policy of any of these sites via a link from the site's homepage, you should contact the site directly for more information." +
//                    "<br><br>When we present information to our advertisers -- to help them understand our audience and confirm the value of advertising on our website -- it is usually in the form of aggregated statistics on traffic to various pages within our site. When you register with Anuraga Matrimony, we contact you from time to time about updation of your content to provide the users such features that we believe may benefit you." +
//                    "<br><br><b>"+"INFORMATION SHARING" +"</b>"+
//                    "<br><br>Anuraga Matrimony shares the sensitive personal information to any third party without obtaining the prior consent of the User in the following limited circumstances:" +
//                    "<br><br>a) When it is requested or required by law or by any court or governmental agency or authority to disclose, for the purpose of verification of identity, or for the prevention, detection, investigation including cyber incidents, or for prosecution and punishment of offences. These disclosures are made in good faith and belief that such disclosure is reasonably necessary for enforcing these Terms; for complying with the applicable laws and regulations." +
//                    "<br><br>b) Anuraga Matrimony proposes to share such information within its group companies and officers and employees of such group companies for the purpose of processing personal information on its behalf. We also ensure that these recipients of such information agree to process such information based on our instructions and in compliance with this Privacy Policy and any other appropriate confidentiality and security measures." +
//                    "<br><br>Anuraga Matrimony does not sell, rent, or loan any identifiable information at the individual level regarding its customers to any third party. Any information you give us is held with the utmost care and security. We are also bound to cooperate fully should a situation arise where we are required by law or legal process to provide information about a customer." +
//                    "<br><br><b>"+"ACCESSING AND UPDATING PERSONAL INFORMATION" +"</b>"+
//                    "<br><br>When you use Anuraga Matrimony’s websites, we make good faith efforts to provide you, as and when requested by you, with access to your personal information and shall further ensure that any personal information or sensitive personal data or information found to be inaccurate or deficient shall be corrected or amended as feasible, subject to any requirement for such personal information or sensitive personal data or information to be retained by law or for legitimate business purposes. We ask individual users to identify themselves and the information requested to be accessed, corrected or removed before processing such requests, and we may decline to process requests that are unreasonably repetitive or systematic, require disproportionate technical effort, jeopardize the privacy of others, or would be extremely impractical (for instance, requests concerning information residing on backup tapes), or for which access is not otherwise required. In any case where we provide information access and correction, we perform this service free of charge, except if doing so would require a disproportionate effort. Because of the way we maintain certain services, after you delete your information, residual copies may take a period of time before they are deleted from our active servers and may remain in our backup systems." +
//                    "<br><br><b>"+"INFORMATION SECURITY" +"</b>"+
//                    "<br><br>We take appropriate security measures to protect against unauthorized access to or unauthorized alteration, disclosure or destruction of data. These include internal reviews of our data collection, storage and processing practices and security measures, including appropriate encryption and physical security measures to guard against unauthorized access to systems where we store personal data." +
//                    "<br><br>All information gathered on Anuraga Matrimony is securely stored within the controlled database. The database is stored on servers secured behind a firewall; access to the servers is password-protected and is strictly limited. However, as effective as our security measures are, no security system is impenetrable. We cannot guarantee the security of our database, nor can we guarantee that information you supply will not be intercepted while being transmitted to us over the Internet. And, of course, any information you include in a posting to the discussion areas is available to anyone with Internet access. However the internet is an ever evolving medium. We may change our privacy policy from time to time to incorporate necessary future changes. Of course, our use of any information we gather will always be consistent with the policy under which the information was collected, regardless of what the new policy may be." +
//                    "<br><br>We use third-party advertising companies to serve ads when you visit our Web site. These companies may use information (not including your name, address, email address or telephone number) about your visits to this and other Web sites in order to provide advertisements about goods and services of interest to you." +
//                    "<br><br><b>"+"Grievance Redressal :" +"</b>"+
//                    "<br><br>Any complaints, abuse or concerns with regards to content and or comment or breach of these terms shall be immediately informed to the designated grievance officer as mentioned below via in writing or through email signed with the electronic signature to help@anuragamatrimony.com" +
//                    "<br><br><b>"+"Millenium Services" +"</b>"+
//                    "<br><b>"+"No.3448, 4th Main, Shastrinagar, Bangalore 560028." +"</b>"+
//                    "<br><br>We request you to please provide the following information in your complaint:-" +
//                    "<br><br>1). A physical or electronic signature of a person authorized to act on behalf of the copyright owner for the purposes of the complaint." +
//                    "<br><br>2). Identification of the copyrighted work claimed to have been infringed." +
//                    "<br><br>3). Identification of the material on our website that is claimed to be infringing or to be the subject of infringing activity." +
//                    "<br><br>4). The address, telephone number or e-mail address of the complaining party." +
//                    "<br><br>5). A statement that the complaining party has a good-faith belief that use of the material in the manner complained of is not authorized by the copyright owner, its agent or the law." +
//                    "<br><br>6). A statement, under penalty of perjury, that the information in the notice of copyright infringement is accurate, and that the complaining party is authorized to act on behalf of the owner of the right that is allegedly infringed." +
//                    "<br><br><b>"+"Unsubscription of  Membership" +"</b>"+
//                    "<br><br>The members are requested to login to the relevant pages for unsubscription and select the option of unsubscribe / delete membership or send us mail from your email-Id (registered in your profile) to us to do so." +
//                    "<br><br><b> Notice</b><br><br></p>";
//            webView1.loadData(String.format(htmlText, myData), "text/html", "utf-8");
//            old code commented till here==>20-jun-24

//            New code
            new get_data().execute();
//Ends..

        }catch (Exception ex){
            ex.printStackTrace();
        }
        return rootView;
    }
    //            New code==>Strats
    private class get_data extends AsyncTask<Void, Void, Void> {
        @Override
        protected void onPreExecute() {
            super.onPreExecute();
            progressDialog = new ProgressDialog(context);
            progressDialog.setMessage("Loading...");
            progressDialog.setIndeterminate(false);
            progressDialog.show();
        }

        @Override
        protected Void doInBackground(Void... voids) {
            try {

                HttpHandler sh = new HttpHandler();
                String url_01 = "https://www.anuragamatrimony.com/json/pages/getsupportpages.php?pagename=privacy";
                String jsonStr = sh.makeServiceCall(url_01);
                Log.d("CreateResponse", jsonStr.toString());
                JSONObject jsonObj = new JSONObject(jsonStr);
                if (jsonObj != null) {
//                    JSONObject jsonObject = new JSONObject(jsonObj);
                    JSONArray pageContentArray = jsonObj.getJSONArray("pagecontent");
                    StringBuilder htmlContentBuilder = new StringBuilder();
                    for (int i = 0; i < pageContentArray.length(); i++) {
                        JSONObject contentObject = pageContentArray.getJSONObject(i);
                        String content = contentObject.getString("content");
                        // Decode the HTML entities
                        content = android.text.Html.fromHtml(content).toString();
                        htmlContentBuilder.append(content);
                    }
                    htmlContent = htmlContentBuilder.toString();
                }
            } catch (Exception e) {
                e.printStackTrace();
                progressDialog.dismiss();
            }
            return null;
        }

        @SuppressLint("NewApi")
        protected void onPostExecute(Void aVoid) {
            super.onPostExecute(aVoid);
            progressDialog.dismiss();
            webView1.getSettings().setJavaScriptEnabled(true);
            webView1.loadDataWithBaseURL(null, htmlContent, "text/html", "UTF-8", null);

        }
    }
//Ends...

}
