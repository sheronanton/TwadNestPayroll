var winemp;
var seq = 0;
var common = "";
var length = 0;
var flag, command, response="";
var pagesize = 10;
var _Service_Period_Beg_Year=1971;
self.moveTo(0,0);self.resizeTo(screen.availWidth,screen.availHeight);
function stateChanged()
{
    var flag,command,response;
    var month=new Array('JAN','FEB','MAR','APR','MAY','JUN','JUL','AUG','SEP','OCT','NOV','DEC');
  
    if(xmlhttp.readyState==4)
    {
    	
       if(xmlhttp.status==200)
       {
    	   
            response=xmlhttp.responseXML.getElementsByTagName("response")[0];
            command=response.getElementsByTagName("command")[0].firstChild.nodeValue;
            flag=response.getElementsByTagName("flag")[0].firstChild.nodeValue;
            
           
       }
    }
}


function loadMonth()
{
	
	var sales_year=document.getElementById("syear").value;
	var length=sales_year.length;
	//alert(length);
	if(length!=4)
		alert("Check it your Year ")
	
	
    var dt=new Date();
    var year=dt.getFullYear();
    var month=dt.getMonth();
    month=month+1;
    var sales_year=document.getElementById("syear").value;
    var monthNames = new Array("January","February","March","April","May","June","July","August","September","October","November","December");
    var sales_month=document.getElementById("smonth");
    if(sales_year!=year){
    	       month=12;
    	    
    }
       
    
   var child=sales_month.childNodes;
   for(var c=child.length-1;c>1;c--)
   {
       sales_month.removeChild(child[c]);
   }
    for(i=month-1;i>month-4;i++)
    {
        var opt =document.createElement("option"); 
        var text=document.createTextNode(monthNames[i]);
        
        opt.setAttribute("value",i+1);
        opt.appendChild(text);
        sales_month.appendChild(opt);
       
    }
    
   
   
}


					
					
function numbersonly1(e,t)
{
    var unicode=e.charCode? e.charCode : e.keyCode;
   if(unicode==13)
    {
      try{t.blur();}catch(e){}
      //document.HRE_EmployeeServiceDetails.txtSNo.focus();
      return true;
    
    }
    if ( unicode!=8 && unicode !=9  )
    {
        if ((unicode<48||unicode>57 ) && (unicode<35||unicode>40 ) && unicode!=46 )
            return false ;
    }
 }


function compareDates (value1, value2) 
{
	var date1, date2;
	var month1, month2;
	var year1, year2;

	month1 = value1.substring (0, value1.indexOf ("-"));
	date1 = value1.substring (value1.indexOf ("-")+1, value1.lastIndexOf ("-"));
	year1 = value1.substring (value1.lastIndexOf ("-")+1, value1.length);

	month2 = value2.substring (0, value2.indexOf ("-"));
	date2 = value2.substring (value2.indexOf ("-")+1, value2.lastIndexOf ("-"));
	year2 = value2.substring (value2.lastIndexOf ("-")+1, value2.length);

	if (year1 > year2) return 1;
	else if (year1 < year2) return -1;
	else if (month1 > month2) return 1;
	else if (month1 < month2) return -1;
	else if (date1 > date2) return 1;
	else if (date1 < date2) return -1;
	else return 0;
	} 


String.prototype.trim = function() 
{
	a = this.replace(/^\s+/, '');
	return a.replace(/\s+$/, '');
	};
function servicepopupSR()
{

	if (winemp && winemp.open && !winemp.closed)
	{
		winemp.resizeTo(500,600);
		winemp.moveTo(200,200);
		winemp.focus();
		return ;
	}
	//   alert('test');    
	window.open("../../../../org/HR/HR1/EmployeeMaster/jsps/EmpServicePopup_leave.jsp","Employeesearch","status=1,height=500,width=600,resizable=YES, scrollbars=yes");
	winemp.moveTo(250,250); 
	winemp.focus();

}


function doParentEmp(emp,name,designation)
{

	document.getElementById("txtEmployeeid").value=emp; 
	metnew();
	closeWin();
	

}
var empn=0;


function met() 
{

    xmlhttp = getTransport();
    if (xmlhttp == null) {
        alert("Your borwser doesnot support AJAX");
        return;
    }

    empn = document.getElementById("txtEmployeeid").value;   
    var offid = document.getElementById("txtOffId").value;
    if (empn == "") {
    } else {
        var urlhh = "../../../../EmpSelectionPopupforOffice1?Command=loadempedit&txtEmployeeid="+empn+"&offid="+offid;

        xmlhttp.onreadystatechange = function()
        {
            if (xmlhttp.readyState == 4)
            {
                if (xmlhttp.status == 200) 
                {
                    var responsee = xmlhttp.responseXML
                    .getElementsByTagName("response")[0];
                    var emp_status1=    responsee
                    .getElementsByTagName("emp_status")[0].firstChild.nodeValue;
                   
                    var flag = responsee.getElementsByTagName("status")[0].firstChild.nodeValue;
                    if ((flag == "sameoff") || (flag == ("sr")) )
                    {
                       
                        document.getElementById("emp_name").value = responsee
                        .getElementsByTagName("name")[0].firstChild.nodeValue;
                        document.getElementById("desg_name").value = responsee
                        .getElementsByTagName("desg")[0].firstChild.nodeValue;
                   
                    }
                    else if(flag == "not_sr")
                    {
                       
                        if((emp_status1=="DTH")||(emp_status1=="RES")||(emp_status1=="DIS")||(emp_status1=="SAN"))
                        {
                           
                            document.getElementById('txtEmployeeid').value = "";
                            document.getElementById('emp_name').value = "";
                            document.getElementById('desg_name').value = "";
                            alert("This Employee Retired!");
                            clearAll();
                        }
                        else
                        {
                            document.getElementById('txtEmployeeid').value = "";
                            document.getElementById('emp_name').value = "";
                            document.getElementById('desg_name').value = "";
                            alert("Employee ID not belonging SR Control Office!");
                            clearAll();
                            
                        }
                    }
                    else if((flag == "wrong") ||(emp_status1=="nostatusid")){
                        document.getElementById('txtEmployeeid').value = "";
                        document.getElementById('emp_name').value = "";
                        document.getElementById('desg_name').value = "";
                        alert("Employee ID Doesn't Exist!");
                        clearAll();
                    }
                    else
                        {
                        document.getElementById('txtEmployeeid').value = "";
                        document.getElementById('emp_name').value = "";
                        document.getElementById('desg_name').value = "";
                        alert("loading failure");
                        clearAll();
                        }
                   

                }
            }

        };
        xmlhttp.open("GET", urlhh, true);
        xmlhttp.send(null);
    }

   

}

