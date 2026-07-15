package com.microsoft.clarity.models.display.paints.shaders;

import com.microsoft.clarity.protomodels.mutationpayload.f4;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final class h {
    private static final /* synthetic */ h[] $VALUES;
    public static final h Color4Shader;
    public static final h ImageShader;
    public static final h LinearGradientShader;
    public static final h LocalMatrixShader;
    public static final h RadialGradientShader;
    public static final h SweepGradientShader;

    static {
        h hVar = new h("ImageShader", 0);
        ImageShader = hVar;
        h hVar2 = new h("LinearGradientShader", 1);
        LinearGradientShader = hVar2;
        h hVar3 = new h("RadialGradientShader", 2);
        RadialGradientShader = hVar3;
        h hVar4 = new h("SweepGradientShader", 3);
        SweepGradientShader = hVar4;
        h hVar5 = new h("LocalMatrixShader", 4);
        LocalMatrixShader = hVar5;
        h hVar6 = new h("Color4Shader", 5);
        Color4Shader = hVar6;
        $VALUES = new h[]{hVar, hVar2, hVar3, hVar4, hVar5, hVar6};
    }

    public static h valueOf(String str) {
        return (h) Enum.valueOf(h.class, str);
    }

    public static h[] values() {
        return (h[]) $VALUES.clone();
    }

    public final f4 a() {
        int iOrdinal = ordinal();
        if (iOrdinal == 0) {
            return f4.ImageShader;
        }
        if (iOrdinal == 1) {
            return f4.LinearGradientShader;
        }
        if (iOrdinal == 2) {
            return f4.RadialGradientShader;
        }
        if (iOrdinal == 3) {
            return f4.SweepGradientShader;
        }
        if (iOrdinal == 4) {
            return f4.LocalMatrixShader;
        }
        if (iOrdinal != 5) {
            return null;
        }
        return f4.Color4Shader;
    }
}
