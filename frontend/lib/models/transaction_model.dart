enum TransactionType { INCOME, EXPENSE }

class TransactionModel {
  final String id;
  final String userId;
  final TransactionType type;
  final double amount;
  final String date;
  final String category;
  final String description;
  final bool isRecurrent;
  final String? recurrenceId;

  TransactionModel({
    required this.id,
    required this.userId,
    required this.type,
    required this.amount,
    required this.date,
    required this.category,
    required this.description,
    required this.isRecurrent,
    this.recurrenceId,
  });

  bool get isExpense => type == TransactionType.EXPENSE;
  bool get isIncome => type == TransactionType.INCOME;

  factory TransactionModel.fromJson(Map<String, dynamic> json) {
    return TransactionModel(
      id: json['id'] ?? json['_id'],
      userId: json['userId'],
      type: TransactionType.values
          .firstWhere((e) => e.name == json['type']),
      amount: (json['amount'] as num).toDouble(),
      date: json['date'],
      category: json['category'],
      description: json['description'],
      isRecurrent: json['isRecurrent'] ?? false,
      recurrenceId: json['recurrenceId'],
    );
  }
}
