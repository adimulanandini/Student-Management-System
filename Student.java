
//here the Student.java is the Blueprint
class Student{
    private int id;
    private String name;
    private int age;
    private String course;

    Student(int id,String name,int age, String course){
        this.id=id;
        this.name=name;
        this.age=age;
        this.course=course;
    }

    //GETTERS
    public int getId(){
        return id;
    }

    public String getName(){
        return name;
    }

    public int getAge(){
        return age;
    }

    public String getCourse(){
        return course;
    }

    //SETTERS
    public void setName(String name){
        this.name=name;
    }

    public void setAge(int age){
        this.age=age;
    }

    public void setCourse(String course){
        this.course=course;
    }

    void displayStudent(){
        System.out.println("ID     : "+id);
        System.out.println("name   : "+name);
        System.out.println("age    : "+age);
        System.out.println("course : "+course);
    }
}
