import 'dart:io';

void main() {
  stdout.write('Entrez une phrase : ');
  String phrase = stdin.readLineSync()!;

  String voyelles = 'aeiouAEIOUàâäéèêëîïôùûüÀÂÄÉÈÊËÎÏÔÙÛÜ';
  int count = 0;

  for (int i = 0; i < phrase.length; i++) {
    if (voyelles.contains(phrase[i])) {
      count++;
    }
  }

  print('Nombre de voyelles dans la phrase : $count');
}
