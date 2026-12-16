import {Component} from '@angular/core';
import {bootstrapApplication} from '@angular/platform-browser';
import {FormsModule} from '@angular/forms';
import {MatButtonModule} from '@angular/material/button';
interface Department {id:number;name:string}
interface Employee {id:number;name:string;email:string;title:string;department:Department}
@Component({selector:'app-root',imports:[FormsModule,MatButtonModule],templateUrl:'./app.html'})
class App {
 token=''; admin=false; username='admin'; password=''; error=''; employees:Employee[]=[]; departments:Department[]=[]; stats={employees:0,departments:0}; q=''; filter=''; page=0; pages=0; editing:number|null=null; form={name:'',email:'',title:'',departmentId:0}; departmentName=''; departmentEdit:number|null=null;
 async api(path:string,method='GET',body?:unknown){const response=await fetch('/api'+path,{method,headers:{'Content-Type':'application/json',...(this.token?{Authorization:'Bearer '+this.token}:{})},body:body===undefined?undefined:JSON.stringify(body)});if(!response.ok){const data=await response.json().catch(()=>({}));if(response.status===401&&this.token)this.logout();throw Error(data.message||'Request failed: '+response.status);}return response.status===204?null:response.json();}
 async run(fn:()=>Promise<void>){this.error='';try{await fn();}catch(e){this.error=e instanceof Error?e.message:String(e);}}
 login(){return this.run(async()=>{const result=await this.api('/auth/login','POST',{username:this.username,password:this.password});this.token=result.token;this.admin=result.roles.includes('ROLE_ADMIN');this.password='';await this.refresh();});}
 logout(){this.token='';this.admin=false;this.employees=[];this.departments=[];this.reset();}
 async refresh(){const params=new URLSearchParams({q:this.q,page:String(this.page),size:'10'});if(this.filter)params.set('department',this.filter);const [list,departments,stats]=await Promise.all([this.api('/employees?'+params),this.api('/departments'),this.api('/stats')]);this.employees=list.content;this.pages=list.totalPages;this.departments=departments;this.stats=stats;if(this.page>0&&this.page>=this.pages){this.page=Math.max(0,this.pages-1);await this.refresh();}}
 search(){this.page=0;return this.run(()=>this.refresh());}
 move(n:number){this.page+=n;return this.run(()=>this.refresh());}
 edit(e:Employee){this.editing=e.id;this.form={name:e.name,email:e.email,title:e.title,departmentId:e.department.id};}
 reset(){this.editing=null;this.form={name:'',email:'',title:'',departmentId:0};}
 save(){return this.run(async()=>{await this.api('/employees'+(this.editing===null?'':'/'+this.editing),this.editing===null?'POST':'PUT',this.form);this.reset();await this.refresh();});}
 remove(e:Employee){if(confirm('Delete '+e.name+'?'))return this.run(async()=>{await this.api('/employees/'+e.id,'DELETE');await this.refresh();});}
 editDepartment(d:Department){this.departmentEdit=d.id;this.departmentName=d.name;}
 saveDepartment(){return this.run(async()=>{await this.api('/departments'+(this.departmentEdit===null?'':'/'+this.departmentEdit),this.departmentEdit===null?'POST':'PUT',{name:this.departmentName});this.departmentName='';this.departmentEdit=null;await this.refresh();});}
 removeDepartment(d:Department){if(confirm('Delete '+d.name+'?'))return this.run(async()=>{await this.api('/departments/'+d.id,'DELETE');this.filter='';await this.refresh();});}
}
bootstrapApplication(App).catch(console.error);
