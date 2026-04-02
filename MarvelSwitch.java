import java.util.Scanner;

public class MarvelSwitch {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Escolha um herói:");
        System.out.println("1 - Homem de Ferro");
        System.out.println("2 - Capitão América");
        System.out.println("3 - Thor");

        int opcao = sc.nextInt();
        String resultado;

        switch (opcao) {

            case 1:
                resultado = "Gênio, bilionário, playboy, filantropo.";
                break;

            case 2:
                resultado = "O primeiro vingador.";
                break;

            case 3:
                resultado = "Deus do trovão.";
                break;

            default:
                resultado = "Opção inválida.";
                break;
        }

        System.out.println(resultado);

        sc.close();
    }
}