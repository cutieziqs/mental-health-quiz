/**
 * PageProvider defines methods for accessing a full set of learning pages,
 * including retrieval of page titles and formatted content.
 * Creator: Yap Sin Er 
 * Tester： Chemmyline
 */
public interface PageProvider {

    PageContent[] getAllPages();
    int getPageCount();
    String getPageTitle(int index);
    String getPageContent(int index);
}
