package koma;

public class Pawn extends Piece {

    public Pawn(boolean white) {
        super(white);
    }

    @Override
    public boolean canMove(Piece[][] board, int fr, int fc, int tr, int tc) {

        if (!inside(tr, tc))
            return false;

        int dir = white ? 1 : -1;

        // 1マス前進
        if (tc == fc &&
            tr == fr + dir &&
            board[tr][tc] == null)
            return true;

        // 2マス前進
        if (!hasMoved() &&
            tc == fc &&
            tr == fr + dir * 2 &&
            board[fr + dir][fc] == null &&
            board[tr][tc] == null)
            return true;

        // 斜め取り
        if (Math.abs(tc - fc) == 1 &&
            tr == fr + dir &&
            board[tr][tc] != null &&
            !sameColor(board, tr, tc))
            return true;

        return false;
    }

    @Override
    public boolean attacks(Piece[][] board, int fr, int fc, int tr, int tc) {

        int dir = white ? 1 : -1;

        return tr == fr + dir &&
               Math.abs(tc - fc) == 1;
    }


    public boolean canPromote(int row) {

        return (white && row == 7)
            || (!white && row == 0);
    }

    @Override
    public String getSymbol() {
        return white ? "♙" : "♟";
    }
}