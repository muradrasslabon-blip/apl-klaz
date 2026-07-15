package com.google.maps.android.compose;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final class b {
    private static final /* synthetic */ kotlin.enums.a $ENTRIES;
    private static final /* synthetic */ b[] $VALUES;
    public static final b API_ANIMATION;
    public static final a Companion;
    public static final b DEVELOPER_ANIMATION;
    public static final b GESTURE;
    public static final b NO_MOVEMENT_YET;
    public static final b UNKNOWN;
    private final int value;

    static {
        b bVar = new b("UNKNOWN", 0, -2);
        UNKNOWN = bVar;
        b bVar2 = new b("NO_MOVEMENT_YET", 1, -1);
        NO_MOVEMENT_YET = bVar2;
        b bVar3 = new b("GESTURE", 2, 1);
        GESTURE = bVar3;
        b bVar4 = new b("API_ANIMATION", 3, 2);
        API_ANIMATION = bVar4;
        b bVar5 = new b("DEVELOPER_ANIMATION", 4, 3);
        DEVELOPER_ANIMATION = bVar5;
        b[] bVarArr = {bVar, bVar2, bVar3, bVar4, bVar5};
        $VALUES = bVarArr;
        $ENTRIES = new kotlin.enums.b(bVarArr);
        Companion = new a();
    }

    public b(String str, int i, int i2) {
        this.value = i2;
    }

    public static b valueOf(String str) {
        return (b) Enum.valueOf(b.class, str);
    }

    public static b[] values() {
        return (b[]) $VALUES.clone();
    }

    public final int a() {
        return this.value;
    }
}
