var __pagination=10,_Service_Period_Beg_Year=1966;
  var items1;
    var items2;
    var items3;
    var items4;
    var items5;
    var items6;
     var items7;
    var items8;
    var items9;
    var items10;
    var items11;
    var items12;
    var totalblock=0;
    
     var checkbox=new Array();
    var empid=new Array();
    var empname=new Array();
    var desig=new Array();
    
    var effect_from=new Array();
   
    var flag, command, response = "";
    var winemp = null;
    var winemp1 = null;
    var xmlHttp1 = null, xmlHttpobj = null, xmlHttpreq = null, xmlHttp = null;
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




function loadTable(emp,empnames,desg)
{
	var oldno=document.getElementById('oldno').value;
	var newno=document.getElementById('newno').value;
	// if(newno==0)oldno+__pagination;
	var i=0,j=0,k=0;
    for(j=oldno;(j<checkbox.length && k<newno);j++)
    {k++;
       try{var fd=("effect_from"+j).toString();
   		var onj=document.getElementById(fd);
   	effect_from[j]=onj.value;
       }catch(e){
    	   
       }
    }
                          i=0;
                          var tbody=document.getElementById("tb");
                          try{tbody.innerHTML="";}
                          catch(e) {tbody.innerText="";}
                          s=0;
                          items1=new Array();
                           items2=new Array();
                           items3=new Array();
                          items4=new Array();
                          items5=new Array();
                          items7=new Array();
                          items8=new Array();
                          items9=new Array();
                         items10=new Array();
                         items11=new Array();
                            for(i=0;i<emp.length;i++)
                            {
                                    var items=new Array();
                                    items1[i]=emp[i];
                                    items2[i]=empnames[i];
                                    items3[i]=desg[i];
                                    items5[i]=false;
                                    // For adding values to existing array
                                    checkbox.splice(checkbox.length,0,false);
                                    empid.splice(checkbox.length,0,emp[i]);
                                    empname.splice(checkbox.length,0,empnames[i]);
                                    desig.splice(checkbox.length,0,desg[i]);
                                    
                                   
                                    effect_from.splice(checkbox.length,0,'');
                                   
                            }                            
                            totalblock=0;
                            document.getElementById('newno').value=0;
                           
                            if(checkbox.length>0)
                            {
                                    totalblock=parseInt(checkbox.length/__pagination);
                                    if(checkbox.length%__pagination!=0)
                                    {
                                            totalblock=totalblock+1;
                                    }
                                    var cmbpage=document.getElementById("cmbpage");
                                  try{ cmbpage.innerHTML="";
                                  }catch(e){
                                    cmbpage.innerText="";
                                  }
                                    for(i=1;i<=totalblock;i++)
                                    {
                                            var option=document.createElement("OPTION");
                                            option.text=i;
                                            option.value=i;
                                            try
                                            {
                                                cmbpage.add(option);
                                            }catch(errorObject)
                                            {
                                            cmbpage.add(option,null);
                                            }
                                    }                                  
                                    loadPage(1);
                            }
}




function setTrue(t,index)
{
	
    if(t.checked==true)
    {
    	checkbox[index]=true;
    
    }
 
    else
    {
    	checkbox[index]=false;
   
    }
    
    
}

function seteffect_from(t,index)
{
	if((t.value).length>0){
		if(t.value=='undefined'){
			document.getElementById("effect_from"+index).value='';
		}
		else
		effect_from[index]=t.value;
		
	}
	
}


