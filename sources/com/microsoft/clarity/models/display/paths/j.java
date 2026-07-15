package com.microsoft.clarity.models.display.paths;

import com.microsoft.clarity.protomodels.mutationpayload.c3;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final class j {
    private static final /* synthetic */ j[] $VALUES;
    public static final j AddRRectPathVerb;
    public static final j ClosePathVerb;
    public static final j ConicPathVerb;
    public static final j CubicPathVerb;
    public static final j DonePathVerb;
    public static final j LinePathVerb;
    public static final j MovePathVerb;
    public static final j QuadPathVerb;

    static {
        j jVar = new j("AddRRectPathVerb", 0);
        AddRRectPathVerb = jVar;
        j jVar2 = new j("ClosePathVerb", 1);
        ClosePathVerb = jVar2;
        j jVar3 = new j("ConicPathVerb", 2);
        ConicPathVerb = jVar3;
        j jVar4 = new j("CubicPathVerb", 3);
        CubicPathVerb = jVar4;
        j jVar5 = new j("DonePathVerb", 4);
        DonePathVerb = jVar5;
        j jVar6 = new j("LinePathVerb", 5);
        LinePathVerb = jVar6;
        j jVar7 = new j("MovePathVerb", 6);
        MovePathVerb = jVar7;
        j jVar8 = new j("QuadPathVerb", 7);
        QuadPathVerb = jVar8;
        $VALUES = new j[]{jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7, jVar8};
    }

    public static j valueOf(String str) {
        return (j) Enum.valueOf(j.class, str);
    }

    public static j[] values() {
        return (j[]) $VALUES.clone();
    }

    public final c3 a() {
        switch (ordinal()) {
            case 0:
                return c3.AddRRectPathVerb;
            case 1:
                return c3.ClosePathVerb;
            case 2:
                return c3.ConicPathVerb;
            case 3:
                return c3.CubicPathVerb;
            case 4:
                return c3.DonePathVerb;
            case 5:
                return c3.LinePathVerb;
            case 6:
                return c3.MovePathVerb;
            case 7:
                return c3.QuadPathVerb;
            default:
                return null;
        }
    }
}
