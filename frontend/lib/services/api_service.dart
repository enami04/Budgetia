import 'dart:convert';
import 'package:http/http.dart' as http;
import '../models/transaction.dart';

class ApiService {
  static const String baseUrl = "http://localhost:8083";

  static Future<List<TransactionModel>> fetchTransactions() async {
    final response =
        await http.get(Uri.parse("$baseUrl/api/transactions"));

    if (response.statusCode == 200) {
      final List data = jsonDecode(response.body);

      return data
          .map((json) => TransactionModel.fromJson(json))
          .toList();
    } else {
      throw Exception("Erreur chargement transactions");
    }
  }
}









// import 'dart:convert';
// import 'package:http/http.dart' as http;
// import '../models/transaction.dart';

// class ApiService {
//   static const String baseUrl = 'http://localhost:8083/api/transactions';

//   // 🔹 GET all transactions
//   static Future<List<TransactionModel>> fetchTransactions() async {
//     final response = await http.get(Uri.parse(baseUrl));

//     if (response.statusCode == 200) {
//       final List<dynamic> jsonList = jsonDecode(response.body);
//       return jsonList
//           .map((json) => TransactionModel.fromJson(json))
//           .toList();
//     } else {
//       throw Exception('Erreur lors du chargement des transactions');
//     }
//   }

//   // 🔹 POST create transaction
//   static Future<void> createTransaction(
//       Map<String, dynamic> body) async {
//     final response = await http.post(
//       Uri.parse(baseUrl),
//       headers: {'Content-Type': 'application/json'},
//       body: jsonEncode(body),
//     );

//     if (response.statusCode != 200 && response.statusCode != 201) {
//       throw Exception('Erreur lors de la création de la transaction');
//     }
//   }
// }








