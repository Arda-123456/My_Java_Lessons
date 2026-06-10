package corejava;

/**
 * This program demonstrates abstract classes.
 */
class AbstractClassesDemo {
    void main() {
        var people = new Person[2];

        // fill the people array with Student and Employee objects
        people[0] = new Employee("Harry Hacker", 50000, 1989, 10, 1);
        people[1] = new Student("Maria Morris", "computer science");

        // print out names and descriptions of all Person objects
        for (Person p : people)
            IO.println(p.getName() + ", " + p.getDescription());
    }
}
