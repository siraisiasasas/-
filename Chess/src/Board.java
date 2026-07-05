import javax.swing.*;

import java.awt.*;
import java.awt.event.*;
import koma.Piece;

public class Board extends JFrame {

    private JButton[][] squares;
    private Game game;

    private int selectedRow = -1;
    private int selectedCol = -1;

    public Board() {

        game = new Game();

        setTitle("Chess");
        setSize(700,700);
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        squares = new JButton[8][8];

        JPanel panel = new JPanel(new GridLayout(8,8));

        Font font = new Font("SansSerif",Font.PLAIN,40);

        for(int r=0;r<8;r++){

            for(int c=0;c<8;c++){

                JButton b=new JButton();

                b.setFont(font);

                if((r+c)%2==0)
                    b.setBackground(Color.WHITE);
                else
                    b.setBackground(Color.GRAY);

                final int row=r;
                final int col=c;

                b.addActionListener(new ActionListener(){

                    @Override
                    public void actionPerformed(ActionEvent e){

                        click(row,col);

                    }

                });

                squares[r][c]=b;

                panel.add(b);

            }

        }

        add(panel);

        drawBoard();

    }

    private void drawBoard(){

        Piece[][] board=game.getBoard();

        for(int r=0;r<8;r++){

            for(int c=0;c<8;c++){

                if(board[r][c]==null)
                    squares[r][c].setText("");
                else
                    squares[r][c].setText(board[r][c].getSymbol());

            }

        }

    }
    private void click(int row,int col){

        if(selectedRow==-1){

            if(game.getBoard()[row][col]!=null){
                selectedRow=row;
                selectedCol=col;
            }

        } else {

            if(game.move(selectedRow,selectedCol,row,col)){
                drawBoard();
            }

            selectedRow=-1;
            selectedCol=-1;
        }
    }
}