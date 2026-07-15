package com.pierfrancescosoffritti.androidyoutubeplayer.core.player;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final class c {
    private static final /* synthetic */ kotlin.enums.a $ENTRIES;
    private static final /* synthetic */ c[] $VALUES;
    public static final c HTML_5_PLAYER;
    public static final c INVALID_PARAMETER_IN_REQUEST;
    public static final c REQUEST_MISSING_HTTP_REFERER;
    public static final c UNKNOWN;
    public static final c VIDEO_NOT_FOUND;
    public static final c VIDEO_NOT_PLAYABLE_IN_EMBEDDED_PLAYER;

    static {
        c cVar = new c("UNKNOWN", 0);
        UNKNOWN = cVar;
        c cVar2 = new c("INVALID_PARAMETER_IN_REQUEST", 1);
        INVALID_PARAMETER_IN_REQUEST = cVar2;
        c cVar3 = new c("HTML_5_PLAYER", 2);
        HTML_5_PLAYER = cVar3;
        c cVar4 = new c("VIDEO_NOT_FOUND", 3);
        VIDEO_NOT_FOUND = cVar4;
        c cVar5 = new c("VIDEO_NOT_PLAYABLE_IN_EMBEDDED_PLAYER", 4);
        VIDEO_NOT_PLAYABLE_IN_EMBEDDED_PLAYER = cVar5;
        c cVar6 = new c("REQUEST_MISSING_HTTP_REFERER", 5);
        REQUEST_MISSING_HTTP_REFERER = cVar6;
        c[] cVarArr = {cVar, cVar2, cVar3, cVar4, cVar5, cVar6};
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
