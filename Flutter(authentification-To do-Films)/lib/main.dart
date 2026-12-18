import 'package:flutter/material.dart';

import 'models/user.dart';
import 'views/home_page.dart';
import 'views/login_page.dart';

void main() {
  runApp(const MyApp());
}

class MyApp extends StatefulWidget {
  const MyApp({super.key});

  @override
  State<MyApp> createState() => _MyAppState();
}

class _MyAppState extends State<MyApp> {
  bool _isAuthenticated = false;
  User? _currentUser;

  void _login(User user) {
    setState(() {
      _currentUser = user;
      _isAuthenticated = true;
    });
  }

  void _logout() {
    setState(() {
      _currentUser = null;
      _isAuthenticated = false;
    });
  }

  @override
  Widget build(BuildContext context) {
    return MaterialApp(
      title: 'TP Flutter',
      debugShowCheckedModeBanner: false,
      theme: ThemeData(
        colorScheme: ColorScheme.fromSeed(seedColor: Colors.deepPurple),
        useMaterial3: true,
      ),
      home: _isAuthenticated
          ? HomePage(user: _currentUser!, onLogout: _logout)
          : LoginPage(onLogin: _login),
    );
  }
}
