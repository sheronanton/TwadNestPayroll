//alert('detail');

var regionflag=true;
//var regionflag=true;
var circleflag=true;
var divisionflag=true;
var offtypeflag=true;
var auditflag=true;
var labflag=true;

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


function officevisible(r,c,d,o,aud,l)
{
   //alert("inside officevisible");
    
    var rn=document.getElementById("divregion");
    rn.style.display=r;
    var cl=document.getElementById("divcircle");
    cl.style.display=c;
    var dn=document.getElementById("divdivision");
    dn.style.display=d;
    var ot=document.getElementById("divofftype");
    ot.style.display=o;
    //alert(aud);
    var ad1=document.getElementById("divaudit");
    ad1.style.display=aud;
    //alert(document.getElementById("divaudit").style.display);
     var lb=document.getElementById("divlab");
    lb.style.display=l;
    
    var rn=document.getElementById("cmbregion");
    rn.style.display=r;
    var cl=document.getElementById("cmbcircle");
    cl.style.display=c;
    var dn=document.getElementById("cmbdivision");
    dn.style.display=d;
    var ot=document.getElementById("cmbofftype");
    ot.style.display=o;
    var ad=document.getElementById("cmbaudit");
    ad.style.display=aud;
     var lb=document.getElementById("cmblab");
    lb.style.display=l;
}
function Loadspec()
{
//	alert("HAI");

	   var offlevel=document.getElementById("divallofficelevel");
       offlevel.style.display="none";
       if(document.hrm_pay_emp_cps_link_spc.rad_all[0].checked==true)
       {
          var offlevel=document.getElementById("trofficeselection");
          offlevel.style.display="none";
          officevisible('none','none','none','none','none','none');
       }

      
}
function UnloadSp()

{
	 var offlevel=document.getElementById("divallofficelevel");
     offlevel.style.display="";
     document.hrm_pay_emp_cps_link_spc_spc.rad_off[0].checked=true;
   
     if(document.hrm_pay_emp_cps_link_spc.rad_all[0].checked==true)
     {
        var offlevel=document.getElementById("trofficeselection");
        offlevel.style.display="block";
        officevisible('block','block','block','block','block','block');
     }
}

function selectoption2()
{
   //alert("gghf");
    var offlevel=document.getElementById("trofficeselection");
    offlevel.style.display="block";
   // document.getElementById("divallhier").style.display='block';
    
    
    if(document.hrm_pay_emp_cps_link_spc.rad_off[0].checked==true)
    {
       var offlevel=document.getElementById("trofficeselection");
       offlevel.style.display="none";
       officevisible('none','none','none','none','none','none');
    }

  if(document.hrm_pay_emp_cps_link_spc.rad_off[1].checked==true)
  {
   // alert(document.frmValidationSummaryRep.rad_off[1].checked);
    var offlevel=document.getElementById("trofficeselection");
    offlevel.style.display="block";
    //document.getElementById("divallhier").style.display='block';
    
     officevisible('block','none','none','none','none','none');
  }
  
  else if(document.hrm_pay_emp_cps_link_spc.rad_off[2].checked==true)
  {
   // alert(document.frmValidationSummaryRep.rad_off[2].checked);
     var offlevel=document.getElementById("trofficeselection");
    offlevel.style.display="block";
    //document.getElementById("divallhier").style.display='block';
  
     officevisible('block','block','none','none','none','none');
  }
  
  else if(document.hrm_pay_emp_cps_link_spc.rad_off[3].checked==true)
  {
     var offlevel=document.getElementById("trofficeselection");
    offlevel.style.display="block";
    //document.getElementById("divallhier").style.display='block';
  
    officevisible('block','block','block','block','none','none');
  }
  else if(document.hrm_pay_emp_cps_link_spc.rad_off[4].checked==true)
  {
     var offlevel=document.getElementById("trofficeselection");
    offlevel.style.display="block";
    //document.getElementById("divallhier").style.display='block';
  
    officevisible('block','none','none','none','block','none');
       var divallhier=document.getElementById("divallhier");
     divallhier.style.display="none";  
  }
  else if(document.hrm_pay_emp_cps_link_spc.rad_off[5].checked==true)
  {
     var offlevel=document.getElementById("trofficeselection");
    offlevel.style.display="block";
    //document.getElementById("divallhier").style.display='block';
  
    officevisible('block','block','none','none','none','block');
       var divallhier=document.getElementById("divallhier");
     divallhier.style.display="none";  
  }
  
  
  document.hrm_pay_emp_cps_link_spc.cmbcircle.disabled=true;
   // document.frmValidationSummaryRep.cmbofftype.disabled=true;
    document.hrm_pay_emp_cps_link_spc.cmbdivision.disabled=true;
    document.hrm_pay_emp_cps_link_spc.cmbaudit.disabled=true;
     document.hrm_pay_emp_cps_link_spc.cmblab.disabled=true;
    
    var iframe=document.getElementById("diviframeregion");
    iframe.style.visibility='hidden';
    var iframe=document.getElementById("diviframecircle");
    iframe.style.visibility='hidden';
    var iframe=document.getElementById("diviframeofftype");
    iframe.style.visibility='hidden';
    var iframe=document.getElementById("diviframedivision");
    iframe.style.visibility='hidden';
    var iframe=document.getElementById("diviframeaudit");
    iframe.style.visibility='hidden';
    var iframe=document.getElementById("diviframelab");
    iframe.style.visibility='hidden';
    
    
    regionflag=true;
    circleflag=true;
    offtypeflag=true;
    divisionflag=true;
    auditflag=true;
    labflag=true;
   

}


