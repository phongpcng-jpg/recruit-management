package com.example.recruit_management.candidate.constant;

public final class CandidateMessage {

    public static final String NOT_FOUND =
            "Ứng viên không tồn tại";

    public static final String GET_PAGE =
            "Lấy danh sách ứng viên thành công";

    public static final String CREATED =
            "Đăng ký ứng viên thành công.";

    public static final String UPDATED =
            "Cập nhật thông tin ứng viên thành công.";

    public static final String DELETED =
            "Xóa ứng viên thành công.";

    public static final String FULL_NAME_NOT_BLANK =
            "Họ và tên của ứng viên không được để trống.";

    public static final String FULL_NAME_SIZE =
            "Họ và tên của ứng viên phải từ 5 đến 50 ký tự.";

    public static final String EMAIL_NOT_BLANK =
            "Email của ứng viên không được để trống.";

    public static final String EMAIL_CHECK =
            "Email của ứng viên sai định dạng.";

    public static final String AGE_NOT_NULL =
            "Tuổi của ứng viên không được để trống.";

    public static final String AGE_MIN =
            "Tuổi của ứng viên không được nhỏ hơn 18.";

    public static final String YEAR_OF_EXPERIENCE_NOT_NULL =
            "Số năm kinh nghiệm của ứng viên không được để trống.";

    public static final String YEAR_OF_EXPERIENCE_MIN =
            "Số năm kinh nghiệm của ứng viên không được âm (>=0).";

    public static final String emailAlreadyExistsException(
        String email
    ) {
        return "Email '" + email + "' đã được sử dụng bởi ứng viên khác!";
    }

    public static final String ADDRESS_NOT_BLANK =
            "Địa chỉ của ứng viên không được để trống.";

    public static final String BIO_SIZE =
            "Tiểu sử của ứng viên phải từ 10 đến 200 ký tự.";

    public static final String PHONE_PATTERN =
            "Số điện thoại của ứng viên không hợp lệ";

}
