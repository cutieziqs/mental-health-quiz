/**
 * LearningModule is responsible for navigating and providing access
 * to a list of learning content pages. It implements both PageProvider
 * and PageNavigator to offer complete control and access over content flow.
 * Creator： Yap Sin Er
 * Tester： Chemmyline
 */
import java.util.List;


public class LearningModule extends AbstractModule implements PageProvider, PageNavigator {

    // List of all content pages
    private List<PageContent> pages;
    // Index of the current page being viewed
    private int currentPage;

    /**
     * Constructor initializes the module with title, author, description,
     * and the full list of content pages.
     */

    public LearningModule(String moduleTitle, String author, String description, List<PageContent> pages) {
        super(moduleTitle, author, description);
        this.pages = pages;
        this.currentPage = 0;
    }

    //reset current page back to the first page
    public void reset() {
        this.currentPage = 0;
    }
    
    // Moves to the next page. Throws exception if already at the last page.
    @Override
    public void nextPage() throws PageOutOfBoundsException {
        if (currentPage >= pages.size() - 1) {
            throw new PageOutOfBoundsException("You're already at the last page.");
    }
    currentPage++;
    }

    //Moves to the previous page. Throws exception if already at the first page.
    @Override
    public void previousPage() throws PageOutOfBoundsException {
        if (currentPage <= 0) {
            throw new PageOutOfBoundsException("You're already at the first page.");
    }
    currentPage--;
}

    //Returns the index of the current page
    @Override
    public int getCurrentPageIndex() {
        return currentPage;
    }

    //Returns the string content of the current page using PageContent's toString().
    @Override
    public String getCurrentPageContent() {
        if (pages.isEmpty()) return "No content available.";
        return pages.get(currentPage).toString(); // use PageContent's toString()
    }

    //Returns all pages as an array.
    @Override
    public PageContent[] getAllPages() {
        return pages.toArray(new PageContent[0]);
    }

    //Returns the total number of pages in the module.
    @Override
public int getPageCount() {
    return pages.size();
}

//Retrieves the title of the page at the specified index.
// Returns null if the index is invalid.
@Override
public String getPageTitle(int index) {
    if (index >= 0 && index < pages.size()) {
        return pages.get(index).getTitle();
    } else {
        return "Invalid page index";
    }
}

/**
 * Retrieves formatted text content of the page at the specified index.
 * If the index is valid, returns a structured summary combining plain,
 * bold, and italic text. If not, returns a fallback message.
 */
@Override
public String getPageContent(int index) {
    if (index >= 0 && index < pages.size()) {
        PageContent page = pages.get(index);
        return "Plain: " + page.getTextContentPlain() + "\n"
             + "Bold: " + page.getTextContentBold() + "\n"
             + "Italic: " + page.getTextContentItalic();
    } else {
        return "No content available for this page.";
    }
}

    //implement AbstractModule method
    @Override
    public void loadContent() {
        
    }

    @Override
    public void displayContent() {
        
    }

    // inheritance can be use or rewrite
    @Override
    public void printModuleInfo() {
        super.printModuleInfo(); //can directly call parent constructor
    }

    @Override
    public String getModuleSummary() {
        return "This module contains " + pages.size() + " pages about mental health.";
    }
}
