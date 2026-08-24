void main() {
    Scanner sc = new Scanner(System.in);
    int maiorIdade = -1;
    int menorIdade = 999;
    int qtdMulheres = 0;

    System.out.println("Digite a idade (-1 para parar):");
    int idade = sc.nextInt();

    while (idade != -1) {
        System.out.println("Sexo (masculino ou feminino):");
        String sexo = sc.next();
        System.out.println("Olhos (azuis, verdes ou castanhos):");
        String olhos = sc.next();
        System.out.println("Cabelos (louros, castanhos, pretos):");
        String cabelos = sc.next();

        if (idade > maiorIdade) {
            maiorIdade = idade;
        }
        if (idade < menorIdade) {
            menorIdade = idade;
        }

        if (sexo.equals("feminino")) {
            if (idade >= 18 && idade <= 35) {
                if (olhos.equals("verdes")) {
                    if (cabelos.equals("louros")) {
                        qtdMulheres = qtdMulheres + 1;
                    }
                }
            }
        }

        System.out.println("Digite a idade (-1 para parar):");
        idade = sc.nextInt();
    }

    System.out.println("A maior idade e: " + maiorIdade);
    System.out.println("A menor idade e: " + menorIdade);
    System.out.println("Quantidade de mulheres loiras do olho verde (18 a 35 anos): " + qtdMulheres);
}