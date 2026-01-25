import 'package:flutter/material.dart';

class SummaryCards extends StatelessWidget {
  final double income;
  final double expense;
  final double balance;

  const SummaryCards({
    super.key,
    required this.income,
    required this.expense,
    required this.balance,
  });

  @override
  Widget build(BuildContext context) {
    return Row(
      children: [
        _card("Revenus", income, Colors.green),
        _card("Dépenses", expense, Colors.red),
        _card("Solde", balance, balance >= 0 ? Colors.green : Colors.red),
      ],
    );
  }

  Widget _card(String title, double value, Color color) {
    return Expanded(
      child: Card(
        child: Padding(
          padding: const EdgeInsets.all(12),
          child: Column(
            children: [
              Text(title),
              const SizedBox(height: 6),
              Text(
                "${value.toStringAsFixed(2)} €",
                style: TextStyle(
                  fontSize: 18,
                  fontWeight: FontWeight.bold,
                  color: color,
                ),
              ),
            ],
          ),
        ),
      ),
    );
  }
}
