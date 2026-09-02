export class TokenManager {
  private static instance: TokenManager;
  private tokens: Map<string, string> = new Map();

  static getInstance(): TokenManager {
    if (!TokenManager.instance) {
      TokenManager.instance = new TokenManager();
    }
    return TokenManager.instance;
  }

  setToken(key: string, token: string): void {
    this.tokens.set(key, token);
  }

  getToken(key: string): string | undefined {
    return this.tokens.get(key);
  }

  clearToken(key: string): void {
    this.tokens.delete(key);
  }

  clearAll(): void {
    this.tokens.clear();
  }
}
