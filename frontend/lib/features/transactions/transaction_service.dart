import '../../models/transaction.dart';
import '../../services/api_client.dart';

class TransactionService {
  static Future<bool> create(TransactionModel tx) async {
    final response = await ApiClient.post(
      "/transactions",
      tx.toJson(),
    );

    if (response.statusCode == 200 || response.statusCode == 201) {
      return true;
    } else {
      print("ERROR ${response.statusCode}");
      print(response.body);
      return false;
    }
  }
}
