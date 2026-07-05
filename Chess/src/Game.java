import koma.*;

public class Game {

    private Piece[][] board = new Piece[8][8];

    private boolean whiteTurn = true;

    private Pawn enPassantPawn = null;

    private int halfMoveClock = 0;

    private int fullMoveNumber = 1;

    // =========================
    // 勝敗管理
    // =========================
    private boolean gameOver = false;
    private String resultMessage = null;

    public Game() {
        initialize();
    }

    public Piece[][] getBoard() {
        return board;
    }

    public boolean isWhiteTurn() {
        return whiteTurn;
    }

    public boolean isGameOver() {
        return gameOver;
    }

    public String getResultMessage() {
        return resultMessage;
    }

    public Pawn getEnPassantPawn() {
        return enPassantPawn;
    }

    public int getHalfMoveClock() {
        return halfMoveClock;
    }

    public int getFullMoveNumber() {
        return fullMoveNumber;
    }

    // =========================
    // 初期配置
    // =========================
    private void initialize() {

        board[0][0] = new Rook(true);
        board[0][1] = new Knight(true);
        board[0][2] = new Bishop(true);
        board[0][3] = new Queen(true);
        board[0][4] = new King(true);
        board[0][5] = new Bishop(true);
        board[0][6] = new Knight(true);
        board[0][7] = new Rook(true);

        for (int c = 0; c < 8; c++)
            board[1][c] = new Pawn(true);

        board[7][0] = new Rook(false);
        board[7][1] = new Knight(false);
        board[7][2] = new Bishop(false);
        board[7][3] = new Queen(false);
        board[7][4] = new King(false);
        board[7][5] = new Bishop(false);
        board[7][6] = new Knight(false);
        board[7][7] = new Rook(false);

        for (int c = 0; c < 8; c++)
            board[6][c] = new Pawn(false);
    }

    // =========================
    // move（唯一の正規処理）
    // =========================
    public boolean move(int fr, int fc, int tr, int tc) {

        if (gameOver)
            return false;

        if (!inside(fr, fc) || !inside(tr, tc))
            return false;

        Piece piece = board[fr][fc];

        if (piece == null)
            return false;

        if (piece.isWhite() != whiteTurn)
            return false;

        Piece target = board[tr][tc];

        if (!piece.canMove(board, fr, fc, tr, tc))
            return false;

        if (target != null && target.isWhite() == piece.isWhite())
            return false;

        boolean isCapture = (target != null);

        // =========================
        // en passant初期化
        // =========================
        enPassantPawn = null;

        // =========================
        // Pawn処理
        // =========================
        if (piece instanceof Pawn pawn) {

            // ダブルステップ
            if (Math.abs(tr - fr) == 2) {
                enPassantPawn = pawn;
            }

            // en passant
            if (fc != tc && target == null) {
                board[fr][tc] = null;
                isCapture = true;
            }

            // 成る
            if (pawn.canPromote(tr)) {
                piece = new Queen(pawn.isWhite());
            }
        }

        // =========================
        // キャスリング
        // =========================
        if (piece instanceof King && Math.abs(tc - fc) == 2) {
            doCastling(fr, fc, tr, tc);
        }

        // =========================
        // 実移動
        // =========================
        board[tr][tc] = piece;
        board[fr][fc] = null;

        piece.setMoved();

        // =========================
        // 50手ルール
        // =========================
        if (piece instanceof Pawn || isCapture)
            halfMoveClock = 0;
        else
            halfMoveClock++;

        // =========================
        // 手番変更
        // =========================
        whiteTurn = !whiteTurn;

        if (whiteTurn)
            fullMoveNumber++;

        // =========================
        // 勝敗判定（キング消失）
        // =========================
        if (!existsKing(true)) {
            gameOver = true;
            resultMessage = "黒の勝ち（白キング消失）";
        }

        if (!existsKing(false)) {
            gameOver = true;
            resultMessage = "白の勝ち（黒キング消失）";
        }

        return true;
    }

    // =========================
    // キャスリング
    // =========================
    private void doCastling(int fr, int fc, int tr, int tc) {

        if (tc == 6) {
            Piece rook = board[fr][7];
            board[fr][5] = rook;
            board[fr][7] = null;
            if (rook != null) rook.setMoved();
        }

        else if (tc == 2) {
            Piece rook = board[fr][0];
            board[fr][3] = rook;
            board[fr][0] = null;
            if (rook != null) rook.setMoved();
        }
    }

    // =========================
    // キング存在チェック
    // =========================
    private boolean existsKing(boolean white) {

        for (int r = 0; r < 8; r++) {
            for (int c = 0; c < 8; c++) {

                Piece p = board[r][c];

                if (p instanceof King && p.isWhite() == white)
                    return true;
            }
        }
        return false;
    }

    // =========================
    // チェック
    // =========================
    public boolean isCheck(boolean white) {

        int[] k = findKing(white);
        if (k == null) return false;

        return isSquareAttacked(k[0], k[1], !white);
    }

    private int[] findKing(boolean white) {

        for (int r = 0; r < 8; r++)
            for (int c = 0; c < 8; c++)
                if (board[r][c] instanceof King p &&
                    p.isWhite() == white)
                    return new int[]{r, c};

        return null;
    }

    public boolean isSquareAttacked(int r, int c, boolean byWhite) {

        for (int i = 0; i < 8; i++) {
            for (int j = 0; j < 8; j++) {

                Piece p = board[i][j];

                if (p == null) continue;
                if (p.isWhite() != byWhite) continue;

                if (p.attacks(board, i, j, r, c))
                    return true;
            }
        }
        return false;
    }

    // =========================
    // util
    // =========================
    private boolean inside(int r, int c) {
        return r >= 0 && r < 8 && c >= 0 && c < 8;
    }
}