import java.util.Iterator;
import java.util.NoSuchElementException;

/**
 * This class tests the Line, Person, and LineIterator classes.
 *
 * @author Shreyan Kothari
 * @version 1.0
 */
public class Driver {
    private static int passed = 0;
    private static int failed = 0;

    /**
     * Runs the tests.
     *
     * @param args the command line arguments (unused)
     */
    public static void main(String[] args) {
        Line<String> line = new Line<String>(new String[] {"A", "B", "C"});
        System.out.println(line);
        check("constructor order", join(line), "A B C");
        check("size", line.size(), 3);

        line.add("D");
        line.add(0, "Z");
        line.add(2, "M");
        line.add(line.size(), "E");
        check("adds", join(line), "Z A M B C D E");
        check("get", line.get(2), "M");
        check("contains true", line.contains("D"), true);
        check("contains false", line.contains("Q"), false);
        check("set returns old", line.set(0, "Y"), "Z");
        check("remove front", line.remove(), "Y");
        check("remove index", line.remove(1), "M");
        check("remove last index", line.remove(line.size() - 1), "E");
        check("remove element", line.remove(new String("C")), "C");
        check("after removes", join(line), "A B D");
        check("size after removes", line.size(), 3);

        line.reverse();
        check("reverse", join(line), "D B A");
        check("first after reverse", line.getFirstPerson().getParcel(), "D");
        System.out.println(line);

        Line<Integer> empty = new Line<Integer>();
        empty.reverse();
        check("empty isEmpty", empty.isEmpty(), true);
        System.out.println(empty);
        empty.add(5);
        empty.reverse();
        check("single reverse", empty.get(0), 5);
        empty.clear();
        check("clear", empty.size(), 0);
        check("clear first", empty.getFirstPerson(), null);

        Line<Integer> nums = new Line<Integer>(new Integer[] {1, 2, 3});
        checkThrows("ctor null array", IllegalArgumentException.class, () -> new Line<String>(null));
        checkThrows("ctor null element", IllegalArgumentException.class,
                () -> new Line<String>(new String[] {"A", null}));
        checkThrows("add null", IllegalArgumentException.class, () -> nums.add(null));
        checkThrows("add bad index", IndexOutOfBoundsException.class, () -> nums.add(4, 9));
        checkThrows("add both bad", IndexOutOfBoundsException.class, () -> nums.add(-1, null));
        checkThrows("remove empty", NoSuchElementException.class, () -> empty.remove());
        checkThrows("remove empty bad index", NoSuchElementException.class, () -> empty.remove(-3));
        checkThrows("remove bad index", IndexOutOfBoundsException.class, () -> nums.remove(3));
        checkThrows("remove null element", IllegalArgumentException.class, () -> nums.remove((Integer) null));
        checkThrows("remove missing element", NoSuchElementException.class,
                () -> nums.remove(Integer.valueOf(42)));
        checkThrows("set both bad", IndexOutOfBoundsException.class, () -> nums.set(3, null));
        checkThrows("set null", IllegalArgumentException.class, () -> nums.set(0, null));
        checkThrows("get bad index", IndexOutOfBoundsException.class, () -> nums.get(3));
        checkThrows("get empty", IndexOutOfBoundsException.class, () -> empty.get(0));
        checkThrows("contains null", IllegalArgumentException.class, () -> nums.contains(null));
        checkThrows("iterator null line", IllegalArgumentException.class, () -> new LineIterator<String>(null));
        checkThrows("person null parcel", IllegalArgumentException.class, () -> new Person<String>(null));
        checkThrows("next past end", NoSuchElementException.class, () -> empty.iterator().next());
        check("nums untouched", join(nums), "1 2 3");

        System.out.printf("%d passed, %d failed%n", passed, failed);
    }

    /**
     * Joins the parcels of a line into one string by explicitly using its iterator.
     *
     * @param line the line to join
     * @param <T>  the type of parcel in the line
     * @return the parcels separated by spaces
     */
    private static <T> String join(Line<T> line) {
        StringBuilder sb = new StringBuilder();
        Iterator<T> itr = line.iterator();
        while (itr.hasNext()) {
            sb.append(itr.next());
            if (itr.hasNext()) {
                sb.append(" ");
            }
        }
        return sb.toString();
    }

    /**
     * Records whether the actual value equals the expected value.
     *
     * @param name     the name of the test
     * @param actual   the actual value
     * @param expected the expected value
     */
    private static void check(String name, Object actual, Object expected) {
        if (actual == null ? expected == null : actual.equals(expected)) {
            passed++;
        } else {
            failed++;
            System.out.printf("FAIL %s: expected %s but got %s%n", name, expected, actual);
        }
    }

    /**
     * Records whether the action throws exactly the expected type of exception with a message.
     *
     * @param name     the name of the test
     * @param expected the expected exception class
     * @param action   the action to run
     */
    private static void checkThrows(String name, Class<?> expected, Runnable action) {
        try {
            action.run();
            failed++;
            System.out.printf("FAIL %s: nothing was thrown%n", name);
        } catch (RuntimeException e) {
            if (e.getClass() == expected && e.getMessage() != null) {
                passed++;
            } else {
                failed++;
                System.out.printf("FAIL %s: got %s%n", name, e);
            }
        }
    }
}