function DeleteEmp(){
	var i=0,kk=0,mm=0;
	for(var jjk=0;jjk<checkbox.length;jjk++){
		if(checkbox[jjk]==true)
			kk++;
	}
	if(kk>0){
		for(var j=0;j<kk;j++){
	for(var n=0;n<checkbox.length;n++){
		if(checkbox[n]==true)
		{
		checkbox.splice(n, 1);
		empid.splice(n,1);
		empname.splice(n,1);
        desig.splice(n,1);
       
        effect_from.splice(n,1);
        i=0;
		}
	}
    i=0;
    mm++;
  
    if(mm==kk){
    var tbody=document.getElementById("tb");
    
    try{tbody.innerHTML="";}
    catch(e) {tbody.innerText="";}
 
    s=0;
    items1=new Array();
    items2=new Array();
    items3=new Array();
    items4=new Array();
    items5=new Array();
      for(i=0;i<empid.length;i++)
      {
              var items=new Array();
              items1[i]=empid[i];
              items2[i]=empname[i];
              items3[i]=desig[i];
              items[4]=effect_from[i];
              items5[i]=false;
      }                            
	totalblock=0;
    if(checkbox.length>0)
    {
            totalblock=parseInt(checkbox.length/__pagination);
            if(checkbox.length%__pagination!=0)
            {
                    totalblock=totalblock+1;
            }
            var cmbpage=document.getElementById("cmbpage");
           try{ cmbpage.innerHTML="";
           }catch(e){
            cmbpage.innerText="";
           }
            for(i=1;i<=totalblock;i++)
            {
                    var option=document.createElement("OPTION");
                    option.text=i;
                    option.value=i;
                    try
                    {
                        cmbpage.add(option);
                    }catch(errorObject)
                    {
                    cmbpage.add(option,null);
                    }
            }                                  
            loadPage(1);
    }
	}
    }
}
	else{
	alert("Select Employee_Id  from the List)");	
	}
}
function btncancel()
{
 
 var tbody=document.getElementById("tb");
 try{tbody.innerHTML="";}
 catch(e) {tbody.innerText="";}
}

function changepage()
{

var page=document.OfficeSpecificReport.cmbpage.value;
loadPage(parseInt(page));
}

function changepagesize()
{
           __pagination=document.OfficeSpecificReport.cmbpagination.value;
            var v=document.getElementsByName("sel");
           
        if(v && checkbox)
        {
                            totalblock=0;
                            
                            if(checkbox.length>0)
                            {
                                    totalblock=parseInt(checkbox.length/__pagination);
                                    if(checkbox.length%__pagination!=0)
                                    {
                                            totalblock=totalblock+1;
                                    }
                                    var cmbpage=document.getElementById("cmbpage");
                                   try{ cmbpage.innerHTML="";
                                   }catch(e){
                                    cmbpage.innerText="";
                                   }
                                    for(i=1;i<=totalblock;i++)
                                    {
                                            var option=document.createElement("OPTION");
                                            option.text=i;
                                            option.value=i;
                                            try
                                            {
                                                cmbpage.add(option);
                                            }catch(errorObject)
                                            {
                                            cmbpage.add(option,null);
                                            }
                                    } 
                            }
                             loadPage(1);
        }
}
function sellectall()
{
        var v=document.getElementsByName("sel");
        if(v && checkbox)
        {
            if(document.OfficeSpecificReport.chkall.checked==true)
            {
                for(i=0;i<checkbox.length;i++)
                {
                	checkbox[i]=true;
                }
                for(i=0;i<v.length;i++)
                {
                        v[i].checked=true;
                }
            }
            else
            {
            
                for(i=0;i<checkbox.length;i++)
                {
                	checkbox[i]=false;
                }
                for(i=0;i<v.length;i++)
                {
                        v[i].checked=false;
                }
            }
        }
}


function inverseselect()
{
        var v=document.getElementsByName("sel");
        if(v && checkbox)
        {
                for(i=0;i<checkbox.length;i++)
                {
                        if(checkbox[i]==true)
                        {
                        	checkbox[i]=false;
                        }
                        else
                        {
                        	checkbox[i]=true;
                        }
                }
                for(i=0;i<v.length;i++)
                {
                        if(v[i].checked==true)
                        {
                            v[i].checked=false;
                        }
                        else
                        {
                            v[i].checked=true;
                        }
                        
                }
           
        }

}
function numbersonly1(e, t) {
	var unicode = e.charCode ? e.charCode : e.keyCode;
	if (unicode == 13) {
		try {
			t.blur();
		} catch (e) {
		}
		return true;
	}
	if (unicode != 8 && unicode != 9) {
		if (unicode < 48 || unicode > 57)
			return false;
	}
}
function noEnter(e)
{
  
   isIE=document.all? 1:0;
      
   keyEntry = !isIE? e.which:event.keyCode;
                 
   if(keyEntry=='38')
   {
     return false;
   }else return true;
}




