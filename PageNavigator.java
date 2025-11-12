/**
 * Provides navigation methods for moving between pages in a learning module
 * This interface helps to decouple navigation logic from content structure
 * Creator： Yap Sin Er
 * Tester： Chemmyline
 */
public interface PageNavigator {
    void nextPage() throws Exception;
    void previousPage() throws Exception;
    int getCurrentPageIndex();
    String getCurrentPageContent();
}
