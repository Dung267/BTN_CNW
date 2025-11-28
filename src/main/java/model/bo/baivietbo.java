package model.bo;

import model.dao.baivietdao;
import model.bean.baiviet;
import java.util.ArrayList;

public class baivietbo {
    
	baivietdao dao = new baivietdao();
    
	public ArrayList<baiviet> getBaiVietByRole(int userId) {
        if (userId == 1) {
            return dao.getAllBaiViet();
        } else if (userId > 1) {
            return dao.getBaiVietByAuthorId(userId);
        } else {
            return new ArrayList<>();
        }
    }
}