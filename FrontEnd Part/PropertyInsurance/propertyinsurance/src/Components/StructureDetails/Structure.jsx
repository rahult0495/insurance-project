import React, { useState } from 'react';
import './Structure.css';
import Popup from 'reactjs-popup';
import { marketValueRegex, carpetAreaRegex, pinCodeRegex } from '../ValidationRegEx';
import { useNavigate } from 'react-router-dom';

const Structure = () => {
  const [marketValue, setMarketValue] = useState('');
  const [carpetArea, setCarpetArea] = useState('');
  const [pincode, setPincode] = useState('');
  const [buildingAge, setBuildingAge] = useState('Select');
  const [floodsEffected, setFloodsEffected] = useState('Select');
  const [security, setSecurity] = useState('Select');
  const [salaried, setSalaried] = useState('Select');

  const [errors, setErrors] = useState({});
  const [isInsurable, setIsInsurable] = useState(true);
  const [isSalaried, setIsSalaried] = useState(true);
  const [popupOpen, setPopupOpen] = useState(false);

  const navigate = useNavigate(); 

  const handleSubmit = (e) => {
     

    const newErrors = {};

    // Validate market value (must be between 100,000 and 99,999,999)
    if (!marketValueRegex.test(marketValue)){// || marketValue <= 100000 || marketValue >= 99999999) {
      newErrors.marketValue = 'Market value should be between Rs. 100,000 and Rs. 99,999,999.';
    }

    // Validate carpet area (must be positive and non-zero)
    if (!carpetAreaRegex.test(carpetArea)){//} || carpetArea <=100 || carpetArea>=10000) {
      newErrors.carpetArea = 'Carpet area should be a positive number greater than zero.';
    }

    // Validate pincode (must be a 6-digit number starting with a non-zero digit)
    if (!pinCodeRegex.test(pincode)){//} || pincode <= 0) {
      newErrors.pincode = 'Pincode should be a 6-digit number starting with a non-zero digit.';
    }

    
    if (Object.keys(newErrors).length > 0) {
      setErrors(newErrors);
    } else {
      navigate('/quotation',{
        state:{marketValue, carpetArea, pincode, buildingAge}
      });
  }
};

  const handleFloodsChange = (e) =>{
    const value = e.target.value;

    setFloodsEffected(value);

    if(value === 'Yes'){
    setPopupOpen(true);
    setIsInsurable(false);
  } else {
    setIsInsurable(true);
  }
};

const handleSalariedPerson = (e) =>{
  const value = e.target.value;
  setSalaried(value);

  if(value === "No"){
    setPopupOpen(true);
    setIsSalaried(false);
  } else{
    setIsSalaried(true);
  }

  e.preventDefault();

}

  return (
    <div className="property-details-container">
      <h1 className="page-title">PROPERTY DETAILS <span role="img" aria-label="house">🏠</span></h1>

      <div className="details-section">
        <div className="section-title">Structure And Details</div>
        <form className="form-section" onSubmit={handleSubmit}>
        
          <label>
            Current Market Value (Rs.):
            <input
              type="number"
              value={marketValue}
              onChange={(e) => {
                const value = e.target.value;
                setMarketValue(value);
                if (!marketValueRegex.test(value)) {
                  setErrors(prev => ({
                    ...prev,
                    marketValue: 'Market value should be between Rs. 100,000 and Rs. 99,999,999.'
                  }));
                } else if (value === '0') {
                  setErrors(prev => ({
                    ...prev,
                    marketValue: 'Market value cannot be 0.'
                  }));
                } else {
                  setErrors(prev => ({ ...prev, marketValue: '' }));
                }
              }}
              placeholder="Enter market value"
              required
              min="100000"
              max="99999999"
            />
            {errors.marketValue && <div className="error">{errors.marketValue}</div>}
          </label>

          <label>
            Carpet Area (sqft):
            <input
              type="number"
              value={carpetArea}
              onChange={(e) => {
                const value = e.target.value;
                setCarpetArea(value);
                if (!carpetAreaRegex.test(value)) {
                  setErrors(prev => ({
                    ...prev,
                    carpetArea: 'Carpet Area should be between 100sft and 10000sft.'
                  }));
                } else if (value === '0') {
                  setErrors(prev => ({
                    ...prev,
                    carpetArea: 'Carpet Area cannot be 0.'
                  }));
                } else {
                  setErrors(prev => ({ ...prev, carpetArea: '' }));
                }
              }}
              placeholder="Enter Carpet Area"
              required
              min="100"
              max="10000"
            />
            {errors.carpetArea && <div className="error">{errors.carpetArea}</div>}
          </label>


          <label>
            Pincode:
            <input
              type="number"
              value={pincode}
              onChange={(e) => {
                const value = e.target.value;
                setPincode(value);
          
              if (!pinCodeRegex.test(value)) {
               setErrors(prev => ({
                   ...prev,
                  pincode: 'Pincode must be exactly 6 digits and cannot start with 0.'
              }));
              } else {
                   setErrors(prev => ({ ...prev, pincode: '' }));
                }
             }}
             placeholder="Enter pincode"
             required
            />
              {errors.pincode && <div className="error">{errors.pincode}</div>}
           </label>

          <label>
            Age Of The Building:
            <select
              value={buildingAge}
              onChange={(e) => setBuildingAge(e.target.value)}
            >
              <option value="Select" disabled>Select</option>
              <option value="0 to 5 Years">0 to 5 Years</option>
              <option value="5 to 10 Years">5 to 10 Years</option>
              <option value="10 to 20 Years">10 to 20 Years</option>
              <option value="20+ Years">20+ Years</option>
            </select>
          </label>

          <label>
            Has Your Property Effected With Floods in Last 5 years?
            <select
              value={floodsEffected}
              onChange= {handleFloodsChange}
            >
              <option value="Select" disabled>Select</option>
              <option value="No">No</option>
              <option value="Yes">Yes</option>
            </select>
          </label>

      <div className="Details Section">
        <div className="section-title">Security Measurement</div>
        {/* <form className="form-section" onSubmit={handleSubmit}> */}
          <label>
            24/7 Security
            <select value ={security} onChange={(e) => setSecurity(e.target.value)}>
              <option value="Select" disabled>Select</option>
              <option value = "Yes">Yes</option>
              <option value = "No">No</option>
            </select>
          </label>

          <label>
            Salaried Person
            <select value={salaried} onChange={handleSalariedPerson}>
              <option value="Select" disabled>Select</option>
              <option value = "Yes">Yes</option>
              <option value = "No">No</option>
            </select>
          </label>
        {/* </form> */}
      </div>

      <button type="submit" className="view-quotes" disabled={!isInsurable||!isSalaried}>
            View Quotes
          </button>
          </form>
      </div>
      
          <Popup open={popupOpen} onClose={() => setPopupOpen(false)} modal>
            <div>
              <h3>This property cannot be insured  </h3>
              <button className="popup-button"onClick={() => setPopupOpen(false)}>Close</button>
            </div>
          </Popup>
    </div>
  );
};

export default Structure;