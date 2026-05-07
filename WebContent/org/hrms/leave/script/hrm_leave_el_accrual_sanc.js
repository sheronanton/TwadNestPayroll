//alert('specific report');
//alert( __pagination);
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
    var noEL=new Array();
    var remark=new Array();
    var VERIFIED_DATE=new Array();
    var UPTO_240=new Array();
    var OVER_240=new Array();
    var NET_UPTO_240=new Array();
    var NET_OVER_240=new Array();
    var REASON=new Array();
    
    var upto_s=new Array();
    var over_s=new Array();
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
	//if(newno==0)oldno+__pagination;
	var i=0,j=0,k=0;
    for(j=oldno;(j<checkbox.length && k<newno);j++)
    {k++;
       try{var fd=("VERIFIED_DATE"+j).toString();
   		var onj=document.getElementById(fd);
   	VERIFIED_DATE[j]=onj.value;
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
                                    var tot_inp=new Array();
                                   // alert(emp[i]);
                                    tot_inp=emp[i].split("-");
                                  //  alert("tot_inp[0]"+tot_inp[0]+"   tot_inp[1]  "+tot_inp[1]+"   tot_inp[2]  "+tot_inp[2]);
                                    items1[i]=tot_inp[0];
                                    items2[i]=empnames[i];
                                    items3[i]=desg[i];
                                    items5[i]=false;
                                    // For adding values to existing array
                                    checkbox.splice(checkbox.length,0,false);
                                    empid.splice(checkbox.length,0,tot_inp[0]);
                                    empname.splice(checkbox.length,0,empnames[i]);
                                    desig.splice(checkbox.length,0,desg[i]);
                                    noEL.splice(checkbox.length,0,'15');
                                    remark.splice(checkbox.length,0,'');
                                   // upto_s.splice(checkbox.length,0,tot_inp[1]);
                                   // over_s.splice(checkbox.length,0,tot_inp[2]);
                                    VERIFIED_DATE.splice(checkbox.length,0,'');
                                    UPTO_240.splice(checkbox.length,0,tot_inp[1]);
                                    OVER_240.splice(checkbox.length,0,tot_inp[2]);
                                    NET_UPTO_240.splice(checkbox.length,0,'');
                                    NET_OVER_240.splice(checkbox.length,0,'');
                                    REASON.splice(checkbox.length,0,'');
                            }                            
                            totalblock=0;
                            document.getElementById('newno').value=0;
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
                                    loadPage(1);
                            }
}   
function getarray()
{
	try
	{
		var currRow = document.getElementById("dataTable").rows.length;	
		var tlist = document.getElementById("dataTable");
		if(currRow>2)
		{
			var currRow=lev_ty.length;
			for(var n=0;n<currRow;n++)
			{
				var tmval=document.getElementById(frm_dt[n]).value;			
				from_date_ar.push(tmval);			
				var to_tmval=document.getElementById(to_dt[n]).value;		
				to_date_ar.push(to_tmval);					
				var nofdays_val=document.getElementById(noofdy[n]).value;		
				nod_ar.push(nofdays_val);		
				var leave_tye_val=document.getElementById(lev_ty[n]).value;		
				leavetype_ar.push(leave_tye_val);			
				var frm_ar=document.getElementById(frm_sess_ar[n]).value;			
				frm_session_ar.push(frm_ar);			
				var to_ar=document.getElementById(to_sess_ar[n]).value;		
				to_session_ar.push(to_ar);			
			}
		}
	}
	catch(kk)
	{
		//alert("get array prob    "+kk);
	}	
}

