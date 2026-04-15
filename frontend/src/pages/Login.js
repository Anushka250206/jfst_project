
import {useState} from "react";
import axios from "../services/api";

export default function Login(){
 const [email,setEmail]=useState("");
 const [password,setPassword]=useState("");

 const login=()=>{
  axios.post("/auth/login",{email,password})
  .then(res=>alert(res.data));
 };

 return(
  <div>
   <input onChange={e=>setEmail(e.target.value)} placeholder="email"/>
   <input type="password" onChange={e=>setPassword(e.target.value)} placeholder="password"/>
   <button onClick={login}>Login</button>
  </div>
 );
}
