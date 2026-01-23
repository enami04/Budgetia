import 'package:flutter/material.dart';

class DashboardPage extends StatelessWidget {
  final String jwt;
  const DashboardPage({super.key, required this.jwt});

  @override
  Widget build(BuildContext context) {
    return Scaffold(
      appBar: AppBar(title: const Text("Dashboard")),
      body: Center(
        child: Column(
          mainAxisAlignment: MainAxisAlignment.center,
          children: [
            const Text("Bienvenue sur le Dashboard 🎉",
                style: TextStyle(fontSize: 24, fontWeight: FontWeight.bold)),
            const SizedBox(height: 20),
            Text("Votre JWT : $jwt",
                style: const TextStyle(fontSize: 14, color: Colors.grey)),
            const SizedBox(height: 20),
            ElevatedButton(
              onPressed: () => Navigator.pushReplacementNamed(context, "/"),
              child: const Text("Déconnexion"),
            ),
          ],
        ),
      ),
    );
  }
}
