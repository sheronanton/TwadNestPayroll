//alert('detail');

var regionflag=true;
//var regionflag=true;
var circleflag=true;
var divisionflag=true;
var offtypeflag=true;
var auditflag=true;
var labflag=true;

function getTransport(){
	
 var req = false;
         try {
               req= new ActiveXObject("Msxml2.XMLHTTP");
         }
         catch (e){
        	 
               try{
                    req = new ActiveXObject("Microsoft.XMLHTTP");
               }
               catch (e2) {
                    req = false;
               }
         }
         if (!req && typeof XMLHttpRequest != 'undefined'){
               req = new XMLHttpRequest();
         }   
         return req;
}


function officevisible(r,c,d,o,aud,l){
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
function Loadspec(){
	   var offlevel=document.getElementById("divallofficelevel");
       offlevel.style.display="none";    
      
}
function UnloadSp(){
	 var offlevel=document.getElementById("divallofficelevel");
     offlevel.style.display="block";
     document.Hrm_Pay_Fixation_Emp_Status_Report.rad_off[0].checked=true;	
}

function selectoption2(){
	
    var offlevel=document.getElementById("trofficeselection");
    offlevel.style.display="block";

   if(document.Hrm_Pay_Fixation_Emp_Status_Report.rad_off[0].checked==true){
       var offlevel=document.getElementById("trofficeselection");
       offlevel.style.display="none";
    }

  if(document.Hrm_Pay_Fixation_Emp_Status_Report.rad_off[1].checked==true){
    var offlevel=document.getElementById("trofficeselection");
    offlevel.style.display="block";
    officevisible('block','none','none','none','none','none');
    getRegion();
  }
  
  else if(document.Hrm_Pay_Fixation_Emp_Status_Report.rad_off[2].checked==true){
     var offlevel=document.getElementById("trofficeselection");
     offlevel.style.display="block";
     officevisible('block','block','none','none','none','none');
     getRegion();
  }
  
  else if(document.Hrm_Pay_Fixation_Emp_Status_Report.rad_off[3].checked==true){
    var offlevel=document.getElementById("trofficeselection");
    offlevel.style.display="block";
    officevisible('block','block','block','block','none','none');
    getRegion();
  }
  else if(document.Hrm_Pay_Fixation_Emp_Status_Report.rad_off[4].checked==true){
     var offlevel=document.getElementById("trofficeselection");
     offlevel.style.display="block";
     officevisible('block','none','none','none','block','none');
     var divallhier=document.getElementById("divallhier");
     divallhier.style.display="none";  
  }
  else if(document.Hrm_Pay_Fixation_Emp_Status_Report.rad_off[5].checked==true){
     var offlevel=document.getElementById("trofficeselection");
     offlevel.style.display="block";
     officevisible('block','block','none','none','none','block');
     var divallhier=document.getElementById("divallhier");
     divallhier.style.display="none";  
  }
  
  
    document.Hrm_Pay_Fixation_Emp_Status_Report.cmbcircle.disabled=true;
    document.Hrm_Pay_Fixation_Emp_Status_Report.cmbdivision.disabled=true;
    document.Hrm_Pay_Fixation_Emp_Status_Report.cmbaudit.disabled=true;
    document.Hrm_Pay_Fixation_Emp_Status_Report.cmblab.disabled=true;
    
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

  
function getRegion(){

    if(regionflag==true){          
             var iframe=document.getElementById("diviframeregion");
             iframe.style.visibility='visible';
             iframe.focus();
        }
       
    
         
         var url="../../../../Hrm_Pay_Fixation_Emp_Status_Report?OLevel=region" ;
        //alert(url);
                
        document.Hrm_Pay_Fixation_Emp_Status_Report.cmbregion.focus();
        var req=getTransport();
        req.open("GET",url,true);        
        req.onreadystatechange=function(){
            if(req.readyState==4){ 
                  if(req.status==200){  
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
                   
                  document.Hrm_Pay_Fixation_Emp_Status_Report.cmbcircle.disabled=false;
                  document.Hrm_Pay_Fixation_Emp_Status_Report.cmbaudit.disabled=false;
                   var iframe=document.getElementById("diviframecircle");
                            iframe.style.visibility='hidden';
                   var iframe=document.getElementById("diviframedivision");
                            iframe.style.visibility='hidden';
                   var iframe=document.getElementById("diviframeaudit");
                            iframe.style.visibility='hidden';
                   
                   regionflag=true;
                  }
                  
                  var offDetils=document.getElementById("offDetils").value;
                  if(offDetils=="HO"){
                	  if(document.Hrm_Pay_Fixation_Emp_Status_Report.rad_off[2].checked==true){
                  	    getCircle('null');
                  	  }
                    else if(document.Hrm_Pay_Fixation_Emp_Status_Report.rad_off[3].checked==true){
                  	 getCircle('null');
                  	 // getofftype('null');
                  	 // getDivision('null');
                  	 
                    }
                  }else{
                	
                  if(document.Hrm_Pay_Fixation_Emp_Status_Report.rad_off[2].checked==true){
                	    getCircle('null');
                	  }
                  else if(document.Hrm_Pay_Fixation_Emp_Status_Report.rad_off[3].checked==true){
                	
                	  getCircle('null');
                	  getofftype('null');
                	  getDivision('null');
                	 
                  }
                  }
                 
            }
        }
        req.send(null);
    }
    
    
function getCircle(cir){      
   var region="";
           
    if(document.Hrm_Pay_Fixation_Emp_Status_Report.chkregion.length > 0){     
      for(i=0;i<document.Hrm_Pay_Fixation_Emp_Status_Report.chkregion.length;i++){
          if(document.Hrm_Pay_Fixation_Emp_Status_Report.chkregion[i].checked==true)
                               region= region+document.Hrm_Pay_Fixation_Emp_Status_Report.chkregion[i].value +","; 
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
                                           document.Hrm_Pay_Fixation_Emp_Status_Report.cmbdivision.disabled=false;
                                           document.Hrm_Pay_Fixation_Emp_Status_Report.cmblab.disabled=false;
                                      //  return;
                                }
                                region=region.substring(0,region.length-1);
                               // alert("region1..."+region);
                                //var url="../../../../../../ListofEmpValidationSummaryServ.rep?OLevel=circle&regions="+region;
                                
                                var url="../../../../Hrm_Pay_Fixation_Emp_Status_Report?OLevel=circle&regions="+region;
                             //   alert(url);
                              // document.Hrm_Pay_Fixation_Emp_Status_Report.cmbregion.focus();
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
                                            document.Hrm_Pay_Fixation_Emp_Status_Report.cmbdivision.disabled=false;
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
                                document.Hrm_Pay_Fixation_Emp_Status_Report.cmbdivision.disabled=false;
                                document.Hrm_Pay_Fixation_Emp_Status_Report.cmbcircle.focus();
                                alert('Please Select a Region');
                            }
            }
            else
            {
            
                             if(document.Hrm_Pay_Fixation_Emp_Status_Report.chkregion.checked==true)
                             {
                                            region= document.Hrm_Pay_Fixation_Emp_Status_Report.chkregion.value ;
                                    
                                    
                                         if(circleflag==true && cir=='null')
                                        {
                                               
                                                 var iframe=document.getElementById("diviframecircle");
                                                    iframe.style.visibility='visible';
                                                  iframe.focus();
                                                   document.Hrm_Pay_Fixation_Emp_Status_Report.cmbdivision.disabled=false;
                                                   document.Hrm_Pay_Fixation_Emp_Status_Report.cmblab.disabled=false;
                                               // return;
                                        }
                                       // region=region.substring(0,region.length-1);
                                       // var url="../../../../../../ListofEmpValidationSummaryServ.rep?OLevel=circle&regions="+region;
                                        
                                        var url="../../../../Hrm_Pay_Fixation_Emp_Status_Report?OLevel=circle&regions="+region;
                                        
                                      // document.Hrm_Pay_Fixation_Emp_Status_Report.cmbregion.focus();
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
                                                    
                                                    document.Hrm_Pay_Fixation_Emp_Status_Report.cmbdivision.disabled=false;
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
                                document.Hrm_Pay_Fixation_Emp_Status_Report.cmbdivision.disabled=false;
                                document.Hrm_Pay_Fixation_Emp_Status_Report.cmblab.disabled=false;
                                document.Hrm_Pay_Fixation_Emp_Status_Report.cmbcircle.focus();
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
//      if(document.Hrm_Pay_Fixation_Emp_Status_Report.chkregion)
//      {
//         region=document.Hrm_Pay_Fixation_Emp_Status_Report.chkregion.value;
//         region+=",";
//         }   
         
         if(document.Hrm_Pay_Fixation_Emp_Status_Report.chkregion.length>0)
              {
                   for(i=0;i<document.Hrm_Pay_Fixation_Emp_Status_Report.chkregion.length;i++)
                            {
                            //  alert(document.Hrm_Pay_Fixation_Emp_Status_Report.chkregion[i].value);
                                    if(document.Hrm_Pay_Fixation_Emp_Status_Report.chkregion[i].checked==true)
                                            region= region+document.Hrm_Pay_Fixation_Emp_Status_Report.chkregion[i].value +",";
                                          // alert('region...'+region);
                                         
                                    
                            }
                 }
                 else
                 {
                        region=document.Hrm_Pay_Fixation_Emp_Status_Report.chkregion.value;
                        region+=",";
                 }
     
       if(document.Hrm_Pay_Fixation_Emp_Status_Report.chkofftype)
       {
               
         if(document.Hrm_Pay_Fixation_Emp_Status_Report.chkofftype.length)
         {
                    
                  for(i=0;i<document.Hrm_Pay_Fixation_Emp_Status_Report.chkofftype.length;i++)
                  {
                    if(document.Hrm_Pay_Fixation_Emp_Status_Report.chkofftype[i].checked==true)
                     offtype= offtype+"'"+document.Hrm_Pay_Fixation_Emp_Status_Report.chkofftype[i].value+"'"+",";            
                                      
                  }
               
         }
       }
       
      if(document.Hrm_Pay_Fixation_Emp_Status_Report.chkcircle)
      {
      //alert("hello");
            if(document.Hrm_Pay_Fixation_Emp_Status_Report.chkcircle.length)
            {
         //alert("hello1");   
                            for(i=0;i<document.Hrm_Pay_Fixation_Emp_Status_Report.chkcircle.length;i++)
                            {
                                    if(document.Hrm_Pay_Fixation_Emp_Status_Report.chkcircle[i].checked==true)
                                            circle= circle+document.Hrm_Pay_Fixation_Emp_Status_Report.chkcircle[i].value +",";
                                  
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
                            
          var url="../../../../Hrm_Pay_Fixation_Emp_Status_Report?OLevel=division&circles="+circle+"&offtype="+offtype+"&regions="+region;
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
                                            
                                            //var type=document.Hrm_Pay_Fixation_Emp_Status_Report.cmbolevel.options[document.Hrm_Pay_Fixation_Emp_Status_Report.cmbolevel.selectedIndex].value;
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
                                      var url="../../../../Hrm_Pay_Fixation_Emp_Status_Report?OLevel=division&regions="+region+"&offtype="+offtype+"&circles="+"nocircle";
                                       // alert(url);
                                      // document.Hrm_Pay_Fixation_Emp_Status_Report.cmbregion.focus();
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
                                                    //var type=document.Hrm_Pay_Fixation_Emp_Status_Report.cmbolevel.options[document.Hrm_Pay_Fixation_Emp_Status_Report.cmbolevel.selectedIndex].value;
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

   if(document.Hrm_Pay_Fixation_Emp_Status_Report.chkregion)
      {
      
            for(i=0;i<document.Hrm_Pay_Fixation_Emp_Status_Report.chkregion.length;i++)
            {
                    document.Hrm_Pay_Fixation_Emp_Status_Report.chkregion[i].checked=true;
                    
            }
             //regiononchange();
        }
}


function offtypeselectAll()
{

   if(document.Hrm_Pay_Fixation_Emp_Status_Report.chkofftype)
      {
      
            
            for(i=0;i<document.Hrm_Pay_Fixation_Emp_Status_Report.chkofftype.length;i++)
            {
                    document.Hrm_Pay_Fixation_Emp_Status_Report.chkofftype[i].checked=true;
                    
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
    if(document.Hrm_Pay_Fixation_Emp_Status_Report.chkcircle)
      {
      
            for(i=0;i<document.Hrm_Pay_Fixation_Emp_Status_Report.chkcircle.length;i++)
            {
                    document.Hrm_Pay_Fixation_Emp_Status_Report.chkcircle[i].checked=true;
                    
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

     if(document.Hrm_Pay_Fixation_Emp_Status_Report.rad_off[3].checked)
     {
       getDivision('division');
     }
     /*
     var type=document.Hrm_Pay_Fixation_Emp_Status_Report.cmbolevel.options[document.Hrm_Pay_Fixation_Emp_Status_Report.cmbolevel.selectedIndex].value;
   circlefalg=false;
    if(type=='CL' || type=='DN')
    {
        getCircle('circle');
    }
   */
}

function auditselectAll()
{
    if(document.Hrm_Pay_Fixation_Emp_Status_Report.chkaudit)
      {
      
            for(i=0;i<document.Hrm_Pay_Fixation_Emp_Status_Report.chkaudit.length;i++)
            {
                    document.Hrm_Pay_Fixation_Emp_Status_Report.chkaudit[i].checked=true;
                    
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
    if(document.Hrm_Pay_Fixation_Emp_Status_Report.chklab)
      {
      
            for(i=0;i<document.Hrm_Pay_Fixation_Emp_Status_Report.chklab.length;i++)
            {
                    document.Hrm_Pay_Fixation_Emp_Status_Report.chklab[i].checked=true;
                    
            }
           // circleonchange();
        }
}

function labclose()
{
    var iframe=document.getElementById("diviframelab");
    iframe.style.visibility='hidden';
}


function frmsubmit()
{
	
	if(document.Hrm_Pay_Fixation_Emp_Status_Report.rad_all[0].checked)
	{
		var url="../../../../Hrm_Pay_Fixation_Emp_Status_Report?OLevel=submit";
		
	}
	else
		{
  
    //alert('inside submit');
        var url="../../../../Hrm_Pay_Fixation_Emp_Status_Report?OLevel=submit";
        
                             
                         if(document.Hrm_Pay_Fixation_Emp_Status_Report.rad_off[1].checked)    
                          //  if(type=='RN')
                            {
                             // alert("inside region");
                            ////////
                            var region="";
                            if(document.Hrm_Pay_Fixation_Emp_Status_Report.chkregion)
                              {
                              
                                        if(document.Hrm_Pay_Fixation_Emp_Status_Report.chkregion.length)
                                        {
                                                  for(i=0;i<document.Hrm_Pay_Fixation_Emp_Status_Report.chkregion.length;i++)
                                                    {
                                                            if(document.Hrm_Pay_Fixation_Emp_Status_Report.chkregion[i].checked==true)
                                                              region= region+document.Hrm_Pay_Fixation_Emp_Status_Report.chkregion[i].value +",";
                                                               
                                                            
                                                    }
                                                    if(region!="")
                                                    {
                                                        region=region.substring(0,region.length-1);
                                                         url=url+"&officeselected="+region;
                                                        // alert(url);
                                                         document.Hrm_Pay_Fixation_Emp_Status_Report.officeselected.value=region;
                                                         //alert(document.Hrm_Pay_Fixation_Emp_Status_Report.officeselected.value);
                                                    }
                                                    else
                                                    {
                                                           alert('Select the Region.');
                                                            document.Hrm_Pay_Fixation_Emp_Status_Report.cmbregion[0].focus(); 
                                                            return;
                                                    }
                                            
                                        }
                                        else{
                                           
                                                if(document.Hrm_Pay_Fixation_Emp_Status_Report.chkregion.checked==true)
                                                {
                                                            region= document.Hrm_Pay_Fixation_Emp_Status_Report.chkregion.value ;
                                                            document.Hrm_Pay_Fixation_Emp_Status_Report.officeselected.value=region;
                                                }
                                                 else
                                                    {
                                                           alert('Select the Region..');
                                                            document.Hrm_Pay_Fixation_Emp_Status_Report.cmbregion.focus(); 
                                                            return;
                                                    }
                                                     //alert(region);
                                                            
                                        }
                                }
                                 else
                                {
                                       alert('Select the Region...');
                                        document.Hrm_Pay_Fixation_Emp_Status_Report.cmbregion.focus(); 
                                        return ;
                                }    
                            ////
                            
                            }
                            
                          else if(document.Hrm_Pay_Fixation_Emp_Status_Report.rad_off[2].checked) 
                            
                            //else if(type=='CL')
                            {
                            
                            ////////
                            var circle="";
                            if(document.Hrm_Pay_Fixation_Emp_Status_Report.chkcircle)
                              {
                              
                                       if(document.Hrm_Pay_Fixation_Emp_Status_Report.chkcircle.length )
                                        {
                                                
                                                    for(i=0;i<document.Hrm_Pay_Fixation_Emp_Status_Report.chkcircle.length;i++)
                                                    {
                                                            if(document.Hrm_Pay_Fixation_Emp_Status_Report.chkcircle[i].checked==true)
                                                                    circle= circle+document.Hrm_Pay_Fixation_Emp_Status_Report.chkcircle[i].value +",";
                                                                    // alert(circle);  
                                                    }
                                                    if(circle!="")
                                                    {
                                                        circle=circle.substring(0,circle.length-1);
                                                         url=url+"&officeselected="+circle;
                                                         document.Hrm_Pay_Fixation_Emp_Status_Report.officeselected.value=circle;
                                                    }
                                                    else
                                                    {
                                                           alert('Select the Circle.');
                                                            document.Hrm_Pay_Fixation_Emp_Status_Report.cmbcircle.focus(); 
                                                             return;
                                                    }
                                        }
                                        else{
                                          
                                                if(document.Hrm_Pay_Fixation_Emp_Status_Report.chkcircle.checked==true)
                                                {
                                                            circle= document.Hrm_Pay_Fixation_Emp_Status_Report.chkcircle.value ;
                                                            document.Hrm_Pay_Fixation_Emp_Status_Report.officeselected.value=circle;
                                                           // alert(circle);
                                                }
                                                 else
                                                    {
                                                           alert('Select the Circle..');
                                                            document.Hrm_Pay_Fixation_Emp_Status_Report.cmbcircle.focus(); 
                                                            return;
                                                    }
                                                     //alert(region);
                                                            
                                        }
                                }
                                else
                                {
                                       alert('Select the Circle...');
                                       try{
                                        document.Hrm_Pay_Fixation_Emp_Status_Report.cmbcircle.focus(); 
                                        }
                                        catch(e){
                                        document.Hrm_Pay_Fixation_Emp_Status_Report.cmbregion.focus(); 
                                        }
                                         return;
                                }
                                    
                            ////
                            
                            }
                            
                           else if(document.Hrm_Pay_Fixation_Emp_Status_Report.rad_off[3].checked) 
                           // else  if(type=='DN')
                            {
                           
                            ////////
                            var division="";
                            if(document.Hrm_Pay_Fixation_Emp_Status_Report.chkdivision)
                              {
                             //alert(document.Hrm_Pay_Fixation_Emp_Status_Report.chkregion.length);
                                     if(document.Hrm_Pay_Fixation_Emp_Status_Report.chkdivision.length )
                                        {
                                        
                                        
                                                for(i=0;i<document.Hrm_Pay_Fixation_Emp_Status_Report.chkdivision.length;i++)
                                                {
                                                        if(document.Hrm_Pay_Fixation_Emp_Status_Report.chkdivision[i].checked==true)
                                                                division= division+document.Hrm_Pay_Fixation_Emp_Status_Report.chkdivision[i].value +",";
                                                        
                                                }
                                                
                                                if(division!="")
                                                {
                                                    division=division.substring(0,division.length-1);
                                                     url=url+"&officeselected="+division;
                                                     document.Hrm_Pay_Fixation_Emp_Status_Report.officeselected.value=division;
                                                     
                                                }
                                                else
                                                {
                                                       alert('Select the Division.');
                                                        document.Hrm_Pay_Fixation_Emp_Status_Report.cmbdivision.focus(); 
                                                         return;
                                                }
                                        }
                                        else
                                        {
                                                if(document.Hrm_Pay_Fixation_Emp_Status_Report.chkdivision.checked==true)
                                                {
                                                                division= document.Hrm_Pay_Fixation_Emp_Status_Report.chkdivision.value;
                                                                    //division=division.substring(0,division.length-1);
                                                                 url=url+"&officeselected="+division;
                                                                 document.Hrm_Pay_Fixation_Emp_Status_Report.officeselected.value=division;
                                                                 
                                                }
                                                else
                                                {
                                                       alert('Select the Division..');
                                                        document.Hrm_Pay_Fixation_Emp_Status_Report.cmbdivision.focus(); 
                                                         return;
                                                }
                                        
                                        
                                        }
                                }
                                 else
                                {
                                       alert('Select the Division...');
                                       try{
                                        document.Hrm_Pay_Fixation_Emp_Status_Report.cmbdivision.focus(); 
                                        }catch(e)
                                        {
                                        try{
                                        document.Hrm_Pay_Fixation_Emp_Status_Report.cmbcircle.focus(); 
                                        }
                                        catch(e){
                                        document.Hrm_Pay_Fixation_Emp_Status_Report.cmbregion.focus(); 
                                        }
                                        }
                                         return;
                                }
                                    
                            ////
                            
                            }
                          else if(document.Hrm_Pay_Fixation_Emp_Status_Report.rad_off[4].checked) 
                            
                            //else if(type=='CL')
                            {
                            
                            ////////
                            var audit="";
                            if(document.Hrm_Pay_Fixation_Emp_Status_Report.chkaudit)
                              {
                              
                                       if(document.Hrm_Pay_Fixation_Emp_Status_Report.chkaudit.length )
                                        {
                                                
                                                    for(i=0;i<document.Hrm_Pay_Fixation_Emp_Status_Report.chkaudit.length;i++)
                                                    {
                                                            if(document.Hrm_Pay_Fixation_Emp_Status_Report.chkaudit[i].checked==true)
                                                                    audit= audit+document.Hrm_Pay_Fixation_Emp_Status_Report.chkaudit[i].value +",";
                                                                    // alert(circle);  
                                                    }
                                                    if(audit!="")
                                                    {
                                                        audit=audit.substring(0,audit.length-1);
                                                         url=url+"&officeselected="+audit;
                                                         document.Hrm_Pay_Fixation_Emp_Status_Report.officeselected.value=audit;
                                                    }
                                                    else
                                                    {
                                                           alert('Select the Circle.');
                                                            document.Hrm_Pay_Fixation_Emp_Status_Report.cmbaudit.focus(); 
                                                             return;
                                                    }
                                        }
                                        else{
                                          
                                                if(document.Hrm_Pay_Fixation_Emp_Status_Report.chkaudit.checked==true)
                                                {
                                                            circle= document.Hrm_Pay_Fixation_Emp_Status_Report.chkaudit.value ;
                                                            document.Hrm_Pay_Fixation_Emp_Status_Report.officeselected.value=audit;
                                                           // alert(circle);
                                                }
                                                 else
                                                    {
                                                           alert('Select the Audit..');
                                                            document.Hrm_Pay_Fixation_Emp_Status_Report.cmbaudit.focus(); 
                                                            return;
                                                    }
                                                     //alert(region);
                                                            
                                        }
                                }
                                else
                                {
                                       alert('Select the Audit...');
                                       try{
                                        document.Hrm_Pay_Fixation_Emp_Status_Report.cmbaudit.focus(); 
                                        }
                                        catch(e){
                                        document.Hrm_Pay_Fixation_Emp_Status_Report.cmbregion.focus(); 
                                        }
                                         return;
                                }
                                    
                            ////
                            
                            }
                        
                         else if(document.Hrm_Pay_Fixation_Emp_Status_Report.rad_off[5].checked) 
                           // else  if(type=='DN')
                            {
                           
                            ////////
                            var lab="";
                            if(document.Hrm_Pay_Fixation_Emp_Status_Report.chklab)
                              {
                             //alert(document.Hrm_Pay_Fixation_Emp_Status_Report.chkregion.length);
                                     if(document.Hrm_Pay_Fixation_Emp_Status_Report.chklab.length )
                                        {
                                        
                                        
                                                for(i=0;i<document.Hrm_Pay_Fixation_Emp_Status_Report.chklab.length;i++)
                                                {
                                                        if(document.Hrm_Pay_Fixation_Emp_Status_Report.chklab[i].checked==true)
                                                                lab= lab+document.Hrm_Pay_Fixation_Emp_Status_Report.chklab[i].value +",";
                                                        
                                                }
                                                
                                                if(lab!="")
                                                {
                                                    lab=lab.substring(0,lab.length-1);
                                                     url=url+"&officeselected="+lab;
                                                     document.Hrm_Pay_Fixation_Emp_Status_Report.officeselected.value=lab;
                                                     
                                                }
                                                else
                                                {
                                                       alert('Select the lab.');
                                                        document.Hrm_Pay_Fixation_Emp_Status_Report.cmblab.focus(); 
                                                         return;
                                                }
                                        }
                                        else
                                        {
                                                if(document.Hrm_Pay_Fixation_Emp_Status_Report.chklab.checked==true)
                                                {
                                                                lab= document.Hrm_Pay_Fixation_Emp_Status_Report.chkdivision.value;
                                                                    //lab=lab.substring(0,lab.length-1);
                                                                 url=url+"&officeselected="+lab;
                                                                 document.Hrm_Pay_Fixation_Emp_Status_Report.officeselected.value=lab;
                                                                 
                                                }
                                                else
                                                {
                                                       alert('Select the lab..');
                                                        document.Hrm_Pay_Fixation_Emp_Status_Report.cmblab.focus(); 
                                                         return;
                                                }
                                        
                                        
                                        }
                                }
                                 else
                                {
                                       alert('Select the lab...');
                                       try{
                                        document.Hrm_Pay_Fixation_Emp_Status_Report.cmblab.focus(); 
                                        }catch(e)
                                        {
                                        try{
                                        document.Hrm_Pay_Fixation_Emp_Status_Report.cmbcircle.focus(); 
                                        }
                                        catch(e){
                                        document.Hrm_Pay_Fixation_Emp_Status_Report.cmbregion.focus(); 
                                        }
                                        }
                                         return;
                                }
                                    
                            ////
                            
                            }
                    //}
                        
                    
               // }
       // }

         if(document.Hrm_Pay_Fixation_Emp_Status_Report.paystatus[0].checked==true){
        	 url=url+"&paystatus=All";
         }
         else if(document.Hrm_Pay_Fixation_Emp_Status_Report.paystatus[1].checked==true){
        	 url=url+"&paystatus=7th";
         }
         else if(document.Hrm_Pay_Fixation_Emp_Status_Report.paystatus[2].checked==true){
        	 url=url+"&paystatus=6th";
         }
        //select the output type
        if(document.Hrm_Pay_Fixation_Emp_Status_Report.optoutputtype[0].checked==true)
        {
                url=url+"&outputtype=pdf";
                document.Hrm_Pay_Fixation_Emp_Status_Report.outputtype.value='pdf';
        }
        else if(document.Hrm_Pay_Fixation_Emp_Status_Report.optoutputtype[1].checked==true)
        {
                url=url+"&outputtype=excel";
                document.Hrm_Pay_Fixation_Emp_Status_Report.outputtype.value='excel';
        }
        else if(document.Hrm_Pay_Fixation_Emp_Status_Report.optoutputtype[2].checked==true)
        {
                url=url+"&outputtype=html";
                 document.Hrm_Pay_Fixation_Emp_Status_Report.outputtype.value='html';
        }
        
	}
        
    
    document.Hrm_Pay_Fixation_Emp_Status_Report.action="../../../../Hrm_Pay_Fixation_Emp_Status_Report";
    document.Hrm_Pay_Fixation_Emp_Status_Report.submit();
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
       // var type=document.Hrm_Pay_Fixation_Emp_Status_Report.cmbolevel.options[document.Hrm_Pay_Fixation_Emp_Status_Report.cmbolevel.selectedIndex].value;
    
         //var url="../../../../../../ListofEmpValidationSummaryServ.rep?OLevel=region" ;
         var url="../../../../Hrm_Pay_Fixation_Emp_Status_Report?OLevel=offtype" ;
         //alert(url);
                
        document.Hrm_Pay_Fixation_Emp_Status_Report.cmbofftype.focus();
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
                  document.Hrm_Pay_Fixation_Emp_Status_Report.cmbcircle.disabled=false;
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

   if(document.Hrm_Pay_Fixation_Emp_Status_Report.chkdivision)
      {
      
            
            for(i=0;i<document.Hrm_Pay_Fixation_Emp_Status_Report.chkdivision.length;i++)
            {
                    document.Hrm_Pay_Fixation_Emp_Status_Report.chkdivision[i].checked=true;
                    
            }
             //regiononchange();
        }
}

function getAudit(aud)
{
       var region="";
                if(document.Hrm_Pay_Fixation_Emp_Status_Report.chkregion.length > 0)
                {
                            for(i=0;i<document.Hrm_Pay_Fixation_Emp_Status_Report.chkregion.length;i++)
                            {
                                    if(document.Hrm_Pay_Fixation_Emp_Status_Report.chkregion[i].checked==true)
                                            region= region+document.Hrm_Pay_Fixation_Emp_Status_Report.chkregion[i].value +",";
                            }
                            
                            if(region!="")
                            {
                                 if(auditflag==true && aud=='null')
                                {
                                         var iframe=document.getElementById("diviframeaudit");
                                         iframe.style.visibility='visible';
                                         iframe.focus();
                                         document.Hrm_Pay_Fixation_Emp_Status_Report.cmbdivision.disabled=false;
                                         document.Hrm_Pay_Fixation_Emp_Status_Report.cmbcircle.disabled=false; 
                                }
                                region=region.substring(0,region.length-1);
                                //var url="../../../../../../ListofEmpValidationSummaryServ.rep?OLevel=circle&regions="+region;
                                
                                var url="../../../../Hrm_Pay_Fixation_Emp_Status_Report?OLevel=audit&regions="+region;
                              // document.Hrm_Pay_Fixation_Emp_Status_Report.cmbregion.focus();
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
                                            document.Hrm_Pay_Fixation_Emp_Status_Report.cmbdivision.disabled=false;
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
                                document.Hrm_Pay_Fixation_Emp_Status_Report.cmbdivision.disabled=false;
                                document.Hrm_Pay_Fixation_Emp_Status_Report.cmbaudit.focus();
                                alert('Please Select a Region');
                            }
            }
            else
            {
            
                             if(document.Hrm_Pay_Fixation_Emp_Status_Report.chkregion.checked==true)
                             {
                                            region= document.Hrm_Pay_Fixation_Emp_Status_Report.chkregion.value ;
                                    
                                    
                                         if(auditflag==true && aud=='null')
                                        {
                                               
                                                 var iframe=document.getElementById("diviframeaudit");
                                                    iframe.style.visibility='visible';
                                                  iframe.focus();
                                                   document.Hrm_Pay_Fixation_Emp_Status_Report.cmbdivision.disabled=false;
                                        }
                                        var url="../../../../Hrm_Pay_Fixation_Emp_Status_Report?OLevel=audit&regions="+region;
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
                                                    
                                                    document.Hrm_Pay_Fixation_Emp_Status_Report.cmbaudit.disabled=false;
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
                                document.Hrm_Pay_Fixation_Emp_Status_Report.cmbdivision.disabled=false;
                                document.Hrm_Pay_Fixation_Emp_Status_Report.cmbaudit.focus();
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

       
       
     // if(document.Hrm_Pay_Fixation_Emp_Status_Report.chkregion)
     // {
      
         
           
               if(document.Hrm_Pay_Fixation_Emp_Status_Report.chkregion.length)
              {
              
                
             
                            for(i=0;i<document.Hrm_Pay_Fixation_Emp_Status_Report.chkregion.length;i++)
                            {
                             
                                    if(document.Hrm_Pay_Fixation_Emp_Status_Report.chkregion[i].checked==true)
                                            region= region+document.Hrm_Pay_Fixation_Emp_Status_Report.chkregion[i].value +",";
                                            //alert('region...'+region);
                                         
                                    
                            }
                 }
       // }
       
     
       
      if(document.Hrm_Pay_Fixation_Emp_Status_Report.chkcircle)
      {
      
            if(document.Hrm_Pay_Fixation_Emp_Status_Report.chkcircle.length)
            {
            
                            for(i=0;i<document.Hrm_Pay_Fixation_Emp_Status_Report.chkcircle.length;i++)
                            {
                                    if(document.Hrm_Pay_Fixation_Emp_Status_Report.chkcircle[i].checked==true)
                                            circle= circle+document.Hrm_Pay_Fixation_Emp_Status_Report.chkcircle[i].value +",";
                                  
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
                              
                              var url="../../../../Hrm_Pay_Fixation_Emp_Status_Report?OLevel=lab&circles="+circle+"&regions="+region;
                             //alert(url);
                              
                              // document.Hrm_Pay_Fixation_Emp_Status_Report.cmbregion.focus();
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
                                            
                                            //var type=document.Hrm_Pay_Fixation_Emp_Status_Report.cmbolevel.options[document.Hrm_Pay_Fixation_Emp_Status_Report.cmbolevel.selectedIndex].value;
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
                                document.Hrm_Pay_Fixation_Emp_Status_Report.cmblab.focus();
                                alert('Please Select a Circle');
                            }
                           // alert("circles:"+circle);
                }
                else
                {
                
                             if(document.Hrm_Pay_Fixation_Emp_Status_Report.chkcircle.checked==true)
                             {
                                            circle= document.Hrm_Pay_Fixation_Emp_Status_Report.chkcircle.value ;
                                    
                           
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
                                      var url="../../../../Hrm_Pay_Fixation_Emp_Status_Report?OLevel=lab&circles="+circle;
                                      //alert(url);
                                      // document.Hrm_Pay_Fixation_Emp_Status_Report.cmbregion.focus();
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
                                                    //var type=document.Hrm_Pay_Fixation_Emp_Status_Report.cmbolevel.options[document.Hrm_Pay_Fixation_Emp_Status_Report.cmbolevel.selectedIndex].value;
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
                                document.Hrm_Pay_Fixation_Emp_Status_Report.cmblab.focus();
                                alert('Please Select a Circle');
                            }
                           // alert("circles:"+circle);
                
                }
            
      }
   
}
