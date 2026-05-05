import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Character_Storage {
    private List<Character> list;

    public Character_Storage(String filename) {
        list = new ArrayList<>();
        try (Scanner sc = new Scanner(new File(filename))) {
            if (sc.hasNextLine()) sc.nextLine();
            while (sc.hasNextLine()) {
                String[] d = sc.nextLine().split(",");
                if (d.length >= 8) {
                    list.add(new Character(
                            d[1].trim(),
                            d[5].trim().equalsIgnoreCase("Alive"),
                            d[2].trim(),
                            d[4].trim().equalsIgnoreCase("Male"),
                            d[7].trim(),
                            Integer.parseInt(d[6].trim().replaceAll("[^0-9]", "0")),
                            d[3].trim()
                    ));
                }
            }
        } catch (FileNotFoundException e) {
            e.printStackTrace();
        }
    }

    public String getCharacterIdentity(String name) {
        int index = list.indexOf(name);
        if (index == -1) {
            return "Error: Character not found";
        } else {
            return (list.get(index)).getIdentity();
        }
    }
    
    public Character findRandom() {
        int r = (int) (Math.random() * 21142) + 1;
        return list.get(r);
    }

    public ArrayList<Character> sortByUniverse(String u) {
        ArrayList<Character> r = new ArrayList<>();
        for (Character c : list) {
            if (u.equals(c.getUniverse())) {
                r.add(c);
            }
        }
        return r;
    }

    public ArrayList<Character> sortBySex(String s) {
        ArrayList<Character> r = new ArrayList<>();
        boolean se = s.equals("Male");
        for (Character c : list) {
            if (c.isSex() == se) {
                r.add(c);
            }
        }
        return r;
    }




}