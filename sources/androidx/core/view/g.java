package androidx.core.view;

import android.content.ClipData;
import android.view.ContentInfo;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class g {
    public final f a;

    public g(f fVar) {
        this.a = fVar;
    }

    public static g e(ContentInfo contentInfo) {
        return new g(new androidx.compose.ui.scrollcapture.h(contentInfo));
    }

    public ClipData a() {
        return this.a.d();
    }

    public int b() {
        return this.a.f();
    }

    public int c() {
        return this.a.a();
    }

    public ContentInfo d() {
        ContentInfo contentInfoC = this.a.c();
        Objects.requireNonNull(contentInfoC);
        return contentInfoC;
    }

    public String toString() {
        return this.a.toString();
    }
}
