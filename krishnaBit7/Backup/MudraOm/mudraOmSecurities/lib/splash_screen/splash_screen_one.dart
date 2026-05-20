import 'dart:async';
import 'dart:convert';
import 'dart:io';
import 'package:flutter/material.dart';
import 'package:mudraom/screen/webviewhomepage.dart';
import '../utils/constants.dart';

class SplashScreenOne extends StatefulWidget {
  const SplashScreenOne({Key? key}) : super(key: key);

  @override
  State<SplashScreenOne> createState() => _SplashScreenOneState();
}

class _SplashScreenOneState extends State<SplashScreenOne> {
  String version = "1.0.0",buildNumber = "1";


  @override
  void initState() {
    new Timer(new Duration(seconds: 1), () {
      MaterialPageRoute route =
      MaterialPageRoute(builder: (context) => WebViewContainer());
      Navigator.of(context).push(route);
    });
    super.initState();
  }

  @override
  void dispose() {
    super.dispose();
  }

  @override
  Widget build(BuildContext context) {
    final size = MediaQuery.of(context).size;
    return Scaffold(
      body: LayoutBuilder(
        builder: (context, constraints) {
          if (constraints.maxWidth < 600) {
            return Container(
              color: primaryColor,
              child: Center(
                child: Column(
                  children: [
                    SizedBox(height: size.height / 4),
                    Container(
                      height: size.height / 4,
                      width: size.height / 4,
                      decoration: BoxDecoration(
                        color: primaryColor,
                        image: DecorationImage(
                          image: AssetImage(HardcodedImages.appLogo),
                          fit: BoxFit.cover,
                        ),
                        borderRadius: BorderRadius.circular(10),
                      ),
                    ),
                    const Spacer(),
                    Column(
                      children: [
                        Text(
                          "",
                          style: TextStyle(color: Colors.white, fontSize: 13,
                                fontWeight:FontWeight.w500 ),
                        ),
                        Text(
                          "© mudraom.com, All rights reserved",
                          style: TextStyle(color: Colors.white, fontSize: 10,fontWeight:FontWeight.w500 ),
                          ),
                      ],
                    ),
                    SizedBox(height: 12),
                  ],
                ),
              ),
            );
          } else {
            return Container(
              color: primaryColor,
              child: Center(
                child: Column(
                  children: [
                    SizedBox(height: size.height / 4),
                    Container(
                      height: size.height / 4,
                      width: size.height / 4,
                      decoration: BoxDecoration(
                        color: primaryColor,
                        image: DecorationImage(
                          image: AssetImage(HardcodedImages.appLogo),
                          fit: BoxFit.cover,
                        ),
                        borderRadius: BorderRadius.circular(10),
                      ),
                    ),
                    const Spacer(),
                    Column(
                      children: [
                        Text("",
                          style: TextStyle(color: Colors.white, fontSize: 22,
                                fontWeight:FontWeight.w500 ),
                        ),
                        Text(
                          "© mudraom.com, All rights reserved",
                          style: TextStyle(color: Colors.white, fontSize: 20,fontWeight:FontWeight.w500 ),
                          ),
                      ],
                    ),
                    SizedBox(height: 20),
                  ],
                ),
              ),
            );
          }
        },
      ),
     );
  }
}



