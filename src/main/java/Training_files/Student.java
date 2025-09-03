package Training_files;
import org.springframework.stereotype.Component;

@Component
public class Student {
	
	private int age;
	
	public Student(int age) {
		this.age=age;
	}
	public int getAge() {
		return age;
	}
	public void setAge(int age) {
		if(age>0) {
		this.age=age;
		}
		else {
			this.age=0;
		}
	}
	public Student() {
		System.out.println("I am a student");
	}
	public void writeExam() {
		System.out.println("I am writing the exam");
	}

}
