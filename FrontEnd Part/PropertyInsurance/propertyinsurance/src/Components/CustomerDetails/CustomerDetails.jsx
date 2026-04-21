import React, { useState } from 'react';
import { useLocation, useNavigate } from 'react-router-dom';

function CustomerDetails() {
const location = useLocation();
const navigate= useNavigate();
const {fullName, email, mobileNo, marketValue, carpetArea, pincode, buildingAge, premium, selectedYears} = location.state || {};
const[aboveIsCurrentAddress, setAboveIsCurrentAddress]= useState('Select');
const[alternateAddress, setAlternateAddress] = useState({
  houseNo: '',
  street: '',
  city: '',
  state: '',
  pincode: ''
});

const handleAlternateAddressChange = (e) =>{
  const{name, value} =e.target;
  setAlternateAddress(prevState => ({...prevState, [name]:value}));
};

const handlePaymentRedirect = () =>{
  navigate('/paymentMethod');
}


  return (
    <div>
        <div className="Property-details">
        <h2>Property Details</h2>
        <p><strong>Market Value:</strong> Rs. {marketValue}</p>
        <p><strong>Carpet Area:</strong> {carpetArea} sqft</p>
        <p><strong>Building Age:</strong> {buildingAge}</p>
    </div>

        <div className="Premium-Details">
        <h2>Premium Details</h2>
        <p><strong>Premium: </strong>Rs. {premium}</p>
        <p><strong>Selected Years: </strong> {selectedYears}</p>
        </div>

        <div className="form-section">
          <h3>Customer Information</h3>
          <form>
            <label>
              Full Name as per PAN Card:
              <input 
              type="text" 
              value={fullName} readOnly 
              required
              />
            </label>

            <label>
              PAN Card No:
              <input type="text" 
              placeholder='Enter PAN card No' 
              required
              />
            </label>

            <label>
              Email:
              <input type='text' 
              value={email} readOnly
              required
              />
            </label>

            <label>
              Date of Birth:
              <input type='text' 
              placeholder='dd/mm/yyyy' 
              required
              />
            </label>

            <label>
              Mobile No:
              <input type='text' 
              value={mobileNo} readOnly
              required />
            </label>

        <div className="property-details">
          <h3>Property Address</h3>
          <label>
            House No:
            <input type='text' placeholder='House No*'
            required />
          </label>
          <label>
            Street:
            <input type='text' placeholder='Street*' required />
          </label>
          <label>
            City:
            <input type='text' placeholder='City*' required/>
          </label>
          <label>
            State:
            <input type='text' placeholder='State*' required/>
          </label>
          <label>
            Pincode:
            <input type='text' value={pincode} readOnly/>
          </label>
          <label>
            Is Above Address same as Current Address?
            <select value={aboveIsCurrentAddress}
            onChange={(e) => setAboveIsCurrentAddress(e.target.value)}>
              <option value="Select" disabled>Select</option>
              <option value="Yes">Yes</option>
              <option value="No"> No</option>
            </select>
          </label>
        </div>

        {aboveIsCurrentAddress === 'No'&& (
          <div className='alternate-address'>
            <h3>Alternate Address Details</h3>
            <label>
              House No:
              <input type='text' 
              name='houseNo' 
              value={alternateAddress.houseNo}
              onChange={handleAlternateAddressChange}
              placeholder='House No*' 
              required
              /> 
            </label>

            <label>
              Street:
              <input type='text'
              name='street'
              value={alternateAddress.street}
              onChange={handleAlternateAddressChange}
              placeholder='Street*' 
              required
              />
            </label>

            <label>
              City:
              <input type='text'
              name='city'
              value={alternateAddress.city}
              onChange={handleAlternateAddressChange}
              placeholder='City*'
              required
               />
            </label>

            <label>
              State:x``
              <input type='text'
              name='state'
              value={alternateAddress.state}
              onChange={handleAlternateAddressChange}
              placeholder='state*' 
              required
              />
            </label>

            <label>
              Pincode:
              <input type='text'
              name='pincode'
              value={alternateAddress.pincode}
              onChange={handleAlternateAddressChange}
              placeholder='pincode*'
              required
              />
            </label>
          </div>
        )}

          <button type='button' onClick={handlePaymentRedirect}>Make Payment</button>
        </form>
    </div>
    </div>
  )
}


export default CustomerDetails;
