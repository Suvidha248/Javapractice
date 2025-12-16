package DBConnection;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class JdbcCon {

	public static void main(String[] args) throws SQLException {
		String url="jdbc:postgresql://localhost:5432/test";

		Connection con=null;
		
		int rollno=2;
		String name="Jane";
		int age=22;
//		String sql="insert into student(rollno,name,age)"+"values("+rollno+",'"+name+"',"+age+")";
		String sql="insert into student(rollno,name,age)"+"values(1,'Suvi',25)";
		
		try {
			con=DriverManager.getConnection(url,"postgres","password");
			Statement st=con.createStatement();
			int m=st.executeUpdate(sql);
			if(m==1) {
				System.out.println("Inserted succesfully:"+sql);
			}else
				System.out.println("Insertion Failed");
		}catch(Exception ex) {
			System.err.println(ex);
		}
		finally {
			con.close();
		}
		

	}

}
