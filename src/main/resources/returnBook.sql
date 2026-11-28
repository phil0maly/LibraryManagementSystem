CREATE OR REPLACE FUNCTION returnBook(memberID INT, bookID INT, returnDate DATE)
RETURNS TEXT AS
$$
DECLARE
	borrowRecordExists INT;
	fineAmount NUMERIC;
	borrowDate DATE;
BEGIN
	-- check for existence of borrow record
	SELECT COUNT(*), MIN(br.borrowDate) INTO borrowRecordExists, borrowDate
	FROM Borrowings br
	WHERE br.memberID = returnBook.memberID
	AND br.bookID = returnBook.bookID
	AND br.returnDate IS NULL;

	IF borrowRecordExists = 0 THEN
		RETURN 'Error: No borrow record found...';
	END IF;
	
	
	-- Update borrow record
	UPDATE Borrowings br
	SET returnDate = returnBook.returnDate
	WHERE br.memberID = returnBook.memberID
	AND br.bookID = returnBook.bookID
	AND br.returnDate IS NULL;
	
	--Update available copies
	UPDATE Books
	SET availableCopies = availableCopies + 1
	WHERE Books.bookID = returnBook.bookID;
	
	-- Calculate fine if returned late
	fineAmount := calculateFine(returnBook.memberID, returnBook.bookID, borrowDate);
	
	IF fineAmount > 0 THEN
	
	--insert fine record
	INSERT INTO Fines (memberID, bookID, borrowDate, amount, paidStatus, paymentDueDate)
	VALUES (returnBook.memberID, returnBook.bookID, borrowDate, fineAmount, FALSE,
			CURRENT_DATE + INTERVAL '30 days');
	RETURN 'Book successfully returned. Fine amount due: $' || fineAmount;
	END IF;

	RETURN 'Book successfully returned. No fine(s) due.';
END;
$$
LANGUAGE plpgsql;