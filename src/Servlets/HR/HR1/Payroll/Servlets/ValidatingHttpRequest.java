package Servlets.HR.HR1.Payroll.Servlets;

import java.text.Normalizer;
import java.text.Normalizer.Form;
import java.util.regex.Pattern;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletRequestWrapper;
import javax.validation.ValidationException;
import sun.text.normalizer.*;


public class ValidatingHttpRequest extends HttpServletRequestWrapper {
    
    private static final Form Normalizer = null;

	public ValidatingHttpRequest(HttpServletRequest request) {
            super(request);
    }
    
    public String getParameter(String name) {
            HttpServletRequest req = (HttpServletRequest) super.getRequest();
            return validate( name, req.getParameter( name ) );
    }
    
    // Danger - you can optionally allow getting the raw parameter
    public String getRawParameter( String name ) {
            HttpServletRequest req = (HttpServletRequest) super.getRequest();
            return req.getParameter( name );
    }
    

    private Pattern pattern = Pattern.compile("^[a-zA-Z0-9]{0,20}$");
    
    private String validate( String name, String input ) throws ValidationException {
            // important - always canonicalize before validating
            String canonical = input;
            System.out.println( "Improper format in " + canonical + " field");
            String arrayvalue[]={"*", "|", "()", ";", "%", "/..", "../", "=", "\\", "/*", "*/", "%1", "%2", "%3", ".htm", ".html", "--", "select", "drop", "insert", "delete", "xp_", "script", "alert"};
            if(canonical!=null)
            {
            for(int i=0;i<arrayvalue.length;i++)
            {
            	canonical=canonical.replace(arrayvalue[i], "");
            }
            }
            System.out.println( "Improper format in " + canonical + " field");
            // check to see if input matches whitelist character set
          //  if ( !pattern.matcher( canonical ).matches() ) {
         //           throw new ValidationException( "Improper format in " + name + " field");
         //   }

            // you could html entity encode input, but it's probably better to do this before output
            // canonical = HTMLEntityEncode( canonical );

            return canonical;
    }
    
    // Simplifies input to its simplest form to make encoding tricks more difficult
    private String canonicalize( String input ) {
            String canonical =input;
           
            
            
            return canonical;
    }
    //--A.in.the.k 08:57, 19 March 2009 (UTC) for correct implementation see http://www.owasp.org/index.php/How_to_perform_HTML_entity_encoding_in_Java
    // Return HTML Entity code equivalents for any special characters
    public static String HTMLEntityEncode( String input ) {
            StringBuffer sb = new StringBuffer();
            for ( int i = 0; i < input.length(); ++i ) {
                    char ch = input.charAt( i );
                    if ( ch>='a' && ch<='z' || ch>='A' && ch<='Z' || ch>='0' && ch<='9' ) {
                            sb.append( ch );
                    } else {
                            sb.append( "&#" + (int)ch + ";" );
                    }
            }
            return sb.toString();
    }
    
}
