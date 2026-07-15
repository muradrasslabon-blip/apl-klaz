package androidx.compose.ui.autofill;

import android.view.autofill.AutofillManager$AutofillCallback;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class l extends AutofillManager$AutofillCallback {
    public static final l a = new l();

    public final void a(a aVar) {
        aVar.c.registerCallback(this);
    }

    public final void b(a aVar) {
        aVar.c.unregisterCallback(this);
    }
}
