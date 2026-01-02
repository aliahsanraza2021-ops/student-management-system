// Main.java
import java.util.InputMismatchException;
import java.util.Scanner;
import java.util.Stack;

public class Main {
    static class Action {
        String type;
        Students s;
        int index;
        Action(String type, Students s, int index){
            this.type=type;
            this.s=s;
            this.index=index;
        }
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int choice=0;
        int noOfAStudents=0;
        Students[] students = new Students[50];
        for(int i=0;i<students.length-1;i++){
            students[i]= new Students();
        }
        Stack<Action> undoStack = new Stack<>();
        while(choice!=6){
            System.out.println("Welcome to our student management system");
            System.out.println("Press 1 to add a student");
            System.out.println("Press 2 to check the list");
            System.out.println("Press 3 to update a student");
            System.out.println("Press 4 to delete a student");
            System.out.println("Press 5 to undo last action");
            System.out.println("Press 6 to exit");

            try {
                choice = input.nextInt();

                switch (choice) {
                    case 1:
                        if(addStudent(students, noOfAStudents, undoStack)){
                            noOfAStudents++;
                        }
                        break;
                    case 2:
                        listStudents(students, noOfAStudents);
                        break;
                    case 3:
                        if(updateStudent(students, noOfAStudents, undoStack)){
                            System.out.println("Student updated");
                        } else {
                            System.out.println("Update failed");
                        }
                        break;
                    case 4:
                        if(deleteStudent(students, noOfAStudents, undoStack)){
                            noOfAStudents--;
                        } else {
                            System.out.println("Delete failed");
                        }
                        break;
                    case 5:
                        if(undoLastAction(students, noOfAStudents, undoStack)){
                            if(!undoStack.isEmpty()){} // keep style
                            noOfAStudents = recalcCount(students);
                        } else {
                            System.out.println("Nothing to undo");
                        }
                        break;
                    case 6:
                        break;
                    default:
                        System.out.println("Invalid input");
                }
            }catch (InputMismatchException e){
                System.err.println("Please Enter a number");
                return;
            }

        }

    }

    public static boolean addStudent(Students[] student,int noOfStudents, Stack<Action> undoStack){
        int rollNo;
        String name;
        double cgpa;
        Scanner input = new Scanner(System.in);
        System.out.println("Enter student name:");
        name = input.next();
        System.out.println("Enter student roll no:");
        rollNo = input.nextInt();
        System.out.println("Enter student cgpa:");
        cgpa = input.nextDouble();

        if(!linearSearch(student,noOfStudents,rollNo) && rollNo>0){
            student[noOfStudents] = new Students(rollNo,name,cgpa);
            undoStack.push(new Action("add", new Students(rollNo,name,cgpa), noOfStudents));
            System.out.println("Student added");
            return true;
        }
        if(rollNo<=0){
            System.out.println("Roll no can not be negative");
            return false;
        }
        System.out.println("Conflicting roll numbers");
        return false;

    }
    public static void bubbleSortRollNo(Students[] student,int noOfStudents){
        if(noOfStudents<=1){
            return;
        }
        for(int i=0;i<noOfStudents-1;i++){
            for(int j=0;j<noOfStudents-1-i;j++){
                if(student[j].rollNo>student[j+1].rollNo){
                    Students temp;
                    temp = student[j];
                    student[j]=student[j+1];
                    student[j+1]=temp;

                }
            }
        }
    }

    public static boolean binarySearch(Students[] student,int low,int high,int key){
        if(high<=0){
            return false;
        }
        while(low<=high){
            int mid = (low+high)/2;
            if(student[mid].rollNo==key){
                return true;
            }
            else if(key<student[mid].rollNo){
                high=mid-1;
            } else if(student[mid].rollNo<key) {
                low=mid+1;
            }
        }
        return false;
    }


