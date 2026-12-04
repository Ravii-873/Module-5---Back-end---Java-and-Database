package dev.ravi;

// import java.util.List;

// import dev.ravi.model.*;
import jakarta.persistence.*;

public class Main {
    public static void main(String[] args) {
        EntityManagerFactory emf = Persistence.createEntityManagerFactory("jpa-exercise");
        EntityManager em = emf.createEntityManager();

        try {
            // System.out.println("\n=== Conexão bem sucedida! ===\n");

            // em.getTransaction().begin();
            // Events event = new Events("Feira do Rolo", "2026-12-11", "Porto Alegre");
            // em.persist(event);
            // System.out.println("Evento salvo. Id: " + event.getEventId());
            // em.getTransaction().commit();

            // em.getTransaction().begin();
            // Events foundEvent = em.find(Events.class, event.getEventId());
            // if(foundEvent != null)
            //     System.out.println("\nEvento encontrado: " + foundEvent.getName());
            // em.getTransaction().commit();

            // em.getTransaction().begin();
            // Participants newParticipant1 = new Participants("Ravi", "ravi.petry.schwonke@gmail.com");
            // Participants newParticipant2 = new Participants("Arthur", "epping.arthur@gmail.com");
            // em.persist(newParticipant1);
            // em.persist(newParticipant2);
            // System.out.println("\nParticipante salvo. Id: " + newParticipant1.getParticipantId());
            // System.out.println("Participante salvo. Id: " + newParticipant2.getParticipantId());
            // em.getTransaction().commit();

            // List<Participants> participantsList = 
            //     em
            //     .createQuery("SELECT p FROM Participants p", Participants.class)
            //     .getResultList();
            // System.out.println("\n===");
            // participantsList.forEach(p -> {
            //     System.out.println("{");
            //     System.out.println("  " + p.getParticipantId() + ",");
            //     System.out.println("  " + p.getName() + ",");
            //     System.out.println("  " + p.getEmail() + "");
            //     System.out.println("}\n===");
            // });

            // em.getTransaction().begin();
            // Participants toUpdate = em.find(Participants.class, 4L);
            // if(toUpdate != null){
            //     toUpdate.setEmail("novoemaildeartwii@gmail.com");
            //     em.merge(toUpdate);
            // }
            // em.getTransaction().commit();

            // em.getTransaction().begin();
            // Participants toDelete = em.find(Participants.class, 6L);
            // if(toDelete != null){
            //     em.remove(toDelete);
            //     System.out.println("\n\nUsuário removido!");
            // }
            // em.getTransaction().commit();

        } finally {
            if(em != null && em.isOpen())
                em.close();
            if(emf != null && emf.isOpen())
                emf.close();
        }
    }
}