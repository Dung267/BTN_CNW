package model.bo;

import model.dao.insertdao;
import model.bean.danhmuc;
import java.util.ArrayList;

public class insertbo {
    insertdao dao = new insertdao();

    public ArrayList<danhmuc> getAllDanhMuc() {
        return dao.getAllDanhMuc();
    }
}
