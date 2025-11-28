package model.bo;

import model.bean.user; 
import model.dao.*;

public class checkloginbo {

    private checklogindao checklogindao = new checklogindao(); 

    public user isValidUser(String username, String rawPassword) {
        if (username == null || username.trim().isEmpty() || rawPassword == null || rawPassword.isEmpty()) {
            return null;
        }

        user user = checklogindao.checkLoginDao(username, rawPassword);

        if (user != null && user.isActive()) {
             return user;
        } else {
             return null;
        }
    }

}