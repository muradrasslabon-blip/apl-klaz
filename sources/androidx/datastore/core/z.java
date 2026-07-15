package androidx.datastore.core;

import com.braze.support.BrazeFileUtils;
import com.braze.support.BrazeImageUtils;
import java.io.File;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class z implements Function0 {
    public final /* synthetic */ int a;
    public final /* synthetic */ File b;

    public /* synthetic */ z(File file, int i) {
        this.a = i;
        this.b = file;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i = this.a;
        File file = this.b;
        switch (i) {
            case 0:
                synchronized (a0.e) {
                    a0.d.remove(file.getAbsolutePath());
                }
                return kotlin.c0.a;
            case 1:
                return BrazeFileUtils.deleteFileOrDirectory$lambda$0(file);
            case 2:
                return BrazeImageUtils.getLocalBitmap$lambda$10(file);
            default:
                return com.braze.triggers.managers.a.b(file);
        }
    }
}
