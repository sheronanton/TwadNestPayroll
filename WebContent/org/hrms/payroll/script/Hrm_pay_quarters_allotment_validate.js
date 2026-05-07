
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
    var effect_date=new Array();
    var checkbox=new Array();
    var empid=new Array();
    var empname=new Array();
    var desig=new Array();
    var noEL=new Array();
    var remark=new Array();
    var effect_from1=new Array();
    var UPTO_240=new Array();
    var OVER_240=new Array();
    var NET_UPTO_240=new Array();
    var NET_OVER_240=new Array();
    var REASON=new Array();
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

function loadTable(emp,empnames,desg,effect_from)
{
                          var i=0;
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
                                    items4[i]=effect_from[i];
                                    items5[i]=false;
                                    // For adding values to existing array
                                    checkbox.splice(checkbox.length,0,false);
                                    empid.splice(checkbox.length,0,emp[i]);
                                    empname.splice(checkbox.length,0,empnames[i]);
                                    desig.splice(checkbox.length,0,desg[i]);
                                    noEL.splice(checkbox.length,0,'15');
                                    remark.splice(checkbox.length,0,'');
                                   
                                    effect_from.splice(checkbox.length,0,effect_from[i]);
                                    UPTO_240.splice(checkbox.length,0,'');
                                    OVER_240.splice(checkbox.length,0,'');
                                    NET_UPTO_240.splice(checkbox.length,0,'');
                                    NET_OVER_240.splice(checkbox.length,0,'');
                                    REASON.splice(checkbox.length,0,'');
                            }                            
                            totalblock=0;
                            //alert(parseInt(items1.length/__pagination));
                            if(checkbox.length>0)
                            {
                                    totalblock=parseInt(checkbox.length);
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

function loadPage(page)
{
            var i=0;
            var c=0;
            var p=__pagination*(page-1);
            var tbody=document.getElementById("tb");
            try{tbody.innerHTML="";}
            catch(e) {tbody.innerText="";}
            document.OfficeSpecificReport.cmbpage.selectedIndex=page-1;
            //alert("Hai");
            //alert(effect_from[0]);
            //alert("Hai");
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
                                // sc.checked=true;
                                 if(effect_date[i]=="CR")
                                 {
                                 sc.checked=true;
                                 }
                                 else  if(effect_date[i]=="FR")
                                 {
                                	 sc.checked=false;
                                		sc.disabled=false;
                                 }
                                 sc.setAttribute('onclick','setTrue(this,'+i+')');
                                  //alert('setTrue(this,'+i+')');
                                 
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
                                // sc.checked=false;
                                 
                                if(effect_date[i]=="CR")
                                {
                                sc.checked=false;
                               
                                }
                                else  if(effect_date[i]=="FR")
                                {
                               	 sc.checked=true;
                               	sc.disabled=true;
                                }
                                
                                 sc.setAttribute('onclick','setTrue(this,'+i+')');
                                 //alert('setTrue(this,'+i+')');
                         }
                        
                        }
                         descell.appendChild(sc);
                         mycurrent_row.appendChild(descell);
//                         var cbox=document.getElementById('sel'+i);
//                         alert(cbox.value);

                            cell2=document.createElement("TD");
                            cell2.setAttribute('align','left');
                            //alert(items[j]); 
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
                            //alert(items[j]);
                    
                            //alert(empname[i]);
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
                            //alert(items[j]); 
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
                            //alert(items[j]); 
//                            alert(effect_from[0]);
//                            for(var k=0;k<effect_from.length;k++){
//                            	alert(effect_date[k]);
//                            }
//                            if(effect_date[i]!="null")
//                            {
//                            	//alert(effect_from[i]);
//                                var currentText=document.createTextNode(effect_date[i]);
//                            }
//                            else
//                            {
//                                var currentText=document.createTextNode('');
//                            }
//                            cell2.appendChild(currentText);
//                            mycurrent_row.appendChild(cell2);
//                            
//                            cell2=document.createElement("TD");
//                            cell2.setAttribute('align','left');
//                            //alert(items[j])
//                            
                            
                           
                            
                         
                           
                            
                        tbody.appendChild(mycurrent_row);
                            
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
                //anc.setAttribute('style','text-decoratin:none');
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
                //cell.innerText='';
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
	var tmp_id=this.id;
	var fd=("effect_from"+this.id).toString();
	var onj=document.getElementById(fd);
	var dates=showCalendarControl(onj);
	onj.value=dates;
	var jk=document.getElementById("effect_from"+index).value;
	if(jk=='undefined'){
		document.getElementById("effect_from"+index).value='';
	}
	else
	effect_from[index]=dates;
	//alert(index+" val"+effect_from[index]);
	return true;
};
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
	//	alert(index+" val"+effect_from[index]);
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
        noEL.splice(n,1);
        remark.splice(n,1);
        effect_from.splice(n,1);
        i=0;
		}
	}
    i=0;
    mm++;
   // alert("MM "+mm+" KK "+kk);
    if(mm==kk){
    var tbody=document.getElementById("tb");
    //alert(tbody.innerHTML);
    try{tbody.innerHTML="";}
    catch(e) {tbody.innerText="";}
  //  alert(tbody.innerHTML);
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
	alert("Select Employes(s)");	
	}
}
function btncancel()
{
 //document.OfficeSpecificReport.cmbControllingLevel.selectedIndex=0;
 var tbody=document.getElementById("tb");
 try{tbody.innerHTML="";}
 catch(e) {tbody.innerText="";}
}