function metnew()
{


    xmlhttp = getTransport();
    if (xmlhttp == null) {
        alert("Your borwser doesnot support AJAX");
        return;
    }

    empn = document.getElementById("txtEmployeeid").value;   
    var offid = document.getElementById("txtOffId").value;
    if (empn == "") {
    } else {
        var urlhh = "../../../../EmpSelectionPopupforOffice1?Command=loadempedit&txtEmployeeid="+empn+"&offid="+offid;

        xmlhttp.onreadystatechange = function()
        {
            if (xmlhttp.readyState == 4)
            {
                if (xmlhttp.status == 200) 
                {
                    var responsee = xmlhttp.responseXML
                    .getElementsByTagName("response")[0];
                    var emp_status1=    responsee
                    .getElementsByTagName("emp_status")[0].firstChild.nodeValue;
                   
                    var flag = responsee.getElementsByTagName("status")[0].firstChild.nodeValue;
                    if ((flag == "sameoff") || (flag == ("sr")) )
                    {
                       
                        document.getElementById("emp_name").value = responsee.getElementsByTagName("name")[0].firstChild.nodeValue;
                        document.getElementById("desg_name").value = responsee.getElementsByTagName("desg")[0].firstChild.nodeValue;
                   
                    }
                    else if(flag == "not_sr")
                    {
                       
                        if((emp_status1=="DTH")||(emp_status1=="RES")||(emp_status1=="DIS")||(emp_status1=="SAN"))
                        {
                           
                            document.getElementById('txtEmployeeid').value = "";
                            document.getElementById('emp_name').value = "";
                            document.getElementById('desg_name').value = "";
                            alert("This Employee Retired!");
                            clearAll();
                        }
                        else
                        {
                            document.getElementById('txtEmployeeid').value = "";
                            document.getElementById('emp_name').value = "";
                            document.getElementById('desg_name').value = "";
                            alert("Employee ID not belonging SR Control Office!");
                            clearAll();
                        }
                    }
                    else if((flag == "wrong") ||(emp_status1=="nostatusid")){
                        document.getElementById('txtEmployeeid').value = "";
                        document.getElementById('emp_name').value = "";
                        document.getElementById('desg_name').value = "";
                        alert("Employee ID Doesn't Exist!");
                        clearAll();
                    }
                    else
                        {
                        document.getElementById('txtEmployeeid').value = "";
                        document.getElementById('emp_name').value = "";
                        document.getElementById('desg_name').value = "";
                        alert("loading failure");
                        clearAll();
                        }
                   

                }
            }

        };
        xmlhttp.open("GET", urlhh, true);
        xmlhttp.send(null);
    }

  
  // getDetails();
   getSurrenderDate();
  // getDetails();
  /* if(document.geElementById("monthbasic").value=="")
	   getSurrenderDate();
   */
   

}


function getSurrenderDate()
{
	var emp_id=document.getElementById("txtEmployeeid").value;

	url="../../../../Surrender_cutoff_details?command=GetDate&emp_id="+emp_id;

	var req=getTransport();
	req.open("POST",url,true);   

	req.onreadystatechange=function()
	{

		processResponse(req);
	};   
	req.send(null);

}



function closeWin()
{
	if (winemp && winemp.open && !winemp.closed) winemp.close();
}
window.onunload=function()
{
	if (winemp && winemp.open && !winemp.closed) winemp.close();
}
function changepagesize()
{
	
	pagesize = document.getElementById("cmbpagination").value;
	var len = response.getElementsByTagName("EMPLOYEE_ID").length;
	 var cmbpage = document.getElementById("cmbpage");

	try 
	{
		cmbpage.innerHTML = "";
	} catch (e) 
	{
		cmbpage.innerText = "";
	}

	

	var i = 1;
	for (i = 1; i <= ((len / pagesize) + 1); i++) 
	{
		var option = document.createElement("OPTION");
		option.text = i;
		option.value = i;
		try 
		{
			cmbpage.add(option);
		} catch (errorObject) 
		{
			cmbpage.add(option, null);
		}
	}
	

}
function changepage()
{

	var tlist = document.getElementById("tblList");
	try 
	{
		tlist.innerHTML = "";
	} 
	catch (e) 
	{
		tlist.innerText = "";
	}
	try{

	var len = response.getElementsByTagName("EMPLOYEE_ID").length;
	
	if(response.getElementsByTagName("flag")[0].firstChild.nodeValue=="success")
		{
	var pageno = document.getElementById("cmbpage").value;

	var ul = 0, ll = 0;

	ul = pageno * pagesize;
	ll = ul - pagesize;

	for ( var i = ll; i < ul; i++)
	{

		var EMPLOYEE_ID = response.getElementsByTagName("EMPLOYEE_ID")[i].firstChild.nodeValue;
		var surrenderdate = response.getElementsByTagName("surrenderdate")[i].firstChild.nodeValue;
		var REMARKS = response.getElementsByTagName("REMARKS")[i].firstChild.nodeValue;
		var PROCESS_FLOW_ID = response.getElementsByTagName("PROCESS_FLOW_ID")[i].firstChild.nodeValue;
		var employee_name = response.getElementsByTagName("employee_name")[i].firstChild.nodeValue;
		var designation = response.getElementsByTagName("designation")[i].firstChild.nodeValue;
		
		
		var tr = document.createElement("TR");
		tr.id = seq;
		var td = document.createElement("TD");
		var anc = document.createElement("A");

		if (PROCESS_FLOW_ID == "FR") 
		{
			var vali = document.createTextNode("Validated");
			td.appendChild(vali);
			tr.appendChild(td);
		} 
		else 
		{

			var url = "javascript:viewDetails('" + seq + "')";
			anc.href = url;
			var edit = document.createTextNode("Edit");
			anc.appendChild(edit);
			td.appendChild(anc);
			var sch_id=document.createElement("TEXT");
	        sch_id.type="hidden";
	        sch_id.name="name"+seq;
	        sch_id.id="id"+seq;
	        sch_id.value="txtEmployeeid="+EMPLOYEE_ID;
	        td.appendChild(sch_id);
			tr.appendChild(td);
		}

		var td1 = document.createElement("TD");
		var tid = document.createTextNode(EMPLOYEE_ID);
		td1.appendChild(tid);
		tr.appendChild(td1);

		var td2 = document.createElement("TD");
		var cutoff = document.createTextNode(employee_name);
		td2.appendChild(cutoff);
		tr.appendChild(td2);

		var td3 = document.createElement("TD");
		var surr = document.createTextNode(designation);
		td3.appendChild(surr);
		tr.appendChild(td3);
		
		var td4 = document.createElement("TD");
		var lstcr = document.createTextNode(surrenderdate);
		td4.appendChild(lstcr);
		tr.appendChild(td4);

		tlist.appendChild(tr);

		seq++;
	}
	}
	
	else
	{
		 var iframe=document.getElementById("tblList");
         iframe.focus();
		 if(navigator.appName.indexOf('Microsoft')!=-1)
             iframe.innerHTML="<tr><td align=center colspan=4>There is No Date to Display</td></tr>";
         else
             iframe.innerText="There is No Date to Display";
         iframe.innerHTML="<tr><td align=center colspan=6>There is No Date to Display</td></tr>";
	}}
	catch(s)
	{
		//alert(s);
	}
	
	   document.surrender_cut_off.CmdAdd.disabled=false;
	   document.surrender_cut_off.CmdUpdate.disabled=true;
	   document.surrender_cut_off.CmdDelete.disabled=true;
	   document.surrender_cut_off.CmdValidate.disabled=true;

}

