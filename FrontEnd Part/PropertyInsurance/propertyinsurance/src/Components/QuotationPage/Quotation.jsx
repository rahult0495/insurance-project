
import { useCallback, useEffect, useState } from 'react';
import { useLocation } from 'react-router-dom';
import SignUp from '../SignUpPage/SignUp';
import './Quotation.css'

const QuotationPage = () => {
  const location = useLocation();
  const { marketValue, carpetArea, pincode, buildingAge} = location.state || {};
  const [selectedYears, setSelectedYears] = useState('Select');
  const [premium, setPremium] = useState(null);
  const [isModalOpen, setIsModalOpen] = useState(false);
  

  const calculatePremium =useCallback(()=>{
    const baseRate = 0.025;
    const areaRate = 0.1;
    const numericBuildingAge = getNumericBuildingAge(buildingAge);
    const ageFactor = getAgeFactor(numericBuildingAge);
    const discountFactor = getDiscountFactor(selectedYears);


    let basePremium = (baseRate*marketValue) + (areaRate*carpetArea);
    basePremium += (basePremium*ageFactor);

    const discountedPremium = basePremium-(basePremium*discountFactor);

    setPremium(discountedPremium.toFixed(2));
  }, [marketValue,carpetArea, buildingAge, selectedYears]);

  const getNumericBuildingAge=(ageString) =>{
    if(ageString.includes("0 to 5 Years")){
      return 5;
    } else if(ageString.includes("5 to 10 Years")){
      return 10;
    } else if(ageString.includes("10 to 20 Years")){
      return 20;
    } else if(ageString.includes("20+Years")){
      return 21;
    }
      return 21;
  }

  const getAgeFactor=(numericBuildingAge) =>{
    if(numericBuildingAge<=5){
      return 0;
    } else if(numericBuildingAge<=10){
      return 0.10;
    } else if(numericBuildingAge<=20){
      return 0.20;
    } else {
      return 0.30;
    }
  }

  const getDiscountFactor=(years) =>{
    switch(years){
      case '1' :
        return 0;
      case '2' :
        return 0.05;
      case '3' :
        return 0.06;
      case '4' :
        return 0.07;
      case '5' :
        return 0.08;
      default :
        return 0.0;
    }
  };

  useEffect(() => {
    calculatePremium();
  }, [calculatePremium]);

  const handleBuyNow= () =>{
    setIsModalOpen(true);
    
  };

  const closeModal = ()=>{
    setIsModalOpen(false);
  };


   return (
    <div className="quotation-card">
    <div className="quotation-header">
      <div className="quotation-title">
        RamanaSecure Living
      </div>
    </div>

     
      <div className="quotation-details">
        <p><strong>Market Value:</strong> Rs. {marketValue}</p>
        <p><strong>Carpet Area:</strong> {carpetArea} sqft</p>
        <p><strong>Pincode:</strong> {pincode}</p>
        <p><strong>Building Age:</strong> {buildingAge}</p>
      </div>

        <div className="quotation-action">
          {/* <strong>Select Insurance Term(Years): </strong> */}
          <select value={selectedYears} onChange={(e) =>setSelectedYears(e.target.value)}>
            <option value="Select" disabled>Select</option>
            <option value="1">1 Year</option>
            <option value="2">2 Years</option>
            <option value="3">3 Years</option>
            <option value="4">4 Years</option>
            <option value="5">5 Years</option>
          </select>
        
          <button className="Buy Now" onClick={handleBuyNow}>Buy Now</button>

        </div>

        <div className="Premium-Section">
          <p><strong>Premium Amount Per Annum: </strong> {premium ? `Rs. ${premium}` : 'Calculating...'} </p>
        </div>
        
         {isModalOpen && <SignUp 
                      closeModal = {closeModal}
                      selectedYears= {selectedYears}
                      premium = {premium} />}  

        </div>

  );
};

export default QuotationPage;