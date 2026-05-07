 package Servlets.Security.servlets;



import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import java.util.*;
import java.io.*;
import javax.servlet.*;

import java.awt.*;
import java.awt.image.*;
import javax.imageio.*;
import java.awt.geom.*;
/**
 * Servlet implementation class Captcha
 */
public class Captcha extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public Captcha() {
        super();
        // TODO Auto-generated constructor stub
    }

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {

		// TODO Auto-generated method stub
		
		
		
		
		 String imageFormat = "jpg";
		  response.setContentType("image/" + imageFormat);
		 

		 try {
		   
		   
		   Color backgroundColor = Color.decode("#FFEE9D");
		   
		   Color borderColor = Color.decode("#FFEE9D");  
		   Color textColor = Color.red;
		   Color circleColor = new Color(160,160,160);
		   Font textFont = new Font("Century Schoolbook L", Font.ROMAN_BASELINE, paramInt(request, "fontSize", 35));
		   int charsToPrint = 6;
		   int width = paramInt(request, "width", 150);
		    //System.out.println("width :"+width);
		   int height = paramInt(request, "height", 60);
		   // System.out.println("height :"+height);
		   int circlesToDraw = 6;
		   float horizMargin = 20.0f;
		   float imageQuality = 0.95f; // max is 1.0 (this is for jpeg)
		   double rotationRange = 0.7; // this is radians
		   BufferedImage bufferedImage = new BufferedImage(width, height, BufferedImage.TYPE_INT_RGB);

		   Graphics2D g = (Graphics2D) bufferedImage.getGraphics();

		   g.setColor(backgroundColor);
		   g.fillRect(0, 0, width, height);

		   // lets make some noisey circles
		   g.setColor(circleColor);
		/**   for ( int i = 0; i < circlesToDraw; i++ ) {
		     int circleRadius = (int) (Math.random() * height / 2.0);
			// System.out.println("circleRadius :"+circleRadius);
		     int circleX = (int) (Math.random() * width - circleRadius);
			// System.out.println("circleRadius :"+circleRadius);
		     int circleY = (int) (Math.random() * height - circleRadius);
			// System.out.println("circleRadius :"+circleRadius);
		     g.drawOval(circleX, circleY, circleRadius * 2, circleRadius * 2);
		   }
		**/
		   g.setColor(textColor);
		   g.setFont(textFont);

		   FontMetrics fontMetrics = g.getFontMetrics();
		   int maxAdvance = fontMetrics.getMaxAdvance();
		   int fontHeight = fontMetrics.getHeight();

		   // i removed 1 and l and i because there are confusing to users...
		   // Z, z, and N also get confusing when rotated
		   // 0, O, and o are also confusing...
		   // lowercase G looks a lot like a 9 so i killed it
		   // this should ideally be done for every language...
		   // i like controlling the characters though because it helps prevent confusion
		   String elegibleChars = "0123456789";
		   char[] chars = elegibleChars.toCharArray();

		   float spaceForLetters = -horizMargin * 2 + width;
		   float spacePerChar = spaceForLetters / (charsToPrint - 1.0f);

		   AffineTransform transform = g.getTransform();

		   StringBuffer finalString = new StringBuffer();

		   for ( int i = 0; i < charsToPrint; i++ ) {
		     double randomValue = Math.random();
		     int randomIndex = (int) Math.round(randomValue * (chars.length - 1));
		     char characterToShow = chars[randomIndex];
		     finalString.append(characterToShow);

		     // this is a separate canvas used for the character so that
		     // we can rotate it independently
		     int charImageWidth = maxAdvance * 2;
		     int charImageHeight = fontHeight * 2;
		     int charWidth = fontMetrics.charWidth(characterToShow);
		     int charDim = Math.max(maxAdvance, fontHeight);
		     int halfCharDim = (int) (charDim / 2);

		     BufferedImage charImage = new BufferedImage(charDim, charDim, BufferedImage.TYPE_INT_ARGB);
		     Graphics2D charGraphics = charImage.createGraphics();
		     charGraphics.translate(halfCharDim, halfCharDim);
		     double angle = (Math.random() - 0.5) * rotationRange;
		     charGraphics.transform(AffineTransform.getRotateInstance(angle));
		     charGraphics.translate(-halfCharDim,-halfCharDim);
		     charGraphics.setColor(textColor);
		     charGraphics.setFont(textFont);

		     int charX = (int) (0.5 * charDim - 0.5 * charWidth);
		     charGraphics.drawString("" + characterToShow, charX, 
		                            (int) ((charDim - fontMetrics.getAscent()) 
		                                   / 2 + fontMetrics.getAscent()));

		     float x = horizMargin + spacePerChar * (i) - charDim / 2.0f;
		     int y = (int) ((height - charDim) / 2);
		//System.out.println("x=" + x + " height=" + height + " charDim=" + charDim + " y=" + y + " advance=" + maxAdvance + " fontHeight=" + fontHeight + " ascent=" + fontMetrics.getAscent());
		     g.drawImage(charImage, (int) x, y, charDim, charDim, null, null);

		     charGraphics.dispose();
		   }

		   // let's do the border
		   g.setColor(borderColor);
		   g.drawRect(0, 0, width - 1, height - 1);

		   //Write the image as a jpg
		   Iterator iter = ImageIO.getImageWritersByFormatName(imageFormat);
		   if( iter.hasNext() ) {
		     ImageWriter writer = (ImageWriter)iter.next();
		     ImageWriteParam iwp = writer.getDefaultWriteParam();
		     if ( imageFormat.equalsIgnoreCase("jpg") || imageFormat.equalsIgnoreCase("jpeg") ) {
			//	 System.out.println("entered in jpg :"+imageFormat);
		       iwp.setCompressionMode(ImageWriteParam.MODE_EXPLICIT);
		       iwp.setCompressionQuality(imageQuality);
		     }
		  	 writer.setOutput(ImageIO.createImageOutputStream(response.getOutputStream()));
		     IIOImage imageIO = new IIOImage(bufferedImage, null, null);

		     writer.write(null, imageIO, iwp);

		   } 
//		  System.out.println(request.getSession());
		   request.getSession().setAttribute("captcha", finalString.toString());

		   g.dispose();
		 } catch (Exception ioe) {
		   
		 }
	
    }
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {}
	 public static String paramString(HttpServletRequest request, String paramName, String defaultString) {
		    return request.getParameter(paramName) != null ? request.getParameter(paramName) : defaultString;
		  }

		  public static int paramInt(HttpServletRequest request, String paramName, int defaultInt) {
		    return request.getParameter(paramName) != null ? Integer.parseInt(request.getParameter(paramName)) : defaultInt;
		  }
}
