package koma;

public class Queen extends SlidingPiece {

    public Queen(boolean white) {
        super(white);
    }

    @Override
    public boolean canMove(Piece[][] board, int fr, int fc, int tr, int tc) {

        if (!inside(tr, tc))
            return false;

        int dr = tr - fr;
        int dc = tc - fc;

        int rStep = Integer.compare(tr, fr);
        int cStep = Integer.compare(tc, fc);

        // 縦・横・斜め全部OK
        boolean straight = fr == tr || fc == tc;
        boolean diagonal = Math.abs(dr) == Math.abs(dc);

        if (!straight && !diagonal)
            return false;

        return pathClear(board, fr, fc, tr, tc, rStep, cStep)
                && !sameColor(board, tr, tc);
    }

    @Override
    public boolean attacks(Piece[][] board, int fr, int fc, int tr, int tc) {
        return canMove(board, fr, fc, tr, tc);
    }

    @Override
    public String getSymbol() {
        return white ? "♕" : "♛";
    }
}