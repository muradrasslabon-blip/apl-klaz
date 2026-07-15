package ebk.data.entities.models.payment;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
@kotlinx.serialization.g
public final class z {
    public static final y Companion = new y();
    public static final kotlin.h[] d = {kotlin.j.e(kotlin.k.PUBLICATION, new ebk.data.entities.models.multiple_startpage.g(6)), null, null};
    public final w a;
    public final String b;
    public final v c;

    public /* synthetic */ z(int i, w wVar, String str, v vVar) {
        this.a = (i & 1) == 0 ? w.NOT_AFFECTED : wVar;
        if ((i & 2) == 0) {
            this.b = "";
        } else {
            this.b = str;
        }
        if ((i & 4) == 0) {
            this.c = new v();
        } else {
            this.c = vVar;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof z)) {
            return false;
        }
        z zVar = (z) obj;
        return this.a == zVar.a && kotlin.jvm.internal.n.d(this.b, zVar.b) && kotlin.jvm.internal.n.d(this.c, zVar.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + androidx.camera.camera2.pipe.g1.c(this.a.hashCode() * 31, 31, this.b);
    }

    public final String toString() {
        return "Dac7StatusResponse(status=" + this.a + ", dataFormUrl=" + this.b + ", dac7BannerMessage=" + this.c + ")";
    }
}
