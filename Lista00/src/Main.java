void main() {
    Scanner sc = new Scanner(System.in);
    char[] gabarito = new char[8];

    System.out.println("Digite o gabarito:");
    String lido = sc.next();
    for(int i = 0; i < 8; i++) {
        gabarito[i] = lido.charAt(i);
    }

    int aprovados = 0;

    for (int i = 0; i < 10; i++) {
        System.out.println("Digite o numero do aluno:");
        int numeroAluno = sc.nextInt();

        System.out.println("Digite as respostas do aluno:");
        String respStr = sc.next();
        char[] respostas = new char[8];
        for(int j = 0; j < 8; j++) {
            respostas[j] = respStr.charAt(j);
        }

        int nota = 0;
        for(int j = 0; j < 8; j++) {
            if(respostas[j] == gabarito[j]) {
                nota = nota + 1;
            }
        }

        System.out.println("O aluno " + numeroAluno + " tirou nota " + nota);
        if (nota >= 6) {
            aprovados = aprovados + 1;
        }
    }

    double porcentagem = (aprovados * 100.0) / 10;
    System.out.println("Porcentagem de aprovacao: " + porcentagem + "%");
}