package com.adyen.checkout.components.core.action;

import com.google.android.gms.fido.u2f.api.common.ClientData;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class h {
    private static final /* synthetic */ kotlin.enums.a $ENTRIES;
    private static final /* synthetic */ h[] $VALUES;
    public static final h CHALLENGE;
    public static final g Companion;
    public static final h FINGERPRINT;
    private final String value;

    static {
        h hVar = new h("FINGERPRINT", 0, "fingerprint");
        FINGERPRINT = hVar;
        h hVar2 = new h("CHALLENGE", 1, ClientData.KEY_CHALLENGE);
        CHALLENGE = hVar2;
        h[] hVarArr = {hVar, hVar2};
        $VALUES = hVarArr;
        $ENTRIES = new kotlin.enums.b(hVarArr);
        Companion = new g();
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
