import 'package:flutter/material.dart';
import '../../services/api_service.dart';

class AddTransactionPage extends StatefulWidget {
  const AddTransactionPage({super.key});

  @override
  State<AddTransactionPage> createState() => _AddTransactionPageState();
}

class _AddTransactionPageState extends State<AddTransactionPage> {
  final _formKey = GlobalKey<FormState>();

  double amount = 0;
  String category = "Food";
  String description = "";
  String type = "EXPENSE";

  void submit() async {
    if (!_formKey.currentState!.validate()) return;
    _formKey.currentState!.save();

    await ApiService.createTransaction({
      "userId": "U1",
      "type": type,
      "amount": amount,
      "date": DateTime.now().toIso8601String().substring(0, 10),
      "category": category,
      "description": description,
      "isRecurrent": false,
    });

    ScaffoldMessenger.of(context).showSnackBar(
      const SnackBar(content: Text("Transaction ajoutée")),
    );
  }

  @override
  Widget build(BuildContext context) {
    return Scaffold(
      appBar: AppBar(title: const Text("Ajouter une transaction")),
      body: Padding(
        padding: const EdgeInsets.all(16),
        child: Form(
          key: _formKey,
          child: Column(
            children: [
              TextFormField(
                decoration: const InputDecoration(labelText: "Montant"),
                keyboardType: TextInputType.number,
                onSaved: (v) => amount = double.parse(v!),
              ),
              TextFormField(
                decoration: const InputDecoration(labelText: "Catégorie"),
                initialValue: "Food",
                onSaved: (v) => category = v!,
              ),
              TextFormField(
                decoration: const InputDecoration(labelText: "Description"),
                onSaved: (v) => description = v ?? "",
              ),
              const SizedBox(height: 20),
              ElevatedButton(
                onPressed: submit,
                child: const Text("ENREGISTRER"),
              ),
            ],
          ),
        ),
      ),
    );
  }
}
