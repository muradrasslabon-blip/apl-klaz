package androidx.compose.foundation.text;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class c2 {
    private static final /* synthetic */ kotlin.enums.a $ENTRIES;
    private static final /* synthetic */ c2[] $VALUES;
    public static final c2 CENTER;
    public static final c2 CHARACTER_PALETTE;
    public static final c2 COPY;
    public static final c2 CUT;
    public static final c2 DELETE_FROM_LINE_START;
    public static final c2 DELETE_NEXT_CHAR;
    public static final c2 DELETE_NEXT_WORD;
    public static final c2 DELETE_PREV_CHAR;
    public static final c2 DELETE_PREV_WORD;
    public static final c2 DELETE_TO_LINE_END;
    public static final c2 DESELECT;
    public static final c2 DOWN;
    public static final c2 END;
    public static final c2 HOME;
    public static final c2 LEFT_CHAR;
    public static final c2 LEFT_WORD;
    public static final c2 LINE_END;
    public static final c2 LINE_LEFT;
    public static final c2 LINE_RIGHT;
    public static final c2 LINE_START;
    public static final c2 NEW_LINE;
    public static final c2 NEXT_PARAGRAPH;
    public static final c2 PAGE_DOWN;
    public static final c2 PAGE_UP;
    public static final c2 PASTE;
    public static final c2 PREV_PARAGRAPH;
    public static final c2 REDO;
    public static final c2 RIGHT_CHAR;
    public static final c2 RIGHT_WORD;
    public static final c2 SELECT_ALL;
    public static final c2 SELECT_DOWN;
    public static final c2 SELECT_END;
    public static final c2 SELECT_HOME;
    public static final c2 SELECT_LEFT_CHAR;
    public static final c2 SELECT_LEFT_WORD;
    public static final c2 SELECT_LINE_END;
    public static final c2 SELECT_LINE_LEFT;
    public static final c2 SELECT_LINE_RIGHT;
    public static final c2 SELECT_LINE_START;
    public static final c2 SELECT_NEXT_PARAGRAPH;
    public static final c2 SELECT_PAGE_DOWN;
    public static final c2 SELECT_PAGE_UP;
    public static final c2 SELECT_PREV_PARAGRAPH;
    public static final c2 SELECT_RIGHT_CHAR;
    public static final c2 SELECT_RIGHT_WORD;
    public static final c2 SELECT_UP;
    public static final c2 TAB;
    public static final c2 UNDO;
    public static final c2 UP;
    private final boolean editsText;

    static {
        c2 c2Var = new c2("LEFT_CHAR", 0, false);
        LEFT_CHAR = c2Var;
        c2 c2Var2 = new c2("RIGHT_CHAR", 1, false);
        RIGHT_CHAR = c2Var2;
        c2 c2Var3 = new c2("RIGHT_WORD", 2, false);
        RIGHT_WORD = c2Var3;
        c2 c2Var4 = new c2("LEFT_WORD", 3, false);
        LEFT_WORD = c2Var4;
        c2 c2Var5 = new c2("NEXT_PARAGRAPH", 4, false);
        NEXT_PARAGRAPH = c2Var5;
        c2 c2Var6 = new c2("PREV_PARAGRAPH", 5, false);
        PREV_PARAGRAPH = c2Var6;
        c2 c2Var7 = new c2("LINE_START", 6, false);
        LINE_START = c2Var7;
        c2 c2Var8 = new c2("LINE_END", 7, false);
        LINE_END = c2Var8;
        c2 c2Var9 = new c2("LINE_LEFT", 8, false);
        LINE_LEFT = c2Var9;
        c2 c2Var10 = new c2("LINE_RIGHT", 9, false);
        LINE_RIGHT = c2Var10;
        c2 c2Var11 = new c2("UP", 10, false);
        UP = c2Var11;
        c2 c2Var12 = new c2("DOWN", 11, false);
        DOWN = c2Var12;
        c2 c2Var13 = new c2("CENTER", 12, false);
        CENTER = c2Var13;
        c2 c2Var14 = new c2("PAGE_UP", 13, false);
        PAGE_UP = c2Var14;
        c2 c2Var15 = new c2("PAGE_DOWN", 14, false);
        PAGE_DOWN = c2Var15;
        c2 c2Var16 = new c2("HOME", 15, false);
        HOME = c2Var16;
        c2 c2Var17 = new c2("END", 16, false);
        END = c2Var17;
        c2 c2Var18 = new c2("COPY", 17, false);
        COPY = c2Var18;
        c2 c2Var19 = new c2("PASTE", 18, true);
        PASTE = c2Var19;
        c2 c2Var20 = new c2("CUT", 19, true);
        CUT = c2Var20;
        c2 c2Var21 = new c2("DELETE_PREV_CHAR", 20, true);
        DELETE_PREV_CHAR = c2Var21;
        c2 c2Var22 = new c2("DELETE_NEXT_CHAR", 21, true);
        DELETE_NEXT_CHAR = c2Var22;
        c2 c2Var23 = new c2("DELETE_PREV_WORD", 22, true);
        DELETE_PREV_WORD = c2Var23;
        c2 c2Var24 = new c2("DELETE_NEXT_WORD", 23, true);
        DELETE_NEXT_WORD = c2Var24;
        c2 c2Var25 = new c2("DELETE_FROM_LINE_START", 24, true);
        DELETE_FROM_LINE_START = c2Var25;
        c2 c2Var26 = new c2("DELETE_TO_LINE_END", 25, true);
        DELETE_TO_LINE_END = c2Var26;
        c2 c2Var27 = new c2("SELECT_ALL", 26, false);
        SELECT_ALL = c2Var27;
        c2 c2Var28 = new c2("SELECT_LEFT_CHAR", 27, false);
        SELECT_LEFT_CHAR = c2Var28;
        c2 c2Var29 = new c2("SELECT_RIGHT_CHAR", 28, false);
        SELECT_RIGHT_CHAR = c2Var29;
        c2 c2Var30 = new c2("SELECT_UP", 29, false);
        SELECT_UP = c2Var30;
        c2 c2Var31 = new c2("SELECT_DOWN", 30, false);
        SELECT_DOWN = c2Var31;
        c2 c2Var32 = new c2("SELECT_PAGE_UP", 31, false);
        SELECT_PAGE_UP = c2Var32;
        c2 c2Var33 = new c2("SELECT_PAGE_DOWN", 32, false);
        SELECT_PAGE_DOWN = c2Var33;
        c2 c2Var34 = new c2("SELECT_HOME", 33, false);
        SELECT_HOME = c2Var34;
        c2 c2Var35 = new c2("SELECT_END", 34, false);
        SELECT_END = c2Var35;
        c2 c2Var36 = new c2("SELECT_LEFT_WORD", 35, false);
        SELECT_LEFT_WORD = c2Var36;
        c2 c2Var37 = new c2("SELECT_RIGHT_WORD", 36, false);
        SELECT_RIGHT_WORD = c2Var37;
        c2 c2Var38 = new c2("SELECT_NEXT_PARAGRAPH", 37, false);
        SELECT_NEXT_PARAGRAPH = c2Var38;
        c2 c2Var39 = new c2("SELECT_PREV_PARAGRAPH", 38, false);
        SELECT_PREV_PARAGRAPH = c2Var39;
        c2 c2Var40 = new c2("SELECT_LINE_START", 39, false);
        SELECT_LINE_START = c2Var40;
        c2 c2Var41 = new c2("SELECT_LINE_END", 40, false);
        SELECT_LINE_END = c2Var41;
        c2 c2Var42 = new c2("SELECT_LINE_LEFT", 41, false);
        SELECT_LINE_LEFT = c2Var42;
        c2 c2Var43 = new c2("SELECT_LINE_RIGHT", 42, false);
        SELECT_LINE_RIGHT = c2Var43;
        c2 c2Var44 = new c2("DESELECT", 43, false);
        DESELECT = c2Var44;
        c2 c2Var45 = new c2("NEW_LINE", 44, true);
        NEW_LINE = c2Var45;
        c2 c2Var46 = new c2("TAB", 45, true);
        TAB = c2Var46;
        c2 c2Var47 = new c2("UNDO", 46, true);
        UNDO = c2Var47;
        c2 c2Var48 = new c2("REDO", 47, true);
        REDO = c2Var48;
        c2 c2Var49 = new c2("CHARACTER_PALETTE", 48, true);
        CHARACTER_PALETTE = c2Var49;
        c2[] c2VarArr = {c2Var, c2Var2, c2Var3, c2Var4, c2Var5, c2Var6, c2Var7, c2Var8, c2Var9, c2Var10, c2Var11, c2Var12, c2Var13, c2Var14, c2Var15, c2Var16, c2Var17, c2Var18, c2Var19, c2Var20, c2Var21, c2Var22, c2Var23, c2Var24, c2Var25, c2Var26, c2Var27, c2Var28, c2Var29, c2Var30, c2Var31, c2Var32, c2Var33, c2Var34, c2Var35, c2Var36, c2Var37, c2Var38, c2Var39, c2Var40, c2Var41, c2Var42, c2Var43, c2Var44, c2Var45, c2Var46, c2Var47, c2Var48, c2Var49};
        $VALUES = c2VarArr;
        $ENTRIES = new kotlin.enums.b(c2VarArr);
    }

    public c2(String str, int i, boolean z) {
        this.editsText = z;
    }

    public static c2 valueOf(String str) {
        return (c2) Enum.valueOf(c2.class, str);
    }

    public static c2[] values() {
        return (c2[]) $VALUES.clone();
    }

    public final boolean a() {
        return this.editsText;
    }
}
