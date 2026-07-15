package com.uid2.data;

import androidx.transition.l0;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final class e {
    private static final /* synthetic */ kotlin.enums.a $ENTRIES;
    private static final /* synthetic */ e[] $VALUES;
    public static final c Companion;
    public static final e ESTABLISHED;
    public static final e EXPIRED;
    public static final e INVALID;
    public static final e NO_IDENTITY;
    public static final e OPT_OUT;
    public static final e REFRESHED;
    public static final e REFRESH_EXPIRED;
    private final int value;

    static {
        e eVar = new e("ESTABLISHED", 0, 0);
        ESTABLISHED = eVar;
        e eVar2 = new e("REFRESHED", 1, 1);
        REFRESHED = eVar2;
        e eVar3 = new e("EXPIRED", 2, 100);
        EXPIRED = eVar3;
        e eVar4 = new e("NO_IDENTITY", 3, -1);
        NO_IDENTITY = eVar4;
        e eVar5 = new e("INVALID", 4, -2);
        INVALID = eVar5;
        e eVar6 = new e("REFRESH_EXPIRED", 5, -3);
        REFRESH_EXPIRED = eVar6;
        e eVar7 = new e("OPT_OUT", 6, -4);
        OPT_OUT = eVar7;
        e[] eVarArr = {eVar, eVar2, eVar3, eVar4, eVar5, eVar6, eVar7};
        $VALUES = eVarArr;
        $ENTRIES = new kotlin.enums.b(eVarArr);
        Companion = new c();
    }

    public e(String str, int i, int i2) {
        this.value = i2;
    }

    public static kotlin.enums.a a() {
        return $ENTRIES;
    }

    public static e valueOf(String str) {
        return (e) Enum.valueOf(e.class, str);
    }

    public static e[] values() {
        return (e[]) $VALUES.clone();
    }

    public final int b() {
        return this.value;
    }

    @Override // java.lang.Enum
    public final String toString() {
        switch (d.a[ordinal()]) {
            case 1:
                return "Established";
            case 2:
                return "Refreshed";
            case 3:
                return "Expired";
            case 4:
                return "No Identity";
            case 5:
                return "Invalid";
            case 6:
                return "Refresh Expired";
            case 7:
                return "Opt Out";
            default:
                l0.r();
                return null;
        }
    }
}