function loadPage(page)
{
	var oldno=document.getElementById('oldno').value;
	var newno=document.getElementById('newno').value;
	//if(newno==0)oldno+__pagination;
	var i=0,j=0,k=0;
    for(j=oldno;(j<checkbox.length && k<newno);j++)
    {k++;
       try{var fd=("VERIFIED_DATE"+j).toString();
   		var onj=document.getElementById(fd);
   	VERIFIED_DATE[j]=onj.value;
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
                                 sc.checked=false;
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
                            	
//                            	var tot_inp=new Array();
//                               // alert(emp[i]);
//                            	var dts=empid[i];
//                                tot_inp=dts.split("-");
                               // alert("tot_inp[0]"+tot_inp[0]+"   tot_inp[1]  "+tot_inp[1]+"   tot_inp[2]  "+tot_inp[2]);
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
                            
                            descell=document.createElement("TD");
                            descell.setAttribute('align','left');
                            //alert(items[j]); 
                            var image='';
                            if(VERIFIED_DATE[i]!="null")
                            {
                            	if (window.navigator.appName.toLowerCase().indexOf("netscape") == -1)
                                {
                                   var sc=document.createElement("<INPUT type='text' name='VERIFIED_DATE" +i+"' value='"+VERIFIED_DATE[i]+"' id='VERIFIED_DATE" +i+"' maxlength='10'" +
                                   		" size='10' onfocus='javascript:vDateType='3';' onkeypress='return calins(event,this) onblur='if(checkcurdt(this)==true)return checkdt(this);setVERIFIED_DATE(this,"+i+")' >");
                                   image=document.createElement("<img id='"+i+"' src='../../../../images/calendr3.gif'  onclick='setShempfn' alt='Show Calendar'>");
                                   image.onclick = setShempfn;
                                   descell.appendChild(sc);
                                   descell.appendChild(image);
                                }
                                else
                                {
                                var sc=document.createElement("input");
                                sc.type="text";
                                sc.name='VERIFIED_DATE' +i;
                                sc.id='VERIFIED_DATE' +i;
                                sc.value=VERIFIED_DATE[i];
                                sc.setAttribute('onkeypress','return calins(event,this)');
                                sc.setAttribute('onblur','if(checkcurdt(this)==true)return checkdt(this);setVERIFIED_DATE(this,'+i+')');
                               // sc.value="";
                                sc.maxLength="10";
                               // sc.onblur=dt_validate;
                                //sc.onfocus=foucs;  //"javascript:vDateType='3'; ";
                                //sc.onkeypress=keypress; //"return calins(event,this);";
                    			//sc.maxLength=10;
                    			image = document.createElement("img");
                    			image.src = "../../../../images/calendr3.gif";
                    			image.id=i;
                    			image.onclick = setShempfn;
                    			descell.appendChild(sc);
                                descell.appendChild(image);
                            }
                            }
                            else
                            {
                            	if (window.navigator.appName.toLowerCase().indexOf("netscape") == -1)
                                {
                                   var sc=document.createElement("<INPUT type='text' name='VERIFIED_DATE" +i+"' id='VERIFIED_DATE" +i+"'  maxlength='10'" +
                                   		" size='10' onfocus='javascript:vDateType='3';' onkeypress='return calins(event,this)' onblur='if(checkcurdt(this)==true)return checkdt(this);setVERIFIED_DATE(this,"+i+")' >");
                                   image=document.createElement("<img id='"+i+"' src='../../../../images/calendr3.gif'  onclick='setShempfn' alt='Show Calendar'>");
                                   image.onclick = setShempfn;
                                   descell.appendChild(sc);
                                   descell.appendChild(image);
                                }
                                else
                                {
                                var sc=document.createElement("input");
                                sc.type="text";
                                sc.name='VERIFIED_DATE' +i;
                                sc.id='VERIFIED_DATE' +i;
                                
                                sc.value="";
                                sc.maxLength="10";
                               
                               // sc.disabled=true;
                                //sc.onblur=dt_validate;
                               // sc.onfocus=foucs;  //"javascript:vDateType='3'; ";
                                //sc.onkeypress=keypress; //"return calins(event,this);";
                                sc.setAttribute('onblur','if(checkcurdt(this)==true)return checkdt(this);setVERIFIED_DATE(this,'+i+')');
                                sc.size="10";
                    			sc.setAttribute('onkeypress','return calins(event,this)');
                    			//sc.maxLength=10;
                    			image = document.createElement("img");
                    			image.src = "../../../../images/calendr3.gif";
                    			image.id=i;
                    			image.onclick = setShempfn;
                    			descell.appendChild(sc);
                                descell.appendChild(image);
                    			}
                            }
                            
                            mycurrent_row.appendChild(descell);
                            
                            
                            descell=document.createElement("TD");
                            descell.setAttribute('align','left');
                            //alert(items[j]); 
//                            var tot_inp=new Array();
//                           // alert(emp[i]);
//                            var dts=empid[i];
//                            alert(dts);
//                            tot_inp=dts.split("-");
                           // alert("tot_inp[0]"+tot_inp[0]+"   tot_inp[1]  "+tot_inp[1]+"   tot_inp[2]  "+tot_inp[2]);
                            if(UPTO_240[i]!="null")
                            {
                            	
                            	
//                            	var sdf=0;
//                            	alert("upto_s[i]  "+upto_s[i]+"  UPTO_240[i]    "+UPTO_240[i]);
//                            	if(upto_s[i]=='undefined')
//                            		{
//                            		sdf=parseInt(UPTO_240[i]);
//                            		alert("assign local_upto   "+sdf);
//                            		}else
//                            			{
//                            			sdf=upto_s[i];
//                            			alert("assign local_upto else   "+sdf);
//                            			}
//                            	alert("after local_upto   "+sdf);
                            	if (window.navigator.appName.toLowerCase().indexOf("netscape") == -1)
                                {
                            		var sc="";
//                            		try{
//                            			document.getElementById("update_form").value="update_form";
                            			 sc=document.createElement("<INPUT type='text' size='4' name='UPTO_240' value='"+UPTO_240[i]+"' disabled='disabled' maxLength='3' id='UPTO_240" +i+"' onkeypress='return  numbersonly1(event,this)' onblur='setUPTO_240(this,"+i+")' >");
//                            		}catch(ss)
//                            		{
//                            			  sc=document.createElement("<INPUT type='text' size='4' name='UPTO_240' value='"+upto_s[i]+"' disabled='disabled' maxLength='3' id='UPTO_240" +i+"' onkeypress='return  numbersonly1(event,this)' onblur='setUPTO_240(this,"+i+")' >");
//                            		}
                                  
                                   
                                }
                                else
                                {
                                var sc=document.createElement("input");
                                sc.type="text";
                                sc.name="UPTO_240";
                                sc.id='UPTO_240' +i;
                                
//                                try{
//                        			document.getElementById("update_form").value="update_form";
                        			 sc.value=UPTO_240[i];
//                        		}catch(ss)
//                        		{
//                        			  sc.value=upto_s[i];
//                        		}
                                //sc.value=sdf;
                                sc.disabled=true;
                                sc.setAttribute('onblur','setUPTO_240(this,'+i+')');
                                sc.size="4";
                    			sc.setAttribute('onkeypress','return  numbersonly1(event,this)');
                    			sc.maxLength=3;
                            }
                            }
                            else
                            {
                            	if (window.navigator.appName.toLowerCase().indexOf("netscape") == -1)
                                {
                                   var sc=document.createElement("<INPUT type='text' size='4' disabled='disabled' name='UPTO_240' id='UPTO_240" +i+"' maxLength='3'  onkeypress='return  numbersonly1(event,this)' onblur='setUPTO_240(this,"+i+")' >");
                                }
                                else
                                {
                                var sc=document.createElement("input");
                                sc.type="text";
                                sc.name="UPTO_240";
                                sc.id='UPTO_240' +i;
                                sc.disabled=true;
                                sc.setAttribute('onblur','setUPTO_240(this,'+i+')');
                                sc.size="4";
                    			sc.setAttribute('onkeypress','return  numbersonly1(event,this)');
                    			sc.maxLength=3;
                            }
                            }
                            descell.appendChild(sc);
                            mycurrent_row.appendChild(descell);
                            
                            descell=document.createElement("TD");
                            descell.setAttribute('align','left');
                            //alert(items[j]); 
                            if(OVER_240[i]!="null")
                            {
                            	
//                            	var local_over="";
//                            	if(over_s[i]=='undefined')
//                            		{
//                            		local_over=UPTO_240[i];
//                            		}else
//                            			{
//                            			local_over=over_s[i];
//                            			}
                            	if (window.navigator.appName.toLowerCase().indexOf("netscape") == -1)
                                {
                            		var sc="";
//                            		try{
//                            			document.getElementById("update_form").value="update_form";
                            			 sc=document.createElement("<INPUT type='text' size='4' name='UPTO_240' value='"+OVER_240[i]+"' disabled='disabled' maxLength='3' id='UPTO_240" +i+"' onkeypress='return  numbersonly1(event,this)' onblur='setUPTO_240(this,"+i+")' >");
//                            		}catch(ss)
//                            		{
//                            			  sc=document.createElement("<INPUT type='text' size='4' name='UPTO_240' value='"+over_s[i]+"' disabled='disabled' maxLength='3' id='UPTO_240" +i+"' onkeypress='return  numbersonly1(event,this)' onblur='setUPTO_240(this,"+i+")' >");
//                            		}
                                }
                                else
                                {
                                var sc=document.createElement("input");
                                sc.type="text";
                                sc.name="OVER_240";
                                sc.id='OVER_240' +i;
//                                try{
//                        			document.getElementById("update_form").value="update_form";
                        			 sc.value=OVER_240[i];
//                        		}catch(ss)
//                        		{
//                        			  sc.value=over_s[i];
//                        		}
                                sc.disabled=true;
                                sc.setAttribute('onblur','setOVER_240(this,'+i+')');
                                sc.size="4";
                    			sc.setAttribute('onkeypress','return  numbersonly1(event,this)');
                    			sc.maxLength=3;
                            }
                            }
                            else
                            {
                            	if (window.navigator.appName.toLowerCase().indexOf("netscape") == -1)
                                {
                                   var sc=document.createElement("<INPUT type='text' size='4' disabled='disabled' name='OVER_240' id='OVER_240" +i+"' maxLength='3'  onkeypress='return  numbersonly1(event,this)' onblur='setOVER_240(this,"+i+")' >");
                                }
                                else
                                {
                                var sc=document.createElement("input");
                                sc.type="text";
                                sc.name="OVER_240";
                                sc.id='OVER_240' +i;
                                sc.disabled=true;
                                sc.setAttribute('onblur','setOVER_240(this,'+i+')');
                                sc.size="4";
                    			sc.setAttribute('onkeypress','return  numbersonly1(event,this)');
                    			sc.maxLength=3;
                            }
                            }
                            descell.appendChild(sc);
                            mycurrent_row.appendChild(descell);
                            
                            descell=document.createElement("TD");
                            descell.setAttribute('align','left');
                            //alert(items[j]); 
                            if(noEL[i]!="null")
                            {
                            	if (window.navigator.appName.toLowerCase().indexOf("netscape") == -1)
                                {
                                   var sc=document.createElement("<INPUT type='text' size='3' name='noEL' value='"+noEL[i]+"' maxLength='2' id='noEL" +i+"' onkeypress='return  numbersonly1(event,this)' onblur='setNoEl(this,"+i+")' >");
                                }
                                else
                                {
                                var sc=document.createElement("input");
                                sc.type="text";
                                sc.name="noEL";
                                sc.id='noEL' +i;
                                sc.value=noEL[i];
                                sc.setAttribute('onblur','setNoEl(this,'+i+')');
                                sc.size="3";
                    			sc.setAttribute('onkeypress','return  numbersonly1(event,this)');
                    			sc.maxLength=2;
                            }
                            }
                            else
                            {
                            	if (window.navigator.appName.toLowerCase().indexOf("netscape") == -1)
                                {
                                   var sc=document.createElement("<INPUT type='text' size='3' name='noEL' maxLength='2' id='noEL" +i+"' value='"+noEL[i]+"' onkeypress='return  numbersonly1(event,this)' onblur='setNoEl(this,"+i+")' >");
                                }
                                else
                                {
                                var sc=document.createElement("input");
                                sc.type="text";
                                sc.name="noEL";
                                sc.id='noEL' +i;
                                sc.setAttribute('onblur','setNoEl(this,'+i+')');
                                sc.size="3";
                    			sc.setAttribute('onkeypress','return  numbersonly1(event,this)');
                    			sc.maxLength=2;
                            }
                            }
                            descell.appendChild(sc);
                            mycurrent_row.appendChild(descell);
                            
                            descell=document.createElement("TD");
                            descell.setAttribute('align','left');
                            //alert(items[j]); 
                            if(NET_UPTO_240[i]!="null")
                            {
                            	if (window.navigator.appName.toLowerCase().indexOf("netscape") == -1)
                                {
                            		var sc=document.createElement("<INPUT type='text' size='4' name='NET_UPTO_240' id='NET_UPTO_240" +i+"' disabled='true'  onkeypress='return  numbersonly1(event,this)' onblur='setNET_UPTO_240(this,"+i+")' >");
                                }
                                else
                                {
                                var sc=document.createElement("input");
                                sc.type="text";
                                sc.name="NET_UPTO_240";
                                sc.id='NET_UPTO_240' +i;
                                //sc.value=NET_UPTO_240[i];
                                sc.setAttribute('onblur','setNET_UPTO_240(this,'+i+')');
                                sc.size="4";
                                sc.disabled="true";
                            }
                            }
                            else
                            {
                            	if (window.navigator.appName.toLowerCase().indexOf("netscape") == -1)
                                {
                            		var sc=document.createElement("<INPUT type='text' size='4' name='NET_UPTO_240' id='NET_UPTO_240" +i+"' disabled='true'  onkeypress='return  numbersonly1(event,this)' onblur='setNET_UPTO_240(this,"+i+")' >");
                                }
                                else
                                {
                                var sc=document.createElement("input");
                                sc.type="text";
                                sc.name="NET_UPTO_240";
                                sc.id='NET_UPTO_240' +i;
                                sc.setAttribute('onblur','setNET_UPTO_240(this,'+i+')');
                                sc.size="4";
                                sc.disabled="true";
                            }
                            }
                            descell.appendChild(sc);
                            mycurrent_row.appendChild(descell);
                            
                            descell=document.createElement("TD");
                            descell.setAttribute('align','left');
                            //alert(items[j]); 
                            if(NET_OVER_240[i]!="null")
                            {
                            	if (window.navigator.appName.toLowerCase().indexOf("netscape") == -1)
                                {
                                   var sc=document.createElement("<INPUT type='text' size='4' name='NET_OVER_240' disabled='true'  id='NET_OVER_240" +i+"' onkeypress='return  numbersonly1(event,this)' onblur='setNET_OVER_240(this,"+i+")' >");
                                }
                                else
                                {
                                var sc=document.createElement("input");
                                sc.type="text";
                                sc.name="NET_OVER_240";
                                sc.id='NET_OVER_240' +i;
                                //sc.value=NET_OVER_240[i];
                                sc.setAttribute('onblur','setNET_OVER_240(this,'+i+')');
                                sc.size="4";
                                sc.disabled="true";
                            }
                            }
                            else
                            {
                            	if (window.navigator.appName.toLowerCase().indexOf("netscape") == -1)
                                {
                                   var sc=document.createElement("<INPUT type='text' size='4' name='NET_OVER_240' id='NET_OVER_240" +i+"' disabled='true'  onkeypress='return  numbersonly1(event,this)' onblur='setNET_OVER_240(this,"+i+")' >");
                                }
                                else
                                {
                                var sc=document.createElement("input");
                                sc.type="text";
                                sc.name="NET_OVER_240";
                                sc.id='NET_OVER_240' +i;
                                sc.setAttribute('onblur','setNET_OVER_240(this,'+i+')');
                                sc.size="4";
                                sc.disabled="true";
                            }
                            }
                            descell.appendChild(sc);
                            mycurrent_row.appendChild(descell);
                            
                            descell=document.createElement("TD");
                            descell.setAttribute('align','left');
                            //alert(items[j]); 
                            if(REASON[i]!="null")
                            {
                            	if (window.navigator.appName.toLowerCase().indexOf("netscape") == -1)
                                {
                            		 var sc=document.createElement("<textarea rows='2' cols='10' name='REASON' value='"+REASON[i]+"' id='REASON" +i+"' onkeypress='return  noEnter(event)' onblur='setREASON(this,"+i+")' >"+REASON[i]+"</textarea>");
                            		// sc.value=REASON[i];
                                }
                                else
                                {
                                var sc=document.createElement("textarea");
                                sc.name="REASON";
                                sc.id='REASON' +i;
                                sc.value=REASON[i];
                                sc.setAttribute('onblur','setREASON(this,'+i+')');
                                sc.size="10";
                                sc.setAttribute('onkeypress','return noEnter(event)');
                    			sc.maxLength=60;
                            }
                            }
                            else
                            {
                            	if (window.navigator.appName.toLowerCase().indexOf("netscape") == -1)
                                {
                            		 var sc=document.createElement("<textarea rows='2' cols='10' name='REASON' value='"+REASON[i]+"' id='REASON" +i+"' onkeypress='return  noEnter(event)' onblur='setREASON(this,"+i+")' ></textarea>");
                                }
                                else
                                {
                                var sc=document.createElement("textarea");
                                sc.name="REASON";
                                sc.id='REASON' +i;
                                sc.setAttribute('onblur','setREASON(this,'+i+')');
                                sc.size="10";
                                sc.setAttribute('onkeypress','return noEnter(event)');
                    			sc.maxLength=60;
                            }
                            }
                            descell.appendChild(sc);
                            mycurrent_row.appendChild(descell);
                            descell=document.createElement("TD");
                            descell.setAttribute('align','left');
                            //alert(items[j]); 
                            if(remark[i]!="null")
                            {
                            	if (window.navigator.appName.toLowerCase().indexOf("netscape") == -1)
                                {
                                   var sc=document.createElement("<textarea rows='2' cols='10' name='remark' value='"+remark[i]+"' id='remark" +i+"' onkeypress='return  noEnter(event)' onblur='setRemark(this,"+i+")' >"+remark[i]+"</textarea>");
                                   //sc.value=remark[i];
                                }
                                else
                                {
                                var sc=document.createElement("textarea");
                                sc.name="remark";
                                sc.id='remark' +i;
                                sc.setAttribute('onblur','setRemark(this,'+i+')');
                                sc.setAttribute('onkeypress','return noEnter(event)');
                                sc.value=remark[i];
                                }
                            }
                            else
                            {
                            	if (window.navigator.appName.toLowerCase().indexOf("netscape") == -1)
                                {
                                   var sc=document.createElement("<textarea rows='2' cols='20' name='remark' id='remark" +i+"' value='"+remark[i]+"' onkeypress='return  noEnter(event)' onblur='setRemark(this,"+i+")' >"+remark[i]+"</textarea>");
                                   sc.value=remark[i];
                                }
                                else
                                {
                                var sc=document.createElement("textarea");
                                sc.name="remark";
                                sc.id='remark' +i;
                                sc.setAttribute('onblur','setRemark(this,'+i+')');
                                sc.setAttribute('onkeypress','return noEnter(event)');
                                sc.setAttribute("cols","10");
                                sc.setAttribute("rows","2");
                                
                                }
                            }
                            descell.appendChild(sc);
                            mycurrent_row.appendChild(descell);
                            
                        tbody.appendChild(mycurrent_row);
                        document.getElementById('newno').value=i+1;
                        
                        //my method call
                       // alert("my calcu (i) is "+ i);
                        calcu(i);
                            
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
	try{var tmp_id=this.id;
	//var fd=("VERIFIED_DATE"+tmp_id);
	//alert(tmp_id);
	var onj=document.getElementById("VERIFIED_DATE"+tmp_id);
	var dates=showCalendarControl(onj);
	if(dates.length==10)
	{
		onj.value=dates;
	VERIFIED_DATE[tmp_id]=dates;
	}
	}catch(e){}
	return true;
};
function setTrue(t,index)
{
    if(t.checked==true)
    	checkbox[index]=true;
    else
    	checkbox[index]=false;
    
}
function setNoEl(t,index)
{
	if((t.value).length>0){
	if(parseInt(t.value)>15)
	{
		alert("No. of Days EL Accrual should not be exceed 15 days");
		document.getElementById("noEL"+index).value='';
		document.getElementById("noEL"+index).focus();
	}
	else{
	noEL[index]=t.value;
	calcu(index);
	}
	}
	
}
function setVERIFIED_DATE(t,index)
{
	if((t.value).length>0){
		if(t.value=='undefined'){
			document.getElementById("VERIFIED_DATE"+index).value='';
		}
		else
		VERIFIED_DATE[index]=t.value;//alert(index+" val"+VERIFIED_DATE[index]);
	}
	
}
function setUPTO_240(t,index)
{
	if((t.value).length>0){
	if(parseInt(t.value)>240)
	{
		alert("EL Credit Upto 240 should not exceed 240 days");
		document.getElementById("UPTO_240"+index).value='';
		document.getElementById("UPTO_240"+index).focus();
	}
	else
	{
		UPTO_240[index]=t.value;
		calcu(index);
	}
	}
}
function setOVER_240(t,index)
{
	if((t.value).length>0){
	if(parseInt(t.value)>15)
	{
		alert("EL Credit Over 240 should not exceed 15 days");
		document.getElementById("OVER_240"+index).value='';
		document.getElementById("OVER_240"+index).focus();
	}
	else{
		OVER_240[index]=t.value;
		calcu(index);
	}
	}
	
}
function calcu(index){
	
	try{
	var up240=0;
	try{
		up240=document.getElementById("UPTO_240"+index).value;
	}catch(e){up240=0;}
	up240=parseInt(up240);
	var over240=0;
	try{
		over240=document.getElementById("OVER_240"+index).value;
	}catch(e){over240=0;}
	over240=parseInt(over240);
	var noels=0;
	try{
		noels=document.getElementById("noEL"+index).value;
	}catch(e){noels=0;}
	noels=parseInt(noels);
	//alert("up240   "+up240+"    over240 "+over240  +"     noels "+noels);
	
	//case 1
	
	if(over240>0)
	{
		var ns=parseInt((over240+noels));
		if(ns<=15)
		{
			document.getElementById("NET_OVER_240"+index).value=ns;
			document.getElementById("NET_UPTO_240"+index).value=up240;
		}
		else if(ns>15)
		{
			document.getElementById("NET_OVER_240"+index).value=15;
			document.getElementById("NET_UPTO_240"+index).value=up240;
		}
	}else
	{
		var ns=parseInt((up240+noels));
		//alert("ns   "+ns);
		if(ns<=240)
		{
			document.getElementById("NET_OVER_240"+index).value=0;
			document.getElementById("NET_UPTO_240"+index).value=ns;
		}
		else if(ns>240)
		{
			var ss=ns-240;
			document.getElementById("NET_OVER_240"+index).value=ss;
			document.getElementById("NET_UPTO_240"+index).value=240;
		}
	}
//	var di=0,ad=0;
//	if(up240<240)
//	{
//		//document.getElementById("OVER_240"+index).disabled=true;
//		//document.getElementById("OVER_240"+index).value=0;
//		OVER_240[index]='0';
//		di=240-up240;//alert("di "+di);
//		if(di>noels){
//			document.getElementById("NET_OVER_240"+index).value=0;
//			document.getElementById("NET_UPTO_240"+index).value=(up240+noels);
//			NET_OVER_240[index]='0';
//			NET_UPTO_240[index]=(up240+noels);
//		}
//		else{
//			document.getElementById("NET_OVER_240"+index).value=(noels-di);
//			document.getElementById("NET_UPTO_240"+index).value=(up240+di);
//			NET_OVER_240[index]=(noels-di);
//			NET_UPTO_240[index]=(up240+di);
//		}
//		
//	}
//	else if(up240==240)
//	{
//		//document.getElementById("OVER_240"+index).disabled=false;
//		ad=over240+noels;//alert("ad "+ad);
//		if(ad<noels){
//			document.getElementById("NET_OVER_240"+index).value=ad;
//			NET_OVER_240[index]=ad;
//		}
//		else{
//			document.getElementById("NET_OVER_240"+index).value=noels;
//			NET_OVER_240[index]=noels;
//		}
//		document.getElementById("NET_UPTO_240"+index).value=up240;
//		NET_OVER_240[index]=up240;
//	}
	}
	catch(calc)
	{
		//alert(calc);
	}
}
function setREASON(t,index)
{
	if((t.value).length>0){
		REASON[index]=t.value;
	}
	
}
//var NET_UPTO_240=new Array();
//var NET_OVER_240=new Array();
function setRemark(t,index)
{
	remark[index]=t.value;
}
function DeleteEmp(){
	var i=0,kk=0,mm=0;
	var oldno=document.getElementById('oldno').value;
	var newno=document.getElementById('newno').value;
	//if(newno==0)oldno+__pagination;
	
	//alert("oldno    "+oldno+"  newno    "+newno);
	var j=0,k=0;
	for(j=oldno;(j<checkbox.length && k<newno);j++)
	{
		k++;
		if(checkbox[j]==false)
		{
			try
			{
			var fd=("VERIFIED_DATE"+j).toString();
			var onj=document.getElementById(fd);
			VERIFIED_DATE[j]=onj.value;
			}
			catch(e)
			{
	
			}
		}
	}
	for(var jjk=0;jjk<checkbox.length;jjk++){
		if(checkbox[jjk]==true)
			kk++;
	}
	if(kk>0){
		for(j=0;j<kk;j++){
			for(var n=0;n<checkbox.length;n++){
				if(checkbox[n]==true)
				{
					checkbox.splice(n, 1);
					empid.splice(n,1);
					empname.splice(n,1);
					desig.splice(n,1);
					noEL.splice(n,1);
					remark.splice(n,1);
					VERIFIED_DATE.splice(n, 1);
					UPTO_240.splice(n,1);
					OVER_240.splice(n,1);
					//upto_s.splice(n,1);
					// over_s.splice(n,1);
					NET_UPTO_240.splice(n,1);
					NET_OVER_240.splice(n,1);
					REASON.splice(n,1);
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
				items6=new Array();
				items7=new Array();
				items8=new Array();
				items9=new Array();
				items10=new Array();
				items11=new Array();
				for(i=0;i<empid.length;i++)
				{
					var items=new Array();
					items1[i]=empid[i];
					items2[i]=empname[i];
					items3[i]=desig[i];
					items5[i]=false;

					items6[i]=VERIFIED_DATE[i];
					items7[i]=UPTO_240[i];
					items8[i]=OVER_240[i];
					items9[i]=NET_UPTO_240[i];
					items10[i]=NET_OVER_240[i];
					items11[i]=REASON[i];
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

/*function btnsubmit()
{
var v=document.getElementsByName("sel");
var s='';
if(v && items5)
{
	items4=null;
	items4=new Array();
	var cc=0;
	Minimize();
        for(i=0;i<items5.length;i++)
        {
                if(items5[i]==true)
                {
                	items4[cc]=items1[i];
                }
                cc++;
        }
        opener.doParentLoanID(items4);
        return true;
}
else
{
           alert('Select the Employee(s) ');
           return false; 
}
}
  */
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
	var unicode = e.charCode ? e.charCode : e.keyCode;
		if (unicode==38 || unicode==63)
			return false;
		else return true;
//   isIE=document.all? 1:0;
//      alert(e.value);
//   keyEntry = !isIE? e.which:event.keyCode;
//   alert(keyEntry);        
//   if(keyEntry=='38')
//   {
//     return false;
//   }else return true;
}
function servicepopupLoanID() {
	//if(winemp && winemp.open && !winemp.closed) winemp.close();
	if (winemp1 && winemp1.open && !winemp1.closed) {
		winemp1.resizeTo(500, 600);
		winemp1.moveTo(200, 200);
		winemp1.focus();
		return;
	}
	winemp1 = window.open("../../../../org/hrms/leave/jsp/Leave_Accrual_Popup.jsp",
			"Accrual",
			"status=1,height=500,width=600,resizable=YES, scrollbars=yes");
	winemp1.moveTo(250, 250);
	winemp1.focus();
}

function doParentLoanID(loan_ids, emp, name) {
	document.getElementById("eid").value = loan_ids;
	callServer('Get', 'null');
}

function servicepopup() {
	//if(winemp && winemp.open && !winemp.closed) winemp.close();
	if(document.getElementById("month").value!=0){
		var yy=document.getElementById("year").value;
		if(yy.length>=4){
	if (winemp && winemp.open && !winemp.closed) {
		winemp.resizeTo(500, 600);
		winemp.moveTo(200, 200);
		winemp.focus();
		return;
	}
	var emps="";
	for(var i=0;i<empid.length;i++){
		emps+=empid[i]+",";
	}
	emps=emps.substring(0,emps.length-1);
	if(emps.length<1){
		emps='0';	
	}
	
	winemp = window.open("../../../../org/hrms/leave/jsp/Leave_Accrual_Emp_Popup.jsp?offid="+document.getElementById("offids").value+
			"&empids="+emps+"&year="+yy+"&month="+document.getElementById("month").value,
			"Employees","status=1,height=500,width=600,resizable=YES, scrollbars=yes");
	winemp.moveTo(250, 250);
	winemp.focus();
	}
		else{
			alert("Enter Valid Year");
			document.getElementById("year").focus();
		}	
	}
	else{
		alert("Select Valid Month");
		document.getElementById("month").focus();
	}
}
function doParent(emp,empname,desg) {
	loadTable(emp,empname,desg);
//	document.getElementById("eid").value = loan_ids;
//	callServer('Get', 'null');
}

function clearAll() {
	location.reload(true);
//	document.getElementById('year').value = "";
//	document.getElementById('prono').value = "";
//	document.getElementById('prodate').value = "";
//	document.OfficeSpecificReport.AuthName.value = "";
//	document.OfficeSpecificReport.AuthDesg.value = "";
//	document.OfficeSpecificReport.month.selectedIndex = 0;
//	 var cmbpage = document.getElementById("cmbpage");
//
//		try {
//			cmbpage.innerHTML = "";
//		} catch (e) {
//			cmbpage.innerText = "";
//		}
//		 var tbody=document.getElementById("tb");
//		 try{tbody.innerHTML="";}
//		 catch(e) {tbody.innerText="";}
//		 checkbox=null;
//		 empid=null;
//		 empname=null;
//		 desig=null;
//		 noEL=null;
//		 remark=null;
//		 checkbox=new Array();
//		 empid=new Array();
//		 empname=new Array();
//		 desig=new Array();
//		 noEL=new Array();
//		 remark=new Array();
//		VERIFIED_DATE=new Array();
//		UPTO_240=new Array();
//		OVER_240=new Array();
//		NET_UPTO_240=new Array();
//		NET_OVER_240=new Array();
//		REASON=new Array();
//	document.OfficeSpecificReport.CmdUpdate.disabled = true;
//	document.OfficeSpecificReport.CmdDelete.disabled = true;
//	document.OfficeSpecificReport.CmdValidate.disabled = true;
//	document.OfficeSpecificReport.CmdAdd.disabled = false;
//	document.OfficeSpecificReport.eid.value = "";
}
function clearUpdate(){
	location.reload(true);
//	document.getElementById('year').value = "";
//	document.getElementById('prono').value = "";
//	document.getElementById('prodate').value = "";
//	document.OfficeSpecificReport.eid.value = "";
//	document.OfficeSpecificReport.AuthName.value = "";
//	document.OfficeSpecificReport.eid.value = "";
//	document.OfficeSpecificReport.AuthDesg.value = "";
//	document.OfficeSpecificReport.month.selectedIndex = 0;
//	document.OfficeSpecificReport.CmdUpdate.disabled = false;
//	document.OfficeSpecificReport.CmdDelete.disabled = true;
//	document.OfficeSpecificReport.CmdValidate.disabled = true;
//	 var cmbpage = document.getElementById("cmbpage");
//
//		try {
//			cmbpage.innerHTML = "";
//		} catch (e) {
//			cmbpage.innerText = "";
//		}
//		 var tbody=document.getElementById("tb");
//		 try{tbody.innerHTML="";}
//		 catch(e) {tbody.innerText="";}
//	 checkbox=null;
//	 empid=null;
//	 empname=null;
//	 desig=null;
//	 noEL=null;
//	 remark=null;
//	 checkbox=new Array();
//	 empid=new Array();
//	 empname=new Array();
//	 desig=new Array();
//	 noEL=new Array();
//	 remark=new Array();
//	 VERIFIED_DATE=new Array();
//		UPTO_240=new Array();
//		OVER_240=new Array();
//		NET_UPTO_240=new Array();
//		NET_OVER_240=new Array();
//		REASON=new Array();
//	var tlist = document.getElementById("tblList");
//	try {
//		tlist.innerHTML = "";
//	} catch (e) {
//		tlist.innerText = "";
//	}
}
function showyear() {
	var date_value = document.OfficeSpecificReport.appldate.value;
	var dateParts = date_value.split("/");
	selectedDay = parseInt(dateParts[0], 10);
	selectedMonth = parseInt(dateParts[1], 10);
	selectedYear = parseInt(dateParts[2], 10);
	return selectedYear;
}
function year_val(ee){
	document.OfficeSpecificReport.month.selectedIndex = 0;
	var yy=document.OfficeSpecificReport.impdate.value;
	var dat=yy.split("/");
	var years=parseInt(dat[2], 10);
	if(parseInt(ee.value)<years){
		alert("Entered Year is not perior to Implementation Date");
		ee.value="";
	}
}
function mon_val(ee){
	var yy=document.OfficeSpecificReport.sysdates.value;
	var dat=yy.split("/");
	var mon=parseInt(dat[1], 10);
	if(mon<parseInt(ee.value)){
		alert("Selected Month is not perior to Implementation Date");
		document.OfficeSpecificReport.month.selectedIndex = 0;
		ee.focus();
	}
}
function checkNull() {
	if (document.OfficeSpecificReport.year.value == "") {
		alert("Enter Year & Month of Accrual");
		return false;
	}
	else if (document.OfficeSpecificReport.prono.value == "") {
		alert("Enter Sanction Proceedings No.");
		return false;
	}
	else if (document.OfficeSpecificReport.prodate.value == "") {
		alert("Enter Sanction Proceedings Date");
		return false;
	}
	else if(document.OfficeSpecificReport.prodate.value.length<10){
		alert("Enter Valid Proceedings Date");
		return false;
	}
	else if (document.OfficeSpecificReport.AuthName.value == 0) {
		alert("Enter Sanction Authority Name");
		return false;
	}
	else if (document.OfficeSpecificReport.AuthDesg.value == 0) {
		alert("Enter Sanction Authority Designation");
		return false;
	}
	else if(checkbox.length==0){
		alert("Select Employee(s)");
		return false;
	}
	else{
	for(var i=0;i<checkbox.length;i++){
		if(noEL[i]==''){
			alert("Enter No. of Days EL Accrual for Employee ID :"+empid[i]+"  Name: "+empname[i]);
			return false;
		} 
		else if(VERIFIED_DATE[i]==''){
			alert("Enter Last SR Verified Date for Employee ID :"+empid[i]+"  Name: "+empname[i]);
			return false;
		}
//		else if(UPTO_240[i]==''){
//			alert("Enter EL Credit Upto 240 for Employee ID :"+empid[i]+"  Name: "+empname[i]);
//			return false;
//		}
//		else if(OVER_240[i]==''){
//			alert("Enter EL Credit Over 240 for Employee ID :"+empid[i]+"  Name: "+empname[i]);
//			return false;
//		}
		else if(REASON[i]==''){
			alert("Enter Reason For Credit for Employee ID :"+empid[i]+"  Name: "+empname[i]);
			return false;
		}
	}
	}
	return true;
}

function callServer(command, param) {
	var year=document.getElementById('year').value;
	var prono=document.getElementById('prono').value;
	var prodate=document.getElementById('prodate').value;
	var AuthName=document.OfficeSpecificReport.AuthName.value;
	var AuthDesg=document.OfficeSpecificReport.AuthDesg.value;
	var month=document.OfficeSpecificReport.month.value;
	var offid=document.OfficeSpecificReport.offid.value;
//	var Remarks1 = document.OfficeSpecificReport.Remarks.value;
//if(Remarks1=="null")
//		Remarks1="";
	var oldno=document.getElementById('oldno').value;
	var newno=document.getElementById('newno').value;
	//if(newno==0)oldno+__pagination;
	var i=0,j=0,k=0;
    for(j=oldno;(j<checkbox.length && k<newno);j++)
    {k++;
    if(checkbox[j]==false){
       try{var fd=("VERIFIED_DATE"+j).toString();
   		var onj=document.getElementById(fd);
   	VERIFIED_DATE[j]=onj.value;
       }catch(e){
    	   
       }
    }
    }
	var surl='';
	if (command == "Add") {
		var flag = checkNull();
		if (flag) {
			for(i=0;i<checkbox.length;i++){
					surl=surl+'&empids='+empid[i];
				}
//			surl=surl.substring(0, surl.length-1);
//			surl+="&noEL=";
			for(i=0;i<checkbox.length;i++){
					surl=surl+'&noEL='+noEL[i];
				}
			for(i=0;i<checkbox.length;i++){
					surl=surl+'&remarks='+remark[i]+'&VERIFIED_DATE='+VERIFIED_DATE[i]+'&REASON='+REASON[i];
				}
			//surl=surl.substring(0, surl.length-1);
			url = "../../../../hrm_leave_el_accrual_sanc?command=Add" + "&year="
					+ year + "&prono=" + prono + "&prodate=" + prodate +"&AuthName=" + AuthName
					+ "&AuthDesg=" + AuthDesg + "&month=" + month+"&offid="+offid+surl;
			
			//alert(url);
			var req = getTransport();
			req.open("GET", url, true);
			req.onreadystatechange = function() {
				processResponse(req);
			};
			req.send(null);
		}
	} else if (command == "Update") {
		var flag = checkNull();
		if (flag) {
			if (document.getElementById('eid').value == "") {
				alert("Enter Accrual Sanction ID");
			}
			else{
				var sa_id = document.getElementById('eid').value;
				for(i=0;i<checkbox.length;i++){
						surl=surl+'&empids='+empid[i]+'&noEL='+noEL[i]+'&remarks='+remark[i]+'&VERIFIED_DATE='+VERIFIED_DATE[i]+
						'&UPTO_240='+UPTO_240[i]+'&OVER_240='+OVER_240[i]+'&REASON='+REASON[i]+'&NET_UPTO_240='+NET_UPTO_240[i]+'&NET_OVER_240='+NET_OVER_240[i];
					}
				if(surl.length<1)surl=surl+'&empids=&noEL=&remarks=';
			url = "../../../../hrm_leave_el_accrual_sanc?command=Update&sa_id="+sa_id
					+ "&year="+ year + "&prono=" + prono + "&prodate=" + prodate +"&AuthName=" + AuthName
					+ "&AuthDesg=" + AuthDesg + "&month=" + month+"&offid="+offid+surl;
			var req1 = getTransport();
			req1.onreadystatechange = function() {
				processResponse(req1);
			};
			req1.open("GET", url, true);
			req1.send(null);
		}
		}
	}

	else if (command == "Delete") {
		if (document.getElementById('eid').value == "") {
			alert("Enter Accrual Sanction ID");
		}
		else{
			var sa_id = document.getElementById('eid').value;
		url = "../../../../hrm_leave_el_accrual_sanc?command=Delete&sa_id="+sa_id;
		var req = getTransport();
		req.open("GET", url, true);
		req.onreadystatechange = function() {
			processResponse(req);
		};
		req.send(null);
	}
	}
	else if (command == "Get") {
		var sa_id = document.getElementById('eid').value;
		var offid = document.getElementById('offid').value;
		var prelaid1 ;
		//= document.OfficeSpecificReport.loan_id.value;
		if(sa_id.length>0){
		url = "../../../../hrm_leave_el_accrual_sanc?command=Get&sa_id="+sa_id+"&offid="+offid;
		var req1 = getTransport();
		req1.onreadystatechange = function() {
			if (req1.readyState == 4) {
				if (req1.status == 200) {
					response = req1.responseXML
							.getElementsByTagName("response")[0];
					var res = response.getElementsByTagName("status")[0].firstChild.nodeValue;
					if (res == "success") {
						document.OfficeSpecificReport.year.value = response.getElementsByTagName("Year_Of_Accrual")[0].firstChild.nodeValue;
						document.OfficeSpecificReport.month.value = response.getElementsByTagName("Month_Of_Accrual")[0].firstChild.nodeValue;
						document.OfficeSpecificReport.prono.value = response.getElementsByTagName("Sanc_Proc_No")[0].firstChild.nodeValue;
						document.OfficeSpecificReport.AuthName.value = response.getElementsByTagName("Sanc_Authority_Name")[0].firstChild.nodeValue;
						document.OfficeSpecificReport.AuthDesg.value = response.getElementsByTagName("Sanc_Authority_Desig")[0].firstChild.nodeValue;
						document.OfficeSpecificReport.prodate.value = response.getElementsByTagName("Sanc_Proc_Date")[0].firstChild.nodeValue;
						var len = response.getElementsByTagName("Employee_Id").length;

								var Employee_Id;
								var Employee_Name;
								var Designation;
								checkbox=null;
								 empid=null;
								 empname=null;
								 desig=null;
								 noEL=null;
								 remark=null;
								 checkbox=new Array();
								 empid=new Array();
								 empname=new Array();
								 desig=new Array();
								 noEL=new Array();
								 remark=new Array();
								 VERIFIED_DATE=new Array();
								 UPTO_240=new Array();
								 OVER_240=new Array();
								 NET_UPTO_240=new Array();
								 NET_OVER_240=new Array();
								 REASON=new Array();
								 var mm=0;
							for ( var i = 0; i < len; i++) {
								mm++;
								Employee_Id = response.getElementsByTagName("Employee_Id")[i].firstChild.nodeValue;
								Employee_Name = response.getElementsByTagName("Employee_Name")[i].firstChild.nodeValue;
								Designation = response.getElementsByTagName("Designation")[i].firstChild.nodeValue;
								checkbox[i]=false;empid[i]=Employee_Id;empname[i]=Employee_Name;desig[i]=Designation;
								noEL[i]=response.getElementsByTagName("No_Of_El_Credited")[i].firstChild.nodeValue;
								remark[i]=response.getElementsByTagName("Remarks")[i].firstChild.nodeValue;
								if(remark[i]=='null')remark[i]='';
								VERIFIED_DATE[i]=response.getElementsByTagName("LAST_SR_VERIFIED_DATE")[i].firstChild.nodeValue;
								UPTO_240[i]=response.getElementsByTagName("PRE_EL_CREDIT_UPTO_LIMIT")[i].firstChild.nodeValue;
								OVER_240[i]=response.getElementsByTagName("PRE_EL_CREDIT_OVER_LIMIT")[i].firstChild.nodeValue;
								NET_UPTO_240[i]=response.getElementsByTagName("NET_EL_CREDIT_UPTO_LIMIT")[i].firstChild.nodeValue;
								NET_OVER_240[i]=response.getElementsByTagName("NET_EL_CREDIT_OVER_LIMIT")[i].firstChild.nodeValue;
								REASON[i]=response.getElementsByTagName("REASON_FOR_CREDIT")[i].firstChild.nodeValue;
								if(mm==len){
								changepagesize();
								}
							}
						pfid = response.getElementsByTagName("Process_Flow_Id")[0].firstChild.nodeValue;
						if (pfid == 'FR') {
							alert("Accrual Sanction ID Already Validated");
							document.OfficeSpecificReport.CmdAdd.disabled = true;
							document.OfficeSpecificReport.CmdUpdate.disabled = true;
							document.OfficeSpecificReport.CmdDelete.disabled = true;
							document.OfficeSpecificReport.CmdValidate.disabled = true;
						} else {
							document.OfficeSpecificReport.CmdAdd.disabled = true;
							document.OfficeSpecificReport.CmdUpdate.disabled = false;
							document.OfficeSpecificReport.CmdDelete.disabled = false;
							document.OfficeSpecificReport.CmdValidate.disabled = false;
						}
					}
					else {
						alert("Details Not Found for the Specified Accrual Sanction ID");
						clearUpdate();
						document.OfficeSpecificReport.laid.focus();
						return;
					}
				} 
			}

		};
		req1.open("GET", url, true);
		req1.send(null);
		}
	}

	else if (command == "Validate") {
		var flag = checkNull();
		if (flag) {
			if (document.getElementById('eid').value== "") {
				alert("Enter Accrual Sanction ID");
			}
			else{
				var sa_id = document.getElementById('eid').value;
				for(i=0;i<checkbox.length;i++){
						surl=surl+'&empids='+empid[i]+'&noEL='+noEL[i]+'&remarks='+remark[i]+
						'&VERIFIED_DATE='+VERIFIED_DATE[i]+'&UPTO_240='+UPTO_240[i]+'&OVER_240='+OVER_240[i]+'&REASON='+REASON[i]+'&NET_UPTO_240='+NET_UPTO_240[i]+'&NET_OVER_240='+NET_OVER_240[i];
					}
				if(surl.length<1)surl=surl+'&empids='+'&noEL='+'&remarks=';
			url = "../../../../hrm_leave_el_accrual_sanc?command=Validate&sa_id="+sa_id
				+"&year="+ year + "&prono=" + prono + "&prodate=" + prodate +"&AuthName=" + AuthName
				+ "&AuthDesg=" + AuthDesg + "&month=" + month+"&offid="+offid+surl;
			var req = getTransport();
			req.open("GET", url, true);
			req.onreadystatechange = function() {
				processResponse(req);
			};
			req.send(null);
		}
		}
	}
	 else if(command=="Get_emp_config")
     {
		 var off=document.OfficeSpecificReport.offid.value;
         url="../../../../hrm_leave_el_accrual_sanc?command=Get_emp_config&offid="+off;
         seq=0;
         var req=getTransport();
         req.open("GET",url,true); 
         req.onreadystatechange=function()
         {
        	 if(req.readyState==4)
             {
                 if(req.status==200)
                 {   response=req.responseXML.getElementsByTagName("response")[0];
                   		changepagesize();
        				changepage();
                     statusflag=true;
                 }
             }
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
			clearAll();
		//	callServer('Get', 'null');
		} else if (response.getElementsByTagName("command")[0].firstChild.nodeValue == "Validated") {
			alert("Records Validated Successfully");
			//document.OfficeSpecificReport.CmdValidate.disabled = true;
			clearAll();
			//callServer('Get', 'null');
		}
		else if (response.getElementsByTagName("command")[0].firstChild.nodeValue == "delete") {
			alert("Records Deleted Successfully");
			clearAll();
			var tlist = document.getElementById("tblList");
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


var foucs=function(){
	//alert("foucs working");
	vDateType='3';
};

var keypress=function(event){
	//alert("keypress working");
	var key;
	try{
		
		 key=(typeof event!='undefined')?window.event.keyCode:e.keyCode;
	}catch(g)
	{
		//key=(typeof e!='undefined')?window.event.charCode:e.charCode;
	}

	return calins(key,this);
	
};

var dt_validate=function()
{
	


	var dt=document.getElementById(this.id);
	//var frm_ddddd=document.getElementById(this.id).value;
	if (isDate(dt.value)==false){
		//dt.focus();
		dt.value="";
		return false;
	}
};


self.moveTo(0,0);self.resizeTo(screen.availWidth,screen.availHeight);
//start

//alert('hai com js');
var __pagination=5;
//********************  Year Constant Range *****************************
var _Service_Period_Beg_Year=1966;

/*function mouseclick()
{
 if(event.button==2)
 {
   alert('Premission denied to right click');
      return false;
  }
}
window.onmousedown=mouseclick;
window.onmouseclick=mouseclick;
document.onmousedown=mouseclick;
document.onmouseclick=mouseclick;
*/

//***********************disable the right mouse click*****************************

//for temporary purpose it has been commented

var message="Permission denied to right click";

function clickIE4(){
	if (event.button==2){
		alert(message);
		return false;
	}
}

function clickNS4(e){
	if (document.layers||document.getElementById&&!document.all){
		if (e.which==2||e.which==3){
			alert(message);
			return false;
		}
	}
}


//upto these

if (document.layers){
	document.captureEvents(Event.MOUSEDOWN);
	document.onmousedown=clickNS4;
}
else if (document.all&&!document.getElementById){
	document.onmousedown=clickIE4;
}

document.oncontextmenu=new Function("alert(message);return false");
//***********************************************************************************

//****************************disable the content copy**********************
/*function onKeyDown(event) {
// current pressed key
var unicode=event.charCode? event.charCode : event.keyCode;
var pressedKey = String.fromCharCode(unicode).toLowerCase();

if (event.ctrlKey && (unicode == 67 || unicode == 99)) 
{

  // disable key press porcessing
  alert("Permission denied to copy the content");
  typeof event.which == 'undefined' ? event.keyCode == 0 : event.which == 0;

  event.returnValue = false;

  //return false;
}

} 

*/
//********************************************************************************
//*********************  change the cursor *************************************8

/*
function mousewait()
{

	alert('please wait......');
	return false;
	//status="please wait...";
}
function mousewait1()
{

	status= 'please wait......';
	return false;
	//status="please wait...";
}

function startwaiting(frm)
{
	//alert(frm.elements);
	// if( frm.elements!=null)
	{

		for(i=0;i<frm.elements.length;i++)
		{
			if(frm.elements[i]!='undefined' && frm.elements[i]!=null)
				frm.elements[i].style.cursor='wait';
			//document.HRE_EmployeeServiceDetails.elements[i].onmousedown=function(){return false;}
		}
	}
	document.body.style.cursor='wait';

	//document.onmousedown=mousewait;
	//document.onclick=mousewait;
}

function statuswaiting(frm)
{
	//if(frm.elements!='undefined' && frm.elements!=null)
	for(i=0;i<frm.elements.length;i++)
	{
		if(frm.elements[i]!='undefined' && frm.elements[i]!=null)
			frm.elements[i].style.cursor='wait';
		//document.HRE_EmployeeServiceDetails.elements[i].onmousedown=function(){return false;}
	}
	document.body.style.cursor='wait';

	//document.onmousedown=mousewait1;
	//document.onclick=mousewait1;
}


function stopwaiting(frm)
{
	//if( frm.elements!=null)
	for(i=0;i<frm.elements.length;i++)
	{
		if(frm.elements[i]!='undefined' && frm.elements[i]!=null)
			frm.elements[i].style.cursor='default';
	}
	document.body.style.cursor='default';

	document.onmousedown=null;
	document.onclick=null;
	status= '';

}

//********************************************************************************

//This Coding for Date Validation and Checking     
function calins(e,t)
{
	//alert(e.keyCode);
	var unicode =e;
	//alert(unicode);
	//if(unicode !=8)
//	try{
//		 unicode=e.charCode;
//	}catch(s)
//	{
//		unicode=e.keyCode;
//	}

	if (unicode!=8 && unicode !=9 && unicode!=37 && unicode !=39 && unicode !=46  && unicode !=35 && unicode !=36 )
	{
		if(t.value.length==2 || t.value.length==5)
			t.value=t.value + '/';
		if (unicode<48||unicode>57 ) 
			return false; 
	}


}

function checkcurdt(t)
{

	if(t.value.length==0)
		return false;
	if(t.value.length==10  && t.value.indexOf('/',0)==2 && t.value.indexOf('/',3)==5)
	{


		// var c=t.value.replace(/-/g,'/');
		var c=t.value;
		try{
			var f=DateFormat(t,c,event,true,'3');
		}catch(e){
			//exception  start

			t.value=c;
			var sc=t.value.split('/');
			var currenDay =sc[0];
			var currentMonth=sc[1];
			var currentYear=sc[2];
			var dayobj = new Date(currentYear, currentMonth-1, currenDay);
			//alert(currentYear == getCurrentYear()  && currentMonth == getCurrentMonth() && currenDay > getCurrentDay());
			if(parseInt(currentYear) > parseInt(getCurrentYear())  || currentYear<_Service_Period_Beg_Year)
			{

				alert("Entered date should be less than or equal to current date");
				t.value="";
				t.focus();
				return false;
			} 
			else if(currentYear == getCurrentYear())
			{
				if( currentMonth > getCurrentMonth())
				{
					alert("Entered date should be less than or equal to current date");
					t.value="";
					t.focus();
					return false;
				}
				else if( currentMonth == getCurrentMonth())
				{
					if(currenDay > getCurrentDay() )
					{
						alert("Entered date should be less than or equal to current date");
						t.value="";
						t.focus();
						return false;
					}
				}

			}
			else if(dayobj.getMonth()+1!=currentMonth){
				alert("Enter Valid Month");
				t.value="";
				return false;   
			}

			t.value=c;
			if(err!=0)
			{
				t.value="";
				return false;
			}
			return true;


			//exception end

		}
		if( f==true)
		{
			//alert(f);
			//t.value=c.replace(/\//g,'-');
			t.value=c;
			var sc=t.value.split('/');
			var currenDay =sc[0];
			var currentMonth=sc[1];
			var currentYear=sc[2];
			//alert(currentYear == getCurrentYear()  && currentMonth == getCurrentMonth() && currenDay > getCurrentDay());

			if(currentYear > getCurrentYear()  || currentYear<_Service_Period_Beg_Year)
			{

				alert("Entered date should be less than or equal to current date");
				t.value="";
				t.focus();
				return false;
			} 
			else if(currentYear == getCurrentYear())
			{
				if( currentMonth > getCurrentMonth())
				{
					alert("Entered date should be less than or equal to current date");
					t.value="";
					t.focus();
					return false;
				}
				else if( currentMonth == getCurrentMonth())
				{
					if(currenDay > getCurrentDay() )
					{
						alert("Entered date should be less than or equal to current date");
						t.value="";
						t.focus();
						return false;
					}
				}

			}

			t.value=c;

			return true;

		}
		else
		{
			if(err!=0)
			{
				t.value="";
				return false;
			}
		}

	}
	else
	{
		alert('Date format  should be (dd/mm/yyyy)');
		t.value="";
		//t.focus();
		return false;
	}
	//date_compare();
	return true;

}

function checkdt(t)
{
	if(t.value.length==0)
		return false;
	if(t.value.length==10  && t.value.indexOf('/',0)==2 && t.value.indexOf('/',3)==5)
	{


		// var c=t.value.replace(/-/g,'/');
		var c=t.value;
		try{
			var f=DateFormat(t,c,event,true,'3');
		}catch(e){
			//exception  start

			t.value=c;
			var sc=t.value.split('/');
			var currenDay =sc[0];
			var currentMonth=sc[1];
			var currentYear=sc[2];
			//alert(currentYear == getCurrentYear()  && currentMonth == getCurrentMonth() && currenDay > getCurrentDay());
			if(currentYear<1970)
			{

				alert("Entered date should be less than or equal to current date");
				t.value="";
				t.focus();
				return false;
			} 

			t.value=c;
			if(err!=0)
			{
				t.value="";
				return false;
			}
			return true;


			//exception end

		}
		if( f==true)
		{
			//alert(f);
			//t.value=c.replace(/\//g,'-');
			t.value=c;
			var sc=t.value.split('/');
			var currenDay =sc[0];
			var currentMonth=sc[1];
			var currentYear=sc[2];
			//alert(currentYear == getCurrentYear()  && currentMonth == getCurrentMonth() && currenDay > getCurrentDay());

			if(currentYear<_Service_Period_Beg_Year)
			{

				alert("Entered date should be less than or equal to current date");
				t.value="";
				t.focus();
				return false;
			} 

			t.value=c;

			return true;

		}
		else
		{
			if(err!=0)
			{
				t.value="";
				return false;
			}
		}

	}
	else
	{
		alert('Date format  should be (dd/mm/yyyy)');
		t.value="";
		//t.focus();
		return false;
	}

}

function getCurrentYear() {
	var year = new Date().getYear();
	if(year < 1900) year += 1900;
	return year;
}

function getCurrentMonth() {
	return new Date().getMonth() + 1;
} 

function getCurrentDay() {
	return new Date().getDate();
}


*/
