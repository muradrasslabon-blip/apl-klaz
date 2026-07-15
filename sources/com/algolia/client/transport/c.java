package com.algolia.client.transport;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class c {
    private static final /* synthetic */ kotlin.enums.a $ENTRIES;
    private static final /* synthetic */ c[] $VALUES;
    public static final c DELETE;
    public static final c GET;
    public static final c HEAD;
    public static final c OPTIONS;
    public static final c PATCH;
    public static final c POST;
    public static final c PUT;

    static {
        c cVar = new c("GET", 0);
        GET = cVar;
        c cVar2 = new c("DELETE", 1);
        DELETE = cVar2;
        c cVar3 = new c("HEAD", 2);
        HEAD = cVar3;
        c cVar4 = new c("OPTIONS", 3);
        OPTIONS = cVar4;
        c cVar5 = new c("PATCH", 4);
        PATCH = cVar5;
        c cVar6 = new c("POST", 5);
        POST = cVar6;
        c cVar7 = new c("PUT", 6);
        PUT = cVar7;
        c[] cVarArr = {cVar, cVar2, cVar3, cVar4, cVar5, cVar6, cVar7};
        $VALUES = cVarArr;
        $ENTRIES = new kotlin.enums.b(cVarArr);
    }

    public static c valueOf(String str) {
        return (c) Enum.valueOf(c.class, str);
    }

    public static c[] values() {
        return (c[]) $VALUES.clone();
    }
}
