package Servlets.Security.servlets;

import java.sql.Connection;
import java.util.ResourceBundle;

import org.apache.commons.dbcp.BasicDataSource;

public class DBConnection {
	
	private static Connection connection=null;
	
	public DBConnection()
	{
		 try {
	          
//			 if(connection.isClosed())
//			 {
             ResourceBundle rsb=ResourceBundle.getBundle("Servlets.Security.servlets.Config");
             String ConnectionString="";

             String strDriver=rsb.getString("Config.DATA_BASE_DRIVER");
             String strdsn=rsb.getString("Config.DSN");
             String strhostname=rsb.getString("Config.HOST_NAME");
             String strportno=rsb.getString("Config.PORT_NUMBER");
             String strsid=rsb.getString("Config.SID");
             String strdbusername=rsb.getString("Config.USER_NAME");
             String strdbpassword=rsb.getString("Config.PASSWORD");

//             ConnectionString = strdsn.trim() + "@" + strhostname.trim() + ":" + strportno.trim() + ":" +strsid.trim() ;
             System.out.println(ConnectionString);
             ConnectionString=strdsn.trim()+"://"+strhostname.trim()+":"+strportno.trim()+"/"+strsid.trim();//PostgresDB Connection

        	BasicDataSource ds=new BasicDataSource();
        	ds.setUrl(ConnectionString);
        	ds.setUsername(strdbusername);
        	ds.setPassword(strdbpassword);
        	ds.setDriverClassName(strDriver.trim());
        	connection=ds.getConnection();
        	setConnection(connection) ;
//			 }
        } catch (Exception e) {
            System.out.println(" Database Connection Error "+e);
        }
	}

	public static Connection getConnection() {
		return connection;
	}

	public static void setConnection(Connection connection) {
		DBConnection.connection = connection;
	}
	
	
	
	

}
