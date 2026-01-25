// import 'package:flutter/material.dart';

// import '../../services/dashboard_api.dart';
// import '../transactions/transactions_page.dart';
// import '../profile/profile_page.dart';

// import 'widgets/summary_cards.dart';
// import 'widgets/category_chart.dart';
// import 'widgets/monthly_trend_chart.dart';

// class DashboardPage extends StatefulWidget {
//   final String jwt;
//   final String userId;

//   const DashboardPage({
//     super.key,
//     required this.jwt,
//     required this.userId,
//   });

//   @override
//   State<DashboardPage> createState() => _DashboardPageState();
// }

// class _DashboardPageState extends State<DashboardPage> {
//   int _currentIndex = 0;

//   // ===== Dashboard state =====
//   String selectedPeriod = "MONTH";

//   late Future<Map<String, dynamic>> summary;
//   late Future<List<dynamic>> categories;
//   late Future<List<dynamic>> trends;

//   @override
//   void initState() {
//     super.initState();
//     _loadDashboard();
//   }

//   void _loadDashboard() {
//     summary =
//         DashboardApi.getSummary(widget.jwt, widget.userId, selectedPeriod);
//     categories =
//         DashboardApi.getCategoryStats(widget.jwt, widget.userId);
//     trends =
//         DashboardApi.getMonthlyTrends(widget.jwt, widget.userId);
//   }

//   @override
//   Widget build(BuildContext context) {
//     // ✅ index toujours valide (SANS modifier le state)
//     final int safeIndex = _currentIndex.clamp(0, 2);

//     return Scaffold(
//       appBar: AppBar(
//         title: Text(
//           safeIndex == 0
//               ? "Dashboard"
//               : safeIndex == 1
//                   ? "Transactions"
//                   : "Profil",
//         ),
//       ),

//       body: _buildBody(safeIndex),

//       bottomNavigationBar: BottomNavigationBar(
//         currentIndex: safeIndex,
//         onTap: (index) {
//           setState(() {
//             _currentIndex = index;
//           });
//         },
//         items: const [
//           BottomNavigationBarItem(
//             icon: Icon(Icons.dashboard),
//             label: "Dashboard",
//           ),
//           BottomNavigationBarItem(
//             icon: Icon(Icons.list_alt),
//             label: "Transactions",
//           ),
//           BottomNavigationBarItem(
//             icon: Icon(Icons.person),
//             label: "Profil",
//           ),
//         ],
//       ),
//     );
//   }

//   // =========================================================
//   // BODY SWITCH
//   // =========================================================
//   Widget _buildBody(int index) {
//     switch (index) {
//       case 0:
//         return _dashboardBody();
//       case 1:
//         return TransactionsPage(jwt: widget.jwt);
//       case 2:
//         return ProfilePage(
//           onLogout: () {
//             Navigator.pushReplacementNamed(context, "/");
//           },
//         );
//       default:
//         return const SizedBox();
//     }
//   }

//   // =========================================================
//   // DASHBOARD BODY
//   // =========================================================
//   Widget _dashboardBody() {
//     return RefreshIndicator(
//       onRefresh: () async {
//         setState(_loadDashboard);
//       },
//       child: ListView(
//         padding: const EdgeInsets.all(16),
//         children: [
//           // 📅 Filtre période (frontend only)
//           DropdownButton<String>(
//             value: selectedPeriod,
//             items: const [
//               DropdownMenuItem(value: "MONTH", child: Text("Mois")),
//               DropdownMenuItem(value: "YEAR", child: Text("Année")),
//             ],
//             onChanged: (v) {
//               setState(() {
//                 selectedPeriod = v!;
//                 _loadDashboard();
//               });
//             },
//           ),

//           const SizedBox(height: 16),

//           // 💰 SUMMARY
//           FutureBuilder<Map<String, dynamic>>(
//             future: summary,
//             builder: (context, snapshot) {
//               if (snapshot.connectionState ==
//                   ConnectionState.waiting) {
//                 return const Center(
//                     child: CircularProgressIndicator());
//               }

//               if (snapshot.hasError) {
//                 return Text(
//                   "Erreur dashboard : ${snapshot.error}",
//                   style: const TextStyle(color: Colors.red),
//                 );
//               }

//               final data = snapshot.data!;
//               return SummaryCards(
//                 income: data["totalIncome"].toDouble(),
//                 expense: data["totalExpense"].toDouble(),
//                 balance: data["balance"].toDouble(),
//               );
//             },
//           ),

//           const SizedBox(height: 24),

//           // 📊 CATEGORIES
//           FutureBuilder<List<dynamic>>(
//             future: categories,
//             builder: (context, snapshot) {
//               if (!snapshot.hasData) return const SizedBox();
//               return CategoryChart(data: snapshot.data!);
//             },
//           ),

//           const SizedBox(height: 24),

//           // 📈 TRENDS
//           FutureBuilder<List<dynamic>>(
//             future: trends,
//             builder: (context, snapshot) {
//               if (!snapshot.hasData) return const SizedBox();
//               return MonthlyTrendChart(data: snapshot.data!);
//             },
//           ),

