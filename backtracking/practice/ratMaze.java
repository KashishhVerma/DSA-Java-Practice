
public class ratMaze {
    public static void main(String[] args) {
        
    
    int maze[][] = { { 1, 0, 0, 0 },
            { 1, 1, 0, 0 },
            { 0, 1, 0, 0 },
            {1, 1, 1, 1}};
            solveMaze(maze);
    }
    public static boolean solveMazeUtil(int maze[][],int x,int y,int sol[][]){
        if(x==maze.length-1 && y==maze.length-1 && maze[x][y]==1){
            sol[x][y]=1;
            return true;
        }
        if(isSafe(maze,x,y)==true){
            if(sol[x][y]==1){
                return false;
                sol[x][y]=1;
                
            }
        }
    }
}
