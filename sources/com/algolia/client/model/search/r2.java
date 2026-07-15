package com.algolia.client.model.search;

import com.google.android.gms.fido.fido2.api.common.DevicePublicKeyStringDef;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
@kotlinx.serialization.g
public final class r2 {
    private static final /* synthetic */ kotlin.enums.a $ENTRIES;
    private static final /* synthetic */ r2[] $VALUES;
    private static final kotlin.h $cachedSerializer$delegate;
    public static final q2 Companion;
    public static final r2 Full;
    public static final r2 None;
    public static final r2 Partial;
    private final String value;

    static {
        r2 r2Var = new r2("None", 0, DevicePublicKeyStringDef.NONE);
        None = r2Var;
        r2 r2Var2 = new r2("Partial", 1, "partial");
        Partial = r2Var2;
        r2 r2Var3 = new r2("Full", 2, "full");
        Full = r2Var3;
        r2[] r2VarArr = {r2Var, r2Var2, r2Var3};
        $VALUES = r2VarArr;
        $ENTRIES = new kotlin.enums.b(r2VarArr);
        Companion = new q2();
        $cachedSerializer$delegate = kotlin.j.e(kotlin.k.PUBLICATION, new atd.g.g(25));
    }

    public r2(String str, int i, String str2) {
        this.value = str2;
    }

    public static r2 valueOf(String str) {
        return (r2) Enum.valueOf(r2.class, str);
    }

    public static r2[] values() {
        return (r2[]) $VALUES.clone();
    }

    @Override // java.lang.Enum
    public final String toString() {
        return this.value;
    }
}
