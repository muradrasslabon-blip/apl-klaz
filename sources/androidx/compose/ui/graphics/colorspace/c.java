package androidx.compose.ui.graphics.colorspace;

import android.app.NotificationChannel;
import android.app.NotificationChannelGroup;
import android.view.autofill.AutofillId;
import android.view.autofill.AutofillManager;
import android.view.contentcapture.ContentCaptureSession;
import androidx.compose.ui.text.input.d0;
import androidx.compose.ui.text.input.f0;
import java.util.concurrent.RejectedExecutionException;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class c implements i, f0, androidx.core.splashscreen.g {
    public final /* synthetic */ int a;

    public /* synthetic */ c(int i) {
        this.a = i;
    }

    public static /* bridge */ /* synthetic */ NotificationChannel e(Object obj) {
        return (NotificationChannel) obj;
    }

    public static /* bridge */ /* synthetic */ NotificationChannelGroup f(Object obj) {
        return (NotificationChannelGroup) obj;
    }

    public static /* bridge */ /* synthetic */ AutofillId h(Object obj) {
        return (AutofillId) obj;
    }

    public static /* bridge */ /* synthetic */ AutofillManager i(Object obj) {
        return (AutofillManager) obj;
    }

    public static /* bridge */ /* synthetic */ ContentCaptureSession j(Object obj) {
        return (ContentCaptureSession) obj;
    }

    public static /* bridge */ /* synthetic */ Class k() {
        return AutofillManager.class;
    }

    public static /* synthetic */ void l(Object obj) {
        StringBuilder sb = new StringBuilder();
        sb.append(obj);
        sb.append((Object) " is shutting down");
        throw new RejectedExecutionException(sb.toString());
    }

    public static /* synthetic */ void m(String str, float f, Object obj, float f2, Object obj2) {
        throw new IllegalArgumentException(str + f + obj + f2 + obj2);
    }

    public static /* synthetic */ void n(String str, Object obj, Object obj2, Object obj3, Object obj4) {
        throw new IllegalArgumentException(str + obj + obj2 + obj3 + obj4);
    }

    public static /* synthetic */ void o(Throwable th) {
        throw new IllegalArgumentException(th);
    }

    @Override // androidx.compose.ui.text.input.f0
    public d0 a(androidx.compose.ui.text.h hVar) {
        return new d0(hVar, androidx.compose.ui.text.input.p.a);
    }

    @Override // androidx.core.splashscreen.g
    public boolean b() {
        return false;
    }

    @Override // androidx.compose.ui.graphics.colorspace.i
    public double c(double d) {
        switch (this.a) {
            case 0:
                float[] fArr = d.a;
                return d.c(d.d, d);
            default:
                return d;
        }
    }
}
