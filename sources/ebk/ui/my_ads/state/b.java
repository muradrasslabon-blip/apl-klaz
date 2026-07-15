package ebk.ui.my_ads.state;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final class b {
    public final ebk.data.entities.models.payment.w a;
    public final String b;
    public final String c;
    public final String d;

    public b(ebk.data.entities.models.payment.w wVar, String str, String str2, String str3) {
        wVar.getClass();
        str.getClass();
        str2.getClass();
        str3.getClass();
        this.a = wVar;
        this.b = str;
        this.c = str2;
        this.d = str3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return this.a == bVar.a && kotlin.jvm.internal.n.d(this.b, bVar.b) && kotlin.jvm.internal.n.d(this.c, bVar.c) && kotlin.jvm.internal.n.d(this.d, bVar.d);
    }

    public final int hashCode() {
        return this.d.hashCode() + androidx.camera.camera2.pipe.g1.c(androidx.camera.camera2.pipe.g1.c(this.a.hashCode() * 31, 31, this.b), 31, this.c);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Dac7BannerViewState(status=");
        sb.append(this.a);
        sb.append(", dataFormUrl=");
        sb.append(this.b);
        sb.append(", title=");
        return androidx.compose.material.c.l(sb, this.c, ", message=", this.d, ")");
    }
}
