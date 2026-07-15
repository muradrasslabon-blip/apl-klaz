package androidx.fragment.app;

import android.content.DialogInterface;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class s implements DialogInterface.OnDismissListener {
    public final /* synthetic */ v a;

    public s(v vVar) {
        this.a = vVar;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        v vVar = this.a;
        if (vVar.mDialog != null) {
            vVar.onDismiss(vVar.mDialog);
        }
    }
}
