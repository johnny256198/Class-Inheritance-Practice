package member;

// 일반회원 클래스 - 부모 클래스
public class Member {
	// 멤버변수
	private String name;
	private String no;
	private int age;
	// 생성자
	public Member(String name, String no, int age) {
		this.name = name;
		this.no = no;
		this.age = age;
	}
	
	// setter
	public void setName(String name) {
		this.name = name;
	}
	
	public void setNo(String no) {
		this.no = no;
	}
	
	public void setAge(int age) {
		this.age = age;
	}
	
	// getter
	public String getName() {
		return name;
	}
	
	public String getNo() {
		return no;
	}
	
	public int getAge() {
		return age;
	}
	
	// 출력 메소드 1
	public void showMember() {
		System.out.println("회원명: " + name + " | 회원번호: " + no + " | 회원나이: "+ age + " | ");
	}
	
	// 출력 메소드 2
	public String toString() {
		return String.format("회원명: %s | 회원번호: %s | 회원나이: %02d | ", name, no, age);
	}
}
