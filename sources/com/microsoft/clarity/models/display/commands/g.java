package com.microsoft.clarity.models.display.commands;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final class g {
    private static final /* synthetic */ g[] $VALUES;
    public static final g ClipPath;
    public static final g ClipRRect;
    public static final g ClipRect;
    public static final g Concat;
    public static final g Concat44;
    public static final g DrawArc;
    public static final g DrawBehindPaint;
    public static final g DrawDRRect;
    public static final g DrawImage;
    public static final g DrawImageLattice;
    public static final g DrawImageNine;
    public static final g DrawImageRect;
    public static final g DrawOval;
    public static final g DrawPaint;
    public static final g DrawPath;
    public static final g DrawPoints;
    public static final g DrawRRect;
    public static final g DrawRect;
    public static final g DrawTextBlob;
    public static final g DrawVertices;
    public static final g DrawViewContentEndAnnotation;
    public static final g DrawViewContentStartAnnotation;
    public static final g DrawViewEndAnnotation;
    public static final g DrawViewStartAnnotation;
    public static final g FillViewCommandsAnnotation;
    public static final g Restore;
    public static final g Save;
    public static final g SaveBehind;
    public static final g SaveLayer;
    public static final g Scale;
    public static final g SetMatrix;
    public static final g SetMatrix44;
    public static final g Translate;

    static {
        g gVar = new g("ClipRect", 0);
        ClipRect = gVar;
        g gVar2 = new g("Concat", 1);
        Concat = gVar2;
        g gVar3 = new g("Concat44", 2);
        Concat44 = gVar3;
        g gVar4 = new g("DrawArc", 3);
        DrawArc = gVar4;
        g gVar5 = new g("DrawBehindPaint", 4);
        DrawBehindPaint = gVar5;
        g gVar6 = new g("DrawDRRect", 5);
        DrawDRRect = gVar6;
        g gVar7 = new g("DrawImage", 6);
        DrawImage = gVar7;
        g gVar8 = new g("DrawImageLattice", 7);
        DrawImageLattice = gVar8;
        g gVar9 = new g("DrawImageNine", 8);
        DrawImageNine = gVar9;
        g gVar10 = new g("DrawImageRect", 9);
        DrawImageRect = gVar10;
        g gVar11 = new g("DrawPaint", 10);
        DrawPaint = gVar11;
        g gVar12 = new g("DrawPath", 11);
        DrawPath = gVar12;
        g gVar13 = new g("DrawRect", 12);
        DrawRect = gVar13;
        g gVar14 = new g("Translate", 13);
        Translate = gVar14;
        g gVar15 = new g("DrawOval", 14);
        DrawOval = gVar15;
        g gVar16 = new g("DrawPoints", 15);
        DrawPoints = gVar16;
        g gVar17 = new g("DrawRRect", 16);
        DrawRRect = gVar17;
        g gVar18 = new g("DrawTextBlob", 17);
        DrawTextBlob = gVar18;
        g gVar19 = new g("DrawVertices", 18);
        DrawVertices = gVar19;
        g gVar20 = new g("DrawViewEndAnnotation", 19);
        DrawViewEndAnnotation = gVar20;
        g gVar21 = new g("DrawViewStartAnnotation", 20);
        DrawViewStartAnnotation = gVar21;
        g gVar22 = new g("Restore", 21);
        Restore = gVar22;
        g gVar23 = new g("Save", 22);
        Save = gVar23;
        g gVar24 = new g("SaveBehind", 23);
        SaveBehind = gVar24;
        g gVar25 = new g("SaveLayer", 24);
        SaveLayer = gVar25;
        g gVar26 = new g("Scale", 25);
        Scale = gVar26;
        g gVar27 = new g("SetMatrix", 26);
        SetMatrix = gVar27;
        g gVar28 = new g("SetMatrix44", 27);
        SetMatrix44 = gVar28;
        g gVar29 = new g("ClipPath", 28);
        ClipPath = gVar29;
        g gVar30 = new g("ClipRRect", 29);
        ClipRRect = gVar30;
        g gVar31 = new g("DrawViewContentEndAnnotation", 30);
        DrawViewContentEndAnnotation = gVar31;
        g gVar32 = new g("DrawViewContentStartAnnotation", 31);
        DrawViewContentStartAnnotation = gVar32;
        g gVar33 = new g("FillViewCommandsAnnotation", 32);
        FillViewCommandsAnnotation = gVar33;
        $VALUES = new g[]{gVar, gVar2, gVar3, gVar4, gVar5, gVar6, gVar7, gVar8, gVar9, gVar10, gVar11, gVar12, gVar13, gVar14, gVar15, gVar16, gVar17, gVar18, gVar19, gVar20, gVar21, gVar22, gVar23, gVar24, gVar25, gVar26, gVar27, gVar28, gVar29, gVar30, gVar31, gVar32, gVar33};
    }

    public static g valueOf(String str) {
        return (g) Enum.valueOf(g.class, str);
    }

    public static g[] values() {
        return (g[]) $VALUES.clone();
    }

    public final com.microsoft.clarity.protomodels.mutationpayload.r a() {
        switch (ordinal()) {
            case 0:
                return com.microsoft.clarity.protomodels.mutationpayload.r.ClipRect;
            case 1:
                return com.microsoft.clarity.protomodels.mutationpayload.r.Concat;
            case 2:
                return com.microsoft.clarity.protomodels.mutationpayload.r.Concat44;
            case 3:
                return com.microsoft.clarity.protomodels.mutationpayload.r.DrawArc;
            case 4:
                return com.microsoft.clarity.protomodels.mutationpayload.r.DrawBehindPaint;
            case 5:
                return com.microsoft.clarity.protomodels.mutationpayload.r.DrawDRRect;
            case 6:
                return com.microsoft.clarity.protomodels.mutationpayload.r.DrawImage;
            case 7:
                return com.microsoft.clarity.protomodels.mutationpayload.r.DrawImageLattice;
            case 8:
                return com.microsoft.clarity.protomodels.mutationpayload.r.DrawImageNine;
            case 9:
                return com.microsoft.clarity.protomodels.mutationpayload.r.DrawImageRect;
            case 10:
                return com.microsoft.clarity.protomodels.mutationpayload.r.DrawPaint;
            case 11:
                return com.microsoft.clarity.protomodels.mutationpayload.r.DrawPath;
            case 12:
                return com.microsoft.clarity.protomodels.mutationpayload.r.DrawRect;
            case 13:
                return com.microsoft.clarity.protomodels.mutationpayload.r.Translate;
            case 14:
                return com.microsoft.clarity.protomodels.mutationpayload.r.DrawOval;
            case 15:
                return com.microsoft.clarity.protomodels.mutationpayload.r.DrawPoints;
            case 16:
                return com.microsoft.clarity.protomodels.mutationpayload.r.DrawRRect;
            case 17:
                return com.microsoft.clarity.protomodels.mutationpayload.r.DrawTextBlob;
            case 18:
                return com.microsoft.clarity.protomodels.mutationpayload.r.DrawVertices;
            case 19:
                return com.microsoft.clarity.protomodels.mutationpayload.r.DrawViewEndAnnotation;
            case 20:
                return com.microsoft.clarity.protomodels.mutationpayload.r.DrawViewStartAnnotation;
            case 21:
                return com.microsoft.clarity.protomodels.mutationpayload.r.Restore;
            case 22:
                return com.microsoft.clarity.protomodels.mutationpayload.r.Save;
            case 23:
                return com.microsoft.clarity.protomodels.mutationpayload.r.SaveBehind;
            case 24:
                return com.microsoft.clarity.protomodels.mutationpayload.r.SaveLayer;
            case 25:
                return com.microsoft.clarity.protomodels.mutationpayload.r.Scale;
            case 26:
                return com.microsoft.clarity.protomodels.mutationpayload.r.SetMatrix;
            case 27:
                return com.microsoft.clarity.protomodels.mutationpayload.r.SetMatrix44;
            case 28:
                return com.microsoft.clarity.protomodels.mutationpayload.r.ClipPath;
            case 29:
                return com.microsoft.clarity.protomodels.mutationpayload.r.ClipRRect;
            case 30:
                return com.microsoft.clarity.protomodels.mutationpayload.r.DrawViewContentEndAnnotation;
            case 31:
                return com.microsoft.clarity.protomodels.mutationpayload.r.DrawViewContentStartAnnotation;
            case 32:
                return com.microsoft.clarity.protomodels.mutationpayload.r.FillViewCommandsAnnotation;
            case 33:
                return com.microsoft.clarity.protomodels.mutationpayload.r.DrawAtlas;
            case 34:
                return com.microsoft.clarity.protomodels.mutationpayload.r.DrawCircle;
            case 35:
                return com.microsoft.clarity.protomodels.mutationpayload.r.DrawColor;
            case 36:
                return com.microsoft.clarity.protomodels.mutationpayload.r.DrawLine;
            case 37:
                return com.microsoft.clarity.protomodels.mutationpayload.r.DrawRenderParagraph;
            case 38:
                return com.microsoft.clarity.protomodels.mutationpayload.r.DrawRawAtlas;
            case 39:
                return com.microsoft.clarity.protomodels.mutationpayload.r.DrawRawPoints;
            case 40:
                return com.microsoft.clarity.protomodels.mutationpayload.r.DrawShadow;
            case 41:
                return com.microsoft.clarity.protomodels.mutationpayload.r.RestoreToCount;
            case 42:
                return com.microsoft.clarity.protomodels.mutationpayload.r.Rotate;
            case 43:
                return com.microsoft.clarity.protomodels.mutationpayload.r.Skew;
            case 44:
                return com.microsoft.clarity.protomodels.mutationpayload.r.Transform;
            case 45:
                return com.microsoft.clarity.protomodels.mutationpayload.r.ErrorViewAnnotation;
            case DrawRenderEditable_VALUE:
                return com.microsoft.clarity.protomodels.mutationpayload.r.DrawRenderEditable;
            default:
                return null;
        }
    }
}
