package com.lpu.dao;

import com.lpu.entity.Student;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.EntityTransaction;
import jakarta.persistence.Persistence;

public class StudentDao {

    private EntityManagerFactory emf = Persistence.createEntityManagerFactory("dev");

    public Student saveStudent(Student s) {
        EntityManager em = emf.createEntityManager();
        EntityTransaction tr = em.getTransaction();

        tr.begin();
        em.persist(s);
        tr.commit();

        em.close();
        return s;
    }

    public void updateStudentMarks(int id, double newMarks) {
        EntityManager em = emf.createEntityManager();
        EntityTransaction tr = em.getTransaction();

        Student s = em.find(Student.class, id); // ✅ use SAME EntityManager

        if (s != null) {
            tr.begin();
            s.setMarks(newMarks);
            em.merge(s);
            tr.commit();
            em.close();
            System.out.println("Student marks updated");
            return;
        }

        em.close();
        System.out.println("Student not exist");
    }

    public Student findStudentById(int id) {
        EntityManager em = emf.createEntityManager();
        Student s = em.find(Student.class, id);
        em.close();
        return s;
    }

    public void deleteStudentById(int id) {
        EntityManager em = emf.createEntityManager();
        EntityTransaction tr = em.getTransaction();

        Student s = em.find(Student.class, id);

        if (s != null) {
            tr.begin();
            em.remove(s);
            tr.commit();
            em.close();
            System.out.println("Student deleted");
            return;
        }

        em.close();
        System.out.println("Student not exist");
    }
}
