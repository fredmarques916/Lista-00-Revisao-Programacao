void main() {
    Scanner sc = new Scanner(System.in);
    double[] precos = new double[10];
    int[] quantidades = new int[10];

    for (int i = 0; i < 10; i++) {
        System.out.println("Preço do objeto " + (i+1) + ":");
        precos[i] = sc.nextDouble();
        System.out.println("Quantidade do objeto " + (i+1) + ":");
        quantidades[i] = sc.nextInt();
    }

    double totalVendasGeral = 0;
    double valorMaisVendido = -1;
    int posicaoMaisVendido = -1;

    System.out.println("--- RELATÓRIO ---");
    for (int i = 0; i < 10; i++) {
        double totalObjeto = precos[i] * quantidades[i];
        totalVendasGeral = totalVendasGeral + totalObjeto;

        System.out.println("Objeto " + (i+1) + ": Quantidade=" + quantidades[i] + " | Unitário=R$" + precos[i] + " | Total=R$" + totalObjeto);

        if (totalObjeto > valorMaisVendido) {
            valorMaisVendido = totalObjeto;
            posicaoMaisVendido = i;
        }
    }

    double comissao = totalVendasGeral * 0.05;
    double salarioFinal = 545.00 + comissao;

    System.out.println("Total geral das vendas: R$ " + totalVendasGeral);
    System.out.println("Comissao: R$ " + comissao);
    System.out.println("Salario do vendedor: R$ " + salarioFinal);
    System.out.println("O objeto que rendeu mais esta na posicao " + posicaoMaisVendido + " (Rendeu R$ " + valorMaisVendido + ")");
}