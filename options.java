package db5;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.Scanner;
import java.sql.*;

public class options {
	public static void main(String[]args)
	{
		Scanner sc=new Scanner(System.in);
		try(sc;)
		{
			try
			{
			 Connection con=DriverManager.getConnection("jdbc:oracle:thin:@localhost:1521:xe","system","manager");
			 //PreparedStatement ps1=con.prepareStatement("insert into bookdetails values(?,?,?,?,?,)");
			 PreparedStatement ps1 =
					 con.prepareStatement(
					 "insert into bookdetails(BCODE,BNAME,BAUTHOR,BPRICE,BQTY) values(?,?,?,?,?)"
					 );
			 PreparedStatement ps2=con.prepareStatement("select * from book2details");
			 PreparedStatement ps3=con.prepareStatement("select * from bookdetails where BCODE"
			 		+ "?");
			 while(true)
		     {
				 System.out.println("***choice***");
				 System.out.println("\t1.Add book details"+"\n\t2.View All details"+"\n\t3.View book by code"+"\n\t4.exit");
				 System.out.println("Enter your choice");
				 int choice=Integer.parseInt(sc.nextLine());
				 switch(choice)
				 
				 {
				 case 1:
					 System.out.println("Enter the bookCode:");
					 String bc=sc.nextLine();
					 System.out.println("Enter the bookName:");
					 String bN=sc.nextLine();
					 System.out.println("Enter the bookAuthor");
					 String bA=sc.nextLine();
					 System.out.println("Enter the bookPrice:");
					 float bp=Float.parseFloat(sc.nextLine());
					 System.out.println("Enter the bookQty:");
					 int bQ=Integer.parseInt(sc.nextLine());
					 ps1.setString(1, bc);
					 ps1.setString(2, bN);
					 ps1.setString(3,bA);
					 ps1.setFloat(4,bp);
					 ps1.setInt(5, bQ);
					 int k=ps1.executeUpdate();
					 if(k>0) {
					 System.out.println("Book details Inserted Successfully");
				 }
					 break;
				 case 2:
					 ResultSet rs1=ps2.executeQuery();
					 while(rs1.next())
					 {
						 System.out.println(rs1.getString(1)+"\t"+rs1.getString(2)+"\t"
								 +rs1.getString(3)+"\t"+rs1.getFloat(4)+"\t"+rs1.getInt(5));
					 }
					 break;
				 case 3:
					 System.out.println("Enter the book code");
					 String code=sc.nextLine();
					 ps3.setString(1, code);
					 ResultSet rs2=ps3.executeQuery();
					 if (rs2.next())
					 {
						 System.out.println(rs2.getString(1)+"\t"+rs2.getString(2)+"\t"
								 +rs2.getString(3)+"\t"+rs2.getFloat(4)+"\t"+rs2.getInt(5)); 
					 }else
					 {
						 System.out.println("Invalid code");
					 }
					 break;
				 case 4:
				 System.out.println("operation Stopped");
				 System.exit(0);
				 }
		     }
					 
		
		     }
			catch(Exception e)
			{
				e.printStackTrace();
			}
		}
		
	}

}
