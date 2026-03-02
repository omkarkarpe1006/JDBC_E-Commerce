package org.DBIntialize;

import java.io.*;
import java.sql.*;
import java.util.Properties;

public class DBIntialize {

	protected Connection conn;
	protected PreparedStatement stmt;
	protected ResultSet rs;
	private FileInputStream fin;
	
	public DBIntialize()
	{
		try {
			File f=new File("");
			String rootpath=f.getAbsolutePath()+"\\src\\main\\resources\\db.properties";
			fin =new FileInputStream(rootpath);
			Properties p=new Properties();
			p.load(fin);
			String userName=p.getProperty("username");
			String password=p.getProperty("password");
			String url=p.getProperty("url");
			String driverClass=p.getProperty("driver");
			Class.forName(driverClass);
			conn=DriverManager.getConnection(url,userName,password);
			if(conn!=null)
			{
				System.out.println("Database is connected");
			}
			else
			{
				System.out.println("Database is not conneted");
			}
			
		}catch(Exception ex)
		{
			System.out.println("Error is : "+ex);
		}
	}
	public static void main(String[] args) {
		new DBIntialize();
	}

}
