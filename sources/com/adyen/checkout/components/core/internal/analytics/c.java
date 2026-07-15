package com.adyen.checkout.components.core.internal.analytics;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class c {
    private static final /* synthetic */ kotlin.enums.a $ENTRIES;
    private static final /* synthetic */ c[] $VALUES;
    public static final c DISPLAYED;
    public static final c DOWNLOAD;
    public static final c FOCUS;
    public static final c INPUT;
    public static final c RENDERED;
    public static final c SELECTED;
    public static final c UNFOCUS;
    public static final c VALIDATION_ERROR;
    private final String value;

    static {
        c cVar = new c("DISPLAYED", 0, "displayed");
        DISPLAYED = cVar;
        c cVar2 = new c("DOWNLOAD", 1, "download");
        DOWNLOAD = cVar2;
        c cVar3 = new c("FOCUS", 2, "focus");
        FOCUS = cVar3;
        c cVar4 = new c("INPUT", 3, "input");
        INPUT = cVar4;
        c cVar5 = new c("RENDERED", 4, "rendered");
        RENDERED = cVar5;
        c cVar6 = new c("SELECTED", 5, "selected");
        SELECTED = cVar6;
        c cVar7 = new c("UNFOCUS", 6, "unfocus");
        UNFOCUS = cVar7;
        c cVar8 = new c("VALIDATION_ERROR", 7, "validationError");
        VALIDATION_ERROR = cVar8;
        c[] cVarArr = {cVar, cVar2, cVar3, cVar4, cVar5, cVar6, cVar7, cVar8};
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
