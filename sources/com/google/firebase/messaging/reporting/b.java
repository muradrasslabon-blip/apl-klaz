package com.google.firebase.messaging.reporting;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public enum b implements com.google.firebase.encoders.proto.c {
    UNKNOWN(0),
    DATA_MESSAGE(1),
    TOPIC(2),
    DISPLAY_NOTIFICATION(3);

    private final int number_;

    b(int i) {
        this.number_ = i;
    }

    @Override // com.google.firebase.encoders.proto.c
    public final int a() {
        return this.number_;
    }
}
