import java.sql.*;
import java.util.Scanner;

public class Myconnection {
    private static final String url="jdbc:mysql://localhost:3306/ebookshop";
    private static  final String username="root";
    private static final String password="Admin@123";

    public static void main(String[] args) {
        System.out.println("My connection class");
        try{
            Class.forName("com.mysql.cj.jdbc.Driver");
            System.out.println("Driver is loaded");

        }catch(Exception e){
            System.out.println(e.getMessage());
        }
        try{
            Connection connection= DriverManager.getConnection(url,username,password);
            System.out.println("Connection is successful");

            Statement statement=connection.createStatement();

            //for data retrieval using statement

            String sql="select * from books";

            ResultSet result=statement.executeQuery(sql);

            while(result.next()){
                int id=result.getInt("id");
                String title=result.getString("title");
                String author=result.getString("author");
                double price=result.getDouble("price");
                int qty=result.getInt("qty");

                System.out.println(id+" "+title+" "+author+" "+price+" "+qty);
            }

            //data insertion using statement

            String insertSQL=String.format("insert into books(id,title,author,price,qty) values(%d,'%s','%s',%.2f,%d),1,'book2','author2',200.00,20)");
            int rows=statement.executeUpdate(insertSQL);
            if(rows>0){
                System.out.println("Data inserted successfully");
            }

            //data update using statement
            String updateSQL="update books set price=250.00 where id=1";
            int rowsUpdated=statement.executeUpdate(updateSQL);
            if(rowsUpdated>0){
                System.out.println("Data updated successfully");
            }

            //data deletion using statement

            String deleteSQL="delete from books where id=1";
            int rowsDeleted=statement.executeUpdate(deleteSQL);
            if(rowsDeleted>0){
                System.out.println("Data deleted successfully");
            }

            //data insertion using prepared statement

            String insertPSQL="insert into books(id,title,author,price,qty) values(?,?,?,?,?)";

            PreparedStatement preparedStatement=connection.prepareStatement(insertPSQL);

            preparedStatement.setInt(1,2);
            preparedStatement.setString(2,"book3");
            preparedStatement.setString(3,"author3");
            preparedStatement.setDouble(4,300.00);
            preparedStatement.setInt(5,30);
            int psRows=preparedStatement.executeUpdate();

            if(psRows>0){
                System.out.println("Data inserted successfully using prepared statement");
            }

            //data update using prepared statement
            String updatePSQL="update books set price=? where id=?";
            PreparedStatement updatePStatement=connection.prepareStatement(updatePSQL);
            updatePStatement.setDouble(1,350.00);
            updatePStatement.setInt(2,2);
            int psRowsUpdated=updatePStatement.executeUpdate();
            if(psRowsUpdated>0){
                System.out.println("Data updated successfully using prepared statement");
            }

            //data deletion using prepared statement
            String deletePSQL="delete from books where id=?";
            PreparedStatement deletePStatement=connection.prepareStatement(deletePSQL);
            deletePStatement.setInt(1,2);
            int psRowsDeleted=deletePStatement.executeUpdate();
            if(psRowsDeleted>0){
                System.out.println("Data deleted successfully using prepared statement");
            }

            //batch processing using prepared statement
            //like take example when you have multiple record like n record to insert into database at once so we use batch execution

            int n=0;
            String batchPSQL="insert into books(id,title,author,price,qty) values(?,?,?,?,?)";
            PreparedStatement batchPStatement=connection.prepareStatement(batchPSQL);
            Scanner sc=new Scanner(System.in);
            while(n<10){
                System.out.println("Enter id:");
                int id=sc.nextInt();
                System.out.println("Enter title:");
                String title=sc.next();
                System.out.println("Enter author:");
                String author=sc.next();
                System.out.println("Enter price:");
                double price=sc.nextDouble();
                System.out.println("Enter qty:");
                int qty=sc.nextInt();

                batchPStatement.setInt(1,id);
                batchPStatement.setString(2,title);
                batchPStatement.setString(3,author);
                batchPStatement.setDouble(4,price);
                batchPStatement.setInt(5,qty);

                batchPStatement.addBatch();
                n++;
            }
            int[] batchResult=batchPStatement.executeBatch();

            System.out.println("Batch execution completed. Number of rows affected: "+batchResult.length);


            //transaction processing using JDBC
            try{
                String samplebankurl="jdbc:mysql://localhost:3306/samplebank";
                Connection bankConnection=DriverManager.getConnection(samplebankurl,username,password);
                bankConnection.setAutoCommit(false); //disable auto commit

                String withdrawSQL="update accounts set balance=balance-? where account_number=?";
                String creditSQL="update accounts set balance=balance+? where account_number=?";

                PreparedStatement withdrawPStatement=bankConnection.prepareStatement(withdrawSQL);
                PreparedStatement creditPStatement=bankConnection.prepareStatement(creditSQL);
                //withdraw from account 1 and credit to account 2
                withdrawPStatement.setDouble(1,500.00);
                withdrawPStatement.setInt(2,1);
                int withdrawRows=withdrawPStatement.executeUpdate();
                if(withdrawRows>0) {
                    System.out.println("Amount withdrawn successfully from account 1");
                }
                else{
                    throw new SQLException("Withdrawal failed, rolling back transaction");
                }
                creditPStatement.setDouble(1,500.00);
                creditPStatement.setInt(2,2);
                int creditRows=creditPStatement.executeUpdate();
                if(creditRows>0) {
                    System.out.println("Amount credited successfully to account 2");
                }
                else{
                    throw new SQLException("Credit failed, rolling back transaction");
                }
                bankConnection.commit();

            }catch(SQLException e){
                System.out.println(e.getMessage());
            }

        }catch(SQLException e){
            System.out.println(e.getMessage());
        }

    }
}
