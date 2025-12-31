import java.util.*;

class Item{
    String name;
    int id;

    Item(String name, int id){
        this.name = name;
        this.id = id;
    }

    @Override
    public String toString(){
        return "ID: " + id + " | Item Name: " + name;
    }
}

public class StorageSystem {
    Scanner in = new Scanner(System.in);
    ArrayList<Item> store = new ArrayList<>();
    boolean Running = true;

    public void StorageAdd(){
        System.out.println("====================");
        System.out.print("Enter Item Name: ");
        in.nextLine();
        String name = in.nextLine();

        System.out.print("Enter Item ID: ");
        int id = 0;
        try{
            id = in.nextInt();
            store.add(new Item(name, id));
            System.out.print("Successfully Added Item: " + name);
            System.out.print("\n\n\n");

        }catch(Exception e){
            System.out.print("Invalid Input...Returning to Menu.");
            System.out.print("\n\n\n");
        }
    }

    public void StorageView(){
        System.out.println("=======STORAGE=======");
        if(store.isEmpty()){
            System.out.println("Storage is currently empty...");
        }
        else{
            for(Item i : store){
                System.out.println(i);
            }
        }
        System.out.print("=================");
        System.out.print("\n\n\n");
    }

    public void StorageItemRemove(){
        System.out.print("Enter ID for Removal: ");
        int idToRemove = in.nextInt();

        boolean exists = store.removeIf(Item -> Item.id == idToRemove);

        if(exists){
            System.out.print("Item has been removed");
        }
        else{
            System.out.print("Item not found...");
        }
    }

    public static void main(String [] args){
        StorageSystem var = new StorageSystem();

        while(var.Running){
            System.out.println("========STORAGE SYSTEM===========");
            System.out.println("[1] Add Item");
            System.out.println("[2] Remove Item");
            System.out.println("[3] View Storage");
            System.out.println("[4] Terminate Process");
            System.out.print("Choice: ");
            int choice = 0;

            try{
                choice = var.in.nextInt();
            }catch(Exception e){
                System.out.print("Please enter a valid number...");
                var.in.next();
                continue;
            }
            switch(choice){

                case 1 -> var.StorageAdd();
                case 2 -> var.StorageItemRemove();
                case 3 -> var.StorageView();
                case 4 -> {
                    System.out.print("Terminating process...");
                    var.Running = false;
                }

            }
        }

    }
}