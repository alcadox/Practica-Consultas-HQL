package util;

import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;

public class HibernateUtil {

    private static SessionFactory sessionFactory;

    //hibernate.cfg.xml por defecto)
    public static SessionFactory getSessionFactory() {
        if (sessionFactory == null) {
            sessionFactory = new Configuration()
                    .configure() // busca hibernate.cfg.xml
                    .buildSessionFactory();
        }
        return sessionFactory;
    }

    // metodo alternativo
    public static SessionFactory getSessionFactory(String cfg) {
        if (sessionFactory == null) {
            sessionFactory = new Configuration()
                    .configure(cfg)
                    .buildSessionFactory();
        }
        return sessionFactory;
    }

    public static void shutdown() {
        if (sessionFactory != null) {
            sessionFactory.close();
            sessionFactory = null;
        }
    }
}
