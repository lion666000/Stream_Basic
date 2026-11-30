void main() {

    /*
    List<Integer> list = new ArrayList<>();

    for (int i = 1; i <= 10; i++) {
        list.add(i);
    }

    list.stream()
            .filter(x -> x % 2 == 0)
            .forEach(System.out::println);

     */


    /*
    List<Integer> list = Arrays.asList(10,11,12,13,14,15,16,17,18,19,20);

    list.stream()
            .filter(x -> x % 3 == 0)
            .forEach(System.out::println);

    double avg = IntStream.rangeClosed(10,20)
            .average()
            .orElse(0);
    System.out.println(avg);

     */

    /*
    List<String> names = Arrays.asList("Anna", "Petr");

    List<Integer> lenghts = names.stream().map(String::length).toList();

    System.out.println(lenghts);

    List<String> otherList = names.stream().filter(name -> name.length() >= 4).map(String::toUpperCase).toList();
    System.out.println(otherList);

     */
    /*
    List<String> names = Arrays.asList("Anna", "Petr");

    List<String> firstLetters = names.stream().map(s -> s.substring(0,1)).collect(Collectors.toList());
    System.out.println(firstLetters);


    String collectJoined = names.stream().collect(Collectors.joining(", "));
    System.out.println(collectJoined);

     */

    /*
    List<String> names = Arrays.asList("Anna", "Petr");

    long count = names.stream().filter(n -> n.startsWith("A")).count();
    System.out.println(count);

    boolean containse = names.stream().anyMatch(n -> n.contains("e"));
    System.out.println(containse);


     */

    /*
    List<String> names = Arrays.asList("Erb", "Anna", "Petr", "Hafik");

    Optional<String> first = names.stream().filter(n -> n.length() > 3).findFirst();
    System.out.println(first.get());

    Stream<String> longer = names.stream().filter(n -> n.length() > 3).limit(3);
    System.out.println(longer.collect(Collectors.toList()));

     */


    List<Person> people = new ArrayList<>();
    people.add(new Person("Julia", 18));
    people.add(new Person("Uruk", 19));
    people.add(new Person("Echt", 20));
    people.add(new Person("Zoom", 21));
    people.add(new Person("Boom", 5));
    people.add(new Person("Wert", 23));
    people.add(new Person("Xerb", 24));
    people.add(new Person("Ochtopon", 15));
    people.add(new Person("Aaaaaa", 26));
    people.add(new Person("Hrlp", 16));

    Predicate<Person> vek = i -> i.getAge() > 18;

    people.stream()
            .filter(vek)
            .sorted(Comparator.comparing(Person::getAge))
            .forEach(System.out::println);

    double avgAge = people.stream()
            .filter(p -> p.getAge() > 18)
            .mapToInt(Person::getAge)
            .average()
            .orElse(0);

    long adults = people.stream()
            .filter(p -> p.getAge() >= 18)
            .count();

    System.out.println(avgAge);
    System.out.println(adults);

    Predicate<Integer> sude = i -> i % 2 == 0;
    IntStream.rangeClosed(1, 10).boxed().filter(sude).forEach(System.out::println);

    Function<Integer, String> trans = i -> "Cislo: " + i;

    List<Integer> cisla = List.of(1, 2, 3, 4, 5);

    cisla.stream().map(trans).forEach(System.out::println);


    Consumer<String> printer = s -> System.out.println("->" + s);

    printer.accept("Ahoj");

    Consumer<Integer> printer2 = s -> System.out.println("[" + s + "]");

    List<Integer> integers = List.of(3,7,10);

    integers.stream().forEach(printer2);
}
