import 'package:flutter/material.dart';
import 'package:firebase_core/firebase_core.dart';

import 'firebase_options.dart';
import 'login_page.dart';
import 'register_page.dart';

void main() async {
  WidgetsFlutterBinding.ensureInitialized();
  await Firebase.initializeApp(
    options: DefaultFirebaseOptions.currentPlatform,
  );
  runApp(const BudgetiaApp());
}

class BudgetiaApp extends StatelessWidget {
  const BudgetiaApp({super.key});

  @override
  Widget build(BuildContext context) {
    return MaterialApp(
      title: 'Budgetia',
      debugShowCheckedModeBanner: false,

      // 🌗 Dark mode prêt (sera piloté plus tard depuis Profile)
      theme: ThemeData.light(),
      darkTheme: ThemeData.dark(),
      themeMode: ThemeMode.system,

      initialRoute: '/',
      routes: {
        '/': (context) => LoginPage(),
        '/register': (context) => RegisterPage(),
        // ⚠️ PAS de dashboard ici → géré dans login_page.dart après login
      },
    );
  }
}









// import 'package:flutter/material.dart';
// import 'package:firebase_core/firebase_core.dart';
// import 'firebase_options.dart'; // ✅ IMPORTANT
// import 'login_page.dart';
// import 'register_page.dart';

// void main() async {
//   WidgetsFlutterBinding.ensureInitialized();
//   await Firebase.initializeApp(
//     options: DefaultFirebaseOptions.currentPlatform,
//   );
//   runApp(const BudgetiaApp());
// }


// class BudgetiaApp extends StatelessWidget {
//   const BudgetiaApp({super.key});

//   @override
//   Widget build(BuildContext context) {
//     return MaterialApp(
//       title: 'Budgetia Auth',
//       debugShowCheckedModeBanner: false,
//       theme: ThemeData(primarySwatch: Colors.green),
//       initialRoute: '/',
//       routes: {
//         '/': (context) => LoginPage(),
//         '/register': (context) => RegisterPage(),
//         // ⚠️ On enlève '/dashboard' ici car il a besoin du JWT
//       },
//     );
//   }
// }
