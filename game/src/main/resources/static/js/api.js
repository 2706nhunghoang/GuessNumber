const BASE_URL = "http://localhost:8080/game";
class GameAPI {
    
    // Hàm gọi chung (Private helper)
    static async _request(endpoint, method, body = null) {
        const token = localStorage.getItem("token");
        const headers = { 'Content-Type': 'application/json' };
        
        if (token) headers['Authorization'] = `Bearer ${token}`;

        const config = { method, headers };
        if (body) config.body = JSON.stringify(body);

        try {
            const res = await fetch(`${BASE_URL}${endpoint}`, config);
            const data = await res.json();
            return data;
        } catch (error) {
            console.error("API Error:", error);
            return { code: 9999, message: "Connection Error" };
        }
    }

    static login(username, password) {
        return this._request('/auth/login', 'POST', { username, password });
    }

    static register(username, password, email, fullname) {
        return this._request('/user/register', 'POST', { username, password, email, fullname });
    }

    static getMe() {
        return this._request('/user/me', 'GET');
    }

    static getLeaderboard() {
        return this._request('/user/leaderboard', 'GET');
    }

    static guess(number) {
        return this._request('/user/guess', 'POST', { guess: number });
    }

    static buyTurns() {
        return this._request('/user/buy-turns', 'POST');
    }
    
    static logout(token) {
        return this._request('/auth/logout', 'POST', { token });
    }
}