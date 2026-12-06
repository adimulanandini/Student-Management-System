
import java.util.Scanner;
import java.util.ArrayList;
import java.util.InputMismatchException;

public class Main{

    //ADD STUDENT
    public static void addStudent(Scanner sc, ArrayList<Student> students){

        //ID
        int id;
        while(true) {
            try {
                System.out.println("Enter Student ID");
                id = sc.nextInt();

                if (id <= 0) {
                    System.out.println("Not Accepted\nEnter valid ID");
                    continue;
                }

                boolean duplicate = false;

                for (int i = 0; i < students.size(); i++) {
                    Student student = students.get(i);

                    if (student.getId() == id) {
                        duplicate = true;
                        System.out.println("Student ID already exists..");
                        break;
                    }
                }

                if (!duplicate) {
                    break;
                }

            } catch (InputMismatchException e) {
                System.out.println("please enter valid Integer");
                sc.nextLine();
            }
        }

        //NAME
        sc.nextLine();
        System.out.println("Enter the name");
        String name = sc.nextLine();

        while(name.trim().isEmpty()){
            System.out.println("Not Accepted\nEnter valid name");
            name = sc.nextLine();
        }

        System.out.println("Accepted");

        //AGE
        int age;
        while(true){
            try{
                System.out.println("Enter the age");
                age = sc.nextInt();

                if(age < 16 || age > 25){
                    System.out.println("Not Accepted\nEnter Valid Age ");
                }else{
                    break;
                }

            }catch(InputMismatchException e){
                System.out.println("Please enter valid Integer");
                sc.nextLine();
            }
        }

        System.out.println("Accepted");
        sc.nextLine();

        //COURSE
        System.out.println("Enter the course");
        String course = sc.nextLine();

        while(course.trim().isEmpty()){
            System.out.println("Not Accepted\nEnter valid course");
            course = sc.nextLine();
        }

        System.out.println("Accepted");

        Student student=new Student(id,name,age,course);
        students.add(student);

        System.out.println("Student added successfully");
    }


    //VIEW STUDENTS DATA
    public static void viewStudents(ArrayList<Student> students){

        System.out.println("---------------------------");

        if(students.isEmpty()){
            System.out.println("No Data Found");
            return;
        }

        for(int i=0;i<students.size();i++){
            Student student=students.get(i);
            student.displayStudent();
        }

        System.out.println("---------------------------");
    }


    //SEARCH FOR STUDENT FROM THE DATA
    public static void searchStudent(Scanner sc,ArrayList<Student> students){

        if(students.isEmpty()){
            System.out.println("No Data found");
            return;
        }

        try{
            System.out.println("Enter the Search ID");
            int searchId=sc.nextInt();

            boolean found=false;

            for(int i=0;i<students.size();i++){
                Student student=students.get(i);

                if(student.getId()==searchId){
                    student.displayStudent();
                    found=true;
                    break;
                }
            }

            if(!found){
                System.out.println("Not found with required ID");
            }

        }catch(InputMismatchException e){
            System.out.println("Please enter valid Integer");
            sc.nextLine();
        }
    }


    //UPDATE STUDENT DATA
    public static void updateStudent(Scanner sc,ArrayList<Student> students){

        if(students.isEmpty()){
            System.out.println("No Data found");
            return;
        }

        try{
            System.out.println("Enter the ID to Update Name");
            int searchId=sc.nextInt();

            boolean found=false;

            for(int i=0;i<students.size();i++){
                Student student=students.get(i);

                if(student.getId()==searchId){

                    sc.nextLine();

                    System.out.println("Enter field (Name/Age/Course):");
                    String data=sc.nextLine().toLowerCase();

                    switch(data){

                        case "name":
                            System.out.println("Enter New Name: ");
                            String name = sc.nextLine();

                            while(name.trim().isEmpty()){
                                System.out.println("Enter Valid name");
                                name=sc.nextLine();
                            }

                            student.setName(name);
                            break;

                        case "age":
                            int age;

                            while(true){
                                try{
                                    System.out.println("Enter New Age: ");
                                    age = sc.nextInt();

                                    if(age<16 || age>25){
                                        System.out.println("Enter valid age");
                                    }else{
                                        break;
                                    }

                                }catch(InputMismatchException e){
                                    System.out.println("Please enter valid Integer");
                                    sc.nextLine();
                                }
                            }

                            student.setAge(age);
                            sc.nextLine();
                            break;

                        case "course":
                            System.out.println("Enter New Course: ");
                            String course = sc.nextLine();

                            while(course.trim().isEmpty()){
                                System.out.println("Enter Valid course");
                                course=sc.nextLine();
                            }

                            student.setCourse(course);
                            break;

                        default:
                            System.out.println("Invalid field selected");
                            break;
                    }

                    if(data.equals("name") || data.equals("age") || data.equals("course")){
                        System.out.println("Student Updated Successfully!");
                    }

                    found = true;
                    break;
                }
            }

            if(!found){
                System.out.println("Not found with required ID");
            }

        }catch(InputMismatchException e){
            System.out.println("Please enter valid Integer");
            sc.nextLine();
        }
    }


    //DELETE STUDENT
    public static void deleteStudent(Scanner sc,ArrayList<Student> students){

        if(students.isEmpty()){
            System.out.println("No Data Found");
            return;
        }

        try{
            System.out.println("Enter the ID to delete record");
            int SearchId=sc.nextInt();

            boolean found=false;

            for(int i=0;i<students.size();i++){
                Student student=students.get(i);

                if(student.getId()==SearchId){
                    students.remove(i);
                    found=true;
                    System.out.println("Delete Successfully");
                    break;
                }
            }

            if(!found){
                System.out.println("No Data found");
            }

        }catch(InputMismatchException e){
            System.out.println("Please enter valid Integer");
            sc.nextLine();
        }
    }


    public static void main(String[] args){ //Entry point of Java Application

        System.out.println("Student Management System");

        Scanner sc=new Scanner(System.in);
        ArrayList<Student> students=new ArrayList<>();

        boolean running=true;

        while(running){

            System.out.println("1. Add Student");
            System.out.println("2. View Students");
            System.out.println("3. search Student");
            System.out.println("4. Update Student");
            System.out.println("5. Delete Student");
            System.out.println("6. Exit");

            System.out.println("Enter your choice");

            try{
                int choice=sc.nextInt();

                switch(choice){

                    case 1:
                        System.out.println("Add student");
                        addStudent(sc,students);
                        break;

                    case 2:
                        System.out.println("view Student");
                        viewStudents(students);
                        break;

                    case 3:
                        System.out.println("search Student");
                        searchStudent(sc,students);
                        break;

                    case 4:
                        System.out.println("update student data");
                        updateStudent(sc,students);
                        break;

                    case 5:
                        System.out.println("delete Student");
                        deleteStudent(sc,students);
                        break;

                    case 6:
                        running=false;
                        System.out.println("Exiting....");
                        break;

                    default:
                        System.out.println("Invalid choice");
                }

            }catch(InputMismatchException e){
                System.out.println("Please enter a valid menu number");
                sc.nextLine();
            }
        }

        sc.close();
    }
}
