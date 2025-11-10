import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public class SchoolMap {

    private HashMap<Node, List<String>> map = new HashMap<>();
    private final String INFILEPATH;

    public SchoolMap(String inFilePath) {
        INFILEPATH = inFilePath;
    }

    public HashMap<Node, List<String>> getMap() {
        return map;
    }

    public void readMap() throws IOException {

        File inputFile = new File(INFILEPATH);

        try(BufferedReader br = new BufferedReader(new FileReader(inputFile))) {
            String line = br.readLine();

            //build nodes for key to map
            while (line != null) {
                String[] data = line.split(" ");
                //build each node
                map.put(
                        new Node(data[0],
                                data[1],
                                Integer.parseInt(data[2]),
                                Integer.parseInt(data[3])),
                        new ArrayList<>());

                line = br.readLine();
            }
        }catch (IOException e){
            e.printStackTrace();
        }

        //find child nodes for each node
        for (Node node : map.keySet()) {
            map.get(findNode(node.getName())).add(node.getDestinationName());
        }
    }

    public Node findNode(String name) {
        for (Node node : map.keySet()) {
            if (name.equals(node.getName())) {
                return node;
            }
        }
        return null;
    }

    public List<Node> findChildren(Node node) {
        List<Node> children = new ArrayList<>();

        for(String name : map.get(node)){
            children.add(findNode(name));
        }

        return children;
    }

    public void printMap() {
        for (Node node : map.keySet()) {
            System.out.println(node.toString());
        }
    }

}
