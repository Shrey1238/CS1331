/**
 * This class represents a person in line who carries a parcel.
 *
 * @author Shreyan Kothari
 * @version 1.0
 * @param <T> the type of parcel this person carries
 */
public class Person<T> {
    private T parcel;
    private Person<T> nextPerson;

    /**
     * Creates a person with the given parcel and next person in line.
     *
     * @param parcel     the parcel this person carries
     * @param nextPerson the next person in line
     * @throws IllegalArgumentException if parcel is null
     */
    public Person(T parcel, Person<T> nextPerson) {
        setParcel(parcel);
        setNextPerson(nextPerson);
    }

    /**
     * Creates a person with the given parcel and nobody behind them in line.
     *
     * @param parcel the parcel this person carries
     * @throws IllegalArgumentException if parcel is null
     */
    public Person(T parcel) {
        this(parcel, null);
    }

    /**
     * Returns the parcel this person carries.
     *
     * @return the parcel this person carries
     */
    public T getParcel() {
        return parcel;
    }

    /**
     * Sets the parcel this person carries.
     *
     * @param parcel the new parcel
     * @throws IllegalArgumentException if parcel is null
     */
    public void setParcel(T parcel) {
        if (parcel == null) {
            throw new IllegalArgumentException("A person's parcel cannot be null.");
        }
        this.parcel = parcel;
    }

    /**
     * Returns the next person in line.
     *
     * @return the next person in line, or null if this person is last
     */
    public Person<T> getNextPerson() {
        return nextPerson;
    }

    /**
     * Sets the next person in line.
     *
     * @param nextPerson the new next person in line
     */
    public void setNextPerson(Person<T> nextPerson) {
        this.nextPerson = nextPerson;
    }
}
