package androidx.webkit;

import android.content.Context;
import java.io.File;
import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes3.dex */
public final class d {
    public static final String[] b = {"app_webview/", "databases/", "lib/", "shared_prefs/", "code_cache/"};
    public final File a;

    public d(Context context, File file) {
        try {
            this.a = new File(org.chromium.support_lib_boundary.util.a.y(file));
            if (a(context)) {
                return;
            }
            throw new IllegalArgumentException("The given directory \"" + file + "\" doesn't exist under an allowed app internal storage directory");
        } catch (IOException e) {
            throw new IllegalArgumentException("Failed to resolve the canonical path for the given directory: " + file.getPath(), e);
        }
    }

    public final boolean a(Context context) {
        String strY = org.chromium.support_lib_boundary.util.a.y(this.a);
        String strY2 = org.chromium.support_lib_boundary.util.a.y(context.getCacheDir());
        String strY3 = org.chromium.support_lib_boundary.util.a.y(context.getDataDir());
        if ((strY.startsWith(strY2) || strY.startsWith(strY3)) && !strY.equals(strY2) && !strY.equals(strY3)) {
            for (int i = 0; i < 5; i++) {
                if (!strY.startsWith(strY3 + b[i])) {
                }
            }
            return true;
        }
        return false;
    }
}