//           const SizedBox(height: 40),
//         ],
//       ),
//     );
//   }
// }







import 'package:flutter/material.dart';

import '../../services/dashboard_api.dart';
import '../transactions/transactions_page.dart';
import '../profile/profile_page.dart';

import 'widgets/summary_cards.dart';
import 'widgets/category_chart.dart';
// import 'widgets/monthly_trend_chart.dart';

class DashboardPage extends StatefulWidget {
  final String jwt;

  const DashboardPage({
    super.key,
    required this.jwt,
  });

  @override
  State<DashboardPage> createState() => _DashboardPageState();
}

class _DashboardPageState extends State<DashboardPage> {
  int _currentIndex = 0;

  // ===== Dashboard filters =====
  int selectedMonth = DateTime.now().month; // 1..12

  // ===== Dashboard data =====
  late Future<Map<String, dynamic>> summary;
  late Future<List<dynamic>> categories;
  // late Future<List<dynamic>> trends;

  @override
  void initState() {
    super.initState();
    _loadDashboard();
  }

  void _loadDashboard() {
    summary = DashboardApi.getSummary(
      widget.jwt,
      selectedMonth,
    );

    categories = DashboardApi.getCategoryStats(
      widget.jwt,
      selectedMonth,
    );

    // ⚠️ PAS de filtre ici (volontaire)
    // trends = DashboardApi.getMonthlyTrends(widget.jwt);
  }

  @override
  Widget build(BuildContext context) {
    final int safeIndex = _currentIndex.clamp(0, 2);

    return Scaffold(
      appBar: AppBar(
        title: Text(
          safeIndex == 0
              ? "Dashboard"
              : safeIndex == 1
                  ? "Transactions"
                  : "Profil",
        ),
      ),
      body: _buildBody(safeIndex),
      bottomNavigationBar: BottomNavigationBar(
        currentIndex: safeIndex,
        onTap: (index) {
          setState(() => _currentIndex = index);
        },
        items: const [
          BottomNavigationBarItem(
            icon: Icon(Icons.dashboard),
            label: "Dashboard",
          ),
          BottomNavigationBarItem(
            icon: Icon(Icons.list_alt),
            label: "Transactions",
          ),
          BottomNavigationBarItem(
            icon: Icon(Icons.person),
            label: "Profil",
          ),
        ],
      ),
    );
  }

  // =========================================================
  // BODY SWITCH
  // =========================================================
  Widget _buildBody(int index) {
    switch (index) {
      case 0:
        return _dashboardBody();
      case 1:
        return TransactionsPage(jwt: widget.jwt);
      case 2:
        return ProfilePage(
          onLogout: () {
            Navigator.pushReplacementNamed(context, "/");
          },
        );
      default:
        return const SizedBox();
    }
  }

  // =========================================================
  // DASHBOARD BODY
  // =========================================================
  Widget _dashboardBody() {
    return RefreshIndicator(
      onRefresh: () async {
        setState(_loadDashboard);
      },
      child: ListView(
        padding: const EdgeInsets.all(16),
        children: [
          // 📅 Month Picker
          DropdownButton<int>(
            value: selectedMonth,
            items: List.generate(12, (i) {
              final month = i + 1;
              return DropdownMenuItem(
                value: month,
                child: Text("Mois $month"),
              );
            }),
            onChanged: (v) {
              setState(() {
                selectedMonth = v!;
                _loadDashboard();
              });
            },
          ),

          const SizedBox(height: 16),

          // 💰 SUMMARY
          FutureBuilder<Map<String, dynamic>>(
            future: summary,
            builder: (context, snapshot) {
              if (snapshot.connectionState == ConnectionState.waiting) {
                return const Center(child: CircularProgressIndicator());
              }

              if (snapshot.hasError) {
                return Text(
                  "Erreur dashboard : ${snapshot.error}",
                  style: const TextStyle(color: Colors.red),
                );
              }

              final data = snapshot.data!;
              return SummaryCards(
                income: (data["totalIncome"] ?? 0).toDouble(),
                expense: (data["totalExpense"] ?? 0).toDouble(),
                balance: (data["balance"] ?? 0).toDouble(),
              );
            },
          ),

          const SizedBox(height: 24),

          // 📊 CATEGORY STATS (filtrées par mois)
          FutureBuilder<List<dynamic>>(
            future: categories,
            builder: (context, snapshot) {
              if (!snapshot.hasData) return const SizedBox();
              return CategoryChart(data: snapshot.data!);
            },
          ),

          const SizedBox(height: 24),

          // 📈 MONTHLY TRENDS (global)
          // FutureBuilder<List<dynamic>>(
          //   future: trends,
          //   builder: (context, snapshot) {
          //     if (!snapshot.hasData) return const SizedBox();
          //     return MonthlyTrendChart(data: snapshot.data!);
          //   },
          // ),

          const SizedBox(height: 40),
        ],
      ),
    );
  }
}