function getTransport()
{
 var req = false;
 try 
 {
       req= new ActiveXObject("Msxml2.XMLHTTP");
 }
 catch (e) 
 {
       try 
       {
            req = new ActiveXObject("Microsoft.XMLHTTP");
       }
       catch (e2) 
       {
            req = false;
       }
 }
 if (!req && typeof XMLHttpRequest != 'undefined') 
 {
       req = new XMLHttpRequest();
 }   
 return req;
}


function dt_cmr1()
{
	var cuoffdt = document.surrender_cut_off.cod.value;
	if(cuoffdt=="")
		{
		alert("Please Enter Cut-Off Date!");
		
		}else
			{
	
	var str=cuoffdt.toString();
	var fr_arr=str.split("/");
	var frm_dte=parseInt(str.substring(0, 2),10);
	var frm_mte=parseInt(str.substring(3, 5),10);
	var frm_yre=parseInt(str.substring(6, 10),10);	
	var my_arr=new Array();
	my_arr.push("last_surrender_dt");
	my_arr.push("last_date_of_el_credit");
	my_arr.push("last_service_verified_dt");
	var local=0;

	var prob="yet_to";
	var retu=false;	


	pastureLoop:
		if(prob=="yet_to")
		{
			//alert("local  "+local);
			for (var i=0;i<3;i++)
			{	
				//alert("inder for loop of "+i);
				//proc="exce";
				local++;
				var new_val=document.getElementById(my_arr[i]).value;		
				var new_val_str=new_val.toString();	
				var to_dt=parseInt(new_val_str.substring(0, 2),10);
				var to_mt=parseInt(new_val_str.substring(3, 5),10);
				var to_yr=parseInt(new_val_str.substring(6, 10),10);
				
				if (frm_yre >= to_yr) 
				{


					if (frm_yre > to_yr) 
					{
//						alert(frm_yre + ">" + to_yr);
//						alert(" year no problem");
						retu = true;
						//break pastureLoop;
					} else if(frm_yre == to_yr)
					{
						//alert(frm_yre + "==" + to_yr);
						if (frm_mte >= to_mt) {


							if (frm_mte > to_mt) {
								//alert(frm_mte + ">" + to_mt);
								//alert(" month no problem");
								retu = true;
								//break pastureLoop;
							} else if
								(frm_mte == to_mt)
								{
								//alert(frm_mte + "==" + to_mt);

								if (frm_dte > to_dt) {
									//alert(frm_dte + ">" + to_dt);
									retu = true;
									//break pastureLoop;
								} else {
									//alert("else   " + frm_dte + ">" + to_dt);
									retu = false;
									prob="prob";
									break pastureLoop;
								}

								}
						}
						else
						{
							//alert("else   " + frm_mte + ">" + to_mt);
							retu = false;
							prob="prob";
							break pastureLoop;
						}

					}

				} else {
					//proc="exce";
					// alert("else "+frm_yre+">="+to_yr);
					retu = false;
					prob="prob";
					break pastureLoop;
				}

			}	
		}
	if(retu==false)
	{
		var newvals="";
		if(local==1)
		{
			newvals="Last Surrender Date";
		}
		else if(local==2)
		{
			newvals="Last Date of EL Credit";
		}
		else if(local==3)
		{
			newvals="Last Service Verified Date";
		}

		alert("Your Entry Of ("+newvals+") Should be Lesser than Cutoff Date!");	
		document.getElementById(my_arr[local-1]).value="";
		document.getElementById(my_arr[local-1]).focus();
	}
	return retu;
			}
}

function new_dt_cmpr()
{

	//alert("office and cutoff compare");
	var rs=dt_cmr1_blur22('cod','of_date','>');
	//alert(rs);
	if (rs==false)
	{
		alert("Cutoff Date should be greater than Office cutoff");
		document.surrender_cut_off.cod.value="";
	}
	
}

function dt_cmr1_blur(idss) 
{

	var cuoffdt = document.surrender_cut_off.cod.value;
	if(cuoffdt=="")
		{
		alert("Please Enter Cut-Off Date");
		idss.value="";
		document.surrender_cut_off.cod.focus();
		
		}
	else
		{
	var str = cuoffdt.toString();
	var fr_arr = str.split("/");
	var frm_dte = parseInt(str.substring(0, 2), 10);
	var frm_mte = parseInt(str.substring(3, 5), 10);
	var frm_yre = parseInt(str.substring(6, 10), 10);
	var ids = idss.id;
	var new_val = document.getElementById(ids).value;
	if(new_val!="")
	{
		var new_val_str = new_val.toString();
		var to_dt = parseInt(new_val_str.substring(0, 2), 10);
		var to_mt = parseInt(new_val_str.substring(3, 5), 10);
		var to_yr = parseInt(new_val_str.substring(6, 10), 10);
		var retu = false;
		var proc="yet_to";

		pastureLoop1:
			if(proc=="yet_to"){
				if (frm_yre >= to_yr) {
					proc="exce";

					if (frm_yre > to_yr) {
//						alert(frm_yre + ">" + to_yr);
//						alert(" year no problem");
						retu = true;
						break pastureLoop1;
					} else if(frm_yre == to_yr)
					{
						//alert(frm_yre + "==" + to_yr);
						if (frm_mte >= to_mt) {


							if (frm_mte > to_mt) {
								//alert(frm_mte + ">" + to_mt);
								//alert(" month no problem");
								retu = true;
								break pastureLoop1;
							} else if
							(frm_mte == to_mt)
							{
								//alert(frm_mte + "==" + to_mt);

								if (frm_dte > to_dt) {
									//alert(frm_dte + ">" + to_dt);
									retu = true;
									break pastureLoop1;
								} else {
									//alert("else   " + frm_dte + ">" + to_dt);
									retu = false;
									break pastureLoop1;
								}

							}
						}
						else
						{
							//alert("else   " + frm_mte + ">" + to_mt);
							retu = false;
							break pastureLoop1;
						}

					}

				} else {
					proc="exce";
					// alert("else "+frm_yre+">="+to_yr);
					retu = false;
				}
			}

	
		if (retu == false) {
		alert("Your Date Entry Should be Lesser than Cutoff Date!");
		document.getElementById(ids).value = "";
		document.getElementById(ids).focus();
		}
	}
		}
}
 function clearAll()
 {
	 location.reload(true);

 }
 
 function Exit()
 {
    self.close();
 }
