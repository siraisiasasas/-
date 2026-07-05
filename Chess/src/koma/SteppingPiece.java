package koma;

public abstract class SteppingPiece extends Piece {

    public SteppingPiece(boolean white) {
        super(white);
    }

    protected boolean canStep(Piece[][] board, int tr, int tc) {
        return inside(tr, tc) && !sameColor(board, tr, tc);
    }
}