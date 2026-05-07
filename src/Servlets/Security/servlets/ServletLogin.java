// Decompiled by DJ v3.7.7.81 Copyright 2004 Atanas Neshkov  Date: 2/11/2010 2:44:49 PM
// Home Page : http://members.fortunecity.com/neshkov/dj.html  - Check often for new version!
// Decompiler options: packimports(3) 
// Source File Name:   ServletLogin.java

package Servlets.Security.servlets;

import Servlets.Security.classes.*;
import java.io.*;
import java.sql.*;
import java.util.ArrayList;
import java.util.ResourceBundle;
import javax.servlet.ServletConfig;
import javax.servlet.ServletException;
import javax.servlet.http.*;

public class ServletLogin extends HttpServlet
{

    private void $init$()
    {
        config = null;
    }

    public void init(ServletConfig config)
        throws ServletException
    {
        super.init(config);
        config = this.config;
    }

    public void doGet(HttpServletRequest request, HttpServletResponse response)
        throws ServletException, IOException
    {
       // System.out.println("in Get Method");
        HttpSession session = request.getSession(false);
        if(session == null)
        {
            response.sendRedirect((new StringBuilder()).append(request.getContextPath()).append("/index.jsp").toString());
            return;
        }
        String sessionid = request.getParameter("session");
        if(sessionid.equals(session.getId()))
            doPost(request, response);
       // System.out.println("End of Get method...");
    }

