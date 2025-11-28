package model.bo;
import model.dao.checkpostdao;

public class checkpostbo {
	checkpostdao dao = new checkpostdao();
	
	public boolean updateBaiVietStatus(int baivietId, int newStatus) {
		return dao.updateBaiVietStatus(baivietId, newStatus);
	}
	
	
}
