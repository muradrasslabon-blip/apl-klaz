package com.microsoft.clarity.models.display.images;

import com.microsoft.clarity.protomodels.mutationpayload.q3;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final class e {
    private static final /* synthetic */ e[] $VALUES;
    public static final e AnisoSampling;
    public static final e CubicSampling;
    public static final e NonCubicSampling;

    static {
        e eVar = new e("CubicSampling", 0);
        CubicSampling = eVar;
        e eVar2 = new e("NonCubicSampling", 1);
        NonCubicSampling = eVar2;
        e eVar3 = new e("AnisoSampling", 2);
        AnisoSampling = eVar3;
        $VALUES = new e[]{eVar, eVar2, eVar3};
    }

    public static e valueOf(String str) {
        return (e) Enum.valueOf(e.class, str);
    }

    public static e[] values() {
        return (e[]) $VALUES.clone();
    }

    public final q3 a() {
        int iOrdinal = ordinal();
        if (iOrdinal == 0) {
            return q3.CubicSampling;
        }
        if (iOrdinal == 1) {
            return q3.NonCubicSampling;
        }
        if (iOrdinal != 2) {
            return null;
        }
        return q3.AnisoSampling;
    }
}
