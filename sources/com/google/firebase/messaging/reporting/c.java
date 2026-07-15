package com.google.firebase.messaging.reporting;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public enum c implements com.google.firebase.encoders.proto.c {
    UNKNOWN_OS(0),
    ANDROID(1),
    IOS(2),
    WEB(3);

    private final int number_;

    c(int i) {
        this.number_ = i;
    }

    @Override // com.google.firebase.encoders.proto.c
    public final int a() {
        return this.number_;
    }
}
