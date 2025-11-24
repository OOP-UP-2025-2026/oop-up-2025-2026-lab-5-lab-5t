package ua.opnu;

import javax.swing.JOptionPane;
import java.util.Random;

public class Main {

    static class TimeSpan {
        private int hours, minutes;
        public TimeSpan() { this.hours=0; this.minutes=0; }
        public TimeSpan(int minutes) { this.hours=minutes/60; this.minutes=minutes%60; }
        public TimeSpan(int hours, int minutes) { this.hours=hours+minutes/60; this.minutes=minutes%60; }
        public TimeSpan(TimeSpan other) { this.hours=other.hours; this.minutes=other.minutes; }

        public void add(int hours, int minutes) { this.hours+=hours+minutes/60; this.minutes+=minutes%60; }
        public void add(int minutes) { add(0, minutes); }
        public void add(TimeSpan other) { add(other.hours, other.minutes); }

        @Override
        public String toString() { return hours + " год " + minutes + " хв"; }
    }

    static class Person {
        protected String lastName, firstName;
        protected int age;
        public Person(String lastName, String firstName, int age) { this.lastName=lastName; this.firstName=firstName; this.age=age; }
        @Override public String toString() { return "Людина " + lastName + " " + firstName + ", вік: " + age; }
    }

    static class Student extends Person {
        private String group, studentId;
        public Student(String lastName, String firstName, int age, String group, String studentId) {
            super(lastName, firstName, age); this.group=group; this.studentId=studentId;
        }
        @Override public String toString() {
            return "Студент групи " + group + ", " + lastName + " " + firstName + ", вік: " + age
                    + ". Номер студентського квитка: " + studentId;
        }
    }

    static class Lecturer extends Person {
        private String department; private double salary;
        public Lecturer(String lastName, String firstName, int age, String department, double salary) {
            super(lastName, firstName, age); this.department=department; this.salary=salary;
        }
        @Override public String toString() {
            return "Викладач кафедри " + department + ", " + lastName + " " + firstName + ", вік: " + age
                    + ". Зарплата: " + salary;
        }
    }

    static class GameShape {}
    static class Rock extends GameShape { public String toString(){ return "Камінь"; } }
    static class Paper extends GameShape { public String toString(){ return "Папір"; } }
    static class Scissors extends GameShape { public String toString(){ return "Ножиці"; } }

    static GameShape generateShape() {
        int rand = new Random().nextInt(3);
        if(rand==0) return new Rock();
        else if(rand==1) return new Paper();
        else return new Scissors();
    }

    static int checkWinner(GameShape player, GameShape computer) {
        if(player.getClass()==computer.getClass()) return 0;
        if(player instanceof Rock && computer instanceof Scissors) return 1;
        if(player instanceof Paper && computer instanceof Rock) return 1;
        if(player instanceof Scissors && computer instanceof Paper) return 1;
        return -1;
    }

    public static void main(String[] args) {
        // ======= TimeSpan =======
        String hStr = JOptionPane.showInputDialog("Введіть години:");
        String mStr = JOptionPane.showInputDialog("Введіть хвилини:");
        int h = Integer.parseInt(hStr);
        int m = Integer.parseInt(mStr);
        TimeSpan ts = new TimeSpan(h, m);
        ts.add(45);
        JOptionPane.showMessageDialog(null, "Поточний час: " + ts);

        // ======= Наследование =======
        Person p1 = new Person("Іваненко", "Петро", 35);
        Student s1 = new Student("Петренко", "Олена", 20, "CS-101", "12345");
        Lecturer l1 = new Lecturer("Сидоренко", "Ігор", 40, "Математика", 15000);
        Person[] people = {p1, s1, l1};
        StringBuilder sb = new StringBuilder("=== Люди ===\n");
        for(Person person: people) sb.append(person).append("\n");
        JOptionPane.showMessageDialog(null, sb.toString());

        // ======= RoShamBo =======
        String input = JOptionPane.showInputDialog("Введіть камінь, ножиці або папір:").toLowerCase();
        GameShape playerShape;
        switch(input){
            case "камінь": playerShape=new Rock(); break;
            case "ножиці": playerShape=new Scissors(); break;
            case "папір": playerShape=new Paper(); break;
            default: JOptionPane.showMessageDialog(null,"Невірний вибір!"); return;
        }
        GameShape computerShape = generateShape();
        int result = checkWinner(playerShape, computerShape);
        String message = "Гравець: "+playerShape+", Комп'ютер: "+computerShape+"\n";
        if(result==1) message+="Переміг гравець!";
        else if(result==-1) message+="Переміг комп'ютер!";
        else message+="Нічия!";
        JOptionPane.showMessageDialog(null, message);
    }
}
