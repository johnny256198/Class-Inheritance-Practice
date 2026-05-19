/*
1.BookMember 클래스
부모 클래스
멤버변수: name(회원명, 문자열), memberId(회원ID, 문자열), maxBooks(대여가능 권수, 정수)
생성자: name, memberId, maxBooks를 매개변수로 받아 초기화
setter / getter 메소드
출력 메소드 2가지:
showMember(): "회원명: 홍길동 | ID: book123 | 대여가능: 3권 | " 형태로 출력 (println 사용)
toString(): 위와 동일한 포맷의 문자열을 포맷팅(String.format)하여 반환

2.ExcellentMember 클래스
BookMember 클래스의 자식 클래스
멤버변수: bonusService(추가 혜택, 문자열)
생성자: 부모 필드(name, memberId, maxBooks)와 자식 필드(bonusService)를 함께 받아 초기화
setter / getter(bonusService) 메소드
출력 메소드 2가지: showMember(), toString()
-> 부모의 toString()을 오버라이딩(재사용)하여 뒤에 bonusService 내용이 깔끔하게 한 줄로 이어지도록 구현할 것
추가 메소드: upgradeService(int choice)
-> 1, 2, 3 중에서 선택하여 bonusService 변수의 문자열 값을 변경
-> 1: "신간도서 우선예약 권한 부여"
-> 2: "연체료 50% 감면 혜택"
-> 3: "무료 e-book 이용권 지급"

3. BookMemberTest 클래스 (main 메소드)
일반회원 2명, 우수회원 2명에 대한 인스턴스 배열(BookMember[])을 생성합니다.
(우수회원 생성 시 bonusService 자리에는 "추가혜택" 같은 기본 문자열을 입력)
출력 1 (기본 for문 / showMember() 메소드)
-> instanceof를 활용해 우수회원에게는 일괄적으로 1번 혜택을 부여한 뒤 전체 출력
구분선 출력 (================================)
출력 2 (for-in문 / toString() 메소드)
-> Random 클래스를 활용해 우수회원에게 1~3번 중 랜덤 혜택을 부여하고 전체 출력
 */

package practice;

import member.BookMember;
import member.ExcellentMember;
import java.util.Random;
public class BookMemberTest {
	public static void main(String[] args) {
		BookMember bookmembers[] = new BookMember[] {
				new BookMember("김태민", "book123", 3),
				new BookMember("김태진", "book125", 4),
				new ExcellentMember("김동주", "book165", 5, "우수회원"),
				new ExcellentMember("홍성흔", "book136", 6, "우수회원")
		};
		
		for(int i=0; i<bookmembers.length; i++) {
			if(bookmembers[i]instanceof ExcellentMember) {
				((ExcellentMember)bookmembers[i]).upgradeService(1);
			}
			bookmembers[i].showMember();
		}
		
		System.out.println("=========================");
		
		Random r = new Random();
		for(BookMember m : bookmembers) {
			if(m instanceof ExcellentMember) {
			((ExcellentMember)m).upgradeService(r.nextInt(3)+1);
			}
		System.out.println(m);
		}
	}
}
