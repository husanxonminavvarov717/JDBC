import org.example.Database;
import org.example.Users;

void main(String[] args) {

    Scanner scannerInt = new Scanner(System.in);
    Scanner scannerString = new Scanner(System.in);

    System.out.println("""
            1. Create
            2. Read
            3. Update
            4. Delete
            """);
    int tanlash = scannerInt.nextInt();

    switch (tanlash){
        case 1 -> {
            System.out.println(" Enter id ");
            Long userid = scannerInt.nextLong();

            System.out.println(" Enter firtsname ");
            String firstname = scannerString.nextLine();

            System.out.println(" Enter lastname ");
            String lastname = scannerString.nextLine();

            Users users = new Users(userid , firstname, lastname);
            Database database = new Database();
            database.createUser(users);

        }
        case 2 ->{
            Database database = new Database();
            database.readUser();
        }
    }


}