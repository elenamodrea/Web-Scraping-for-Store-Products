
import "./App.css";
import Login from "./components/registration/login";
import {BrowserRouter as Router, Route, Routes} from 'react-router-dom'
import Register from "./components/registration/register";
import User from "./components/user";
import Product from "./components/Product";
function App() {

  return (
    <div>
        <Router>
            <Routes>
                <Route path='/' element={<User />} />
                <Route path='/login' element={<Login />} />
                <Route path='/register' element={<Register />} />
            </Routes>
        </Router>
    </div>
  );
}

export default App;
