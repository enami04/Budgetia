import 'package:flutter/material.dart';
import '../../services/api_service.dart';

class AddTransactionPage extends StatefulWidget {
  final String jwt;

  const AddTransactionPage({super.key, required this.jwt});

  @override
  State<AddTransactionPage> createState() => _AddTransactionPageState();
}

class _AddTransactionPageState extends State<AddTransactionPage> {
  final _formKey = GlobalKey<FormState>();

  // Transaction
  String type = "EXPENSE";
  double amount = 0;
  String category = "";
  String description = "";

  // Recurrence
  bool isRecurrent = false;
  String frequency = "MONTH";
  DateTime startDate = DateTime.now();
  DateTime? endDate;
  int? occurrencesCount;
  int? dayOfMonth;
  String? dayOfWeek;

  void submit() async {
    if (!_formKey.currentState!.validate()) return;
    _formKey.currentState!.save();

    final body = {
      "type": type,
      "amount": amount,
      "date": startDate.toIso8601String(),
      "category": category,
      "description": description,
      "isRecurrent": isRecurrent,
      if (isRecurrent)
        "recurrence": {
          "frequency": frequency,
          "startDate": startDate.toIso8601String(),
          "endDate": endDate?.toIso8601String(),
          "occurrencesCount": occurrencesCount,
          "dayOfMonth": dayOfMonth,
          "dayOfWeek": dayOfWeek,
        }
    };

    await ApiService.createTransaction(widget.jwt, body);
    Navigator.pop(context);
  }

  @override
  Widget build(BuildContext context) {
    return Scaffold(
      appBar: AppBar(title: const Text("Nouvelle transaction")),
      body: Padding(
        padding: const EdgeInsets.all(16),
        child: Form(
          key: _formKey,
          child: ListView(
            children: [

              /// TYPE
              DropdownButtonFormField(
                value: type,
                items: const [
                  DropdownMenuItem(value: "EXPENSE", child: Text("Dépense")),
                  DropdownMenuItem(value: "INCOME", child: Text("Revenu")),
                ],
                onChanged: (v) => setState(() => type = v!),
                decoration: const InputDecoration(labelText: "Type"),
              ),

              /// MONTANT
              TextFormField(
                decoration: const InputDecoration(labelText: "Montant"),
                keyboardType: TextInputType.number,
                validator: (v) => v == null || v.isEmpty ? "Requis" : null,
                onSaved: (v) => amount = double.parse(v!),
              ),

              /// CATÉGORIE
              TextFormField(
                decoration: const InputDecoration(labelText: "Catégorie"),
                validator: (v) => v == null || v.isEmpty ? "Requis" : null,
                onSaved: (v) => category = v!,
              ),

              /// DESCRIPTION
              TextFormField(
                decoration: const InputDecoration(labelText: "Description"),
                onSaved: (v) => description = v ?? "",
              ),

              const SizedBox(height: 16),

              /// RÉCURRENCE SWITCH
              SwitchListTile(
                title: const Text("Transaction récurrente"),
                value: isRecurrent,
                onChanged: (v) => setState(() => isRecurrent = v),
              ),

              /// RÉCURRENCE FIELDS
              if (isRecurrent) ...[

                DropdownButtonFormField(
                  value: frequency,
                  items: const [
                    DropdownMenuItem(value: "DAY", child: Text("Quotidienne")),
                    DropdownMenuItem(value: "WEEK", child: Text("Hebdomadaire")),
                    DropdownMenuItem(value: "MONTH", child: Text("Mensuelle")),
                    DropdownMenuItem(value: "YEAR", child: Text("Annuelle")),
                  ],
                  onChanged: (v) => setState(() => frequency = v!),
                  decoration: const InputDecoration(labelText: "Fréquence"),
                ),

                if (frequency == "MONTH")
                  TextFormField(
                    decoration: const InputDecoration(labelText: "Jour du mois (1–28)"),
                    keyboardType: TextInputType.number,
                    onSaved: (v) =>
                        dayOfMonth = v == null || v.isEmpty ? null : int.parse(v),
                  ),

                if (frequency == "WEEK")
                  DropdownButtonFormField(
                    value: dayOfWeek,
                    items: const [
                      DropdownMenuItem(value: "MONDAY", child: Text("Lundi")),
                      DropdownMenuItem(value: "TUESDAY", child: Text("Mardi")),
                      DropdownMenuItem(value: "WEDNESDAY", child: Text("Mercredi")),
                      DropdownMenuItem(value: "THURSDAY", child: Text("Jeudi")),
                      DropdownMenuItem(value: "FRIDAY", child: Text("Vendredi")),
                      DropdownMenuItem(value: "SATURDAY", child: Text("Samedi")),
                      DropdownMenuItem(value: "SUNDAY", child: Text("Dimanche")),
                    ],
                    onChanged: (v) => setState(() => dayOfWeek = v),
                    decoration: const InputDecoration(labelText: "Jour de la semaine"),
                  ),

                TextFormField(
                  decoration:
                      const InputDecoration(labelText: "Nombre d'occurrences (optionnel)"),
                  keyboardType: TextInputType.number,
                  onSaved: (v) => occurrencesCount =
                      v == null || v.isEmpty ? null : int.parse(v),
                ),
              ],

              const SizedBox(height: 24),

              ElevatedButton(
                onPressed: submit,
                child: const Text("Créer"),
              ),
            ],
          ),
        ),
      ),
    );
  }
}