// function nullCheck()
// {
//	
//           if((document.surrender_cut_off.txtEmployeeid.value==""))
//           { 
//                alert("Please Enter Employee ID");
//                document.surrender_cut_off.txtEmployeeid.focus();
//                return false;
//           }
//           else if(document.surrender_cut_off.cod.value=="" )
//           { 
//                alert("Please Enter the Cutoff Date");
//                document.surrender_cut_off.cod.focus();
//                return false;
//           }
//           else if(document.surrender_cut_off.last_surrender_dt.value=="" )
//          { 
//               alert("Please Enter the Last surrender Date");
//               document.surrender_cut_off.last_surrender_dt.focus();
//               return false;
//          }
//            
//          	 else if(document.surrender_cut_off.last_date_of_el_credit.value=="" )
//             { 
//                  alert("Please Enter the Last date of EL Credit");
//                  document.surrender_cut_off.last_date_of_el_credit.focus();
//                  return false;
//             }
//           
//          	 else if(document.surrender_cut_off.last_service_verified_dt.value=="" )
//             { 
//                  alert("Please Enter the Last Service verified Date");
//                  document.surrender_cut_off.last_service_verified_dt.focus();
//                  return false;
//             }
//            
//              return true;
//  } 
 
 function nullChecknew()
 {
	 if((document.surrender_cut_off.txtEmployeeid.value==""))
       { 
          alert("Please Enter Employee ID");
          document.surrender_cut_off.txtEmployeeid.focus();
          return false;
       }
    else if(document.surrender_cut_off.cod.value=="" )
       { 
          alert("Please Enter the Cutoff Date");
          document.surrender_cut_off.cod.focus();
          return false;
       }
     else if(document.surrender_cut_off.last_surrender_dt.value=="" )
      { 
         alert("Please Enter the Last surrender Date");
         document.surrender_cut_off.last_surrender_dt.focus();
         return false;
      }
      
    	 else if(document.surrender_cut_off.last_service_verified_dt.value=="" )
          { 
            alert("Please Enter the Last date of EL Credit");
            document.surrender_cut_off.last_service_verified_dt.focus();
            return false;
          }
    else
           {
            	   callServer('Check','null');
           }
                   
            return true;      
      
     } 
 
 function callServer(command,param)
 {
	    var txtOffId=document.getElementById("txtOffId").value;
        var txtEmployeeid=document.getElementById("txtEmployeeid").value;
        try
        {
        var last_surrender_dt=document.getElementById("surrender_cod").value;
        }
        catch(err)
        {
        }
        try{
        var remark=document.getElementById("remark").value;
        }
        catch(err)
        {
        }
      
        var url="";
        if(command=="Add")

        {
        			url="../../../../Surrender_cutoff_details?command=Add&txtEmployeeid="+txtEmployeeid+"&last_surrender_dt=" + last_surrender_dt+"&remark="+remark+"&office_id="+txtOffId;
        		
        			var req=getTransport();
        			req.open("POST",url,true);   

        			req.onreadystatechange=function()
        			{

        				processResponse(req);
        			};   
        			req.send(null);
        		
        	

        }
        else if(command=="Update")
        {
                    		url="../../../../Surrender_cutoff_details?command=Update&txtEmployeeid="+txtEmployeeid+"&last_surrender_dt=" + last_surrender_dt+"&remark="+remark+"&office_id="+txtOffId;
                    			var req=getTransport();
                    		req.open("POST",url,true);        
                    		req.onreadystatechange=function()
                    		{
                    			processResponse(req);
                    		};   
                    		req.send(null);
                    
                  

        }
        
        else if(command=="Delete")
        {  
        	       url="../../../../Surrender_cutoff_details?command=delete&txtEmployeeid=" + txtEmployeeid;
                   var req=getTransport();
                    req.open("POST",url,true);        
                    req.onreadystatechange=function()
                    {
                       processResponse(req);
                    }   
                    req.send(null);
        }
        else if(command=="Validate")
        {
               
        	        url="../../../../Surrender_cutoff_details?command=Validate&txtEmployeeid="+txtEmployeeid+"&last_surrender_dt=" + last_surrender_dt+"&remark="+remark+"&office_id="+txtOffId;
    		        var req=getTransport();
                    req.open("POST",url,true);        
                    req.onreadystatechange=function()
                    {
                       processResponse(req);
                    };   
                    req.send(null);
                   

        }
        else if(command=="Get")
        {            
        	
        	 var txtOffId=document.getElementById("txtOffId").value;
            url="../../../../Surrender_cutoff_details?command=Get&office_id="+txtOffId;
            seq=0;         
            var req=getTransport();
            req.open("POST",url,true); 
            req.onreadystatechange=function()
            {
               viewResponse(req);
            }   
                    req.send(null);
        }
        else if(command=="Check")
        {
                    var flag=document.getElementById("txtEmployeeid").value;
                    if(flag.length>0)
                    {
                    	 url="../../../../Surrender_cutoff_details?command=check&txtEmployeeid="+txtEmployeeid;
                    var req=getTransport();
                    req.open("GET",url,true);        
                    req.onreadystatechange=function()
                    {
                       processResponse(req);
                    }   
                    req.send(null);
                    }

        }
        
}  
 function processResponse(req)
 {
	
	 if(req.readyState==4)
     { 
		
     	
         if(req.status==200)
         {  
        	// alert(req.responseText);
        	 var baseResponse=req.responseXML.getElementsByTagName("response")[0];
        	
      	     updateResponse(baseResponse);
         }
     }
	 
 }
 var checkflag=false;
 function updateResponse(response)
 {
	 
 	var res=response.getElementsByTagName("flag")[0].firstChild.nodeValue;
 	
 	if(res=="success")
 	{
 		if(response.getElementsByTagName("command")[0].firstChild.nodeValue=="Add")
 		{
 			
 			alert("Record Added Successfully");			
 			clearAll();
 			callServer('Get','null');
 		}
 		else if(response.getElementsByTagName("command")[0].firstChild.nodeValue=="pass")
 		{
 			
 			var sanctionid=response.getElementsByTagName("sanctionid")[0].firstChild.nodeValue;
 			
 			var processflow=response.getElementsByTagName("processflow")[0].firstChild.nodeValue;
 			var offname=response.getElementsByTagName("off_name")[0].firstChild.nodeValue;
 			var offdesig=response.getElementsByTagName("off_design")[0].firstChild.nodeValue;
 			var sanprocno=response.getElementsByTagName("p_no")[0].firstChild.nodeValue;
 			var sanprocdate=response.getElementsByTagName("p_date")[0].firstChild.nodeValue;
 			var sancdays=response.getElementsByTagName("no_days")[0].firstChild.nodeValue;
 			var remark=response.getElementsByTagName("remark")[0].firstChild.nodeValue;
 			var applieddate=response.getElementsByTagName("app_date")[0].firstChild.nodeValue;
 			var grade_pay=response.getElementsByTagName("grade_pay")[0].firstChild.nodeValue;
 			var pay_band=response.getElementsByTagName("pay_band")[0].firstChild.nodeValue;
 			var pay_grade_value=response.getElementsByTagName("pay_grade_value")[0].firstChild.nodeValue;
 			var pay_band_value=response.getElementsByTagName("pay_band_value")[0].firstChild.nodeValue;
 			
 			document.getElementById("cod").value=sanctionid;
 			document.getElementById("presid_officer").value=offname;
 			document.getElementById("presid_desig").value=offdesig;
 			document.getElementById("sancprocno").value=sanprocno;
 			document.getElementById("slsprocdate").value=sanprocdate;
 			document.getElementById("no_days1").value=sancdays;
 			document.getElementById("remark").value=remark;
 			document.getElementById("applieddate").value=applieddate;
 			document.getElementById("gradecode").value=grade_pay;
			document.getElementById("bandcode").value=pay_band;

			document.getElementById("gradepay").value=pay_grade_value;
			document.getElementById("payband").value=pay_band+" - "+pay_band_value;
			var recordlen=response.getElementsByTagName("count").length;
			var tot_month=0;
			var tot_sls=0;
 			for(k=0;k<recordlen;k++)
 			{
 				
 				var payid=response.getElementsByTagName("element_id")[k].firstChild.nodeValue;
 				var payvalue=response.getElementsByTagName("element_value")[k].firstChild.nodeValue;
 				var slsvalue=response.getElementsByTagName("element_sls")[k].firstChild.nodeValue;
 				if(payid=="E01")
 				{
 					document.getElementById("monthbasic").value=payvalue;
 					document.getElementById("halfbasic").value=slsvalue;
 				}
 				else if(payid=="E05")
 				{
 					document.getElementById("monthda").value=payvalue;
 					document.getElementById("halfda").value=slsvalue;
 				}
 				else if(payid=="E06")
 				{
 					document.getElementById("monthhra").value=payvalue;
 					document.getElementById("halfhra").value=slsvalue;
 				}
 				else if(payid=="E07")
 				{
 					document.getElementById("monthcca").value=payvalue;
 					document.getElementById("halfcca").value=slsvalue;
 					
 				}
 				
 				tot_month=parseInt(tot_month)+parseInt(payvalue);
 				tot_sls=parseInt(tot_sls)+parseInt(slsvalue);
			
 			}
 			document.getElementById("permonthtotal").value=tot_month;
 			document.getElementById("halftotal").value=tot_sls;
 			document.getElementById("totaldays").value="30";
 			var no_day=document.getElementById("no_days1").value;
 			document.getElementById("halfdays").value=no_day;
 			
 			document.getElementById("totalamount").value=tot_month;
 			document.getElementById("halftotalamount").value=tot_sls;
 			document.getElementById("sls_sanc_amt").value=tot_sls;
 			if(processflow=='CR'){
 			document.getElementById("cmdUpdate").disabled=false;
			document.getElementById("CmdValidate").disabled=false;
 			}
 			else{
 				alert("Recorde Already Validated");
 				document.getElementById("cmdUpdate").disabled=true;
 				document.getElementById("CmdValidate").disabled=true;
 			}
 			
 		}
 		else if(response.getElementsByTagName("command")[0].firstChild.nodeValue=="Getpay")
 		{
 			var payband=response.getElementsByTagName("payband")[0].firstChild.nodeValue;
 			var gradepay=response.getElementsByTagName("gradepay")[0].firstChild.nodeValue;
 			document.getElementById("payband").value=payband;
 			document.getElementById("gradepay").value=gradepay;
 						
 		
 			
 		}
 		else if(response.getElementsByTagName("command")[0].firstChild.nodeValue=="getDetails")
 		{
 			var sanctionid=response.getElementsByTagName("sanctionid")[0].firstChild.nodeValue;
 			var paybandid=response.getElementsByTagName("paybandid")[0].firstChild.nodeValue;
 			var gradepaycode=response.getElementsByTagName("gradepaycode")[0].firstChild.nodeValue;
 			var slsadate=response.getElementsByTagName("slsadate")[0].firstChild.nodeValue;
 			var processflow=response.getElementsByTagName("processflow")[0].firstChild.nodeValue;
 			var offname=response.getElementsByTagName("offname")[0].firstChild.nodeValue;
 			var offdesig=response.getElementsByTagName("offdesig")[0].firstChild.nodeValue;
 			var sanprocno=response.getElementsByTagName("sanprocno")[0].firstChild.nodeValue;
 			var sanprocdate=response.getElementsByTagName("sanprocdate")[0].firstChild.nodeValue;
 			var sancdays=response.getElementsByTagName("sancdays")[0].firstChild.nodeValue;
 			var remark=response.getElementsByTagName("remark")[0].firstChild.nodeValue;
 			
 			var recordlen=response.getElementsByTagName("record").length;
 			for(k=0;k<recordlen;k++)
 			{
 				var payid=response.getElementsByTagName("payid")[k].firstChild.nodeValue;
 				var payvalue=response.getElementsByTagName("monthvalue")[k].firstChild.nodeValue;
 				var slsvalue=response.getElementsByTagName("slsvalue")[k].firstChild.nodeValue;
 				if(payid=="E01")
 				{
 					document.getElementById("monthbasic").value=payvalue;
 					document.getElementById("halfbasic").value=slsvalue;
 				}
 				else if(payid=="E05")
 				{
 					document.getElementById("monthda").value=payvalue;
 					document.getElementById("halfda").value=slsvalue;
 				}
 				else if(payid=="E06")
 				{
 					document.getElementById("monthhra").value=payvalue;
 					document.getElementById("halfhra").value=slsvalue;
 				}
 				else if(payid=="E07")
 				{
 					document.getElementById("monthcca").value=payvalue;
 					document.getElementById("halfcca").value=slsvalue;
 					
 				}

 			}
 			//alert(slsadate);
 			document.getElementById("slscod").value="";
 			document.getElementById("slscod").value=slsadate;
 			document.getElementById("presid_officer").value=offname;
 			document.getElementById("presid_desig").value=offdesig;
 			document.getElementById("sancprocno").value=sanprocno;
 			document.getElementById("slsprocdate").value=sanprocdate;
 			document.getElementById("no_days1").value=sancdays;
 			document.getElementById("remark").value=remark;
 			document.getElementById("bandcode").value=paybandid;
 			document.getElementById("gradecode").value=gradepaycode;
 			
 			
 			
 
 		}
 		
 		
 		else if(response.getElementsByTagName("command")[0].firstChild.nodeValue=="GetBasic")
 		{
 			var payband=response.getElementsByTagName("payband")[0].firstChild.nodeValue;
 			var gradepay=response.getElementsByTagName("gradepay")[0].firstChild.nodeValue;
 			var basic=response.getElementsByTagName("basic")[0].firstChild.nodeValue;
 			var hra=response.getElementsByTagName("hra")[0].firstChild.nodeValue;
 			var da=response.getElementsByTagName("da")[0].firstChild.nodeValue;
 			var cca=response.getElementsByTagName("cca")[0].firstChild.nodeValue;
 			var totalamt=response.getElementsByTagName("totalamt")[0].firstChild.nodeValue;
 			var perday=response.getElementsByTagName("perday")[0].firstChild.nodeValue;
 			var slstot=response.getElementsByTagName("slstot")[0].firstChild.nodeValue;
 			var cca=response.getElementsByTagName("cca")[0].firstChild.nodeValue;
 			
 			
 			var halfbasic=response.getElementsByTagName("halfbasic")[0].firstChild.nodeValue;
 			var halfda=response.getElementsByTagName("halfda")[0].firstChild.nodeValue;
 			var halfhra=response.getElementsByTagName("halfhra")[0].firstChild.nodeValue;
 			var halfcca=response.getElementsByTagName("halfcca")[0].firstChild.nodeValue;
 			var halftotal=response.getElementsByTagName("halftotal")[0].firstChild.nodeValue;
 			var halfperday=response.getElementsByTagName("halfperday")[0].firstChild.nodeValue;
 			var count_days=response.getElementsByTagName("count_days")[0].firstChild.nodeValue;
 			var total_days=response.getElementsByTagName("total_days")[0].firstChild.nodeValue;
 			var bandcode=response.getElementsByTagName("bandcode")[0].firstChild.nodeValue;
 			var gradecode=response.getElementsByTagName("gradecode")[0].firstChild.nodeValue;
 			
 			
 			document.getElementById("payband").value=payband;
 			document.getElementById("gradepay").value=gradepay;
 			document.getElementById("monthbasic").value=basic;
 			document.getElementById("monthda").value=da;
 			document.getElementById("monthhra").value=hra;
 			document.getElementById("monthcca").value=cca;
 			document.getElementById("permonthtotal").value=totalamt;
 			//document.getElementById("perdaytotal").value=perday;
 			
 			document.getElementById("halfbasic").value=halfbasic;
 			document.getElementById("halfda").value=halfda;
 			document.getElementById("halfhra").value=halfhra;
 			document.getElementById("halfcca").value=halfcca;
 			document.getElementById("halftotal").value=halftotal;
 			//document.getElementById("halfperday").value=halfperday;
 			document.getElementById("totaldays").value=total_days;
 			document.getElementById("totalamount").value=totalamt;
 			document.getElementById("halfdays").value=count_days;
 			document.getElementById("halftotalamount").value=halftotal;
 			document.getElementById("sls_sanc_amt").value=halftotal;
 			document.getElementById("bandcode").value=bandcode;
 			document.getElementById("gradecode").value=gradecode;
 		
 			
 		}
 		
 		else if(response.getElementsByTagName("command")[0].firstChild.nodeValue=="Notadded")
 		{
 			
 			alert("Data already added for the particular Employee ID");			
 			clearAll();
 			
 		}
 		
 		else if(response.getElementsByTagName("command")[0].firstChild.nodeValue=="Update")
 		{
 			alert("Record Updated Successfully");
 			clearAll();
 			callServer('Get','null');
 		}
 		else if(response.getElementsByTagName("command")[0].firstChild.nodeValue=="Validate")
 		{
 			alert("Record Validated Successfully");
 			clearAll();
 			callServer('Get','null');
 		}
 		else if(response.getElementsByTagName("command")[0].firstChild.nodeValue=="existing")
 		{
 			alert("Employee ID Already Exist");
 			clearAll();	
 			document.surrender_cut_off.txtEmployeeid.focus();		
 		}
 		else if(response.getElementsByTagName("command")[0].firstChild.nodeValue=="Delete")
 		{
 	 		
 	 		alert("Record Deleted Successfully");
 	 		clearAll();
 	 		callServer('Get','null');
 	     }
 		else if(response.getElementsByTagName("command")[0].firstChild.nodeValue=="GetDate")
 		{
 			var surrenderdate=response.getElementsByTagName("surrenderdate")[0].firstChild.nodeValue;
	 		document.getElementById("slscod").value=surrenderdate;
 			
 			getDetails();
 			
 			
 		}
 		
	}
 	 	
 else
 	 	{
	 clearAll();
 	 		//alert("Process failure");
 	 	}
}

 function viewResponse(req)
 {
	 if(req.readyState==4)
     { 
     	
         if(req.status==200)
         {  
        	 response=req.responseXML.getElementsByTagName("response")[0];
           		changepagesize();
				changepage();
             
             statusflag=true;
           
         }
     }
 }
 function viewDetails(id)
 {
	
	 var jid=document.getElementById("id"+id).value;
	
	
	 url="../../../../Surrender_cutoff_details?command=edit&"+jid;
     var req=getTransport();
      req.open("POST",url,true);        
      req.onreadystatechange=function()
      {
         editview(req);
      }   
      req.send(null);
 }
 function editview(req)
 {
	 if(req.readyState==4)
     { 
     	
         if(req.status==200)
         {  
        	var baseResponse=req.responseXML.getElementsByTagName("response")[0];
      	   editResponse(baseResponse);
         }
     } 
 }
 function editResponse(response)
 {
	 var res=response.getElementsByTagName("flag")[0].firstChild.nodeValue;
	 	if(res=="success")
	 	{      
	 		var txtEmployeeid=response.getElementsByTagName("EMPLOYEE_ID")[0].firstChild.nodeValue;
	 		var cod=response.getElementsByTagName("surrenderdate")[0].firstChild.nodeValue;
	 		var REMARKS=response.getElementsByTagName("REMARKS")[0].firstChild.nodeValue;
	 			
	 		var ProcessFlow=response.getElementsByTagName("PROCESS_FLOW_ID")[0].firstChild.nodeValue;
	 		
	 		
	 		
	 		document.surrender_cut_off.txtEmployeeid.value=txtEmployeeid;
	 		met();
	 		document.surrender_cut_off.surrender_cod.value=cod;
	 		document.surrender_cut_off.remark.value=REMARKS;
	 		
	 	    document.getElementById("offimg").style.display="none";
	 		
	 	
	 		
	 	   document.surrender_cut_off.txtEmployeeid.disabled=true;
	 	   document.surrender_cut_off.CmdAdd.disabled=true;
	 	   document.surrender_cut_off.CmdUpdate.disabled=false;
	 	   document.surrender_cut_off.CmdDelete.disabled=false;
	 	   if(ProcessFlow=='FR')
	 	   {
	 		   document.surrender_cut_off.CmdValidate.disabled=true;
	 		   document.surrender_cut_off.CmdUpdate.disabled=true;
		 	   document.surrender_cut_off.CmdDelete.disabled=true;
		 	   
		 	   document.surrender_cut_off.txtEmployeeid.disabled=false;
	 	   }
	 	   else
	 	   {
	 		 document.surrender_cut_off.CmdValidate.disabled=false;
	 		 document.surrender_cut_off.CmdUpdate.disabled=false;   
	 		 document.surrender_cut_off.CmdDelete.disabled=false;   
	 		 
	 	   }
	 	}
	 	else
	 	{
	 		//alert("Process Failure");
	 	}
	 		
 }

 
 function calins(e,t)
 {
     var unicode=e.charCode? e.charCode : e.keyCode;
         //alert(unicode);
         //if(unicode !=8)
         
         if (unicode!=8 && unicode !=9 && unicode!=37 && unicode !=39 && unicode !=46  && unicode !=35 && unicode !=36 )
         {
             if(t.value.length==2 || t.value.length==5)
                 t.value=t.value + '/';
              if (unicode<48||unicode>57 ) 
                 return false ;
         }
        

 }

