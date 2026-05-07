bn <%-- 
    Document   : download
    Created on : Apr 18, 2011, 11:09:11 AM
    Author     : admin
--%>

<%@page import="java.io.FileInputStream"%>
<%@page import="java.io.File"%>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE HTML PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN"
   "http://www.w3.org/TR/html4/loose.dtd">

<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>JSP Page</title>
    </head>
    <body>
        <%@ page  import="java.io.FileInputStream" %>
<%@ page  import="java.io.BufferedInputStream"  %>
<%@ page  import="java.io.*"  %>
<%@ page import="java.io.IOException" %>


<%

   // you  can get your base and parent from the database
   String base="e1";
   String parent="e2";
   String filename="da_arrear_help.pdf";
// you can  write http://localhost
   String filepath=request.getRealPath("") ;
   filepath=filepath+"/";
   //C:\Documents and Settings\FreeBirds\Desktop\kalyan
   //String filepath="C:/Documents and Settings/FreeBirds/Desktop/kalyan/";
   System.out.println(filepath);

BufferedInputStream buf=null;
   OutputStream myOut=null;

try{
	
myOut = response.getOutputStream( );
   //  File myfile = new File(filepath+filename);
   FileInputStream myfile=new FileInputStream(filepath+filename);
     int size=myfile.available();
     int n=size;
     byte[] buf1 = new byte[n];
     response.setContentType("application/pdf");
     response.setContentLength(buf1.length);
     response.setHeader ("Content-Disposition", "attachment;filename=\"View Steps for DA Arrear Bill.pdf\"");
   
        
    
 
        //FileInputStream inStream = new FileInputStream(myfile);
        int sizeRead = 0;
        while ((sizeRead = myfile.read(buf1, 0, buf1.length)) > 0) {
            //log.debug("size:"+sizeRead);
            myOut.write(buf1, 0, sizeRead);
        }
        myfile.close();
         myOut.close();


/*
String source = "Now is the time for all good men\n"
	+ " to come to the aid of their country\n"
	+ " and pay their due taxes.";
FileInputStream input = new FileInputStream(filepath+"Software Engineering");

int readBytes = 0;
	//byte buf[] = input.read();

	OutputStream f1 = new FileOutputStream(filepath+"file2.txt");
	f1.write(buf);
	f1.close();
*/
     /*response.setContentLength( (int) myfile.length( ) );

     FileInputStream input = new FileInputStream(myfile);
     buf = new BufferedInputStream(input);
     int readBytes = 0;

     //read from the file; write to the ServletOutputStream
     while((readBytes = buf.read( )) != -1)
       myOut.write(readBytes);*/

} catch (IOException ioe){

     //   throw new ServletException(ioe.getMessage( ));

     } finally {

     //close the input/output streams
       //  if (myOut != null)
      //       myOut.close( );
     //     if (buf != null)
       //   buf.close( );

     }



%>
<script type="text/javascript">javascript:self.close();</script>
    </body>
</html>
