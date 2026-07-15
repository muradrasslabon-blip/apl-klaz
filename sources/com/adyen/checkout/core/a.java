package com.adyen.checkout.core;

import ebk.data.entities.models.search.SavedSearch;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class a {
    private static final /* synthetic */ kotlin.enums.a $ENTRIES;
    private static final /* synthetic */ a[] $VALUES;
    public static final a ASSERT;
    public static final a DEBUG;
    public static final a ERROR;
    public static final a INFO;
    public static final a NONE;
    public static final a VERBOSE;
    public static final a WARN;
    private final int priority;

    static {
        a aVar = new a("VERBOSE", 0, 2);
        VERBOSE = aVar;
        a aVar2 = new a("DEBUG", 1, 3);
        DEBUG = aVar2;
        a aVar3 = new a("INFO", 2, 4);
        INFO = aVar3;
        a aVar4 = new a("WARN", 3, 5);
        WARN = aVar4;
        a aVar5 = new a("ERROR", 4, 6);
        ERROR = aVar5;
        a aVar6 = new a("ASSERT", 5, 7);
        ASSERT = aVar6;
        a aVar7 = new a(SavedSearch.PUSH_TARGET_NONE, 6, 100);
        NONE = aVar7;
        a[] aVarArr = {aVar, aVar2, aVar3, aVar4, aVar5, aVar6, aVar7};
        $VALUES = aVarArr;
        $ENTRIES = new kotlin.enums.b(aVarArr);
    }

    public a(String str, int i, int i2) {
        this.priority = i2;
    }

    public static a valueOf(String str) {
        return (a) Enum.valueOf(a.class, str);
    }

    public static a[] values() {
        return (a[]) $VALUES.clone();
    }

    public final int a() {
        return this.priority;
    }
}
