package model.bean;

import java.sql.Timestamp;
import java.util.Date;

public class baiviet {
	private int baivietId; // Khóa chính (articleId)
	private String tieude; // Tiêu đề (title)
	private String noidung; // Nội dung (content)
	private int tacgiaId; // Khóa ngoại tác giả (authorId)
	private int status; // Trạng thái (status)
	private int loveCount; // Số lượt yêu thích/xem (viewCount)
	private Integer danhmucid; // Khóa ngoại danh mục (danhmucid) - Sử dụng Integer vì cột có thể NULL
	private Timestamp time; // Thời gian đăng (time)
	private String tacgiaName;
	
	private boolean favorite;

	public baiviet() {
		super();
	}

	public baiviet(int baivietId, String tieude, String noidung, int tacgiaId, int status, int loveCount, Integer danhmucid, Timestamp time) {
		this.baivietId = baivietId;
		this.tieude = tieude;
		this.noidung = noidung;
		this.tacgiaId = tacgiaId;
		this.status = status;
		this.loveCount = loveCount;
		this.danhmucid = danhmucid;
		this.time = time;
	}
	
	public baiviet(String tieude, String noidung, int tacgiaId, int status, Integer danhmucid) {
		this.tieude = tieude;
		this.noidung = noidung;
		this.tacgiaId = tacgiaId;
		this.status = status;
		this.danhmucid = danhmucid;
	}
	
	public String getTacgiaName() {
	    return tacgiaName;
	}

	public void setTacgiaName(String tacgiaName) {
	    this.tacgiaName = tacgiaName;
	}
	

	public int getBaivietId() {
		return baivietId;
	}

	public void setBaivietId(int baivietId) {
		this.baivietId = baivietId;
	}

	public String getTieude() {
		return tieude;
	}

	public void setTieude(String tieude) {
		this.tieude = tieude;
	}

	public String getNoidung() {
		return noidung;
	}

	public void setNoidung(String noidung) {
		this.noidung = noidung;
	}

	public int getTacgiaId() {
		return tacgiaId;
	}

	public void setTacgiaId(int tacgiaId) {
		this.tacgiaId = tacgiaId;
	}

	public int getStatus() {
		return status;
	}

	public void setStatus(int status) {
		this.status = status;
	}

	public int getLoveCount() {
		return loveCount;
	}

	public void setLoveCount(int loveCount) {
		this.loveCount = loveCount;
	}

	public Integer getDanhmucid() {
		return danhmucid;
	}

	public void setDanhmucid(Integer danhmucid) {
		this.danhmucid = danhmucid;
	}

	public Timestamp getTime() {
		return time;
	}

	public void setTime(Timestamp time) {
		this.time = time;
	}
	
	public boolean isFavorite() { return favorite; }
	public void setFavorite(boolean favorite) { this.favorite = favorite; }
	
	
	@Override
	public String toString() {
		return "baiviet [baivietId=" + baivietId + ", tieude=" + tieude + ", tacgiaId=" + tacgiaId + ", status=" + status
				+ ", loveCount=" + loveCount + ", danhmucid=" + danhmucid + ", time=" + time + "]";
	}
}