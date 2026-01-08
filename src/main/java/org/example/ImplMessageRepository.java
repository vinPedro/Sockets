package org.example;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;
import java.util.Optional;
import java.util.Random;

/**
 * Implementação do repositório de mensagens utilizando JPA.
 * O acesso ao banco é realizado por meio de EntityManager.
 */
public class ImplMessageRepository implements InterfaceMessageRepository {

    private static final EntityManagerFactory emf =
            Persistence.createEntityManagerFactory("messagesPU");

    private final Random random = new Random();

    @Override
    public long count() {
        EntityManager em = emf.createEntityManager();
        try {
            return em.createQuery(
                    "SELECT COUNT(m) FROM Message m", Long.class
            ).getSingleResult();
        } finally {
            em.close();
        }
    }

    @Override
    public Optional<Message> findById(Integer id) {
        EntityManager em = emf.createEntityManager();
        try {
            return Optional.ofNullable(em.find(Message.class, id));
        } finally {
            em.close();
        }
    }

    @Override
    public Message findRandom() {
        EntityManager em = emf.createEntityManager();
        try {
            long total = count();

            if (total == 0) {
                throw new IllegalStateException("Não há mensagens cadastradas");
            }

            int index = random.nextInt((int) total);

            return em.createQuery(
                            "SELECT m FROM Message m", Message.class
                    )
                    .setFirstResult(index)
                    .setMaxResults(1)
                    .getSingleResult();

        } finally {
            em.close();
        }
    }
}

