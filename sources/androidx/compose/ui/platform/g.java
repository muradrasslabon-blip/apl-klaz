package androidx.compose.ui.platform;

import android.content.ClipData;
import android.content.ClipboardManager;
import android.os.Build;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class g implements f1 {
    public final h a;

    public g(h hVar) {
        this.a = hVar;
    }

    public final void a(d1 d1Var) {
        ClipboardManager clipboardManager = this.a.a;
        if (d1Var != null) {
            clipboardManager.setPrimaryClip(d1Var.a);
        } else if (Build.VERSION.SDK_INT >= 28) {
            w0.a(clipboardManager);
        } else {
            clipboardManager.setPrimaryClip(ClipData.newPlainText("", ""));
        }
    }
}
