package com.google.android.exoplayer2.text.cea;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes3.dex */
public final class h extends com.google.android.exoplayer2.text.h implements Comparable {
    public long j;

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        h hVar = (h) obj;
        if (c(4) != hVar.c(4)) {
            return c(4) ? 1 : -1;
        }
        long j = this.f - hVar.f;
        if (j == 0) {
            j = this.j - hVar.j;
            if (j == 0) {
                return 0;
            }
        }
        return j > 0 ? 1 : -1;
    }
}
