import 'package:flutter/material.dart';
import 'auth_service.dart';
import 'dashboard_page.dart';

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
