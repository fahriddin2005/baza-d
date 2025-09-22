//public class car {
//    import java.util.Scanner;
//import java.util.ArrayList;
//    public class Main {
//        public static void main(String[] args) {
//            Scanner in = new Scanner(System.in);
//            int n = in.nextInt();
//            ArrayList<Integer> numbers = new ArrayList<>();
//            for (int i = 0; i < n; i++) {
//                int num = in.nextInt();
//                numbers.add(num);
//            }
//            for (int i = 0; i < numbers.size(); i++) {
//                int s = numbers.get(i) / 2;
//                System.out.print(s + " ");
//            }
//        }
//    }
//}
//int n = in.nextInt();
//        ArrayList<Integer> numbers = new ArrayList<>();
//        for (int i = 0; i < n; i++) {
//        int num = in.nextInt();
//        numbers.add(num);
//        }
//        int max1 = 0;
//        int max2 = 0;
//
//        for (int num : numbers) {
//        if (num > max1) {
//        max2 = max1;
//        max1 = num;
//        } else if (num > max2 && num != max1) {
//        max2 = num;
//        }
//        }
//        System.out.println(max2);
//        }
//int n = in.nextInt();
//        ArrayList<Integer> numbers = new ArrayList<>();
//        for (int i = 0; i < n; i++) {
//        numbers.add(in.nextInt());
//        }
//        int count = 0;
//        for (int num : numbers) {
//        if (num > 0) {
//        count++;
//        }
//        }
//        System.out.println(count);
//
//        }
//int n = in.nextInt();
//        int l = in.nextInt();
//        int r = in.nextInt();
//        ArrayList<Integer> numbers = new ArrayList<>();
//        for (int i = 0; i < n; i++) {
//        numbers.add(in.nextInt());
//        }
//        int sum = 0;
//        for (int i = l; i <= r; i++) {
//        sum += numbers.get(i);
//        }
//        System.out.println(sum);
//        }
//        }
// ArrayList<Integer> numbers = new ArrayList<>();
//        ArrayList<Integer> nums = new ArrayList<>();
//
//        int num = in.nextInt();
//        while (num != 0) {
//        if (numbers.contains(num)) {
//        if (!nums.contains(num)) {
//        nums.add(num);
//        }
//        } else {
//        numbers.add(num);
//        }
//        num = in.nextInt();
//        }
//        for (int number : nums) {
//        System.out.print(number + " ");
//        }
// ArrayList<Integer> numbers = new ArrayList<>();
//
//        int num = in.nextInt();
//        while (num != 0) {
//        numbers.add(num);
//        num = in.nextInt();
//        }
//
//        for (int number : numbers) {
//        if (isPrime(number)) {
//        System.out.print(number + " ");
//        }
//        }
//        }
//
//public static boolean isPrime(int num) {
//        if (num <= 1) {
//        return false;
//        }
//        for (int i = 2; i <= Math.sqrt(num); i++) {
//        if (num % i == 0) {
//        return false;
//        }
//        }
//        return true;
//HashSet<String> texts = new HashSet<>();
//        for (int i = 0; i < 10; i++) {
//        texts.add(in.next());
//        }
//        System.out.println(texts.size());
//        }
//HashSet<Integer> set = new HashSet<>();
//        for (int i = 0; i < 5; i++) {
//        set.add(in.nextInt());
//        }
//
//        int sum = 0;
//        for (int num : set) {
//        sum += num;
//        }
//
//        System.out.println(sum);
//HashSet<Integer> set = new HashSet<>();
//        int num = in.nextInt();
//        while (num != 0) {
//        set.add(num);
//        num = in.nextInt();
//        }
//
//        int sum = 0;
//        for (int number : set) {
//        sum += number;
//        }
//
//        System.out.println(sum);
//        }
//HashSet<Integer> set = new HashSet<>();
//        int num = in.nextInt();
//        while (num != 0) {
//        set.add(num);
//        num = in.nextInt();
//        }
//        if (set.contains(77)) {
//        System.out.println("YES");
//        } else {
//        System.out.println("NO");
//        }
//Has if (input.equals("stop")) {
//        break;
//        }
//        set.add(input);
//        }
//
//        int sum = 0;
//        for (String str : set) {
//        sum += str.length();
//        }
//
//        System.out.println(sum);
//        }hSet<String> set = new HashSet<>();
//        while (true) {
//        String input = in.nextLine();
//HashSet<String> set = new HashSet<>();
//        String str;
//
//        while (true) {
//        str = in.next().toLowerCase();
//        if (str.equals("stop")) {
//        break;
//        }
//        set.add(str);
//        }
//
//        int count = 0;
//        for (String s : set) {
//        for (int i = 0; i < s.length(); i++) {
//        char ch = s.charAt(i);
//        if (s.charAt(i) == 'a' || s.charAt(i) == 'e' || s.charAt(i) == 'i' || s.charAt(i) == 'o' || s.charAt(i) == 'u') {
//        count++;
//        }
//        }
//        }
//
//        System.out.println(count);
//        } ArrayList<Integer> numbers = new ArrayList<>();
//        int num;
//        while ((num = in.nextInt()) !=0){
//
//            numbers.add(num);
//        }
//        HashSet<Integer> hapNumbers = new HashSet<>(numbers);
//        numbers.clear();
//        numbers.addAll(hapNumbers);
//        System.out.println(numbers);HashSet<String> set1 = new HashSet<>();
//        HashSet<String> set2 = new HashSet<>();
//        boolean enteringSet2 = false;
//        String input = in.nextLine();
//        while (!input.equals("exit")) {
//            set1.add(input);
//            input = in.nextLine();
//            if (input.equals("exit")) {
//                enteringSet2 = true;
//            }
//        }
//        input = in.nextLine();
//        while (!input.equals("exit")) {
//            set2.add(input);
//            input = in.nextLine();
//        }
//        set1.addAll(set2);
//        System.out.println(set1);
//    }

