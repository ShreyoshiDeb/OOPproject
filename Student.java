public class Student {
	

	    private int studentId;
	    private String name;
	    private String phoneNumber;

	    // Constructor
	    public Student(int studentId, String name, String phoneNumber) {
	        this.studentId = studentId;
	        this.name = name;
	        this.phoneNumber = phoneNumber;
	    }

	    public int getStudentId() {
	        return studentId;
	    }

	    public String getName() {
	        return name;
	    }

	    public String getPhoneNumber() {
	        return phoneNumber;
	    }

	    public void displayStudent() {
	        System.out.println("Student ID: " + studentId);
	        System.out.println("Name: " + name);
	        System.out.println("Phone Number: " + phoneNumber);
	        System.out.println("---------------------------");
	    }
	}