    public void doPost(HttpServletRequest request, HttpServletResponse response)
        throws ServletException, IOException
    {
       // System.out.println("Inside Post method");
        PreparedStatement ps = null;
        java.sql.Statement state = null;
        boolean loginflag = false;
        Connection connection = null;
        ResultSet results = null;
        PreparedStatement statement = null;
        HttpSession session = null;
        int empid = 0;
        String status = "";
        String Remote_host = "";
        String sess_id = "";
        boolean flag_chk = true;
        response.setContentType("text/html; charset=windows-1252");
      //  System.out.println((new StringBuilder()).append("querry string :::in servlet log::::::::").append(request.getQueryString()).toString());
        PrintWriter pw = response.getWriter();
        ResourceBundle rs = ResourceBundle.getBundle("Servlets.Security.servlets.Config");
        String ConnectionString = "";
        String strDriver = rs.getString("Config.DATA_BASE_DRIVER");
        String strdsn = rs.getString("Config.DSN");
        String strhostname = rs.getString("Config.HOST_NAME");
        String strportno = rs.getString("Config.PORT_NUMBER");
        String strsid = rs.getString("Config.SID");
        String strdbusername = rs.getString("Config.USER_NAME");
        String strdbpassword = rs.getString("Config.PASSWORD");
        ConnectionString = (new StringBuilder()).append(strdsn.trim()).append("@").append(strhostname.trim()).append(":").append(strportno.trim()).append(":").append(strsid.trim()).toString();
       // System.out.println((new StringBuilder()).append(" connection string : ").append(ConnectionString).toString());
        try
        {
            Class.forName(strDriver.trim());
            connection = DriverManager.getConnection(ConnectionString, strdbusername.trim(), strdbpassword.trim());
        }
        catch(Exception e)
        {
            //System.out.println((new StringBuilder()).append("Connection e").append(e).toString());
        }
        try
        {
            flag_chk = request.isRequestedSessionIdFromCookie();
          //  System.out.println((new StringBuilder()).append("from cookie : ").append(flag_chk).toString());
            Remote_host = request.getRemoteHost();
          //  System.out.println((new StringBuilder()).append("Remote Host is :").append(Remote_host).toString());
            session = request.getSession(false);
           // System.out.println((new StringBuilder()).append("::Session:: ").append(session).toString());
            if(session != null)
            {
                String sessionid = request.getParameter("session");
             //   System.out.println((new StringBuilder()).append("session id:").append(session.getId()).toString());
                empid = Integer.parseInt(request.getParameter("empid"));
                status = request.getParameter("status");
             //   System.out.println((new StringBuilder()).append("empid:---------").append(empid).toString());
            //    System.out.println((new StringBuilder()).append("status:---------").append(status).toString());
            }
        }
        catch(Exception e)
        {
            e.printStackTrace();
        }
        try
        {
            try
            {
                session = request.getSession(false);
              //  System.out.println((new StringBuilder()).append("session id:").append(session.getId()).toString());
             //   System.out.println((new StringBuilder()).append("check for new session isnew::::::").append(session.isNew()).toString());
              //  System.out.println((new StringBuilder()).append("Request value:").append(request.getParameter("empid")).toString());
              //  System.out.println((new StringBuilder()).append("ses parameter :").append(request.getParameter("session")).toString());
                if(session == null)
                {
                    response.sendRedirect((new StringBuilder()).append(request.getContextPath()).append("/index.jsp").toString());
                    return;
                }
                if(!session.isNew() && session.getAttribute("UserProfile") == null)
                {
                    session.invalidate();
                    session = null;
              //      System.out.println((new StringBuilder()).append(request.getContextPath()).append("/index.jsp").toString());
                    response.sendRedirect((new StringBuilder()).append(request.getContextPath()).append("/index.jsp").toString());
                }
                try
                {
                    try
                    {
                        try
                        {
                            sess_id = session.getId();
                   //         System.out.println((new StringBuilder()).append("------------------- session object created in SERVLET LOGIN.Session Id is  :").append(sess_id).toString());
                            UserProfile up = null;
                            try
                            {
                                up = (UserProfile)session.getAttribute("UserProfile");
                                try
                                {
                                    ArrayList sys = new ArrayList();
                                    String profile = (String)session.getAttribute("profile");
                                    String sqlGetRoleId = "";
                                    if(profile.equalsIgnoreCase("twad"))
                                    {
                                        sqlGetRoleId = "select Role_Id from SEC_MST_USER_ROLES where Employee_Id=? order by List_Seq_No";
                                      //  System.out.println((new StringBuilder()).append("query : ").append(sqlGetRoleId).toString());
                                        ps = connection.prepareStatement(sqlGetRoleId);
                                        ps.setInt(1, up.getEmployeeId());
                                    } else
                                    {
                                        String userid = (String)session.getAttribute("UserId");
                                        sqlGetRoleId = "select Role_Id from SEC_MST_OTHER_USER_ROLES where USER_ID=? order by List_Seq_No";
                                   //     System.out.println((new StringBuilder()).append("query : ").append(sqlGetRoleId).toString());
                                        ps = connection.prepareStatement(sqlGetRoleId);
                                        ps.setString(1, userid);
                                    }
                                    results = ps.executeQuery();
                                    ArrayList roles = new ArrayList();
                                    while(results.next()) 
                                    {
                                        Integer ii = new Integer(results.getInt("Role_Id"));
                                        roles.add(ii);
                                        if(results.getInt("Role_Id") == 9)
                                            session.setAttribute("Admin", "YES");
                                        if(results.getInt("Role_Id") == 7)
                                            session.setAttribute("FAS_SU", "YES");
                                        if(results.getInt("Role_Id") == 98)
                                            session.setAttribute("FAS_SU_REGION", "YES");
                                        if(results.getInt("Role_Id") == 99)
                                            session.setAttribute("FAS_SU_CIRCLE", "YES");
                                        if(results.getInt("Role_Id") == 97)
                                            session.setAttribute("FAS_SU_ALL", "YES");
                                        if(results.getInt("Role_Id") == 96)
                                            session.setAttribute("FAS_CAO", "YES");
                                    }
                                    results.close();
                                    ps.close();
                                    if(!roles.isEmpty())
                                    {
                                    //    System.out.println((new StringBuilder()).append("Role Size:").append(roles.size()).toString());
                                        for(int j = 0; j <= roles.size() - 1; j++)
                                        {
                                            Integer rl = (Integer)roles.get(j);
                                            try
                                            {
                                                String MajorSystems = "select distinct(Major_System_Id) from SEC_MST_ROLE_MENUS where Role_Id=?";
                                                ps = connection.prepareStatement(MajorSystems);
                                                ps.setInt(1, rl.intValue());
                                                for(results = ps.executeQuery(); results.next();)
                                                {
                                                    String tempID = results.getString("Major_System_Id");
                                               //     System.out.println(tempID);
                                                    boolean alreadythere = false;
                                              //      System.out.println((new StringBuilder()).append("sys size:").append(sys.size()).toString());
                                                    for(int j3 = 0; j3 < sys.size(); j3++)
                                                    {
                                                        MajorSystems maj = (MajorSystems)sys.get(j3);
                                                        if(!maj.Major_System_Id.equals(tempID))
                                                            continue;
                                                        alreadythere = true;
                                                        break;
                                                    }

                                                    if(!alreadythere)
                                                    {
                                                        MajorSystems ms = new MajorSystems();
                                                        ms.Major_System_Id = tempID;
                                                        sys.add(ms);
                                                    }
                                                }

                                                results.close();
                                                ps.close();
                                                for(int j2 = 0; j2 < sys.size(); j2++)
                                                {
                                                    MajorSystems ms = (MajorSystems)sys.get(j2);
                                                    String MajorSystemDesc = "select Major_System_Short_Desc from SEC_MST_MAJOR_SYSTEMS where Major_System_Id=?";
                                                    ps = connection.prepareStatement(MajorSystemDesc);
                                                    ps.setString(1, ms.Major_System_Id);
                                                    for(results = ps.executeQuery(); results.next();)
                                                        ms.Major_System_Desc = results.getString("Major_System_Short_Desc");

                                                    results.close();
                                                    ps.close();
                                                    try
                                                    {
                                                        String MinorSystems = "select distinct(Minor_System_Id) from SEC_MST_ROLE_MENUS where Role_Id=? and Major_System_Id=?";
                                                        ps = connection.prepareStatement(MinorSystems);
                                                        ps.setInt(1, rl.intValue());
                                                        ps.setString(2, ms.Major_System_Id);
                                                        MinorSystems mins;
                                                        for(results = ps.executeQuery(); results.next(); ms.SubSystems.add(mins))
                                                        {
                                                            String tempID = results.getString("Minor_System_Id");
                                                            boolean alreadythere = false;
                                                            mins = new MinorSystems();
                                                            mins.Minor_System_Id = tempID;
                                                            mins.Role = rl.intValue();
                                                        }

                                                        results.close();
                                                        ps.close();
                                                        for(int j3 = 0; j3 < ms.SubSystems.size(); j3++)
                                                        {
                                                            mins = (MinorSystems)ms.SubSystems.get(j3);
                                                            String MinorSystemDesc = "select Minor_System_Short_Desc from SEC_MST_MINOR_SYSTEMS where Major_System_Id=? and Minor_System_Id=?";
                                                            ps = connection.prepareStatement(MinorSystemDesc);
                                                            ps.setString(1, ms.Major_System_Id);
                                                            ps.setString(2, mins.Minor_System_Id);
                                                            results = ps.executeQuery();
                                                            if(results.next())
                                                                mins.Minor_System_Desc = results.getString("Minor_System_Short_Desc");
                                                            results.close();
                                                            ps.close();
                                                        }

                                                    }
                                                    catch(Exception e)
                                                    {
                                      //                  System.out.println((new StringBuilder()).append("error while reading minor systems").append(e).toString());
                                                        return;
                                                    }
                                                }

                                            }
                                            catch(Exception e)
                                            {
                                       //         System.out.println((new StringBuilder()).append("error while reading major systems").append(e).toString());
                                                return;
                                            }
                                        }

                                        pw.print("<html><head><meta http-equiv='Content-Type' content='text/html; charset=windows-1252'>");
                                        pw.print("<title>Twad Board Intranet Services</title>");
                                        pw.print("<script language='javascript' src='org/Security/scripts/twadNew.js'></script>");
                                        pw.print("<script language='javascript' src='org/Security/scripts/tabpane.js'></script>");
                                        pw.print("<script type='text/javascript' src='org/Security/scripts/StatusBarScrollText.js'></script>");
                                        pw.print("<script language='javascript'>function call(url){");
                                        pw.print("var ifa=document.getElementsByTagName('iframe')[0];ifa.src=url;}");
                                        pw.print("</script>");
                               //         System.out.println((new StringBuilder()).append("user_ password status :").append(status).toString());
                                        if(status.equalsIgnoreCase("1"))
                                        {
                                //            System.out.println("it is set to 1");
                                            pw.print((new StringBuilder()).append("<script language='javascript'>loadPageInNewWindow('").append(request.getContextPath()).append("/org/HR/HR1/EmployeeMaster/jsps/ChangePasswordJSP.jsp").append("');</script>").toString());
                                        }
                                        pw.print("<link href='css/index.css' rel='stylesheet' media='screen'/>");
                                        pw.print("<link href='css/doubletab2.css' rel='stylesheet' media='screen'/>");
                                        pw.print("</head><body leftmargin='0' topmargin='0' marginwidth='0' marginheight='0' OnLoad=\"tmx1a=window.setTimeout('scroll_status(100)',50);\">");
                                        pw.print("<table cellspacing='0' border='0' width='100%'>");
                                        pw.print((new StringBuilder()).append("<tr  height='89' style='background:images/top_sub_banner.jpg'><td height='89' background='images/top_sub_banner.jpg' colspan=3 align='right'><div><table border='0'><tr style=\"color:'#ffffff'\"><td ><div id='divpre' onclick=\"loadPageInNewWindow('").append(request.getContextPath()).append("/org/HR/HR1/EmployeeMaster/jsps/EmployeeOptionJSP.jsp')\" align='right' onmouseover=\"this.style.cursor='pointer';this.style.color='#000000';divpre.style.background='#cfdee1';\" onmouseout=\"this.style.cursor='default';this.style.color='#ffffff'; this.style.background='#006D8A'\"> <a>Preferences</a> </div></td><td >&nbsp;</td><td><!--<div id='divhelp' onclick=\"loadPage('Helpindex.jsp')\" align='right' onmouseover=\"this.style.cursor='pointer';this.style.color='#000000';divhelp.style.background='#cfdee1';\" onmouseout=\"this.style.cursor='default';this.style.color='#000000';divhelp.style.background='#ffffff';\"><a> Help</a> </div>--></td>").toString());
                                        pw.print("<td>&nbsp;</td><td ><div id='divlogout' onclick=loadPage('Logout.jsp') align='right' onmouseover=\"this.style.cursor='pointer';this.style.color='#000000';divlogout.style.background='#cfdee1';\" onmouseout=\"this.style.cursor='default';this.style.color='#ffffff';this.style.background='#006D8A'\"><a>Logout</a> </div></td></tr><tr></tr></div></td>");
                                        pw.print("<table  align='right' cellspacing=0 cellpadding=0><tr><td></td></tr><tr><td>        </td></tr></table>");
                                        pw.print("</tr>");
                                        pw.print("<tr>");
                                        pw.print((new StringBuilder()).append(createProfileBar(up)).append("</tr><tr><td colspan=3>").toString());
                                        pw.print("<table cellspacing='0' width='100%'><tr> <td width='100%'>");
                                        pw.print("<div class='tab-pane' id='tab-pane-1'>");
                                        String defaultPage = "userWelcome.jsp";
                                        for(int t1 = 0; t1 < sys.size(); t1++)
                                        {
                                            MajorSystems mjr = (MajorSystems)sys.get(t1);
                                            pw.print("<div class='tab-page'>");
                                            pw.print((new StringBuilder()).append("<h2 class='tab'>").append(mjr.Major_System_Desc).append("</h2><div>").toString());
                                            ArrayList al = new ArrayList();
                                            ArrayList major = new ArrayList();
                                            ArrayList minor = new ArrayList();
                                            ArrayList rollid = new ArrayList();
                                            ArrayList minordesc = new ArrayList();
                                            for(int t2 = 0; t2 < mjr.SubSystems.size(); t2++)
                                            {
                                                MinorSystems min = (MinorSystems)mjr.SubSystems.get(t2);
                                                System.out.println((new StringBuilder()).append("\t Sub system : ").append(min.Minor_System_Desc).toString());
                                                boolean b = false;
                                                if(minor.size() == 0)
                                                {
                                                    minor.add(min.Minor_System_Id);
                                                    major.add(mjr.Major_System_Id);
                                                    rollid.add(String.valueOf(min.Role));
                                                    minordesc.add(min.Minor_System_Desc);
                                                } else
                                                {
                                                    int no = minor.size();
                                                    boolean mm = false;
                                                    for(int k = 0; k < no; k++)
                                                    {
                                                        String strminor = (String)minor.get(k);
                                                        String strmajor = (String)major.get(k);
                                                        String strminordesc = (String)minordesc.get(k);
                                                        if(!strminordesc.equalsIgnoreCase(min.Minor_System_Desc))
                                                            continue;
                                                        String rid = (String)rollid.get(k);
                                           //             System.out.println((new StringBuilder()).append("rids .........").append(rid).toString());
                                                        rid = (new StringBuilder()).append(rid).append(",").append(min.Role).toString();
                                                        rollid.remove(k);
                                                        rollid.add(k, rid);
                                                        mm = true;
                                                        break;
                                                    }

                                                    if(!mm)
                                                    {
                                                        minor.add(min.Minor_System_Id);
                                                        major.add(mjr.Major_System_Id);
                                                        rollid.add(String.valueOf(min.Role));
                                                        minordesc.add(min.Minor_System_Desc);
                                                    }
                                                }
                                            }

                                            for(int t2 = 0; t2 < minor.size(); t2++)
                                            {
                                                if(t2 == 0)
                                                    pw.print((new StringBuilder()).append("<input type='BUTTON' value='").append((String)minordesc.get(t2)).append("' onclick=\"call('MenuGenerator.con?Role=").append((String)rollid.get(t2)).append("&Main=").append((String)major.get(t2)).append("&Sub=").append((String)minor.get(t2)).append("')\">").toString());
                                                else
                                                    pw.print((new StringBuilder()).append("&nbsp;&nbsp;<input type='BUTTON' value='").append((String)minordesc.get(t2)).append("' onclick=\"call('MenuGenerator.con?Role=").append((String)rollid.get(t2)).append("&Main=").append((String)major.get(t2)).append("&Sub=").append((String)minor.get(t2)).append("')\">").toString());
                                                if(t1 == 0 && t2 == 0)
                                                    defaultPage = (new StringBuilder()).append("MenuGenerator.con?Role=").append((String)rollid.get(t2)).append("&Main=").append((String)major.get(t2)).append("&Sub=").append((String)minor.get(t2)).toString();
                                            }

                                            pw.print("</div></div>");
                                        }

                                        pw.print("</div>");
                                        pw.print("</td></tr><tr><td>");
                                        pw.print((new StringBuilder()).append("<iframe id='mydiv' name='menuPane' src='").append(defaultPage).append("' height='600px' width='100%'>").toString());
                                        pw.print("</td></tr></table>");
                                        pw.print("</td></tr></table>");
                                        pw.flush();
                                    }
                                }
                                catch(Exception e)
                                {
                           //         System.out.println((new StringBuilder()).append("exception while reading roles : ").append(e).toString());
                                }
                            }
                            catch(Exception e)
                            {
                           //     System.out.println((new StringBuilder()).append("Result set : ").append(e).toString());
                            }
                        }
                        catch(Exception e)
                        {
                            session.invalidate();
                            pw.print("<script>document.location=\"index.jsp?message=yes\";</script>");
                        }
                    }
                    catch(Exception e)
                    {
                        session.invalidate();
                        pw.print("<script>document.location=\"index.jsp?message=yes\";</script>");
                    }
                }
                catch(Exception e)
                {
                    session.invalidate();
                    pw.print("<script>document.location=\"index.jsp?message=yes\";</script>");
                }
            }
            catch(Exception e)
            {
                System.out.println("in catch1");
                pw.print("<script>document.location=\"index.jsp?message=yes\";</script>");
            }
        }
        catch(Exception e)
        {
            System.out.println("in catch2");
            pw.print("<script>document.location=\"index.jsp?message=yes\";</script>");
        }
    }

    private String createProfileBar(UserProfile up)
    {
        String prf = "";
        prf = "<td><div align='left'>";
        prf = (new StringBuilder()).append(prf).append("<b> Name &nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;:</b> ").append(up.getEmployeePrefix()).append(" ").append(up.getEmpInitial()).append(".").append(up.getEmployeeName()).append("</div></td>").toString();
        prf = (new StringBuilder()).append(prf).append("<td align='right' ><div align='right'><b>Office Level :</b></td><td align='left' ><div align='left'> ").append(up.getOfficeLevel()).append("</div></td>").toString();
        prf = (new StringBuilder()).append(prf).append("</tr><tr class='ProfileBand'><td><div align='left'><b>Designation :</b> ").append(up.getDesignation()).append("</div></td>").toString();
        prf = (new StringBuilder()).append(prf).append("<td align='right'><div align='right'><b>Office Name :</b></div></td><td align='left' ><div align='left'>").append(up.getOfficeShortName()).append("</div></td>").toString();
        return prf;
    }

    public ServletLogin()
    {
        $init$();
    }

    private static final String CONTENT_TYPE = "text/html; charset=windows-1252";
    ServletConfig config;
}