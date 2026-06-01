package controller;

import dao.BookDAO;
import dto.BookStatisticResult;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;
import java.sql.Date;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.List;

@WebServlet("/bookStatistic")
public class BookStatisticController extends HttpServlet {

    private static final SimpleDateFormat SDF = new SimpleDateFormat("dd/MM/yyyy");

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        // Điều hướng tới form thống kê đầu sách mượn nhiều
        req.getRequestDispatcher("/view/BookStatisticView.jsp").forward(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        req.setCharacterEncoding("UTF-8");

        String startStr = req.getParameter("startDate"); 
        String endStr = req.getParameter("endDate");

        // 1. Kiểm tra rỗng
        if (startStr == null || startStr.trim().isEmpty() || endStr == null || endStr.trim().isEmpty()) {
            req.setAttribute("error", "Vui lòng chọn đầy đủ khoảng thời gian.");
            req.getRequestDispatcher("/view/BookStatisticView.jsp").forward(req, resp);
            return;
        }

        Date startDate, endDate;
        try {
            startDate = new Date(SDF.parse(startStr).getTime());
            endDate = new Date(SDF.parse(endStr).getTime());
        } catch (ParseException e) {
            req.setAttribute("error", "Định dạng ngày không hợp lệ.");
            req.getRequestDispatcher("/view/BookStatisticView.jsp").forward(req, resp);
            return;
        }

        // 2. Kiểm tra thứ tự ngày
        if (startDate.after(endDate)) {
            req.setAttribute("error", "Ngày kết thúc không được trước ngày bắt đầu.");
            req.getRequestDispatcher("/view/BookStatisticView.jsp").forward(req, resp);
            return;
        }

        // 3. Truy vấn CSDL
        BookDAO dao = new BookDAO();
        List<BookStatisticResult> results = dao.statisticBook(startDate, endDate);

        // 4. Kiểm tra kết quả rỗng
        if (results.isEmpty()) {
            req.setAttribute("warning", "Không có lượt mượn nào trong khoảng thời gian này.");
        }

        // 5. Chuyển kết quả về View
        req.setAttribute("bookList", results);
        req.setAttribute("startDate", startStr);
        req.setAttribute("endDate", endStr);
        req.getRequestDispatcher("/view/BookStatisticView.jsp").forward(req, resp);
    }
}