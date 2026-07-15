package com.google.firebase.perf.util;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public abstract class p {
    private static final /* synthetic */ p[] $VALUES;
    public static final p BYTES;
    public static final p GIGABYTES;
    public static final p KILOBYTES;
    public static final p MEGABYTES;
    public static final p TERABYTES;
    long numBytes;

    static {
        k kVar = new k("TERABYTES", 0, 1099511627776L);
        TERABYTES = kVar;
        l lVar = new l("GIGABYTES", 1, 1073741824L);
        GIGABYTES = lVar;
        m mVar = new m("MEGABYTES", 2, 1048576L);
        MEGABYTES = mVar;
        n nVar = new n("KILOBYTES", 3, 1024L);
        KILOBYTES = nVar;
        o oVar = new o("BYTES", 4, 1L);
        BYTES = oVar;
        $VALUES = new p[]{kVar, lVar, mVar, nVar, oVar};
    }

    public p(String str, int i, long j) {
        this.numBytes = j;
    }

    public static p valueOf(String str) {
        return (p) Enum.valueOf(p.class, str);
    }

    public static p[] values() {
        return (p[]) $VALUES.clone();
    }

    public final long a(long j) {
        return (j * this.numBytes) / KILOBYTES.numBytes;
    }
}
