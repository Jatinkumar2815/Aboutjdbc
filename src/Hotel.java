import java.sql.*;
import java.util.Scanner;

public class Hotel {
     private static final String url = "jdbc:mysql://localhost:3306/Hotel_db";
         private static final String username = "root";
          private static final String password = "Jatin@12";
    public static void main(String [] args)throws ClassNotFoundException, SQLException{
       
          try{
            Class.forName("com.musql.cj.jdbc.Driver");
          }
          catch(ClassNotFoundException e){
               System.out.println(e.getMessage());
          }
          try{
            Connection con = DriverManager.getConnection(url,username,password);
            while(true){
                System.out.println();
                System.out.println("HOTEL MANAGEMENT SYSTEM");
                Scanner sc = new Scanner(System.in);
                System.out.println("1. RESERVE A ROOM");
                System.out.println("2. VIEW RESERVATIONS");
                System.out.println("3. GET ROOM NUMBER");
                System.out.println("4. UPDATE RESERVATIONS");
                System.out.println("5. DELETE RESERVATIONS");
                System.out.println("6. EXIT");
                System.out.println("CHOOSE AN OPTION");
                int choice  = sc.nextInt();

            }

          }
          catch(SQLDataException e){

          }

           
    }
    
}
