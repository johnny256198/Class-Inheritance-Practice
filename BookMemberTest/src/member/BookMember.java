package member;

public class BookMember {
	// 멤버변수
	private String name;
	private String memberId;
	private int maxBooks;
	
	// 생성자
	public BookMember(String name, String memberId, int maxBooks) {
		this.name = name;
		this.memberId = memberId;
		this.maxBooks = maxBooks;
	}
	
	// setter
	public void setName(String name){
		this.name = name;
	}
	
	public void setMemberId(String memberId) {
		this.memberId = memberId;
	}
	
	public void setMaxBooks(int maxBooks) {
		this.maxBooks = maxBooks;
	}
	
	// getter
	public String getName() {
		return name;
	}
	
	public String getMemberId() {
		return memberId;
	}

	public int getMaxBooks() {
		return maxBooks;
	}
	
	// 출력 메소드 1
	public void showMember() {
		System.out.println("회원명: " + name + " | ID: " + memberId + " | 대여가능: " + maxBooks + "권 | ");
	}
	
	// 출력 메소드 2 
	public String toString() {
		return String.format("회원명: %s | ID: %s | 대여가능: %d권 | ", name, memberId, maxBooks);
	}
}