function nullcheck(){
	if(document.getElementById("txtEmployeeid").value=="" || document.getElementById("txtEmployeeid").length==0){
		alert("Enter Employee id");
		document.getElementById("txtEmployeeid").focus();
		return false;
	}
	else if(document.getElementById("slscod").value=="" || document.getElementById("slscod").length==0){
		alert("Enter Last EL Surrender availed Date");
		document.getElementById("slscod").focus();
		return false;
	}
	else if(document.getElementById("cod").value=="" || document.getElementById("cod").length==0){
		alert("Enter SLS Sanction ID");		
		return false;
	}
	else if(document.getElementById("presid_officer").value=="" || document.getElementById("presid_officer").length==0){
		alert("Enter Presiding Officer Name");
		document.getElementById("presid_officer").focus();
		return false;
	}
	else if(document.getElementById("presid_desig").value=="" || document.getElementById("presid_desig").length==0){
		alert("Enter Presiding Officer Designation");
		document.getElementById("presid_desig").focus();
		return false;
	}
	else if(document.getElementById("applieddate").value=="" || document.getElementById("applieddate").length==0){
		alert("Enter Application Date");
		document.getElementById("applieddate").focus();
		return false;
	}
	else if(document.getElementById("sancprocno").value=="" || document.getElementById("sancprocno").length==0){
		alert("Enter SLS Sanction Proceeding No.");
		document.getElementById("sancprocno").focus();
		return false;
	}
	else if(document.getElementById("slsprocdate").value=="" || document.getElementById("slsprocdate").length==0){
		alert("Enter SLS Sanction Proceeding Date");
		document.getElementById("slsprocdate").focus();
		return false;
	}
	else if(document.getElementById("no_days1").value=="" || document.getElementById("no_days1").length==0){
		alert("Enter No of Days of Encashment");
		document.getElementById("no_days1").focus();
		return false;
	}
	else if(document.getElementById("remark").value=="" || document.getElementById("remark").length==0){
		alert("Enter Remarks");
		document.getElementById("remark").focus();
		return false;
	}

	else if(document.getElementById("payband").value=="" || document.getElementById("payband").length==0){
		alert("Enter Pay Band");
		document.getElementById("payband").focus();
		return false;
	}
	else if(document.getElementById("gradepay").value=="" || document.getElementById("gradepay").length==0){
		alert("Enter Grade Pay");
		document.getElementById("gradepay").focus();
		return false;
	}
	else if(document.getElementById("monthbasic").value=="" || document.getElementById("monthbasic").length==0){
		alert("Enter Fulo Pay Basic");
		document.getElementById("monthbasic").focus();
		return false;
	}
	else if(document.getElementById("monthda").value=="" || document.getElementById("monthda").length==0){
		alert("Enter Full Pay DA");
		document.getElementById("monthda").focus();
		return false;
	}
	else if(document.getElementById("monthhra").value=="" || document.getElementById("monthhra").length==0){
		alert("Enter Full Pay HRA");
		document.getElementById("monthhra").focus();
		return false;
	}
	else if(document.getElementById("monthcca").value=="" || document.getElementById("monthcca").length==0){
		alert("Enter Full Pay CCA");
		document.getElementById("monthcca").focus();
		return false;
	}
	else if(document.getElementById("permonthtotal").value=="" || document.getElementById("permonthtotal").length==0){
		alert("Enter Full Pay Per Month Total");
		document.getElementById("permonthtotal").focus();
		return false;
	}
	else if(document.getElementById("totaldays").value=="" || document.getElementById("totaldays").length==0){
		alert("Enter Full Pay No of Days");
		document.getElementById("totaldays").focus();
		return false;
	}
	else if(document.getElementById("totalamount").value=="" || document.getElementById("totalamount").length==0){
		alert("Enter Full Pay Total Amount");
		document.getElementById("totalamount").focus();
		return false;
	}
	else if(document.getElementById("halfbasic").value=="" || document.getElementById("halfbasic").length==0){
		alert("Enter SLS Pay Basic");
		document.getElementById("halfbasic").focus();
		return false;
	}
	else if(document.getElementById("halfda").value=="" || document.getElementById("halfda").length==0){
		alert("Enter SLS Pay DA");
		document.getElementById("halfda").focus();
		return false;
	}
	else if(document.getElementById("halfhra").value=="" || document.getElementById("halfhra").length==0){
		alert("Enter SLS Pay HRA");
		document.getElementById("halfhra").focus();
		return false;
	}
	else if(document.getElementById("halfcca").value=="" || document.getElementById("halfcca").length==0){
		alert("Enter SLS Pay CCA");
		document.getElementById("halfcca").focus();
		return false;
	}
	else if(document.getElementById("halftotal").value=="" || document.getElementById("halftotal").length==0){
		alert("Enter SLS Pay Per Month Total");
		document.getElementById("halftotal").focus();
		return false;
	}
	else if(document.getElementById("halfdays").value=="" || document.getElementById("halfdays").length==0){
		alert("Enter SLS Pay No of Days");
		document.getElementById("halfdays").focus();
		return false;
	}
	else if(document.getElementById("halftotalamount").value=="" || document.getElementById("halftotalamount").length==0){
		alert("Enter SLS Pay Total Amount");
		document.getElementById("halftotalamount").focus();
		return false;
	}
	else 
		return true;
}
function nullcheck2(){
	if(document.getElementById("txtEmployeeid").value=="" || document.getElementById("txtEmployeeid").length==0){
		alert("Enter Employee id");
		document.getElementById("txtEmployeeid").focus();
		return false;
	}
	else if(document.getElementById("slscod").value=="" || document.getElementById("slscod").length==0){
		alert("Enter Last EL Surrender availed Date");
		document.getElementById("slscod").focus();
		return false;
	}
	else if(document.getElementById("cod").value=="" || document.getElementById("cod").length==0){
		alert("Enter SLS Sanction ID");		
		return false;
	}
	else if(document.getElementById("presid_officer").value=="" || document.getElementById("presid_officer").length==0){
		alert("Enter Presiding Officer Name");
		document.getElementById("presid_officer").focus();
		return false;
	}
	else if(document.getElementById("presid_desig").value=="" || document.getElementById("presid_desig").length==0){
		alert("Enter Presiding Officer Designation");
		document.getElementById("presid_desig").focus();
		return false;
	}
	else if(document.getElementById("applieddate").value=="" || document.getElementById("applieddate").length==0){
		alert("Enter Application Date");
		document.getElementById("applieddate").focus();
		return false;
	}
	else if(document.getElementById("sancprocno").value=="" || document.getElementById("sancprocno").length==0){
		alert("Enter SLS Sanction Proceeding No.");
		document.getElementById("sancprocno").focus();
		return false;
	}
	else if(document.getElementById("slsprocdate").value=="" || document.getElementById("slsprocdate").length==0){
		alert("Enter SLS Sanction Proceeding Date");
		document.getElementById("slsprocdate").focus();
		return false;
	}
	else 
		return true;
}



