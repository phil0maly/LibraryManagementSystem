package com.main.m_cogdell_libraryassignment4;
import java.sql.*;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.Scanner;
import java.time.LocalDate;
import java.math.BigDecimal;
import java.util.List;
import java.util.ArrayList;

/*
* Method List for DataBaseComm Class
* connect() = connects to database
* schemaCheck() = helper method for loadSchema() method: checks if tables are already loaded
* loadSchema() = loads Schema Script from SQL_Script_Table_Insert_Scripts.sql file
* loadInitialInserts() = loads initial database inserts from script file
* insertMember() = inserts new member
* insertBook() = inserts a new book
* insertBorrow() = inserts a new borrow record
* returnBook() = returns book
* insertPayment() = for fine payment processing
* search() = book search by title, author, genre, or history (as in user's borrow history)
* closeConnection() = closes the database connection
*
* */

public class DataBaseComm {
    private static final String url = System.getenv("DB_URL");
    private static final String user = System.getenv("DB_USER");
    private static final String password = System.getenv("DB_PASSWORD");
    public Connection conn;
    public DatabaseMetaData meta;       // Metadata object to ensure proper connection to intended database
    private static com.main.m_cogdell_libraryassignment4.Schema sch;          // Schema object for DDL Tables and Initial Insertions into DBase (See 'Schema' class)
    public PreparedStatement schemaStmt, initStmt, newMember, newBook,
            newBorrowRecord, newPaymentRecord, bookSearch, returnBook;
    public ResultSet tableExists, results, borrowRecordMessage, bookReturn, paymentResult;
    Members membersObject;
    Books booksObject, count;
    Borrowings borrowingsObject;
    Payments paymentsObject;
    Scanner in = new Scanner(System.in);
    public Boolean schemaInitialized;

    // Constructor initializes path and credentials upon object instantiation
    public DataBaseComm() throws SQLException {
       /*   DataBaseComm.url = url;
            DataBaseComm.user = user;
            DataBaseComm.password = password;
       */
    }

//======================================================================================================================

    // Connect to Database
    public void connect() throws SQLException {

        this.conn = DriverManager.getConnection(url, user, password);
        this.meta = conn.getMetaData();
        this.sch = new com.main.m_cogdell_libraryassignment4.Schema();
        System.out.println("Connected to database: " + meta.getDatabaseProductName());
        System.out.println("URL: " + meta.getURL());
        System.out.println();

    }

//======================================================================================================================

// schemaCheck() Helper Method: Checks whether tables/schema are already loaded in database, or not
    public Boolean schemaCheck(String tableName) throws SQLException {
        tableExists = meta.getTables(null, null, tableName, null);
        if (tableExists.next()) {
            tableExists.close();
            return (Boolean) true;
        } else {
            return (Boolean) false;
        }
    } // end schemaCheck Method

//======================================================================================================================

    // Load Schema
    public void loadSchema() throws SQLException {
        // Create Schema
        schemaInitialized = schemaCheck("authors");
        if(!schemaInitialized) {
            String schema = sch.getSchema();        // Store DDL portion of script into "schema" variable for Schema Creation
            schemaStmt = conn.prepareStatement(schema);
            schemaStmt.execute();
            System.out.println("Schema Created....");
        } else {
            System.out.println("Schema Already Loaded...");
            return;
        }
    } // end loadSchema Method

//======================================================================================================================

    // Load Initial Insertion Queries
    public void loadInitialInserts() throws SQLException {
        // Initial Insertion/Database Population
        String init = sch.getInitialInserts();  // Store DML portion of script into "init" variable for initial population of dBase
        initStmt = conn.prepareStatement(init);
        initStmt.execute();
        System.out.println("Database populated...");
    } // end loadInitialInserts Method

//======================================================================================================================

    public void insertMember() throws SQLException {
        // Insert: new members, new books, borrowings record, payment record
    try {
            // Insert New Member
            membersObject = new com.main.m_cogdell_libraryassignment4.Members();

            System.out.println("Enter Member ID...");
            membersObject.setMemberID(in.nextInt());
            in.nextLine(); // corrects /n buffer issue left by in.nextInt()

            System.out.println("Enter Full Name...");
            membersObject.setFullName(in.nextLine());

            System.out.println("Enter email... ");
            membersObject.setEmail(in.next());

            System.out.println("Enter Phone number (no spaces)...");
            membersObject.setPhone(in.next());

            System.out.println("Enter Join date (YYYY-MM-DD)...");
            membersObject.setJoinDate(LocalDate.parse(in.next()));

            System.out.println("Enter Active Status (true or false)");
            membersObject.setActiveStatus(in.nextBoolean());

            System.out.println("Inserting New Member...");
            String addMemberQuery = "INSERT INTO Members (memberID, fullName, email, phone, joinDate, activeStatus)" +
                    "VALUES(?, ?, ?, ?, ?, ?)";
            newMember = conn.prepareStatement(addMemberQuery);
            newMember.setInt(1, membersObject.getMemberID());
            newMember.setString(2, membersObject.getFullName());
            newMember.setString(3, membersObject.getEmail());
            newMember.setString(4, membersObject.getPhone());
            newMember.setObject(5, membersObject.getJoinDate());
            newMember.setBoolean(6, membersObject.getActiveStatus());
            newMember.execute();

    } catch (SQLException e) {

        if(e.getMessage().contains("date/time field value out of range")) {
            System.out.println("Error: Invalid date entered...");
        } else if (e.getMessage().contains("duplicate key")) {
            System.out.println("Member already exists...");
        } else {
            System.out.println("Error adding member: " + e.getMessage());
        }
    } // end try/catch

    } // end insertMember Method

//======================================================================================================================

