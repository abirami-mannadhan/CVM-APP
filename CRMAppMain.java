package empty;

import java.util.List;
import java.util.Map;
import java.util.Scanner;

public class CRMAppMain {
 private static CRMManager manager = new CRMManager();

 public static void main(String[] args) {
     seedData();
     demoConsole();
 }

 private static void seedData() {
    
     User u1 = new User("Alice Johnson", "Sales", "alice@example.com", "9001112222");
     User u2 = new User("Bob Patel", "Support", "bob@example.com", "9002223333");
     SalesManager sm = new SalesManager("Clara Gomez", "clara@example.com", "9003334444", "North", true);

     manager.addUser(u1);
     manager.addUser(u2);
     manager.addUser(sm);

     
     Lead l1 = new Lead("Acme Corp", "John Doe", "9876543210", "NEW", 70, u1.getId());
     Lead l2 = new Lead("Beta LLC", "Jane Roe", "9123456780", "CONTACTED", 40, sm.getId());
     Lead l3 = new Lead("Gamma Inc", "Foo Bar", "9012345678", "QUALIFIED", 85, u1.getId());
     Lead l4 = new Lead("Acme Corp", "Zara Khan", "9009990001", "NEW", 30, sm.getId());

     manager.addLead(l1);
     manager.addLead(l2);
     manager.addLead(l3);
     manager.addLead(l4);
 }

 private static void demoConsole() {
     Scanner sc = new Scanner(System.in);
     System.out.println("=== Simple Console CRM Demo ===");
     boolean running = true;
     while (running) {
         System.out.println("\nChoose action: 1=list users, 2=list leads, 3=search lead by name, 4=search lead by phone, 5=list by status, 6=convert lead, 7=reports, 0=exit");
         System.out.print("Option: ");
         int opt = -1;
         try { opt = Integer.parseInt(sc.nextLine()); } catch (Exception e) { opt = -1; }
         switch (opt) {
             case 1:
                 System.out.println("-- Users --");
                 for (User u : manager.getAllUsers()) System.out.println(u);
                 break;
             case 2:
                 System.out.println("-- Leads --");
                 for (Lead l : manager.getAllLeads()) System.out.println(l);
                 break;
             case 3:
                 System.out.print("Enter name or company substring: ");
                 String q = sc.nextLine();
                 List<Lead> found = manager.search(q);
                 System.out.println("Found " + found.size() + " leads:");
                 for (Lead l : found) System.out.println(l);
                 break;
             case 4:
                 System.out.print("Enter phone digits: ");
                 String ph = sc.nextLine();
                 long phnum = 0;
                 try { phnum = Long.parseLong(ph); } catch (Exception e) { phnum = 0; }
                 List<Lead> f2 = manager.search(phnum);
                 System.out.println("Found " + f2.size() + " leads:");
                 for (Lead l : f2) System.out.println(l);
                 break;
             case 5:
                 System.out.print("Enter status (NEW/CONTACTED/QUALIFIED/CONVERTED): ");
                 String st = sc.nextLine();
                 List<Lead> lst = manager.listByStatus(st);
                 System.out.println("Found " + lst.size() + " leads:");
                 for (Lead l : lst) System.out.println(l);
                 break;
             case 6:
                 System.out.print("Enter lead id to convert: ");
                 int lid = Integer.parseInt(sc.nextLine());
                 System.out.print("Enter converting user id: ");
                 int uid = Integer.parseInt(sc.nextLine());
                 Customer c = manager.convertLead(lid, uid);
                 if (c != null) System.out.println("Converted: " + c);
                 else System.out.println("Lead not found.");
                 break;
             case 7:
                 showReports();
                 break;
             case 0:
                 running = false;
                 System.out.println("Exiting demo.");
                 break;
             default:
                 System.out.println("Invalid option.");
         }
     }
     sc.close();
 }

 private static void showReports() {
     System.out.println("-- Leads per owner --");
     Map<Integer, Long> map = manager.leadsPerOwner();
     for (Map.Entry<Integer, Long> e : map.entrySet()) {
         User u = manager.getUserById(e.getKey());
         System.out.printf("Owner: %s (id=%d) -> %d leads\n", u != null ? u.getName() : "Unknown", e.getKey(), e.getValue());
     }

     System.out.println("\n-- Conversions in last 7 days --");
     List<Customer> recent = manager.conversionsInLastDays(7);
     if (recent.isEmpty()) System.out.println("No conversions in the last 7 days.");
     else for (Customer c : recent) System.out.println(c);
 }
}


