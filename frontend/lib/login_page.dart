// import 'package:flutter/material.dart';
// import 'package:firebase_auth/firebase_auth.dart';
// import 'auth_service.dart';
// import 'dashboard_page.dart';

// class LoginPage extends StatefulWidget {
//   const LoginPage({super.key});

//   @override
//   State<LoginPage> createState() => _LoginPageState();
// }

// class _LoginPageState extends State<LoginPage> {
//   final AuthService auth = AuthService();
//   final TextEditingController emailController = TextEditingController();
//   final TextEditingController passwordController = TextEditingController();

//   bool isLoading = false;

//   Future<void> handleLogin() async {
//     setState(() => isLoading = true);

//     try {
//       // 🔐 Login (JWT peut être null)
//       final String? jwt = await auth.loginWithEmail(
//         emailController.text.trim(),
//         passwordController.text.trim(),
//       );

//       if (jwt == null || jwt.isEmpty) {
//         throw Exception("JWT non reçu");
//       }

//       // 🧠 Firebase UID (sans modifier AuthService)
//       final user = FirebaseAuth.instance.currentUser;
//       if (user == null) {
//         throw Exception("Utilisateur Firebase non authentifié");
//       }

//       final String userId = user.uid;

//       // 🚀 Navigation
//       Navigator.pushReplacement(
//         context,
//         MaterialPageRoute(
//           builder: (_) => DashboardPage(
//             jwt: jwt,
//             userId: userId,
//           ),
//         ),
//       );
//     } catch (e) {
//       ScaffoldMessenger.of(context).showSnackBar(
//         SnackBar(
//           content: Text("Erreur de connexion : $e"),
//           backgroundColor: Colors.red,
//         ),
//       );
//     } finally {
//       setState(() => isLoading = false);
//     }
//   }

//   @override
//   Widget build(BuildContext context) {
//     return Scaffold(
//       appBar: AppBar(title: const Text("Connexion")),
//       body: Center(
//         child: Card(
//           elevation: 8,
//           margin: const EdgeInsets.all(24),
//           child: Padding(
//             padding: const EdgeInsets.all(16),
//             child: Column(
//               mainAxisSize: MainAxisSize.min,
//               children: [
//                 const Text(
//                   "Connexion",
//                   style: TextStyle(
//                     fontSize: 22,
//                     fontWeight: FontWeight.bold,
//                   ),
//                 ),
//                 const SizedBox(height: 20),

//                 TextField(
//                   controller: emailController,
//                   decoration: const InputDecoration(labelText: "Email"),
//                 ),

//                 TextField(
//                   controller: passwordController,
//                   decoration:
//                       const InputDecoration(labelText: "Mot de passe"),
//                   obscureText: true,
//                 ),

//                 const SizedBox(height: 20),

//                 isLoading
//                     ? const CircularProgressIndicator()
//                     : ElevatedButton(
//                         onPressed: handleLogin,
//                         child: const Text("Se connecter"),
//                       ),

//                 TextButton(
//                   onPressed: () =>
//                       Navigator.pushReplacementNamed(context, "/register"),
//                   child: const Text("Créer un compte"),
//                 ),
//               ],
//             ),
//           ),
//         ),
//       ),
//     );
//   }
// }










//likhdm chaymae
import 'package:flutter/material.dart';
import 'auth_service.dart';
// import 'dashboard_page.dart';
import 'features/dashboard/dashboard_page.dart';


class LoginPage extends StatefulWidget {
  @override
  State<LoginPage> createState() => _LoginPageState();
}

class _LoginPageState extends State<LoginPage> {
  final auth = AuthService();
  final emailController = TextEditingController();
  final passwordController = TextEditingController();

  void handleLogin() async {
    try {
      final jwt = await auth.loginWithEmail(
          emailController.text, passwordController.text);
      if (jwt != null) {
        Navigator.pushReplacement(
            context, MaterialPageRoute(builder: (_) => DashboardPage(jwt: jwt)));
      }
    } catch (e) {
      ScaffoldMessenger.of(context)
          .showSnackBar(SnackBar(content: Text("Erreur de connexion: $e")));
    }
  }

  @override
  Widget build(BuildContext context) {
    return Scaffold(
      appBar: AppBar(title: const Text("Connexion")),
      body: Center(
        child: Card(
          elevation: 8,
          margin: const EdgeInsets.all(24),
          child: Padding(
            padding: const EdgeInsets.all(16),
            child: Column(
              mainAxisSize: MainAxisSize.min,
              children: [
                const Text("Connexion",
                    style:
                        TextStyle(fontSize: 22, fontWeight: FontWeight.bold)),
                TextField(
                    controller: emailController,
                    decoration: const InputDecoration(labelText: "Email")),
                TextField(
                    controller: passwordController,
                    decoration:
                        const InputDecoration(labelText: "Mot de passe"),
                    obscureText: true),
                const SizedBox(height: 20),
                ElevatedButton(
                    onPressed: handleLogin, child: const Text("Se connecter")),
                TextButton(
                  onPressed: () =>
                      Navigator.pushReplacementNamed(context, "/register"),
                  child: const Text("Créer un compte"),
                ),
              ],
            ),
          ),
        ),
      ),
    );
  }
}
