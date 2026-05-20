import 'dart:io';

import 'package:connectivity_plus/connectivity_plus.dart';
import 'package:flutter/material.dart';



const primaryColor = Color(0xFF014CDA);
const primaryColor01 = Color(0xFF014CDA);
const titleColors = Color(0xFF1A1A1A);
const textColors = Color(0xFF525252);
const textColors1 = Color(0xFF333232);
const textColors5 = Color(0xFF333232);
const secondaryColor8 = Color(0xFFECEBEB);
const secondaryColor3 = Color(0xFFDADADA);
const secondaryColor1 = Color(0xFFE2396C);
const secondaryColor2 = Color(0xFFFBFBFB);
const secondaryWhite = Color(0xFFFFFFFF);
const secondaryColor4 = Color(0xFF989696);
const secondaryColor5 = Color(0xFFD2D1D1);
const secondaryColor6 = Color(0xFFFAE2E9);
const secondaryColor7 = Color(0xFFBD0438);
const ratingColor = Color(0xFFFFB03A);
const categoryColor1 = Color(0xFFFCF3D7);
const categoryColor2 = Color(0xFFDCF7E3);
const iconColors = Color(0xFF595858);
const iconColors2 = Color(0xFF7E7D7D);
const primaryColor2 = Color(0xFFD9F6C0);
const primaryGreen = Color(0xFF11A105);
const primaryBlue = Color(0xDD23BFDA);

const primaryColor11 = Color(0xFFE090DE);
const primaryColor21 = Color(0xFFC97DC7);
const primaryColor31 = Color(0xFFC06FBE);



 const double padding =10;
 const double padding1 =5;
 const double avatarRadius =45;
 const double avatar_Radius =15;

class HardcodedImages {
  static String appLogo = 'assets/icon/icon.png';
}



extension StringExtension on String {
  String capitalize() {
    return "${this[0].toUpperCase()}${this.substring(1).toLowerCase()}";
  }
}

extension StringCasingExtension on String {
  String toCapitalized() => length > 0 ?'${this[0].toUpperCase()}${substring(1).toLowerCase()}':'';
  String toTitleCase() => replaceAll(RegExp(' +'), ' ').split(' ').map((str) => str.toCapitalized()).join(' ');
}


Future<bool?> isInternet() async {
  bool? internetData = false;
  var connectivityResult = await Connectivity().checkConnectivity();
  if (connectivityResult == ConnectivityResult.none) {
    debugPrint("No internet connection.");
    internetData = false;
  } else {
    debugPrint("Internet is available.");
    bool online = await isOnline();
    if (online) {
      internetData = true;
      debugPrint("✅ Internet is available");
    } else {
      internetData = false;
      debugPrint("🚫 Network available but no internet access");
    }
  }
  return internetData;
}
Future<bool> isOnline() async {
  try {
    final result = await InternetAddress.lookup('google.com');
    return result.isNotEmpty && result[0].rawAddress.isNotEmpty;
  } on SocketException catch (_) {
    return false;
  }
}
