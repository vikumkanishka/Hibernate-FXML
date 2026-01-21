package edu.icet;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

public class Main {
    public static void main(String[] args) {
        Student student = new Student();
        student.setId(3);
        student.setName("ShakaBoom");
        student.setAge("20");

        Configuration configuration = new Configuration();
        configuration.addAnnotatedClass(edu.icet.Student.class);
        configuration.configure("hibernate.cfg.xml");

        SessionFactory factory = configuration.buildSessionFactory();

        Session session = factory.openSession();

        Transaction transaction = session.beginTransaction();

//        session.persist(student);

//        session.remove(student);

        session.remove(session.find(Student.class,"1"));

        transaction.commit();

        session.close();
        factory.close();
    }
}