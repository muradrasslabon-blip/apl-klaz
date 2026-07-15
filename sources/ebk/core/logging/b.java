package ebk.core.logging;

import java.io.File;
import java.io.FileFilter;
import kotlin.text.w;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class b implements FileFilter {
    public final /* synthetic */ int a;

    @Override // java.io.FileFilter
    public final boolean accept(File file) {
        switch (this.a) {
            case 0:
                if (file.isFile()) {
                    String name = file.getName();
                    name.getClass();
                    if (w.x(name, "log_", false)) {
                        String name2 = file.getName();
                        name2.getClass();
                        if (w.r(name2, ".txt", false)) {
                        }
                    }
                }
                break;
            default:
                if (file.isFile()) {
                    String name3 = file.getName();
                    name3.getClass();
                    if (w.x(name3, "log_", false)) {
                        String name4 = file.getName();
                        name4.getClass();
                        if (w.r(name4, ".txt", false)) {
                        }
                    }
                }
                break;
        }
        return false;
    }
}
