import 'package:flutter/material.dart';

class DashboardPage extends StatelessWidget {
  const DashboardPage({super.key});

  @override
  Widget build(BuildContext context) {
    return Scaffold(
      appBar: AppBar(title: const Text('Dashboard')),
      body: Column(
        children: [
          // 📅 Calendar / période
          Padding(
            padding: const EdgeInsets.all(12),
            child: Row(
              children: [
                Icon(Icons.calendar_month),
                const SizedBox(width: 8),
                Text("Janvier 2026"),
                const Spacer(),
                Icon(Icons.filter_list)
              ],
            ),
          ),

          // 💰 Résumé
          Card(
            margin: const EdgeInsets.all(12),
            child: ListTile(
              title: const Text("Solde"),
              trailing: Text(
                "+1200 €",
                style: TextStyle(
                  fontSize: 22,
                  color: Colors.green,
                ),
              ),
            ),
          ),

          // 📊 Placeholder Graph
          Expanded(
            child: Center(
              child: Text(
                "Graphiques & statistiques ici",
                style: TextStyle(color: Colors.grey),
              ),
            ),
          ),
        ],
      ),
    );
  }
}
