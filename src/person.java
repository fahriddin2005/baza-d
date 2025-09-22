//class Phone {
//    private String name;
//    private int price;
//    public Phone(String name,int price){
//    this.name = name;
//    this.price = price;
//    }
//    public String getName() {
//        return name;
//    }
//    public int getPrice() {
//        return price;
//    }
//    public void setName(String name){
//        this.name = name;
//    }
//
//    public void setPrice(int price) {
//        this.price = price;
//    }
//}
//class iPhone extends Phone{
//    private int model;
//    public iPhone(String name,int price,int model){
//        super(name,price);
//        this.model = model;
//    }
//    public int getModel(){
//        return model;
//    }
//
//    public void setModel(int model) {
//        this.model = model;
//    }
//}
//class Samsung extends Phone{
//    private double memory;
//    public Samsung(String name,int price,double memory){
//        super(name, price);
//        this.memory = memory;
//    }
//
//    public double getMemory() {
//        return memory;
//    }
//
//    public void setMemory(double memory) {
//        this.memory = memory;
//    }
//}
//class Person<T> {
//    private String name;
//    private double salary;
//    private T phone;
//
//    public Person(String name, double salary, T phone) {
//        this.name = name;
//        this.salary = salary;
//        this.phone = phone;
//    }
//
//    public String getName() {
//        return name;
//    }
//
//    public double getSalary() {
//        return salary;
//    }
//
//    public T getPhone() {
//        return phone;
//    }
//}
//
//
//
//
//
//
//
//
//
////
////public class Main {
////    public static void main(String[] args) {
////// Создаем объекты телефонов
////        Phone iphone1 = new iPhone("iPhone", 50000, 13);
////        Phone iphone2 = new iPhone("iPhone", 55000, 12);
////        Phone samsung1 = new Samsung("Samsung", 40000, 128.0);
////        Phone samsung2 = new Samsung("Samsung", 42000, 64.0);
////
////// Создаем объекты людей с телефонами
////        Person<Phone> person1 = new Person<>("Ryan", 100.4, iphone1);
////        Person<Phone> person2 = new Person<>("Alice", 90.0, samsung1);
////        Person<Phone> person3 = new Person<>("Bob", 110.0, iphone2);
////        Person<Phone> person4 = new Person<>("Eve", 95.5, samsung2);
////
////// Создаем список людей
////        List<Person<Phone>> people = Arrays.asList(person1, person2, person3, person4);
////
////// Удаляем дубликаты пользователей на основе цены, используя Set
////        Set<Person<Phone>> uniquePeople = new HashSet<>(people);
////
////// Вычисляем среднюю цену всех телефонов с использованием Stream API
////        double averagePrice = people.stream()
////                .mapToDouble(person -> person.getPhone().getPrice())
////                .average()
////                .orElse(0.0);
////
////        System.out.println("Уникальные пользователи: " + uniquePeople);
////        System.out.println("Средняя цена телефонов: " + averagePrice);
////    }
////}
////