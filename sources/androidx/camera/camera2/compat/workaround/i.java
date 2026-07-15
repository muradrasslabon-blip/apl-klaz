package androidx.camera.camera2.compat.workaround;

import androidx.camera.camera2.compat.quirk.ExcludedSupportedSizesQuirk;
import androidx.camera.camera2.compat.quirk.ExtraSupportedOutputSizeQuirk;
import androidx.camera.camera2.pipe.u;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class i {
    public final u a;
    public final ExcludedSupportedSizesQuirk b = (ExcludedSupportedSizesQuirk) androidx.camera.camera2.compat.quirk.c.a().b(ExcludedSupportedSizesQuirk.class);
    public final ExtraSupportedOutputSizeQuirk c = (ExtraSupportedOutputSizeQuirk) androidx.camera.camera2.compat.quirk.c.a().b(ExtraSupportedOutputSizeQuirk.class);

    public i(u uVar) {
        this.a = uVar;
    }
}
