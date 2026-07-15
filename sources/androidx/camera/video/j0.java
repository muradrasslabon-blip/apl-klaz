package androidx.camera.video;

import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class j0 {
    public static final /* synthetic */ int d = 0;
    public final p a;
    public final int b;
    public final String c;

    static {
        p pVar = p.c;
        pVar.getClass();
        new j0(pVar, -1, "video/*");
    }

    public j0(p pVar, int i, String str) {
        pVar.getClass();
        str.getClass();
        this.a = pVar;
        this.b = i;
        this.c = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof j0)) {
            return false;
        }
        j0 j0Var = (j0) obj;
        return kotlin.jvm.internal.n.d(this.a, j0Var.a) && this.b == j0Var.b && kotlin.jvm.internal.n.d(this.c, j0Var.c);
    }

    public final int hashCode() {
        return Objects.hash(this.a, 0, 0, Integer.valueOf(this.b), this.c);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("VideoSpec{qualitySelector=");
        sb.append(this.a);
        sb.append(", encodeFrameRate=0, bitrate=0, aspectRatio=");
        sb.append(this.b);
        sb.append(", mimeType=");
        return androidx.appcompat.app.s.v(sb, this.c, '}');
    }
}
