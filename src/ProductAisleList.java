public class ProductAisleList {
    private ProdutoAisle[] aisles;
    private int count;

    public ProductAisleList(int capacity) {
        aisles = new ProdutoAisle[capacity];
        count = 0;
    }

    public void addAisle(ProdutoAisle aisle) {
        if (count < aisles.length) {
            aisles[count] = aisle;
            count++;
        } else {
            System.out.println("Cannot add more aisles. Capacity reached.");
        }
    }

    public ProdutoAisle getAisle(int index) {
        if (index >= 0 && index < count) {
            return aisles[index];
        } else {
            System.out.println("Invalid index.");
            return null;
        }
    }

    public int getCount() {
        return count;
    }
    
}

