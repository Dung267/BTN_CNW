package model.bo;

import model.bean.baiviet; 
import model.dao.processinsertdao; 

public class processinsertbo {
    
	processinsertdao baiVietDao = new processinsertdao();

    public boolean insertNewPost(String title, String authorIdStr, String danhmucIdStr, String content, String statusStr) {
        
        int authorId, danhmucId, status;
        
        try {
            authorId = Integer.parseInt(authorIdStr);
            danhmucId = Integer.parseInt(danhmucIdStr);
            status = Integer.parseInt(statusStr);
            
            if (title == null || title.isEmpty() || content == null || content.isEmpty() || authorId <= 0) {
                 return false;
            }
            
        } catch (NumberFormatException e) {
            System.err.println("Lỗi BO: ID Tác giả, Danh mục, hoặc Status không hợp lệ.");
            return false;
        }
        
        baiviet newPost = new baiviet();
        newPost.setTieude(title);
        newPost.setTacgiaId(authorId);
        newPost.setDanhmucid(danhmucId);
        newPost.setNoidung(content);
        newPost.setStatus(status);
        
        return baiVietDao.insertBaiViet(newPost);
    }
}