package raccourcis;

/** Placement des boutons autour de l'inventaire (176x166). */
final class Layout {
    static final int BG_W = 176, BG_H = 166, COLS = 3, W = 58, H = 16, GAP = 1;

    private Layout() {}

    static int x(int left, int i) { return left + (i % COLS) * (W + GAP); }

    /** Sous l'inventaire ; au-dessus s'il n'y a pas la place. */
    static int y(int screenH, int count, int i) {
        int rows = (count + COLS - 1) / COLS;
        int block = rows * H + (rows - 1) * GAP;
        int top = (screenH - BG_H) / 2;
        int start = top + BG_H + 3;
        if (start + block > screenH) start = Math.max(0, top - 3 - block);
        return start + (i / COLS) * (H + GAP);
    }

    /** Nettoie la recherche ; renvoie null si elle est vide. */
    static String searchCommand(String text) {
        String t = text.replace('\u00a7', ' ').strip().replaceAll("\\s+", " ");
        return t.isEmpty() ? null : "ps search " + t;
    }
}
