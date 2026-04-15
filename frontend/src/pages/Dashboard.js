
import {useEffect,useState} from "react";
import axios from "../services/api";

export default function Dashboard(){
 const [d,setD]=useState({});
 useEffect(()=>{axios.get("/admin/stats").then(res=>setD(res.data));},[]);
 return(
  <div>
   <h2>Dashboard</h2>
   <p>Users:{d.users}</p>
   <p>Events:{d.events}</p>
   <p>Registrations:{d.registrations}</p>
  </div>
 );
}
