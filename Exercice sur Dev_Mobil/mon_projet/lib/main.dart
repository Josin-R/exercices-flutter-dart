import 'package:flutter/material.dart';

void main() => runApp(const MyApp());

class MyApp extends StatelessWidget {
  const MyApp({super.key});

  @override
  Widget build(BuildContext context) {
    return MaterialApp(
      title: 'Mon Application',
      debugShowCheckedModeBanner: false, // ← enlève le bandeau DEBUG
      theme: ThemeData(
        colorScheme: ColorScheme.fromSeed(seedColor: Colors.blue),
      ),
      home: const MonCompteur(),
    );
  }
}

class MonCompteur extends StatefulWidget {
  const MonCompteur({super.key});

  @override
  State<MonCompteur> createState() => _MonCompteurState();
}

class _MonCompteurState extends State<MonCompteur> {
  int _compteur = 0;

  void _incrementer() {
    setState(() {
      _compteur += 3; // ← augmente de 3 à chaque clic
    });
  }

  @override
  Widget build(BuildContext context) {
    return Scaffold(
      appBar: AppBar(
        // ↓ Modifie le titre en haut ici
        title: const Text('Mon Compteur Personnel'),
        backgroundColor: Colors.blue,
        foregroundColor: Colors.white,
      ),
      body: Center(
        child: Column(
          mainAxisAlignment: MainAxisAlignment.center,
          children: [
            // ↓ Modifie la phrase du centre ici
            const Text(
              'Nombre de clics multiplié par 3 :',
              style: TextStyle(fontSize: 20),
            ),
            Text(
              '$_compteur',
              style: const TextStyle(
                fontSize: 60,
                fontWeight: FontWeight.bold,
                color: Colors.blue,
              ),
            ),
          ],
        ),
      ),
      floatingActionButton: FloatingActionButton(
        onPressed: _incrementer,
        child: const Icon(Icons.add),
      ),
    );
  }
}
