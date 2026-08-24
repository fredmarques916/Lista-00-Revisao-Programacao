void main() {
    Scanner sc = new Scanner(System.in);
    System.out.println("Tamanho de X:");
    int n = sc.nextInt();
    System.out.println("Tamanho de Y:");
    int m = sc.nextInt();

    int[] x = new int[n];
    System.out.println("Elementos de X:");
    for(int i = 0; i < n; i++) {
        x[i] = sc.nextInt();
    }

    int[] y = new int[m];
    System.out.println("Elementos de Y:");
    for(int i = 0; i < m; i++) {
        y[i] = sc.nextInt();
    }

    int[] z = new int[n + m];
    int tamanhoZ = 0;

    for(int i = 0; i < n; i++) {
        z[tamanhoZ] = x[i];
        tamanhoZ++;
    }

    for(int i = 0; i < m; i++) {
        boolean jaTem = false;
        for(int j = 0; j < tamanhoZ; j++) {
            if (y[i] == z[j]) {
                jaTem = true;
            }
        }
        if (jaTem == false) {
            z[tamanhoZ] = y[i];
            tamanhoZ++;
        }
    }

    System.out.println("Vetor Uniao Z:");
    for(int i = 0; i < tamanhoZ; i++) {
        System.out.println(z[i]);
    }
}