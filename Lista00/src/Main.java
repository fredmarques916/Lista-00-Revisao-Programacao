void main() {
    Scanner sc = new Scanner(System.in);
    double[] temp = new double[12];
    String[] meses = {"janeiro", "fevereiro", "marco", "abril", "maio", "junho",
            "julho", "agosto", "setembro", "outubro", "novembro", "dezembro"};

    for (int i = 0; i < 12; i++) {
        System.out.println("Digite a temperatura de " + meses[i] + ":");
        temp[i] = sc.nextDouble();
    }

    double maior = temp[0];
    int mesDaMaior = 0;
    double menor = temp[0];
    int mesDaMenor = 0;

    for (int i = 0; i < 12; i++) {
        if (temp[i] > maior) {
            maior = temp[i];
            mesDaMaior = i;
        }
        if (temp[i] < menor) {
            menor = temp[i];
            mesDaMenor = i;
        }
    }

    System.out.println("Maior temperatura foi " + maior + " em " + meses[mesDaMaior]);
    System.out.println("Menor temperatura foi " + menor + " em " + meses[mesDaMenor]);
}