package androidx.camera.core;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class d {
    public final r a;
    public final e b;

    public d(r rVar, e eVar) {
        if (rVar == null) {
            com.braze.models.r.c("Null type");
            throw null;
        }
        this.a = rVar;
        this.b = eVar;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        if (!this.a.equals(dVar.a)) {
            return false;
        }
        e eVar = dVar.b;
        e eVar2 = this.b;
        return eVar2 == null ? eVar == null : eVar2.equals(eVar);
    }

    public final int hashCode() {
        int iHashCode = (this.a.hashCode() ^ 1000003) * 1000003;
        e eVar = this.b;
        return (eVar == null ? 0 : eVar.hashCode()) ^ iHashCode;
    }

    public final String toString() {
        return "CameraState{type=" + this.a + ", error=" + this.b + "}";
    }
}
