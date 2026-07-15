package com.google.android.exoplayer2.text.webvtt;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes3.dex */
public final class g implements Comparable {
    public final int a;
    public final c b;

    public g(int i, c cVar) {
        this.a = i;
        this.b = cVar;
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        return Integer.compare(this.a, ((g) obj).a);
    }
}
