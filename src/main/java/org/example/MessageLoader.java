package org.example;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;

import java.io.BufferedReader;
import java.io.InputStreamReader;

/**
 * Responsável por carregar mensagens a partir de um arquivo texto
 * e persistí-las no banco de dados. O carregamento ocorre apenas
 * se o banco estiver vazio.
 */
public class MessageLoader{

    private final EntityManagerFactory emf;

    public MessageLoader(EntityManagerFactory emf) {
        this.emf = emf;
    }

    /**
     * Realiza o carregamento inicial das mensagens, caso não
     * existam registros previamente persistidos.
     */
    public void loadIfEmpty() {
        EntityManager em = emf.createEntityManager();

        try {
            long count = em.createQuery(
                    "SELECT COUNT(m) FROM Message m", Long.class
            ).getSingleResult();

            if (count > 0) return;

            BufferedReader reader = new BufferedReader(
                    new InputStreamReader(
                            getClass().getClassLoader()
                                    .getResourceAsStream("messages.txt")
                    )
            );

            int total = Integer.parseInt(reader.readLine());

            em.getTransaction().begin();

            for (int i = 1; i <= total; i++) {
                String content = reader.readLine();

                if (content == null || content.length() > 100) {
                    throw new IllegalStateException("Mensagem inválida");
                }

                Message msg = new Message(i, content);
                em.persist(msg);
            }

            em.getTransaction().commit();

        } catch (Exception e) {
            em.getTransaction().rollback();
            throw new RuntimeException(e);
        } finally {
            em.close();
        }
    }
}

