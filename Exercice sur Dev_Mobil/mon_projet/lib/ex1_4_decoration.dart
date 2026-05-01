import 'package:flutter/material.dart';

void main() => runApp(const MyApp());

class MyApp extends StatelessWidget {
  const MyApp({super.key});

  @override
  Widget build(BuildContext context) {
    return const MaterialApp(
      title: 'Exercice 1.4 - Decoration TextField',
      home: DecorationPage(),
    );
  }
}

class DecorationPage extends StatelessWidget {
  const DecorationPage({super.key});

  @override
  Widget build(BuildContext context) {
    return Scaffold(
      appBar: AppBar(title: const Text('Décoration TextField')),
      body: SingleChildScrollView(
        padding: const EdgeInsets.all(24.0),
        child: Column(
          crossAxisAlignment: CrossAxisAlignment.start,
          children: [
            // ─── Étape 1 : labelText & hintText ──────────────────────────
            _label('Étape 1 : labelText + hintText'),
            const TextField(
              decoration: InputDecoration(
                labelText: 'Email',           // label flottant
                hintText: 'ex: user@mail.com', // texte d'aide grisé
              ),
            ),
            const SizedBox(height: 20),

            // ─── Étape 2 : prefixIcon & suffixIcon ───────────────────────
            _label('Étape 2 : prefixIcon + suffixIcon'),
            const TextField(
              decoration: InputDecoration(
                labelText: 'Mot de passe',
                prefixIcon: Icon(Icons.lock),
                suffixIcon: Icon(Icons.visibility),
                border: OutlineInputBorder(),
              ),
              obscureText: true,
            ),
            const SizedBox(height: 20),

            // ─── Étape 3 : filled + fillColor ────────────────────────────
            _label('Étape 3 : filled + fillColor'),
            TextField(
              decoration: InputDecoration(
                labelText: 'Nom',
                filled: true,
                fillColor: Colors.amber.shade50,
                border: OutlineInputBorder(
                  borderRadius: BorderRadius.circular(12),
                ),
              ),
            ),
            const SizedBox(height: 20),

            // ─── Étape 4 : helperText & errorText ────────────────────────
            _label('Étape 4 : helperText + errorText'),
            const TextField(
              decoration: InputDecoration(
                labelText: 'Téléphone',
                helperText: 'Format : +261 XX XX XXX XX',
                errorText: 'Numéro invalide',  // affiché en rouge
                border: OutlineInputBorder(),
                prefixIcon: Icon(Icons.phone),
              ),
            ),
            const SizedBox(height: 20),

            // ─── Étape 5 : border personnalisée ──────────────────────────
            _label('Étape 5 : border personnalisée'),
            TextField(
              decoration: InputDecoration(
                labelText: 'Adresse',
                prefixIcon: const Icon(Icons.location_on, color: Colors.teal),
                enabledBorder: OutlineInputBorder(
                  borderSide: const BorderSide(color: Colors.teal, width: 2),
                  borderRadius: BorderRadius.circular(16),
                ),
                focusedBorder: OutlineInputBorder(
                  borderSide: const BorderSide(color: Colors.orange, width: 2),
                  borderRadius: BorderRadius.circular(16),
                ),
                filled: true,
                fillColor: Colors.teal.shade50,
              ),
            ),
          ],
        ),
      ),
    );
  }

  static Widget _label(String text) {
    return Padding(
      padding: const EdgeInsets.only(bottom: 6),
      child: Text(
        text,
        style: const TextStyle(fontWeight: FontWeight.bold, fontSize: 14, color: Colors.indigo),
      ),
    );
  }
}
