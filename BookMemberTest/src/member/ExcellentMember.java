package member;

public class ExcellentMember extends BookMember{
	// 멤버변수
	private String bonusService;
	
	// 생성자
	public ExcellentMember(String name, String memberId, int maxBooks, String bonusService) {
		super(name, memberId, maxBooks);
		this.bonusService = bonusService;
	}
	
	// setter
	public void setBonusService(String bonusService) {
		this.bonusService = bonusService;
	}
	
	// getter
	public String getBonusService() {
		return bonusService;
	}
	
	// 출력 메소드 1
	@Override
	public void showMember() {
		System.out.println(super.toString() + bonusService);
	}
	
	// 출력 메소드 2
	@Override
	public String toString() {
		return String.format("%s%s",super.toString(), bonusService);
	}
	
	// 추가 메소드
	public void upgradeService(int choice) {
		switch(choice) {
		case 1: bonusService = "신간도서 우선예약 권한 부여"; break;
		case 2: bonusService = "연체료 50% 감면 혜택"; break;
		case 3: bonusService = "무료 e-book 이용권 지급"; break;
		}
	}
}
