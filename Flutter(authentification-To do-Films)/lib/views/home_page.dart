import 'package:flutter/material.dart';

import '../models/user.dart';
import 'app_drawer.dart';
import 'movies_page.dart';
import 'todo_page.dart';
import 'welcome_page.dart';

class HomePage extends StatefulWidget {
  final User user;
  final VoidCallback onLogout;

  const HomePage({super.key, required this.user, required this.onLogout});

  @override
  State<HomePage> createState() => _HomePageState();
}

class _HomePageState extends State<HomePage> {
  int _selectedIndex = 0;

  final List<String> _titles = const ['Accueil', 'Movies App', 'To Do List'];

  void _selectPage(int index) {
    setState(() {
      _selectedIndex = index;
    });
  }

  @override
  Widget build(BuildContext context) {
    return Scaffold(
      appBar: AppBar(title: Text(_titles[_selectedIndex])),
      drawer: AppDrawer(
        user: widget.user,
        selectedIndex: _selectedIndex,
        onSelectPage: _selectPage,
        onLogout: widget.onLogout,
      ),

      body: IndexedStack(
        index: _selectedIndex,
        children: [
          const WelcomePage(),
          const MoviesPage(),
          TodoPage(user: widget.user),
        ],
      ),
    );
  }
}
