import java.util.Iterator;
import java.util.NoSuchElementException;

/**
 * This class represents a line of persons who each carry a parcel, linked together in order.
 *
 * @author Shreyan Kothari
 * @version 1.0
 * @param <T> the type of parcel that persons in this line carry
 */
public class Line<T> implements List<T> {

    private Person<T> firstPerson;
    private int size;

    /**
     * Creates a line whose persons carry the given parcels, in the same order as the array.
     *
     * @param parcel the parcels the persons in this line carry
     * @throws IllegalArgumentException if the array is null or contains any null elements
     */
    public Line(T[] parcel) {
        this();
        if (parcel == null) {
            throw new IllegalArgumentException("The array of parcels cannot be null.");
        }
        for (int i = parcel.length - 1; i >= 0; i--) {
            add(0, parcel[i]);
        }
    }

    /**
     * Creates an empty line.
     */
    public Line() {
        firstPerson = null;
        size = 0;
    }

    /**
     * Returns the first person in line.
     *
     * @return the first person in line, or null if the line is empty
     */
    public Person<T> getFirstPerson() {
        return firstPerson;
    }

    /**
     * Returns the parcels carried by the persons in this line, in order, as an array.
     *
     * @return an array of the parcels in this line
     */
    @SuppressWarnings("unchecked")
    public T[] toArray() {
        T[] arr = (T[]) new Object[size];
        Iterator<T> itr = iterator();
        int i = 0;
        while (itr.hasNext()) {
            arr[i] = itr.next();
            i++;
        }
        return arr;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder(
                String.format("===== LINE %d =====\nisEmpty: %b\nsize: %d\nfirstPerson: %s\n: [",
                        hashCode(),
                        isEmpty(),
                        size(),
                        (firstPerson == null ? "null" : firstPerson.getParcel())));

        T[] people = toArray();
        if (people == null) {
            sb.append("TODO: Implement toArray method...");
        } else {
            for (int i = 0; i < people.length - 1; ++i) {
                sb.append(String.format("%s, ", people[i])); // append all but last value
            }
            if (people.length > 0) {
                sb.append(String.format("%s", people[people.length - 1])); // append last value
            }
        }
        sb.append("]\n============================");
        return sb.toString();
    }

    @Override
    public void add(T element) throws IllegalArgumentException {
        add(size, element);
    }

    @Override
    public void add(int index, T element) throws IndexOutOfBoundsException, IllegalArgumentException {
        if (index < 0 || index > size) {
            throw new IndexOutOfBoundsException(
                    String.format("Index %d is invalid for adding to a line of size %d.", index, size));
        }
        if (element == null) {
            throw new IllegalArgumentException("Cannot add a null parcel to the line.");
        }
        if (index == 0) {
            firstPerson = new Person<T>(element, firstPerson);
        } else {
            Person<T> previous = getPerson(index - 1);
            previous.setNextPerson(new Person<T>(element, previous.getNextPerson()));
        }
        size++;
    }

    @Override
    public T remove() throws NoSuchElementException {
        return remove(0);
    }

    @Override
    public T remove(int index) throws NoSuchElementException, IndexOutOfBoundsException {
        if (isEmpty()) {
            throw new NoSuchElementException("Cannot remove from an empty line.");
        }
        checkIndex(index);
        Person<T> removed;
        if (index == 0) {
            removed = firstPerson;
            firstPerson = removed.getNextPerson();
        } else {
            Person<T> previous = getPerson(index - 1);
            removed = previous.getNextPerson();
            previous.setNextPerson(removed.getNextPerson());
        }
        size--;
        return removed.getParcel();
    }

    @Override
    public T remove(T element) throws IllegalArgumentException, NoSuchElementException {
        if (element == null) {
            throw new IllegalArgumentException("Cannot remove a null parcel from the line.");
        }
        int index = 0;
        Person<T> current = firstPerson;
        while (current != null) {
            if (current.getParcel().equals(element)) {
                return remove(index);
            }
            current = current.getNextPerson();
            index++;
        }
        throw new NoSuchElementException(String.format("The parcel %s is not in the line.", element));
    }

    @Override
    public T set(int index, T element) throws IndexOutOfBoundsException, IllegalArgumentException {
        checkIndex(index);
        if (element == null) {
            throw new IllegalArgumentException("Cannot set a parcel in the line to null.");
        }
        Person<T> person = getPerson(index);
        T replaced = person.getParcel();
        person.setParcel(element);
        return replaced;
    }

    @Override
    public T get(int index) throws IndexOutOfBoundsException {
        checkIndex(index);
        Iterator<T> itr = iterator();
        for (int i = 0; i < index; i++) {
            itr.next();
        }
        return itr.next();
    }

    @Override
    public boolean contains(T element) throws IllegalArgumentException {
        if (element == null) {
            throw new IllegalArgumentException("The line cannot contain a null parcel.");
        }
        Iterator<T> itr = iterator();
        while (itr.hasNext()) {
            if (itr.next().equals(element)) {
                return true;
            }
        }
        return false;
    }

    @Override
    public void clear() {
        firstPerson = null;
        size = 0;
    }

    @Override
    public boolean isEmpty() {
        return size == 0;
    }

    @Override
    public int size() {
        return size;
    }

    @Override
    public Iterator<T> iterator() {
        return new LineIterator<T>(this);
    }

    /**
     * Recursively reverses the order of the persons in this line in place.
     */
    public void reverse() {
        firstPerson = reverse(firstPerson, null);
    }

    /**
     * Reverses the line that starts at current and places it in front of the already reversed persons.
     *
     * @param current  the first person of the line left to reverse
     * @param previous the first person of the part of the line that is already reversed
     * @return the first person of the fully reversed line
     */
    private Person<T> reverse(Person<T> current, Person<T> previous) {
        if (current == null) {
            return previous;
        }
        Person<T> next = current.getNextPerson();
        current.setNextPerson(previous);
        return reverse(next, current);
    }

    /**
     * Throws an exception if the index does not refer to a person currently in the line.
     *
     * @param index the index to check
     * @throws IndexOutOfBoundsException if index is negative or not less than the size of the line
     */
    private void checkIndex(int index) {
        if (index < 0 || index >= size) {
            throw new IndexOutOfBoundsException(
                    String.format("Index %d is invalid for a line of size %d.", index, size));
        }
    }

    /**
     * Returns the person at the specified index. The index must be valid.
     *
     * @param index the index of the person to return
     * @return the person at the specified index
     */
    private Person<T> getPerson(int index) {
        Person<T> current = firstPerson;
        for (int i = 0; i < index; i++) {
            current = current.getNextPerson();
        }
        return current;
    }
}