//map
//HashMap<String, Integer> kmap = new HashMap<>();
//        for(int i = 0;i<5;i++){
//        kmap.put(in.next(),in.nextInt());
//        }
//        for(String key:kmap.keySet()){
//        System.out.println(key + " costs " + kmap.get(key) + " USD");
//        } HashMap<String, Integer> footballers = new HashMap<>();
//        for(int i = 0;i<5;i++){
//            String[] input = in.nextLine().split(" ");
//             String name = input[0];
//            int goals = Integer.parseInt(input[1]);
//
//            if (footballers.containsKey(name)) {
//                int currentGoals = footballers.get(name);
//                footballers.put(name, currentGoals + goals);
//            } else {
//                footballers.put(name, goals);
//            }
//        }
//        System.out.println(footballers.size());
//    }HashMap<String, Integer> map = new HashMap<>();
//        while(map.size()<5){
//            String key = in.next();
//            int value = in.nextInt();
//            map.put(key, value);
//        }
//        for(String key : map.keySet()){
//            System.out.println(key + " scored " + map.get(key) + " goals in EPL");
//        }String input = in.nextLine();
//        String[] words = input.split(" ");
//        HashMap<String, Integer> wordCount = new HashMap<>();
//        for (String word : words) {
//            wordCount.put(word, wordCount.getOrDefault(word, 0) + 1);
//        }
//        for (String word : wordCount.keySet()) {
//            System.out.println("'" + word + "' occurs " + wordCount.get(word) + " times");
//        }private String name;
//    private int grade;
//    public Student(){
//
//    }
//    public Student(String name,int grade){
//        this.name = name;
//        this.grade = grade;
//    }
//    public String getName(){
//        return name;
//    }
//    public void setName(String name){
//        this.name = name;
//    }
//    public int getGrade(){
//        return grade;
//    }
//    public void setGrade(int grade){
//        this.grade = grade;
//    }
//}
//
//public class University{
//    //пишите код сюда
//    private HashMap<String, Integer> studentList = new HashMap<>();
//    public HashMap<String, Integer> getStudentList() {
//        return studentList;
//    }
//    public void addStudent(Student student) {
//        studentList.put(student.getName(), student.getGrade());
//    }public class  Product<T> {
//    private String name;
//    private float price;
//    private T category;
//    public Product(){
//
//    }
//    public Product(String name,float price,T category){
//        this.name = name;
//        this.price = price;
//        this.category = category;
//    }
//    public String getName(){
//        return name;
//    }
//    public float getPrice(){
//        return price;
//    }
//    public T getCategory(){
//        return category;
//    }
//    public void setName(String name){
//        this.name = name;
//    }
//    public void setPrice(float price){
//        this.price = price;
//    }
//    public void setCategory(T category){
//         this.category = category;
//    }
//    public String getData() {
//        return "Product: {" + name + "},"+" Price: {" + price + "},"+" Category: {" + category +"}";
//    }
//    //пишите код сюда
//}import java.util.*;
//
//public class Student{
//    private String firstName;
//    private String lastName;
//    private int studentId;
//    private double gpa;
//    public Student(){
//
//    }
//    public Student(String firstName,String lastName,int studentId,double gpa){
//        this.firstName = firstName;
//        this.lastName = lastName;
//        this.studentId = studentId;
//        this.gpa = gpa;
//    }
//    public String getFirstName(){
//        return firstName;
//    }
//    public String getLastName(){
//        return lastName;
//    }
//    public int getStudentId(){
//        return studentId;
//    }
//    public double getGpa(){
//        return gpa;
//    }
//    public void setFirstName(String firstName) {
//        this.firstName = firstName;
//    }
//    public void setLastName(String lastName) {
//        this.lastName = lastName;
//    }
//    public void setStudentId(int studentId) {
//        this.studentId = studentId;
//    }
//    public void setGpa(double gpa) {
//         this.gpa = gpa;
//    }
//    public String toString() {
//        return "Student{" + "firstName='" + firstName + '\'' +", lastName='" + lastName + '\'' +", studentId=" + studentId +", gpa=" + gpa +'}';
//    }
//    //пишите код сюда
//}
//
//public class StudentList<T extends Student> {
//    //пишите код сюда
//    private List<T> students = new ArrayList<>();
//    public StudentList() {
//    }
//    public StudentList(List<T> students) {
//        this.students = students;
//    }
//    public void addStudent(T student) {
//        students.add(student);
//    }
//    public void removeStudent(T student) {
//        students.remove(student);
//    }
//    public T getHighestGpaStudent() {
//        if (students.isEmpty()) {
//            return null;
//        }
//        return Collections.max(students, Comparator.comparingDouble(Student::getGpa));
//    }
//    public void sortByLastName() {
//        Collections.sort(students, Comparator.comparing(Student::getLastName));
//    }
//    public List<T> getStudents() {
//        return students;
//    }
//    public void swap(int index1, int index2) {
//        if (index1 >= 0 && index1 < students.size() && index2 >= 0 && index2 < students.size()) {
//            Collections.swap(students, index1, index2);
//        }
//    }
//}




