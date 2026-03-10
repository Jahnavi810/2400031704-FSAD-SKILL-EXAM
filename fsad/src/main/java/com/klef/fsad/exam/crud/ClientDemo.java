package com.klef.fsad.exam.crud;

import java.util.Date;
import java.util.Scanner;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

public class ClientDemo {

    public static void main(String args[]) {
        ClientDemo controller = new ClientDemo();

        //controller.addVehicle();
        controller.updateVehicle();
    }

    public void addVehicle() {
        Configuration cfg = new Configuration();
        cfg.configure("hibernate.cfg.xml");

        SessionFactory sf = cfg.buildSessionFactory();
        Session session = sf.openSession();

        Vehicle v = new Vehicle();
        v.setName("Car");
        v.setDescription("Four Wheeler");
        v.setDate(new Date());
        v.setStatus("Available");

        Transaction t = session.beginTransaction();

        session.persist(v);

        t.commit();

        System.out.println("Vehicle Inserted Successfully");

        session.close();
        sf.close();
    }

    public void updateVehicle() {
        Configuration cfg = new Configuration();
        cfg.configure("hibernate.cfg.xml");

        SessionFactory sf = cfg.buildSessionFactory();
        Session session = sf.openSession();

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter Vehicle ID:");
        int id = sc.nextInt();

        Vehicle v = session.find(Vehicle.class, id);

        Transaction t = session.beginTransaction();

        if (v != null) {

            System.out.println("Enter Vehicle Name:");
            String name = sc.next();

            System.out.println("Enter Vehicle Status:");
            String status = sc.next();

            v.setName(name);
            v.setStatus(status);

            t.commit();

            System.out.println("Vehicle Updated Successfully");
        } 
        else {
            System.out.println("Vehicle ID Not Found");
        }

        session.close();
        sf.close();
        sc.close();
    }
}
