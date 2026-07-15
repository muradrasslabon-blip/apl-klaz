package com.google.android.exoplayer2.extractor;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public interface k extends com.google.android.exoplayer2.upstream.f {
    void a(int i, int i2, byte[] bArr);

    int b(int i, int i2, byte[] bArr);

    boolean c(byte[] bArr, int i, int i2, boolean z);

    void e();

    boolean f(byte[] bArr, int i, int i2, boolean z);

    long g();

    long getLength();

    long getPosition();

    void i(int i);

    void j(int i);

    int m();

    void readFully(byte[] bArr, int i, int i2);
}
