class TransactionModel {
  final String id;
  final String userId;
  final String type;
  final double amount;
  final String date;
  final String category;
  final String? description;
  final bool isRecurrent;
  final String? recurrenceId;

  TransactionModel({
    required this.id,
    required this.userId,
    required this.type,
    required this.amount,
    required this.date,
    required this.category,
    this.description,
    required this.isRecurrent,
    this.recurrenceId,
  });

  factory TransactionModel.fromJson(Map<String, dynamic> json) {
    return TransactionModel(
      id: json['id'],
      userId: json['userId'],
      type: json['type'],
      amount: (json['amount'] as num).toDouble(),
      date: json['date'],
      category: json['category'],
      description: json['description'],
      isRecurrent: json['isRecurrent'] ?? false,
      recurrenceId: json['recurrenceId'],
    );
  }

  Map<String, dynamic> toJson() {
    return {
      "userId": userId,
      "type": type,
      "amount": amount,
      "date": date,
      "category": category,
      "description": description,
      "isRecurrent": isRecurrent,
      "recurrenceId": recurrenceId,
    };
  }
}
