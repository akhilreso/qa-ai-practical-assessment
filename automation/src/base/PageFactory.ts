import { Page } from '@playwright/test';
import { LoginPage } from '../pages/LoginPage';
import { RegisterPage } from '../pages/RegisterPage';
import { HomePage } from '../pages/HomePage';
import { ProductPage } from '../pages/ProductPage';
import { CartPage } from '../pages/CartPage';
import { CheckoutPage } from '../pages/CheckoutPage';
import { InvoicePage } from '../pages/InvoicePage';

export class PageFactory {
  constructor(private readonly page: Page) {}

  getLoginPage(): LoginPage {
    return new LoginPage(this.page);
  }

  getRegisterPage(): RegisterPage {
    return new RegisterPage(this.page);
  }

  getHomePage(): HomePage {
    return new HomePage(this.page);
  }

  getProductPage(): ProductPage {
    return new ProductPage(this.page);
  }

  getCartPage(): CartPage {
    return new CartPage(this.page);
  }

  getCheckoutPage(): CheckoutPage {
    return new CheckoutPage(this.page);
  }

  getInvoicePage(): InvoicePage {
    return new InvoicePage(this.page);
  }
}
