import java.util.Scanner;

public class Main {
    public static Scanner LER = new Scanner(System.in);

    public static void main(String[] args) {
        System.out.print("Digite um endereço IP: ");
        String IP = lerIP();
        System.out.println();

        String[] IPSplitado = separar(IP);

        Integer[] IPConvertido = converterParaInteiro(IPSplitado);

        Integer IP1 = IPConvertido[0];
        Integer IP2 = IPConvertido[1];
        Integer IP3 = IPConvertido[2];
        Integer IP4 = IPConvertido[3];

        String classe = identificarClasse(IP1);
        System.out.println("O endereço IP " + IP + " pertence à " + classe + ".");

        String numeroRede = acharNumeroRede(classe, IP1, IP2, IP3, IP4);
        System.out.println("O número de rede é: " + numeroRede);
        String numeroRedeSplitado[] = separar(numeroRede);
        Integer[] numeroRedeConvertido = converterParaInteiro(numeroRedeSplitado);
        

        String numeroBroadcast = acharNumeroBroadcast(classe, IP1, IP2, IP3, IP4);
        System.out.println("O número de broadcast é: " + numeroBroadcast);
        String numeroBroadcastSplitado[] = separar(numeroBroadcast);
        Integer[] numeroBroadcastConvertido = converterParaInteiro(numeroBroadcastSplitado);

        String faixaInicial = calcularFaixaInicial(numeroRedeConvertido);
        System.out.println("O faixa inicial é: " + faixaInicial);

        String faixaFinal = calcularFaixaFinal(numeroBroadcastConvertido);
        System.out.println("O faixa final é: " + faixaFinal);


    }

    public static String lerIP() {
        return LER.next();
    }

    public static String[] separar(String numero) {
        return numero.split("\\.");
    }

    public static Integer[] converterParaInteiro(String[] numero) {
        Integer[] IPConvertido = new Integer[numero.length];

        for (int i = 0; i < numero.length; i++) {
            IPConvertido[i] = Integer.parseInt(numero[i]);
        }

        return IPConvertido;
    }

    public static String identificarClasse(Integer IP1) {
        String classe = null;
        if (IP1 >= 0 && IP1 <= 127) {
            classe = "Classe A";
        } else if (IP1 >= 128 && IP1 <= 191) {
            classe = "Classe B";
        } else if (IP1 >= 192 && IP1 <= 223) {
            classe = "Classe C";
        } else {
            classe = "Classe D ou E";
        }
        return classe;
    }

    public static String acharNumeroRede (String classe, Integer IP1, Integer IP2, Integer IP3, Integer IP4){
        String numeroRede = null;
        if(classe == "Classe A"){
            numeroRede = IP1 + ".0.0.0";
        }else if(classe == "Classe B"){
            numeroRede = IP1 + "." + IP2 + ".0.0";
        }else if(classe == "Classe C"){
            numeroRede = IP1 + "." + IP2 + "." + IP3 + ".0";
        }else{
            numeroRede = "É da classe D ou E, então não vou calcular a rede.";
        }
        return numeroRede;
    }

    public static String acharNumeroBroadcast(String classe, Integer IP1, Integer IP2, Integer IP3, Integer IP4){
        String numeroBroadcast = null;
        if(classe == "Classe A"){
            numeroBroadcast = IP1 + ".255.255.255";
        }else if(classe == "Classe B"){
            numeroBroadcast = IP1 + "." + IP2 + ".255.255";
        }else if(classe == "Classe C"){
            numeroBroadcast = IP1 + "." + IP2 + "." + IP3 + ".255";
        }else{
            numeroBroadcast = "É da classe D ou E, então não vou calcular o broadcast.";
        }
        return numeroBroadcast;
    }

    public static String calcularFaixaInicial(Integer[] numeroRedeConvertido){
        String faixaInicial = null;

        faixaInicial = numeroRedeConvertido[0] + "." + numeroRedeConvertido[1] + "." + numeroRedeConvertido[2] + "." + (numeroRedeConvertido[3] + 1);

        return faixaInicial;
    }

    public static String calcularFaixaFinal(Integer[] numeroBroadcastConvertido){
        String faixaFinal = null;

        faixaFinal = numeroBroadcastConvertido[0] + "." + numeroBroadcastConvertido[1] + "." + numeroBroadcastConvertido[2] + "." + (numeroBroadcastConvertido[3] - 1);

        return faixaFinal;
    }
}
