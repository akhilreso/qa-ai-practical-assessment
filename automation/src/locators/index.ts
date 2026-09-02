export const CommonLocators = {
  loader: '.spinner-border, [data-test="loader"]',
  notificationBar: '[data-test="notification-bar"]',
  modal: '.modal, [role="dialog"]',
  toast: '[data-test="notification-bar"], .toast, .alert',
};

export const FooterLocators = {
  footer: 'footer, [data-test="footer"]',
};

export const SearchLocators = {
  searchInput: '[data-test="search-query"]',
  categoryLinks: '[data-test^="category-"], label:has(input[type="checkbox"])',
};

export const HeaderLocators = {
  homeLink: '[data-test="nav-home"]',
  signInLink: '[data-test="nav-sign-in"]',
  signOutLink: '[data-test="nav-sign-out"]',
  cartLink: '[data-test="nav-cart"]',
  cartQuantity: '[data-test="cart-quantity"]',
  myAccountLink: '[data-test="nav-my-account"]',
  myInvoicesLink: '[data-test="nav-my-invoices"]',
  menuToggle: '[data-test="nav-menu"]',
  contactLink: '[data-test="nav-contact"], a[href*="contact"]',
  aboutLink: '[data-test="nav-about"], a[href*="about"]',
};

export const LoginLocators = {
  form: '[data-test="login-form"]',
  emailInput: '[data-test="email"]',
  passwordInput: '[data-test="password"]',
  submitButton: '[data-test="login-submit"]',
  registerLink: '[data-test="register-link"]',
  forgotPasswordLink: '[data-test="forgot-password-link"]',
};

export const RegisterLocators = {
  firstNameInput: '[data-test="first-name"]',
  lastNameInput: '[data-test="last-name"]',
  emailInput: '[data-test="email"]',
  passwordInput: '[data-test="password"]',
  phoneInput: '[data-test="phone"]',
  dobInput: '[data-test="dob"]',
  streetInput: '[data-test="street"]',
  houseNumberInput: '[data-test="house_number"]',
  cityInput: '[data-test="city"]',
  stateInput: '[data-test="state"]',
  countrySelect: '[data-test="country"]',
  postalCodeInput: '[data-test="postal_code"]',
  submitButton: '[data-test="register-submit"]',
};

export const ProductLocators = {
  productCards: '[data-test="product-card"], a[href*="/product/"]',
  productTitle: '[data-test="product-name"], .card-title',
  productName: '[data-test="product-name"]',
  productPrice: '[data-test="unit-price"]',
  productDescription: '[data-test="product-description"]',
  addToCartButton: '[data-test="add-to-cart"]',
  quantityInput: '[data-test="quantity"]',
  searchInput: '[data-test="search-query"]',
  searchSubmit: '[data-test="search-submit"]',
};

export const CartLocators = {
  productTitle: '[data-test="product-title"]',
  productQuantity: '[data-test="product-quantity"]',
  cartTotal: '[data-test="cart-total"]',
  proceedStep1: '[data-test="proceed-1"]',
  proceedStep2: '[data-test="proceed-2"]',
  proceedStep3: '[data-test="proceed-3"]',
  continueShopping: '[data-test="continue-shopping"]',
};

export const CheckoutLocators = {
  countrySelect: '[data-test="country"]',
  postalCodeInput: '[data-test="postal_code"]',
  houseNumberInput: '[data-test="house_number"]',
  streetInput: '[data-test="street"]',
  cityInput: '[data-test="city"]',
  stateInput: '[data-test="state"]',
  paymentMethodSelect: '[data-test="payment-method"]',
  finishButton: '[data-test="finish"]',
  confirmButton: '[data-test="confirm"], button:has-text("Confirm")',
  paymentSuccessMessage: 'text=Payment was successful',
};

export const InvoiceLocators = {
  invoiceNumber: '[data-test="invoice-number"]',
  invoiceStatus: '[data-test="invoice-status"]',
  invoiceTotal: '[data-test="invoice-total"]',
  successHeading: 'text=Thank you',
};