function GetBasicPayDetails()
{
	var val=nullcheck2();
	
	if(val==true){
	var emp_id=document.getElementById("txtEmployeeid").value;
	var count_days=document.getElementById("no_days1").value;

	var applieddate=document.getElementById("applieddate").value;
	var syear=applieddate.substring(6,11);
	var testmonth=applieddate.substring(3,5);
	if(testmonth=='08')
		testmonth='8';
	else if(testmonth=='09')
		testmonth='9';

	var smonth=parseInt(testmonth);
  
	var total_days=32 - new Date(syear, smonth-1, 32).getDate();
	var slscod =document.getElementById("slscod").value;
	var slsdate=slscod.substring(0,6);
	var d = new Date();
	var year=d.getFullYear();
	  slsdate =slsdate+year;

	 url="../../../../Surrender_details_updation_GetBasic.html?getpayobj.emp_id="+emp_id+"&getpayobj.count_days="+count_days+"&getpayobj.syear="+syear+"&getpayobj.smonth="+smonth+"&getpayobj.total_days="+total_days+"&getpayobj.slscod="+slsdate;
	// alert(url);
		 var req=getTransport();
	  req.open("GET",url,true);        
	  req.onreadystatechange=function()
	       {
	          processResponse(req);
	        }   
	   req.send(null);

	}
}

