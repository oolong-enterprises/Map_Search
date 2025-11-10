import java.io.*;
import java.util.*;

public class Main {

    private static final String INFILEPATH = "src/main/resources/mit_map.txt";

    public static void main(String[] args) throws IOException {

        SchoolMap schoolMap = new SchoolMap(INFILEPATH);
        schoolMap.readMap();

        List<Node> steps = new LinkedList<Node>();

        List<Node> path = DepthSearch.search(schoolMap.findNode("35"), "50", steps ,schoolMap );

        DepthSearch.printPath(path);

    }


}
