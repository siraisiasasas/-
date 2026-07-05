package koma;

public abstract class SlidingPiece extends Piece {

    public SlidingPiece(boolean white) {
        super(white);
    }

    protected boolean pathClear(
            Piece[][] board,
            int fr, int fc,
            int tr, int tc,
            int dr, int dc) {

        int r = fr + dr;
        int c = fc + dc;

        while (r != tr || c != tc) {

            if (!inside(r, c)) return false;

            if (board[r][c] != null) return false;

            r += dr;
            c += dc;
        }

        return true;
    }
}