void main() {
    Scanner sc = new Scanner(System.in);
    System.out.println("Digite o valor de x:");
    int x = sc.nextInt();
    int fatorial = 1;

    for (int i = 1; i <= x; i++) {
        fatorial = fatorial * i;
    }

    System.out.println(x + "! = " + fatorial);
}