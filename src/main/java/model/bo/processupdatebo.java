package model.bo;

import model.bean.baiviet;
import model.dao.processupdatedao;

public class processupdatebo {
   
    public boolean updateBaiViet(baiviet baiViet) {
    	processupdatedao dao = new processupdatedao();
        return dao.updateBaiViet(baiViet);
    }
}