//public class Car {
//    private String brand;
//    private String model;
//    private int year;
//
//    public Car(String brand, String model, int year) {
//        this.brand = brand;
//        this.model = model;
//        this.year = year;
//    }
//    public String getBrand() {
//        return brand;
//    }
//    public void setBrand(String brand) {
//        this.brand = brand;
//    }
//    public String getModel() {
//        return model;
//    }
//
//    public void setModel(String model) {
//        this.model = model;
//    }
//
//    public int getYear() {
//        return year;
//    }
//
//    public void setYear(int year) {
//        this.year = year;
//    }
//    public static List<Car> getCarsAfterYear(List<Car> cars, int year) {
//        return cars.stream()
//                .filter(car -> car.getYear() > year)
//                .collect(Collectors.toList());
//import java.util.*;
//public class Person{
//    public static void main(String[] args) {
//        Scanner in = new Scanner(System.in);
//        String inputText = in.nextLine();
//        String[] words = inputText.toLowerCase().split("\\s+");
//        HashMap<String, Integer> wordNum = new HashMap<>();
//        for (String word : words) {
//            wordNum.put(word, wordNum.getOrDefault(word, 0) + 1);
//        }
//        for (Map.Entry<String, Integer> entry : wordCount.entrySet()) {
//            System.out.println(entry.getKey() + ": " + entry.getValue());
//        }
//    }
//}

