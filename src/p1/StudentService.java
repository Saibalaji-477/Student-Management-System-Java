package p1;
import java.io.FileNotFoundException;
import java.io.PrintWriter;
import java.io.*;
import java.util.*;
public class StudentService {
private List<Student> students=new ArrayList<>();

//Add Student
public void addStudent(Student s) {
	students.add(s);
	System.out.println("student added successfully");
}
//view students
public void viewAll() {
	if(students.isEmpty()) {
		System.out.println("No Students Found");
	}
	else {
		System.out.println("\nID | Name | Age | Course");
        for (Student s : students) {
            System.out.println(s);
        }
	}
}

//search by id
public void searchById(int id) {
	for(Student s:students) {
		if(s.getId()==id) {
			System.out.println("Found: " + s);
            return;
		}
	}
	 System.out.println("❌ Student not found!");
}

public void deleteById(int id) {
	Iterator<Student> it=students.iterator();
	while(it.hasNext())
	{
		Student s=it.next();
		if(s.getId()==id) {
			it.remove();
			System.out.println("🗑️ Deleted successfully!");
            return;
		}
	}
    System.out.println("❌ Student not found!");
}
//Save data to file
public void saveToFile() {
 try (PrintWriter writer = new PrintWriter("students.txt")) {
     for (Student s : students) {
         writer.println(s.getId() + "," + s.getName() + "," + s.getAge() + "," + s.getCourse());
     }
     System.out.println("💾 Data saved to file successfully!");
 } catch (Exception e) {
     System.out.println("❌ Error saving to file: " + e.getMessage());
 }
}

//Load data from file
public void loadFromFile() {
 students.clear(); // clear current list before loading
 try (Scanner sc = new Scanner(new File("students.txt"))) {
     while (sc.hasNextLine()) {
         String line = sc.nextLine();
         String[] parts = line.split(",");
         if (parts.length == 4) {
             int id = Integer.parseInt(parts[0]);
             String name = parts[1];
             int age = Integer.parseInt(parts[2]);
             String course = parts[3];
             students.add(new Student(id, name, age, course));
         }
     }
     System.out.println("📂 Data loaded from file successfully!");
 } catch (FileNotFoundException e) {
     System.out.println("(No saved data found — starting fresh)");
 } catch (Exception e) {
     System.out.println("❌ Error loading file: " + e.getMessage());
 }
}
//Update student by ID
public void updateById(int id, Scanner sc) {
 for (Student s : students) {
     if (s.getId() == id) {
         System.out.println("Editing Student: " + s.getName());
         
         System.out.print("Enter new name (or press Enter to skip): ");
         String newName = sc.nextLine();
         if (!newName.trim().isEmpty()) {
             // reflection of encapsulation can be done if setters are used
             try {
                 java.lang.reflect.Field nameField = Student.class.getDeclaredField("name");
                 nameField.setAccessible(true);
                 nameField.set(s, newName);
             } catch (Exception e) {
                 e.printStackTrace();
             }
         }

         System.out.print("Enter new age (or press Enter to skip): ");
         String newAge = sc.nextLine();
         if (!newAge.trim().isEmpty()) {
             try {
                 int age = Integer.parseInt(newAge);
                 java.lang.reflect.Field ageField = Student.class.getDeclaredField("age");
                 ageField.setAccessible(true);
                 ageField.set(s, age);
             } catch (Exception e) {
                 System.out.println("Invalid age format!");
             }
         }

         System.out.print("Enter new course (or press Enter to skip): ");
         String newCourse = sc.nextLine();
         if (!newCourse.trim().isEmpty()) {
             try {
                 java.lang.reflect.Field courseField = Student.class.getDeclaredField("course");
                 courseField.setAccessible(true);
                 courseField.set(s, newCourse);
             } catch (Exception e) {
                 e.printStackTrace();
             }
         }

         System.out.println("✅ Student details updated successfully!");
         return;
     }
 }
 System.out.println("❌ Student ID not found!");
}


}
