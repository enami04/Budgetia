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
  double amount = 0;
  String category = "";
  String description = "";
  String type = "EXPENSE";

  void submit() async {
    if (!_formKey.currentState!.validate()) return;
    _formKey.currentState!.save();

    final body = {
      "type": type,
      "amount": amount,
      "date": DateTime.now().toIso8601String(),
      "category": category,
      "description": description,
      "isRecurrent": false,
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
              DropdownButtonFormField(
                value: type,
                items: const [
                  DropdownMenuItem(value: "EXPENSE", child: Text("Dépense")),
                  DropdownMenuItem(value: "INCOME", child: Text("Revenu")),
                ],
                onChanged: (v) => type = v!,
                decoration: const InputDecoration(labelText: "Type"),
              ),
              TextFormField(
                decoration: const InputDecoration(labelText: "Montant"),
                keyboardType: TextInputType.number,
                onSaved: (v) => amount = double.parse(v!),
              ),
              TextFormField(
                decoration: const InputDecoration(labelText: "Catégorie"),
                onSaved: (v) => category = v!,
              ),
              TextFormField(
                decoration: const InputDecoration(labelText: "Description"),
                onSaved: (v) => description = v ?? "",
              ),
              const SizedBox(height: 20),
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
//   final String userId;

//   const AddTransactionPage({
//     super.key,
//     required this.jwt,
//     required this.userId,
//   });

//   @override
//   State<AddTransactionPage> createState() =>
//       _AddTransactionPageState();
// }

// class _AddTransactionPageState
//     extends State<AddTransactionPage> {
//   final _formKey = GlobalKey<FormState>();

//   double amount = 0;
//   String category = "";
//   String description = "";
//   String type = "EXPENSE";

//   @override
//   Widget build(BuildContext context) {
//     return Scaffold(
//       appBar: AppBar(
//         title: const Text("Ajouter transaction"),
//       ),
//       body: Padding(
//         padding: const EdgeInsets.all(16),
//         child: Form(
//           key: _formKey,
//           child: ListView(
//             children: [
//               DropdownButtonFormField(
//                 value: type,
//                 items: const [
//                   DropdownMenuItem(
//                       value: "EXPENSE",
//                       child: Text("Dépense")),
//                   DropdownMenuItem(
//                       value: "INCOME",
//                       child: Text("Revenu")),
//                 ],
//                 onChanged: (v) => type = v!,
//                 decoration:
//                     const InputDecoration(labelText: "Type"),
//               ),
//               TextFormField(
//                 decoration:
//                     const InputDecoration(labelText: "Montant"),
//                 keyboardType: TextInputType.number,
//                 onSaved: (v) =>
//                     amount = double.tryParse(v ?? "0") ?? 0,
//               ),
//               TextFormField(
//                 decoration:
//                     const InputDecoration(labelText: "Catégorie"),
//                 onSaved: (v) => category = v ?? "",
//               ),
//               TextFormField(
//                 decoration:
//                     const InputDecoration(labelText: "Description"),
//                 onSaved: (v) => description = v ?? "",
//               ),
//               const SizedBox(height: 20),
//               ElevatedButton(
//                 onPressed: () async {
//                   _formKey.currentState?.save();

//                   await ApiService.createTransaction(
//                     widget.jwt,
//                     {
//                       "userId": widget.userId,
//                       "type": type,
//                       "amount": amount,
//                       "date": DateTime.now()
//                           .toIso8601String()
//                           .substring(0, 10),
//                       "category": category,
//                       "description": description,
//                       "isRecurrent": false,
//                     },
//                   );

//                   Navigator.pop(context);
//                 },
//                 child: const Text("Enregistrer"),
//               ),
//             ],
//           ),
//         ),
//       ),
//     );
//   }
// }







