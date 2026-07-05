package koma;

public class King extends SteppingPiece {

    public King(boolean white) {
        super(white);
    }

    @Override
    public boolean canMove(Piece[][] board, int fr, int fc, int tr, int tc) {

        if (!inside(tr, tc))
            return false;

        int dr = Math.abs(tr - fr);
        int dc = Math.abs(tc - fc);

        return dr <= 1 && dc <= 1
                && !sameColor(board, tr, tc);
    }

    @Override
    public boolean attacks(Piece[][] board, int fr, int fc, int tr, int tc) {
        return canMove(board, fr, fc, tr, tc);
    }

    @Override
    public String getSymbol() {
        return white ? "♔" : "♚";
    }
}