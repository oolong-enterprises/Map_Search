import java.util.*;

public class DepthSearch {

    private static List<Node> shortestSteps = new ArrayList<>();

    public static List<Node> search(Node startNode, String end, List<Node> steps, SchoolMap schoolMap) {
        //add current step to the list
        steps.add(startNode);

        //error checking
        if(!schoolMap.getMap().containsKey(startNode) || !schoolMap.getMap().containsKey(schoolMap.findNode(end))) {
            System.out.println("invalid start or end node");
            return new ArrayList<>();
        }
        //if reach the end
        if (startNode.getName().equals(end)) {
            if (shortestSteps.isEmpty() || steps.size() < shortestSteps.size()) {
                shortestSteps = new ArrayList<>(steps);
                //print
                System.out.println("PATH FOUND!!!!!");
                printPath(shortestSteps);
            }
            return steps;
        }


        //check if already too long
        if (!shortestSteps.isEmpty() && steps.size() >= shortestSteps.size()) {
            System.out.println("Too many steps");
            return new ArrayList<>();
        }



        //for each child node
        for(Node node : schoolMap.findChildren(startNode)) {
            System.out.print(node.getName() + " -> ");
            //if already passed that node end that path
            if(!steps.contains(node)) {
                search(node, end, new ArrayList<>(steps), schoolMap);
            }else{
                System.out.println("Cannot go in circles, end of line");
            }
        }
        return shortestSteps;
    }

    public static void printPath(List<Node> path) {
        System.out.println("path:");
        for(Node node : path) {
            System.out.print(node.getName() + " -> ");
        }
        System.out.println("\n");
    }

}
