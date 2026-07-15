package androidx.camera.video.internal.config;

import androidx.appcompat.app.s;
import androidx.camera.core.impl.j;
import kotlin.jvm.internal.n;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class g {
    public final String a;
    public final j b;

    public g(String str, j jVar) {
        this.a = str;
        this.b = jVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof g)) {
            return false;
        }
        g gVar = (g) obj;
        return this.a.equals(gVar.a) && n.d(this.b, gVar.b);
    }

    public final int hashCode() {
        int iC = s.c(-1, this.a.hashCode() * 31, 31);
        j jVar = this.b;
        return iC + (jVar == null ? 0 : jVar.hashCode());
    }

    public final String toString() {
        return "VideoMimeInfo(mimeType=" + this.a + ", profile=-1, compatibleVideoProfile=" + this.b + ')';
    }
}
