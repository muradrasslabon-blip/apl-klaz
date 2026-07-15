package com.google.android.exoplayer2;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes3.dex */
public class PlaybackException extends Exception {
    public final int a;
    public final long b;

    public PlaybackException(int i, long j, Throwable th, String str) {
        super(str, th);
        this.a = i;
        this.b = j;
    }
}
