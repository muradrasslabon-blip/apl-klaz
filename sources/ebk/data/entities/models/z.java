package ebk.data.entities.models;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
@kotlinx.serialization.g
public final class z {
    public static final y Companion = new y();
    public final long a;
    public final long b;
    public final String c;
    public final String d;

    public /* synthetic */ z(int i, long j, long j2, String str, String str2) {
        if (7 != (i & 7)) {
            kotlinx.serialization.internal.z0.j(i, 7, x.a.getDescriptor());
            throw null;
        }
        this.a = j;
        this.b = j2;
        this.c = str;
        if ((i & 8) == 0) {
            this.d = "APP";
        } else {
            this.d = str2;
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
        return this.a == zVar.a && this.b == zVar.b && kotlin.jvm.internal.n.d(this.c, zVar.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + androidx.camera.camera2.pipe.g1.a(Long.hashCode(this.a) * 31, 31, this.b);
    }

    public final String toString() {
        StringBuilder sbM = androidx.compose.material.c.m("CallTrackingRequestBody(userId=", ", adId=", this.a);
        sbM.append(this.b);
        sbM.append(", phoneNumber=");
        sbM.append(this.c);
        sbM.append(")");
        return sbM.toString();
    }

    public z(long j, long j2, String str) {
        str.getClass();
        this.a = j;
        this.b = j2;
        this.c = str;
        this.d = "APP";
    }
}
