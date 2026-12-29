package day4;

public class Main {
    /*
     Access-Modifier :-
     * private: Accessible only inside same class
     * default: Accessible inside same package only
     * protected: Accessible inside same package and subclass of different package
     * public: Accessible from anywhere
     */
    static void main() {
        ApiRateLimiter limiter = new ApiRateLimiter("Client_free_tier",3);
        for(int i=1;i<=5;i++){
            limiter.allowRequest();
        }
        limiter.updateLimit(-100);
        limiter.updateLimit(5);
        for(int i=1;i<=5;i++){
            limiter.allowRequest();
        }

        // currentRequestCount has private access, so it cannot be tampered from outside
        // limiter.currentRequestCount = 0;
    }
}
