package com.adyen.checkout.ui.core.internal.ui;

import com.google.android.gms.maps.model.FeatureType;
import ebk.data.entities.models.search.SavedSearch;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class c {
    private static final /* synthetic */ kotlin.enums.a $ENTRIES;
    private static final /* synthetic */ c[] $VALUES;
    public static final b Companion;
    public static final c FULL_ADDRESS;
    public static final c LOOKUP;
    public static final c NONE;
    public static final c POSTAL_CODE;

    static {
        c cVar = new c(SavedSearch.PUSH_TARGET_NONE, 0);
        NONE = cVar;
        c cVar2 = new c(FeatureType.POSTAL_CODE, 1);
        POSTAL_CODE = cVar2;
        c cVar3 = new c("FULL_ADDRESS", 2);
        FULL_ADDRESS = cVar3;
        c cVar4 = new c("LOOKUP", 3);
        LOOKUP = cVar4;
        c[] cVarArr = {cVar, cVar2, cVar3, cVar4};
        $VALUES = cVarArr;
        $ENTRIES = new kotlin.enums.b(cVarArr);
        Companion = new b();
    }

    public static c valueOf(String str) {
        return (c) Enum.valueOf(c.class, str);
    }

    public static c[] values() {
        return (c[]) $VALUES.clone();
    }
}
