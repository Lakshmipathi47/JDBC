package com.students;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class UpdateStudent {
	public static void main(String[] args) {
		String sql="UPDATE students SET course= ? WHERE id= ?";
		
		try(Connection con=DBConnection.getConnection();
			PreparedStatement ps=con.prepareStatement(sql)){
			
			ps.setString(1,"SpringBoot");
			ps.setInt(2, 5);
			
			int result=ps.executeUpdate();
			
			if(result>0) {
				System.out.println("Student Updated successfully!");
			}else {
				System.out.println("Student not found!");
			}
		}catch(SQLException e) {
			e.printStackTrace();
		}
	}
}
