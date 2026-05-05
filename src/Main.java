
void main() {
    Scanner scan = new Scanner(System.in);
    System.out.println("What action would you like to do?: " +
            "\n(1): Find a random Character" +
            "\n(2): Find out a Character's identity" +
            "\n(3): Sort by Universe" +
            "\n(4): Sort by Gender");
    System.out.print("Choice: ");
    int choice = scan.nextInt();
    scan.nextLine();
    Character_Storage storage = new Character_Storage("comic_characters.csv");

    switch (choice) {
        case 1:
            Character ca = storage.findRandom();
            System.out.print(ca);
            break;
        case 2:
            System.out.print("Enter a character's name: ");
            String name = scan.nextLine();
            scan.nextLine();
            String a = storage.getCharacterIdentity(name);
            System.out.println(a);
            break;
        case 3:
            ArrayList<Character> universe = new ArrayList<>();
            System.out.print("What universe to you want (Marvel or DC): ");
            String uni = scan.nextLine();
            scan.nextLine();
            universe = storage.sortByUniverse(uni);
            for (Character c : universe) {
                System.out.println(c);
            }
            break;
        case 4:
            ArrayList<Character> gender = new ArrayList<>();
            System.out.print("Pick Male or Female: ");
            String c = scan.nextLine();
            scan.nextLine();

            gender = storage.sortBySex(c);
            for (Character g : gender) {
                System.out.println(g);
            }
            break;
        default:
            System.out.println("Invalid Choice!");
            break;
    }
}
