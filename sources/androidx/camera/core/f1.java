package androidx.camera.core;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class f1 {
    public static final f1 d = new f1(0, false, false);
    public static final f1 e = new f1(500, true, false);
    public static final f1 f;
    public final long a;
    public final boolean b;
    public final boolean c;

    static {
        new f1(100L, true, false);
        f = new f1(0L, false, true);
    }

    public f1(long j, boolean z, boolean z2) {
        this.b = z;
        this.a = j;
        if (z2) {
            androidx.core.util.e.b("shouldRetry must be false when completeWithoutFailure is set to true", !z);
        }
        this.c = z2;
    }
}
