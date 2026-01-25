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

  Future<void> refresh() async {
    setState(() {
      future = ApiService.fetchTransactions(widget.jwt);
    });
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
          refresh();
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
            onRefresh: refresh,
            child: ListView.builder(
              itemCount: transactions.length,
              itemBuilder: (context, index) {
                final t = transactions[index];

                return Card(
                  margin:
                      const EdgeInsets.symmetric(horizontal: 12, vertical: 6),
                  child: ListTile(
                    title: Column(
                      crossAxisAlignment: CrossAxisAlignment.start,
                      children: [
                        Text(
                          t.category,
                          style:
                              const TextStyle(fontWeight: FontWeight.w600),
                        ),
                        if (t.description.isNotEmpty)
                          Text(
                            t.description,
                            style: TextStyle(
                              fontSize: 12,
                              color: Colors.grey.shade600,
                            ),
                          ),
                      ],
                    ),
                    subtitle: Text(t.date),
                    trailing: Row(
                      mainAxisSize: MainAxisSize.min,
                      children: [
                        if (t.isRecurrent)
                          IconButton(
                            icon: const Icon(Icons.autorenew,
                                color: Colors.deepPurple),
                            onPressed: () {
                              showDialog(
                                context: context,
                                builder: (_) => AlertDialog(
                                  title: const Text(
                                      "Transaction récurrente"),
                                  content: Text(
                                      // "récurrence : ${t.frequency ?? "N/A"}"),
                                      "ID récurrence : ${t.recurrenceId ?? "N/A"}"),
                                  actions: [
                                    TextButton(
                                      onPressed: () =>
                                          Navigator.pop(context),
                                      child: const Text("OK"),
                                    ),
                                  ],
                                ),
                              );
                            },
                          ),
                        Text(
                          "${t.isExpense ? "-" : "+"}${t.amount} €",
                          style: TextStyle(
                            color: t.isExpense
                                ? Colors.red
                                : Colors.green,
                            fontWeight: FontWeight.bold,
                          ),
                        ),
                        IconButton(
                          icon: const Icon(Icons.delete_outline),
                          onPressed: () async {
                            await ApiService.deleteTransaction(
                                widget.jwt, t.id);
                            refresh();
                          },
                        ),
                      ],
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
// import '../../services/api_service.dart';
// import '../../models/transaction_model.dart';
// import 'add_transaction_page.dart';

// class TransactionsPage extends StatefulWidget {
//   final String jwt;

//   const TransactionsPage({super.key, required this.jwt});

//   @override
//   State<TransactionsPage> createState() => _TransactionsPageState();
// }

// class _TransactionsPageState extends State<TransactionsPage> {
//   late Future<List<TransactionModel>> future;

//   @override
//   void initState() {
//     super.initState();
//     future = ApiService.fetchTransactions(widget.jwt);
//   }

//   @override
//   Widget build(BuildContext context) {
//     return Scaffold(
//       floatingActionButton: FloatingActionButton(
//         onPressed: () async {
//           await Navigator.push(
//             context,
//             MaterialPageRoute(
//               builder: (_) => AddTransactionPage(jwt: widget.jwt),
//             ),
//           );
//           setState(() {
//             future = ApiService.fetchTransactions(widget.jwt);
//           });
//         },
//         child: const Icon(Icons.add),
//       ),
//       body: FutureBuilder<List<TransactionModel>>(
//         future: future,
//         builder: (context, snapshot) {
//           if (snapshot.connectionState == ConnectionState.waiting) {
//             return const Center(child: CircularProgressIndicator());
//           }
//           if (snapshot.hasError) {
//             return Center(child: Text("Erreur : ${snapshot.error}"));
//           }

//           final transactions = snapshot.data ?? [];

//           if (transactions.isEmpty) {
//             return const Center(child: Text("Aucune transaction"));
//           }

//           return RefreshIndicator(
//             onRefresh: () async {
//               setState(() {
//                 future = ApiService.fetchTransactions(widget.jwt);
//               });
//             },
//             child: ListView.builder(
//               itemCount: transactions.length,
//               itemBuilder: (context, index) {
//                 final t = transactions[index];
//                 return Card(
//                   margin: const EdgeInsets.symmetric(horizontal: 12, vertical: 6),
//                   child: ListTile(
//                     title: Text(t.category),
//                     subtitle: Text(t.date),
//                     // trailing: Text(
//                     //   "${t.amount} €",
//                     //   style: TextStyle(
//                     //     color: t.type == "EXPENSE"
//                     //         ? Colors.red
//                     //         : Colors.green,
//                     //     fontWeight: FontWeight.bold,
//                     //   ),
//                     // ),
//                     trailing: Text(
//   "${t.type == TransactionType.EXPENSE ? "-" : "+"}${t.amount} €",
//   style: TextStyle(
//     color: t.type == TransactionType.EXPENSE
//         ? Colors.red
//         : Colors.green,
//     fontWeight: FontWeight.bold,
//     fontSize: 16,
//   ),
// ),


//                   ),
//                 );
//               },
//             ),
//           );
//         },
//       ),
//     );
//   }
// }






