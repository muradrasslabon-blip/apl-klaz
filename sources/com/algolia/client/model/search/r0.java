package com.algolia.client.model.search;

import com.google.android.gms.fido.fido2.api.common.DevicePublicKeyStringDef;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
@kotlinx.serialization.g
public final class r0 {
    private static final /* synthetic */ kotlin.enums.a $ENTRIES;
    private static final /* synthetic */ r0[] $VALUES;
    private static final kotlin.h $cachedSerializer$delegate;
    public static final r0 Attribute;
    public static final q0 Companion;
    public static final r0 None;
    public static final r0 Word;
    private final String value;

    static {
        r0 r0Var = new r0("Attribute", 0, "attribute");
        Attribute = r0Var;
        r0 r0Var2 = new r0("None", 1, DevicePublicKeyStringDef.NONE);
        None = r0Var2;
        r0 r0Var3 = new r0("Word", 2, "word");
        Word = r0Var3;
        r0[] r0VarArr = {r0Var, r0Var2, r0Var3};
        $VALUES = r0VarArr;
        $ENTRIES = new kotlin.enums.b(r0VarArr);
        Companion = new q0();
        $cachedSerializer$delegate = kotlin.j.e(kotlin.k.PUBLICATION, new atd.g.g(15));
    }

    public r0(String str, int i, String str2) {
        this.value = str2;
    }

    public static r0 valueOf(String str) {
        return (r0) Enum.valueOf(r0.class, str);
    }

    public static r0[] values() {
        return (r0[]) $VALUES.clone();
    }

    @Override // java.lang.Enum
    public final String toString() {
        return this.value;
    }
}
