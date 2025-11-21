import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class App {
    public static void main(String[] args) throws ClassNotFoundException {
         String url = "jdbc:mysql://localhost:3306/mydatabase";
         String username = "root";
         String password = "Jatin@12";
         // Insertion in database
        // String query = "INSERT INTO employees(id,name,job_tittle,salary) VALUES(4,'sonu','web developer',80000)";
         
        // DELETION IN DATABASE;
       // String query = "DELETE FROM employees Where id=4;";
        // UPDATE THE DATABASE;
        String query = "UPDATE emplOYEES SET name = 'jatin'WHERE id=1;";
        
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            System.out.println(" MySQL JDBC Driver Loaded Successfully!");
        } catch (ClassNotFoundException e) {
           
            System.out.println(e.getMessage());
        }
         try{
            Connection con = DriverManager.getConnection(url,username,password);
            System.out.println("Connection establish successfully");
            Statement stmt = con.createStatement();
            int rowsaffected = stmt.executeUpdate(query);
            if(rowsaffected>0){
               // System.out.println("insertion completed");
               // System.out.println("deletion completed");
               System.out.println("updation completed");
            }else{
               // System.out.println("insertion failed");
               // System.out.println("deletion failed");
               System.out.println("updation failed");
            }
            //     Retrieve data from database
            // ResultSet rs = stmt.executeQuery(query);
            // while(rs.next()){
            //     int id = rs.getInt("id");
            //     String name = rs.getString("name");
            //     String job_tittle = rs.getString("job_tittle");
            //     Double salary = rs.getDouble("salary");
            //     System.out.println("id" + " " + id);
            //      System.out.println("name"+ " " + name);
            //       System.out.println("job_tittle"+ " " + job_tittle);
            //        System.out.println("salary" + " " + salary);
            // }
            
            stmt.close();
            con.close();
         }catch(SQLException e){
             System.out.println(e.getMessage());
            }
        
    }
}