var s=0;
var hier=true;
var level=true;
var city=true;
var  other=true;

  
function getRegion()
    {
	//alert("fg");
       // alert(regionflag);
              
        
        if(regionflag==true)
        {
               
                 var iframe=document.getElementById("diviframeregion");
                 iframe.style.visibility='visible';
                 iframe.focus();
               // return;
        }
       
    
         
         var url="../../../../EmpValidationDetailServ_New_Interface?OLevel=region" ;
        //alert(url);
                
        document.hrm_pay_emp_cps_link_spc.cmbregion.focus();
        var req=getTransport();
        req.open("GET",url,true);        
        req.onreadystatechange=function()
        {
            //requesthandle(req);
            if(req.readyState==4)
            { 
                  if(req.status==200)
                  {  
                   // alert(req.responseText);
                 
                 
                  
                    var iframe=document.getElementById("diviframeregion");
                    iframe.style.visibility='visible';
                    iframe.focus();
                   // alert(navigator.appName);
                   // alert(navigator.appName.indexOf('Microsoft'));
                   
                  
                    if(navigator.appName.indexOf('Microsoft')!=-1)
                        iframe.innerHTML=req.responseText;
                    else
                        iframe.innerText=req.responseText;
                    iframe.innerHTML=req.responseText;
                   
                  document.hrm_pay_emp_cps_link_spc.cmbcircle.disabled=false;
                  document.hrm_pay_emp_cps_link_spc.cmbaudit.disabled=false;
                   var iframe=document.getElementById("diviframecircle");
                            iframe.style.visibility='hidden';
                   var iframe=document.getElementById("diviframedivision");
                            iframe.style.visibility='hidden';
                   var iframe=document.getElementById("diviframeaudit");
                            iframe.style.visibility='hidden';
                   
                   regionflag=true;
                  }
            }
        }
        req.send(null);
    }
    
    
function getCircle(cir)
{
     // alert("inside getcircle");
        
       var region="";
     //   var type=document.frmValidationSummaryRep.cmbolevel.options[document.frmValidationSummaryRep.cmbolevel.selectedIndex].value;
     
      
    
      //if(document.frmValidationSummaryRep.chkregion)
      //{
      
         // alert(document.frmValidationSummaryRep.chkregion);
           
               if(document.hrm_pay_emp_cps_link_spc.chkregion.length > 0)
              {
              
                // alert(document.frmValidationSummaryRep.chkregion.length);
             
                            for(i=0;i<document.hrm_pay_emp_cps_link_spc.chkregion.length;i++)
                            {
                              //  alert("document.frmValidationSummaryRep.chkregion[i].checked..."+document.frmValidationSummaryRep.chkregion[i].checked);
                                    if(document.hrm_pay_emp_cps_link_spc.chkregion[i].checked==true)
                                            region= region+document.hrm_pay_emp_cps_link_spc.chkregion[i].value +",";
                                            
                                         //   alert("region..."+region);
                                    
                            }
                            
                            if(region!="")
                            {
                              // alert("inside 1");
                                 if(circleflag==true && cir=='null')
                                {
                                  //     alert("inside 2");
                                         var iframe=document.getElementById("diviframecircle");
                                            iframe.style.visibility='visible';
                                          iframe.focus();
                                           document.hrm_pay_emp_cps_link_spc.cmbdivision.disabled=false;
                                           document.hrm_pay_emp_cps_link_spc.cmblab.disabled=false;
                                      //  return;
                                }
                                region=region.substring(0,region.length-1);
                               // alert("region1..."+region);
                                //var url="../../../../../../ListofEmpValidationSummaryServ.rep?OLevel=circle&regions="+region;
                                
                                var url="../../../../EmployeeDetailReport_idServ_New_Interface?OLevel=circle&regions="+region;
                             //   alert(url);
                              // document.frmValidationSummaryRep.cmbregion.focus();
                                var req=getTransport();
                                req.open("GET",url,true);        
                                req.onreadystatechange=function()
                                {
                                    //requesthandle(req);
                                    if(req.readyState==4)
                                    { 
                                          if(req.status==200)
                                          {  
                              //             alert("success");
                                         //  var iframe=document.getElementById("diviframecircle");
                                            // if((type=='CL' || type=='DN') && cir=='null' )
                                            if(circleflag==true && cir=='null')
                                            {
                                         //   alert("see these");
                                            var iframe=document.getElementById("diviframecircle");
                                            iframe.style.visibility='visible';
                                            iframe.focus();
                                            
                                            if(navigator.appName.indexOf('Microsoft')!=-1)
                                              iframe.innerHTML=req.responseText;
                                              else
                                              iframe.innerText=req.responseText;
                                            iframe.innerHTML=req.responseText;
                                            document.hrm_pay_emp_cps_link_spc.cmbdivision.disabled=false;
                                              var iframe=document.getElementById("diviframedivision");
                                             iframe.style.visibility='hidden';
                                            
                                            
                                            }
                                             iframe.innerHTML=req.responseText;
                                             
                                         //    alert(iframe.innerHTML);
                                             /*
                                             if(navigator.appName.indexOf('Microsoft')!=-1)
                                              iframe.innerHTML=req.responseText;
                                              else
                                              iframe.innerText=req.responseText;
                                              */
                                             circleflag=true;
                                            
                                          }
                                    }
                                }
                                req.send(null);
                            }
                            else
                            {
                                var iframe=document.getElementById("diviframecircle");
                                iframe.style.visibility='hidden';
                                document.hrm_pay_emp_cps_link_spc.cmbdivision.disabled=false;
                                document.hrm_pay_emp_cps_link_spc.cmbcircle.focus();
                                alert('Please Select a Region');
                            }
            }
            else
            {
            
                             if(document.hrm_pay_emp_cps_link_spc.chkregion.checked==true)
                             {
                                            region= document.hrm_pay_emp_cps_link_spc.chkregion.value ;
                                    
                                    
                                         if(circleflag==true && cir=='null')
                                        {
                                               
                                                 var iframe=document.getElementById("diviframecircle");
                                                    iframe.style.visibility='visible';
                                                  iframe.focus();
                                                   document.hrm_pay_emp_cps_link_spc.cmbdivision.disabled=false;
                                                   document.hrm_pay_emp_cps_link_spc.cmblab.disabled=false;
                                               // return;
                                        }
                                       // region=region.substring(0,region.length-1);
                                       // var url="../../../../../../ListofEmpValidationSummaryServ.rep?OLevel=circle&regions="+region;
                                        
                                        var url="../../../../EmployeeDetailReport_idServ_New_Interface?OLevel=circle&regions="+region;
                                        
                                      // document.frmValidationSummaryRep.cmbregion.focus();
                                        var req=getTransport();
                                        req.open("GET",url,true);        
                                        req.onreadystatechange=function()
                                        {
                                            //requesthandle(req);
                                            if(req.readyState==4)
                                            { 
                                                  if(req.status==200)
                                                  {  
                                                   var iframe=document.getElementById("diviframecircle");
                                                   if(navigator.appName.indexOf('Microsoft')!=-1)
                                                       iframe.innerHTML=req.responseText;
                                                         else
                                                       iframe.innerText=req.responseText;
                                                   iframe.innerHTML=req.responseText;
                                                    // if((type=='CL' || type=='DN') && cir=='null' )
                                                    if(cir=='null')
                                                    {
                                                    
                                                    iframe.style.visibility='visible';
                                                    iframe.focus();
                                                    
                                                    document.hrm_pay_emp_cps_link_spc.cmbdivision.disabled=false;
                                                      var iframe=document.getElementById("diviframedivision");
                                                     iframe.style.visibility='hidden';
                                                    
                                                    
                                                    }
                                                     iframe.innerHTML=req.responseText;
                                                     
                                            //         alert(iframe.innerHTML);
                                                     /*
                                                     if(navigator.appName.indexOf('Microsoft')!=-1)
                                                       iframe.innerHTML=req.responseText;
                                                         else
                                                       iframe.innerText=req.responseText;
                                                       */
                                                     circleflag=true;
                                                    
                                                  }
                                            }
                                        }
                                        req.send(null);
                            }
                            else
                            {
                               
                            
                                var iframe=document.getElementById("diviframecircle");
                                iframe.style.visibility='hidden';
                                document.hrm_pay_emp_cps_link_spc.cmbdivision.disabled=false;
                                document.hrm_pay_emp_cps_link_spc.cmblab.disabled=false;
                                document.hrm_pay_emp_cps_link_spc.cmbcircle.focus();
                                alert('Please Select a Region');
                            }

            
            
            
            
            }
            
     // }
      
   
}


