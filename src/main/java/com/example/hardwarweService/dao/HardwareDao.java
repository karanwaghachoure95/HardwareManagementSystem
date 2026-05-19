package com.example.hardwarweService.dao;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;
import org.hibernate.query.Query;

import com.example.hardwarweService.entity.Register;

@Repository
public class HardwareDao {

	@Autowired
	private SessionFactory factory;
	
	public String save(Register user) {
	    Session session = null;
	    Transaction transaction = null;
	    try {
	        session = factory.openSession();
	        
	        Query<Long> query = session.createQuery("SELECT count(R) FROM Register R WHERE R.username = :un", Long.class);
	        query.setParameter("un", user.getUsername());
	        if (query.uniqueResult() > 0) {
	            return "duplicate"; 
	        }

	        transaction = session.beginTransaction();
	        session.save(user);
	        transaction.commit();
	        return "success";
	        
	    } catch (Exception e) {
	        if (transaction != null) transaction.rollback();
	        e.printStackTrace();
	        return "error";
	    } finally {
	        if (session != null) session.close();
	    }
	}

	public Register findByUsernameAndPassword(String username, String password) {
	    Session session = null;
	    Register user = null;
	    try {
	        session = factory.openSession();
	        
	        String hql = "FROM Register WHERE username = :un AND password = :pw";
	        Query<Register> query = session.createQuery(hql, Register.class);
	        
	        query.setParameter("un", username);
	        query.setParameter("pw", password);
	        
	        user = query.uniqueResult();
	        
	    } catch (Exception e) {
	        System.out.println("Error in Login DAO: " + e.getMessage());
	        e.printStackTrace();
	    } finally {
	        
	        if (session != null) {
	            session.close();
	        }
	    }
	    return user; 
	}

}
