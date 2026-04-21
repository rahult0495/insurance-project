export const marketValueRegex=/^[1-9][0-9]{5,8}$/;
export const carpetAreaRegex = /^[1-9][0-9]{2,4}$/;
export const pinCodeRegex = /^[1-9]{1}[0-9]{5}$/;
// export const emailRegex = /^[a-zA-z0-9._%+-]+@[a-zA-z0-9.-]\.[a-zA-Z{2,}]$/;

export const usernameRegex = new RegExp(/^[A-Za-z][A-Za-z. ]{1,30}[A-Za-z. ]$/);
export const emailRegex = new 
RegExp(/^(?!.*?\.\.)(?!.*?\.(_|_\.|\._))([a-zA-Z0-9]+[a-zA-Z]*)(?:[._][a-zA-Z0-9]+)?(?:[._]?[a-zA-Z0-9]+)?@[a-zA-Z.]+(?:_[a-zA-Z0-9]+)?\.[a-zA-Z]{2,3}$/);
export const mobileRegex = new RegExp(/^[6-9]{1}[0-9]{9}$/);