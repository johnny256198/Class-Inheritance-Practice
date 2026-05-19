package member;

// 특별회원 클래스 - 자식 클래스
public class SpecialMember extends Member {
	// 멤버변수
	private String privilege;
	
	// 생성자
	public SpecialMember(String name, String no, int age, String privilege) {
		super(name, no, age);
		this.privilege = privilege;
	}
	
	// setter
	public void setPrivilege(String privilege) {
		this.privilege = privilege;
	}
	
	//getter
	public String getPrivilege() {
		return privilege;
	}

	// 출력 메소드 1
		@Override
		public void showMember() {
			System.out.println(super.toString() + privilege);
		}	

	// 출력 메소드 2
	@Override
	public String toString() {
		return String.format(super.toString() + "%s", privilege);
	}	
	
	// 혜택 메소드
	public void benefit(int b) {
		switch(b) {
		case 1: privilege = "객실 VIP룸으로 업그레이드"; break;
		case 2: privilege = "조식뷔페 무료이용"; break;
		case 3: privilege = "야간 와인바 무료이용"; break;
		}
	}
}