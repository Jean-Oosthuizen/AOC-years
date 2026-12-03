import java.nio.file.Files;
import java.nio.file.Paths;
import java.io.IOException;

public class day3 {
  public static void main(String[] args) throws IOException{
    part1();
    part2();
  }

  public static void part1() throws IOException{
    // load data into 2D character grid
    String[] lines = Files.readAllLines(Paths.get("input3.txt")).toArray(new String[0]);
    char[][] grid = new char[lines.length][];
    for (int i = 0; i < lines.length; i++) {
      grid[i] = lines[i].toCharArray();
    }

    // loop through checking each top-left corner
    int lineLen = grid[0].length;
    int lineCount = grid.length;
    int squareCount = 0;
    int squareSize = 0;

    for(int cornRow = 0; cornRow < lineCount-1; cornRow++){
      for(int cornCol = 0; cornCol < lineLen-1; cornCol++){
        // if this is a valid top-left corner
        if(grid[cornRow][cornCol] == '#'){
          
          // loop to find the enxt tree
          for(int checkCol = cornCol+1; checkCol < lineLen; checkCol++){

            // check if we've found another tree on the row
            if(grid[cornRow][checkCol] == '#'){
              squareSize = checkCol - cornCol;

              // check if the square will make us access outside the array
              if(lineCount - cornRow > squareSize){ 
                
                // check bottom left and bottom right corners
                if(grid[cornRow + squareSize][cornCol] == '#' && grid[cornRow + squareSize][cornCol + squareSize] == '#'){
                  squareCount += 1;
                }
              }
            }
          }
        }
      }
    }
    System.out.println("Day1: " + squareCount);
  }

  public static void part2() throws IOException{
    // load data into 2D character grid
    String[] lines = Files.readAllLines(Paths.get("input3.txt")).toArray(new String[0]);
    char[][] grid = new char[lines.length][];
    for (int i = 0; i < lines.length; i++) {
      grid[i] = lines[i].toCharArray();
    }

    int lineLen = grid[0].length;
    int lineCount = grid.length;
    int squareCount = 0;
    int squareXsize = 0;
    int squareYsize = 0;

    // loop through each top-left corner
    for(int cornRow = 0; cornRow < lineCount-1; cornRow++){
      for(int cornCol = 0; cornCol < lineLen-1; cornCol++){

        // if this is a valid top-left corner
        if(grid[cornRow][cornCol] == '#'){

          // loop to find the top-right corner. only checking in the area to the bottom-right of the tree.
          for(int checkRow = cornRow; checkRow < lineCount; checkRow++){
            for(int checkCol = cornCol+1; checkCol < lineLen; checkCol++){

              // check if we've found another tree on the row
              if(grid[checkRow][checkCol] == '#'){
                squareXsize = checkCol - cornCol;
                squareYsize = checkRow - cornRow;
                
                // check if the square will make us access outside the array
                if(
                  // bottom-left corner
                  inRange(cornCol - squareYsize, lineLen) &&
                  inRange(cornRow + squareXsize, lineCount) &&
                  // bottom-right corner
                  inRange(cornCol + squareXsize - squareYsize, lineLen) &&
                  inRange(cornRow + squareXsize + squareYsize, lineCount)
                ){
                  // check bottom left and bottom right corners
                  
                  if(
                    grid[cornRow + squareXsize][cornCol - squareYsize] == '#' && 
                    grid[cornRow + squareXsize + squareYsize][cornCol + squareXsize - squareYsize] == '#'
                  ){
                    squareCount += 1;
                  }
                }
              }
            }
          }
        }
      }
    }
    System.out.println("Day2: " + squareCount);
  }

  public static boolean inRange(int coordinate, int maxCoordinate){
    if(0 <= coordinate && coordinate < maxCoordinate){
      return true;
    } else{
      return false;
    }
  }

}