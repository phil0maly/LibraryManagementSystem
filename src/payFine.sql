CREATE OR REPLACE FUNCTION payFine(paymentID INT, amount NUMERIC)
RETURNS TEXT AS
$$
DECLARE
	fineAmount NUMERIC;
	fineID INT;
	memberID INT;
BEGIN
	-- retrieve details
	SELECT f.fineID, f.amount, f.memberID INTO fineID, fineAmount, memberID
	FROM Fines f
	WHERE f.fineID = payFine.paymentID
	AND f.paidStatus = FALSE;

	IF fineID IS NULL THEN
		RETURN 'Error: fine not found or paid in full...';
	END IF;

	IF payFine.amount < fineAmount THEN
		RETURN 'Error: Payment amount is less than fine amount...';
	END IF;

	-- Update fine status
	UPDATE Fines
	SET paidStatus = TRUE
	WHERE Fines.fineID = payFine.paymentID;

	-- Insert Payment Record
	INSERT INTO Payments (paymentID, fineID, memberID, paymentDate, method, amountPaid) VALUES 
	((SELECT COALESCE(MAX(Payments.paymentID), 0) + 1 FROM Payments), fineID, memberID, CURRENT_DATE, 'Card', payFine.amount);

	RETURN 'Successful Transaction. Zero Balance...';
END;
$$
LANGUAGE plpgsql;