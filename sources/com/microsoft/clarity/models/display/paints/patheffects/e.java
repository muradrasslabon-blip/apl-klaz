package com.microsoft.clarity.models.display.paints.patheffects;

import com.microsoft.clarity.protomodels.mutationpayload.z2;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final class e {
    private static final /* synthetic */ e[] $VALUES;
    public static final e CornerPathEffect;
    public static final e DashPathEffect;
    public static final e Path1DPathEffect;

    static {
        e eVar = new e("DashPathEffect", 0);
        DashPathEffect = eVar;
        e eVar2 = new e("CornerPathEffect", 1);
        CornerPathEffect = eVar2;
        e eVar3 = new e("Path1DPathEffect", 2);
        Path1DPathEffect = eVar3;
        $VALUES = new e[]{eVar, eVar2, eVar3};
    }

    public static e valueOf(String str) {
        return (e) Enum.valueOf(e.class, str);
    }

    public static e[] values() {
        return (e[]) $VALUES.clone();
    }

    public final z2 a() {
        int iOrdinal = ordinal();
        if (iOrdinal == 0) {
            return z2.DashPathEffect;
        }
        if (iOrdinal == 1) {
            return z2.CornerPathEffect;
        }
        if (iOrdinal != 2) {
            return null;
        }
        return z2.Path1DPathEffect;
    }
}