// import 'package:flutter/material.dart';
// import '../../services/api_service.dart';

// class AddTransactionPage extends StatefulWidget {
//   final String jwt;

//   const AddTransactionPage({super.key, required this.jwt});

//   @override
//   State<AddTransactionPage> createState() => _AddTransactionPageState();
// }

// class _AddTransactionPageState extends State<AddTransactionPage> {
//   final _formKey = GlobalKey<FormState>();
//   double amount = 0;
//   String category = "";
//   String description = "";
//   String type = "EXPENSE";

//   void submit() async {
//     if (!_formKey.currentState!.validate()) return;
//     _formKey.currentState!.save();

//     final body = {
//       "type": type,
//       "amount": amount,
//       "date": DateTime.now().toIso8601String(),
//       "category": category,
//       "description": description,
//       "isRecurrent": false,
//     };

//     await ApiService.createTransaction(widget.jwt, body);
//     Navigator.pop(context);
//   }

//   @override
//   Widget build(BuildContext context) {
//     return Scaffold(
//       appBar: AppBar(title: const Text("Nouvelle transaction")),
//       body: Padding(
//         padding: const EdgeInsets.all(16),
//         child: Form(
//           key: _formKey,
//           child: ListView(
//             children: [
//               DropdownButtonFormField(
//                 value: type,
//                 items: const [
//                   DropdownMenuItem(value: "EXPENSE", child: Text("Dépense")),
//                   DropdownMenuItem(value: "INCOME", child: Text("Revenu")),
//                 ],
//                 onChanged: (v) => type = v!,
//                 decoration: const InputDecoration(labelText: "Type"),
//               ),
//               TextFormField(
//                 decoration: const InputDecoration(labelText: "Montant"),
//                 keyboardType: TextInputType.number,
//                 onSaved: (v) => amount = double.parse(v!),
//               ),
//               TextFormField(
//                 decoration: const InputDecoration(labelText: "Catégorie"),
//                 onSaved: (v) => category = v!,
//               ),
//               TextFormField(
//                 decoration: const InputDecoration(labelText: "Description"),
//                 onSaved: (v) => description = v ?? "",
//               ),
//               const SizedBox(height: 20),
//               ElevatedButton(
//                 onPressed: submit,
//                 child: const Text("Créer"),
//               ),
//             ],
//           ),
//         ),
//       ),
//     );
//   }
// }








