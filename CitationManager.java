import Lists.*;

public class CitationManager {

    // Three queues, one per type (Task 2)
    private Queue journalQueue;
    private Queue conferenceQueue;
    private Queue websiteQueue;

    public CitationManager() {
        this.journalQueue = new LQueue();
        this.conferenceQueue = new LQueue();
        this.websiteQueue = new LQueue();
    }

    /**
     * Add a citation and route it to the proper queue while preserving arrival
     * order.
     */
    public void addCitation(Citation c) {
        if (c instanceof Journal) {
            journalQueue.enqueue(c);
        } else if (c instanceof Conference) {
            conferenceQueue.enqueue(c);
        } else if (c instanceof Website) {
            websiteQueue.enqueue(c);
        } else {
            // Fallback by refType (case-insensitive), if needed
            String t = c.getRefType() == null ? "" : c.getRefType().toLowerCase();
            if (t.contains("journal"))
                journalQueue.enqueue(c);
            else if (t.contains("conf"))
                conferenceQueue.enqueue(c);
            else if (t.contains("web"))
                websiteQueue.enqueue(c);
            else
                journalQueue.enqueue(c); // default bucket
        }
    }

    /**
     * Print a single queue’s contents without losing them (dequeue→print→enqueue
     * back).
     */
    private void printAndRestore(String heading, Queue q) {
        System.out.println(heading);
        int n = q.length();
        for (int i = 0; i < n; i++) {
            Citation cit = (Citation) q.dequeue();
            System.out.println(cit); // uses AbstractCitation.toString(): citation + notes
            System.out.println();
            q.enqueue(cit);
        }
    }

    /**
     * Print all citations grouped by type and in arrival order within each group.
     */
    public void printAllCitations() {
        printAndRestore("=== JOURNAL ARTICLES ===", journalQueue);
        printAndRestore("=== CONFERENCE PAPERS ===", conferenceQueue);
        printAndRestore("=== WEBSITES ===", websiteQueue);
    }

    /** Demo per rubric: 3 of each type; some with notes; then print. */
    public static void main(String[] args) {
        CitationManager mgr = new CitationManager();

        // Authors lists
        List a1 = new LList();
        a1.append("Alice Johnson");
        a1.append("Bob Smith");
        List a2 = new LList();
        a2.append("John Doe");
        List a3 = new LList();
        a3.append("Dana Scully");
        a3.append("Fox Mulder");

        // Journals (3)
        Journal j1 = new Journal("J001", "Journal", "Threshold Models in Practice", a2,
                "J. Applied Methods", 10, 2, "101-120", "May", 2021);
        j1.addNote("Great overview of baseline tuning.");
        Journal j2 = new Journal("J002", "Journal", "Margins and Myths", a2,
                "J. Learning Theory", 14, 1, "1-22", "Jan", 2023);
        Journal j3 = new Journal("J003", "Journal", "Regularization Revisited", a1,
                "Computing Surveys", 7, 4, "55-79", "Oct", 2020);
        j3.addNote("Use as background section citation.");

        // Conferences (3)
        Conference c1 = new Conference("C001", "Conference", "Fast Trees for Big Data", a1,
                "KDD", "San Francisco", "CA", "USA", "August", 15, 2022, "200-210");
        c1.addNote("Re-implement split scoring.");
        Conference c2 = new Conference("C002", "Conference", "Neighbor Tricks", a1,
                "NeurIPS", "New Orleans", "LA", "USA", "Dec", 3, 2023, "123-145");
        Conference c3 = new Conference("C003", "Conference", "Naive Bayes Still Works", a2,
                "ICML", "Vienna", "–", "Austria", "July", 20, 2021, "77-90");

        // Websites (3)
        Website w1 = new Website("W001", "Website", "Evaluation Metrics Cheat Sheet", a3,
                "ML Wiki", "https://example.org/metrics", "March", 10, 2024);
        w1.addNote("Confusion matrix definitions aligned with class policy.");
        Website w2 = new Website("W002", "Website", "KNN Explained", a3,
                "Data Notes", "https://example.org/knn", "April", 12, 2023);
        Website w3 = new Website("W003", "Website", "Decision Trees Guide", a3,
                "Learn ML", "https://example.org/trees", "Jan", 8, 2022);

        // Load into manager (mixed order to show grouping & stability)
        mgr.addCitation(c1);
        mgr.addCitation(j1);
        mgr.addCitation(w1);
        mgr.addCitation(j2);
        mgr.addCitation(c2);
        mgr.addCitation(w2);
        mgr.addCitation(j3);
        mgr.addCitation(c3);
        mgr.addCitation(w3);

        // Print grouped bibliography
        mgr.printAllCitations();
    }
}
