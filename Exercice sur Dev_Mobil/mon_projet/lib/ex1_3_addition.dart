import 'package:flutter/material.dart';

void main() => runApp(const MyApp());

class MyApp extends StatelessWidget {
  const MyApp({super.key});

  @override
  Widget build(BuildContext context) {
    return const MaterialApp(
      title: 'Exercice 1.3 - Addition',
      home: AdditionPage(),
    );
  }
}

class AdditionPage extends StatefulWidget {
  const AdditionPage({super.key});

  @override
  State<AdditionPage> createState() => _AdditionPageState();
}

class _AdditionPageState extends State<AdditionPage> {
  // Étape 1 : Créer un contrôleur pour chaque champ
  final TextEditingController _controllerA = TextEditingController();
  final TextEditingController _controllerB = TextEditingController();

  // Étape 2 : Variable pour stocker le résultat
  String _resultat = '';

  // Étape 3 : Fonction qui effectue l'addition
  void _additionner() {
    // Étape 4 : Récupérer le texte et convertir en nombre avec parse
    final double? a = double.tryParse(_controllerA.text);
    final double? b = double.tryParse(_controllerB.text);

    if (a == null || b == null) {
      setState(() {
        _resultat = '⚠️ Veuillez entrer des nombres valides.';
      });
      return;
    }

    // Étape 5 : Calculer et afficher le résultat
    setState(() {
      _resultat = 'Résultat : ${a + b}';
    });
  }

  @override
  void dispose() {
    _controllerA.dispose();
    _controllerB.dispose();
    super.dispose();
  }

  @override
  Widget build(BuildContext context) {
    return Scaffold(
      appBar: AppBar(title: const Text('Addition de deux nombres')),
      body: Padding(
        padding: const EdgeInsets.all(24.0),
        child: Column(
          children: [
            // Champ A
            TextField(
              controller: _controllerA,
              keyboardType: TextInputType.number,
              decoration: const InputDecoration(
                labelText: 'Nombre A',
                border: OutlineInputBorder(),
                prefixIcon: Icon(Icons.looks_one),
              ),
            ),
            const SizedBox(height: 16),

            // Champ B
            TextField(
              controller: _controllerB,
              keyboardType: TextInputType.number,
              decoration: const InputDecoration(
                labelText: 'Nombre B',
                border: OutlineInputBorder(),
                prefixIcon: Icon(Icons.looks_two),
              ),
            ),
            const SizedBox(height: 24),

            // Bouton
            ElevatedButton.icon(
              onPressed: _additionner,
              icon: const Icon(Icons.calculate),
              label: const Text('Additionner'),
              style: ElevatedButton.styleFrom(
                minimumSize: const Size(double.infinity, 48),
              ),
            ),
            const SizedBox(height: 24),

            // Résultat
            if (_resultat.isNotEmpty)
              Container(
                padding: const EdgeInsets.all(16),
                decoration: BoxDecoration(
                  color: Colors.blue.shade50,
                  borderRadius: BorderRadius.circular(8),
                  border: Border.all(color: Colors.blue),
                ),
                child: Text(
                  _resultat,
                  style: const TextStyle(fontSize: 20, fontWeight: FontWeight.bold),
                ),
              ),
          ],
        ),
      ),
    );
  }
}
