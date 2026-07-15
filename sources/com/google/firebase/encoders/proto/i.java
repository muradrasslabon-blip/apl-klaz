package com.google.firebase.encoders.proto;

import com.google.firebase.encoders.EncodingException;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final class i implements com.google.firebase.encoders.f {
    public boolean a = false;
    public boolean b = false;
    public com.google.firebase.encoders.b c;
    public final g d;

    public i(g gVar) {
        this.d = gVar;
    }

    @Override // com.google.firebase.encoders.f
    public final com.google.firebase.encoders.f e(String str) {
        if (this.a) {
            throw new EncodingException("Cannot encode a second value in the ValueEncoderContext");
        }
        this.a = true;
        this.d.i(this.c, str, this.b);
        return this;
    }

    @Override // com.google.firebase.encoders.f
    public final com.google.firebase.encoders.f g(boolean z) {
        if (this.a) {
            throw new EncodingException("Cannot encode a second value in the ValueEncoderContext");
        }
        this.a = true;
        this.d.g(this.c, z ? 1 : 0, this.b);
        return this;
    }
}
