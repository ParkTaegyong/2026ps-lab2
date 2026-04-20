package J071.model;

import java.util.Scanner;

public interface iCRUD {
    public Object createItem();
    public int addItem(Scanner s);
    public int updateItem(Scanner s);
    public int deleteItem();
}
