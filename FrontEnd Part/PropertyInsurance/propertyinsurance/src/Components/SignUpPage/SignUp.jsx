import React ,{useState} from "react";
import './SignUp.css';
import { emailRegex, mobileRegex, usernameRegex } from "../ValidationRegEx";
import { useLocation, useNavigate } from "react-router-dom";
import PropertyInsuranceService from "../ServiceFile/PropertyInsuranceService";





const SignUp = ({closeModal, premium, selectedYears}) => {
    
    const [fullName, setFullName] = useState('');
    const [email, setEmail] = useState('');
    const [mobileNo, setMobileNo] = useState('');
    const [errors, setErrors] = useState({});
    const [showLogin, setShowLogin]= useState(false);
    const [otp, setOtp]= useState('');
    
    const [isOtpSent, setIsOtpSent] = useState(false);
    const [otpError, setOtpError] = useState('');
    const [generatedOtp, setGeneratedOtp] = useState('');


    const location = useLocation();
    const{marketValue, carpetArea, pincode, buildingAge} = location.state || {};

    const navigate = useNavigate();

    const handleFormSubmit = (e) =>{
        e.preventDefault();

        const newErrors = {};

        if(!usernameRegex.test(fullName)){
            newErrors.fullName = "Enter a valid Name";
        }

        if(!emailRegex.test(email)){
            newErrors.email="Enter a valid email";
        }

        if(!mobileRegex.test(mobileNo)){
            newErrors.mobileNo="Mobile No must be 10 digits and does not start with 0";
        }

        if (Object.keys(newErrors).length > 0) {
            setErrors(newErrors);
          } else {
           // Create the data object
const data = {
    name: fullName,
    mobileNo: mobileNo,
    email: email,
};
console.log(data);
PropertyInsuranceService.createCustomerInCustomerSignup(data)
    .then((response) => {
       
        console.log("Response Data:"+response.data);
    })
    .catch((error) => {
     
        console.error("Request Error:", error);
    });

            navigate('/customerDetails',{
                state: {fullName, email, mobileNo, marketValue, carpetArea, pincode, buildingAge, premium, selectedYears}
            });
        }
        closeModal();
    };

    const handleLoginClick=() =>{
        setShowLogin(true);
    }

    const sendOtp = ()=>{
        PropertyInsuranceService.checkMobileNumber(mobileNo)
            
        .then(response => {
                if(response.data){
                    const randomOtp = Math.floor(1000 + Math.random() * 9000);
                    setGeneratedOtp(randomOtp);

                    PropertyInsuranceService.getOtp(mobileNo, randomOtp)
                    .catch((errors) =>{console.log(errors)})
                    console.log(randomOtp);
                    setIsOtpSent(true);
                    }
                 else{
                    setOtpError("Mobile NO. is not registered");
                }
            })

        .catch(error =>{
                console.error("Mobile No. verification error", error);
                setOtpError("Error checking mobile no. please try again");
            })
        
    };

    const verifyOtp =()=>{
        if(otp === generatedOtp.toString()){
            navigate('/profile', 
                {state: {marketValue, carpetArea, pincode, buildingAge}}
            );

        }else{
            setOtpError("Invalid Otp. Please try again");
        }
    };



    return(
        <div className="modal">
            <div className="modal-content">
                
                <span className="close" onClick={closeModal}>
                    &times;
                </span>
               
                <h2>Sign Up with RS</h2>
                
                
                <form onSubmit={handleFormSubmit}>
                    <label>Full Name
                    <input
                        type="text"
                        value={fullName}
                        onChange={(e) => {
                            const value = e.target.value;
                            setFullName(value);
                            if(!usernameRegex.test(value)){
                                setErrors(prev => ({
                                    ...prev,
                                    fullName: "Full Name canont contain numbers"
                                }));      
                            } else {setErrors(prev => ({...prev, fullName: ''}))
                        };
                        }}
                        placeholder="Full Name as per PAN CARD"
                        required
                     />
                     {errors.fullName && <div className="error">{errors.fullName}</div>}
                     </label>

                     <label>Email
                     <input
                        type="text"
                        value={email}
                        onChange={(e) => {
                            const value = e.target.value;
                            setEmail(value);
                        if(!emailRegex.test(value)){
                            setErrors(prev => ({...prev, email:'Example@email.com'}));
                        }else{
                            setErrors(prev =>({...prev, email:''}))
                        };
                        }}
                        placeholder="Enter Valid email address"
                        required
                    />
                    {errors.email && <div className="error">{errors.email}</div>}
                    </label>

                    <label>Mobile No
                    <input
                        type="text"
                        placeholder="Enter valid Mobile No."
                        value={mobileNo}
                        onChange={(e) => {
                            const value = e.target.value;
                            setMobileNo(value);
                        if(!mobileRegex.test(value)){
                            setErrors(prev => ({...prev, mobileNo:'Mobile must be 10 digits and does not start with 0'}))
                        }else{
                            setErrors(prev =>({...prev, mobileNo: ''}))
                        };
                        }}
                        required
                    />
                    {errors.mobileNo && <div className="errors">{errors.mobileNo}</div>}
                    </label>
                    


                    <button type="submit" onClick={handleFormSubmit} >Sign Up</button>
                    </form>
                

                <p>
                    Already have an account? <button onClick={handleLoginClick}> Login</button>
                </p>

                {showLogin && (
                    <div className="login-modal">
                        <h4>Login with Mobile Number</h4>
                        <input 
                            type="text"
                            value={mobileNo}
                            placeholder="Enter your Mobile Number"
                            onChange={(e) => setMobileNo(e.target.value)} 
                        />

                        <button onClick={sendOtp} disabled={!mobileRegex.test(mobileNo)}> Send OTP</button>

                        {isOtpSent && (
                            <>
                            <input 
                                type= "text"
                                value={otp}
                                placeholder="Enter OTP"
                                onChange={(e) => setOtp(e.target.value)} 
                            />

                            <button onClick={verifyOtp}>Verify OTP</button>
                            {otpError && <div className="error">{otpError} </div>}
                            </>
                        ) }
                    </div>
                )}
           
            </div>
        </div>
    );
};

export default SignUp;