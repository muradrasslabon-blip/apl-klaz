package kotlinx.serialization.json;

import kotlinx.serialization.json.internal.j0;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
public final class u extends f0 {
    public final boolean a;
    public final kotlinx.serialization.descriptors.e b;
    public final String c;

    public u(Object obj, boolean z, kotlinx.serialization.descriptors.e eVar) {
        obj.getClass();
        this.a = z;
        this.b = eVar;
        this.c = obj.toString();
        if (eVar == null || eVar.isInline()) {
            return;
        }
        com.google.gson.internal.b.n("Failed requirement.");
        throw null;
    }

    @Override // kotlinx.serialization.json.f0
    public final String b() {
        return this.c;
    }

    @Override // kotlinx.serialization.json.f0
    public final boolean c() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || u.class != obj.getClass()) {
            return false;
        }
        u uVar = (u) obj;
        return this.a == uVar.a && kotlin.jvm.internal.n.d(this.c, uVar.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + (Boolean.hashCode(this.a) * 31);
    }

    @Override // kotlinx.serialization.json.f0
    public final String toString() {
        boolean z = this.a;
        String str = this.c;
        if (!z) {
            return str;
        }
        StringBuilder sb = new StringBuilder();
        j0.a(str, sb);
        return sb.toString();
    }
}
