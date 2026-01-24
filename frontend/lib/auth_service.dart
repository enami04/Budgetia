// import 'package:firebase_auth/firebase_auth.dart';
// import 'package:http/http.dart' as http;
// import 'dart:convert';

// class AuthService {
//   final FirebaseAuth _auth = FirebaseAuth.instance;

//   // 🔑 Register : Firebase + backend MongoDB
//   Future<void> registerWithEmail(String email, String password) async {
//     final userCredential =
//         await _auth.createUserWithEmailAndPassword(
//       email: email,
//       password: password,
//     );

//     // 🔥 FORCE refresh du token
//     final idToken = await userCredential.user!.getIdToken(true);

//     final res = await http.post(
//       Uri.parse("http://localhost:8080/auth/register"),
//       headers: {"Content-Type": "application/json"},
//       body: jsonEncode({"firebaseToken": idToken}),
//     );

//     if (res.statusCode != 200) {
//       throw Exception("Register backend failed: ${res.body}");
//     }
//   }

//   // 🔑 Login : Firebase + backend JWT
//   Future<String?> loginWithEmail(String email, String password) async {
//     final userCredential =
//         await _auth.signInWithEmailAndPassword(
//       email: email,
//       password: password,
//     );

//     // 🔥 FORCE refresh du token
//     final idToken = await userCredential.user!.getIdToken(true);

//     final response = await http.post(
//       Uri.parse("http://localhost:8080/auth/login"),
//       headers: {"Content-Type": "application/json"},
//       body: jsonEncode({"firebaseToken": idToken}),
//     );

//     if (response.statusCode == 200) {
//       return jsonDecode(response.body)["jwt"];
//     } else {
//       throw Exception("Login backend failed: ${response.body}");
//     }
//   }
// }








// qdim
import 'package:firebase_auth/firebase_auth.dart';
import 'package:http/http.dart' as http;
import 'dart:convert';

class AuthService {
  final FirebaseAuth _auth = FirebaseAuth.instance;

  // 🔑 Register : Firebase + backend MongoDB
  Future<void> registerWithEmail(String email, String password) async {
    final userCredential = await _auth.createUserWithEmailAndPassword(
        email: email, password: password);
    final idToken = await userCredential.user!.getIdToken();

    print(idToken);

    await http.post(
      Uri.parse("http://localhost:8080/auth/register"),
      headers: {"Content-Type": "application/json"},
      body: jsonEncode({"firebaseToken": idToken}),
    );
  }

  // 🔑 Login : Firebase + backend JWT
  Future<String?> loginWithEmail(String email, String password) async {
    final userCredential = await _auth.signInWithEmailAndPassword(
        email: email, password: password);
    final idToken = await userCredential.user!.getIdToken();

    final response = await http.post(
      Uri.parse("http://localhost:8080/auth/login"),
      headers: {"Content-Type": "application/json"},
      body: jsonEncode({"firebaseToken": idToken}),
    );

    if (response.statusCode == 200) {
      return jsonDecode(response.body)["jwt"];
    } else {
      throw Exception("Login backend failed: ${response.body}");
    }
  }
}
