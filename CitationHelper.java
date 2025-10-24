import Lists.List;

public class CitationHelper {
    
    public static String formatAuthor(String authorName) {
        String[] nameParts = authorName.split(" ");
        if (nameParts.length < 2) {
            return authorName; // Return as is if there's no space
        }
        else {
            String author = "";
            for (int i = 0; i < nameParts.length - 1; i++) {
                if (!nameParts[i].isEmpty()) {
                    author += nameParts[i].charAt(0) + ". ";
                 }  
            }
             author +=  nameParts[nameParts.length - 1].trim();
             return author.trim();
        }   

    }



    /**
     * Updated to use our List type.
     * 
     * @param authors - List of author names as strings
     * @return string with all authors formatted and appended together for reference.
     */
    public static String authorsToString(List authors) {
        StringBuilder authorsString = new StringBuilder();

        authors.moveToStart();
        for (int i = 0; i < authors.length(); i++) {
            if (i > 0 && i == authors.length() - 1 && authors.length() > 1) {
                if (authors.length() > 2)
                    authorsString.append(", & ");
                else
                    authorsString.append(" & ");
            } else if (i > 0) {
                authorsString.append(", ");
            }

            authorsString.append(formatAuthor((String) authors.getValue()));
            authors.next();
        }

        return authorsString.toString();
    }

}
