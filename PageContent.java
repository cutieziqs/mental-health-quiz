/**
 * Represents a single content page in the learning module
 * Creator： Yap Sin Er
 * Tester： Chemmyline 
 */
public class PageContent {
    private int pageNumber;
    private String title;
    private String textContentBold;
    private String textContentItalic;
    private String textContentPlain;
    private String imageURL;
    private String audioURL;

// Constructs a new PageContent with all required elements
    public PageContent(String pageNumber, String title, String textContentBold,
                       String textContentItalic, String textContentPlain,
                       String imageURL, String audioURL) {
        this.pageNumber = Integer.parseInt(pageNumber);
        this.title = title;
        this.textContentBold = textContentBold;
        this.textContentItalic = textContentItalic;
        this.textContentPlain = textContentPlain;
        this.imageURL = imageURL;
        this.audioURL = audioURL;
    }

    //return the page's sequential number
    public int getPageNumber() {
        return pageNumber;
    }
    // eturn the display title of the page
    public String getTitle() {
        return title;
    }

    public String getTextContentBold() {
        return textContentBold;
    }

    public String getTextContentItalic() {
        return textContentItalic;
    }

    public String getTextContentPlain() {
        return textContentPlain;
    }
    public String getImageURL() {
        return imageURL;
    }

    public String getAudioURL() {
        return audioURL;
    }

    /**
     * Provides a string representation of the page
     * Defaults to plain text content for simplicity
     */
    @Override
    public String toString() {
        return textContentPlain; 
    }
}
