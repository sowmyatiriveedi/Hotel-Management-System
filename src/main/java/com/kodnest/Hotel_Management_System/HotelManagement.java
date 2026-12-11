package com.kodnest.Hotel_Management_System;
import java.util.*;
import java.sql.*;
public class HotelManagement {
	public static void main(String[] args) throws SQLException
	{
		Connection con=null;
		PreparedStatement ps=null;
		ResultSet rs=null;
		Scanner s=new Scanner(System.in);
		String dpath="com.mysql.cj.jdbc.Driver";
		String url="jdbc:mysql://localhost:3306/hotel_management_system";
		String user="root";
		String pswd="Sowmya@2004";
		Scanner s1=new Scanner(System.in);
		String addBooking="insert into management(customer_name, room_number, room_type, number_of_days, total_amount) values(?,?,?,?,?)";
		String viewBooking="select * from management";
		String searchBooking="select * from management where booking_id=?";
		String updateBooking="UPDATE management SET customer_name = ?, room_number = ?, room_type = ?, number_of_days = ?, total_amount = ? WHERE booking_id = ?";
		String deleteBooking="delete from management where booking_id=?";
		try
		{
			sow:while(true)
			{
				System.out.println("\n===== HOTEL MANAGEMENT SYSTEM =====");
				System.out.println("1. Add Booking");
				System.out.println("2. View All Bookings");
				System.out.println("3. Search Booking");
				System.out.println("4. Update Booking");
				System.out.println("5. Delete Booking");
				System.out.println("6. Exit");
				System.out.println("Enter the choice:");
				int choice=s1.nextInt();
				switch(choice)
				{
				case 1://add booking
				{
					Class.forName(dpath);
					con=DriverManager.getConnection(url,user,pswd);
					ps=con.prepareStatement(addBooking);
					System.out.println("Enter user details:");
					//int id=s1.nextInt() ;
					String cname=s1.next();
					int rno=s1.nextInt();
					String rtype=s1.next();
					int ndays=s1.nextInt();
					double tamount=s1.nextDouble();
					//ps.setInt(1, ndays);
					ps.setString(1, cname);
					ps.setInt(2, rno);
					ps.setString(3, rtype);
					ps.setInt(4, ndays);
					ps.setDouble(5, tamount);
					int no=ps.executeUpdate();
					if(no>0)
					System.out.println("Customer details added succesfully");
					else
						System.out.println("Customer details not  added");
						
					break;
				}
				case 2://viewBooking
				{
					Class.forName(dpath);
					con=DriverManager.getConnection(url,user,pswd);
					ps=con.prepareStatement(viewBooking);
					rs=ps.executeQuery();
					while(rs.next())
					{
						System.out.println(rs.getInt(1) + " | " +rs.getString(2) + " | " +rs.getInt(3) + " | " +rs.getString(4) + " | " +rs.getInt(5) + " | " +rs.getDouble(6));
					}
					break;
				}
				case 3://searchBooking
				{
					Class.forName(dpath);
					con=DriverManager.getConnection(url,user,pswd);
					ps=con.prepareStatement(searchBooking);
					System.out.println("Enter Booking ID to search:");
				    int id = s1.nextInt();
				    ps.setInt(1, id);
				    rs = ps.executeQuery();
				    if (rs.next()) {
				        System.out.println(rs.getInt(1) + " | " +rs.getString(2) + " | " +rs.getInt(3) + " | "+rs.getString(4) + " | " +rs.getInt(5) + " | " +rs.getDouble(6));		
				    } 
				    else 
				    {
				        System.out.println("Invalid Booking ID: " + id);
				    }
				    break;
				}
				case 4://updateBooking
				{
					Class.forName(dpath);
					con=DriverManager.getConnection(url,user,pswd);
					ps=con.prepareStatement(updateBooking);
					System.out.println("Enter Booking ID to update");
					int id = s1.nextInt();
					s1.nextLine();
					System.out.println("Enter new Customer Name:");
				    String cname = s1.nextLine();
				    System.out.println("Enter new Room Number:");
				    int rno = s1.nextInt();
				    System.out.println("Enter new Room Type:");
				    String rtype = s1.next();
				    System.out.println("Enter new Number of Days:");
				    int ndays = s1.nextInt();
				    System.out.println("Enter new Total Amount:");
				    double tamount = s1.nextDouble();
				    ps.setString(1, cname);
				    ps.setInt(2, rno);
				    ps.setString(3, rtype);
				    ps.setInt(4, ndays);
				    ps.setDouble(5, tamount);
				    ps.setInt(6, id); // 

				    int rows = ps.executeUpdate();
				    if (rows > 0) {
				        System.out.println("Booking Updated Successfully!");
				    } else {
				        System.out.println("Invalid Booking ID: " + id);
				    }
				    break;
				}
				case 5://deleteBooking
				{
					Class.forName(dpath);
					con=DriverManager.getConnection(url,user,pswd);
					ps=con.prepareStatement(deleteBooking);
					System.out.println("Enter ID :");
					int id=s1.nextInt();
					ps.setInt(1,id);
					int rows = ps.executeUpdate();
				    if (rows > 0) {
				        System.out.println("Booking Deleted Successfully!");
				    } else {
				        System.out.println("Invalid Booking ID: " + id);
				    }
				    break;
				}
				case 6:
				{
					System.out.println("Thank you");
					break sow;
				}
				default:System.out.println("Invalid choice enter a no between 1-6");

				}
			}	
		}
		catch(Exception e)
		{
			e.printStackTrace();
		}
		finally
		{
			if(con!=null) con.close();
			if(ps!=null) ps.close();
			if(s1!=null) s1.close();
			if(rs!=null) rs.close();	
		}	
	}	
}
