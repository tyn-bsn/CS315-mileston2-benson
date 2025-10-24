import Lists.*;

public class Conference extends AbstractCitation {

    protected String conferenceName;
    protected String city;
    protected String state;
    protected String country;
    protected String pages;

    public Conference(String refId, String refType, String title, List authors,
            String conferenceName, String city, String state, String country,
            String month, int day, int year, String pages) {
        super(refId, refType, title, authors, month, day, year);
        this.conferenceName = conferenceName;
        this.city = city;
        this.state = state;
        this.country = country;
        this.pages = pages;
    }

    @Override
    public Conference clone() {
        return new Conference(refId, refType, title, authors,
                conferenceName, city, state, country, month, day, year, pages);
    }

    /** Generates and returns the citation in a formatted string. */
    public String getCitation() {
        String authStr = CitationHelper.authorsToString(authors);
        return authStr + ", \"" + title + ",\" in " + conferenceName + ", " + city + ", " + state + ", " + country
                + ", " + month.substring(0, 3) + ". " + day + ", " + year + ", pp. " + pages + ".";
    }

    public static void main(String[] args) {
        List authors = new LList();
        authors.append("Alice Johnson");
        authors.append("Bob Smith");
        authors.append("Charlie Brown");

        Conference c1 = new Conference("C123", "Conference", "AI Innovations",
                authors, "AI Conference 2023", "New York", "NY", "USA", "October", 15, 2023, "1-10");
        c1.addNote("Key baseline comparisons on pp. 3–5.");
        c1.addNote("Replicate ablation results.");

        Conference c2 = new Conference("C124", "Conference", "AI Flips and Flops",
                authors, "International Robotics Conference", "Westingham", "Wales", "UK", "January", 15, 2024,
                "2-130");

        System.out.println("\nConference 1 (with notes):");
        System.out.println(c1);

        System.out.println("\nConference 2 (no notes):");
        System.out.println(c2);
    }
}