package model.bo;

import model.bean.user; 
import model.dao.checkregisterdao; 

public class checkregisterbo {
    
    private checkregisterdao checkregisterdao = new checkregisterdao();

    public boolean isUsernameExists(String username) {
        return checkregisterdao.checkUsernameExists(username);
    }

    public boolean registerNewUser(user newUser) {
        return checkregisterdao.insertUser(newUser);
    }
}