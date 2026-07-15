package com.microsoft.clarity.protomodels.mutationpayload;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public enum f4 implements com.google.protobuf.a0 {
    ImageShader(0),
    LinearGradientShader(1),
    RadialGradientShader(2),
    SweepGradientShader(3),
    LocalMatrixShader(4),
    Color4Shader(5),
    UNRECOGNIZED(-1);

    public static final int Color4Shader_VALUE = 5;
    public static final int ImageShader_VALUE = 0;
    public static final int LinearGradientShader_VALUE = 1;
    public static final int LocalMatrixShader_VALUE = 4;
    public static final int RadialGradientShader_VALUE = 2;
    public static final int SweepGradientShader_VALUE = 3;
    private static final com.google.protobuf.b0 internalValueMap = new com.adyen.checkout.sessions.core.internal.data.model.l(14);
    private final int value;

    f4(int i) {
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
