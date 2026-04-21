import React from 'react'
import './App.css';
//import { Routes, Route } from 'react-router-dom';
import Structure from './Components/StructureDetails/Structure';
import Quotation from './Components/QuotationPage/Quotation';
import { Route, Routes } from 'react-router-dom';
import CustomerDetails from './Components/CustomerDetails/CustomerDetails';
import PaymentMethod from './Components/PaymentMethod/PaymentMethod';
import Profile from './Components/Profile/Profile';

// import Structure from './StructureDetails/Structure';

  const App = ()=> {

    return(
      <Routes>
        <Route path='/' element={<Structure />}/>
        <Route path='/quotation' element={<Quotation />}/>
        <Route path='/customerDetails' element={<CustomerDetails />}/>
        <Route path='/paymentMethod' element={<PaymentMethod />} />
        <Route path='/profile' element={<Profile />} />
      </Routes>
    );
  }
  

  export default App;
