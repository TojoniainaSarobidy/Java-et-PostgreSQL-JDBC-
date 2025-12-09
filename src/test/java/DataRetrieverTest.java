import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import java.time.Instant;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class DataRetrieverTest {

    private static DataRetriever dataRetriever;

    @BeforeAll
    public static void setup() {
        dataRetriever = new DataRetriever();
    }

    @Test
    public void testGetAllCategories() {
        List<Category> categories = dataRetriever.getAllCategories();
        assertNotNull(categories, "La liste des catégories ne doit pas être nulle");
        assertTrue(categories.size() > 0, "Il doit y avoir au moins une catégorie");
    }

    @Test
    public void testGetProductList() {
        List<Product> products = dataRetriever.getProductList(1, 5);
        assertNotNull(products, "La liste des produits ne doit pas être nulle");
        assertTrue(products.size() <= 5, "La liste ne doit pas dépasser la taille demandée");
    }

    @Test
    public void testGetProductsByCriteria_nameFilter() {
        List<Product> products = dataRetriever.getProductsByCriteria("Dell", null, null, null);
        assertNotNull(products);
        for (Product p : products) {
            assertTrue(p.getName().toLowerCase().contains("dell"));
        }
    }

    @Test
    public void testGetProductsByCriteria_dateFilter() {
        Instant start = Instant.parse("2024-02-01T00:00:00Z");
        Instant end = Instant.parse("2024-03-01T23:59:59Z");
        List<Product> products = dataRetriever.getProductsByCriteria(null, null, start, end);
        assertNotNull(products);
        for (Product p : products) {
            assertTrue(!p.getCreationDateTime().isBefore(start) && !p.getCreationDateTime().isAfter(end));
        }
    }

    @Test
    public void testGetProductsByCriteria_pagination() {
        List<Product> products = dataRetriever.getProductsByCriteria(null, null, null, null, 1, 10);
        assertNotNull(products);
        assertTrue(products.size() <= 10);
    }
}