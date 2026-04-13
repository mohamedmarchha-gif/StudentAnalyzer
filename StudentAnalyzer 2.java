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
        list.add(new Student("Mansoor", 96));
        list.add(new Student("Adam", 80));
        list.add(new Student("Abdallah", 82));
        list.add(new Student("Omar", 83));
        list.add(new Student("Yousef", 78));
        list.add(new Student("Hamza", 90));

        
    }
    public int countAbove (int threshold){
        int count = 0;

        for(int i = 0; i < studentList.size(); i++){
            if (studentList.get(i).getMarks() > threshold){
                count++
            }
        }
        return count;
    }
    
}