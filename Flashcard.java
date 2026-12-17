/**
 * One vocabulary card: an English word and its French translation.
 */
public class Flashcard {

    private final String english;
    private final String french;

    public Flashcard(String english, String french) {
        this.english = english;
        this.french = french;
    }

    public String getEnglish() {
        return english;
    }

    public String getFrench() {
        return french;
    }
}