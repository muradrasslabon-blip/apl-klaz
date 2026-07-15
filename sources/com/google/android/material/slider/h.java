package com.google.android.material.slider;

import ebk.data.entities.models.search.SavedSearch;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final class h {
    private static final /* synthetic */ h[] $VALUES;
    public static final h BOTH;
    public static final h LEFT;
    public static final h NONE;
    public static final h RIGHT;

    static {
        h hVar = new h("BOTH", 0);
        BOTH = hVar;
        h hVar2 = new h("LEFT", 1);
        LEFT = hVar2;
        h hVar3 = new h("RIGHT", 2);
        RIGHT = hVar3;
        h hVar4 = new h(SavedSearch.PUSH_TARGET_NONE, 3);
        NONE = hVar4;
        $VALUES = new h[]{hVar, hVar2, hVar3, hVar4};
    }

    public static h valueOf(String str) {
        return (h) Enum.valueOf(h.class, str);
    }

    public static h[] values() {
        return (h[]) $VALUES.clone();
    }
}
