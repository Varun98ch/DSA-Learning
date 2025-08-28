package recursion;

public class mazewithobstrical1 {
    public static void main(String[] args) {
        boolean[][] maze={
                {true,true,true},
                {true,false,true},
                {true,true,true}
        };
        obstriclamaze("",0,0,maze);
    }
    public static void obstriclamaze(String p,int r,int c,boolean[][] maze){
        if(r==maze.length-1 && c==maze[0].length-1){
            System.out.println(p);
            return;
        }
        if(maze[r][c]==false){
            return;
        }
        if(r<maze.length-1){
            obstriclamaze(p+"D",r+1,c,maze);
        }
        if(c<maze[0].length-1){
            obstriclamaze(p+"R",r,c+1,maze);
        }
    }
}
