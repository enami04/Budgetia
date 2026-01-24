import 'package:flutter/material.dart';
import '../../services/api_service.dart';
import '../../models/transaction_model.dart';
import 'add_transaction_page.dart';

class TransactionsPage extends StatefulWidget {
  final String jwt;

  const TransactionsPage({super.key, required this.jwt});

  @override
  State<TransactionsPage> createState() => _TransactionsPageState();
}

class _TransactionsPageState extends State<TransactionsPage> {
  late Future<List<TransactionModel>> future;

  @override
  void initState() {
    super.initState();
    future = ApiService.fetchTransactions(widget.jwt);
  }

  @override
  Widget build(BuildContext context) {
    return Scaffold(
      floatingActionButton: FloatingActionButton(
        onPressed: () async {
          await Navigator.push(
            context,
            MaterialPageRoute(
              builder: (_) => AddTransactionPage(jwt: widget.jwt),
            ),
          );
          setState(() {
            future = ApiService.fetchTransactions(widget.jwt);
          });
        },
        child: const Icon(Icons.add),
      ),
      body: FutureBuilder<List<TransactionModel>>(
        future: future,
        builder: (context, snapshot) {
          if (snapshot.connectionState == ConnectionState.waiting) {
            return const Center(child: CircularProgressIndicator());
          }
          if (snapshot.hasError) {
            return Center(child: Text("Erreur : ${snapshot.error}"));
          }

          final transactions = snapshot.data ?? [];

          if (transactions.isEmpty) {
            return const Center(child: Text("Aucune transaction"));
          }

          return RefreshIndicator(
            onRefresh: () async {
              setState(() {
                future = ApiService.fetchTransactions(widget.jwt);
              });
            },
            child: ListView.builder(
              itemCount: transactions.length,
              itemBuilder: (context, index) {
                final t = transactions[index];
                return Card(
                  margin: const EdgeInsets.symmetric(horizontal: 12, vertical: 6),
                  child: ListTile(
                    title: Text(t.category),
                    subtitle: Text(t.date),
                    trailing: Text(
                      "${t.amount} €",
                      style: TextStyle(
                        color: t.type == "EXPENSE"
                            ? Colors.red
                            : Colors.green,
                        fontWeight: FontWeight.bold,
                      ),
                    ),
                  ),
                );
              },
            ),
          );
        },
      ),
    );
  }
}









// import 'package:flutter/material.dart';
// import '../../models/transaction_model.dart';
// import '../../services/api_service.dart';

// class TransactionsPage extends StatefulWidget {
//   final String jwt;
//   final String userId;

//   const TransactionsPage({
//     super.key,
//     required this.jwt,
//     required this.userId,
//   });

//   @override
//   State<TransactionsPage> createState() =>
//       _TransactionsPageState();
// }

// class _TransactionsPageState extends State<TransactionsPage> {
//   late Future<List<TransactionModel>> future;

//   @override
//   void initState() {
//     super.initState();
//     future = ApiService.fetchTransactions(
//       widget.jwt,
//       widget.userId,
//     );
//   }

//   @override
//   Widget build(BuildContext context) {
//     return FutureBuilder<List<TransactionModel>>(
//       future: future,
//       builder: (context, snapshot) {
//         if (snapshot.connectionState ==
//             ConnectionState.waiting) {
//           return const Center(
//               child: CircularProgressIndicator());
//         }

//         if (snapshot.hasError) {
//           return Center(
//             child: Text("Erreur : ${snapshot.error}"),
//           );
//         }

//         final transactions = snapshot.data ?? [];

//         if (transactions.isEmpty) {
//           return const Center(
//             child: Text("Aucune transaction"),
//           );
//         }

//         return ListView.builder(
//           itemCount: transactions.length,
//           itemBuilder: (context, index) {
//             final t = transactions[index];
//             return Card(
//               margin: const EdgeInsets.all(8),
//               child: ListTile(
//                 title: Text(t.category),
//                 subtitle: Text(t.date),
//                 trailing: Text(
//                   "${t.amount} €",
//                   style: TextStyle(
//                     color: t.type == "INCOME"
//                         ? Colors.green
//                         : Colors.red,
//                     fontWeight: FontWeight.bold,
//                   ),
//                 ),
//               ),
//             );
//           },
//         );
//       },
//     );
//   }
// }







