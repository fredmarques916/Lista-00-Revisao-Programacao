void main() {
    Scanner sc = new Scanner(System.in);
    int[] vetor = new int[3];
    System.out.println("Digite o x:");
    vetor[0] = sc.nextInt();
    System.out.println("Digite o y:");
    vetor[1] = sc.nextInt();
    System.out.println("Digite o z:");
    vetor[2] = sc.nextInt();

    int x = vetor[0];
    int y = vetor[1];
    int z = vetor[2];

    int maior = x;
    if (y > maior) { maior = y; }
    if (z > maior) { maior = z; }

    int menor = x;
    if (y < menor) { menor = y; }
    if (z < menor) { menor = z; }

    System.out.println("Maior: " + maior);
    System.out.println("Menor: " + menor);

    int inicio = y;
    int fim = z;
    if (y > z) {
        inicio = z;
        fim = y;
    }

    if (x >= inicio && x <= fim) {
        System.out.println("x esta dentro do intervalo");
    } else {
        System.out.println("x esta fora do intervalo");
    }

    if (x % y == 0 && x % z == 0) {
        System.out.println("x é divisivel por y e z");
    } else {
        System.out.println("x não é divisivel por ambos");
    }
}