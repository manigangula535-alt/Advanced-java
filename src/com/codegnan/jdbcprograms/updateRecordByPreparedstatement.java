package com.codegnan.jdbcprograms;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.Scanner;

public class updateRecordByPreparedstatement {
	static final String jdbc_Url="jdbc:mysql://localhost:3306/jfs30_32";
	static final String userName="root";
	static final String password="root";


	public static void main(String[] args) {
		String updateQuery="update employee set EName=?, ESal=? where ENo=?";//updating ename and esal.
		try(Connection connection=DriverManager.getConnection(jdbc_Url,userName,password);
				PreparedStatement pst=connection.prepareStatement(updateQuery)) {
			//using end user updating records with preparedStatment.
			Scanner scanner=new Scanner(System.in);
			 
			 System.out.print("Enter Employee Name: ");
             String EName = scanner.next();

            System.out.print("Enter Employee Salary: ");
            double ESal = scanner.nextDouble();

            System.out.print("Enter Employee Number: ");
            int ENo = scanner.nextInt();

			//set values to the positional parameters.
			pst.setString(1, EName);
			pst.setDouble(2, ESal);
			pst.setInt(3, ENo);
			int rowsAffected=pst.executeUpdate();
			if(rowsAffected==1) {
				System.out.println(rowsAffected + " rows upadated successfully");
			}else {
				System.out.println("updation failure");
			}
			
			
			
		}
		catch(SQLException e)
		{
			e.printStackTrace();
		}

		/*String updateQuery="update employee set EName=?, ESal=? where ENo=?";//updating ename and esal.
		try(Connection connection=DriverManager.getConnection(jdbc_Url,userName,password);
				PreparedStatement pst=connection.prepareStatement(updateQuery)) {
			pst.setString(1, "babu");
			pst.setDouble(2, 37000);
			pst.setInt(3, 999);
			int rowsAffected=pst.executeUpdate();
			if(rowsAffected==1) {
				System.out.println(rowsAffected + " rows upadated successfully");
			}else {
				System.out.println("updation failure");
			}
			
			
			
		}
		catch(SQLException e)
		{
			e.printStackTrace();
		}*/
	}

}
