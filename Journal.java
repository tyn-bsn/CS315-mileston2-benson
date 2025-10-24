import Lists.*;

public class Journal extends AbstractCitation {

    protected String journalName;
    protected int volume;
    protected int issue;
    protected String pages;

    public Journal(String refId, String refType, String title, List authors,
            String journalName, int volume, int issue, String pages,
            String month, int year) {
        super(refId, refType, title, authors, month, 1, year);
        this.journalName = journalName;
        this.pages = pages;
        this.volume = volume;
        this.issue = issue;
    }

    @Override
    public Journal clone() {
        return new Journal(super.refId, refType, title, authors, journalName, volume, issue, pages, month, year);
    }

    /** Generates and returns the citation in a formatted string. */
    public String getCitation() {
        String authStr = CitationHelper.authorsToString(authors);
        return authStr + ", \"" + title + ",\" " + journalName + ", vol. " + volume
                + ", no. " + issue + ", pp. " + pages + ", "
                + month.substring(0, 3) + ". " + year + ".";
    }

    public static void main(String[] args) {
        List authors = new LList();
        authors.append("John Doe");

        Journal j1 = new Journal("J001", "Journal", "A Study on Something", authors,
                "International Journal of Studies", 12, 3, "45-67", "March", 2022);
        j1.addNote("Skim methods section for sample size.");
        j1.addNote("Use Figure 2 to justify baseline.");

        Journal j2 = new Journal("J002", "Journal", "Another Study on Something", authors,
                "International Journal of Studies", 13, 1, "12-34", "January", 2023);

        System.out.println("\nJournal 1 (with notes):");
        System.out.println(j1);

        System.out.println("\nJournal 2 (no notes):");
        System.out.println(j2);
    }
}