package recursion_playlist_kk.BackTracking_mazeQues;

public class backtracking {
    public static void main(String[] args) {
        boolean[][] maze={
                {true,true,true},
                {true,true,true},
                {true,true,true}
        };
        back("" , maze,0,0);
    }
    static void back(String p,boolean[][] maze,int r,int c){
        if(r==maze.length-1 && c==maze[0].length-1){
            System.out.println(p);
            return;
        }
        if(maze[r][c]==false){
            return;
        }
        //i am considering this block in my path hence, i will consider it as false
        maze[r][c] = false;
        if(r<maze.length-1){
            back(p+'D',maze,r+1,c);
        }
        if(c<maze[0].length-1){
            back(p+'R',maze,r,c+1);
        }
        if(r>0){
            back(p+'U',maze,r-1,c);
        }
        if(c>0){
            back(p+'L',maze,r,c-1);
        }
        //this line is where the function is over
        //so before the function is removed, also remove the changes that were made by that function
        maze[r][c] = true;
        //these two lines that are added is called backtracking
    }
}
