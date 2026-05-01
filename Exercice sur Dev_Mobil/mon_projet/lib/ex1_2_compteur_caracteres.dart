import 'package:flutter/material.dart';

void main() => runApp(const MyApp());

class MyApp extends StatelessWidget {
  const MyApp({super.key});

  @override
  Widget build(BuildContext context) {
    return const MaterialApp(
      title: 'Exercice 1.2 - Compteur de caractères',
      home: CompteurPage(),
    );
  }
}

class CompteurPage extends StatefulWidget {
  const CompteurPage({super.key});

  @override
  State<CompteurPage> createState() => _CompteurPageState();
}

class _CompteurPageState extends State<CompteurPage> {
  // ─── Méthode 1 : counterText manuel avec setState ─────────────────────────
  final TextEditingController _controller1 = TextEditingController();
  int _count1 = 0;

  // ─── Méthode 2 : maxLength (Flutter gère le compteur automatiquement) ─────
  // Aucun controller nécessaire pour cette méthode

  @override
  void initState() {
    super.initState();
    _controller1.addListener(() {
      setState(() {
        _count1 = _controller1.text.length;
      });
    });
  }

  @override
  void dispose() {
    _controller1.dispose();
    super.dispose();
  }

  @override
  Widget build(BuildContext context) {
    return Scaffold(
      appBar: AppBar(title: const Text('Compteur de caractères')),
      body: Padding(
        padding: const EdgeInsets.all(24.0),
        child: Column(
          crossAxisAlignment: CrossAxisAlignment.start,
          children: [
            // ─── MÉTHODE 1 ────────────────────────────────────────────────
            const Text(
              'Méthode 1 : counterText manuel (setState)',
              style: TextStyle(fontWeight: FontWeight.bold, fontSize: 15),
            ),
            const SizedBox(height: 8),
            TextField(
              controller: _controller1,
              decoration: InputDecoration(
                labelText: 'Tapez du texte',
                border: const OutlineInputBorder(),
                // counterText affiche le nombre de caractères en bas à droite
                counterText: '$_count1 caractère(s)',
              ),
            ),

            const SizedBox(height: 32),

            // ─── MÉTHODE 2 ────────────────────────────────────────────────
            const Text(
              'Méthode 2 : maxLength (compteur automatique Flutter)',
              style: TextStyle(fontWeight: FontWeight.bold, fontSize: 15),
            ),
            const SizedBox(height: 8),
            const TextField(
              // maxLength active automatiquement le compteur intégré de Flutter
              maxLength: 50,
              decoration: InputDecoration(
                labelText: 'Max 50 caractères',
                border: OutlineInputBorder(),
                // counterText: '' pour masquer le compteur si besoin
              ),
            ),
          ],
        ),
      ),
    );
  }
}
