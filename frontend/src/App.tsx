
import {BrowserRouter,Routes,Route} from "react-router-dom";
import List from "./List";
import Form from "./Form";
export default ()=>(
<BrowserRouter>
<Routes>
<Route path="/" element={<List/>}/>
<Route path="/new" element={<Form/>}/>
</Routes>
</BrowserRouter>);
