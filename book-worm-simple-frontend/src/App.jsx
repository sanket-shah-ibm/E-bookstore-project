import { Navigate, Route, Routes } from 'react-router-dom';
import Header from './components/Header';
import Catalogue from './pages/Catalogue';
import BookDetails from './pages/BookDetails';
import Auth from './pages/Auth';
import Cart from './pages/Cart';
import Payment from './pages/Payment';
import Success from './pages/Success';
import Orders from './pages/Orders';
import Admin from './pages/Admin';
const Protected = ({ children }) => localStorage.getItem('bookworm_token') ? children : <Navigate to="/login" replace />;
const AdminOnly = ({ children }) => {const user=JSON.parse(localStorage.getItem('bookworm_user')||'null');return localStorage.getItem('bookworm_token')&&user?.role==='ADMIN'?children:<Navigate to="/login" replace/>;};
export default function App(){return <><Header/><Routes><Route path="/" element={<Catalogue/>}/><Route path="/books/:id" element={<BookDetails/>}/><Route path="/login" element={<Auth/>}/><Route path="/register" element={<Auth register/>}/><Route path="/cart" element={<Protected><Cart/></Protected>}/><Route path="/payment" element={<Protected><Payment/></Protected>}/><Route path="/success" element={<Protected><Success/></Protected>}/><Route path="/orders" element={<Protected><Orders/></Protected>}/><Route path="/admin" element={<AdminOnly><Admin/></AdminOnly>}/><Route path="*" element={<Navigate to="/"/>}/></Routes></>}
