package com;

import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;

public class HIbernateUtil {
    private static SessionFactory factory;
    static {
        factory=new Configuration().configure().addAnnotatedClass(Books.class).buildSessionFactory();
    }
    public static SessionFactory getSessionFactory(){
        return factory;
    }
}
