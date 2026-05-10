package local.redes;

import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.net.ServerSocket;
import java.net.Socket;

/**
 * @author Emílio Adonay Sarges da Silva
 */

public class Servidor {
    private static ServerSocket servidor;
    private static Socket conexao;
    private static DataInputStream entrada;
    private static DataOutputStream saida;

    private static boolean validarCPF(String cpf) {
        cpf = cpf.replaceAll("[^0-9]", "");

        if (cpf.length() != 11) {
            return false;
        }

        if (cpf.matches("(\\d)\\1{10}")) {
            return false;
        }

        int soma = 0;

        for (int i = 0; i < 9; i++) {
            int numero = cpf.charAt(i) - '0';
            soma += numero * (10 - i);
        }

        int resto = soma % 11;
        int primeiroDigito = (resto < 2) ? 0 : 11 - resto;

        soma = 0;

        for (int i = 0; i < 10; i++) {
            int numero = cpf.charAt(i) - '0';
            soma += numero * (11 - i);
        }

        resto = soma % 11;
        int segundoDigito = (resto < 2) ? 0 : 11 - resto;

        return primeiroDigito == cpf.charAt(9) - '0'
                && segundoDigito == cpf.charAt(10) - '0';
    }


    public static void main(String[] args) {

        try {
            int porta = 50000;
            servidor = new ServerSocket(porta);
            System.out.println("Iniciando conexão através da porta " + porta + ".");
            conexao = servidor.accept();
            System.out.println("Conexão estabelecida.");

            String cpf;
            entrada = new DataInputStream(conexao.getInputStream());
            cpf = entrada.readUTF();

            String resultado = (validarCPF(cpf)) ? "Este CPF é válido" : "Este CPF é inválido";

            saida = new DataOutputStream(conexao.getOutputStream());
            saida.writeUTF(resultado);

            conexao.close();
            System.out.println("Conexão finalizada.");

        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
}
