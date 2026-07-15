package com.google.android.exoplayer2.video.spherical;

import android.graphics.SurfaceTexture;
import android.opengl.GLES20;
import android.opengl.GLSurfaceView;
import android.opengl.Matrix;
import androidx.compose.foundation.lazy.layout.k1;
import com.google.android.gms.maps.model.BitmapDescriptorFactory;
import java.nio.Buffer;
import javax.microedition.khronos.egl.EGLConfig;
import javax.microedition.khronos.opengles.GL10;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes3.dex */
public final class j implements GLSurfaceView.Renderer, c {
    public final i a;
    public final float[] d;
    public final float[] e;
    public final float[] f;
    public float g;
    public float h;
    public final /* synthetic */ SphericalGLSurfaceView k;
    public final float[] b = new float[16];
    public final float[] c = new float[16];
    public final float[] i = new float[16];
    public final float[] j = new float[16];

    public j(SphericalGLSurfaceView sphericalGLSurfaceView, i iVar) {
        this.k = sphericalGLSurfaceView;
        float[] fArr = new float[16];
        this.d = fArr;
        float[] fArr2 = new float[16];
        this.e = fArr2;
        float[] fArr3 = new float[16];
        this.f = fArr3;
        this.a = iVar;
        Matrix.setIdentityM(fArr, 0);
        Matrix.setIdentityM(fArr2, 0);
        Matrix.setIdentityM(fArr3, 0);
        this.h = 3.1415927f;
    }

    @Override // com.google.android.exoplayer2.video.spherical.c
    public final synchronized void a(float[] fArr, float f) {
        float[] fArr2 = this.d;
        System.arraycopy(fArr, 0, fArr2, 0, fArr2.length);
        float f2 = -f;
        this.h = f2;
        Matrix.setRotateM(this.e, 0, -this.g, (float) Math.cos(f2), (float) Math.sin(this.h), BitmapDescriptorFactory.HUE_RED);
    }

