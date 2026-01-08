package org.example;

import java.util.Optional;

/**
 * Define o contrato de acesso às mensagens persistidas.
 * Implementações devem garantir consistência e isolamento
 * das operações de leitura.
 */
public interface InterfaceMessageRepository {

    /**
     * Retorna o total de mensagens disponíveis no repositório.
     *
     * @return número total de mensagens
     */
    long count();

    /**
     * Recupera uma mensagem pelo seu identificador.
     *
     * @param id identificador da mensagem
     * @return Optional contendo a mensagem, ou vazio se não existir
     */
    Optional<Message> findById(Integer id);

    /**
     * Retorna uma mensagem aleatória dentre as disponíveis.
     *
     * @return mensagem selecionada aleatoriamente
     * @throws IllegalStateException se não houver mensagens cadastradas
     */
    Message findRandom();
}