function Add(cmd)
{
	
	
	if(nullcheck())
	{
	var office_id=document.getElementById("txtOffId").value;
	var txtEmployeeid=document.getElementById("txtEmployeeid").value;
	var slsdate =document.getElementById("applieddate").value;
	var acct_unitid=document.getElementById("cmbAcc_UnitCode").value;
	var presid_name=document.getElementById("presid_officer").value;
	var presid_desig=document.getElementById("presid_desig").value;
	var sancprocno=document.getElementById("sancprocno").value;
	var slsprocdate=document.getElementById("slsprocdate").value;
	var sandays=document.getElementById("no_days1").value;
	var remarks=document.getElementById("remark").value;
	
	var syear=slsdate.substring(6,11);
	var smonth=parseInt(slsdate.substring(3,5));
	
	var payband=document.getElementById("bandcode").value;
	var gradepay=document.getElementById("gradecode").value;
	var monthbasic=document.getElementById("monthbasic").value;
	var monthda=document.getElementById("monthda").value;
	var monthhra=document.getElementById("monthhra").value;
	var monthcca=document.getElementById("monthcca").value;
	var halfbasic=document.getElementById("halfbasic").value;
	var halfda=document.getElementById("halfda").value;
	var halfhra=document.getElementById("halfhra").value;
	var halfcca=document.getElementById("halfcca").value;
	var slsid=document.getElementById("cod").value;
	
	
//	var url="../../../../Surrender_details_updation_Add.html?pay_san_dao.empid="+txtEmployeeid+"&pay_san_dao.slsyear="+syear+"&pay_san_dao.slsdate="+slsdate+"&pay_san_dao.paybandid="+payband+"&pay_san_dao.gradepaycode="+gradepay;
//	  
//	    url=url+"&sur_san_dao.empid="+txtEmployeeid+"&sur_san_dao.slsyear="+syear+"&sur_san_dao.applieddate="+slsdate+"&sur_san_dao.sanprocno="+sancprocno+"&sur_san_dao.sanprocdate="+slsprocdate+"&sur_san_dao.noofdaysencashed="+sandays;
//	    url=url+"&sur_san_dao.officername="+presid_name+	"&sur_san_dao.officerdesig="+presid_desig+"&sur_san_dao.officeid="+office_id+"&sur_san_dao.remarks="+remarks+"&sur_san_dao.acct_unitid="+acct_unitid;
//	
//	    url=url+"&san_trn_dao.empid="+txtEmployeeid+"&san_trn_dao.slsyear="+syear;
//	    url=url+"&element_dao.monthbasic="+monthbasic+"&element_dao.monthda="+monthda+"&element_dao.monthhra="+monthhra+"&element_dao.monthcca="+monthcca;
//	    url=url+"&element_dao.halfbasic="+halfbasic+"&element_dao.halfda="+halfda+"&element_dao.halfhra="+halfhra+"&element_dao.halfcca="+halfcca;
//	    
	    
	    var url="../../../../Surrender_details_updation_serv?command="+cmd+"&emp_id="+txtEmployeeid+"&slsyear="+syear+"&slsdate="+slsdate+"&paybandid="+payband+"&gradepaycode="+gradepay;
		  
	    url=url+"&applieddate="+slsdate+"&sanprocno="+sancprocno+"&sanprocdate="+slsprocdate+"&noofdaysencashed="+sandays;
	    url=url+"&officername="+presid_name+	"&officerdesig="+presid_desig+"&officeid="+office_id+"&remarks="+remarks+"&acct_unitid="+acct_unitid;
	
//	    url=url+"&san_trn_dao.empid="+txtEmployeeid+"&san_trn_dao.slsyear="+syear;
	    url=url+"&monthbasic="+monthbasic+"&monthda="+monthda+"&monthhra="+monthhra+"&monthcca="+monthcca;
	    url=url+"&halfbasic="+halfbasic+"&halfda="+halfda+"&halfhra="+halfhra+"&halfcca="+halfcca+"&slsid="+slsid;
	    
//	  alert(url);
	 var req=getTransport();
	 req.open("POST",url,true);        
	 req.onreadystatechange=function()
	       {
	          processResponse(req);
	        }   
	  req.send(null);
	}
	
	
}


function getDetails()
{
	
	var emp_id=document.getElementById("txtEmployeeid").value;
	var syear=document.getElementById("slscod").value;
	
	syear=syear.substring(6,10);
	var currentTime = new Date();
	var year = currentTime.getFullYear();


	url="../../../../Surrender_details_validation_GetDetails.html?&getobj.empid="+emp_id+"&getobj.slsyear="+year;
	//alert(url);
	var req=getTransport();
	req.open("GET",url,true);        
	req.onreadystatechange=function()
	       {
	          processResponse(req);
	        }   ;
	req.send(null);

	
}













     
	  
	  