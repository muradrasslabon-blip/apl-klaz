package com.chuckerteam.chucker.api;

import kotlin.enums.b;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class a {
    private static final /* synthetic */ kotlin.enums.a $ENTRIES;
    private static final /* synthetic */ a[] $VALUES;
    public static final a FOREVER;
    public static final a ONE_DAY;
    public static final a ONE_HOUR;
    public static final a ONE_WEEK;

    static {
        a aVar = new a("ONE_HOUR", 0);
        ONE_HOUR = aVar;
        a aVar2 = new a("ONE_DAY", 1);
        ONE_DAY = aVar2;
        a aVar3 = new a("ONE_WEEK", 2);
        ONE_WEEK = aVar3;
        a aVar4 = new a("FOREVER", 3);
        FOREVER = aVar4;
        a[] aVarArr = {aVar, aVar2, aVar3, aVar4};
        $VALUES = aVarArr;
        $ENTRIES = new b(aVarArr);
    }

    public static a valueOf(String str) {
        return (a) Enum.valueOf(a.class, str);
    }

    public static a[] values() {
        return (a[]) $VALUES.clone();
    }
}
