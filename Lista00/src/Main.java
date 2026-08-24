void main() {
    Scanner entrada = new Scanner(System.in);

    char[] equipes = {'A', 'B', 'C', 'D', 'E', 'F', 'G', 'H', 'I', 'J', 'K', 'L', 'M', 'N', 'O', 'P'};

    equipes = jogarRodada(entrada, equipes);
    equipes = jogarRodada(entrada, equipes);
    equipes = jogarRodada(entrada, equipes);
    equipes = jogarRodada(entrada, equipes);

    IO.println("A equipe " + equipes[0] + " venceu o campeonato!");
}

static char[] jogarRodada(Scanner entrada, char[] equipes){
    char[] vencedores = new char[equipes.length / 2];

    for (int i = 0; i < equipes.length; i += 2) {

        IO.println("Jogo: " + equipes[i] + " x " + equipes[i + 1]);
        IO.print("Digite o resultado (Ex.: 2 1): ");

        String resultado = entrada.nextLine();
        String[] valores = resultado.split(" ");

        int placar1 = Integer.parseInt(valores[0]);
        int placar2 = Integer.parseInt(valores[1]);

        if (placar1 > placar2) {
            vencedores[i / 2] = equipes[i];
        }
        else {
            vencedores[i / 2] = equipes[i + 1];
        }
    }
    return vencedores;
}