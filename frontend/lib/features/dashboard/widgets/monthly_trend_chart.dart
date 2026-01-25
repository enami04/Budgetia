import 'package:flutter/material.dart';

class MonthlyTrendChart extends StatelessWidget {
  final List<dynamic> data;

  const MonthlyTrendChart({super.key, required this.data});

  @override
  Widget build(BuildContext context) {
    return Card(
      child: Column(
        children: [
          const Padding(
            padding: EdgeInsets.all(12),
            child: Text("Tendances mensuelles",
                style: TextStyle(fontWeight: FontWeight.bold)),
          ),
          ...data.map((e) => ListTile(
                title: Text(e["periodLabel"]),
                subtitle: Text(
                    "Revenus: ${e["income"]} € | Dépenses: ${e["expense"]} €"),
              )),
        ],
      ),
    );
  }
}
