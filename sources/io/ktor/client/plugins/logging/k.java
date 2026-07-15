package io.ktor.client.plugins.logging;

import ebk.data.entities.models.search.SavedSearch;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
public final class k {
    private static final /* synthetic */ kotlin.enums.a $ENTRIES;
    private static final /* synthetic */ k[] $VALUES;
    public static final k ALL;
    public static final k BODY;
    public static final k HEADERS;
    public static final k INFO;
    public static final k NONE;
    private final boolean body;
    private final boolean headers;
    private final boolean info;

    static {
        k kVar = new k(true, 0, "ALL", true, true);
        ALL = kVar;
        k kVar2 = new k(true, 1, "HEADERS", true, false);
        HEADERS = kVar2;
        k kVar3 = new k(true, 2, "BODY", false, true);
        BODY = kVar3;
        k kVar4 = new k(true, 3, "INFO", false, false);
        INFO = kVar4;
        k kVar5 = new k(false, 4, SavedSearch.PUSH_TARGET_NONE, false, false);
        NONE = kVar5;
        k[] kVarArr = {kVar, kVar2, kVar3, kVar4, kVar5};
        $VALUES = kVarArr;
        $ENTRIES = new kotlin.enums.b(kVarArr);
    }

    public k(boolean z, int i, String str, boolean z2, boolean z3) {
        this.info = z;
        this.headers = z2;
        this.body = z3;
    }

    public static k valueOf(String str) {
        return (k) Enum.valueOf(k.class, str);
    }

    public static k[] values() {
        return (k[]) $VALUES.clone();
    }

    public final boolean a() {
        return this.body;
    }

    public final boolean b() {
        return this.headers;
    }

    public final boolean c() {
        return this.info;
    }
}
