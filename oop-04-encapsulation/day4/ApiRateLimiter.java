package day4;

public class ApiRateLimiter {
    private String apiKey;
    private int maxRequestsPerMinute;
    private int currentRequestCount;
    ApiRateLimiter(String apiKey, int maxRequestsPerMinute){
        this.apiKey = apiKey;
        //this.maxRequestsPerMinute = maxRequestsPerMinute;
        this.currentRequestCount = 0;
        if(maxRequestsPerMinute <= 0) {
            this.maxRequestsPerMinute = 10;
            System.out.println("Do not create a broken limiter");
        }
        else this.maxRequestsPerMinute = maxRequestsPerMinute;
    }
    public boolean allowRequest(){
        if(currentRequestCount < maxRequestsPerMinute){
            currentRequestCount++;
            System.out.println("[200 OK] Request allowed ("+currentRequestCount+" / "+maxRequestsPerMinute+")");
            return true;
        }
        System.out.println("[429 TOO MANY REQUESTS] Rate limit exceeded for key: "+apiKey);
        return false;
    }
    public int getRemainingRequests(){
        return maxRequestsPerMinute-currentRequestCount;
    }
    public void updateLimit(int newLimit){
        if(newLimit > 0) maxRequestsPerMinute = newLimit;
        else System.out.println("[ERROR] : Limit is negative");
    }
}
