package de.kleinanzeigen.liberty.unified_auction.amazon;

import kotlinx.serialization.g;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
@g(with = de.kleinanzeigen.liberty.unified_auction.serializers.a.class)
public final class f {
    private static final /* synthetic */ kotlin.enums.a $ENTRIES;
    private static final /* synthetic */ f[] $VALUES;
    public static final f BANNER;
    public static final e Companion;
    public static final f VIDEO;

    static {
        f fVar = new f("BANNER", 0);
        BANNER = fVar;
        f fVar2 = new f("VIDEO", 1);
        VIDEO = fVar2;
        f[] fVarArr = {fVar, fVar2};
        $VALUES = fVarArr;
        $ENTRIES = new kotlin.enums.b(fVarArr);
        Companion = new e();
    }

    public static f valueOf(String str) {
        return (f) Enum.valueOf(f.class, str);
    }

    public static f[] values() {
        return (f[]) $VALUES.clone();
    }
}