    public static void listStudents(Students[] student,int noOfStudents){
        Scanner input = new Scanner(System.in);
        int takeInput;
        System.out.println("Press 1 for roll Number sorting \nPress 2 for Name sorting");
        takeInput = input.nextInt();
        switch (takeInput){
            case 1:
                bubbleSortRollNo(student,noOfStudents);
                break;
            case 2:
                bubbleSortString(student,noOfStudents);
                break;

            default:
                System.out.println("Invalid options");
        }
        for(int i=0;i<noOfStudents;i++){
            System.out.println("Name: "+student[i].name);
            System.out.println("Roll no: "+student[i].rollNo);
            System.out.println("CGPA: "+student[i].cgpa);
        }
    }

    public static boolean linearSearch(Students[] student, int noOfStudents, int key){
        for(int i=0;i<noOfStudents;i++){
            if(key==student[i].rollNo){
                return true;
            }
        }
        return false;
    }

    public static int linearSearchIndex(Students[] student, int noOfStudents, int key){
        for(int i=0;i<noOfStudents;i++){
            if(key==student[i].rollNo){
                return i;
            }
        }
        return -1;
    }

    public static void bubbleSortString(Students student[],int noOfStudents){

        if(noOfStudents<=1){
            return;
        }

        for(int i=0;i<noOfStudents-1;i++) {
            for (int j = 0; j < noOfStudents-1-i; j++) {
                if (student[j].name.compareTo(student[j+1].name)>0){
                    Students temp;
                    temp = student[j];
                    student[j]=student[j+1];
                    student[j+1]=temp;
                }
            }
        }
    }

    public static boolean deleteStudent(Students[] student,int noOfStudents, Stack<Action> undoStack){
        Scanner input = new Scanner(System.in);
        System.out.println("Enter roll no to delete:");
        int key = input.nextInt();
        int idx = linearSearchIndex(student,noOfStudents,key);
        if(idx==-1){
            System.out.println("Student not found");
            return false;
        }
        Students copy = new Students(student[idx].rollNo, student[idx].name, student[idx].cgpa);
        undoStack.push(new Action("delete", copy, idx));
        for(int i=idx;i<noOfStudents-1;i++){
            student[i]=student[i+1];
        }
        student[noOfStudents-1]=new Students();
        System.out.println("Student deleted");
        return true;
    }

    public static boolean updateStudent(Students[] student,int noOfStudents, Stack<Action> undoStack){
        Scanner input = new Scanner(System.in);
        System.out.println("Enter roll no to update:");
        int key = input.nextInt();
        int idx = linearSearchIndex(student,noOfStudents,key);
        if(idx==-1){
            System.out.println("Student not found");
            return false;
        }
        Students old = new Students(student[idx].rollNo, student[idx].name, student[idx].cgpa);
        System.out.println("Enter new name:");
        String newName = input.next();
        System.out.println("Enter new cgpa:");
        double newCgpa = input.nextDouble();
        student[idx].name = newName;
        student[idx].cgpa = newCgpa;
        undoStack.push(new Action("update", old, idx));
        return true;
    }

    public static boolean undoLastAction(Students[] student,int noOfStudents, Stack<Action> undoStack){
        if(undoStack.isEmpty()){
            return false;
        }
        Action a = undoStack.pop();
        if(a.type.equals("delete")){
            int idx = a.index;
            int count = noOfStudents;
            if(count+1>student.length){
                System.out.println("Cannot undo, array full");
                return false;
            }
            for(int i=count;i>idx;i--){
                student[i]=student[i-1];
            }
            student[idx]= new Students(a.s.rollNo, a.s.name, a.s.cgpa);
            return true;
        } else if(a.type.equals("update")){
            int idx = a.index;
            student[idx]= new Students(a.s.rollNo, a.s.name, a.s.cgpa);
            return true;
        } else if(a.type.equals("add")){
            int idx = a.index;
            int count = noOfStudents;
            if(idx<0 || idx>=count) return false;
            for(int i=idx;i<count-1;i++){
                student[i]=student[i+1];
            }
            student[count-1]= new Students();
            return true;
        }
        return false;
    }

    public static int recalcCount(Students[] student){
        int c=0;
        for(int i=0;i<student.length;i++){
            if(student[i]==null) break;
            if(student[i].rollNo!=0) c++;
            else break;
        }
        return c;
    }
}
