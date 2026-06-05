package dao;

import java.util.Scanner;

import dto.StudentDto;

// data 수정함
// data access object
public class StudentDao {

	Scanner sc = new Scanner(System.in);

	private StudentDto students[] = { // dummy date
			new StudentDto("홍길동", 24, 172.1, 90, 80, 85), 
			new StudentDto("성춘향", 15, 154.3, 100, 90, 95),
			new StudentDto("일지매", 22, 180.2, 85, 75, 90), 
	};
	
	private int count;

	public StudentDao() { // students = new StudentDto[10];
		count = 3;

		// students = new StudentDao[10];

	}

	public void insert() {
		System.out.println("1.학생정보추가 >>");

		System.out.println("이름 =");
		String name = sc.next();

		System.out.println("나이 =");
		int age = sc.nextInt();

		System.out.println("키= ");
		double height = sc.nextDouble();

		System.out.println("국어 =");
		int kor = sc.nextInt();

		System.out.println("영어 =");
		int eng = sc.nextInt();

		System.out.println("수학 =");
		int math = sc.nextInt();

		students[count] = new StudentDto(name, age, height, kor, eng, math);
		count++;
	}

	public void delate() { // 이름-> "", 나이 -> 0
	}

	public void select() { // 이름 ->출력
		System.out.println("학생정보를 검색합니다");
		// 이름입력
		System.out.print("이름 =");
		String name = sc.next();

		// 배열 -> index
		int index = -1;
		for (int i = 0; i < students.length; i++) {
			if (name.equals(students[i].getName())) {
				index = i;
				break;
			}
		}

		if (index == -1) {
			System.out.println("학생정보를 찾을 수 없습니다");
		} else {
			System.out.println(students[index].toString());
		}
	}

	public void update() { // 이름 -> 수정: 국어, 수학, 영어

	}

	public void allprint() {
		for (StudentDto dto : students) {
			if (dto != null && !dto.getName().equals("")) {
				System.out.println(dto.toString());
			}
		}

	}
}