function changepage()
{
//alert('hai');
var page=document.OfficeSpecificReport.cmbpage.value;
loadPage(parseInt(page));
}

function changepagesize()
{
           __pagination=document.OfficeSpecificReport.cmbpagination.value;
            var v=document.getElementsByName("sel");
            //alert(v);
        if(v && checkbox)
        {
                            totalblock=0;
                            //alert(parseInt(items1.length/__pagination));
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
  
   isIE=document.all? 1:0
      
   keyEntry = !isIE? e.which:event.keyCode;
                 
   if(keyEntry=='38')
   {
     return false;
   }else return true;
}




function doParent(emp,empname,desg,effect_from) {
	loadTable(emp,empname,desg,effect_from);
//	document.getElementById("eid").value = loan_ids;
//	callServer('Get', 'null');
}

function clearAll() {
	
	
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
		
		 callServer('Get', 'null');

	
	
	
}

function showyear() {
	var date_value = document.OfficeSpecificReport.appldate.value;
	var dateParts = date_value.split("/");
	selectedDay = parseInt(dateParts[0], 10);
	selectedMonth = parseInt(dateParts[1], 10);
	selectedYear = parseInt(dateParts[2], 10);
	return selectedYear;
}



function callServer(command, param) {
	

	
	var surl1="";
	var surl="";
	//var bulkstr="";
	//if(document.getElementById('tblList').rows[i].cells[0].childNodes[0].checked==true){			
	//	bulkstr+=document.getElementById('tblList').rows[i].cells[4].childNodes[0].data+"_";					
	///	bulkstr+="|";
//	}
	
	//alert(bulkstr);
	

	if (command == "Validate") {
		
		//alert(checkbox.checked[i].length);
		
		var flag = checkNull();
		if (flag) {

			var count=0;
			
			
	//alert(empid[i]);
			for(var i=0;i<checkbox.length;i++){
			//	alert("in validate"+checkbox.length);
				//	alert("cc "+checkbox[i]);
			//alert(empid[i]);
				if(checkbox[i]==true)
					
				{
				count++;
				
			surl=surl+'&empids='+empid[i];
			
		
			}
		
			
		}



			
			if(count>0)
			{
			
		
		
			url = "../../../../Hrm_pay_quarters_allotment_update?command=Validate" +surl;
			
			var req = getTransport();
			req.open("GET", url, true);
			req.onreadystatechange = function() {
				processResponse(req);
			};
			req.send(null);
		
	} 
	
	else
	{
		alert("select the employees");
	}
	}
}
	
	else if (command == "Get") {
		
		
		
		      
		var prelaid1 ;
		//= document.OfficeSpecificReport.loan_id.value;
	
		//url = "../../../../hrm_leave_el_accrual_sanc?command=Get&sa_id="+sa_id+"&offid="+offid;
		
		
		url= "../../../../Hrm_pay_quarters_allotment_update?command=get_details_validated";
	//alert(url);
		var req1 = getTransport();
		req1.onreadystatechange = function() {
			if (req1.readyState == 4) {
				if (req1.status == 200) {
					//alert(req1.responseText);
					response = req1.responseXML
							.getElementsByTagName("response")[0];
				//	alert("Hello");
					var res = response.getElementsByTagName("status")[0].firstChild.nodeValue;
					if (res == "success") {
						//document.OfficeSpecificReport.year.value = response.getElementsByTagName("Year_Of_Accrual")[0].firstChild.nodeValue;
						//document.OfficeSpecificReport.month.value = response.getElementsByTagName("Month_Of_Accrual")[0].firstChild.nodeValue;
						//document.OfficeSpecificReport.prono.value = response.getElementsByTagName("Sanc_Proc_No")[0].firstChild.nodeValue;
						//document.OfficeSpecificReport.AuthName.value = response.getElementsByTagName("Sanc_Authority_Name")[0].firstChild.nodeValue;
						//document.OfficeSpecificReport.AuthDesg.value = response.getElementsByTagName("Sanc_Authority_Desig")[0].firstChild.nodeValue;
						//document.OfficeSpecificReport.prodate.value = response.getElementsByTagName("Sanc_Proc_Date")[0].firstChild.nodeValue;
					//	alert("Hello");
						var len = response.getElementsByTagName("Employee_Id").length;

								var Employee_Id;
								var Employee_Name;
								var Designation;
								var effect_from1;
								checkbox=null;
								 empid=null;
								 empname=null;
								 desig=null;
								 effect_from1=null;
								 checkbox=new Array();
								 empid=new Array();
								 empname=new Array();
								 desig=new Array();
								 effect_from1=new Array();
								 var mm=0;
							for ( var i = 0; i < len; i++) {
								mm++;
								Employee_Id = response.getElementsByTagName("Employee_Id")[i].firstChild.nodeValue;
								Employee_Name = response.getElementsByTagName("Employee_Name")[i].firstChild.nodeValue;
								Designation = response.getElementsByTagName("Designation")[i].firstChild.nodeValue;
								effect_from1=response.getElementsByTagName("PROCESS_FLOW_ID")[i].firstChild.nodeValue;
								//alert(effect_from);
								checkbox[i]=false;
								empid[i]=Employee_Id;
								empname[i]=Employee_Name;
								//desig[i]=Designation;
								desig[i]=Designation;
								effect_date[i]=effect_from1;
								//effect_from[i]=effect_from1;
								//alert(effect_from[i]);
								 // effect_from="effect_from"+i;
								//document.getElementById(effect_from).value="";
							//	document.getElementsByName("effect_from").Value="";
							//	effect_from="";
								if(mm==len){
								changepagesize();
								}
							}
						
						
					}
					else {
						alert("There are no existing Records");
						
						
						return;
					}
				} 
			}

		};
		req1.open("GET", url, true);
		req1.send(null);
		
	}

	else 	if (command == "Print") {
		
		//alert(checkbox.checked[i].length);
		

		
		var yer=document.OfficeSpecificReport.output.value;
		
			url = "../../../../Hrm_pay_quarters_allotment_update?command=output="+yer;
			//alert(url);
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
			// alert("in added");
			var baseResponse = req.responseXML.getElementsByTagName("response")[0];
			updateResponse(baseResponse);
		}
	}
}
var checkflag = false;
function updateResponse(response) {
	var res = response.getElementsByTagName("status")[0].firstChild.nodeValue;
	// alert(response.getElementsByTagName("command")[0].firstChild.nodeValue);
	if (res == "success") {
	
		 if (response.getElementsByTagName("command")[0].firstChild.nodeValue == "Validate") {
			alert("Records Validated Successfully");
			//document.OfficeSpecificReport.CmdValidate.disabled = true;
			clearAll();
			//callServer('Get', 'null');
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
    var validformat=/^\d{1,2}\/\d{1,2}\/\d{4}$/; //Basic check for format validity
    var returnval=false;
    if (!validformat.test(input.value))
    alert('Invalid Date Format. Please correct.');
    else{ //Detailed check for valid date ranges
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
	//call('get'); 
	//alert("getPay_sub");
	var pay_group_id=document.OfficeSpecificReport.pay_group_id.value;
	var txtOffId=document.OfficeSpecificReport.offid.value;
	document.getElementById('pay_bill_subgroup_id').length = 1;
	var  url="../../../../pay_bill_details?command=Get&paygroup="+pay_group_id+"&txtOffId="+txtOffId;
	//alert(url);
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

function checkNull() {
	
for(var i=0;i<checkbox.length;i++){
		
		//	alert("cc "+checkbox[i]);
	//alert(empid[i]);
		//	if(document.getElementsByName("sel")[i].checked==true)
		//	{
			if(checkbox.length==0)
				{
		alert("Select Employee Id ");
		return false;
	}
	
//	else{
//	
//		if(checkbox[i]==true){
//		 if(effect_from[i]==''){
//			alert("Please fill the Date column  for Employee ID :"+empid[i]);
//			return false;
//		 }
//		}
//		
//	
//	}
	}
	return true;
}

