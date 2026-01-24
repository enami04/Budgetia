enum RecurrenceType { INCOME, EXPENSE }
enum Frequency { DAY, WEEK, MONTH, YEAR }

class RecurrenceModel {
  final String id;
  final String userId;
  final RecurrenceType type;
  final double amount;
  final String category;
  final Frequency frequency;
  final String startDate;
  final String? endDate;
  final int? occurrencesCount;
  final int? dayOfMonth;
  final String? dayOfWeek;

  RecurrenceModel({
    required this.id,
    required this.userId,
    required this.type,
    required this.amount,
    required this.category,
    required this.frequency,
    required this.startDate,
    this.endDate,
    this.occurrencesCount,
    this.dayOfMonth,
    this.dayOfWeek,
  });
}
