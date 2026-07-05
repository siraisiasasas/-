
/**
 * 1手の情報を保持するクラス
 */
public class Move {

    /** 移動元 */
    private int fromRow;
    private int fromCol;

    /** 移動先 */
    private int toRow;
    private int toCol;

    /** キャプチャしたか */
    private boolean capture;

    /** キャスリングか */
    private boolean castle;

    /** アンパッサンか */
    private boolean enPassant;

    /** プロモーションか */
    private boolean promotion;

    /**
     * コンストラクタ
     */
    public Move(int fromRow,
                int fromCol,
                int toRow,
                int toCol) {

        this.fromRow = fromRow;
        this.fromCol = fromCol;

        this.toRow = toRow;
        this.toCol = toCol;

        capture = false;
        castle = false;
        enPassant = false;
        promotion = false;

    }

    public int getFromRow() {
        return fromRow;
    }

    public int getFromCol() {
        return fromCol;
    }

    public int getToRow() {
        return toRow;
    }

    public int getToCol() {
        return toCol;
    }

    public boolean isCapture() {
        return capture;
    }

    public void setCapture(boolean capture) {
        this.capture = capture;
    }

    public boolean isCastle() {
        return castle;
    }

    public void setCastle(boolean castle) {
        this.castle = castle;
    }

    public boolean isEnPassant() {
        return enPassant;
    }

    public void setEnPassant(boolean enPassant) {
        this.enPassant = enPassant;
    }

    public boolean isPromotion() {
        return promotion;
    }

    public void setPromotion(boolean promotion) {
        this.promotion = promotion;
    }

}