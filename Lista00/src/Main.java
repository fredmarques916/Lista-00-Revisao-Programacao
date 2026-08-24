void main() {
    Scanner sc = new Scanner(System.in);
    System.out.println("Quantos alunos?");
    int n = sc.nextInt();

    int[] modular = new int[n];
    System.out.println("Digite as matrículas de Modular:");
    for(int i = 0; i < n; i++) {
        modular[i] = sc.nextInt();
    }

    int[] calculo = new int[n];
    System.out.println("Digite as matrículas de Calculo:");
    for(int i = 0; i < n; i++) {
        calculo[i] = sc.nextInt();
    }

    System.out.println("Alunos que estão nas duas:");
    for (int i = 0; i < n; i++) {
        for (int j = 0; j < n; j++) {
            if (modular[i] == calculo[j]) {
                System.out.println(modular[i]);
            }
        }
    }
}