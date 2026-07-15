package com.microsoft.clarity.protomodels.mutationpayload;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public enum q3 implements com.google.protobuf.a0 {
    CubicSampling(0),
    NonCubicSampling(1),
    AnisoSampling(2),
    UNRECOGNIZED(-1);

    public static final int AnisoSampling_VALUE = 2;
    public static final int CubicSampling_VALUE = 0;
    public static final int NonCubicSampling_VALUE = 1;
    private static final com.google.protobuf.b0 internalValueMap = new com.adyen.checkout.sessions.core.internal.data.model.j(14);
    private final int value;

    q3(int i) {
        this.value = i;
    }

    @Override // com.google.protobuf.a0
    public final int a() {
        if (this != UNRECOGNIZED) {
            return this.value;
        }
        com.google.gson.internal.b.n("Can't get the number of an unknown enum value.");
        return 0;
    }
}
