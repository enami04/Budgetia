import 'package:flutter/material.dart';

class CategoryChart extends StatelessWidget {
  final List<dynamic> data;

  const CategoryChart({super.key, required this.data});

  @override
  Widget build(BuildContext context) {
    return Card(
      child: Column(
        children: [
          const Padding(
            padding: EdgeInsets.all(12),
            child: Text("Dépenses par catégorie",
                style: TextStyle(fontWeight: FontWeight.bold)),
          ),
          ...data.map((e) => ListTile(
                title: Text(e["category"]),
                trailing: Text(
                    "${e["percentage"].toStringAsFixed(1)} %"),
              )),
        ],
      ),
    );
  }
}
