package koma;

public class Bishop extends SlidingPiece {

    public Bishop(boolean white) {
        super(white);
    }

    @Override
    public boolean canMove(Piece[][] board, int fr, int fc, int tr, int tc) {

        if (!inside(tr, tc))
            return false;

        int dr = tr - fr;
        int dc = tc - fc;

        if (Math.abs(dr) != Math.abs(dc))
            return false;

        int rStep = Integer.signum(dr);
        int cStep = Integer.signum(dc);

        return pathClear(board, fr, fc, tr, tc, rStep, cStep)
                && !sameColor(board, tr, tc);
    }

    @Override
    public boolean attacks(Piece[][] board, int fr, int fc, int tr, int tc) {
        return canMove(board, fr, fc, tr, tc);
    }

    @Override
    public String getSymbol() {
        return white ? "♗" : "♝";
    }
}