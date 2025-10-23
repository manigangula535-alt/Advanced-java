package com.codegnan.jdbcprograms;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class DeleteRecordByPreparedStatement {
	static final String jdbc_Url="jdbc:mysql://localhost:3306/jfs30_32";
	static final String userName="root";
	static final String password="root";

	public static void main(String[] args) {
		String deleteQuery="delete from employee where eno=?";//deleting eno.
		try(Connection connection=DriverManager.getConnection(jdbc_Url,userName,password);
				PreparedStatement pst=connection.prepareStatement(deleteQuery)) {
			pst.setInt(1, 888);
			int rowsAffected=pst.executeUpdate();
			if(rowsAffected==1) {
				System.out.println(rowsAffected + " row deleted successfully");
			}else {
				System.out.println("failure to delete");
			}
			
		}
		catch(SQLException e) {
			e.printStackTrace();
		}

	}

}
