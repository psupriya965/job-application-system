const API='/api/applications';
const STATUSES=['APPLIED','SHORTLISTED','INTERVIEW','OFFERED','HIRED','REJECTED'];
const $=s=>document.querySelector(s), dlg=$('#dlg'), form=$('#form');
const esc=s=>String(s??'').replace(/[&<>"']/g,c=>({'&':'&amp;','<':'&lt;','>':'&gt;','"':'&quot;',"'":'&#39;'}[c]));
STATUSES.forEach(s=>{$('#filter').add(new Option(s,s));form.status.add(new Option(s,s));});
async function load(){
  const q=$('#search').value.trim(), st=$('#filter').value, p=new URLSearchParams();
  if(st)p.set('status',st); else if(q)p.set('q',q);
  const list=await (await fetch(API+'?'+p)).json();
  $('#rows').innerHTML=list.map(a=>`<tr><td><b>${esc(a.candidateName)}</b><br><small>${esc(a.email)}</small></td>
   <td>${esc(a.position)}</td><td>${a.experienceYears??'-'} yrs</td><td>${esc(a.appliedDate)}</td>
   <td><span class="badge ${a.status}">${a.status}</span></td>
   <td><button class="sm ghost" onclick="edit(${a.id})">Edit</button><button class="sm danger" onclick="del(${a.id})">Delete</button></td></tr>`).join('');
  $('#empty').hidden=list.length>0; loadStats();
}
async function loadStats(){const s=await (await fetch(API+'/stats')).json();
  $('#stats').innerHTML=Object.entries(s).map(([k,v])=>`<div class="stat"><b>${v}</b><span>${k}</span></div>`).join('');}
function open(a={}){form.reset();$('#formTitle').textContent=a.id?'Edit Application':'New Application';
  for(const k of ['id','candidateName','email','phone','position','experienceYears','resumeLink','notes'])form[k].value=a[k]??'';
  form.status.value=a.status||'APPLIED';dlg.showModal();}
window.edit=async id=>open(await (await fetch(`${API}/${id}`)).json());
window.del=async id=>{if(confirm('Delete this application?')){await fetch(`${API}/${id}`,{method:'DELETE'});load();}};
form.onsubmit=async e=>{e.preventDefault();const d=Object.fromEntries(new FormData(form));const id=d.id;delete d.id;
  d.experienceYears=d.experienceYears===''?null:+d.experienceYears;
  const r=await fetch(id?`${API}/${id}`:API,{method:id?'PUT':'POST',headers:{'Content-Type':'application/json'},body:JSON.stringify(d)});
  if(!r.ok)return alert('Please check the form fields.');dlg.close();load();};
$('#newBtn').onclick=()=>open();$('#cancel').onclick=()=>dlg.close();
$('#search').oninput=load;$('#filter').onchange=load;load();
