package Training_files;
import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.springframework.beans.factory.BeanFactory;
import Spring.JavaConfig;

public class TestingWithSpring {
	public static void main(String[] args) {
//	ApplicationContext context=new ClassPathXmlApplicationContext("SpringConfig.xml");
//	Student stu=context.getBean(Student.class);
//	//Student.age=30;
//	//stu.setAge(20);
//	stu.writeExam();
//	
//	Training training =(Training)context.getBean("training");
//	training.getProjectDetails();
		
//	ApplicationContext context=new AnnotationConfigApplicationContext(JavaConfig.class);
//	Student student=context.getBean("getStudent",Student.class);
//	System.out.println(student.getAge());
	ApplicationContext context=new ClassPathXmlApplicationContext("SpringConfig.xml");
	Student student = context.getBean(Student.class);
    System.out.println(student.getAge());
	}

}
