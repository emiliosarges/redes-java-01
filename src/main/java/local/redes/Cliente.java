package local.redes;

import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.net.Socket;
import java.util.Scanner;

/**
 * @author Emílio Adonay Sarges da Silva
 */

public class Cliente {
    private static Socket conexao;
    private static DataInputStream entrada;
    private static DataOutputStream saida;


    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        try {
            conexao = new Socket("127.0.0.1", 50000);

            saida = new DataOutputStream(conexao.getOutputStream());
            System.out.println("Digite um CPF para verificação");
            String cpf = scanner.nextLine();
            System.out.println("O CPF digitado foi " + cpf);
            saida.writeUTF(cpf);
            System.out.println("CPF enviado para o servidor para verificação...");

            entrada = new DataInputStream(conexao.getInputStream());
            System.out.println("Resposta recebida do servidor...");
            String resposta = entrada.readUTF();
            System.out.println(resposta);

            scanner.close();
            conexao.close();


        } catch (IOException e) {
            throw new RuntimeException(e);
        }

    }
}
