<!DOCTYPE HTML PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN"
"http://www.w3.org/TR/html4/loose.dtd">
<%@ page contentType="text/html;charset=windows-1252" import="java.util.*" %>
     
<html>
  <head>
    <meta http-equiv="Content-Type" content="text/html; charset=windows-1252"/>
    <title>GPF Transaction Types</title>
    <link href="../../../../../css/Sample3.css" rel="stylesheet" media="screen"/>
   <script type="text/javascript" src="../scripts/GPF_Trans_Types.js">  </script>
    
 
    <style type="text/css">
.cal {font-family:verdana; font-size:12px;}
</style>
  </head>
 

  <body onload="call('get')" >
    <div align="center" id="tt">
    <form name="Hrm_TransJoinForm" id="Hrm_TransJoinForm">
        <table cellspacing="3" cellpadding="2" border="1" width="100%" id="fir">
          <tr class="tdH">
            <td colspan="2">
              <div align="center">
                <strong>GPF Transaction Types</strong>
              </div>
            </td>
          </tr>
         
         
          <tr class="table">
            <td width="30%">
              <div align="left">
                Transaction Type Id
              </div>
            </td>
            <td>
              <div align="left">
                <input type="text" name="typeid" id="typeid" maxlength="5"  size="6"  />
              </div>
            </td>
          </tr>
          <tr class="table">
            <td>
              <div align="left">
             Transaction Type Description
            </div>
            </td>
            <td>
              <div align="left">
               <input type="text" name="typedesc" id="typedesc" maxlength="20"  size="15" onkeypress="return filter_spl(event,this)" />
         </div>
         </td>
         </tr>
          <tr class="table">
             <td><div align="left">CR AccountHead Code</div></td>
             <td>
              <div align="left">
                <input type="text" name="crcode" id="crcode" maxlength="6"  size="6" onkeypress="return filter_real(event,this,6,0)" />
              </div>
             </td>
          </tr>
          <tr class="table">
            <td><div align="left">DB AccountHead Code</div></td>
            <td>
            <div align="left">
           <input type="text" name="dbcode" id="dbcode" maxlength="6"  size="6" onkeypress="return filter_real(event,this,6,0)" />
            </div>
            </td>
          </tr>
          <tr class="table">
          
          <td>
            <div align="left">Fund Nature</div>
            </td>
            <td>
              <div align="left">
               <select id="fundnature" name="fundnature" >
               <option selected="selected" value="--Select Fund Nature--" >--Select Fund Nature--</option>
               <option value="CR" >CR</option>
               <option value="DB" >DB</option>
               <option value="Impound" >Impound</option>
               </select>  
              </div>
            </td>
           
          </tr>
         <tr class="tdH">
            <td colspan="2">
              <div align="center">
                <input type="button" name="add" id="add" value="ADD" onclick="call('Add')"/>
                  
                <input type="button" name="update" id="update" onclick="call('Update')" value="UPDATE"/>
                 
                <input type="button" name="delete1" id="delete1" value="DELETE" onclick="call('Delete')"/>
                  
                <input type="button" name="clear" id="clear" value="CLEAR ALL" onclick="clear1()"/>
              </div>
            </td>
          </tr>
        </table>
        
    
         <table id="Existing" cellspacing="2" cellpadding="3" border="1"
               width="100%" align="center">
          <tr class="tdH">
            <th>Select</th>
            <th>Transaction Type Id</th>
            <th>Transaction Type Description</th>
            <th>CR AccountHead Code</th>
            <th>DB AccountHead Code</th>
            <th>Fund Nature</th>
          </tr>
        
        <tbody id="tlist" class="table">
          
          </tbody>
        
         
        </table>
        </form>
        </div>
  </body>
</html>