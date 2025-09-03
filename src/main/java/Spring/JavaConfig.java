package Spring;
import org.springframework.context.annotation.Configuration;
import Training_files.Student;
import org.springframework.context.annotation.Bean;

@Configuration
public class JavaConfig {
	@Bean
	public Student getStudent() {
		return new Student(40);
	}
	
	

}
