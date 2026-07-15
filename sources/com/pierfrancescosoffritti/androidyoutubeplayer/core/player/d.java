package com.pierfrancescosoffritti.androidyoutubeplayer.core.player;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final class d {
    private static final /* synthetic */ kotlin.enums.a $ENTRIES;
    private static final /* synthetic */ d[] $VALUES;
    public static final d BUFFERING;
    public static final d ENDED;
    public static final d PAUSED;
    public static final d PLAYING;
    public static final d UNKNOWN;
    public static final d UNSTARTED;
    public static final d VIDEO_CUED;

    static {
        d dVar = new d("UNKNOWN", 0);
        UNKNOWN = dVar;
        d dVar2 = new d("UNSTARTED", 1);
        UNSTARTED = dVar2;
        d dVar3 = new d("ENDED", 2);
        ENDED = dVar3;
        d dVar4 = new d("PLAYING", 3);
        PLAYING = dVar4;
        d dVar5 = new d("PAUSED", 4);
        PAUSED = dVar5;
        d dVar6 = new d("BUFFERING", 5);
        BUFFERING = dVar6;
        d dVar7 = new d("VIDEO_CUED", 6);
        VIDEO_CUED = dVar7;
        d[] dVarArr = {dVar, dVar2, dVar3, dVar4, dVar5, dVar6, dVar7};
        $VALUES = dVarArr;
        $ENTRIES = new kotlin.enums.b(dVarArr);
    }

    public static d valueOf(String str) {
        return (d) Enum.valueOf(d.class, str);
    }

    public static d[] values() {
        return (d[]) $VALUES.clone();
    }
}
