
import {useEffect,useState} from "react";
import axios from "../services/api";

export default function Events(){
 const [events,setEvents]=useState([]);
 useEffect(()=>{axios.get("/events").then(res=>setEvents(res.data));},[]);
 return(
  <div>
   <h2>Events</h2>
   {events.map(e=><div key={e.id}>{e.title}</div>)}
  </div>
 );
}
