import 'package:flutter/material.dart';
import 'core/widgets/bottom_nav.dart';

void main() {
  runApp(const BudgetiaApp());
}

class BudgetiaApp extends StatelessWidget {
  const BudgetiaApp({super.key});

  @override
  Widget build(BuildContext context) {
    return MaterialApp(
      debugShowCheckedModeBanner: false,
      title: 'Budgetia',
      theme: ThemeData(
        primarySwatch: Colors.green,
      ),
      home: const MainNavigation(),
    );
  }
}
