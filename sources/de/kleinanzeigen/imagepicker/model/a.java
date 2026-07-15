package de.kleinanzeigen.imagepicker.model;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final class a {
    private static final /* synthetic */ kotlin.enums.a $ENTRIES;
    private static final /* synthetic */ a[] $VALUES;
    public static final a AUTO;
    public static final a OFF;
    public static final a ON;
    private final int mode;

    static {
        a aVar = new a("AUTO", 0, 0);
        AUTO = aVar;
        a aVar2 = new a("ON", 1, 1);
        ON = aVar2;
        a aVar3 = new a("OFF", 2, 2);
        OFF = aVar3;
        a[] aVarArr = {aVar, aVar2, aVar3};
        $VALUES = aVarArr;
        $ENTRIES = new kotlin.enums.b(aVarArr);
    }

    public a(String str, int i, int i2) {
        this.mode = i2;
    }

    public static a valueOf(String str) {
        return (a) Enum.valueOf(a.class, str);
    }

    public static a[] values() {
        return (a[]) $VALUES.clone();
    }

    public final int a() {
        return this.mode;
    }
}
