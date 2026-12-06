package crmtheater.layer.domain.entity;

public class UserTokenEntity {
    private int userId;
    private String token;
    private String refreshToken;
    private int expiredAt;

    public UserTokenEntity(int userId, String token, String refreshToken, int expiredAt) {
        this.userId = userId;
        this.token = token;
        this.refreshToken = refreshToken;
        this.expiredAt = expiredAt;
    }

    public int getUserId() {
        return userId;
    }

    public void setUserId(int userId) {
        this.userId = userId;
    }

    public String getToken() {
        return token;
    }

    public void setToken(String token) {
        this.token = token;
    }

    public String getRefreshToken() {
        return refreshToken;
    }

    public void setRefreshToken(String refreshToken) {
        this.refreshToken = refreshToken;
    }

    public int getExpiredAt() {
        return expiredAt;
    }

    public void setExpiredAt(int expiredAt) {
        this.expiredAt = expiredAt;
    }
}
