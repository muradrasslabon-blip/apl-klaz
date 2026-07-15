package ebk.ui.developer_options.configs.state;

import androidx.appcompat.app.s;
import androidx.camera.camera2.pipe.g1;
import kotlin.jvm.internal.n;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final class k implements c {
    public final String a;
    public final String b;
    public final a c;
    public final d d;
    public final boolean e;
    public final boolean f;
    public final boolean g;
    public final String h;
    public final String i;
    public final i j;
    public final boolean k;

    public k(String str, String str2, a aVar, d dVar, boolean z, boolean z2, boolean z3, String str3, String str4, i iVar, boolean z4) {
        str.getClass();
        str2.getClass();
        aVar.getClass();
        dVar.getClass();
        str3.getClass();
        iVar.getClass();
        this.a = str;
        this.b = str2;
        this.c = aVar;
        this.d = dVar;
        this.e = z;
        this.f = z2;
        this.g = z3;
        this.h = str3;
        this.i = str4;
        this.j = iVar;
        this.k = z4;
    }

    @Override // ebk.ui.developer_options.configs.state.c
    public final d a() {
        return this.d;
    }

    @Override // ebk.ui.developer_options.configs.state.c
    public final boolean b() {
        return this.e;
    }

    @Override // ebk.ui.developer_options.configs.state.c
    public final boolean c() {
        return this.g;
    }

    @Override // ebk.ui.developer_options.configs.state.c
    public final boolean d() {
        return this.f;
    }

    @Override // ebk.ui.developer_options.configs.state.c
    public final a e() {
        return this.c;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof k)) {
            return false;
        }
        k kVar = (k) obj;
        return n.d(this.a, kVar.a) && n.d(this.b, kVar.b) && this.c == kVar.c && this.d == kVar.d && this.e == kVar.e && this.f == kVar.f && this.g == kVar.g && n.d(this.h, kVar.h) && n.d(this.i, kVar.i) && this.j == kVar.j && this.k == kVar.k;
    }

    @Override // ebk.ui.developer_options.configs.state.c
    public final String getDescription() {
        return this.b;
    }

    @Override // ebk.ui.developer_options.configs.state.c
    public final String getKey() {
        return this.a;
    }

    public final int hashCode() {
        int iC = g1.c(s.e(s.e(s.e((this.d.hashCode() + ((this.c.hashCode() + g1.c(this.a.hashCode() * 31, 31, this.b)) * 31)) * 31, 31, this.e), 31, this.f), 31, this.g), 31, this.h);
        String str = this.i;
        return Boolean.hashCode(this.k) + ((this.j.hashCode() + ((iC + (str == null ? 0 : str.hashCode())) * 31)) * 31);
    }

    public final String toString() {
        StringBuilder sbW = g1.w("ValueConfigItem(key=", this.a, ", description=", this.b, ", category=");
        sbW.append(this.c);
        sbW.append(", source=");
        sbW.append(this.d);
        sbW.append(", isPinned=");
        com.adyen.checkout.components.core.internal.data.model.i.C(sbW, this.e, ", isOverridden=", this.f, ", showToMigrateTag=");
        com.adyen.checkout.components.core.internal.data.model.i.v(", value=", this.h, ", remoteValue=", sbW, this.g);
        sbW.append(this.i);
        sbW.append(", valueType=");
        sbW.append(this.j);
        sbW.append(", isEditable=");
        return s.y(sbW, this.k, ")");
    }
}
