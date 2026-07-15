package androidx.camera.core.impl;

import android.hardware.camera2.CaptureResult;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public interface y {
    long a();

    x b();

    default void c(androidx.camera.core.impl.utils.l lVar) {
        int i;
        ArrayList arrayList = lVar.a;
        x xVarB = b();
        if (xVarB == x.UNKNOWN) {
            return;
        }
        int i2 = androidx.camera.core.impl.utils.i.a[xVarB.ordinal()];
        if (i2 == 1) {
            i = 0;
        } else if (i2 == 2) {
            i = 32;
        } else {
            if (i2 != 3) {
                androidx.camera.core.c.W("ExifData", "Unknown flash state: " + xVarB);
                return;
            }
            i = 1;
        }
        if ((i & 1) == 1) {
            lVar.c("LightSource", String.valueOf(4), arrayList);
        }
        lVar.c("Flash", String.valueOf(i), arrayList);
    }

    u2 e();

    default CaptureResult i() {
        return null;
    }

    u j();

    w n();

    s q();
}
