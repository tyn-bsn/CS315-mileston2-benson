import Lists.*;

public abstract class AbstractCitation implements Citation, Comparable<Citation> {

    protected String refId;
    protected String refType;
    protected String title;
    protected List authors;
    protected String month;
    protected int day;
    protected int year;

    // Task 1: notes stored in our linked-list implementation
    protected List notes;

    public AbstractCitation(String refId, String refType, String title, List authors, String month, int day,
            int year) {
        this.refId = refId;
        this.refType = refType;
        this.title = title;
        this.authors = authors;
        this.month = month;
        this.day = day;
        this.year = year;

        // Initialize notes list
        this.notes = new LList();
    }

    /** Creates and returns a deep copy of this citation. */
    public abstract Citation clone();

    // Notes API

    /** Add a user note to this citation. */
    public void addNote(String note) {
        if (note != null) {
            notes.append(note);
        }
    }

    /** @return true if this citation currently has any notes. */
    public boolean hasNotes() {
        return !notes.isEmpty();
    }

    /** (Optional helper) number of notes */
    public int noteCount() {
        return notes.length();
    }

    // Getters

    public String getRefId() {
        return refId;
    }

    public String getRefType() {
        return refType;
    }

    public String getTitle() {
        return title;
    }

    /** Returns a list of authors, which are strings. */
    public List getAuthors() {
        return authors;
    }

    /** Returns the publication year of the citation. */
    public int getYear() {
        return year;
    }

    // compareTo

    public int compareTo(Citation other) {
        int comp_auth = CitationHelper.authorsToString(authors)
                .compareTo(CitationHelper.authorsToString(other.getAuthors()));
        if (comp_auth != 0) {
            return comp_auth;
        } else {
            return year - other.getYear();
        }
    }

    /** Generates and returns the citation in a formatted string. */
    public abstract String getCitation();

    /**
     * Concrete toString here (not in subclasses).
     */
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(getCitation());

        if (!notes.isEmpty()) {
            notes.moveToStart();
            for (int i = 0; i < notes.length(); i++) {
                sb.append("\n").append((String) notes.getValue());
                notes.next();
            }
        }
        return sb.toString();
    }
}