import java.util.List;
import java.util.Scanner;

import org.hibernate.query.Query;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

public class EmpSave1 {
 public static void main(String []args) {
  Configuration cfg=new Configuration();
  cfg.configure("/hibernate.cfg.xml");
  SessionFactory sf=cfg.buildSessionFactory();
  Session session=sf.openSession();
  Scanner scan=new Scanner(System.in);
  
  while(true) {
   System.out.println("\n1.Insert Employee");
   System.out.println("2. Display Employee by ID");
   System.out.println("3. Delete Employee");
   System.out.println("4. Update Employee");
   System.out.println("5. Display all Employees");
   System.out.println("6. Exit");
   System.out.println("Enter your choice : ");
   int ch=scan.nextInt();
   switch(ch) {
   case 1:
    System.out.print("Enter name: ");
    scan.nextLine();
    String ename=scan.nextLine();
    System.out.print("Enter salary: ");
    double sal=scan.nextDouble();
    scan.nextLine();
    System.out.print("Enter Designition: ");
    String desig=scan.nextLine();
    
    Employee emp=new Employee(0,ename,sal,desig);
    Transaction tx=session.beginTransaction();
    session.save(emp);
    tx.commit();
    System.out.println("Employee Inserted Successfully.");
    break;
   
   case 2:
                // Display Employee
                System.out.print("Enter Employee ID: ");
                int eid = scan.nextInt();
                Employee e = session.get(Employee.class, eid);
                if (e != null) {
                    System.out.println(e);
                } else {
                    System.out.println("Employee not found!");
                }
                break;

    case 3:
                // Delete Employee
                System.out.print("Enter Employee ID to Delete: ");
                eid = scan.nextInt();
                e = session.get(Employee.class, eid);
                if (e != null) {
                    tx = session.beginTransaction();
                    session.delete(e);
                    tx.commit();
                    System.out.println("Employee Deleted Successfully.");
                } else {
                    System.out.println("Employee not found!");
                }
                break;

     case 4:
                // Update Employee
                System.out.print("Enter Employee ID to Update: ");
                eid = scan.nextInt();
                e = session.get(Employee.class, eid);
                if (e != null) {
                    System.out.print("Enter New Ename: ");
                    scan.nextLine();
                    ename = scan.nextLine();
                    System.out.print("Enter New Salary: ");
                    sal = scan.nextDouble();
                    scan.nextLine();
                    System.out.print("Enter New Designation: ");
                    desig = scan.nextLine();

                    e.setEname(ename);
                    e.setEsal(sal);
                    e.setDesig(desig);

                    tx = session.beginTransaction();
                    session.update(e);
                    tx.commit();
                    System.out.println("Employee Updated Successfully.");
                } else {
                    System.out.println("Employee not found!");
                }
                break;

     case 5:
                // Display All Employees
    	// Display All Employees
    	 Query<Employee> query = session.createQuery("FROM Employee", Employee.class);
    	 List<Employee> empList = query.list();

    	 System.out.println("\n****** Employee List ******");
    	 for (Employee empObj : empList) {
    	     System.out.println(empObj);
    	 }
    	 System.out.println("*******************************");
    	 break;

     case 6:
                // Exit
                System.out.println("Exiting...");
                session.close();
                sf.close();
                scan.close();
                System.exit(0);

            default:
                System.out.println("Invalid Option! Try Again.");
   }
  }
  
 }
}