    // Insert New Book
    public void insertBook() throws SQLException {
        booksObject = new Books();

        System.out.println("Enter Book ID...");
        booksObject.setBookID(in.nextInt());
        in.nextLine();

        System.out.println("Enter Title...");
        booksObject.setTitle(in.nextLine());

        System.out.println("Enter Author ID...");
        booksObject.setAuthorID(in.nextInt());
        in.nextLine();

        System.out.println("Enter Genre...");
        booksObject.setGenre(in.nextLine());

        System.out.println("Enter Publication Year...");
        booksObject.setPublicationYear(in.nextInt());
        in.nextLine();

        System.out.println("Enter ISBN (No Spaces)...");
        booksObject.setISBN(in.next());
        in.nextLine();

        System.out.println("Enter Number of Availabe Copies...");
        booksObject.setAvailableCopies(in.nextInt());
        in.nextLine();

        System.out.println("Inserting New Book...");
        String addBookQuery = "INSERT INTO Books (bookID, title, authorID, genre, publicationYear, ISBN, availableCopies)" +
                "VALUES(?,?,?,?,?,?,?)";
        newBook = conn.prepareStatement(addBookQuery);
        newBook.setInt(1, booksObject.getBookID());
        newBook.setString(2, booksObject.getTitle());
        newBook.setInt(3, booksObject.getAuthorID());
        newBook.setString(4, booksObject.getGenre());
        newBook.setInt(5, booksObject.getPublicationYear());
        newBook.setString(6, booksObject.getISBN());
        newBook.setInt(7, booksObject.getAvailableCopies());
        newBook.execute();

    } // end insertBook Method

//======================================================================================================================

    // Insert New Borrowings Record
    public void insertBorrow() throws SQLException {

        borrowingsObject = new Borrowings();

        System.out.println("Enter Member ID...");
        borrowingsObject.setMemberID(in.nextInt());
        in.nextLine();

        System.out.println("Enter Book ID...");
        borrowingsObject.setBookID(in.nextInt());
        in.nextLine();

        System.out.println("Attempting new borrow record insertion...");
        String addBorrowQuery = "SELECT borrowBook(?, ?)";
        newBorrowRecord = conn.prepareStatement(addBorrowQuery);
        newBorrowRecord.setInt(1, borrowingsObject.getMemberID());
        newBorrowRecord.setInt(2, borrowingsObject.getBookID());
        borrowRecordMessage = newBorrowRecord.executeQuery();

        // Display text returned by borrowBook() function
        if(borrowRecordMessage.next()) {
            String message = borrowRecordMessage.getString(1);
            System.out.println(message);
        }

    } // end insertBorrow Method

//======================================================================================================================

    // Return a Book ( write a stored procedure/function ) to implement

    public void returnBook() throws SQLException {
        //borrowingsObject.getBookID();
        System.out.println("Enter Member ID...");
        int memberID = in.nextInt();
        in.nextLine();

        System.out.println("Enter Book ID...");
        int bookID = in.nextInt();
        in.nextLine();

        System.out.println("Enter Return Date (YYYY-MM-DD)...");
        LocalDate returnDate = LocalDate.parse(in.next());

        System.out.println("Processing Return...");

        // Call returnBook function
        String returnBookFunction = "SELECT returnBook(?, ?, ?)";
        returnBook = conn.prepareStatement(returnBookFunction);
        returnBook.setInt(1, memberID);
        returnBook.setInt(2, bookID);
        returnBook.setObject(3, returnDate);
        bookReturn = returnBook.executeQuery();

        // Display message
        if(bookReturn.next()) {
            String message = bookReturn.getString(1);
            System.out.println(message);
        }

        bookReturn.close();
        returnBook.close();

    } // end ReturnBook() Method

//======================================================================================================================

