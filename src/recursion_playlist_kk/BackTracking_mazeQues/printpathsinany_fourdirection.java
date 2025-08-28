package recursion_playlist_kk.BackTracking_mazeQues;

import java.util.Arrays;

public class printpathsinany_fourdirection {
    public static void main(String[] args) {
        boolean[][] maze={
                {true,true,true},
                {true,true,true},
                {true,true,true}
        };
        int[][] path= new int[maze.length][maze[0].length];
        pathprint("",maze,0,0,path,1);
    }
    static void pathprint(String p,boolean[][] maze,int r,int c,int[][] path,int step){
        if(r==maze.length-1 && c==maze[0].length-1){
            path[r][c]=step;//last step is also a step
            for(int[] arr:path){
                System.out.println(Arrays.toString(arr));
            }
            System.out.println(p);
            System.out.println();
            return;
        }
        if(maze[r][c]==false){
            return;
        }
        //i am considering this block in my path hence, i will consider it as false
        maze[r][c] = false;
        path[r][c]=step;
        if(r<maze.length-1){
            pathprint(p+'D',maze,r+1,c,path,step+1);
        }
        if(c<maze[0].length-1){
            pathprint(p+'R',maze,r,c+1,path,step+1);
        }
        if(r>0){
             pathprint(p+'U',maze,r-1,c,path,step+1);
        }
        if(c>0){
            pathprint(p+'L',maze,r,c-1,path,step+1);
        }
        //this line is where the function is over
        //so before the function is removed, also remove the changes that were made by that function
        maze[r][c] = true;
        path[r][c]=0;
        //these two lines that are added is called backtracking
    }
}