function getDivision(div)
{
        
      //alert('division');
       var region="";
       var circle="";
       var offtype="";
//      if(document.frmValidationSummaryRep.chkregion)
//      {
//         region=document.frmValidationSummaryRep.chkregion.value;
//         region+=",";
//         }   
         
         if(document.hrm_pay_emp_cps_link_spc.chkregion.length>0)
              {
                   for(i=0;i<document.hrm_pay_emp_cps_link_spc.chkregion.length;i++)
                            {
                            //  alert(document.frmValidationSummaryRep.chkregion[i].value);
                                    if(document.hrm_pay_emp_cps_link_spc.chkregion[i].checked==true)
                                            region= region+document.hrm_pay_emp_cps_link_spc.chkregion[i].value +",";
                                          // alert('region...'+region);
                                         
                                    
                            }
                 }
                 else
                 {
                        region=document.hrm_pay_emp_cps_link_spc.chkregion.value;
                        region+=",";
                 }
     
       if(document.hrm_pay_emp_cps_link_spc.chkofftype)
       {
               
         if(document.hrm_pay_emp_cps_link_spc.chkofftype.length)
         {
                    
                  for(i=0;i<document.hrm_pay_emp_cps_link_spc.chkofftype.length;i++)
                  {
                    if(document.hrm_pay_emp_cps_link_spc.chkofftype[i].checked==true)
                     offtype= offtype+"'"+document.hrm_pay_emp_cps_link_spc.chkofftype[i].value+"'"+",";            
                                      
                  }
               
         }
       }
       
      if(document.hrm_pay_emp_cps_link_spc.chkcircle)
      {
      //alert("hello");
            if(document.hrm_pay_emp_cps_link_spc.chkcircle.length)
            {
         //alert("hello1");   
                            for(i=0;i<document.hrm_pay_emp_cps_link_spc.chkcircle.length;i++)
                            {
                                    if(document.hrm_pay_emp_cps_link_spc.chkcircle[i].checked==true)
                                            circle= circle+document.hrm_pay_emp_cps_link_spc.chkcircle[i].value +",";
                                  
                            }
                            
                            
              
         }                  
         if(divisionflag==true && div=='null')
        {
           
               
                 var iframe=document.getElementById("diviframedivision");
                    iframe.style.visibility='visible';
                    iframe.focus();
               // return;
        }
            if(circle!='');  
              circle=circle.substring(0,circle.length-1);
            
            offtype=offtype.substring(0,offtype.length-1);
            region=region.substring(0,region.length-1);
                            
          var url="../../../../EmpValidationSummaryServ_New_Interface?OLevel=division&circles="+circle+"&offtype="+offtype+"&regions="+region;
          //alert("url"+url);
                                var req=getTransport();
                                req.open("GET",url,true);        
                                req.onreadystatechange=function()
                                {
                                    //requesthandle(req);
                                    if(req.readyState==4)
                                    { 
                                          if(req.status==200)
                                          { 
                                           // alert("success");
                                            var iframe=document.getElementById("diviframedivision");
                                            
                                            //var type=document.hrm_pay_emp_cps_link_spc.cmbolevel.options[document.hrm_pay_emp_cps_link_spc.cmbolevel.selectedIndex].value;
                                            if(div=='null')
                                            {
                                            //alert("visible");
                                            iframe.style.visibility='visible';
                                            iframe.focus();
                                            }
                                            if(navigator.appName.indexOf('Microsoft')!=-1)
                                              iframe.innerHTML=req.responseText;
                                              else
                                              iframe.innerText=req.responseText;
                                            iframe.innerHTML=req.responseText;
                                             // alert(req.responseText);
                                            // iframe.innerHTML=req.responseText;
                                             
                                           divisionflag=true;  
                                          }
                                    }
                                }
                                req.send(null);
               }
                else
                {
                
                                 
                                      offtype=offtype.substring(0,offtype.length-1);
                                      region=region.substring(0,region.length-1);
                                      circle=null; 
                                      var url="../../../../EmpValidationSummaryServ_New_Interface?OLevel=division&regions="+region+"&offtype="+offtype+"&circles="+"nocircle";
                                       // alert(url);
                                      // document.hrm_pay_emp_cps_link_spc.cmbregion.focus();
                                        var req=getTransport();
                                        req.open("GET",url,true);        
                                        req.onreadystatechange=function()
                                        {
                                            //requesthandle(req);
                                            if(req.readyState==4)
                                            { 
                                                  if(req.status==200)
                                                  { 
                                                    var iframe=document.getElementById("diviframedivision");
                                                    //var type=document.hrm_pay_emp_cps_link_spc.cmbolevel.options[document.hrm_pay_emp_cps_link_spc.cmbolevel.selectedIndex].value;
                                                    if(div=='null')
                                                    {
                                                    
                                                    iframe.style.visibility='visible';
                                                    iframe.focus();
                                                    }
                                                    if(navigator.appName.indexOf('Microsoft')!=-1)
                                              iframe.innerHTML=req.responseText;
                                              else
                                              iframe.innerText=req.responseText;
                                                    iframe.innerHTML=req.responseText;
                                                     //iframe.innerHTML=req.responseText;
                                                     
                                                   divisionflag=true;  
                                                  }
                                            }
                                        }
                                        req.send(null);
                            }
                           
}

