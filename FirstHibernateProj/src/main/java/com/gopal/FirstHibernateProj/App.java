package com.gopal.FirstHibernateProj;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;
import org.hibernate.service.ServiceRegistry;
import org.hibernate.service.ServiceRegistryBuilder;

/**
 * Hello world!
 *
 */
public class App 
{
    public static void main( String[] args )
    {
       
    	AlienName an = new AlienName();
    	          an.setFname("Akullo");
    	          an.setLname("Zipporah");
    	          an.setMname("Favor");
    	
    	Alien telusko = new Alien();
    	     telusko.setAid(101);
    	     telusko.setColor("Yellow");
    	     telusko.setAname(an);
    	      
    	      Configuration con = new Configuration().configure().addAnnotatedClass(Alien.class);
    	      
    	      ServiceRegistry reg = new ServiceRegistryBuilder().applySettings(con.getProperties()).buildServiceRegistry();
    	      
    	      SessionFactory sf = con.buildSessionFactory(reg);
    	      
    	      Session session = sf.openSession();
    	      
    	      Transaction tx = session.beginTransaction();
    	      
    	      session.save(telusko);
    	      
    	      tx.commit();
    	      
    	      System.out.println(telusko);
    }  	        
}
