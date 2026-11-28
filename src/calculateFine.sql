CREATE OR REPLACE FUNCTION calculateFine(memberID INT, bookID INT, borrowDate DATE)
RETURNS	NUMERIC AS
$$
DECLARE
	paidStatus BOOLEAN := FALSE;
	amount NUMERIC (10, 2) := 0;
	daysOverdue INT;
	dueDate DATE;
	penalty NUMERIC (10, 2) = .02;  -- $0.02 / day		
BEGIN
	SELECT b.dueDate INTO dueDate
	FROM Borrowings b
	WHERE b.memberID = calculateFine.memberID
		AND b.bookID = calculateFine.bookID
		AND b.borrowDate = calculateFine.borrowDate;
	IF CURRENT_DATE > dueDate
		THEN daysOverdue := CURRENT_DATE - dueDate;
		amount := daysOverdue * penalty;
	END IF;		
	RETURN Amount;	
END;
$$
LANGUAGE plpgsql;