function regionclose()
{
    
    var iframe=document.getElementById("diviframeregion");
    iframe.style.visibility='hidden';
  
}

function offtypeclose()
{
    
    var iframe=document.getElementById("diviframeofftype");
    iframe.style.visibility='hidden';
  
}


function regionselectAll()
{

   if(document.hrm_pay_emp_cps_link_spc.chkregion)
      {
      
            
            for(i=0;i<document.hrm_pay_emp_cps_link_spc.chkregion.length;i++)
            {
                    document.hrm_pay_emp_cps_link_spc.chkregion[i].checked=true;
                    
            }
             //regiononchange();
        }
}


function offtypeselectAll()
{

   if(document.hrm_pay_emp_cps_link_spc.chkofftype)
      {
      
            
            for(i=0;i<document.hrm_pay_emp_cps_link_spc.chkofftype.length;i++)
            {
                    document.hrm_pay_emp_cps_link_spc.chkofftype[i].checked=true;
                    
            }
             oftypeonchange();
        }
}


function circleclose()
{
    
    var iframe=document.getElementById("diviframecircle");
    iframe.style.visibility='hidden';
  
}


function circleselectAll()
{
    if(document.hrm_pay_emp_cps_link_spc.chkcircle)
      {
      
            for(i=0;i<document.hrm_pay_emp_cps_link_spc.chkcircle.length;i++)
            {
                    document.hrm_pay_emp_cps_link_spc.chkcircle[i].checked=true;
                    
            }
           // circleonchange();
        }
}

function divisionclose()
{
    
    var iframe=document.getElementById("diviframedivision");
    iframe.style.visibility='hidden';
  
}

function oftypeonchange()
{

     if(document.hrm_pay_emp_cps_link_spc.rad_off[3].checked)
     {
       getDivision('division');
     }
     /*
     var type=document.hrm_pay_emp_cps_link_spc.cmbolevel.options[document.hrm_pay_emp_cps_link_spc.cmbolevel.selectedIndex].value;
   circlefalg=false;
    if(type=='CL' || type=='DN')
    {
        getCircle('circle');
    }
   */
}

function auditselectAll()
{
    if(document.hrm_pay_emp_cps_link_spc.chkaudit)
      {
      
            for(i=0;i<document.hrm_pay_emp_cps_link_spc.chkaudit.length;i++)
            {
                    document.hrm_pay_emp_cps_link_spc.chkaudit[i].checked=true;
                    
            }
           // circleonchange();
        }
}

function auditclose()
{
    
    var iframe=document.getElementById("diviframeaudit");
    iframe.style.visibility='hidden';
  
}

function labselectAll()
{
    if(document.hrm_pay_emp_cps_link_spc.chklab)
      {
      
            for(i=0;i<document.hrm_pay_emp_cps_link_spc.chklab.length;i++)
            {
                    document.hrm_pay_emp_cps_link_spc.chklab[i].checked=true;
                    
            }
           // circleonchange();
        }
}

function labclose()
{
    var iframe=document.getElementById("diviframelab");
    iframe.style.visibility='hidden';
}

