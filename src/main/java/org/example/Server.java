package org.example;

import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;

import java.io.IOException;
import java.net.ServerSocket;
import java.net.Socket;

/**
 * Servidor principal do serviço de mensagens.
 *
 * <p>
 * Esta classe é responsável por:
 * <ul>
 *   <li>Inicializar a camada de persistência (JPA)</li>
 *   <li>Carregar as mensagens a partir do arquivo texto, se necessário</li>
 *   <li>Abrir um socket TCP para escutar conexões de clientes</li>
 *   <li>Criar uma thread dedicada para cada cliente conectado</li>
 * </ul>
 *
 * <p>
 * O servidor utiliza uma arquitetura paralela baseada no modelo
 * <em>thread-per-connection</em>, permitindo o atendimento simultâneo
 * de múltiplos clientes.
 */
public class Server {

    public static void main(String[] args) throws IOException {

        // Inicializa o EntityManagerFactory a partir do persistence.xml
        EntityManagerFactory emf =
                Persistence.createEntityManagerFactory("messagesPU");

        // Carrega mensagens do arquivo texto apenas se o banco estiver vazio
        new MessageLoader(emf).loadIfEmpty();

        // Instancia o repositório responsável pelo acesso às mensagens
        InterfaceMessageRepository repository =
                new ImplMessageRepository();

        // Cria o ServerSocket para escutar conexões TCP
        ServerSocket serverSocket = new ServerSocket(5000);

        // Loop principal do servidor: aceita conexões continuamente
        while (true){
            Socket client = serverSocket.accept();
            System.out.println("Cliente conectado!");

            // Cria uma thread dedicada para atender o cliente
            new ClienteThread(client, repository).start();
        }
    }
}
