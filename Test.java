import java.io.File;
import java.util.ArrayList;
import java.util.Scanner;


public class Test {
    public static void main(String[] args) {
        HashMap<String, String> hashWords = new HashMap<>(50000);
        try{
            Scanner read = new Scanner(new File("dictionary.txt"));
            while(read.hasNextLine()){
                String line = read.nextLine();
                String[] tokens = line.split("\\|");
                hashWords.put(tokens[0], tokens[1]);
            }
            read.close();
        }
        catch(Exception e){
            System.out.println("File not found");
        }
        System.out.println("Size of the HashMap: " + hashWords.size());
        LinkedList<String> lWords = new LinkedList<>();
        TreeSet<String> bstWords = new TreeSet<>();

        ArrayList<MapEntry<String, String>> al = hashWords.toList();

        hashWords.clear();
        //Testing the add method
        testAdd(al, hashWords, bstWords, lWords);
        testContains(al,hashWords, bstWords, lWords);

        System.out.println("Max number of collisions: " + hashWords.collisions());
    }

    public static void testAdd(ArrayList<MapEntry<String, String>> al,
                               HashMap<String, String> hash,
                               TreeSet<String> bst,
                               LinkedList<String> ll){
            int index = 0;
            int totalLL = 0, totalBST = 0, totalHash = 0;
            System.out.println("\nTesting add / put methods:");
            for(MapEntry<String, String> entry: al){
                hash.put(entry.getKey(), entry.getValue());
                bst.add(entry.getKey());
                ll.add(entry.getKey());
                totalLL += ll.addIterations;
                totalBST += bst.addIterations;
                totalHash += hash.putIterations;
                if(hash.size() % 1500 == 0){
                    System.out.printf("%-20s\t%-15d\t%-15d\t%-15\n", 
                    entry.getKey(), ll.addIterations, bst.addIterations, hash.putIterations);
                }
            index++;
            }
             System.out.printf("%-20s\t%-15d\t%-15d\t%-15\n", 
                    "Average", totalLL/al.size(), totalBST/al.size(), totalHash/al.size());
    }
    public static void testContains(ArrayList<MapEntry<String, String>> al,
                                    HashMap<String, String> hash,
                                    TreeSet<String> bst,
                                    LinkedList<String> ll){
            int index = 0;
            int totalLL = 0, totalBST = 0, totalHash = 0;
            System.out.println("\nTesting contains / get methods:");
            for(int i = 0 ; i<1000; i++){
                int j = (int)(Math.random() * al.size());
                String word = al.get(j).getKey();
                hash.get(word);
                bst.contains(word);
                ll.contains(word);
                totalLL += ll.addIterations;
                totalBST += bst.addIterations;
                totalHash += hash.putIterations;
                if(index % 50 == 0){
                    System.out.printf("%-20s\t%-15d\t%-15d\t%-15\n", 
                    word, ll.addIterations, bst.addIterations, hash.putIterations);
                }
            index++;
            }
             System.out.printf("%-20s\t%-15d\t%-15d\t%-15\n", 
                    "Average", totalLL/1000, totalBST/1000, totalHash/1000);
        }
}
