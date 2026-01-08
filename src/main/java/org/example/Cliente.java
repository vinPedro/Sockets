package org.example;

import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.net.Socket;
import java.util.Scanner;

/**
 * Cliente do serviço de mensagens.
 *
 * <p>
 * Esta aplicação estabelece uma conexão TCP com o servidor de mensagens
 * e permite que o cliente realize múltiplas requisições utilizando
 * a mesma conexão (modo persistente).
 * </p>
 *
 * <p>
 * O cliente segue rigorosamente o protocolo definido pelo serviço,
 * enviando ao servidor, nesta ordem:
 * </p>
 *
 * <ul>
 *   <li>Um número inteiro representando a mensagem solicitada</li>
 *   <li>Um valor booleano indicando se a conexão deve ser encerrada</li>
 * </ul>
 *
 * <p>
 * O cliente encerra explicitamente a conexão após indicar o término.
 * </p>
 */
public class Cliente {

    public static void main(String[] args) throws IOException {

        // Estabelece conexão TCP com o servidor
        Socket socket = new Socket("localhost", 5000);

        DataInputStream in = new DataInputStream(socket.getInputStream());
        DataOutputStream out = new DataOutputStream(socket.getOutputStream());

        Scanner entrada = new Scanner(System.in);
        boolean conexao;

        // Loop de comunicação persistente
       do{
           System.out.println("Digite um número: ");
           out.writeInt(entrada.nextInt());

           System.out.println("Encerrar conexão: ");
           conexao = entrada.nextBoolean();
           out.writeBoolean(conexao);

           // Recebe resposta do servidor conforme protocolo
           byte type = in.readByte();
           byte[] buffer = new byte[100];
           in.readFully(buffer);

           System.out.println(new String(buffer).trim());

       }while (!conexao);

        // Liberação explícita de recursos
        entrada.close();
        socket.close();
    }
}