    @Override // android.opengl.GLSurfaceView.Renderer
    public final void onDrawFrame(GL10 gl10) {
        Object objK;
        Object objK2;
        Object objK3;
        synchronized (this) {
            Matrix.multiplyMM(this.j, 0, this.d, 0, this.f, 0);
            Matrix.multiplyMM(this.i, 0, this.e, 0, this.j, 0);
        }
        Matrix.multiplyMM(this.c, 0, this.b, 0, this.i, 0);
        i iVar = this.a;
        float[] fArr = this.c;
        GLES20.glClear(16384);
        com.google.android.exoplayer2.util.a.g();
        if (iVar.a.compareAndSet(true, false)) {
            SurfaceTexture surfaceTexture = iVar.j;
            surfaceTexture.getClass();
            surfaceTexture.updateTexImage();
            com.google.android.exoplayer2.util.a.g();
            if (iVar.b.compareAndSet(true, false)) {
                Matrix.setIdentityM(iVar.g, 0);
            }
            long timestamp = iVar.j.getTimestamp();
            androidx.compose.ui.text.android.selection.e eVar = iVar.e;
            synchronized (eVar) {
                objK = eVar.K(timestamp, false);
            }
            Long l = (Long) objK;
            if (l != null) {
                k1 k1Var = iVar.d;
                float[] fArr2 = iVar.g;
                long jLongValue = l.longValue();
                androidx.compose.ui.text.android.selection.e eVar2 = (androidx.compose.ui.text.android.selection.e) k1Var.d;
                synchronized (eVar2) {
                    objK3 = eVar2.K(jLongValue, true);
                }
                float[] fArr3 = (float[]) objK3;
                if (fArr3 != null) {
                    float[] fArr4 = (float[]) k1Var.c;
                    float f = fArr3[0];
                    float f2 = -fArr3[1];
                    float f3 = -fArr3[2];
                    float length = Matrix.length(f, f2, f3);
                    if (length != BitmapDescriptorFactory.HUE_RED) {
                        Matrix.setRotateM(fArr4, 0, (float) Math.toDegrees(length), f / length, f2 / length, f3 / length);
                    } else {
                        Matrix.setIdentityM(fArr4, 0);
                    }
                    if (!k1Var.a) {
                        k1.d((float[]) k1Var.b, (float[]) k1Var.c);
                        k1Var.a = true;
                    }
                    Matrix.multiplyMM(fArr2, 0, (float[]) k1Var.b, 0, (float[]) k1Var.c, 0);
                }
            }
            androidx.compose.ui.text.android.selection.e eVar3 = iVar.f;
            synchronized (eVar3) {
                objK2 = eVar3.K(timestamp, true);
            }
            f fVar = (f) objK2;
            if (fVar != null) {
                g gVar = iVar.c;
                gVar.getClass();
                if (g.a(fVar)) {
                    gVar.a = fVar.c;
                    gVar.b = new androidx.compose.ui.text.android.selection.e(fVar.a.a[0]);
                    if (!fVar.d) {
                        androidx.compose.ui.text.android.selection.e eVar4 = fVar.b.a[0];
                        float[] fArr5 = (float[]) eVar4.d;
                        int length2 = fArr5.length;
                        com.google.android.exoplayer2.util.a.n(fArr5);
                        com.google.android.exoplayer2.util.a.n((float[]) eVar4.e);
                    }
                }
            }
        }
        Matrix.multiplyMM(iVar.h, 0, fArr, 0, iVar.g, 0);
        g gVar2 = iVar.c;
        int i = iVar.i;
        float[] fArr6 = iVar.h;
        androidx.compose.ui.text.android.selection.e eVar5 = gVar2.b;
        if (eVar5 == null) {
            return;
        }
        GLES20.glUseProgram(gVar2.c);
        com.google.android.exoplayer2.util.a.g();
        GLES20.glEnableVertexAttribArray(gVar2.f);
        GLES20.glEnableVertexAttribArray(gVar2.g);
        com.google.android.exoplayer2.util.a.g();
        int i2 = gVar2.a;
        GLES20.glUniformMatrix3fv(gVar2.e, 1, false, i2 == 1 ? g.l : i2 == 2 ? g.m : g.k, 0);
        GLES20.glUniformMatrix4fv(gVar2.d, 1, false, fArr6, 0);
        GLES20.glActiveTexture(33984);
        GLES20.glBindTexture(36197, i);
        GLES20.glUniform1i(gVar2.h, 0);
        com.google.android.exoplayer2.util.a.g();
        GLES20.glVertexAttribPointer(gVar2.f, 3, 5126, false, 12, (Buffer) eVar5.d);
        com.google.android.exoplayer2.util.a.g();
        GLES20.glVertexAttribPointer(gVar2.g, 2, 5126, false, 8, (Buffer) eVar5.e);
        com.google.android.exoplayer2.util.a.g();
        GLES20.glDrawArrays(eVar5.c, 0, eVar5.b);
        com.google.android.exoplayer2.util.a.g();
        GLES20.glDisableVertexAttribArray(gVar2.f);
        GLES20.glDisableVertexAttribArray(gVar2.g);
    }

    @Override // android.opengl.GLSurfaceView.Renderer
    public final void onSurfaceChanged(GL10 gl10, int i, int i2) {
        GLES20.glViewport(0, 0, i, i2);
        float f = i / i2;
        Matrix.perspectiveM(this.b, 0, f > 1.0f ? (float) (Math.toDegrees(Math.atan(Math.tan(Math.toRadians(45.0d)) / ((double) f))) * 2.0d) : 90.0f, f, 0.1f, 100.0f);
    }

    @Override // android.opengl.GLSurfaceView.Renderer
    public final synchronized void onSurfaceCreated(GL10 gl10, EGLConfig eGLConfig) {
        SphericalGLSurfaceView sphericalGLSurfaceView = this.k;
        sphericalGLSurfaceView.e.post(new androidx.work.impl.d(24, sphericalGLSurfaceView, this.a.a()));
    }
}
