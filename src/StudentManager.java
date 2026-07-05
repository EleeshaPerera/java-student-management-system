public class StudentManager {
    Student[] students=new Student[100];
    int count=0;

    public void addStudent(Student s){
        students[count]=s;
        count++;

    }
    public void viewStudents() {
        for (int i = 0; i < count; i++) {
            students[i].display();
        }
    }
    public void searchStudent(int id){
        for(int i=0;i<count;i++){
            if(students[i].id==id){
                students[i].display();
                return;

            }
        }
        System.out.println("Student not found");
    }
    public void deleteStudent(int id) {
        for (int i = 0; i < count; i++) {
            if (students[i].id == id) {

                for (int j = i; j < count - 1; j++) {
                    students[j] = students[j + 1];
                }

                count--;
                System.out.println("Deleted successfully");
                return;
            }
        }
    }
}
