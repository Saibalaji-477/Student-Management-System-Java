package p1;

public class TestService {
	 public static void main(String[] args) {
	        StudentService service = new StudentService();

	        service.addStudent(new Student(1, "Rahul", 20, "Java"));
	        service.addStudent(new Student(2, "Sita", 21, "Python"));

	        service.viewAll();
	        service.searchById(1);
	        service.deleteById(2);
	        service.viewAll();
	    }
}