    // Insert New Payment Record
    public void insertPayment() throws SQLException {

        System.out.println("Enter Fine ID...");
        int fineID = in.nextInt();
        in.nextLine();

        System.out.println("Enter Payment Amount...");
        BigDecimal amount = in.nextBigDecimal();
        in.nextLine();

        System.out.println("Processing Payment...");

        // Call payFine Function
        String payFineFunction = "SELECT payFine(?, ?)";
        newPaymentRecord = conn.prepareStatement(payFineFunction);
        newPaymentRecord.setInt(1, fineID);
        newPaymentRecord.setBigDecimal(2, amount);
        paymentResult = newPaymentRecord.executeQuery();

        if(paymentResult.next()) {
            String message = paymentResult.getString(1);
            System.out.println(message);
        }

        paymentResult.close();
        newPaymentRecord.close();

    } // end insertPayment() Method

//======================================================================================================================

    public void search() throws SQLException {
        // Search for books by title, author, and genre

        System.out.println("Enter Book Search Type: (title, author, genre, or history" +
                " (for user borrow history))...");
        String searchType = in.nextLine().trim().toLowerCase();
        System.out.println();
        String title, author, genre;
        int memberID;

        if(searchType.contains("title")) {
            System.out.println("Enter Title of Book...");
            title = in.nextLine();
            System.out.println();
            String titleQuery = "SELECT * FROM Books WHERE Title ILIKE ?;";
            bookSearch = conn.prepareStatement(titleQuery);
            bookSearch.setString(1, "%" + title + "%");
        } else if (searchType.contains("author")) {
            System.out.println("Enter Author's Name...");
            author = in.nextLine();
            System.out.println();
            String authorQuery = "SELECT * FROM Authors A JOIN Books B ON B.authorID = A.authorID " +
                    "WHERE A.fullName ILIKE ?;";
            bookSearch = conn.prepareStatement(authorQuery);
            bookSearch.setString(1, "%" + author + "%");
        }
        else if(searchType.contains("history")) {
            System.out.println("Enter Member ID...");
            memberID = in.nextInt();
            in.nextLine();

            String memberHistoryQuery = "SELECT b.title, m.fullName FROM Borrowings br JOIN Books b ON " +
                    "br.bookID = b.bookID JOIN Members m ON m.memberID = br.memberID WHERE " +
                    "br.memberID = ? ORDER BY br.borrowDate DESC;";
            bookSearch = conn.prepareStatement(memberHistoryQuery);
            bookSearch.setInt(1, memberID);

        } else {
            System.out.println("Enter Genre of Book...");
            genre = in.nextLine();
            System.out.println();
            String genreQuery = "SELECT * FROM Books WHERE Genre ILIKE ?;";
            bookSearch = conn.prepareStatement(genreQuery);
            bookSearch.setString(1, "%" + genre + "%");
        }

        results = bookSearch.executeQuery();
        boolean found = false;

        while(results.next()) {
            found = true;
            if(searchType.contains("history")) {
                System.out.println("Book Title: " + results.getString("title"));
                System.out.println("Member: " + results.getString("fullName"));
            } else {
                System.out.println("Book ID: " + results.getInt("bookID"));
                System.out.println("Title: " + results.getString("title"));
                System.out.println("Author ID: " + results.getString("authorid"));
                System.out.println("Genre: " + results.getString("genre"));
                System.out.println("Publication Year: " + results.getString("publicationyear"));
                System.out.println("ISBN: " + results.getString("isbn"));
                System.out.println("Copies Available: " + results.getString("availablecopies"));
                System.out.println();
            } // end if/else
        } // end while loop

        if(!found) {
            System.out.println("Results Not Found...");
        }
        results.close();
        bookSearch.close();

    } // end search() method

//======================================================================================================================

    public void closeConnection() throws SQLException {
        if(conn != null && !conn.isClosed()){
            conn.close();
            System.out.println("Database Connection Closed...");
        }//end if
    }// end closeConnection() method

//======================================================================================================================

    public List<Books> searchByTitle(String title) throws SQLException {
        List<Books> books = new ArrayList<>();

        String titleQuery = "SELECT * FROM Books WHERE Title ILIKE ?";
        try (PreparedStatement stmt = conn.prepareStatement(titleQuery)) {

            stmt.setString(1, "%" + title + "%");

            try (ResultSet rs = stmt.executeQuery()) {
                while (rs.next()) {
                    Books book = new Books();

                    book.setBookID(rs.getInt("bookID"));
                    book.setTitle(rs.getString("title"));
                    book.setAuthorID(rs.getObject("authorID", Integer.class));
                    book.setGenre(rs.getString("genre"));
                    book.setPublicationYear(rs.getInt("publicationYear"));
                    book.setISBN(rs.getString("isbn"));
                    book.setAvailableCopies(rs.getInt("availableCopies"));

                    books.add(book);
                }//end while loop
            }//end try-with-resources
        }//end try with resources

        return books;
    }// end searchByTitle method()

}// end Class
