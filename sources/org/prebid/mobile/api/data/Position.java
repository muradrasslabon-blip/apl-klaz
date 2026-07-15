package org.prebid.mobile.api.data;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
public final class Position {
    private static final /* synthetic */ Position[] $VALUES;
    public static final Position BOTTOM;
    public static final Position BOTTOM_LEFT;
    public static final Position BOTTOM_RIGHT;
    public static final Position LEFT;
    public static final Position RIGHT;
    public static final Position TOP;
    public static final Position TOP_LEFT;
    public static final Position TOP_RIGHT;

    static {
        Position position = new Position("TOP_LEFT", 0);
        TOP_LEFT = position;
        Position position2 = new Position("TOP", 1);
        TOP = position2;
        Position position3 = new Position("TOP_RIGHT", 2);
        TOP_RIGHT = position3;
        Position position4 = new Position("RIGHT", 3);
        RIGHT = position4;
        Position position5 = new Position("BOTTOM_RIGHT", 4);
        BOTTOM_RIGHT = position5;
        Position position6 = new Position("BOTTOM", 5);
        BOTTOM = position6;
        Position position7 = new Position("BOTTOM_LEFT", 6);
        BOTTOM_LEFT = position7;
        Position position8 = new Position("LEFT", 7);
        LEFT = position8;
        $VALUES = new Position[]{position, position2, position3, position4, position5, position6, position7, position8};
    }

    public static Position a(String str) {
        String lowerCase = str.toLowerCase();
        lowerCase.getClass();
        switch (lowerCase) {
            case "bottomleft":
                return BOTTOM_LEFT;
            case "bottom":
                return BOTTOM;
            case "topleft":
                return TOP_LEFT;
            case "topright":
                return TOP_RIGHT;
            case "bottomright":
                return BOTTOM_RIGHT;
            case "top":
                return TOP;
            case "left":
                return LEFT;
            case "right":
                return RIGHT;
            default:
                return null;
        }
    }

    public static Position valueOf(String str) {
        return (Position) Enum.valueOf(Position.class, str);
    }

    public static Position[] values() {
        return (Position[]) $VALUES.clone();
    }
}
