package com.algolia.client.model.search;

import com.google.android.gms.fido.fido2.api.common.DevicePublicKeyStringDef;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
@kotlinx.serialization.g
public final class k5 {
    private static final /* synthetic */ kotlin.enums.a $ENTRIES;
    private static final /* synthetic */ k5[] $VALUES;
    private static final kotlin.h $cachedSerializer$delegate;
    public static final k5 AllOptional;
    public static final j5 Companion;
    public static final k5 FirstWords;
    public static final k5 LastWords;
    public static final k5 None;
    private final String value;

    static {
        k5 k5Var = new k5("None", 0, DevicePublicKeyStringDef.NONE);
        None = k5Var;
        k5 k5Var2 = new k5("LastWords", 1, "lastWords");
        LastWords = k5Var2;
        k5 k5Var3 = new k5("FirstWords", 2, "firstWords");
        FirstWords = k5Var3;
        k5 k5Var4 = new k5("AllOptional", 3, "allOptional");
        AllOptional = k5Var4;
        k5[] k5VarArr = {k5Var, k5Var2, k5Var3, k5Var4};
        $VALUES = k5VarArr;
        $ENTRIES = new kotlin.enums.b(k5VarArr);
        Companion = new j5();
        $cachedSerializer$delegate = kotlin.j.e(kotlin.k.PUBLICATION, new y3(4));
    }

    public k5(String str, int i, String str2) {
        this.value = str2;
    }

    public static k5 valueOf(String str) {
        return (k5) Enum.valueOf(k5.class, str);
    }

    public static k5[] values() {
        return (k5[]) $VALUES.clone();
    }

    @Override // java.lang.Enum
    public final String toString() {
        return this.value;
    }
}
