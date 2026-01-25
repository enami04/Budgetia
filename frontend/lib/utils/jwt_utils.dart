import 'dart:convert';

class JwtUtils {
  /// Extrait le userId (subject = sub) depuis un JWT
  static String extractUserId(String jwt) {
    final parts = jwt.split('.');
    if (parts.length != 3) {
      throw Exception("JWT invalide");
    }

    final payload = _decodeBase64(parts[1]);
    final Map<String, dynamic> payloadMap = json.decode(payload);

    if (!payloadMap.containsKey('sub')) {
      throw Exception("JWT ne contient pas de sub (userId)");
    }

    return payloadMap['sub'];
  }

  static String _decodeBase64(String str) {
    String output = str.replaceAll('-', '+').replaceAll('_', '/');

    switch (output.length % 4) {
      case 0:
        break;
      case 2:
        output += '==';
        break;
      case 3:
        output += '=';
        break;
      default:
        throw Exception('Base64 invalide');
    }

    return utf8.decode(base64Url.decode(output));
  }
}
