import java.nio.file.Files;
import java.nio.file.Paths;
import java.io.IOException;

public class day2 {
    public static void main(String args[]) throws IOException{
        part1();
        part2();
    }

    public static void part1() throws IOException{
        char[] waypointPattern = {'r', 'o', 'y', 'g', 'b', 'v'};
        char[] instructions = Files.readAllLines(Paths.get("input2.txt")).get(0).toCharArray();
        int currentWaypoint = 0;
        int totalDistance = 0;
        for(int i = 0; i < instructions.length; i++){
            do{
                totalDistance += 1;
                currentWaypoint += 1;
                if(currentWaypoint == 6){
                    currentWaypoint = 0;
                }
            }while(instructions[i] != waypointPattern[currentWaypoint]);
        }
        System.out.println("Day 1: " + totalDistance);
    }

    public static void part2() throws IOException{
        char[] waypointPattern = {'r', 'o', 'y', 'g', 'b', 'v'};
        char[] instructions = Files.readAllLines(Paths.get("input2.txt")).get(0).toCharArray();
        int currentWaypoint = 0;
        int totalDistance = 0;
        char temp;
        for(int i = 0; i < instructions.length - 1; i++){
            for(int j = 0; j < instructions.length - 1 - i; j++){
                if(eval(instructions[j]) > eval(instructions[j+1])){
                    temp = instructions[j];
                    instructions[j] = instructions[j+1];
                    instructions[j+1] = temp;
                }
            }
        }

        for(int i = 0; i < instructions.length; i++){
            do{
                totalDistance += 1;
                currentWaypoint += 1;
                if(currentWaypoint == 6){
                    currentWaypoint = 0;
                }
            }while(instructions[i] != waypointPattern[currentWaypoint]);
        }
        System.out.println("Day 1: " + totalDistance);
    }
    public static int eval(int instruction){
        switch(instruction){
            case 'r':
                return 0;
            case 'v':
                return 1;
            case 'b':
                return 2;
            case 'g':
                return 3;
            case 'y':
                return 4;
            case 'o':
                return 5;
        }
        return -1;
    }
}