function nulcheck()
{
	if(document.hrm_pay_emp_cps_link_spc.rad_off[0].checked==false && document.hrm_pay_emp_cps_link_spc.rad_off[1].checked==false && document.hrm_pay_emp_cps_link_spc.rad_off[2].checked==false&& document.hrm_pay_emp_cps_link_spc.rad_off[3].checked==false&& document.hrm_pay_emp_cps_link_spc.rad_off[4].checked==false&& document.hrm_pay_emp_cps_link_spc.rad_off[5].checked==false)
	{
	alert("please Select  of Office Jurisdiction");
	return false;
	}
return true;	
}
function frmsubmit()
{
	
	if(document.hrm_pay_emp_cps_link_spc.rad_all[0].checked)
	{
		var url="../../../../hrm_pay_emp_cps_link_Report?OLevel=submit";
		
		 // alert("if part-->");
		 document.hrm_pay_emp_cps_link_spc.action="../../../../hrm_pay_emp_cps_link_Report";
		    document.hrm_pay_emp_cps_link_spc.submit();
	}
	
		else if(document.hrm_pay_emp_cps_link_spc.rad_all[1].checked==true)
		{
			
			var  valid=nulcheck();
			
			if(valid==true)
			{
		  
  
    
        var url="../../../../hrm_pay_emp_cps_link_Report?OLevel=submit";
        
                             
                         if(document.hrm_pay_emp_cps_link_spc.rad_off[1].checked)    
                          //  if(type=='RN')
                            {
                             // alert("inside region");
                            ////////
                            var region="";
                            if(document.hrm_pay_emp_cps_link_spc.chkregion)
                              {
                              
                                        if(document.hrm_pay_emp_cps_link_spc.chkregion.length)
                                        {
                                                  for(i=0;i<document.hrm_pay_emp_cps_link_spc.chkregion.length;i++)
                                                    {
                                                            if(document.hrm_pay_emp_cps_link_spc.chkregion[i].checked==true)
                                                              region= region+document.hrm_pay_emp_cps_link_spc.chkregion[i].value +",";
                                                               
                                                            
                                                    }
                                                    if(region!="")
                                                    {
                                                        region=region.substring(0,region.length-1);
                                                         url=url+"&officeselected="+region;
                                                        // alert(url);
                                                         document.hrm_pay_emp_cps_link_spc.officeselected.value=region;
                                                         //alert(document.hrm_pay_emp_cps_link_spc.officeselected.value);
                                                    }
                                                    else
                                                    {
                                                           alert('Select the Region.');
                                                            document.hrm_pay_emp_cps_link_spc.cmbregion[0].focus(); 
                                                            return;
                                                    }
                                            
                                        }
                                        else{
                                           
                                                if(document.hrm_pay_emp_cps_link_spc.chkregion.checked==true)
                                                {
                                                            region= document.hrm_pay_emp_cps_link_spc.chkregion.value ;
                                                            document.hrm_pay_emp_cps_link_spc.officeselected.value=region;
                                                }
                                                 else
                                                    {
                                                           alert('Select the Region..');
                                                            document.hrm_pay_emp_cps_link_spc.cmbregion.focus(); 
                                                            return;
                                                    }
                                                     //alert(region);
                                                            
                                        }
                                }
                                 else
                                {
                                       alert('Select the Region...');
                                        document.hrm_pay_emp_cps_link_spc.cmbregion.focus(); 
                                        return ;
                                }    
                            ////
                            
                            }
                            
                          else if(document.hrm_pay_emp_cps_link_spc.rad_off[2].checked) 
                            
                            //else if(type=='CL')
                            {
                            
                            ////////
                            var circle="";
                            if(document.hrm_pay_emp_cps_link_spc.chkcircle)
                              {
                              
                                       if(document.hrm_pay_emp_cps_link_spc.chkcircle.length )
                                        {
                                                
                                                    for(i=0;i<document.hrm_pay_emp_cps_link_spc.chkcircle.length;i++)
                                                    {
                                                            if(document.hrm_pay_emp_cps_link_spc.chkcircle[i].checked==true)
                                                                    circle= circle+document.hrm_pay_emp_cps_link_spc.chkcircle[i].value +",";
                                                                    // alert(circle);  
                                                    }
                                                    if(circle!="")
                                                    {
                                                        circle=circle.substring(0,circle.length-1);
                                                         url=url+"&officeselected="+circle;
                                                         document.hrm_pay_emp_cps_link_spc.officeselected.value=circle;
                                                    }
                                                    else
                                                    {
                                                           alert('Select the Circle.');
                                                            document.hrm_pay_emp_cps_link_spc.cmbcircle.focus(); 
                                                             return;
                                                    }
                                        }
                                        else{
                                          
                                                if(document.hrm_pay_emp_cps_link_spc.chkcircle.checked==true)
                                                {
                                                            circle= document.hrm_pay_emp_cps_link_spc.chkcircle.value ;
                                                            document.hrm_pay_emp_cps_link_spc.officeselected.value=circle;
                                                           // alert(circle);
                                                }
                                                 else
                                                    {
                                                           alert('Select the Circle..');
                                                            document.hrm_pay_emp_cps_link_spc.cmbcircle.focus(); 
                                                            return;
                                                    }
                                                     //alert(region);
                                                            
                                        }
                                }
                                else
                                {
                                       alert('Select the Circle...');
                                       try{
                                        document.hrm_pay_emp_cps_link_spc.cmbcircle.focus(); 
                                        }
                                        catch(e){
                                        document.hrm_pay_emp_cps_link_spc.cmbregion.focus(); 
                                        }
                                         return;
                                }
                                    
                            ////
                            
                            }
                            
                           else if(document.hrm_pay_emp_cps_link_spc.rad_off[3].checked) 
                           // else  if(type=='DN')
                            {
                           
                            ////////
                            var division="";
                            if(document.hrm_pay_emp_cps_link_spc.chkdivision)
                              {
                             //alert(document.hrm_pay_emp_cps_link_spc.chkregion.length);
                                     if(document.hrm_pay_emp_cps_link_spc.chkdivision.length )
                                        {
                                        
                                        
                                                for(i=0;i<document.hrm_pay_emp_cps_link_spc.chkdivision.length;i++)
                                                {
                                                        if(document.hrm_pay_emp_cps_link_spc.chkdivision[i].checked==true)
                                                                division= division+document.hrm_pay_emp_cps_link_spc.chkdivision[i].value +",";
                                                        
                                                }
                                                
                                                if(division!="")
                                                {
                                                    division=division.substring(0,division.length-1);
                                                     url=url+"&officeselected="+division;
                                                     document.hrm_pay_emp_cps_link_spc.officeselected.value=division;
                                                     
                                                }
                                                else
                                                {
                                                       alert('Select the Division.');
                                                        document.hrm_pay_emp_cps_link_spc.cmbdivision.focus(); 
                                                         return;
                                                }
                                        }
                                        else
                                        {
                                                if(document.hrm_pay_emp_cps_link_spc.chkdivision.checked==true)
                                                {
                                                                division= document.hrm_pay_emp_cps_link_spc.chkdivision.value;
                                                                    //division=division.substring(0,division.length-1);
                                                                 url=url+"&officeselected="+division;
                                                                 document.hrm_pay_emp_cps_link_spc.officeselected.value=division;
                                                                 
                                                }
                                                else
                                                {
                                                       alert('Select the Division..');
                                                        document.hrm_pay_emp_cps_link_spc.cmbdivision.focus(); 
                                                         return;
                                                }
                                        
                                        
                                        }
                                }
                                 else
                                {
                                       alert('Select the Division...');
                                       try{
                                        document.hrm_pay_emp_cps_link_spc.cmbdivision.focus(); 
                                        }catch(e)
                                        {
                                        try{
                                        document.hrm_pay_emp_cps_link_spc.cmbcircle.focus(); 
                                        }
                                        catch(e){
                                        document.hrm_pay_emp_cps_link_spc.cmbregion.focus(); 
                                        }
                                        }
                                         return;
                                }
                                    
                            ////
                            
                            }
                          else if(document.hrm_pay_emp_cps_link_spc.rad_off[4].checked) 
                            
                            //else if(type=='CL')
                            {
                            
                            ////////
                            var audit="";
                            if(document.hrm_pay_emp_cps_link_spc.chkaudit)
                              {
                              
                                       if(document.hrm_pay_emp_cps_link_spc.chkaudit.length )
                                        {
                                                
                                                    for(i=0;i<document.hrm_pay_emp_cps_link_spc.chkaudit.length;i++)
                                                    {
                                                            if(document.hrm_pay_emp_cps_link_spc.chkaudit[i].checked==true)
                                                                    audit= audit+document.hrm_pay_emp_cps_link_spc.chkaudit[i].value +",";
                                                                    // alert(circle);  
                                                    }
                                                    if(audit!="")
                                                    {
                                                        audit=audit.substring(0,audit.length-1);
                                                         url=url+"&officeselected="+audit;
                                                         document.hrm_pay_emp_cps_link_spc.officeselected.value=audit;
                                                    }
                                                    else
                                                    {
                                                           alert('Select the Circle.');
                                                            document.hrm_pay_emp_cps_link_spc.cmbaudit.focus(); 
                                                             return;
                                                    }
                                        }
                                        else{
                                          
                                                if(document.hrm_pay_emp_cps_link_spc.chkaudit.checked==true)
                                                {
                                                            circle= document.hrm_pay_emp_cps_link_spc.chkaudit.value ;
                                                            document.hrm_pay_emp_cps_link_spc.officeselected.value=audit;
                                                           // alert(circle);
                                                }
                                                 else
                                                    {
                                                           alert('Select the Audit..');
                                                            document.hrm_pay_emp_cps_link_spc.cmbaudit.focus(); 
                                                            return;
                                                    }
                                                     //alert(region);
                                                            
                                        }
                                }
                                else
                                {
                                       alert('Select the Audit...');
                                       try{
                                        document.hrm_pay_emp_cps_link_spc.cmbaudit.focus(); 
                                        }
                                        catch(e){
                                        document.hrm_pay_emp_cps_link_spc.cmbregion.focus(); 
                                        }
                                         return;
                                }
                                    
                            ////
                            
                            }
                        
                         else if(document.hrm_pay_emp_cps_link_spc.rad_off[5].checked) 
                           // else  if(type=='DN')
                            {
                           
                            ////////
                            var lab="";
                            if(document.hrm_pay_emp_cps_link_spc.chklab)
                              {
                             //alert(document.hrm_pay_emp_cps_link_spc.chkregion.length);
                                     if(document.hrm_pay_emp_cps_link_spc.chklab.length )
                                        {
                                        
                                        
                                                for(i=0;i<document.hrm_pay_emp_cps_link_spc.chklab.length;i++)
                                                {
                                                        if(document.hrm_pay_emp_cps_link_spc.chklab[i].checked==true)
                                                                lab= lab+document.hrm_pay_emp_cps_link_spc.chklab[i].value +",";
                                                        
                                                }
                                                
                                                if(lab!="")
                                                {
                                                    lab=lab.substring(0,lab.length-1);
                                                     url=url+"&officeselected="+lab;
                                                     document.hrm_pay_emp_cps_link_spc.officeselected.value=lab;
                                                     
                                                }
                                                else
                                                {
                                                       alert('Select the lab.');
                                                        document.hrm_pay_emp_cps_link_spc.cmblab.focus(); 
                                                         return;
                                                }
                                        }
                                        else
                                        {
                                                if(document.hrm_pay_emp_cps_link_spc.chklab.checked==true)
                                                {
                                                                lab= document.hrm_pay_emp_cps_link_spc.chkdivision.value;
                                                                    //lab=lab.substring(0,lab.length-1);
                                                                 url=url+"&officeselected="+lab;
                                                                 document.hrm_pay_emp_cps_link_spc.officeselected.value=lab;
                                                                 
                                                }
                                                else
                                                {
                                                       alert('Select the lab..');
                                                        document.hrm_pay_emp_cps_link_spc.cmblab.focus(); 
                                                         return;
                                                }
                                        
                                        
                                        }
                                }
                                 else
                                {
                                       alert('Select the lab...');
                                       try{
                                        document.hrm_pay_emp_cps_link_spc.cmblab.focus(); 
                                        }catch(e)
                                        {
                                        try{
                                        document.hrm_pay_emp_cps_link_spc.cmbcircle.focus(); 
                                        }
                                        catch(e){
                                        document.hrm_pay_emp_cps_link_spc.cmbregion.focus(); 
                                        }
                                        }
                                         return;
                                }
                                    
                            ////
                            
                            }
                    //}
                        
                    
               // }
       // }
       
      
        //select the output type
        if(document.hrm_pay_emp_cps_link_spc.optoutputtype[0].checked==true)
        {
                url=url+"&outputtype=pdf";
                document.hrm_pay_emp_cps_link_spc.outputtype.value='pdf';
        }
        else if(document.hrm_pay_emp_cps_link_spc.optoutputtype[1].checked==true)
        {
                url=url+"&outputtype=excel";
                document.hrm_pay_emp_cps_link_spc.outputtype.value='excel';
        }
        else if(document.hrm_pay_emp_cps_link_spc.optoutputtype[2].checked==true)
        {
                url=url+"&outputtype=html";
                 document.hrm_pay_emp_cps_link_spc.outputtype.value='html';
        }
        document.hrm_pay_emp_cps_link_spc.action="../../../../hrm_pay_emp_cps_link_Report";
        document.hrm_pay_emp_cps_link_spc.submit();
	}
}  
  // alert(url);
    
   
   /* var req=getTransport();
    req.open("POST",url,false);  
    req.send(null);*/

}

