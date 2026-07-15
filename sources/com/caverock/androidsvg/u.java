package com.caverock.androidsvg;

import com.google.android.gms.fido.fido2.api.common.DevicePublicKeyStringDef;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes3.dex */
public final class u {
    private static final /* synthetic */ u[] $VALUES;
    public static final u none;
    public static final u xMaxYMax;
    public static final u xMaxYMid;
    public static final u xMaxYMin;
    public static final u xMidYMax;
    public static final u xMidYMid;
    public static final u xMidYMin;
    public static final u xMinYMax;
    public static final u xMinYMid;
    public static final u xMinYMin;

    static {
        u uVar = new u(DevicePublicKeyStringDef.NONE, 0);
        none = uVar;
        u uVar2 = new u("xMinYMin", 1);
        xMinYMin = uVar2;
        u uVar3 = new u("xMidYMin", 2);
        xMidYMin = uVar3;
        u uVar4 = new u("xMaxYMin", 3);
        xMaxYMin = uVar4;
        u uVar5 = new u("xMinYMid", 4);
        xMinYMid = uVar5;
        u uVar6 = new u("xMidYMid", 5);
        xMidYMid = uVar6;
        u uVar7 = new u("xMaxYMid", 6);
        xMaxYMid = uVar7;
        u uVar8 = new u("xMinYMax", 7);
        xMinYMax = uVar8;
        u uVar9 = new u("xMidYMax", 8);
        xMidYMax = uVar9;
        u uVar10 = new u("xMaxYMax", 9);
        xMaxYMax = uVar10;
        $VALUES = new u[]{uVar, uVar2, uVar3, uVar4, uVar5, uVar6, uVar7, uVar8, uVar9, uVar10};
    }

    public static u valueOf(String str) {
        return (u) Enum.valueOf(u.class, str);
    }

    public static u[] values() {
        return (u[]) $VALUES.clone();
    }
}
