package com.microsoft.clarity.protomodels.mutationpayload;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public enum c3 implements com.google.protobuf.a0 {
    AddRRectPathVerb(0),
    ClosePathVerb(1),
    ConicPathVerb(2),
    CubicPathVerb(3),
    DonePathVerb(4),
    LinePathVerb(5),
    MovePathVerb(6),
    QuadPathVerb(7),
    UNRECOGNIZED(-1);

    public static final int AddRRectPathVerb_VALUE = 0;
    public static final int ClosePathVerb_VALUE = 1;
    public static final int ConicPathVerb_VALUE = 2;
    public static final int CubicPathVerb_VALUE = 3;
    public static final int DonePathVerb_VALUE = 4;
    public static final int LinePathVerb_VALUE = 5;
    public static final int MovePathVerb_VALUE = 6;
    public static final int QuadPathVerb_VALUE = 7;
    private static final com.google.protobuf.b0 internalValueMap = new com.adyen.checkout.sessions.core.internal.data.model.g(14);
    private final int value;

    c3(int i) {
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
