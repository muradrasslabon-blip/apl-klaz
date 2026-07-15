package kotlin.random;

import java.util.Random;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
public abstract class a extends d {
    @Override // kotlin.random.d
    public final int a(int i) {
        return (h().nextInt() >>> (32 - i)) & ((-i) >> 31);
    }

    @Override // kotlin.random.d
    public final int b() {
        return h().nextInt();
    }

    @Override // kotlin.random.d
    public final int c(int i) {
        return h().nextInt(i);
    }

    @Override // kotlin.random.d
    public final long e() {
        return h().nextLong();
    }

    public abstract Random h();
}
