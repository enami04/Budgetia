class Recurrence {
  final String frequency;
  final String startDate;
  final int? dayOfMonth;
  final String? dayOfWeek;

  Recurrence({
    required this.frequency,
    required this.startDate,
    this.dayOfMonth,
    this.dayOfWeek,
  });

  Map<String, dynamic> toJson() {
    return {
      "frequency": frequency,
      "startDate": startDate,
      "dayOfMonth": dayOfMonth,
      "dayOfWeek": dayOfWeek,
    };
  }
}
