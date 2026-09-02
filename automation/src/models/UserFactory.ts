import { UserCredentials } from '../types';
import { generateUniqueEmail } from '../utils/retry';

export class UserDataBuilder {
  private user: UserCredentials = {
    email: generateUniqueEmail(),
    password: 'Welcome@123',
    firstName: 'Auto',
    lastName: 'Tester',
  };

  withEmail(email: string): this {
    this.user.email = email;
    return this;
  }

  withPassword(password: string): this {
    this.user.password = password;
    return this;
  }

  withName(firstName: string, lastName: string): this {
    this.user.firstName = firstName;
    this.user.lastName = lastName;
    return this;
  }

  build(): UserCredentials {
    return { ...this.user };
  }
}

export class UserFactory {
  static createValidUser(): UserCredentials {
    return new UserDataBuilder().build();
  }

  static createUserWithCredentials(email: string, password: string): UserCredentials {
    return new UserDataBuilder().withEmail(email).withPassword(password).build();
  }
}
