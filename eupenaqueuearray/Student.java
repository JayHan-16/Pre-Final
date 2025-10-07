/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package eupenaqueuearray;

/**
 *
 * @author User
 */
public class Student {
    public class StudentQueue {
        private Student[] queue;
        private int front;
        private int rear;
        private int size;
        private int capacity;
        
        public StudentQueue(int capacity) {
            this.capacity = capacity;
            this.queue = new Student[capacity];
            this.front = 0;
            this.rear = 1;
            this.size = 0;
            
        }
    }
}