function doParent(emp,empname,desg) {
	loadTable(emp,empname,desg);

}

function clearAll() {
	
	document.OfficeSpecificReport.pay_group_id.selectedIndex = 0;
	document.OfficeSpecificReport.pay_bill_subgroup_id.selectedIndex = 0;
	document.OfficeSpecificReport.effect_from.value = "";
	 var cmbpage = document.getElementById("cmbpage");

		try {
			cmbpage.innerHTML = "";
		} catch (e) {
			cmbpage.innerText = "";
		}
		 var tbody=document.getElementById("tb");
		 try{tbody.innerHTML="";}
		 catch(e) {tbody.innerText="";}
		 checkbox=null;
		 empid=null;
		 empname=null;
		 desig=null;
		 effect_from=null;
		
		 checkbox=new Array();
		 empid=new Array();
		 empname=new Array();
		 desig=new Array();
		 effect_from=new Array();
		
	

	
		 document.OfficeSpecificReport.CmdAdd.disabled = true;
	
}

function checkNull() {
	
	for(var i=0;i<checkbox.length;i++){
		
		
			if(checkbox.length==0)
				{
		alert("Select Employee Id ");
		return false;
	}
	}
//		alert(document.OfficeSpecificReport.effect_from.value);
		if(document.getElementById("effect_from").value=="")
		{
			alert("Please fill the effect_from Date field");
			return false;
		 }		

	

	
	return true;
}


