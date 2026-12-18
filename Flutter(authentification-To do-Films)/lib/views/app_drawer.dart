import 'package:flutter/material.dart';

import '../models/user.dart';

class AppDrawer extends StatelessWidget {
  final User user;
  final int selectedIndex;
  final void Function(int index) onSelectPage;
  final VoidCallback onLogout;

  const AppDrawer({
    super.key,
    required this.user,
    required this.selectedIndex,
    required this.onSelectPage,
    required this.onLogout,
  });

  @override
  Widget build(BuildContext context) {
    return Drawer(
      child: ListView(
        padding: EdgeInsets.zero,
        children: [
          UserAccountsDrawerHeader(
            accountName: Text(user.name),
            accountEmail: Text(user.email),
            currentAccountPicture: CircleAvatar(
              backgroundColor: Colors.white,
              child: Text(
                user.getInitials(),
                style: const TextStyle(fontSize: 28),
              ),
            ),
          ),

          ListTile(
            leading: const Icon(Icons.home),
            title: const Text('Accueil'),
            selected: selectedIndex == 0,
            onTap: () {
              Navigator.pop(context);
              onSelectPage(0);
            },
          ),

          ListTile(
            leading: const Icon(Icons.movie),
            title: const Text('Films'),
            selected: selectedIndex == 1,
            onTap: () {
              Navigator.pop(context);
              onSelectPage(1);
            },
          ),

          ListTile(
            leading: const Icon(Icons.checklist),
            title: const Text('To Do List'),
            selected: selectedIndex == 2,
            onTap: () {
              Navigator.pop(context);
              onSelectPage(2);
            },
          ),
          const Divider(),

          ListTile(
            leading: const Icon(Icons.logout),
            title: const Text('Logout'),
            onTap: () {
              Navigator.pop(context);
              onLogout();
            },
          ),
        ],
      ),
    );
  }
}
