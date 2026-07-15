package com.adyen.checkout.qrcode.internal.ui;

import com.adyen.checkout.ui.core.internal.ui.l;
import com.adyen.checkout.ui.core.internal.ui.x;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class b implements l {
    private static final /* synthetic */ kotlin.enums.a $ENTRIES;
    private static final /* synthetic */ b[] $VALUES;
    public static final b FULL_QR_CODE;
    public static final b REDIRECT;
    public static final b SIMPLE_QR_CODE;
    private final x viewProvider = c.a;

    static {
        b bVar = new b("SIMPLE_QR_CODE", 0);
        SIMPLE_QR_CODE = bVar;
        b bVar2 = new b("FULL_QR_CODE", 1);
        FULL_QR_CODE = bVar2;
        b bVar3 = new b("REDIRECT", 2);
        REDIRECT = bVar3;
        b[] bVarArr = {bVar, bVar2, bVar3};
        $VALUES = bVarArr;
        $ENTRIES = new kotlin.enums.b(bVarArr);
    }

    public b(String str, int i) {
    }

    public static b valueOf(String str) {
        return (b) Enum.valueOf(b.class, str);
    }

    public static b[] values() {
        return (b[]) $VALUES.clone();
    }

    @Override // com.adyen.checkout.ui.core.internal.ui.l
    public final x a() {
        return this.viewProvider;
    }
}
