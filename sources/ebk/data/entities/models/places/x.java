package ebk.data.entities.models.places;

import androidx.camera.camera2.adapter.b0;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
@kotlinx.serialization.g
public final class x {
    public static final w Companion = new w();
    public final u a;
    public final Boolean b;
    public final String c;
    public final Long d;
    public final String e;

    public /* synthetic */ x(int i, u uVar, Boolean bool, String str, Long l) {
        if ((i & 1) == 0) {
            this.a = null;
        } else {
            this.a = uVar;
        }
        if ((i & 2) == 0) {
            this.b = null;
        } else {
            this.b = bool;
        }
        if ((i & 4) == 0) {
            this.c = null;
        } else {
            this.c = str;
        }
        if ((i & 8) == 0) {
            this.d = null;
        } else {
            this.d = l;
        }
        this.e = "";
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof x)) {
            return false;
        }
        x xVar = (x) obj;
        return kotlin.jvm.internal.n.d(this.a, xVar.a) && kotlin.jvm.internal.n.d(this.b, xVar.b) && kotlin.jvm.internal.n.d(this.c, xVar.c) && kotlin.jvm.internal.n.d(this.d, xVar.d) && kotlin.jvm.internal.n.d(this.e, xVar.e);
    }

    public final int hashCode() {
        u uVar = this.a;
        int iHashCode = (uVar == null ? 0 : uVar.hashCode()) * 31;
        Boolean bool = this.b;
        int iHashCode2 = (iHashCode + (bool == null ? 0 : bool.hashCode())) * 31;
        String str = this.c;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        Long l = this.d;
        return this.e.hashCode() + ((iHashCode3 + (l != null ? l.hashCode() : 0)) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ResolveAddressData(coordinates=");
        sb.append(this.a);
        sb.append(", includingHouseNumber=");
        sb.append(this.b);
        sb.append(", postalCode=");
        sb.append(this.c);
        sb.append(", locationId=");
        sb.append(this.d);
        sb.append(", selectedStreet=");
        return b0.d(this.e, ")", sb);
    }

    public x(u uVar, Boolean bool, String str, Long l, String str2) {
        str2.getClass();
        this.a = uVar;
        this.b = bool;
        this.c = str;
        this.d = l;
        this.e = str2;
    }
}
