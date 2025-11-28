package model.bo;

import java.util.ArrayList;
import model.bean.Comment;
import model.dao.CommentDAO;

public class CommentBO {
    private CommentDAO dao = new CommentDAO();

    public ArrayList<Comment> getCommentsByBaiviet(int baivietId) {
        return dao.getCommentsByBaiviet(baivietId);
    }

    public void addComment(Comment c) {
        dao.addComment(c);
    }
}
