import React from 'react'
import { useLocation } from 'react-router-dom'

function Profile() {

  const location = useLocation();
  const{marketValue, carpetArea, pincode, buildingAge}= location.state|| {};
  const{fullName, mobileNo, email, premium, selectedYears}= location.state || {};

  return (
    <div className="quotation-details">
      <div>
        <p><strong>Market Value:</strong> Rs. {marketValue}</p>
        <p><strong>Carpet Area:</strong> {carpetArea} sqft</p>
        <p><strong>Pincode:</strong> {pincode}</p>
        <p><strong>Building Age:</strong> {buildingAge}</p>
      </div>

    <div className='Customer Details'>
    <p><strong>Full Name:</strong>{fullName}</p>
    <p><strong>Mobile No:</strong>{mobileNo}</p>
    <p><strong>Email:</strong>{email}</p>
    <p><strong>Premium:</strong> Rs. {premium}</p>
    <p><strong>Selected Years:</strong>{selectedYears}</p>
    </div>
    </div>
  )
}

export default Profile;