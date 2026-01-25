import 'dart:convert';
import 'package:http/http.dart' as http;

class DashboardApi {
  static const String baseUrl = "http://localhost:8080/api/dashboard";

  // =====================================================
  // SUMMARY (filtré par mois)
  // =====================================================
  static Future<Map<String, dynamic>> getSummary(
    String jwt,
    int month,
  ) async {
    final res = await http.get(
      Uri.parse("$baseUrl/summary?month=$month"),
      headers: {
        "Authorization": "Bearer $jwt",
      },
    );

    if (res.statusCode != 200) {
      throw Exception("Erreur dashboard summary");
    }

    return jsonDecode(res.body);
  }

  // =====================================================
  // CATEGORY STATS (filtrées par mois)
  // =====================================================
  static Future<List<dynamic>> getCategoryStats(
    String jwt,
    int month,
  ) async {
    final res = await http.get(
      Uri.parse("$baseUrl/categories?month=$month"),
      headers: {
        "Authorization": "Bearer $jwt",
      },
    );

    if (res.statusCode != 200) {
      throw Exception("Erreur stats catégories");
    }

    return jsonDecode(res.body);
  }

  // =====================================================
  // MONTHLY TRENDS (GLOBAL, sans filtre)
  // =====================================================
  // static Future<List<dynamic>> getMonthlyTrends(String jwt) async {
  //   final res = await http.get(
  //     Uri.parse("$baseUrl/trends/monthly"),
  //     headers: {
  //       "Authorization": "Bearer $jwt",
  //     },
  //   );

  //   if (res.statusCode != 200) {
  //     throw Exception("Erreur tendances mensuelles");
  //   }

  //   return jsonDecode(res.body);
  // }
}









// import 'dart:convert';
// import 'package:http/http.dart' as http;

// class DashboardApi {
//   static const String baseUrl = "http://localhost:8080/api/dashboard";

//   // ===== SUMMARY =====
//   static Future<Map<String, dynamic>> getSummary(
//     String jwt,
//     String period,
//   ) async {
//     final res = await http.get(
//       Uri.parse("$baseUrl/summary?period=$period"),
//       headers: {
//         "Authorization": "Bearer $jwt",
//       },
//     );

//     if (res.statusCode != 200) {
//       throw Exception("Erreur dashboard summary");
//     }

//     return jsonDecode(res.body);
//   }

//   // ===== CATEGORY STATS =====
//   static Future<List<dynamic>> getCategoryStats(String jwt) async {
//     final res = await http.get(
//       Uri.parse("$baseUrl/categories"),
//       headers: {
//         "Authorization": "Bearer $jwt",
//       },
//     );

//     if (res.statusCode != 200) {
//       throw Exception("Erreur stats catégories");
//     }

//     return jsonDecode(res.body);
//   }

//   // ===== MONTHLY TRENDS =====
//   static Future<List<dynamic>> getMonthlyTrends(String jwt) async {
//     final res = await http.get(
//       Uri.parse("$baseUrl/trends/monthly"),
//       headers: {
//         "Authorization": "Bearer $jwt",
//       },
//     );

//     if (res.statusCode != 200) {
//       throw Exception("Erreur tendances mensuelles");
//     }

//     return jsonDecode(res.body);
//   }
// }






