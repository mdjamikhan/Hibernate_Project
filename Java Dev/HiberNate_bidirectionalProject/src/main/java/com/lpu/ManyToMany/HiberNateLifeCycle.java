package com.lpu.ManyToMany;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.EntityTransaction;
import jakarta.persistence.Persistence;

public class HiberNateLifeCycle {
    public static void main(String[] args) {

        EntityManagerFactory emf = Persistence.createEntityManagerFactory("dev");
        EntityManager em = emf.createEntityManager();
        EntityTransaction tr = em.getTransaction();

        //  TRANSIENT state (new object, not in DB, not in persistence context)
        Student stu = new Student();
        stu.setId(13);
        stu.setName("ali");
        stu.setPhone("987646");

        // PERSISTENT state
        tr.begin();
        em.persist(stu);   // now stu is managed (persistent)

         stu.setName("samir");    

        tr.commit();   
        //  DETACHED state

        // Change after detach (will NOT auto-save)
        stu.setName("aka");

         EntityManager em2 = emf.createEntityManager();
        EntityTransaction tr2 = em2.getTransaction();

        tr2.begin();
        Student managedStu = em2.merge(stu);  // returns managed (persistent) instance
        tr2.commit();
 

         
    }
}
