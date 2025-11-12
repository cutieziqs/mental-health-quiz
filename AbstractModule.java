/**
 * Provides common structure and behavior for modules while enforcing
 * implementation of core content handling methods
 * Creator： Yap Sin Er
 * Tester： Chemmyline
 */
public abstract class AbstractModule {
    // variable
    private String moduleTitle;
    private String author;
    private String description;

    // constructor
    public AbstractModule(String moduleTitle, String author, String description) {
        this.moduleTitle = moduleTitle;
        this.author = author;
        this.description = description;
    }

    // abstract method
    // Concrete implementations must define how content is initialized
    public abstract void loadContent();
    // Concrete implementations must define presentation logic
    public abstract void displayContent();

    
    public void printModuleInfo() {
        System.out.println("Module Title: " + moduleTitle);
        System.out.println("Author: " + author);
    }

    public String getModuleSummary() {
        return "Module Summary: " + description;
    }
}
