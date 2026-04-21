import React from 'react'


function PaymentMethod() {

const handleClick= () =>{
const var4 = 'https://api.razorpay.com/v1/payments/qr_codes/qr_FuZIYx6rMbP6gs';
const options = {
key: 'rzp_test_Su4WV4zdBIGTmZ',
entity: var4,
amount: 50000,
name: 'Ramana Soft Insurance Company',
description: 'IS A INSURANCE COMPANY',
image: "",
handler: function (response) {
alert(response.razorpay_payment_id);
},

prefill: {
name: "Rahul",
email: "rahulact777@gmail.com",
contact: 8886000601,
},
notes: {
address: '404, Aditya Trade Center, Ameerpet, Hyderabad ',
},
theme: {
color: '#20c997',
},
}
var pay = new window.Razorpay(options);
pay.open();

}
  
    return (
      <div>
    <h1>Payment Method </h1>  

    <button onClick={handleClick}>Make Payment</button>

    </div>
  );
}

export default PaymentMethod;