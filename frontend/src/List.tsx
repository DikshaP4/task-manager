
import {useEffect,useState} from "react";
import api from "./api";
export default function List(){
 const [tasks,set]=useState<any[]>([]);
 const load=()=>api.get("/tasks").then(r=>set(r.data.content));
 useEffect(load,[]);
 return<div>
 <a href="/new">Add</a>
 {tasks.map(t=>
 <div key={t.id}>
 <input type="checkbox" checked={t.isCompleted}
 onChange={()=>api.put(`/tasks/${t.id}`,{...t,isCompleted:!t.isCompleted}).then(load)}/>
 {t.title}
 </div>)}
 </div>
}
