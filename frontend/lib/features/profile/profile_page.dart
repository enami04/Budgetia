import 'package:flutter/material.dart';

class ProfilePage extends StatelessWidget {
  final VoidCallback onLogout;

  const ProfilePage({
    super.key,
    required this.onLogout,
  });

  @override
  Widget build(BuildContext context) {
    return Padding(
      padding: const EdgeInsets.all(20),
      child: Column(
        crossAxisAlignment: CrossAxisAlignment.start,
        children: [
          const Text(
            "Profil",
            style: TextStyle(fontSize: 22, fontWeight: FontWeight.bold),
          ),

          const SizedBox(height: 20),

          const ListTile(
            leading: Icon(Icons.person),
            title: Text("Utilisateur connecté"),
          ),

          const Spacer(),

          ElevatedButton.icon(
            style: ElevatedButton.styleFrom(
              backgroundColor: Colors.redAccent,
              minimumSize: const Size(double.infinity, 48),
            ),
            icon: const Icon(Icons.logout),
            label: const Text("Déconnexion"),
            onPressed: onLogout,
          ),
        ],
      ),
    );
  }
}









// import 'package:flutter/material.dart';
// import 'package:shared_preferences/shared_preferences.dart';

// class ProfilePage extends StatefulWidget {
//   const ProfilePage({super.key});

//   @override
//   State<ProfilePage> createState() => _ProfilePageState();
// }

// class _ProfilePageState extends State<ProfilePage> {
//   bool darkMode = false;

//   @override
//   void initState() {
//     super.initState();
//     _loadTheme();
//   }

//   Future<void> _loadTheme() async {
//     final prefs = await SharedPreferences.getInstance();
//     setState(() {
//       darkMode = prefs.getBool("darkMode") ?? false;
//     });
//   }

//   Future<void> _toggleTheme(bool value) async {
//     final prefs = await SharedPreferences.getInstance();
//     await prefs.setBool("darkMode", value);

//     setState(() {
//       darkMode = value;
//     });
//   }

//   void _logout() {
//     Navigator.pushReplacementNamed(context, "/");
//   }

//   @override
//   Widget build(BuildContext context) {
//     return Scaffold(
//       body: Padding(
//         padding: const EdgeInsets.all(20),
//         child: Column(
//           crossAxisAlignment: CrossAxisAlignment.start,
//           children: [
//             const Text(
//               "Bienvenue test1 !",
//               style: TextStyle(fontSize: 22, fontWeight: FontWeight.bold),
//             ),

//             const SizedBox(height: 30),

//             SwitchListTile(
//               title: const Text("Mode sombre"),
//               secondary: const Icon(Icons.dark_mode),
//               value: darkMode,
//               onChanged: _toggleTheme,
//             ),

//             const Spacer(),

//             ElevatedButton.icon(
//               style: ElevatedButton.styleFrom(
//                 backgroundColor: Colors.redAccent,
//                 minimumSize: const Size(double.infinity, 48),
//               ),
//               icon: const Icon(Icons.logout),
//               label: const Text("Déconnexion"),
//               onPressed: _logout,
//             ),
//           ],
//         ),
//       ),
//     );
//   }
// }
