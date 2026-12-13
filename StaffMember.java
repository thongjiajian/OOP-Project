package library;

public class StaffMember extends Member {
	
	//constants for staff borrowing rules
	public static final int BORROWING_LIMIT = 5;
	public static final int LOAN_DURATION = 30;
	public static final double DAILY_FINE = 0.20;
	
	//constructor
	public StaffMember(String memberId, String memberName, String memberEmail) {
		
		//call member constructor
		super(memberId, memberName, memberEmail);
	}
	
	//get borrowing limit
	@Override
	public int getBorrowingLimit() {
		return BORROWING_LIMIT;
	}
	
	//get loan duration
	@Override
	public int getLoanDuration() {
		return LOAN_DURATION;
	}
	
	//calculate overdue fine 
	@Override
	public double calculateFine(long overdueDays) {
		
		if (overdueDays <= 0) {
			return 0.0;
		}
		
		return overdueDays * DAILY_FINE;
	}
	
	//return the member type
	@Override
	public String getMemberType() {
		return "Staff";
	}
	
	
	

}