function getofftype()
    {
      //  alert(regionflag);
           //alert("inside office type");   
        
        if(offtypeflag==true)
        {
               
                 var iframe=document.getElementById("diviframeofftype");
                 iframe.style.visibility='visible';
                 iframe.focus();
               // return;
        }
       // var type=document.hrm_pay_emp_cps_link_spc.cmbolevel.options[document.hrm_pay_emp_cps_link_spc.cmbolevel.selectedIndex].value;
    
         //var url="../../../../../../ListofEmpValidationSummaryServ.rep?OLevel=region" ;
         var url="../../../../EmployeeDetailReport_idServ_New_Interface?OLevel=offtype" ;
         //alert(url);
                
        document.hrm_pay_emp_cps_link_spc.cmbofftype.focus();
        var req=getTransport();
        req.open("GET",url,true);        
        req.onreadystatechange=function()
        {
            //requesthandle(req);
            if(req.readyState==4)
            { 
                  if(req.status==200)
                  {  
                   // alert(req.responseText);
                 
                 // document.frames("iframregion").document.body.innerHTML=req.responseText;
                  //(document.frames("iframregion").document.body.innerText);
                    var iframe=document.getElementById("diviframeofftype");
                    iframe.style.visibility='visible';
                    iframe.focus();
                   // alert(navigator.appName);
                   // alert(navigator.appName.indexOf('Microsoft'));
                   
                  
                    if(navigator.appName.indexOf('Microsoft')!=-1)
                        iframe.innerHTML=req.responseText;
                    else
                        iframe.innerText=req.responseText;
                    iframe.innerHTML=req.responseText;
                   /*
                  document.hrm_pay_emp_cps_link_spc.cmbcircle.disabled=false;
                   var iframe=document.getElementById("diviframecircle");
                            iframe.style.visibility='hidden';
                   var iframe=document.getElementById("diviframedivision");
                            iframe.style.visibility='hidden';
                   */
                   offtypeflag=true;
                  }
            }
        }
        req.send(null);
    }
    

