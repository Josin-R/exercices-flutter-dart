import 'package:flutter/material.dart';

void main() => runApp(const MyApp());

class MyApp extends StatelessWidget {
  const MyApp({super.key});

  @override
  Widget build(BuildContext context) {
    return MaterialApp(
      title: 'Exercice 2 - Bienvenue',
      debugShowCheckedModeBanner: false,
      theme: ThemeData(
        colorScheme: ColorScheme.fromSeed(seedColor: Colors.deepPurple),
      ),
      home: const BienvenueePage(),
    );
  }
}

class BienvenueePage extends StatelessWidget {
  const BienvenueePage({super.key});

  @override
  Widget build(BuildContext context) {
    return Scaffold(
      // Étape 1 : Changer la couleur de fond (backgroundColor)
      backgroundColor: const Color(0xFF1A237E), // bleu foncé

      body: SafeArea(
        child: Stack(
          children: [
            // ─── Texte "Bienvenue" centré au milieu de l'écran ──────────
            Center(
              child: Text(
                'Bienvenue',
                style: TextStyle(
                  // Étape 2 : Taille et couleur du texte
                  fontSize: 42,
                  fontWeight: FontWeight.bold,
                  color: Colors.amber.shade300,   // couleur du texte
                  letterSpacing: 3,
                ),
              ),
            ),

            // ─── Bouton "Valider" en bas de l'écran ─────────────────────
            Positioned(
              bottom: 40,
              left: 32,
              right: 32,
              child: ElevatedButton(
                // Étape 3 : Rien ne se passe pour l'instant (exercice)
                onPressed: () {
                  // Action vide — à compléter plus tard
                },
                style: ElevatedButton.styleFrom(
                  backgroundColor: Colors.amber.shade400,
                  foregroundColor: Colors.black,
                  minimumSize: const Size(double.infinity, 52),
                  shape: RoundedRectangleBorder(
                    borderRadius: BorderRadius.circular(12),
                  ),
                  textStyle: const TextStyle(
                    fontSize: 18,
                    fontWeight: FontWeight.bold,
                  ),
                ),
                child: const Text('Valider'),
              ),
            ),
          ],
        ),
      ),
    );
  }
}
