import java.util.Iterator;
import java.util.NoSuchElementException;

/**
 * This class represents an iterator over the parcels carried by the persons in a Line.
 *
 * @author Shreyan Kothari
 * @version 1.0
 * @param <T> the type of parcel that persons in the line carry
 */
public class LineIterator<T> implements Iterator<T> {
    private Person<T> nextPerson;

    /**
     * Creates an iterator that starts at the first person of the given line.
     *
     * @param line the line to iterate over
     * @throws IllegalArgumentException if line is null
     */
    public LineIterator(Line<T> line) {
        if (line == null) {
            throw new IllegalArgumentException("Cannot iterate over a null line.");
        }
        nextPerson = line.getFirstPerson();
    }

    /**
     * Checks whether there is another person to iterate over.
     *
     * @return whether there is another person to iterate over
     */
    @Override
    public boolean hasNext() {
        return nextPerson != null;
    }

    /**
     * Returns the parcel held by the next person in line and advances to the person after them.
     *
     * @return the parcel held by the next person in line
     * @throws NoSuchElementException if there are no more parcels to iterate over
     */
    @Override
    public T next() {
        if (!hasNext()) {
            throw new NoSuchElementException("There are no more parcels to iterate over.");
        }
        T parcel = nextPerson.getParcel();
        nextPerson = nextPerson.getNextPerson();
        return parcel;
    }
}
