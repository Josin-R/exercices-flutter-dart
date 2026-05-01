import 'dart:io';

void main() {
  stdout.write('Entrez le nombre de termes de Fibonacci à afficher : ');
  int n = int.parse(stdin.readLineSync()!);

  if (n <= 0) {
    print('Veuillez entrer un entier positif.');
    return;
  }

  print('Les $n premiers termes de la suite de Fibonacci :');

  int a = 0, b = 1;
  for (int i = 0; i < n; i++) {
    stdout.write('$a ');
    int temp = a + b;
    a = b;
    b = temp;
  }
  print(''); // saut de ligne final
}
