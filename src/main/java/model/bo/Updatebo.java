package model.bo;

import model.bean.baiviet;
import model.dao.Updatedao;

public class Updatebo {
	public baiviet getBaiVietById(int id) {
		Updatedao dao = new Updatedao();
        return dao.getBaiVietById(id);
    }
}
