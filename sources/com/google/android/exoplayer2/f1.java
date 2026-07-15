package com.google.android.exoplayer2;

import android.media.MediaFormat;
import com.google.android.exoplayer2.video.spherical.SphericalGLSurfaceView;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes3.dex */
public final class f1 implements com.google.android.exoplayer2.video.i, com.google.android.exoplayer2.video.spherical.a, y0 {
    public com.google.android.exoplayer2.video.i a;
    public com.google.android.exoplayer2.video.spherical.a b;
    public com.google.android.exoplayer2.video.i c;
    public com.google.android.exoplayer2.video.spherical.a d;

    @Override // com.google.android.exoplayer2.y0
    public final void a(int i, Object obj) {
        if (i == 6) {
            this.a = (com.google.android.exoplayer2.video.i) obj;
            return;
        }
        if (i == 7) {
            this.b = (com.google.android.exoplayer2.video.spherical.a) obj;
            return;
        }
        if (i != 10000) {
            return;
        }
        SphericalGLSurfaceView sphericalGLSurfaceView = (SphericalGLSurfaceView) obj;
        if (sphericalGLSurfaceView == null) {
            this.c = null;
            this.d = null;
        } else {
            this.c = sphericalGLSurfaceView.getVideoFrameMetadataListener();
            this.d = sphericalGLSurfaceView.getCameraMotionListener();
        }
    }

    @Override // com.google.android.exoplayer2.video.i
    public final void b(long j, long j2, Format format, MediaFormat mediaFormat) {
        com.google.android.exoplayer2.video.i iVar = this.c;
        if (iVar != null) {
            iVar.b(j, j2, format, mediaFormat);
        }
        com.google.android.exoplayer2.video.i iVar2 = this.a;
        if (iVar2 != null) {
            iVar2.b(j, j2, format, mediaFormat);
        }
    }

    @Override // com.google.android.exoplayer2.video.spherical.a
    public final void c(long j, float[] fArr) {
        com.google.android.exoplayer2.video.spherical.a aVar = this.d;
        if (aVar != null) {
            aVar.c(j, fArr);
        }
        com.google.android.exoplayer2.video.spherical.a aVar2 = this.b;
        if (aVar2 != null) {
            aVar2.c(j, fArr);
        }
    }

    @Override // com.google.android.exoplayer2.video.spherical.a
    public final void d() {
        com.google.android.exoplayer2.video.spherical.a aVar = this.d;
        if (aVar != null) {
            aVar.d();
        }
        com.google.android.exoplayer2.video.spherical.a aVar2 = this.b;
        if (aVar2 != null) {
            aVar2.d();
        }
    }
}
