package model.bo;

import java.util.ArrayList;

import model.bean.baiviet;
import model.dao.deletedao;

public class deletebo {

    private deletedao dao = new deletedao();

    public boolean deleteBaiViet(int id) {
        return dao.deleteBaiViet(id);
    }

}
