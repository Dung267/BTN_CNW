<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html lang="en">
  <head>
    <meta charset="UTF-8" />
    <meta name="viewport" content="width=device-width, initial-scale=1.0" />
    <title>Document</title>
    <link rel="stylesheet" href="base.css" />
    <link rel="stylesheet" href="main.css" />
    <link
      rel="stylesheet"
      href="https://cdn.jsdelivr.net/npm/bootstrap-icons@1.13.1/font/bootstrap-icons.min.css"
    />
  </head>
  <body>
    <!-- Phần header  -->
    <div id="header">
      <div class="grid">
        <nav class="header-navbar">
          <ul class="header-navbar-list">
            <li class="header-navbar-item">
              <a href="#" class="header-navbar-item-link">Trang chủ</a>
            </li>
            <li class="header-navbar-item">
              <a href="#" class="header-navbar-item-link">Giới thiệu</a>
              <div class="header-navbar-sub-item">
                <a href="#activitive" class="header-navbar-sub-item-link"
                  >Hoạt động</a
                >
                <a href="#location" class="header-navbar-sub-item-link"
                  >Điểm đến</a
                >
                <a href="#food" class="header-navbar-sub-item-link">Ẩm thực</a>
                <a href="#news" class="header-navbar-sub-item-link"
                  >Tin tức & sự kiện</a
                >
              </div>
            </li>
            <li class="header-navbar-item">
              <a href="CommunicationServlet" class="header-navbar-item-link">Blog</a>   
            </li>
            <li class="header-navbar-item">
              <a href="#footer" class="header-navbar-item-link">Liên hệ</a>
            </li>
          </ul>

          <ul class="header-navbar-list">
            <li class="header-navbar-item">
              <a href="Login.jsp" class="header-navbar-item-link">Đăng nhập</a>
            </li>
            <li class="header-navbar-item header-navbar-item--separate">
              <a href="Register.jsp" class="header-navbar-item-link">Đăng ký</a>
            </li>
          </ul>
        </nav>
      </div>
    </div>
    <!-- Phần body: chứa các nội dung chính -->
    <div id="body">
      <div class="grid grid__full-width">
        <div class="banner">
          <div class="banner-content">
            <p class="banner-desc">
              Hội An - nơi giao thoa giữa lịch sử và văn hóa
            </p>
            <h1 class="banner-title">Khám phá vẻ đẹp của Hội An</h1>
            <div class="btn">
              <a class="btn-link" href="#">Khám phá ngay</a>
            </div>
          </div>
        </div>
      </div>
      <!-- Phần giới thiệu các hoạt động nổi bật -->
      <div class="grid" id="activitive">
        <div class="grid__row">
          <div class="grid__col-10">
            <div class="introduce">
              <div class="introduce-heading">
                <p class="introduce-title">Nơi tuyệt vời dành cho bạn</p>
                <h2 class="introduce-subtitle">Hoạt động nổi bật</h2>
              </div>
            </div>
          </div>
        </div>
        <div class="grid__row introduce-list">
          <div class="grid__col-2-4 introduce-item-wrap">
            <div class="introduce-item">
              <img
                src="https://image.vietnam.travel/sites/default/files/styles/article_photo_large/public/2017-11/things%20to%20do%20in%20hoi%20an%20vietnam-6.jpg?itok=m40t4SBp"
                alt="activity-1"
                class="introduce-item-img"
              />
              <h3 class="introduce-item-title">Đạp xe</h3>
              <span class="introduce-item-bonus"> Xem thêm </span>
            </div>
          </div>
          <div class="grid__col-2-4 introduce-item-wrap">
            <div class="introduce-item">
              <img
                src="https://cdn-i.vtcnews.vn/resize/th/upload/2024/11/21/hoi-6-20245163.jpg"
                alt="activity-1"
                class="introduce-item-img"
              />
              <h3 class="introduce-item-title">Tản bộ</h3>
              <span class="introduce-item-bonus"> Xem thêm </span>
            </div>
          </div>
          <div class="grid__col-2-4 introduce-item-wrap">
            <div class="introduce-item">
              <img
                src="https://dulichhangkhong.com.vn/ve-may-bay/vnt_upload/news/10_2023/binh_minh_tai_bai_bien_an_bang.png"
                alt="activity-1"
                class="introduce-item-img"
              />
              <h3 class="introduce-item-title">Tắm biển</h3>
              <span class="introduce-item-bonus"> Xem thêm </span>
            </div>
          </div>

          <div class="grid__col-2-4 introduce-item-wrap">
            <div class="introduce-item">
              <img
                src="https://cdn.tgdd.vn/Files/2023/01/31/1506256/tham-quan-lang-gom-thanh-ha-500-nam-tuoi-tai-hoi-an-202301311549271549.jpg"
                alt="activity-1"
                class="introduce-item-img"
              />
              <h3 class="introduce-item-title">Làm gốm</h3>
              <span class="introduce-item-bonus"> Xem thêm </span>
            </div>
          </div>

          <div class="grid__col-2-4 introduce-item-wrap">
            <div class="introduce-item">
              <img
                src="https://mia.vn/media/uploads/blog-du-lich/trai-nghiem-di-thuyen-tren-song-thu-bon-sieu-thu-vi-1-1668993747.jpg"
                alt="activity-1"
                class="introduce-item-img"
              />
              <h3 class="introduce-item-title">Chèo thuyền</h3>
              <span class="introduce-item-bonus"> Xem thêm </span>
            </div>
          </div>

          <div class="grid__col-10 pagination">
            <ul class="pagination-list">
              <li class="pagination-item pagination-item--active">
                <a href="#" class="pagination-item-link"></a>
              </li>
              <li class="pagination-item">
                <a href="#" class="pagination-item-link"></a>
              </li>
              <li class="pagination-item">
                <a href="#" class="pagination-item-link"></a>
              </li>
              <li class="pagination-item">
                <a href="#" class="pagination-item-link"></a>
              </li>
              <li class="pagination-item">
                <a href="#" class="pagination-item-link"></a>
              </li>
              <li class="pagination-item">
                <a href="#" class="pagination-item-link"></a>
              </li>
            </ul>
          </div>
        </div>
      </div>
      <!-- Phần giới thiệu các địa điểm nổi bật  -->
      <div class="grid" id="location">
        <div class="grid__row">
          <div class="grid__col-10">
            <div class="introduce">
              <div class="introduce-heading">
                <p class="introduce-title">Địa điểm hàng đầu</p>
                <h2 class="introduce-subtitle">Điểm đến phổ biến</h2>
              </div>
            </div>
          </div>
        </div>
        <div class="grid__row introduce-location">
          <div class="grid__col-5">
            <div class="introduce-location-img">
              <div class="introduce-location-bg"></div>
              <img
                src="https://statics.vinpearl.com/hoi%20an_1660791997.jpg"
                alt="location-1"
                class="introduce-location-img--item"
              />
            </div>
          </div>
          <div class="grid__col-5">
            <div class="introduce-location-content">
              <h3 class="introduce-location-title">Phố cổ Hội An</h3>
              <p class="introduce-location-desc">
                Phố cổ Hội An là một trong những điểm đến lịch sử và văn hóa nổi
                tiếng nhất Việt Nam, nổi bật với kiến trúc độc đáo và bầu không
                khí yên bình.
                <br />
                <br />
                Du khách có thể khám phá các con phố nhỏ lát đá, những ngôi nhà
                cổ được bảo tồn tốt, và thưởng thức ẩm thực địa phương phong
                phú.
              </p>
              <div class="btn btn--location">
                <a class="btn-link btn-link--location" href="#">Xem thêm</a>
              </div>
            </div>
          </div>
        </div>
        <div class="grid__row introduce-location">
          <div class="grid__col-5">
            <div class="introduce-location-content">
              <h3 class="introduce-location-title">Chùa Cầu Hội An</h3>
              <p class="introduce-location-desc">
                Chùa Cầu Hội An được biết đến là biểu tượng du lịch của khu phố
                cổ. Nơi đây gây ấn tượng mạnh mẽ nhờ kiến trúc mang đậm phong
                cách Nhật Bản. Hơn hết, địa danh này cũng được in trên tờ tiền
                của Việt Nam.
                <br />
                <br />
                Chùa Cầu Hội An được ví là điểm sáng của du lịch Hội An với cảnh
                sắc trầm mặc. Địa danh này còn chứng kiến sự thay đổi của lịch
                sử với vô vàn biến cố, đổi thay. Có lẽ vì vậy mà nơi đây đã trở
                thành điểm dừng chân lý tưởng thu hút hàng nghìn lượt khách tham
                quan mỗi năm.
              </p>
              <div class="btn btn--location">
                <a class="btn-link btn-link--location" href="#">Xem thêm</a>
              </div>
            </div>
          </div>
          <div class="grid__col-5">
            <div class="introduce-location-img">
              <div class="introduce-location-bg"></div>
              <img
                src="https://mocban.vn/wp-content/uploads/2023/09/chua-cau-b.jpg"
                alt="location-1"
                class="introduce-location-img--item"
              />
            </div>
          </div>
        </div>
        <div class="grid__row introduce-location">
          <div class="grid__col-5">
            <div class="introduce-location-img">
              <div class="introduce-location-bg"></div>
              <img
                src="https://royalhoianvillas.com/wp-content/uploads/2025/06/cho-hoi-an-2.jpg"
                alt="location-1"
                class="introduce-location-img--item"
              />
            </div>
          </div>
          <div class="grid__col-5">
            <div class="introduce-location-content">
              <h3 class="introduce-location-title">Chợ Hội An</h3>
              <p class="introduce-location-desc">
                Dù đi du lịch Hội An hay bất cứ địa phương nào thì chợ chính là
                nơi tốt nhất để bạn tìm hiểu về văn hóa, lối sống và nền ẩm thực
                của người dân địa phương.
                <br />
                <br />
                Ngoài những sạp rau củ quả, quầy hàng lưu niệm hay khu hải sản
                thì bạn nhất định phải ghé qua khu ẩm thực lề đường ở chợ. Mùi
                hương, màu sắc và âm thanh mời gọi “rặt tiếng Quảng” của người
                dân nơi đây chắc chắn sẽ không làm bạn thất vọng.
              </p>
              <div class="btn btn--location">
                <a class="btn-link btn-link--location" href="#">Xem thêm</a>
              </div>
            </div>
          </div>
        </div>
        <div class="grid__row">
          <div class="grid__col-10 pagination">
            <ul class="pagination-list">
              <li class="pagination-item pagination-item--active">
                <a href="#" class="pagination-item-link"></a>
              </li>
              <li class="pagination-item">
                <a href="#" class="pagination-item-link"></a>
              </li>
              <li class="pagination-item">
                <a href="#" class="pagination-item-link"></a>
              </li>
              <li class="pagination-item">
                <a href="#" class="pagination-item-link"></a>
              </li>
              <li class="pagination-item">
                <a href="#" class="pagination-item-link"></a>
              </li>
              <li class="pagination-item">
                <a href="#" class="pagination-item-link"></a>
              </li>
            </ul>
          </div>
        </div>
      </div>
      <!-- Phần giới thiệu ẩm thực -->
      <div class="grid" id="food">
        <div class="grid__row grid--food">
          <div class="grid__col-10">
            <div class="introduce">
              <div class="introduce-heading">
                <p class="introduce-title">Ẩm thực đặc sắc</p>
                <h2 class="introduce-subtitle">Món ngon nổi bật</h2>
              </div>
            </div>
          </div>
        </div>
        <div class="grid__row introduce-list">
          <div class="grid__col-2-4 introduce-item-wrap">
            <div class="introduce-item">
              <img
                src="https://statics.vinpearl.com/c%C6%A1m%20g%C3%A0%20h%E1%BB%99i%20an_1660792320.jpeg"
                alt="activity-1"
                class="introduce-item-img"
              />
              <h3 class="introduce-item-title">Cơm gà Hội An</h3>
              <span class="introduce-item-bonus"> Xem thêm </span>
            </div>
          </div>
          <div class="grid__col-2-4 introduce-item-wrap">
            <div class="introduce-item">
              <img
                src="https://statics.vinpearl.com/cao-lau-hoi-an-2_1631009050_1660792411.jpg"
                alt="activity-1"
                class="introduce-item-img"
              />
              <h3 class="introduce-item-title">Cao lầu Hội An</h3>
              <span class="introduce-item-bonus"> Xem thêm </span>
            </div>
          </div>
          <div class="grid__col-2-4 introduce-item-wrap">
            <div class="introduce-item">
              <img
                src="https://statics.vinpearl.com/b%C3%A1nh%20beo%20ha_1660792385.jpg"
                alt="activity-1"
                class="introduce-item-img"
              />
              <h3 class="introduce-item-title">Bánh bèo Hội An</h3>
              <span class="introduce-item-bonus"> Xem thêm </span>
            </div>
          </div>

          <div class="grid__col-2-4 introduce-item-wrap">
            <div class="introduce-item">
              <img
                src="https://statics.vinpearl.com/b%C3%A1nh%20%C4%91%E1%BA%ADp_1660792348.jpg"
                alt="activity-1"
                class="introduce-item-img"
              />
              <h3 class="introduce-item-title">Bánh đập - Hến xào</h3>
              <span class="introduce-item-bonus"> Xem thêm </span>
            </div>
          </div>

          <div class="grid__col-2-4 introduce-item-wrap">
            <div class="introduce-item">
              <img
                src="https://statics.vinpearl.com/dac-san-hoi-an-3.jpg"
                alt="activity-1"
                class="introduce-item-img"
              />
              <h3 class="introduce-item-title">Mỳ quảng Hội An</h3>
              <span class="introduce-item-bonus"> Xem thêm </span>
            </div>
          </div>

          <div class="grid__col-10 pagination">
            <ul class="pagination-list">
              <li class="pagination-item pagination-item--active">
                <a href="#" class="pagination-item-link"></a>
              </li>
              <li class="pagination-item">
                <a href="#" class="pagination-item-link"></a>
              </li>
              <li class="pagination-item">
                <a href="#" class="pagination-item-link"></a>
              </li>
              <li class="pagination-item">
                <a href="#" class="pagination-item-link"></a>
              </li>
              <li class="pagination-item">
                <a href="#" class="pagination-item-link"></a>
              </li>
              <li class="pagination-item">
                <a href="#" class="pagination-item-link"></a>
              </li>
            </ul>
          </div>
        </div>
      </div>
      <!-- Phần tin tức -->
      <div class="grid__full-width grid--news" id="news">
        <div class="grid__row">
          <div class="grid__col-10">
            <div class="introduce">
              <div class="introduce-heading">
                <p class="introduce-title">Mới cập nhật</p>
                <h2 class="introduce-subtitle">Tin tức - sự kiện</h2>
              </div>
            </div>
          </div>
        </div>
        <div class="grid__row introduce-list introduce-news">
          <div class="grid__col-4 introduce-item-wrap">
            <div class="introduce-item">
              <img
                src="https://statics.vinpearl.com/pho-den-long-hoi-an-01_1628228734.jpg"
                alt="activity-1"
                class="introduce-item-img"
              />
              <div class="date-time">
                <i class="bi bi-calendar-event"></i> 20/11/2024
                <span class="time-duration time-separate">2 phút đọc</span>
              </div>
              <h3 class="introduce-item-title">
                Lễ hội đèn lồng Hội An 2024: Rực rỡ sắc màu và văn hóa truyền
                thống
              </h3>
              <span class="btn btn--secondary">
                <a href="#" class="btn-link"
                  >Xem thêm<i class="bi bi-chevron-right"></i></a
              ></span>
            </div>
          </div>
          <div class="grid__col-4 introduce-item-wrap">
            <div class="introduce-item">
              <img
                src="https://anabasrestaurant.vn/wp-content/uploads/2024/06/di-tich-lich-su-hoi-an-1.jpg"
                alt="activity-1"
                class="introduce-item-img"
              />
              <div class="date-time">
                <i class="bi bi-calendar-event"></i> 20/11/2024
                <span class="time-duration time-separate">2 phút đọc</span>
              </div>
              <h3 class="introduce-item-title">
                Top 10+ địa điểm lịch sử không thể bỏ qua ở Hội An
              </h3>
              <span class="btn btn--secondary">
                <a href="#" class="btn-link"
                  >Xem thêm<i class="bi bi-chevron-right"></i></a
              ></span>
            </div>
          </div>
          <div class="grid__col-4 introduce-item-wrap">
            <div class="introduce-item">
              <img
                src="https://vcdn1-dulich.vnecdn.net/2025/10/31/571250886-1182947593696561-390-5657-4581-1761875156.jpg?w=500&h=300&q=100&dpr=1&fit=crop&s=ilR86MR2W8MQUP7yJNr_FQ"
                alt="activity-1"
                class="introduce-item-img"
              />
              <div class="date-time">
                <i class="bi bi-calendar-event"></i> 20/11/2024
                <span class="time-duration time-separate">2 phút đọc</span>
              </div>
              <h3 class="introduce-item-title">
                Tình hình lũ lụt tại Hội An và các biện pháp hỗ trợ du khách
              </h3>
              <span class="btn btn--secondary">
                <a href="#" class="btn-link"
                  >Xem thêm<i class="bi bi-chevron-right"></i></a
              ></span>
            </div>
          </div>
        </div>
      </div>
    </div>
    <!-- Phần footer: gồm các thông tin social, -->
    <div id="footer">
      <div class="grid">
        <div class="grid__row footer-contact-social">
          <div class="grid__col-4">
            <p class="footer-contact-title">Liên hệ chúng tôi:</p>
            <p class="footer-contact-item">
              Địa chỉ: 123 Phố Hội An, Quảng Nam
            </p>
            <p class="footer-contact-item">Điện thoại: (0123) 456-789</p>
            <p class="footer-contact-item">Email: contact@hoiantravel.com</p>
          </div>
          <div class="grid__col-4">
            <p class="footer-follow-title">Theo dõi chúng tôi:</p>
            <div class="footer-social-icons">
              <a
                href="#"
                class="footer-social-icon footer-social-icon--facebook"
                ><i class="bi bi-facebook"></i>Facebook</a
              >
              <a href="#" class="footer-social-icon footer-social-icon--twitter"
                ><i class="bi bi-twitter"></i>Twitter</a
              >
              <a
                href="#"
                class="footer-social-icon footer-social-icon--instagram"
                ><i class="bi bi-instagram"></i>Instagram</a
              >
              <a
                href="#"
                class="footer-social-icon footer-social-icon--linkedin"
                ><i class="bi bi-linkedin"></i>LinkedIn</a
              >
            </div>
          </div>
          <div class="grid__col-4">
            <p class="footer-newsletter-title">Đăng ký nhận bản tin:</p>
            <form class="footer-newsletter-form">
              <input
                type="email"
                class="footer-newsletter-input"
                placeholder="Nhập email của bạn"
              />
              <button
                type="submit"
                class="btn btn--white footer-newsletter-btn"
              >
                <a href="#" class="btn-link">Đăng ký ngay</a>
              </button>
            </form>
          </div>
        </div>
        <div class="grid__row footer-content-wrap">
          <div class="grid__col-12 footer-content">
            <p class="footer-content-desc">
              <span>&copy; 2025 Hội An Travel</span>
              <span class="footer-content-credit footer-separate">
                Created by group 7
              </span>
            </p>
          </div>
        </div>
      </div>
    </div>
  </body>
</html>
    