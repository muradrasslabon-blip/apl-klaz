package androidx.camera.camera2.impl;

import android.hardware.camera2.CameraCaptureSession;
import android.hardware.camera2.CaptureRequest;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class d implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ androidx.camera.camera2.adapter.r b;
    public final /* synthetic */ CameraCaptureSession c;
    public final /* synthetic */ CaptureRequest d;
    public final /* synthetic */ long e;
    public final /* synthetic */ long f;

    public /* synthetic */ d(androidx.camera.camera2.adapter.r rVar, CameraCaptureSession cameraCaptureSession, CaptureRequest captureRequest, long j, long j2, int i) {
        this.a = i;
        this.b = rVar;
        this.c = cameraCaptureSession;
        this.d = captureRequest;
        this.e = j;
        this.f = j2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.a;
        androidx.camera.camera2.adapter.r rVar = this.b;
        switch (i) {
            case 0:
                rVar.a.onCaptureStarted(this.c, this.d, this.e, this.f);
                break;
            default:
                androidx.browser.customtabs.h.u(rVar.a, this.c, this.d, this.e, this.f);
                break;
        }
    }
}