function divisionselectAll()
{

   if(document.hrm_pay_emp_cps_link_spc.chkdivision)
      {
      
            
            for(i=0;i<document.hrm_pay_emp_cps_link_spc.chkdivision.length;i++)
            {
                    document.hrm_pay_emp_cps_link_spc.chkdivision[i].checked=true;
                    
            }
             //regiononchange();
        }
}

function getAudit(aud)
{
       var region="";
                if(document.hrm_pay_emp_cps_link_spc.chkregion.length > 0)
                {
                            for(i=0;i<document.hrm_pay_emp_cps_link_spc.chkregion.length;i++)
                            {
                                    if(document.hrm_pay_emp_cps_link_spc.chkregion[i].checked==true)
                                            region= region+document.hrm_pay_emp_cps_link_spc.chkregion[i].value +",";
                            }
                            
                            if(region!="")
                            {
                                 if(auditflag==true && aud=='null')
                                {
                                         var iframe=document.getElementById("diviframeaudit");
                                         iframe.style.visibility='visible';
                                         iframe.focus();
                                         document.hrm_pay_emp_cps_link_spc.cmbdivision.disabled=false;
                                         document.hrm_pay_emp_cps_link_spc.cmbcircle.disabled=false; 
                                }
                                region=region.substring(0,region.length-1);
                                //var url="../../../../../../ListofEmpValidationSummaryServ.rep?OLevel=circle&regions="+region;
                                
                                var url="../../../../EmployeeDetailReport_idServ_New_Interface?OLevel=audit&regions="+region;
                              // document.hrm_pay_emp_cps_link_spc.cmbregion.focus();
                                var req=getTransport();
                                req.open("GET",url,true);        
                                req.onreadystatechange=function()
                                {
                                    //requesthandle(req);
                                    if(req.readyState==4)
                                    { 
                                          if(req.status==200)
                                          {  
                                            if(auditflag==true && aud=='null')
                                            {
                                            var iframe=document.getElementById("diviframeaudit");
                                            iframe.style.visibility='visible';
                                            iframe.focus();
                                            
                                            if(navigator.appName.indexOf('Microsoft')!=-1)
                                              iframe.innerHTML=req.responseText;
                                              else
                                              iframe.innerText=req.responseText;
                                            iframe.innerHTML=req.responseText;
                                            document.hrm_pay_emp_cps_link_spc.cmbdivision.disabled=false;
                                              var iframe=document.getElementById("diviframedivision");
                                             iframe.style.visibility='hidden';
                                            
                                            
                                            }
                                             iframe.innerHTML=req.responseText;
                                              circleflag=true;
                                            
                                          }
                                    }
                                }
                                req.send(null);
                            }
                            else
                            {
                                var iframe=document.getElementById("diviframeaudit");
                                iframe.style.visibility='hidden';
                                document.hrm_pay_emp_cps_link_spc.cmbdivision.disabled=false;
                                document.hrm_pay_emp_cps_link_spc.cmbaudit.focus();
                                alert('Please Select a Region');
                            }
            }
            else
            {
            
                             if(document.hrm_pay_emp_cps_link_spc.chkregion.checked==true)
                             {
                                            region= document.hrm_pay_emp_cps_link_spc.chkregion.value ;
                                    
                                    
                                         if(auditflag==true && aud=='null')
                                        {
                                               
                                                 var iframe=document.getElementById("diviframeaudit");
                                                    iframe.style.visibility='visible';
                                                  iframe.focus();
                                                   document.hrm_pay_emp_cps_link_spc.cmbdivision.disabled=false;
                                        }
                                        var url="../../../../EmployeeDetailReport_idServ_New_Interface?OLevel=audit&regions="+region;
                                        var req=getTransport();
                                        req.open("GET",url,true);        
                                        req.onreadystatechange=function()
                                        {
                                            if(req.readyState==4)
                                            { 
                                                  if(req.status==200)
                                                  {  
                                                   var iframe=document.getElementById("diviframeaudit");
                                                    if(navigator.appName.indexOf('Microsoft')!=-1)
                                                       iframe.innerHTML=req.responseText;
                                                         else
                                                       iframe.innerText=req.responseText;
                                                    iframe.innerHTML=req.responseText;
                                                    if(aud=='null')
                                                    {
                                                    
                                                    iframe.style.visibility='visible';
                                                    iframe.focus();
                                                    
                                                    document.hrm_pay_emp_cps_link_spc.cmbaudit.disabled=false;
                                                     var iframe=document.getElementById("diviframeaudit");
                                                     iframe.style.visibility='hidden';
                                                    
                                                    
                                                    }
                                                    auditflag=true;
                                                    
                                                  }
                                            }
                                        }
                                        req.send(null);
                            }
                            else
                            {
                               
                            
                                var iframe=document.getElementById("diviframeaudit");
                                iframe.style.visibility='hidden';
                                document.hrm_pay_emp_cps_link_spc.cmbdivision.disabled=false;
                                document.hrm_pay_emp_cps_link_spc.cmbaudit.focus();
                                alert('Please Select a Region');
                            }

            
            
            
            
            }
            
      //}
      
   
}

