









// import 'package:flutter/material.dart';
// import 'features/transactions/transactions_page.dart';

// class DashboardPage extends StatefulWidget {
//   final String jwt;

//   const DashboardPage({
//     super.key,
//     required this.jwt,
//   });

//   @override
//   State<DashboardPage> createState() => _DashboardPageState();
// }

// class _DashboardPageState extends State<DashboardPage> {
//   int _currentIndex = 0;

//   @override
//   Widget build(BuildContext context) {
//     return Scaffold(
//       appBar: AppBar(
//         title: Text(
//           _currentIndex == 0
//               ? "Dashboard"
//               : _currentIndex == 1
//                   ? "Transactions"
//                   : "Profil",
//         ),
//       ),
//       body: _buildBody(),
//       bottomNavigationBar: BottomNavigationBar(
//         currentIndex: _currentIndex,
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

//   /// 🔁 Contenu selon l’onglet sélectionné
//   Widget _buildBody() {
//     switch (_currentIndex) {
//       case 0:
//         return _dashboardBody();
//       case 1:
//         return TransactionsPage(jwt: widget.jwt);
//       case 2:
//         return _profilPlaceholder();
//       default:
//         return const SizedBox();
//     }
//   }

//   /// 📊 DASHBOARD
//   Widget _dashboardBody() {
//     return Column(
//       children: [
//         // 📅 Période
//         Padding(
//           padding: const EdgeInsets.all(12),
//           child: Row(
//             children: const [
//               Icon(Icons.calendar_month),
//               SizedBox(width: 8),
//               Text("Janvier 2026"),
//               Spacer(),
//               Icon(Icons.filter_list),
//             ],
//           ),
//         ),

//         // 💰 Solde (placeholder)
//         Card(
//           margin: const EdgeInsets.all(12),
//           child: ListTile(
//             title: const Text("Solde"),
//             trailing: Text(
//               "+1200 €",
//               style: TextStyle(
//                 fontSize: 22,
//                 color: Colors.green,
//                 fontWeight: FontWeight.bold,
//               ),
//             ),
//           ),
//         ),

//         const SizedBox(height: 10),

//         // 🔐 JWT (DEBUG UNIQUEMENT — à retirer en prod)
//         Text(
//           "JWT (debug) : ${widget.jwt.substring(0, 25)}...",
//           style: const TextStyle(fontSize: 12, color: Colors.grey),
//         ),

//         const SizedBox(height: 20),

//         // 📈 Graph placeholder
//         const Expanded(
//           child: Center(
//             child: Text(
//               "Graphiques & statistiques ici",
//               style: TextStyle(color: Colors.grey),
//             ),
//           ),
//         ),

//         // 🚪 Déconnexion
//         Padding(
//           padding: const EdgeInsets.all(12),
//           child: ElevatedButton(
//             onPressed: () =>
//                 Navigator.pushReplacementNamed(context, "/"),
//             child: const Text("Déconnexion"),
//           ),
//         ),
//       ],
//     );
//   }

//   /// 👤 PROFIL (placeholder)
//   Widget _profilPlaceholder() {
//     return const Center(
//       child: Text(
//         "Profil utilisateur (à venir)",
//         style: TextStyle(color: Colors.grey),
//       ),
//     );
//   }
// }









// import 'package:flutter/material.dart';
// import 'features/transactions/transactions_page.dart';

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

//   @override
//   Widget build(BuildContext context) {
//     return Scaffold(
//       appBar: AppBar(
//         title: Text(
//           _currentIndex == 0
//               ? "Dashboard"
//               : _currentIndex == 1
//                   ? "Transactions"
//                   : "Profil",
//         ),
//       ),
//       body: _buildBody(),
//       bottomNavigationBar: BottomNavigationBar(
//         currentIndex: _currentIndex,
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

//   /// 🔁 Contenu selon l’onglet sélectionné
//   Widget _buildBody() {
//     switch (_currentIndex) {
//       case 0:
//         return _dashboardBody();
//       case 1:
//         return TransactionsPage(
//           jwt: widget.jwt,
//           userId: widget.userId,
//         );
//       case 2:
//         return _profilPlaceholder();
//       default:
//         return const SizedBox();
//     }
//   }

//   /// 📊 DASHBOARD
//   Widget _dashboardBody() {
//     return Column(
//       children: [
//         // 📅 Période
//         Padding(
//           padding: const EdgeInsets.all(12),
//           child: Row(
//             children: const [
//               Icon(Icons.calendar_month),
//               SizedBox(width: 8),
//               Text("Janvier 2026"),
//               Spacer(),
//               Icon(Icons.filter_list),
//             ],
//           ),
//         ),

//         // 💰 Solde
//         Card(
//           margin: const EdgeInsets.all(12),
//           child: ListTile(
//             title: const Text("Solde"),
//             trailing: Text(
//               "+1200 €",
//               style: TextStyle(
//                 fontSize: 22,
//                 color: Colors.green,
//                 fontWeight: FontWeight.bold,
//               ),
//             ),
//           ),
//         ),

//         const SizedBox(height: 10),

//         // 🔐 JWT (debug uniquement)
//         Text(
//           "JWT : ${widget.jwt}",
//           style: const TextStyle(fontSize: 12, color: Colors.grey),
//         ),

//         const SizedBox(height: 20),

//         // 📈 Graph placeholder
//         const Expanded(
//           child: Center(
//             child: Text(
//               "Graphiques & statistiques ici",
//               style: TextStyle(color: Colors.grey),
//             ),
//           ),
//         ),

//         // 🚪 Déconnexion
//         Padding(
//           padding: const EdgeInsets.all(12),
//           child: ElevatedButton(
//             onPressed: () =>
//                 Navigator.pushReplacementNamed(context, "/"),
//             child: const Text("Déconnexion"),
//           ),
//         ),
//       ],
//     );
//   }

//   /// 👤 PROFIL (placeholder)
//   Widget _profilPlaceholder() {
//     return const Center(
//       child: Text(
//         "Profil utilisateur (à venir)",
//         style: TextStyle(color: Colors.grey),
//       ),
//     );
//   }
// }






