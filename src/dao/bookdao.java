package dao;

import dto.BookStatisticResult;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class BookDAO extends DAO {

    public BookDAO() {
        super();
    }

    public List<BookStatisticResult> statisticBook(java.sql.Date startDate, java.sql.Date endDate) {
        List<BookStatisticResult> results = new ArrayList<>();
        
        String sql = "SELECT b.ID, b.barcode, b.title, b.author, COUNT(bi.ID) AS totalBorrows "
                + "FROM Book b "
                + "INNER JOIN BorrowedItem bi ON b.ID = bi.idBook "
                + "INNER JOIN Borrowed br ON bi.idBorrowed = br.ID "
                + "WHERE STR_TO_DATE(br.BorrowDate, '%d/%m/%Y') BETWEEN ? AND ? "
                + "GROUP BY b.ID, b.barcode, b.title, b.author "
                + "ORDER BY totalBorrows DESC";

        try (PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setDate(1, startDate);
            ps.setDate(2, endDate);

            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    BookStatisticResult r = new BookStatisticResult(
                        rs.getInt("ID"),
                        rs.getString("barcode"),
                        rs.getString("title"),
                        rs.getString("author"),
                        rs.getInt("totalBorrows")
                    );
                    results.add(r);
                }
            }
        } catch (SQLException e) {
            System.err.println("[BookDAO] statisticBook error: " + e.getMessage());
            e.printStackTrace();
        } finally {
            closeConnection();
        }
        return results;
    }
}