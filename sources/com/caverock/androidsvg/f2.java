package com.caverock.androidsvg;

import com.amazon.aps.shared.metrics.model.ApsMetricsDataMap;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes3.dex */
public final class f2 {
    private static final /* synthetic */ f2[] $VALUES;
    public static final f2 cm;
    public static final f2 em;
    public static final f2 ex;
    public static final f2 in;
    public static final f2 mm;
    public static final f2 pc;
    public static final f2 percent;
    public static final f2 pt;
    public static final f2 px;

    static {
        f2 f2Var = new f2("px", 0);
        px = f2Var;
        f2 f2Var2 = new f2("em", 1);
        em = f2Var2;
        f2 f2Var3 = new f2("ex", 2);
        ex = f2Var3;
        f2 f2Var4 = new f2("in", 3);
        in = f2Var4;
        f2 f2Var5 = new f2("cm", 4);
        cm = f2Var5;
        f2 f2Var6 = new f2("mm", 5);
        mm = f2Var6;
        f2 f2Var7 = new f2("pt", 6);
        pt = f2Var7;
        f2 f2Var8 = new f2(ApsMetricsDataMap.APSMETRICS_FIELD_PLATFORMCATEGORY, 7);
        pc = f2Var8;
        f2 f2Var9 = new f2("percent", 8);
        percent = f2Var9;
        $VALUES = new f2[]{f2Var, f2Var2, f2Var3, f2Var4, f2Var5, f2Var6, f2Var7, f2Var8, f2Var9};
    }

    public static f2 valueOf(String str) {
        return (f2) Enum.valueOf(f2.class, str);
    }

    public static f2[] values() {
        return (f2[]) $VALUES.clone();
    }
}
