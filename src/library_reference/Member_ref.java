package library_reference;

public abstract class Member_ref { //abstract because got 2 types of members: student and staff

	//Attributes
	private final String memberId;
	private String memberName;
	private String memberEmail;
	
	//Constructor
	public Member_ref(String memberId, String memberName, String memberEmail) {
		if (memberId == null || memberId.isBlank()) {
			throw new IllegalArgumentException("Member ID cannot be empty");
		}
		this.memberId = memberId;
		setMemberName(memberName);
		setMemberEmail(memberEmail);
	}
	
	//Getters
	public String getMemberId() {
		return memberId;
	}
	
	public String getMemberName() {
		return memberName;
	}
	
	public String getMemberEmail() {
		return memberEmail;
	}
	
	//Setters
	public void setMemberName(String memberName) {
		if (memberName == null || memberName.isBlank()) {
			throw new IllegalArgumentException("Member name cannot be empty");
		}
		this.memberName = memberName;
	}
	
	public void setMemberEmail(String memberEmail) {
		if (memberEmail == null || memberEmail.isBlank() || !memberEmail.contains("@")) {
			throw new IllegalArgumentException("Invalid email address");
		}
		this.memberEmail = memberEmail;
	}
	
	//Abstract methods
	public abstract int getBorrowingLimit();
	public abstract int getLoanDuration();
	public abstract double calculateFine(long overdueDays);
	public abstract String getMemberType();
	
	//Method Overriding
	@Override
	public String toString() {
		return "Member ID: " + memberId + "\nName: " + memberName + "\nEmail: " + memberEmail + "\nMember Type: " + getMemberType();
	}
}
