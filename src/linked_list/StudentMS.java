package linked_list;

public class StudentMS {
    private LinkedList<Student> list;

    public StudentMS() {
        this.list = new LinkedList<>();
    }

    public void addStudent(Student student) {
        list.addLast(student);
    }

    public void printList() {
        list.traverse();
    }

    public boolean findStudent(Student student) {
        return list.findItem(student);
    }

    public boolean update(Student student) {
        Node<Student> tmp = list.getHead();
        while (tmp != null) {
            Student st = tmp.getData();
            if (st.getId().equals(student.getId())) {
                st.setFullName(student.getFullName());
                st.setAge(student.getAge());
                st.setGpa(student.getGpa());
                return true;
            }
            tmp = tmp.getNext();
        }
        return false;
    }

    public void remove(Student student) {
        list.remove(student);
    }

    public int countStudent(String fullName) {
        int count = 0;
        Node<Student> tmp = list.getHead();
        while (tmp != null) {
            if (tmp.getData().getFullName().equals(fullName)) {
                count++;
            }
            tmp = tmp.getNext();
        }
        return count;
    }
}
