package com.example.Employee;

import java.util.List;
import java.util.Scanner;

import org.hibernate.Session;
import org.hibernate.Transaction;

/**
 * Hello world!
 *
 */
public class App 
{
    public static void main( String[] args )
    {
       Scanner sc=new Scanner(System.in);
       
       
       Session session = HibernateUtil.getSessionFactory().openSession();
       Transaction tx = session.beginTransaction();
       
       while(true)
       {
    	   
       
       
       
       System.out.println("1.Insert");
       System.out.println("2.Display");
       System.out.println("3.Update");
       System.out.println("4.Delete");
       System.out.println("5.Exit");
       
       
       
       int choice=sc.nextInt();
       switch(choice)
       {
       case 1:  Employee em =new Employee();
    	   		System.out.println("Enter the EmployeeId");
       			em.setEmployeeId(sc.nextInt());
       			sc.nextLine();
       			System.out.println("Enter the Employee Name");
       			em.setEmployeeName(sc.nextLine());
       			System.out.println("Enter the Department");
       			em.setDepartment(sc.nextLine());
       			System.out.println("Enter the Salary");
       			em.setSalary(sc.nextInt());
       			sc.nextLine();
       			System.out.println("Enter the Joing Date");
       			em.setDate(sc.nextLine());
       			sc.nextLine();
       			session.persist(em);
       			tx.commit();
       			break;
       case 2:  System.out.println("-------Employee Table-----");
       			List<Employee> employees=session.createQuery("from Employee",Employee.class).list();
       			for(Employee e:employees)
       			{
       				System.out.println(e.getEmployeeId()+" "+e.getEmployeeName()+" "+e.getDepartment()+" "+
       								e.getSalary()+" "+e.getDate()
       			);
       			}
       			
       			tx.commit();
       			break;
       case 3:	System.out.println("Enter the id of Employee");
       			int eid=sc.nextInt();
       			Employee  up=session.get(Employee.class,eid);
       			if(up!=null)
       			{
       				sc.nextLine();
       				System.out.println("Enter the New Name");
       				up.setEmployeeName(sc.nextLine());
       				System.out.println("Enter the New Deparment");
       				up.setDepartment(sc.nextLine());
       				System.out.println("Enter the New Salary");
       				up.setSalary(sc.nextDouble());
       				sc.nextLine();
       				session.merge(up);

                    System.out.println("Updated Successfully");
       				
       			}
       			tx.commit();
       			break;
       			
       case 4:	System.out.println("Enter the Employee Id");
       			int eidd=sc.nextInt();
       			Employee upp=session.get(Employee.class, eidd);
       			if(upp!=null)
       			{
       				session.remove(upp);
       				System.out.println("Deleted Successfully");
       				tx.commit();
       			}
       			break;
       			
       case 5:	session.close();
       			sc.close();
       			System.exit(0);
       			
       			
       }
     }
       
        
    }
}
