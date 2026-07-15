package com.google.android.exoplayer2;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes3.dex */
public final class f0 {
    public CharSequence a;
    public CharSequence b;
    public CharSequence c;
    public CharSequence d;
    public CharSequence e;
    public byte[] f;
    public Integer g;
    public Integer h;
    public Integer i;
    public Integer j;
    public Integer k;
    public Integer l;
    public Integer m;
    public Integer n;
    public Integer o;
    public CharSequence p;
    public CharSequence q;
    public CharSequence r;

    public final void a(int i, byte[] bArr) {
        if (this.f != null) {
            Integer numValueOf = Integer.valueOf(i);
            int i2 = com.google.android.exoplayer2.util.v.a;
            if (!numValueOf.equals(3) && com.google.android.exoplayer2.util.v.a(this.g, 3)) {
                return;
            }
        }
        this.f = (byte[]) bArr.clone();
        this.g = Integer.valueOf(i);
    }
}
