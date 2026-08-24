void main() {
    Scanner sc = new Scanner(System.in);
    double[][] vendas = new double[12][4];
    String[] meses = {"Janeiro", "Fevereiro", "Marco", "Abril", "Maio", "Junho",
            "Julho", "Agosto", "Setembro", "Outubro", "Novembro", "Dezembro"};

    for(int i = 0; i < 12; i++) {
        for(int j = 0; j < 4; j++) {
            System.out.println("Digite a venda da semana " + (j+1) + " do mês de " + meses[i] + ":");
            vendas[i][j] = sc.nextDouble();
        }
    }

    double totalGeralAno = 0;

    for(int i = 0; i < 12; i++) {
        double totalDoMes = 0;
        for(int j = 0; j < 4; j++) {
            totalDoMes = totalDoMes + vendas[i][j];
        }
        System.out.println("O total vendido em " + meses[i] + " foi: R$ " + totalDoMes);
        totalGeralAno = totalGeralAno + totalDoMes;
    }

    for(int j = 0; j < 4; j++) {
        double totalDaSemana = 0;
        for(int i = 0; i < 12; i++) {
            totalDaSemana = totalDaSemana + vendas[i][j];
        }
        System.out.println("O total da semana " + (j+1) + " em todos os meses foi: R$ " + totalDaSemana);
    }

    System.out.println("Total vendido pela loja no ano foi: R$ " + totalGeralAno);
}