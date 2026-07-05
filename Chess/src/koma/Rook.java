package koma;

public class Rook extends SlidingPiece {

    public Rook(boolean white) {
        super(white);
    }

    @Override
    public boolean canMove(Piece[][] board, int fr, int fc, int tr, int tc) {

        if (!inside(tr, tc))
            return false;

        if (fr != tr && fc != tc)
            return false;

        int dr = Integer.compare(tr, fr);
        int dc = Integer.compare(tc, fc);

        return pathClear(board, fr, fc, tr, tc, dr, dc)
                && !sameColor(board, tr, tc);
    }

    @Override
    public boolean attacks(Piece[][] board, int fr, int fc, int tr, int tc) {
        return canMove(board, fr, fc, tr, tc);
    }

    @Override
    public String getSymbol() {
        return white ? "♖" : "♜";
    }
}