function callServer(command, param) {
	
	var oldno=document.getElementById('oldno').value;
	var newno=document.getElementById('newno').value;
	
//	var i=0,j=0,k=0;
//    for(j=oldno;(j<checkbox.length && k<newno);j++)
//    {k++;
//    if(checkbox[j]==false){
//       try{var fd=("effect_from"+j).toString();
//   		var onj=document.getElementById(fd);
//   		effect_from[j]=onj.value;
//       }catch(e){
//    	   
//       }
//    }
//    }
	var surl='';
	
	var surl1="";
	var surl="";
	
	

	if (command == "Add") {
		
		
		var oldno=document.getElementById('oldno').value;
		var newno=document.getElementById('newno').value;
		var effect_from=document.getElementById('effect_from').value;
		
		
//		var i=0,j=0,k=0;
//	    for(j=oldno;(j<checkbox.length && k<newno);j++)
//	    {k++;
//	       try{var fd=("effect_from"+j).toString();// alert(fd);
//	   		var onj=document.getElementById(fd);
//	   	effect_from[j]=onj.value;
//	   
//	       }catch(e){
//	    	   
//	       }
//	    }
	    
	    
		var flag = checkNull();
		if (flag) {
var count=0;
		for(var i=0;i<checkbox.length;i++){
			
		
			if(checkbox[i]==true)
				{
				count++;
			surl=surl+'&empids='+empid[i];
		//	surl=surl+'&effect_from='+effect_from[i];
			}
			
			
		}

		
		if(count>0)
		{
		
			url = "../../../../Hrm_new_health_insurance_update?command=Add" +surl+"&effect_from="+effect_from;
		
			var req = getTransport();
			req.open("GET", url, true);
			req.onreadystatechange = function() {
				processResponse(req);
			};
			req.send(null);
		
	} 
		else
		{
			alert("Select the employees");
		}
		}
	}
	
	else if (command == "Get") {
		
		
		 var pay_group_id=document.OfficeSpecificReport.pay_group_id.value;
		 	var sub_group_id=document.OfficeSpecificReport.pay_bill_subgroup_id.value;
		 	var acc_off_id=document.OfficeSpecificReport.offid.value;
		 	var unit_code=document.OfficeSpecificReport.cmbAcc_UnitCode.value;
		      
		
		if(pay_group_id.length>0){
		
		
		url= "../../../../Hrm_new_health_insurance_update?command=get_details&pay_group_id="+pay_group_id+"&sub_group_id="+sub_group_id+"&acc_off_id="+acc_off_id+"&unit_code="+unit_code;
// alert(url);
		var req1 = getTransport();
		req1.onreadystatechange = function() {
			if (req1.readyState == 4) {
				if (req1.status == 200) {
					// alert(req1.responseText);
					response = req1.responseXML
							.getElementsByTagName("response")[0];
			
					var res = response.getElementsByTagName("status")[0].firstChild.nodeValue;
					if (res == "success") {
						
						var len = response.getElementsByTagName("Employee_Id").length;

								var Employee_Id;
								var Employee_Name;
								var Designation;
								checkbox=null;
								 empid=null;
								 empname=null;
								 desig=null;
								 effect_from=null;
								 checkbox=new Array();
								 empid=new Array();
								 empname=new Array();
								 desig=new Array();
								 nhis_opt=new Array();
								 effect_from=new Array();
								 var mm=0;
							for ( var i = 0; i < len; i++) {
								mm++;
								Employee_Id = response.getElementsByTagName("Employee_Id")[i].firstChild.nodeValue;
								Employee_Name = response.getElementsByTagName("Employee_Name")[i].firstChild.nodeValue;
								Designation = response.getElementsByTagName("Designation")[i].firstChild.nodeValue;
								NHIS_OPTION=response.getElementsByTagName("NHIS_OPTION")[i].firstChild.nodeValue;
//								alert("NHIS_OPTION is=====>"+NHIS_OPTION);
								checkbox[i]=false;
								
								
								empid[i]=Employee_Id;
								empname[i]=Employee_Name;
								desig[i]=Designation;
								nhis_opt[i]	=NHIS_OPTION;
						
									
								
								effect_from[i]="";
								if(mm==len){
								changepagesize();
								}
							}
						
							document.OfficeSpecificReport.CmdAdd.disabled = false;
					}
					else {
						alert("Details Not Found for the Specified Pay Group ID");
						
						
						return;
					}
				} 
			}

		};
		req1.open("GET", url, true);
		req1.send(null);
		}
	}

	else 	if (command == "Print") {
		
		
		

		
		var yer=document.OfficeSpecificReport.output.value;
		
			url = "../../../../Hrm_new_health_insurance_update?command=output="+yer;
			alert(url);
			var req = getTransport();
			req.open("POST", url, true);
			req.onreadystatechange = function() {
				processResponse(req);
			};
			req.send(null);
		
	} 

	
	
}
function Exit() {
	self.close();
}
function processResponse(req) {
	if (req.readyState == 4) {
		if (req.status == 200) {
			
			var baseResponse = req.responseXML.getElementsByTagName("response")[0];
			updateResponse(baseResponse);
		}
	}
}
var checkflag = false;
function updateResponse(response) {
	var res = response.getElementsByTagName("status")[0].firstChild.nodeValue;
	
	if (res == "success") {
		if (response.getElementsByTagName("command")[0].firstChild.nodeValue == "Add") {
			alert("Records Added Successfully");
			clearAll();
			return;
		}
		else if (res == "Notadded") {
			alert("Data already added");
			clearAll();
			return;
		} else if (response.getElementsByTagName("command")[0].firstChild.nodeValue == "Update") {
			alert("Records Updated Successfully");
			// clearAll();
		// callServer('Get', 'null');
		} else if (response.getElementsByTagName("command")[0].firstChild.nodeValue == "Validated") {
			alert("Records Validated Successfully");
			document.OfficeSpecificReport.CmdValidate.disabled = true;
			// clearAll();
			// callServer('Get', 'null');
		}
		else if (response.getElementsByTagName("command")[0].firstChild.nodeValue == "delete") {
			alert("Records Deleted Successfully");
			clearAll();
			var tlist = document.getElementById("tb");
			try {
				tlist.innerHTML = "";
			} catch (e) {
				tlist.innerText = "";
			}
		}
	} else {
		alert("Process failure");
	}
}

