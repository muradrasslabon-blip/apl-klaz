package com.microsoft.clarity.protomodels.mutationpayload;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public enum r implements com.google.protobuf.a0 {
    ClipRect(0),
    Concat(1),
    Concat44(2),
    DrawArc(3),
    DrawBehindPaint(4),
    DrawDRRect(5),
    DrawImage(6),
    DrawImageLattice(7),
    DrawImageNine(8),
    DrawImageRect(9),
    DrawPaint(10),
    DrawPath(11),
    DrawRect(12),
    Translate(13),
    DrawOval(14),
    DrawPoints(15),
    DrawRRect(16),
    DrawTextBlob(17),
    DrawVertices(18),
    DrawViewEndAnnotation(19),
    DrawViewStartAnnotation(20),
    Restore(21),
    Save(22),
    SaveBehind(23),
    SaveLayer(24),
    Scale(25),
    SetMatrix(26),
    SetMatrix44(27),
    ClipPath(28),
    ClipRRect(29),
    DrawViewContentEndAnnotation(30),
    DrawViewContentStartAnnotation(31),
    FillViewCommandsAnnotation(32),
    DrawAtlas(33),
    DrawCircle(34),
    DrawColor(35),
    DrawLine(36),
    DrawRenderParagraph(37),
    DrawRawAtlas(38),
    DrawRawPoints(39),
    DrawShadow(40),
    RestoreToCount(41),
    Rotate(42),
    Skew(43),
    Transform(44),
    ErrorViewAnnotation(45),
    DrawRenderEditable(46),
    UNRECOGNIZED(-1);

    public static final int ClipPath_VALUE = 28;
    public static final int ClipRRect_VALUE = 29;
    public static final int ClipRect_VALUE = 0;
    public static final int Concat44_VALUE = 2;
    public static final int Concat_VALUE = 1;
    public static final int DrawArc_VALUE = 3;
    public static final int DrawAtlas_VALUE = 33;
    public static final int DrawBehindPaint_VALUE = 4;
    public static final int DrawCircle_VALUE = 34;
    public static final int DrawColor_VALUE = 35;
    public static final int DrawDRRect_VALUE = 5;
    public static final int DrawImageLattice_VALUE = 7;
    public static final int DrawImageNine_VALUE = 8;
    public static final int DrawImageRect_VALUE = 9;
    public static final int DrawImage_VALUE = 6;
    public static final int DrawLine_VALUE = 36;
    public static final int DrawOval_VALUE = 14;
    public static final int DrawPaint_VALUE = 10;
    public static final int DrawPath_VALUE = 11;
    public static final int DrawPoints_VALUE = 15;
    public static final int DrawRRect_VALUE = 16;
    public static final int DrawRawAtlas_VALUE = 38;
    public static final int DrawRawPoints_VALUE = 39;
    public static final int DrawRect_VALUE = 12;
    public static final int DrawRenderEditable_VALUE = 46;
    public static final int DrawRenderParagraph_VALUE = 37;
    public static final int DrawShadow_VALUE = 40;
    public static final int DrawTextBlob_VALUE = 17;
    public static final int DrawVertices_VALUE = 18;
    public static final int DrawViewContentEndAnnotation_VALUE = 30;
    public static final int DrawViewContentStartAnnotation_VALUE = 31;
    public static final int DrawViewEndAnnotation_VALUE = 19;
    public static final int DrawViewStartAnnotation_VALUE = 20;
    public static final int ErrorViewAnnotation_VALUE = 45;
    public static final int FillViewCommandsAnnotation_VALUE = 32;
    public static final int RestoreToCount_VALUE = 41;
    public static final int Restore_VALUE = 21;
    public static final int Rotate_VALUE = 42;
    public static final int SaveBehind_VALUE = 23;
    public static final int SaveLayer_VALUE = 24;
    public static final int Save_VALUE = 22;
    public static final int Scale_VALUE = 25;
    public static final int SetMatrix44_VALUE = 27;
    public static final int SetMatrix_VALUE = 26;
    public static final int Skew_VALUE = 43;
    public static final int Transform_VALUE = 44;
    public static final int Translate_VALUE = 13;
    private static final com.google.protobuf.b0 internalValueMap = new com.adyen.checkout.sessions.core.internal.data.model.l(13);
    private final int value;

    r(int i) {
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
