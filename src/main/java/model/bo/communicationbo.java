package model.bo;

import model.dao.communicationdao; 
import model.bean.baiviet; 
import java.util.ArrayList;

public class communicationbo {
    
    communicationdao dao = new communicationdao();
    public ArrayList<baiviet> getBaiVietByStatus(int status) {
        if (status < 0) {
            return new ArrayList<>();
        }
        return dao.getBaiVietByStatus(status);
    }
}