
import {useState} from "react";
import api from "./api";
export default ()=>{
 const [title,set]=useState("");
 return<div>
 <input value={title} onChange={e=>set(e.target.value)}/>
 <button onClick={()=>api.post("/tasks",{title}).then(()=>location.href="/")}>save</button>
 </div>
}
