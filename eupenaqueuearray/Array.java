 /*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package eupenaqueuearray;

/**
 *
 * @author User
 */
public class Array {
    public class StudentArray {
        public static class Student {
            private String id;
            private String name;
            private String program;
            
            
            public Student(String id,String name, String program) {
                this.id = id;
                this.name = name;
                this.program = program;  
                
            }
            
            @Override
            public String toString() {
                return "ID: " + id + ",Name:" + name +",Program" + program;
                
            }
        }
        
        public static void main(String[] args) {
            Student[] students = new Student[1];
            
        students[0] = new Student("S1", "Jay Han", "IT");
            
            System.out.println("Student Details;");
            for (Student student : students) {
                System.out.println(student);
            }
        }
    }
}
