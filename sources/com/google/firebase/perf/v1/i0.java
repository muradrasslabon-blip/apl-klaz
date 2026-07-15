package com.google.firebase.perf.v1;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public enum i0 implements com.google.protobuf.a0 {
    SESSION_VERBOSITY_NONE(0),
    GAUGES_AND_SYSTEM_EVENTS(1);

    public static final int GAUGES_AND_SYSTEM_EVENTS_VALUE = 1;
    public static final int SESSION_VERBOSITY_NONE_VALUE = 0;
    private static final com.google.protobuf.b0 internalValueMap = new k();
    private final int value;

    i0(int i) {
        this.value = i;
    }

    @Override // com.google.protobuf.a0
    public final int a() {
        return this.value;
    }
}
