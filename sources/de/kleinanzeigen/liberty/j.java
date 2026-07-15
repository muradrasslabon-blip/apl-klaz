package de.kleinanzeigen.liberty;

import com.amazon.aps.shared.metrics.model.ApsMetricsDataMap;
import com.behaviosec.android.IBehavioSecFieldCallback;
import com.google.android.gms.ads.RequestConfiguration;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final class j {
    private static final /* synthetic */ kotlin.enums.a $ENTRIES;
    private static final /* synthetic */ j[] $VALUES;
    public static final j A;
    public static final j B;
    public static final j C;
    public static final j D;
    public static final j E;
    public static final j F;
    public static final j G;
    public static final j GET_FROM_BACKEND;
    public static final j H;
    public static final j I;
    public static final j J;
    public static final j K;
    public static final j L;
    public static final j USE_HARDCODED_FILE;
    public static final j ZA_PLAYGROUND;
    public static final j ZB_PLAYGROUND;
    public static final j ZC_PLAYGROUND;
    public static final j ZD_PLAYGROUND;
    public static final j ZE_PLAYGROUND;
    public static final j ZF_PLAYGROUND;
    public static final j ZG_PLAYGROUND;
    public static final j ZH_PLAYGROUND;
    public static final j ZI_PLAYGROUND;
    public static final j ZJ_PLAYGROUND;
    public static final j ZK_PLAYGROUND;
    public static final j Z_PLAYGROUND;
    private final String displayName;
    private final String groupValue;

    static {
        j jVar = new j("GET_FROM_BACKEND", 0, "Get group name from backend", "");
        GET_FROM_BACKEND = jVar;
        j jVar2 = new j("USE_HARDCODED_FILE", 1, "Use hardcoded config file", "x");
        USE_HARDCODED_FILE = jVar2;
        j jVar3 = new j("A", 2, "a", "a");
        A = jVar3;
        j jVar4 = new j("B", 3, "b", "b");
        B = jVar4;
        j jVar5 = new j("C", 4, ApsMetricsDataMap.APSMETRICS_FIELD_CUSTOM, ApsMetricsDataMap.APSMETRICS_FIELD_CUSTOM);
        C = jVar5;
        j jVar6 = new j("D", 5, "d", "d");
        D = jVar6;
        j jVar7 = new j("E", 6, "e", "e");
        E = jVar7;
        j jVar8 = new j("F", 7, IBehavioSecFieldCallback.NORMAL_COLLECTION, IBehavioSecFieldCallback.NORMAL_COLLECTION);
        F = jVar8;
        j jVar9 = new j(RequestConfiguration.MAX_AD_CONTENT_RATING_G, 8, "g", "g");
        G = jVar9;
        j jVar10 = new j("H", 9, ApsMetricsDataMap.APSMETRICS_FIELD_HOSTNAME, ApsMetricsDataMap.APSMETRICS_FIELD_HOSTNAME);
        H = jVar10;
        j jVar11 = new j("I", 10, "i", "i");
        I = jVar11;
        j jVar12 = new j("J", 11, "j", "j");
        J = jVar12;
        j jVar13 = new j("K", 12, "k", "k");
        K = jVar13;
        j jVar14 = new j("L", 13, "l", "l");
        L = jVar14;
        j jVar15 = new j("Z_PLAYGROUND", 14, "z - Playground", "z");
        Z_PLAYGROUND = jVar15;
        j jVar16 = new j("ZA_PLAYGROUND", 15, "za - Playground", "za");
        ZA_PLAYGROUND = jVar16;
        j jVar17 = new j("ZB_PLAYGROUND", 16, "zb - Playground", "zb");
        ZB_PLAYGROUND = jVar17;
        j jVar18 = new j("ZC_PLAYGROUND", 17, "zc - Playground", "zc");
        ZC_PLAYGROUND = jVar18;
        j jVar19 = new j("ZD_PLAYGROUND", 18, "zd - Playground", "zd");
        ZD_PLAYGROUND = jVar19;
        j jVar20 = new j("ZE_PLAYGROUND", 19, "ze - Playground", "ze");
        ZE_PLAYGROUND = jVar20;
        j jVar21 = new j("ZF_PLAYGROUND", 20, "zf - Playground", "zf");
        ZF_PLAYGROUND = jVar21;
        j jVar22 = new j("ZG_PLAYGROUND", 21, "zg - Playground", "zg");
        ZG_PLAYGROUND = jVar22;
        j jVar23 = new j("ZH_PLAYGROUND", 22, "zh - Playground", "zh");
        ZH_PLAYGROUND = jVar23;
        j jVar24 = new j("ZI_PLAYGROUND", 23, "zi - Playground", "zi");
        ZI_PLAYGROUND = jVar24;
        j jVar25 = new j("ZJ_PLAYGROUND", 24, "zj - Playground", "zj");
        ZJ_PLAYGROUND = jVar25;
        j jVar26 = new j("ZK_PLAYGROUND", 25, "zk - Playground", "zk");
        ZK_PLAYGROUND = jVar26;
        j[] jVarArr = {jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7, jVar8, jVar9, jVar10, jVar11, jVar12, jVar13, jVar14, jVar15, jVar16, jVar17, jVar18, jVar19, jVar20, jVar21, jVar22, jVar23, jVar24, jVar25, jVar26};
        $VALUES = jVarArr;
        $ENTRIES = new kotlin.enums.b(jVarArr);
    }

    public j(String str, int i, String str2, String str3) {
        this.displayName = str2;
        this.groupValue = str3;
    }

    public static kotlin.enums.a b() {
        return $ENTRIES;
    }

    public static j valueOf(String str) {
        return (j) Enum.valueOf(j.class, str);
    }

    public static j[] values() {
        return (j[]) $VALUES.clone();
    }

    public final String a() {
        return this.displayName;
    }

    public final String c() {
        return this.groupValue;
    }
}
