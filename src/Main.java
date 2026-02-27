
void main() {


    List<Student> students = List.of(
            new Student("Mārtiņš Kalniņš", 9.2),
            new Student("Elza Bērziņa", 9.0),
            new Student("Dace Ozoliņa", 8.7),
            new Student("Gustavs Liepiņš", 9.5),
            new Student("Jānis Vītols", 7.8),
            new Student("Laura Krūmiņa", 8.4),
            new Student("Edgars Jansons", 9.1),
            new Student("Liene Eglīte", 8.2),
            new Student("Andris Graudiņš", 7.5),
            new Student("Zane Balode", 8.9),
            new Student("Kristaps Dambis", 6.9),
            new Student("Ieva Riekstiņa", 9.3),
            new Student("Edvards Ozols", 7.2),
            new Student("Signe Pumpure", 8.6),
            new Student("Kaspars Abele", 9.0)
    );


    //filter students with grade above 8.5
    students.stream()
            .filter(s -> s.getGrade() > 8.5 )
            .forEach(s -> System.out.println(s.getName() + " : " + s.getGrade()));

    System.out.println("---------------------------------");

    //get only names of students with the grade above 8.5
    students.stream()
            .filter(s -> s.getGrade() > 8.5 )
            .map(s -> s.getName())
            .forEach(System.out::println);

    System.out.println("---------------------------------");

    Student bestStudent = students.stream()
            .max(Comparator.comparing(Student::getGrade))
            .orElse(null);
    System.out.println("Best student: " + bestStudent.getName() + " , with a grade of:" + bestStudent.getGrade());

    System.out.println("--------------------------------");





}
