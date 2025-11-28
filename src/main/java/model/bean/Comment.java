package model.bean;

import java.sql.Timestamp;

public class Comment {
    private int commentId;
    private int baivietId;
    private int userId;
    private String content;
    private Timestamp time;
    private String username;

    // Getter/Setter
    public int getCommentId() { return commentId; }
    public void setCommentId(int commentId) { this.commentId = commentId; }

    public int getBaivietId() { return baivietId; }
    public void setBaivietId(int baivietId) { this.baivietId = baivietId; }

    public int getUserId() { return userId; }
    public void setUserId(int userId) { this.userId = userId; }

    public String getContent() { return content; }
    public void setContent(String content) { this.content = content; }

    public Timestamp getTime() { return time; }
    public void setTime(Timestamp time) { this.time = time; }

    public String getUsername() { return username; }
    public void setUsername(String username) { this.username = username; }
}
