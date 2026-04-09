package Problem4;

import java.time.LocalDate;

public class Order {
    private String typeSession;
    private int sessionDuration;
    private LocalDate date;
    public Order(String typeSession, int sessionDuration, LocalDate date) {
        this.typeSession = typeSession;
        this.sessionDuration = sessionDuration;
        this.date = date;
    }
    public String getTypeSession() {
        return typeSession;
    }
    public void setTypeSession(String typeSession) {
        this.typeSession = typeSession;
    }
    public int getSessionDuration() {
        return sessionDuration;
    }
    public void setSessionDuration(int sessionDuration) {
        this.sessionDuration = sessionDuration;
    }
    public LocalDate getDate() {
        return date;
    }
    public void setDate(LocalDate date) {
        this.date = date;
    }
    
}
