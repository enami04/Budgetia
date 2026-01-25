import 'dart:convert';
import 'package:http/http.dart' as http;
import '../models/transaction_model.dart';

class ApiService {
  static const String baseUrl = "http://localhost:8080";

  // ===============================
  // GET TRANSACTIONS (JWT ONLY)
  // ===============================
  static Future<List<TransactionModel>> fetchTransactions(String jwt) async {
    final res = await http.get(
      Uri.parse("$baseUrl/api/transactions"),
      headers: {
        "Authorization": "Bearer $jwt",
        "Content-Type": "application/json",
      },
    );

    if (res.statusCode == 200) {
      final List data = jsonDecode(res.body);
      return data.map((e) => TransactionModel.fromJson(e)).toList();
    } else {
      throw Exception("Erreur chargement transactions (${res.statusCode})");
    }
  }

  // ===============================
  // CREATE TRANSACTION (JWT ONLY)
  // ===============================
  static Future<void> createTransaction(
    String jwt,
    Map<String, dynamic> body,
  ) async {
    final res = await http.post(
      Uri.parse("$baseUrl/api/transactions"),
      headers: {
        "Authorization": "Bearer $jwt",
        "Content-Type": "application/json",
      },
      body: jsonEncode(body),
    );

    if (res.statusCode != 200 && res.statusCode != 201) {
      throw Exception("Erreur création transaction (${res.statusCode})");
    }
  }

  //delete trx
  static Future<void> deleteTransaction(String jwt, String id) async {
  await http.delete(
    Uri.parse("$baseUrl/api/transactions/$id"),
    headers: {
      "Authorization": "Bearer $jwt",
      "Content-Type": "application/json",
    },
  );
}

}









// import 'dart:convert';
// import 'package:http/http.dart' as http;
// import '../models/transaction_model.dart';

// class ApiService {
//   static const String baseUrl = "http://localhost:8080";

//   /// 🔄 GET /api/transactions?userId=...
//   static Future<List<TransactionModel>> fetchTransactions(
//     String jwt,
//     String userId,
//   ) async {
//     final response = await http.get(
//       Uri.parse("$baseUrl/api/transactions?userId=$userId"),
//       headers: {
//         "Authorization": "Bearer $jwt",
//         "Content-Type": "application/json",
//       },
//     );

//     if (response.statusCode == 200) {
//       final List list = jsonDecode(response.body);
//       return list
//           .map((e) => TransactionModel.fromJson(e))
//           .toList();
//     } else {
//       throw Exception(
//         "Erreur chargement transactions (${response.statusCode})",
//       );
//     }
//   }

//   /// ➕ POST /api/transactions
//   static Future<void> createTransaction(
//     String jwt,
//     Map<String, dynamic> body,
//   ) async {
//     final response = await http.post(
//       Uri.parse("$baseUrl/api/transactions"),
//       headers: {
//         "Authorization": "Bearer $jwt",
//         "Content-Type": "application/json",
//       },
//       body: jsonEncode(body),
//     );

//     if (response.statusCode != 200 &&
//         response.statusCode != 201) {
//       throw Exception(
//         "Erreur création transaction (${response.statusCode})",
//       );
//     }
//   }
// }







