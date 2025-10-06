package linked_list;

public class Test {
    public static void main(String[] args) {
        StudentMS sms = new StudentMS();

        Student s1 = new Student("MS01", "Tran Thi A", 18, 9.8f);
        Student s2 = new Student("MS02", "Nguyen Van B", 22, 8.2f);
        Student s3 = new Student("MS03", "Nguyen Thi C", 24, 7.2f);
        Student s4 = new Student("MS04", "Tran Van D", 25, 7.5f);

        sms.addStudent(s1);
        sms.addStudent(s2);
        sms.addStudent(s3);
        sms.addStudent(s4);

        System.out.println("===== Danh sach sinh vien =====");
        sms.printList();

        System.out.println("\n===== Tim sinh vien MS02 =====");
        System.out.println(sms.findStudent(new Student("MS02", "", 0, 0)));

        System.out.println("\n===== Cap nhat sinh vien MS03 =====");
        Student newS3 = new Student("MS03", "Nguyen Thi C Updated", 24, 8.0f);
        sms.update(newS3);
        sms.printList();

        System.out.println("\n===== Xoa sinh vien MS01 =====");
        sms.remove(s1);
        sms.printList();

        System.out.println("\n===== Dem sinh vien ten 'Tran Van D' =====");
        System.out.println("Số lượng: " + sms.countStudent("Tran Van D"));
    }
}
