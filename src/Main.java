import com.main.m_cogdell_libraryassignment4.Borrowings;
import com.main.m_cogdell_libraryassignment4.DataBaseComm;
import java.sql.SQLException;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) throws SQLException {
        Scanner in = new Scanner(System.in);
        DataBaseComm db = new DataBaseComm();
        Borrowings borrow = new Borrowings();
        db.connect();

        int choice = 0;
        System.out.println("Select from the following options: ");
        do {
            System.out.println("1. Load Schema");
            System.out.println("2. Load Initial Inserts");
            System.out.println("3. Insert Member");
            System.out.println("4. Insert Book");
            System.out.println("5. Insert Borrow");
            System.out.println("6. Return Book");
            System.out.println("7. Insert Payment");
            System.out.println("8. Search");
            System.out.println("9. Exit Application");

            choice = in.nextInt();
            switch (choice) {
                case 1:
                    db.loadSchema();
                    break;
                case 2:
                    db.loadInitialInserts();
                    break;
                case 3:
                    db.insertMember();
                    break;
                case 4:
                    db.insertBook();
                    break;
                case 5:
                    db.insertBorrow();
                    break;
                case 6:
                    db.returnBook();
                    break;
                case 7:
                    db.insertPayment();
                    break;
                case 8:
                    db.search();
                    break;
                case 9:
                    break;
            } // end switch statement
        } while (choice != 9);
        db.closeConnection();
    } // end main method
} // end class