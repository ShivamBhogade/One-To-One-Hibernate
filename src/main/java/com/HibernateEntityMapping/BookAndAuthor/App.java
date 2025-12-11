package com.HibernateEntityMapping.BookAndAuthor;

import java.util.Scanner;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

/**
 * Hello world!
 */
public class App {
    public static void main(String[] args) {
        
    			Scanner sc = new Scanner(System.in);
    			System.out.println("Enter Author details:");
    			System.out.println("Enter name, Enter gender, Enter age, Enter address:");
    			String name = sc.next();
    			String gender = sc.next();
    			int age = sc.nextInt();
    			sc.nextLine(); // consume the newline
    			String address = sc.nextLine();
    			Author author = new Author(name, gender,age, address);
    			System.out.println("Enter Book details:");
    			System.out.println("Enter name, Enter price, Enter pages:");
    			Book book = new Book(sc.next(), sc.nextInt(), sc.nextInt(), author);
    			
    			//load congiguration and build session factory
    			SessionFactory factory = new Configuration().configure("hibernate.cfg.xml").buildSessionFactory();
    			
    			//open session
    			Session session = factory.openSession();
    			//begin transaction
    			Transaction transaction =session.beginTransaction();
    			//save the book object
    			session.persist(book);
    			//commit transaction
    			transaction.commit();
    			//close session
    			session.close();
    			System.out.println("Data saved successfully!");
    			
    			
    }
}