function validateDate(dtControl)
{
    var input = document.getElementById(dtControl);
    var validformat=/^\d{1,2}\/\d{1,2}\/\d{4}$/; // Basic check for format
													// validity
    var returnval=false;
    if (!validformat.test(input.value))
    alert('Invalid Date Format. Please correct.');
    else{ // Detailed check for valid date ranges
    var dayfield=input.value.split("/")[0];
    var monthfield=input.value.split("/")[1];
    var yearfield=input.value.split("/")[2];
  
    var dayobj = new Date(yearfield, monthfield-1, dayfield);
    if ((dayobj.getMonth()+1!=monthfield)||(dayobj.getDate()!=dayfield)||(dayobj.getFullYear()!=yearfield))
    { alert('Invalid Date');
    input.value='';
    }
    else
    {
        returnval=true;
    }
    }
    if (returnval==false) return false;
    return returnval;
} 

function getPay_sub(){
	
	var pay_group_id=document.OfficeSpecificReport.pay_group_id.value;
	var txtOffId=document.OfficeSpecificReport.offid.value;
	document.getElementById('pay_bill_subgroup_id').length = 1;
	var  url="../../../../pay_bill_details?command=Get&paygroup="+pay_group_id+"&txtOffId="+txtOffId;
	// alert(url);
	     var req=getTransport();
	     req.open("GET",url,true);   
	     req.onreadystatechange=function()
	     {
	   	  if(req.readyState==4)
	   	     { 
	   	         if(req.status==200)
	   	         {
	        var response=req.responseXML.getElementsByTagName("response")[0];
	        var res=response.getElementsByTagName("status")[0].firstChild.nodeValue;
	     	if(res=="sucess")
	     	{
	     		
	     		    var len = response.getElementsByTagName("Pay_Bill_Subgroups").length;
	     			for ( var i =0; i <len; i++) {
	     				var INSTN_ID = response.getElementsByTagName("Pay_Bill_Subgroup_Id")[i].firstChild.nodeValue;
	     				var INSTN_NAME = response.getElementsByTagName("Pay_Bill_Sub_Group_Desc")[i].firstChild.nodeValue;
			    		 var opt = document.createElement("option");
		    			 opt.setAttribute('value',INSTN_ID);
		    			 opt.innerHTML =INSTN_NAME;
		    			 document.forms["OfficeSpecificReport"].elements["pay_bill_subgroup_id"].appendChild(opt);
			    	  }
	   	         }
	   	     }
	   	     }
	     };   
	     req.send(null);
	    
}

