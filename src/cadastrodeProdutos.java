import java.util.Scanner;

public class cadastrodeProdutos {
    public static void main(String[] args) throws Exception {
        Scanner scanner = new Scanner(System.in);

        int id[] = new int[50];
        int quantidadec[] = new int[50];
        int quantidadeV[] = new int[50];
        double precoV[] = new double[50];
        double precoC[] = new double[50];
        double balancoF[] = new double[50];

        int i = 0;
        boolean parar = false;
        int idproduto;
        int maislucro = 0, menoslucro = 0;

        // Cadastro dos 50 produtos ou menos
        while (!parar && i < 50) {
            System.out.println("Digite o id do produto (para finalizar digite qualquer número negativo): ");
            idproduto = scanner.nextInt();

            if (idproduto < 0) {
                System.out.println("Cadastro finalizado");
                parar = true;
            } else {
                id[i] = idproduto;

                System.out.println("Quanto custou o produto: ");
                precoC[i] = scanner.nextDouble();

                System.out.println("Qual a quantidade comprada: ");
                quantidadec[i] = scanner.nextInt();

                System.out.println("Por quanto o produto foi revendido: ");
                precoV[i] = scanner.nextDouble();

                System.out.println("Quantas vendas esse produto teve: ");
                quantidadeV[i] = scanner.nextInt();

                //balanço financeiro
                balancoF[i] = (precoV[i] * quantidadeV[i]) - (precoC[i] * quantidadec[i]);

                // Atualiza o mais e o menos lucrativo
                if (i > 0) {
                    if (balancoF[i] > balancoF[maislucro]) {
                        maislucro = i;
                    }
                    if (balancoF[i] < balancoF[menoslucro]) {
                        menoslucro = i;
                    }
                }

                i++;
            }
        }

        // Relatório final
        System.out.println("\n_________________________________________________");
        for (int j = 0; j < i; j++) {
            System.out.println("_______________________________________________");
            System.out.println("ID do produto: " + id[j]);
            System.out.printf("Balanço financeiro: R$ %.2f\n", balancoF[j]);

            if (balancoF[j] > 0) {
                System.out.println("Classificação: Produto lucrativo");
            } else if (balancoF[j] <= 0) {
                System.out.println("Classificação: Produto não lucrativo");
            } 
           
        }

        // Exibe os produtos mais e menos lucrativos
        if (i > 0) {
            System.out.println("\n__________________________________");
            System.out.println("Produto mais lucrativo:");
            System.out.println("ID: " + id[maislucro] + " | Balanço: R$ " + String.format("%.2f", balancoF[maislucro]));

            System.out.println("\nProduto menos lucrativo:");
            System.out.println("ID: " + id[menoslucro] + " | Balanço: R$ " + String.format("%.2f", balancoF[menoslucro]));
        }

        scanner.close();
    }
}
