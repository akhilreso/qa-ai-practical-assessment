const environment = Object.freeze({
  uiBaseUrl: process.env.UI_BASE_URL || 'https://practicesoftwaretesting.com',
  apiBaseUrl: process.env.API_BASE_URL || 'https://api.practicesoftwaretesting.com',
  customerEmail:
    process.env.TOOLSHOP_CUSTOMER_EMAIL || 'customer@practicesoftwaretesting.com',
  customerPassword: process.env.TOOLSHOP_CUSTOMER_PASSWORD || 'welcome01',
});

module.exports = { environment };
