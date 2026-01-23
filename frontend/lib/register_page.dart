import 'package:flutter/material.dart';
import 'auth_service.dart';

class RegisterPage extends StatefulWidget {
  @override
  State<RegisterPage> createState() => _RegisterPageState();
}

class _RegisterPageState extends State<RegisterPage> {
  final auth = AuthService();
  final emailController = TextEditingController();
  final passwordController = TextEditingController();

  void handleRegister() async {
    try {
      await auth.registerWithEmail(
          emailController.text, passwordController.text);
      ScaffoldMessenger.of(context).showSnackBar(
          const SnackBar(content: Text("Compte créé avec succès !")));
      Navigator.pushReplacementNamed(context, "/"); // redirige vers Login
    } catch (e) {
      ScaffoldMessenger.of(context)
          .showSnackBar(SnackBar(content: Text("Erreur d'inscription: $e")));
    }
  }

  @override
  Widget build(BuildContext context) {
    return Scaffold(
      appBar: AppBar(title: const Text("Créer un compte")),
      body: Center(
        child: Card(
          elevation: 8,
          margin: const EdgeInsets.all(24),
          child: Padding(
            padding: const EdgeInsets.all(16),
            child: Column(
              mainAxisSize: MainAxisSize.min,
              children: [
                const Text("Inscription",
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
                    onPressed: handleRegister, child: const Text("S'inscrire")),
                TextButton(
                  onPressed: () => Navigator.pushReplacementNamed(context, "/"),
                  child: const Text("Déjà inscrit ? Se connecter"),
                ),
              ],
            ),
          ),
        ),
      ),
    );
  }
}
