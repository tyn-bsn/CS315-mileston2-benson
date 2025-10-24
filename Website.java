import Lists.*;

public class Website extends AbstractCitation {

    protected String websiteTitle;
    protected String url;

    public Website(String refId, String refType, String title, List authors,
            String websiteTitle, String url,
            String month, int day, int year) {
        super(refId, refType, title, authors, month, day, year);
        this.websiteTitle = websiteTitle;
        this.url = url;
    }

    @Override
    public Website clone() {
        return new Website(refId, refType, title, authors, websiteTitle, url, month, day, year);
    }

    // Getters specific to Website
    public String getUrl() {
        return url;
    }

    public String getWebsite() {
        return websiteTitle;
    }

    @Override
    public int compareTo(Citation other) {
        int comp_auth = CitationHelper.authorsToString(authors)
                .compareTo(CitationHelper.authorsToString(other.getAuthors()));
        if (comp_auth != 0)
            return comp_auth;
        else
            return year - other.getYear();
    }

    /** Generates and returns the citation in a formatted string. */
    public String getCitation() {
        String authStr = CitationHelper.authorsToString(authors);
        return authStr + ". \"" + title + ".\" " + websiteTitle + ". Accessed: "
                + month.substring(0, 3) + ". " + day + ", " + year + ". [Online]. Available: " + url;
    }

    public static void main(String[] args) {
        List authors = new LList();
        authors.append("Dana Scully");
        authors.append("Fox Mulder");

        Website w1 = new Website("W123", "Website", "Search Tips",
                authors, "Google Search Help", "https://support.google.com", "March", 10, 2024);
        w1.addNote("Capture exact-phrase search syntax.");
        w1.addNote("Note site: operator examples.");

        Website w2 = new Website("W124", "Website", "Bing Features",
                authors, "Bing", "https://www.bing.com", "April", 12, 2023);

        System.out.println("\nWebsite 1 (with notes):");
        System.out.println(w1);

        System.out.println("\nWebsite 2 (no notes):");
        System.out.println(w2);
    }
}