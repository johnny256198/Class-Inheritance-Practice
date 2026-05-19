/*
문제) 아래의 지시사항에 따라 일반회원 클래스와 특별회원 클래스를 완성하고, 인스턴스를 생성하여 실행하시오.
1. Member 클래스
- 부모클래스
- 멤버변수: name(회원명, 문자열), number(회원번호, 문자열), age(회원나이, 정수)
- 생성자
- setter/getter 메소드
- 출력 메소드 2가지: showMember(), toString()

2. Special 클래스
- Member클래스의 자식클래스
- 멤버변수: privilege(특별 혜택, 문자열)
- 생성자
- setter/getter(privilege) 메소드
- 출력 메소드 2가지: showMember(), toString() -> 오버라이딩해서 사용할 것
- 추가 메소드: benefit() - 1, 2, 3 중에서 선택하여 실행
-> 1: 객실을 VIP룸으로 업그레이드, 2: 뷔페 무료 사용, 3: 야간 와인바 무료 사용

3. main 메소드
- 일반회원 2명, 특별회원 2명에 대한 인스턴스 배열을 생성
- 2가지 방법으로 출력

*/
package test;

import member.Member;
import member.SpecialMember;
import java.util.Random;

public class MemberTest02 {
	public static void main(String[] args) {
		Member members[] = new Member[] {
				new Member("김태민", "020411", 25),
				new SpecialMember("이영재", "021009", 25, "특별혜택"),
				new Member("정윤진", "020327", 25),
				new SpecialMember("송석진", "021206", 25, "특별혜택")
		};
		
		// 출력1 - 기본for문 / showMember 메소드

		for(int i=0; i<members.length; i++) {
			if(members[i] instanceof SpecialMember){
				((SpecialMember)members[i]).benefit(1);
			}
			members[i].showMember();

		}
		System.out.println("================================");
		
		// 출력2 - for-in문 / toString 메소드
		Random r = new Random(); // 특별혜택 랜덤으로뽑기

		for(Member m : members) {
			if(m instanceof SpecialMember) {
				((SpecialMember)m).benefit(r.nextInt(3)+1);
			}
			System.out.println(m);
		}
	}
}
