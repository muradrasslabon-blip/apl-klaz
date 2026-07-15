package androidx.camera.camera2.pipe.compat;

import android.hardware.camera2.CameraCharacteristics;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public abstract class f0 {
    public static final List a(CameraCharacteristics cameraCharacteristics) {
        return cameraCharacteristics.getAvailableSessionCharacteristicsKeys();
    }

    public static final int b(androidx.camera.camera2.pipe.u uVar) {
        uVar.getClass();
        CameraCharacteristics.Key key = CameraCharacteristics.FLASH_TORCH_STRENGTH_DEFAULT_LEVEL;
        key.getClass();
        Integer num = (Integer) ((w0) uVar).c(key);
        if (num != null) {
            return num.intValue();
        }
        return 1;
    }

    public static final int c(androidx.camera.camera2.pipe.u uVar) {
        uVar.getClass();
        CameraCharacteristics.Key key = CameraCharacteristics.FLASH_TORCH_STRENGTH_MAX_LEVEL;
        key.getClass();
        Integer num = (Integer) ((w0) uVar).c(key);
        if (num != null) {
            return num.intValue();
        }
        return 1;
    }

    public static final boolean d(androidx.camera.camera2.pipe.u uVar) {
        uVar.getClass();
        CameraCharacteristics.Key key = CameraCharacteristics.FLASH_TORCH_STRENGTH_MAX_LEVEL;
        key.getClass();
        Integer num = (Integer) ((w0) uVar).c(key);
        return num != null && num.intValue() > 1;
    }
}
