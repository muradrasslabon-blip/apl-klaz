package com.adyen.checkout.components.core.internal.analytics;

import com.amazon.device.ads.DtbConstants;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class h {
    private static final /* synthetic */ kotlin.enums.a $ENTRIES;
    private static final /* synthetic */ h[] $VALUES;
    public static final h ANDROID;
    public static final h FLUTTER;
    public static final h REACT_NATIVE;
    private final String value;

    static {
        h hVar = new h("ANDROID", 0, DtbConstants.NATIVE_OS_NAME);
        ANDROID = hVar;
        h hVar2 = new h("FLUTTER", 1, "flutter");
        FLUTTER = hVar2;
        h hVar3 = new h("REACT_NATIVE", 2, "react-native");
        REACT_NATIVE = hVar3;
        h[] hVarArr = {hVar, hVar2, hVar3};
        $VALUES = hVarArr;
        $ENTRIES = new kotlin.enums.b(hVarArr);
    }

    public h(String str, int i, String str2) {
        this.value = str2;
    }

    public static h valueOf(String str) {
        return (h) Enum.valueOf(h.class, str);
    }

    public static h[] values() {
        return (h[]) $VALUES.clone();
    }

    public final String a() {
        return this.value;
    }
}
