package model.bo;

import java.util.ArrayList;
import model.bean.baiviet;
import model.dao.searchdao;

public class searchbo {
    searchdao dao = new searchdao();

    public ArrayList<baiviet> search(String keyword, String sortby) {
        return dao.search(keyword, sortby);
    }
}

