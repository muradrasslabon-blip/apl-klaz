package com.adyen.checkout.adyen3ds2.internal.analytics;

import com.adyen.checkout.components.core.action.RedirectAction;
import com.adyen.checkout.components.core.action.Threeds2Action;
import com.surveymonkey.surveymonkeyandroidsdk.utils.SMConstants;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class a {
    private static final /* synthetic */ kotlin.enums.a $ENTRIES;
    private static final /* synthetic */ a[] $VALUES;
    public static final a CANCELLED;
    public static final a COMPLETED;
    public static final a ERROR;
    public static final a REDIRECT;
    public static final a THREEDS2;
    public static final a TIMEOUT;
    private final String value;

    static {
        a aVar = new a("CANCELLED", 0, "cancelled");
        CANCELLED = aVar;
        a aVar2 = new a("COMPLETED", 1, "completed");
        COMPLETED = aVar2;
        a aVar3 = new a("TIMEOUT", 2, "timeout");
        TIMEOUT = aVar3;
        a aVar4 = new a("ERROR", 3, SMConstants.ERROR);
        ERROR = aVar4;
        a aVar5 = new a("REDIRECT", 4, RedirectAction.ACTION_TYPE);
        REDIRECT = aVar5;
        a aVar6 = new a("THREEDS2", 5, Threeds2Action.ACTION_TYPE);
        THREEDS2 = aVar6;
        a[] aVarArr = {aVar, aVar2, aVar3, aVar4, aVar5, aVar6};
        $VALUES = aVarArr;
        $ENTRIES = new kotlin.enums.b(aVarArr);
    }

    public a(String str, int i, String str2) {
        this.value = str2;
    }

    public static a valueOf(String str) {
        return (a) Enum.valueOf(a.class, str);
    }

    public static a[] values() {
        return (a[]) $VALUES.clone();
    }

    public final String a() {
        return this.value;
    }
}
