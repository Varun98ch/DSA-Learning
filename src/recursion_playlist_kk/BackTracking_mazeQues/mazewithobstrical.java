package recursion_playlist_kk.BackTracking_mazeQues;

public class mazewithobstrical {
    public static void main(String[] args) {
        boolean[][] maze={
                {true,true,true},
                {true,false,true},
                {true,true,true}
        };
        mazepat("",maze,0,0);

    }
    static void mazepat(String p,boolean[][] maze,int r,int c){
        if(r==maze.length-1 && c==maze[0].length-1){
            System.out.println(p);
            return;
        }
        if(maze[r][c]==false){
            return;
        }
        if(r<maze.length-1){
            mazepat(p+'D',maze,r+1,c);
        }
        if(c<maze[0].length-1){
            mazepat(p+'R',maze,r,c+1);
        }

    }
}
