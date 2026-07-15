package com.adyen.checkout.googlepay.internal.util;

import com.amazon.device.ads.DtbConstants;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class c {
    private static final /* synthetic */ kotlin.enums.a $ENTRIES;
    private static final /* synthetic */ c[] $VALUES;
    public static final c ANDROID;
    public static final c FLUTTER;
    public static final c REACT_NATIVE;
    private final String value;

    static {
        c cVar = new c("ANDROID", 0, DtbConstants.NATIVE_OS_NAME);
        ANDROID = cVar;
        c cVar2 = new c("FLUTTER", 1, "flutter");
        FLUTTER = cVar2;
        c cVar3 = new c("REACT_NATIVE", 2, "react-native");
        REACT_NATIVE = cVar3;
        c[] cVarArr = {cVar, cVar2, cVar3};
        $VALUES = cVarArr;
        $ENTRIES = new kotlin.enums.b(cVarArr);
    }

    public c(String str, int i, String str2) {
        this.value = str2;
    }

    public static c valueOf(String str) {
        return (c) Enum.valueOf(c.class, str);
    }

    public static c[] values() {
        return (c[]) $VALUES.clone();
    }

    public final String a() {
        return this.value;
    }
}
