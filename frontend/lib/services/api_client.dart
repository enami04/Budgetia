import 'dart:convert';
import 'package:http/http.dart' as http;

class ApiClient {
  static const String baseUrl = "http://localhost:8083/api";

  static Future<http.Response> post(
    String path,
    Map<String, dynamic> body,
  ) async {
    final uri = Uri.parse("$baseUrl$path");

    return await http.post(
      uri,
      headers: {
        "Content-Type": "application/json",
      },
      body: jsonEncode(body),
    );
  }
}
