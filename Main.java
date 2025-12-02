import java.util.Scanner;
import java.security.MessageDigest;

/*
  Sistema para o nosso trabalho da A3:
  - Conversões entre bases numéricas
  - Operações lógicas básicas
  - Criptografia simples (Cifra de César) e Hash SHA-256
 */
public class Main {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int opcao;

        do {
            System.out.println("\n");
            System.out.println("1 - Conversões de Bases");
            System.out.println("2 - Operações Lógicas");
            System.out.println("3 - Criptografia César");
            System.out.println("4 - Hash SHA-256");
            System.out.println("0 - Sair");
            System.out.print("Escolha uma opção: ");
            opcao = sc.nextInt();
            sc.nextLine(); 

            switch (opcao) {
                case 1:
                    menuConversoes(sc);
                    break;
                case 2:
                    menuOperacoesLogicas(sc);
                    break;
                case 3:
                    menuCifraCesar(sc);
                    break;
                case 4:
                    menuSHA256(sc);
                    break;
                case 0:
                    System.out.println("Encerrando o sistema.");
                    break;
                default:
                    System.out.println("Opção inválida!");
            }

        } while (opcao != 0);

        sc.close();
    }

    // 1. MÓDULO DE CONVERSÕES ENTRE BASES
    public static void menuConversoes(Scanner sc) {
        int opcao;

        do {
            System.out.println("\n--- Conversões de Bases Numéricas ---");
            System.out.println("1 - Binário → Decimal");
            System.out.println("2 - Decimal → Binário");
            System.out.println("3 - Hexadecimal → Decimal");
            System.out.println("4 - Decimal → Hexadecimal");
            System.out.println("5 - Binário ↔ Hexadecimal (Opcional)");
            System.out.println("0 - Voltar");
            System.out.print("Escolha: ");
            opcao = sc.nextInt();
            sc.nextLine();

            switch (opcao) {
                case 1:
                    System.out.print("Digite um número binário: ");
                    String bin = sc.nextLine();
                    System.out.println("Decimal: " + Integer.parseInt(bin, 2));
                    break;

                case 2:
                    System.out.print("Digite um número decimal: ");
                    int dec = sc.nextInt();
                    System.out.println("Binário: " + Integer.toBinaryString(dec));
                    break;

                case 3:
                    System.out.print("Digite um hexadecimal (sem 0x): ");
                    String hex = sc.nextLine();
                    System.out.println("Decimal: " + Integer.parseInt(hex, 16));
                    break;

                case 4:
                    System.out.print("Digite um número decimal: ");
                    int dec2 = sc.nextInt();
                    System.out.println("Hexadecimal: " + Integer.toHexString(dec2).toUpperCase());
                    break;

                case 5:
                    System.out.print("Digite um binário: ");
                    String bin2 = sc.nextLine();
                    String hexFromBin = Integer.toHexString(Integer.parseInt(bin2, 2)).toUpperCase();
                    System.out.println("Hexadecimal: " + hexFromBin);
                    break;

                case 0:
                    break;

                default:
                    System.out.println("Opção inválida!");
            }

        } while (opcao != 0);
    }

    // 2. MÓDULO DE OPERAÇÕES LÓGICAS
    public static void menuOperacoesLogicas(Scanner sc) {
        int opcao;

        do {
            System.out.println("\n--- Operações Lógicas ---");
            System.out.println("1 - AND");
            System.out.println("2 - OR");
            System.out.println("3 - NOT");
            System.out.println("0 - Voltar");
            System.out.print("Escolha: ");
            opcao = sc.nextInt();
            sc.nextLine();

            switch (opcao) {
                case 1:
                    System.out.print("Digite o primeiro valor binário: ");
                    String a = sc.nextLine();
                    System.out.print("Digite o segundo valor binário: ");
                    String b = sc.nextLine();
                    System.out.println("Resultado AND: " + opAND(a, b));
                    break;

                case 2:
                    System.out.print("Digite o primeiro valor binário: ");
                    String c = sc.nextLine();
                    System.out.print("Digite o segundo valor binário: ");
                    String d = sc.nextLine();
                    System.out.println("Resultado OR: " + opOR(c, d));
                    break;

                case 3:
                    System.out.print("Digite um valor binário: ");
                    String x = sc.nextLine();
                    System.out.println("Resultado NOT: " + opNOT(x));
                    break;

                case 0:
                    break;

                default:
                    System.out.println("Opção inválida!");
            }

        } while (opcao != 0);
    }

    // Função AND bit a bit
    public static String opAND(String a, String b) {
        StringBuilder result = new StringBuilder();
        int len = Math.min(a.length(), b.length());

        // Operação bit a bit
        for (int i = 0; i < len; i++) {
            char bitA = a.charAt(i);
            char bitB = b.charAt(i);

            result.append((bitA == '1' && bitB == '1') ? '1' : '0');
        }

        return result.toString();
    }

    // Função OR bit a bit
    public static String opOR(String a, String b) {
        StringBuilder result = new StringBuilder();
        int len = Math.min(a.length(), b.length());

        for (int i = 0; i < len; i++) {
            char bitA = a.charAt(i);
            char bitB = b.charAt(i);

            result.append((bitA == '1' || bitB == '1') ? '1' : '0');
        }

        return result.toString();
    }

    // Função NOT bit a bit
    public static String opNOT(String x) {
        StringBuilder result = new StringBuilder();

        for (char bit : x.toCharArray()) {
            result.append(bit == '1' ? '0' : '1');
        }

        return result.toString();
    }

    // 3. MÓDULO CIFRA DE CÉSAR
    public static void menuCifraCesar(Scanner sc) {
        System.out.println("\n--- Cifra de César ---");
        System.out.print("Digite a mensagem: ");
        String msg = sc.nextLine();
        System.out.print("Digite o deslocamento (ex: 3): ");
        int shift = sc.nextInt();
        sc.nextLine();

        String criptografado = cifraCesar(msg, shift);

        System.out.println("Mensagem Original: " + msg);
        System.out.println("Criptografado: " + criptografado);
    }

    // Implementação da Cifra de César
    public static String cifraCesar(String msg, int shift) {
        StringBuilder result = new StringBuilder();

        for (char c : msg.toCharArray()) {
            if (Character.isLetter(c)) {
                char base = Character.isUpperCase(c) ? 'A' : 'a';
                char novo = (char) ((c - base + shift) % 26 + base);
                result.append(novo);
            } else {
                result.append(c); // mantém espaços e símbolos
            }
        }

        return result.toString();
    }

    // 4. MÓDULO HASH SHA-256
    public static void menuSHA256(Scanner sc) {
        try {
            System.out.println("\n--- Hash SHA-256 ---");
            System.out.print("Digite a mensagem: ");
            String msg = sc.nextLine();

            String hash = gerarSHA256(msg);

            System.out.println("Mensagem Original: " + msg);
            System.out.println("SHA-256: " + hash);

        } catch (Exception e) {
            System.out.println("Erro ao gerar hash: " + e.getMessage());
        }
    }

    // Função que gera o SHA-256 de um texto
    public static String gerarSHA256(String texto) throws Exception {
        MessageDigest digest = MessageDigest.getInstance("SHA-256");
        byte[] hashBytes = digest.digest(texto.getBytes("UTF-8"));

        // Converte para hexadecimal
        StringBuilder hex = new StringBuilder();
        for (byte b : hashBytes) {
            hex.append(String.format("%02x", b));
        }

        return hex.toString();
    }
}