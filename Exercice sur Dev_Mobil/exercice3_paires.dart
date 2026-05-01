List<List<int>> trouverPaires(List<int> liste, int sum) {
  List<List<int>> result = [];
  Set<int> vus = {};

  for (int nombre in liste) {
    int complement = sum - nombre;

    if (vus.contains(complement)) {
      result.add([complement, nombre]);
    }

    vus.add(nombre);
  }

  return result;
}

void main() {
  List<int> liste = [2, 4, 6, 3, 1, 5];
  int sum = 7;

  print(trouverPaires(liste, sum));
}