function getLab(lb)
    {
        
       // alert('division');
       var region="";
       var circle="";

       
       
     // if(document.hrm_pay_emp_cps_link_spc.chkregion)
     // {
      
         
           
               if(document.hrm_pay_emp_cps_link_spc.chkregion.length)
              {
              
                
             
                            for(i=0;i<document.hrm_pay_emp_cps_link_spc.chkregion.length;i++)
                            {
                             
                                    if(document.hrm_pay_emp_cps_link_spc.chkregion[i].checked==true)
                                            region= region+document.hrm_pay_emp_cps_link_spc.chkregion[i].value +",";
                                            //alert('region...'+region);
                                         
                                    
                            }
                 }
       // }
       
     
       
      if(document.hrm_pay_emp_cps_link_spc.chkcircle)
      {
      
            if(document.hrm_pay_emp_cps_link_spc.chkcircle.length)
            {
            
                            for(i=0;i<document.hrm_pay_emp_cps_link_spc.chkcircle.length;i++)
                            {
                                    if(document.hrm_pay_emp_cps_link_spc.chkcircle[i].checked==true)
                                            circle= circle+document.hrm_pay_emp_cps_link_spc.chkcircle[i].value +",";
                                  
                            }
                            if(circle!="")
                            {
                               
                               
                                 if(divisionflag==true && lb=='null')
                                {
                                   
                                       
                                         var iframe=document.getElementById("diviframelab");
                                            iframe.style.visibility='visible';
                                            iframe.focus();
                                       // return;
                                }
                                circle=circle.substring(0,circle.length-1);
                                region=region.substring(0,region.length-1);
                               // var url="../../../../../../ListofEmpValidationSummaryServ.rep?OLevel=division&circles="+circle;
                              
                              var url="../../../../EmployeeDetailReport_idServ_New_Interface?OLevel=lab&circles="+circle+"&regions="+region;
                             //alert(url);
                              
                              // document.hrm_pay_emp_cps_link_spc.cmbregion.focus();
                                var req=getTransport();
                                req.open("GET",url,true);        
                                req.onreadystatechange=function()
                                {
                                    //requesthandle(req);
                                    if(req.readyState==4)
                                    { 
                                          if(req.status==200)
                                          { 
                                           // alert("success");
                                            var iframe=document.getElementById("diviframelab");
                                            
                                            //var type=document.hrm_pay_emp_cps_link_spc.cmbolevel.options[document.hrm_pay_emp_cps_link_spc.cmbolevel.selectedIndex].value;
                                            if(lb=='null')
                                            {
                                            //alert("visible");
                                            iframe.style.visibility='visible';
                                            iframe.focus();
                                            }
                                            if(navigator.appName.indexOf('Microsoft')!=-1)
                                              iframe.innerHTML=req.responseText;
                                              else
                                              iframe.innerText=req.responseText;
                                            iframe.innerHTML=req.responseText;
                                             // alert(req.responseText);
                                            // iframe.innerHTML=req.responseText;
                                             
                                           divisionflag=true;  
                                          }
                                    }
                                }
                                req.send(null);
                            }
                            else
                            {
                                var iframe=document.getElementById("diviframelab");
                                iframe.style.visibility='hidden';
                                document.hrm_pay_emp_cps_link_spc.cmblab.focus();
                                alert('Please Select a Circle');
                            }
                           // alert("circles:"+circle);
                }
                else
                {
                
                             if(document.hrm_pay_emp_cps_link_spc.chkcircle.checked==true)
                             {
                                            circle= document.hrm_pay_emp_cps_link_spc.chkcircle.value ;
                                    
                           
                                         if(divisionflag==true && lb=='null')
                                        {
                                               
                                                 var iframe=document.getElementById("diviframelab");
                                                    iframe.style.visibility='visible';
                                                    iframe.focus();
                                              //  return;
                                        }
                                       // circle=circle.substring(0,circle.length-1);
                                      //  var url="../../../../../../ListofEmpValidationSummaryServ.rep?OLevel=division&circles="+circle;
                                      region=region.substring(0,region.length-1);
                                      //alert(region);
                                      var url="../../../../EmployeeDetailReport_idServ_New_Interface?OLevel=lab&circles="+circle;
                                      //alert(url);
                                      // document.hrm_pay_emp_cps_link_spc.cmbregion.focus();
                                        var req=getTransport();
                                        req.open("GET",url,true);        
                                        req.onreadystatechange=function()
                                        {
                                            //requesthandle(req);
                                            if(req.readyState==4)
                                            { 
                                                  if(req.status==200)
                                                  { 
                                                    var iframe=document.getElementById("diviframelab");
                                                    //var type=document.hrm_pay_emp_cps_link_spc.cmbolevel.options[document.hrm_pay_emp_cps_link_spc.cmbolevel.selectedIndex].value;
                                                    if(lb=='null')
                                                    {
                                                    
                                                    iframe.style.visibility='visible';
                                                    iframe.focus();
                                                    }
                                                    if(navigator.appName.indexOf('Microsoft')!=-1)
                                              iframe.innerHTML=req.responseText;
                                              else
                                              iframe.innerText=req.responseText;
                                                    iframe.innerHTML=req.responseText;
                                                     //iframe.innerHTML=req.responseText;
                                                     
                                                   divisionflag=true;  
                                                  }
                                            }
                                        }
                                        req.send(null);
                            }
                            else
                            {
                                var iframe=document.getElementById("diviframelab");
                                iframe.style.visibility='hidden';
                                document.hrm_pay_emp_cps_link_spc.cmblab.focus();
                                alert('Please Select a Circle');
                            }
                           // alert("circles:"+circle);
                
                }
            
      }
   
}
function loadMonth()
{
	
	var sales_year=document.getElementById("eff_year").value;
	var length=sales_year.length;
	//alert(length);
	if(length!=4)
		alert("Check it your Year ");
	
	sales_year=parseInt(sales_year);
    var dt=new Date();
    var year=dt.getFullYear();
    var month=dt.getMonth();
    month=parseInt(month)+1;
    year=parseInt(year);
    var sales_year=document.getElementById("eff_year").value;
    var monthNames = new Array("January","February","March","April","May","June","July","August","September","October","November","December");
    var sales_month=document.getElementById("eff_month");
    var child=sales_month.childNodes;
    for(var c=child.length-1;c>0;c--)
    {
        sales_month.removeChild(child[c]);
    }
    if(sales_year>year)
    {
    	alert("year is should be "+year+" or less than "+year);
    }
    else
    {
    if(sales_year!=year){
    	       month=12;
    	    
    }
       
//    alert(year);
//    alert(month);

   
   if(year==sales_year)
   {
	   month=month-1;
	   for(i=month;i>=0;i--)
	    {
	        var opt =document.createElement("option"); 
	        var text=document.createTextNode(monthNames[i]);
	        
	        opt.setAttribute("value",i+1);
	        opt.appendChild(text);
	        sales_month.appendChild(opt);
	       
	    }
   }
   else
   {
    for(i=0;i<month;i++)
    {
        var opt =document.createElement("option"); 
        var text=document.createTextNode(monthNames[i]);
        
        opt.setAttribute("value",i+1);
        opt.appendChild(text);
        sales_month.appendChild(opt);
       
    }
   }
    }
    document.getElementById("eff_month").selectedIndex=0;
    type_function('all');
    changegroup();
   
}
