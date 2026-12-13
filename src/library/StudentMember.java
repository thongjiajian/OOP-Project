package library;

public class StudentMember  extends Member{
	
	//constant for student borrowing rules
	public static final int BORROWING_LIMIT = 3;
	public static final int LOAN_DURATION = 14;
	public static final double DAILY_FINE = 0.50;
	
	//Constructor (receive member details from parent class)
	public StudentMember(String memberId, String memberName, String memberEmail) {
		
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
		
		if(overdueDays <= 0) {
			return 0.0;
		}
		
		return overdueDays * DAILY_FINE;
	}
	
	//get member type
	@Override
	public String getMemberType() {
		return "Student";
	}
	

}
