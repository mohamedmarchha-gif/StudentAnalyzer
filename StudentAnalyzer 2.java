import java.util.ArrayList;
public class StudentAnalyzer {
    private ArrayList<Student> studentList;

    public StudentAnalyzer(ArrayList<Student> list){
        studentList = list;
    }
    public static void main(String[] args) {
        ArrayList<Student> list = new ArrayList<>();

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
        
        System.out.println(processor.countAbove(90));

        Student highest = processor.findTopStudent();
        System.out.println(highest.getName() + "," + highest.getMarks());

        ArrayList<Student> highestList = processor.getTopStudents(90);
        for (int i = 0; i < highestList.size(); i++){
        Student current = highestList.get(i);
        System.out.println(current.getName() + "," + current.getMarks());
        }

        System.out.println(processor.hasDuplicateNames());

        System.out.println(processor.isSorted());

        System.out.println(processor.countImprovingPairs());
        
    }
    public int countAbove (int threshold){
        int count = 0;

        for(int i = 0; i < studentList.size(); i++){
            if (studentList.get(i).getMarks() > threshold){
                count++;
            }
        }
        return count;
    }

    public void removeFailing(int passMark){
        for(int i = studentList.size() - 1; i >= 0; i--){
            if (studentList.get(i).getMarks() < passMark){
                studentList.remove(i);
            }
        }
    }

    public Student findTopStudent(){
        Student highest = studentList.get(0);

        for(int i = 1; i < studentList.size(); i++){
            if (studentList.get(i).getMarks() > highest.getMarks()){
                highest = studentList.get(i);
            }
        }
        return highest; 
    }
    
    public ArrayList<Student> getTopStudents (int threshold){
        ArrayList<Student> highestList = new ArrayList<>();

        for(int i = 0; i < studentList.size(); i++){
            if (studentList.get(i).getMarks() >= threshold){
                highestList.add(studentList.get(i));
            }
        }
        return highestList;
    }

    public boolean hasDuplicateNames(){
        for(int i = 0; i < studentList.size() - 1; i++){
            for (int j = i + 1; j < studentList.size(); j++){
                if(studentList.get(i).getName().equals(studentList.get(j).getName())){
                    return true;
                }
            }
        }
        return false;
    }

    public boolean isSorted(){
        for (int i = 0; i < studentList.size() - 1; i++){
            if (studentList.get(i).getMarks() > studentList.get(i + 1).getMarks()){
                return false;
            }
        }
        return true;
    }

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