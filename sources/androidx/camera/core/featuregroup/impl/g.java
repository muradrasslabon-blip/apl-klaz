package androidx.camera.core.featuregroup.impl;

import android.graphics.SurfaceTexture;
import android.media.MediaCodec;
import android.view.SurfaceHolder;
import androidx.transition.l0;
import ebk.data.entities.models.ad.a8;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class g {
    private static final /* synthetic */ kotlin.enums.a $ENTRIES;
    private static final /* synthetic */ g[] $VALUES;
    public static final e Companion;
    public static final g IMAGE_ANALYSIS;
    public static final g IMAGE_CAPTURE;
    public static final g PREVIEW;
    public static final g STREAM_SHARING;
    public static final g UNDEFINED;
    public static final g VIDEO_CAPTURE;
    private final Class<?> surfaceClass;

    static {
        g gVar = new g("PREVIEW", 0, SurfaceHolder.class);
        PREVIEW = gVar;
        g gVar2 = new g("IMAGE_CAPTURE", 1, null);
        IMAGE_CAPTURE = gVar2;
        g gVar3 = new g("IMAGE_ANALYSIS", 2, null);
        IMAGE_ANALYSIS = gVar3;
        g gVar4 = new g("VIDEO_CAPTURE", 3, MediaCodec.class);
        VIDEO_CAPTURE = gVar4;
        g gVar5 = new g("STREAM_SHARING", 4, SurfaceTexture.class);
        STREAM_SHARING = gVar5;
        g gVar6 = new g(a8.BACKEND_DEFINITION_UNDEFINED_1, 5, null);
        UNDEFINED = gVar6;
        g[] gVarArr = {gVar, gVar2, gVar3, gVar4, gVar5, gVar6};
        $VALUES = gVarArr;
        $ENTRIES = new kotlin.enums.b(gVarArr);
        Companion = new e();
    }

    public g(String str, int i, Class cls) {
        this.surfaceClass = cls;
    }

    public static g valueOf(String str) {
        return (g) Enum.valueOf(g.class, str);
    }

    public static g[] values() {
        return (g[]) $VALUES.clone();
    }

    public final Class a() {
        return this.surfaceClass;
    }

    @Override // java.lang.Enum
    public final String toString() {
        switch (f.a[ordinal()]) {
            case 1:
                return "Preview";
            case 2:
                return "ImageCapture";
            case 3:
                return "ImageAnalysis";
            case 4:
                return "VideoCapture";
            case 5:
                return "StreamSharing";
            case 6:
                return "Undefined";
            default:
                l0.r();
                return null;
        }
    }
}
