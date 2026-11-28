import com.main.m_cogdell_libraryassignment4.Borrowings;
import com.main.m_cogdell_libraryassignment4.DataBaseComm;
import java.sql.SQLException;

public class Main {
    public static void main(String[] args) throws SQLException {
        DataBaseComm db = new DataBaseComm();
        Borrowings borrow = new Borrowings();
        db.connect();
        db.insertPayment();
        db.closeConnection();
    }
}