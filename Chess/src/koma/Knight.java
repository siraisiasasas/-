package koma;

public class Knight extends SteppingPiece {

    public Knight(boolean white) {
        super(white);
    }

    @Override
    public boolean canMove(Piece[][] board, int fr, int fc, int tr, int tc) {

        if (!inside(tr, tc))
            return false;

        int dr = Math.abs(tr - fr);
        int dc = Math.abs(tc - fc);

        return (dr == 2 && dc == 1 || dr == 1 && dc == 2)
                && !sameColor(board, tr, tc);
    }

    @Override
    public boolean attacks(Piece[][] board, int fr, int fc, int tr, int tc) {
        return canMove(board, fr, fc, tr, tc);
    }

    @Override
    public String getSymbol() {
        return white ? "♘" : "♞";
    }
}