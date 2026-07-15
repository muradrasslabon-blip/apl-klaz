package androidx.core.view.inputmethod;

import android.content.ClipDescription;
import android.net.Uri;
import android.view.inputmethod.InputContentInfo;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class h implements i {
    public final InputContentInfo a;

    public h(Uri uri, ClipDescription clipDescription, Uri uri2) {
        this.a = new InputContentInfo(uri, clipDescription, uri2);
    }

    @Override // androidx.core.view.inputmethod.i
    public final Object c() {
        return this.a;
    }

    @Override // androidx.core.view.inputmethod.i
    public final Uri f() {
        return this.a.getContentUri();
    }

    @Override // androidx.core.view.inputmethod.i
    public final ClipDescription getDescription() {
        return this.a.getDescription();
    }

    @Override // androidx.core.view.inputmethod.i
    public final void h() {
        this.a.requestPermission();
    }

    @Override // androidx.core.view.inputmethod.i
    public final Uri i() {
        return this.a.getLinkUri();
    }

    public h(Object obj) {
        this.a = (InputContentInfo) obj;
    }
}
