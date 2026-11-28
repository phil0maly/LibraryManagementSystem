CREATE FUNCTION borrowBook(memberID INT, bookID INT)
RETURNS TEXT AS
$$
DECLARE
	availableCopies INT;
	currentlyBorrowed INT;
BEGIN
	-- prevent duplicate borrowing
	SELECT COUNT(*) INTO currentlyBorrowed
	FROM Borrowings b
	WHERE b.memberID = borrowBook.memberID
	AND b.bookID = borrowBook.bookID
	AND returnDate IS NULL;

	-- already checked out
	IF currentlyBorrowed > 0
	THEN RETURN 'Book is already checked out';
	END IF;

	--book existence
	SELECT b.availableCopies INTO availableCopies
	FROM Books b
	WHERE b.bookID = borrowBook.bookID;
	
	IF availableCopies IS NULL
		THEN RETURN 'Book does not exist.';
	END IF;	

	--prevent borrowing if there are no available copies
	IF availableCopies <= 0
		THEN RETURN 'No copies available';
	END IF;

	-- Insert Borrowing Record
	INSERT INTO Borrowings (memberID, bookID, borrowDate, dueDate, returnDate)
                VALUES (borrowBook.memberID, borrowBook.bookID,
						CURRENT_DATE, CURRENT_DATE + INTERVAL '14 days', NULL);
	
	-- Update availableCopies					
	UPDATE Books b
	SET availableCopies = b.availableCopies - 1
	WHERE b.bookID = borrowBook.bookID;
	
	RETURN 'Book successfully checked out';
END;
$$
LANGUAGE plpgsql;
