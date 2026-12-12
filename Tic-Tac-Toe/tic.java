import java.util.Scanner;
class tic{
        public static void main(String[]args){

        char[][] board =new char[3][3];

        for(int row=0;row<board.length;row++){

                for(int col=0;col<board[row].length;col++){
                 
                        board[row][col] = ' ';

                }
        }
        char player ='x';
        boolean gameOver = false;

        Scanner sc=new Scanner(System.in);

        while(!gameOver){

                printBoard(board);
                System.out.print("player" + player+ " enter:");
                int row = sc.nextInt();
                int col = sc.nextInt();

                System.out.println();

                if(board[row][col]== ' '){
                        board[row][col] = player;//place the element
                        gameOver = haveWon(board,player);

                        if(gameOver){

                                 System.out.println("player" + player+ " has won:");

                        }
                        else{
                                //if(player == 'x'){
                                  //      player == 'o';
                                //}else{
                                 //       player = 'x';
                                //}

                                player =(player == 'x')? 'o':'x';
                        }

                }else{
                        System.out.println("Invalid move..try again");
                }
        }

        printBoard(board);

        }
        public static boolean haveWon(char[][] board, char player){

                //check the rows
                for(int row=0;row<board.length;row++){

                        if(board[row][0]== player && board[row][1]== player && board[row][2]== player){

                         return true;       
                        }
        }

        //check for the col

        for(int col=0;col<board[0].length;col++){

                        if(board[0][col]== player && board[1][col]== player && board[2][col]== player){

                         return true;       
                        }
        }

        //diagonal

        if(board[0][0] == player &&  board[1][1] == player && board[2][2] == player){
               return true;
        }

        if(board[0][2] == player &&  board[1][1] == player && board[2][0] == player){
return true;
         
        }
          
        
        return false;

         
        }


        public static void printBoard(char[][] board){
                for(int row=0;row<board.length;row++){

                for(int col=0;col<board[row].length;col++){
                 
                        System.out.print(board[row][col] + " |");

                }
                System.out.println();
        }

        }
}