// importing arraylist so it functions
import java.util.ArrayList;

public class StudentAnalyzer {
    private ArrayList<Student> studentList;

    public StudentAnalyzer(ArrayList<Student> list){
        studentList = list;
    }
    public static void main(String[] args) {
        // creating list containing all names and marks
        ArrayList<Student> list = new ArrayList<>();

        // adding the names and marks note i added two mohameds and two 96 to check if code runs properly
        list.add(new Student("Mohamed", 90));
        list.add(new Student("Ahmed", 91));
        list.add(new Student("Ali", 94));
        list.add(new Student("Mousa", 96));
        list.add(new Student("Mohamed", 96));
        list.add(new Student("Adam", 80));
        list.add(new Student("Abdallah", 82));
        list.add(new Student("Omar", 83));
        list.add(new Student("Yousef", 78));
        list.add(new Student("Hamza", 90));

        StudentAnalyzer processor = new StudentAnalyzer(list);
        
        // print the results of all methods
        System.out.println(processor.countAbove(90));

        processor.removeFailing(85);
        for (int i = 0; i < list.size(); i++){
            System.out.println(list.get(i).getName + "," + list.get(i).getMarks);
        }
        System.out.println();
        // we do this in order to get a clean result displayed since otherwise it will show random code 
        Student highest = processor.findTopStudent();
        System.out.println(highest.getName() + "," + highest.getMarks());

        // we do this so we can print the result since its a arraylist
        ArrayList<Student> highestList = processor.getTopStudents(90);
        for (int i = 0; i < highestList.size(); i++){
        Student current = highestList.get(i);
        System.out.println(current.getName() + "," + current.getMarks());
        }
        System.out.println();

        System.out.println(processor.hasDuplicateNames());

        System.out.println(processor.isSorted());

        System.out.println(processor.countImprovingPairs());
        
    }
    // this method counts how many students have marks higher than a certain value
    public int countAbove (int threshold){
        int count = 0;

        for(int i = 0; i < studentList.size(); i++){
            if (studentList.get(i).getMarks() > threshold){
                count++;
            }
        }
        return count;
    }
    // this method removes all students who are failing (lower a certain value)
    public void removeFailing(int passMark){
        // we go backwards to avoid index shifting
        for(int i = studentList.size() - 1; i >= 0; i--){
            if (studentList.get(i).getMarks() < passMark){
                studentList.remove(i);
            }
        }
    }
    // finds the student with the highest mark 
    public Student findTopStudent(){
        Student highest = studentList.get(0);

        for(int i = 1; i < studentList.size(); i++){
            if (studentList.get(i).getMarks() > highest.getMarks()){
                highest = studentList.get(i);
            }
        }
        return highest; 
    }
    // this method returns a arraylist of students whose marks are higher than a certain value
    public ArrayList<Student> getTopStudents (int threshold){
        // creating the arraylist we return
        ArrayList<Student> highestList = new ArrayList<>();

        for(int i = 0; i < studentList.size(); i++){
            if (studentList.get(i).getMarks() >= threshold){
                highestList.add(studentList.get(i));
            }
        }
        return highestList;
    }
    // this method checks if there are duplicate names
    public boolean hasDuplicateNames(){
        // we use nested loops so we can compare current name with all other names in the list
        for(int i = 0; i < studentList.size() - 1; i++){
            for (int j = i + 1; j < studentList.size(); j++){
                if(studentList.get(i).getName().equals(studentList.get(j).getName())){
                    return true;
                }
            }
        }
        return false;
    }
    // this method checks if the marks in the list are in non decreasing order (increasing or staying the same)
    public boolean isSorted(){
        for (int i = 0; i < studentList.size() - 1; i++){
            if (studentList.get(i).getMarks() > studentList.get(i + 1).getMarks()){
                return false;
            }
        }
        return true;
    }
    // this method counts the number of times a students mark are higher than the mark before them 
    public int countImprovingPairs(){
        int count = 0;

        for(int i = 1; i < studentList.size(); i++){
            if(studentList.get(i).getMarks() > studentList.get(i - 1).getMarks()){
                count++;
            }
        }
        return count;
    }
}