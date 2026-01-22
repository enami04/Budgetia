import 'package:flutter/material.dart';
// import 'core/widgets/bottom_nav.dart';
import 'package:frontend/core/widgets/bottom_nav.dart';


void main() {
  runApp(const BudgetiaApp());
}

class BudgetiaApp extends StatelessWidget {
  const BudgetiaApp({super.key});

  @override
  Widget build(BuildContext context) {
    return MaterialApp(
      title: 'Budgetia',
      debugShowCheckedModeBanner: false,
      theme: ThemeData(
        colorScheme: ColorScheme.fromSeed(seedColor: Colors.green),
        useMaterial3: true,
      ),
      home:  BottomNav(),
    );
  }
}







