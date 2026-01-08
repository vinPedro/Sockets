package org.example;

import jakarta.persistence.*;

/**
 * Entidade que representa uma mensagem do serviço.
 * Cada mensagem possui um identificador único e
 * conteúdo textual com até 100 caracteres.
 */
@Entity
@Table(name = "messages")
public class Message {

    @Id
    private Integer id;

    @Column(length = 100, nullable = false)
    private String content;

    /**
     * Construtor protegido exigido pelo JPA.
     */
    protected Message() {
    }

    public Message(String content) {
        this.content = content;
    }

    /**
     * Constrói uma mensagem com identificador e conteúdo.
     *
     * @param id identificador da mensagem
     * @param content conteúdo textual
     */
    public Message(Integer id, String content) {
        this.id = id;
        this.content = content;
    }

    public Integer getId() {
        return id;
    }

    public String getContent() {
        return content;
    }
}
