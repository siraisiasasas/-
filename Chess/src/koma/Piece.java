package koma;

public abstract class Piece {

    protected boolean white;
    protected boolean moved;

    public Piece(boolean white) {
        this.white = white;
        this.moved = false;
    }

    public boolean isWhite() {
        return white;
    }

    public boolean hasMoved() {
        return moved;
    }

    public void setMoved() {
        this.moved = true;
    }

    protected boolean inside(int r, int c) {
        return r >= 0 && r < 8 && c >= 0 && c < 8;
    }

    protected boolean sameColor(Piece[][] board, int r, int c) {
        return inside(r, c)
                && board[r][c] != null
                && board[r][c].white == white;
    }

    public abstract boolean canMove(Piece[][] board, int fr, int fc, int tr, int tc);

    public abstract boolean attacks(Piece[][] board, int fr, int fc, int tr, int tc);

    public abstract String getSymbol();
}