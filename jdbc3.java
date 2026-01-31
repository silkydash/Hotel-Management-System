import java.util.*;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;

public class jdbc3 {
    public static void main(String[] args) {


        String url ="jdbc:mysql://localhost:3306/project";
        String user = "root";
        String password = "Silky@2025";


        try{
        Class.forName("com.mysql.cj.jdbc.Driver");
        System.out.println("Driver Loaded");
        }
        catch(Exception e){
            e.printStackTrace();
        }

        try{
            Connection connection = DriverManager.getConnection(url, user, password);
            System.out.println("Connection Established");

            //while to select the choices:
            while(true){
                System.out.println("\n === HOTEL MANAGEMENT SYSTEM === \n");
                System.out.println("1. Show allocated rooms");
                System.out.println("2. Allocated new room");
                System.out.println("3. Get room_no of the guest");
                System.out.println("4. Checkout");
                System.out.println("5. Exit");
                System.out.println("Enter the coice: ");

                Scanner sc = new Scanner(System.in);
                int choice = sc.nextInt();
                sc.nextLine();

                switch (choice) {
                    //to show all allocated rooms:
                    case 1:
                        String q1 = "SELECT * FROM hotel";
                        Statement st = connection.createStatement();
                        ResultSet rs = st.executeQuery(q1);

                        System.out.println("\n ID | Name | Room | Check-in Time");
                        while (rs.next()) {
                            System.out.println(
                                    rs.getInt("r_id") + " | " +
                                    rs.getString("g_name") + " | " +
                                    rs.getInt("room_no") + " | " +
                                    rs.getTimestamp("checkin_time")
                            );
                        }
                        break;

                    //to insert new guest:        
                    case 2:
                        System.out.print("Guest Name: ");
                        String name = sc.nextLine();

                        System.out.print("Contact No: ");
                        String contact = sc.nextLine();

                        System.out.print("Address: ");
                        String address = sc.nextLine();

                        System.out.print("Room No: ");
                        int room = sc.nextInt();

                        String q2 = "INSERT INTO hotel(g_name, cont_no, address, room_no) VALUES (?,?,?,?);";
                        PreparedStatement ps = connection.prepareStatement(q2);
                        ps.setString(1, name);
                        ps.setString(2, contact);
                        ps.setString(3, address);
                        ps.setInt(4, room);

                        ps.executeUpdate();
                        System.out.println("Room allocated successfully!");
                        break;

                    //  To get room number using reservation ID
                    case 3:
                        System.out.print("Enter Reservation ID: ");
                        int r_id = sc.nextInt();

                        String q3 = "SELECT room_no FROM hotel WHERE r_id=?";
                        PreparedStatement ps2 = connection.prepareStatement(q3);
                        ps2.setInt(1, r_id);
                        ResultSet rs2 = ps2.executeQuery();

                        if (rs2.next()) {
                            System.out.println("Room Number: " + rs2.getInt("room_no"));
                        } else {
                            System.out.println("Guest not found!");
                        }
                        break;

                    // Checkout (delete data of the guest)
                    case 4:
                        System.out.print("Enter Reservation ID to checkout: ");
                        int r_id2 = sc.nextInt();

                        String q4 = "DELETE FROM hotel WHERE r_id=?";
                        PreparedStatement ps3 = connection.prepareStatement(q4);
                        ps3.setInt(1, r_id2);

                        int rows = ps3.executeUpdate();
                        if (rows > 0) {
                            System.out.println("Checkout successful!");
                        } else {
                            System.out.println("Invalid Reservation ID");
                        }
                        break;
                    //if invalid choice     
                    case 5:
                        connection.close();
                        System.out.println("Thank you!");
                        System.exit(0);

                    default:
                        System.out.println("Invalid choice!");
                    }
            
                }          

        }
        catch(Exception e){
            e.printStackTrace();
        }
    }
    
}
