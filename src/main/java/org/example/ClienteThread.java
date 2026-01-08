package org.example;

import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.net.Socket;

/**
 * Thread responsável por atender um único cliente conectado.
 * Implementa comunicação persistente conforme o protocolo definido.
 *
 * Protocolo:
 * Requisição:
 * - int: número da mensagem (0 = aleatória)
 * - boolean: flag de encerramento
 *
 * Resposta:
 * - byte: tipo (0 = sucesso, 1 = erro)
 * - byte[100]: conteúdo da mensagem
 */
public class ClienteThread extends Thread{

    private final Socket socket;
    private final InterfaceMessageRepository repository;

    public ClienteThread( Socket socket, InterfaceMessageRepository repository) {
        this.repository = repository;
        this.socket = socket;
    }

    @Override
    public void run() {
        try (
                DataInputStream in = new DataInputStream(socket.getInputStream());
                DataOutputStream out = new DataOutputStream(socket.getOutputStream())
        ) {
            boolean keepRunning = true;

            while (keepRunning) {
                int request = in.readInt();
                boolean close = in.readBoolean();

                String response;
                byte type;

                if (request < 0 || request > repository.count()) {
                    type = 1;
                    response = "Número inválido. Valores válidos: 0 a " + repository.count();
                } else if (request == 0) {
                    type = 0;
                    response = repository.findRandom().getContent();
                } else {
                    type = 0;
                    response = repository.findById(request)
                            .map(Message::getContent)
                            .orElse("Mensagem não encontrada");
                }

                out.writeByte(type);
                out.writeBytes(String.format("%-100s", response));

                if (close) {
                    System.out.println("Cliente desconectado!");
                    keepRunning = false;
                    socket.close();
                }
            }
        } catch (IOException e) {
            // conexão encerrada abruptamente
        }
    }
}
