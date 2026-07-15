package com.airbnb.lottie;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class a {
    private static final /* synthetic */ a[] $VALUES;
    public static final a AUTOMATIC;
    public static final a DISABLED;
    public static final a ENABLED;

    static {
        a aVar = new a("AUTOMATIC", 0);
        AUTOMATIC = aVar;
        a aVar2 = new a("ENABLED", 1);
        ENABLED = aVar2;
        a aVar3 = new a("DISABLED", 2);
        DISABLED = aVar3;
        $VALUES = new a[]{aVar, aVar2, aVar3};
    }

    public static a valueOf(String str) {
        return (a) Enum.valueOf(a.class, str);
    }

    public static a[] values() {
        return (a[]) $VALUES.clone();
    }
}