// =====================================================
function loadPage(page)
{
	var oldno=document.getElementById('oldno').value;
	var newno=document.getElementById('newno').value;
	
	var i=0,j=0,k=0;
    for(j=oldno;(j<checkbox.length && k<newno);j++)
    {k++;
       try{var fd=("effect_from"+j).toString();// alert(fd);
   		var onj=document.getElementById(fd);
   	effect_from[j]=onj.value;
   
       }catch(e){
    	   
       }
    }
            var c=0;
            var p=__pagination*(page-1);
            document.getElementById('oldno').value=p;
            var tbody=document.getElementById("tb");
            try{tbody.innerHTML="";}
            catch(e) {tbody.innerText="";}
            document.OfficeSpecificReport.cmbpage.selectedIndex=page-1;
            for(i=p;i<checkbox.length && c<__pagination;i++)
            {
                        c++;
                        var tbody=document.getElementById("tb");
                        
                        var mycurrent_row=document.createElement("TR");
                        var descell=document.createElement("TD");
                        descell.setAttribute('align','center');
             
                        var sc="";
                         if(checkbox[i]==true)
                         {
                                 if (window.navigator.appName.toLowerCase().indexOf("netscape") == -1)
                                 {
                                    sc=document.createElement("<INPUT type='checkbox' name='sel' id='sel" +i+"' checked  onclick='setTrue(this,"+i+")'>");
                                 }
                                 else
                                 {
                                 sc=document.createElement("input");
                                 sc.type="checkbox";
                                 sc.name="sel";
                                 sc.id='sel' +i;
                                 sc.checked=true;
                                 sc.setAttribute('onclick','setTrue(this,'+i+')');
                                  
                                 }
                        }
                        else
                        {
                                if (window.navigator.appName.toLowerCase().indexOf("netscape") == -1)
                                 {
                                  sc=document.createElement("<INPUT type='checkbox' name='sel' id='sel" +i+"' onclick='setTrue(this,"+i+")' >");
                                 }
                                 else
                                 {
                                 sc=document.createElement("input");
                                 sc.type="checkbox";
                                 sc.name="sel";
                                 sc.id='sel' +i;
                                 sc.checked=false;
                                 sc.setAttribute('onclick','setTrue(this,'+i+')');
                                
                         }
                        
                        }
                         descell.appendChild(sc);
                         mycurrent_row.appendChild(descell);


                            cell2=document.createElement("TD");
                            cell2.setAttribute('align','left');
                            cell2.setAttribute('id',"empid"+empid[i]);
                            if(empid[i]!="null")
                            {
                                var currentText=document.createTextNode(empid[i]);
                            }
                            else
                            {
                                var currentText=document.createTextNode('');
                            }
                            cell2.appendChild(currentText);
                            mycurrent_row.appendChild(cell2);
                             cell2=document.createElement("TD");
                            cell2.setAttribute('align','left');
                            cell2.setAttribute('id',"empname"+empid[i]);
                            if(empname[i]!="null")
                            {
                                var currentText=document.createTextNode(empname[i]);
                            }
                            else
                            {
                                var currentText=document.createTextNode('');
                            }
                            cell2.appendChild(currentText);
                            mycurrent_row.appendChild(cell2);
                            cell2=document.createElement("TD");
                            cell2.setAttribute('align','left');
                            cell2.setAttribute('id',"design"+empid[i]);
                            if(desig[i]!="null")
                            {
                                var currentText=document.createTextNode(desig[i]);
                            }
                            else
                            {
                                var currentText=document.createTextNode('');
                            }
                            cell2.appendChild(currentText);
                            mycurrent_row.appendChild(cell2);
                            
                            
                            
                            
                            cell2=document.createElement("TD");
                            cell2.setAttribute('align','left');
                            cell2.setAttribute('id',"Remarks"+empid[i]);
                            if(nhis_opt[i]=='N')
                            {
                                var currentText=document.createTextNode('NHIS Will not be Deducted');
                            }
                            else
                            {
                                var currentText=document.createTextNode('');
                            }
                            cell2.appendChild(currentText);
                            mycurrent_row.appendChild(cell2);
                            
                            
                            
                            
                            
                            
                            descell=document.createElement("TD");
                            descell.setAttribute('align','left');
                           
//                            var image='';
//                            if(effect_from[i]!="null")
//                            {
//                            	if (window.navigator.appName.toLowerCase().indexOf("netscape") == -1)
//                                {
//                                   var sc=document.createElement("<INPUT type='text' name='effect_from" +i+"' value='"+effect_from[i]+"' id='effect_from" +i+"' maxlength='10'" +
//                                   		" size='10' onkeypress='return calins(event,this) onblur='validate(this);seteffect_from(this,"+i+")' >");
//                                   image=document.createElement("<img id='"+i+"' src='../../../../images/calendr3.gif'  onclick='setShempfn' alt='Show Calendar'>");
//                                   image.onclick = setShempfn;
//                                   descell.appendChild(sc);
//                                   descell.appendChild(image);
//                                }
//                                else
//                                {
//                                var sc=document.createElement("input");
//                                sc.type="text";
//                                sc.name='effect_from' +i;
//                                sc.id='effect_from' +i;
//                                sc.value=effect_from[i];
//                                sc.setAttribute('onblur','validate(this);seteffect_from(this,'+i+')');
//                                sc.size="10";
//                    			sc.setAttribute('onkeypress','return calins(event,this)');
//                    			sc.maxLength=10;
//                    			image = document.createElement("img");
//                    			image.src = "../../../../images/calendr3.gif";
//                    			image.id=i;
//                    			image.onclick = setShempfn;
//                    			descell.appendChild(sc);
//                                descell.appendChild(image);
//                            }
//                            }
//                            else
//                            {
//                            	if (window.navigator.appName.toLowerCase().indexOf("netscape") == -1)
//                                {
//                                   var sc=document.createElement("<INPUT type='text' name='effect_from" +i+"' id='effect_from" +i+"' value='"+effect_from[i]+"' maxlength='10'" +
//                                   		" size='10'  onkeypress='return calins(event,this)' onblur='validate(this);seteffect_from(this,"+i+")' >");
//                                   image=document.createElement("<img id='"+i+"' src='../../../../images/calendr3.gif'  onclick='setShempfn' alt='Show Calendar'>");
//                                   image.onclick = setShempfn;
//                                   descell.appendChild(sc);
//                                   descell.appendChild(image);
//                                }
//                                else
//                                {
//                                var sc=document.createElement("input");
//                                sc.type="text";
//                                sc.name='effect_from' +i;
//                                sc.id='effect_from' +i;
//                                sc.setAttribute('onblur','validate(this);seteffect_from(this,'+i+')');
//                                sc.size="10";
//                                
//                    			sc.setAttribute('onkeypress','return calins(event,this)');
//                    			sc.maxLength=10;
//                    			image = document.createElement("img");
//                    			image.src = "../../../../images/calendr3.gif";
//                    			image.id=i;
//                    			image.onclick = setShempfn;
//                    			descell.appendChild(sc);
//                                descell.appendChild(image);
//                    			}
//                            }
//                            
//                            mycurrent_row.appendChild(descell);
//                            
//                            
//                            descell=document.createElement("TD");
//                            descell.setAttribute('align','left');
//                           
                            
                      
                            
                        tbody.appendChild(mycurrent_row);
                        document.getElementById('newno').value=i+1;
//                        alert("Hello");
//                        alert(nhis_opt[i]);
                       if(nhis_opt[i]=='N')
                    	   {
                    	   document.getElementById("sel"+i).checked=true;
                    	   document.getElementById("sel"+i).disabled=true;
                    	   document.getElementById("empid"+empid[i]).style.color="#008000";
                    	   document.getElementById("empname"+empid[i]).style.color="#008000";
                    	   document.getElementById("design"+empid[i]).style.color="#008000";
                    	   document.getElementById("Remarks"+empid[i]).style.color="#008000";
                    	   
                    	   }
                            
            }
           var cell=document.getElementById("divcmbpage");
                cell.style.display="block";
           var cell=document.getElementById("divpage");
                cell.style.display="block";
                cell.innerText= ' / ' +totalblock;
            if(page<totalblock)
            {
                var cell=document.getElementById("divnext");
                cell.style.display="block";
                try{cell.innerHTML="";}
                  catch(e) {cell.innerText="";}
                 var anc=document.createElement("A");
                var url="javascript:loadPage("+(page+1)+")";
                anc.href=url;
               
                var txtedit=document.createTextNode("<<Next>>");
                anc.appendChild(txtedit);
                cell.appendChild(anc);
            }
            else
            {
                var cell=document.getElementById("divnext");
                cell.style.display="block";
                try{cell.innerHTML="";}
                  catch(e) {cell.innerText="";}
            }
             if(page>1)
            {
                var cell=document.getElementById("divpre");
                cell.style.display="block";
               
                try{cell.innerHTML="";}
                  catch(e) {cell.innerText="";}
                 var anc=document.createElement("A");
                var url="javascript:loadPage("+(page-1)+")";
                anc.href=url;
                var txtedit=document.createTextNode("<<Previous>>");
                anc.appendChild(txtedit);
                cell.appendChild(anc);
            }
            else
            {
                var cell=document.getElementById("divpre");
                cell.style.display="block";
                try{cell.innerHTML="";}
                  catch(e) {cell.innerText="";}
            }
}
var setShempfn=function(){
	try{var tmp_id=this.id;
	
	var onj=document.getElementById("effect_from"+tmp_id);
	var dates=showCalendarControl(onj);
	if(dates.length==10)
	{
		onj.value=dates;
	effect_from[tmp_id]=dates;
	}
	}catch(e){}
	return true;
};

