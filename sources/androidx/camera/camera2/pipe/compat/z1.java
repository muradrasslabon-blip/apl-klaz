package androidx.camera.camera2.pipe.compat;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class z1 extends y1 {
    public final String a;
    public final v2 b;
    public final Integer c;
    public final androidx.camera.camera2.pipe.core.e d;
    public final Throwable e;
    public final androidx.camera.camera2.pipe.core.e f;
    public final androidx.camera.camera2.pipe.core.e g;
    public final androidx.camera.camera2.pipe.core.e h;
    public final androidx.camera.camera2.pipe.j i;

    public z1(String str, v2 v2Var, Integer num, androidx.camera.camera2.pipe.core.e eVar, Throwable th, androidx.camera.camera2.pipe.core.e eVar2, androidx.camera.camera2.pipe.core.e eVar3, androidx.camera.camera2.pipe.core.e eVar4, androidx.camera.camera2.pipe.j jVar) {
        str.getClass();
        v2Var.getClass();
        this.a = str;
        this.b = v2Var;
        this.c = num;
        this.d = eVar;
        this.e = th;
        this.f = eVar2;
        this.g = eVar3;
        this.h = eVar4;
        this.i = jVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof z1)) {
            return false;
        }
        z1 z1Var = (z1) obj;
        return kotlin.jvm.internal.n.d(this.a, z1Var.a) && this.b == z1Var.b && kotlin.jvm.internal.n.d(this.c, z1Var.c) && kotlin.jvm.internal.n.d(this.d, z1Var.d) && kotlin.jvm.internal.n.d(this.e, z1Var.e) && kotlin.jvm.internal.n.d(this.f, z1Var.f) && kotlin.jvm.internal.n.d(this.g, z1Var.g) && kotlin.jvm.internal.n.d(this.h, z1Var.h) && kotlin.jvm.internal.n.d(this.i, z1Var.i);
    }

    public final int hashCode() {
        int iHashCode = (this.b.hashCode() + (this.a.hashCode() * 31)) * 31;
        Integer num = this.c;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        androidx.camera.camera2.pipe.core.e eVar = this.d;
        int iHashCode3 = (iHashCode2 + (eVar == null ? 0 : Long.hashCode(eVar.a))) * 31;
        Throwable th = this.e;
        int iHashCode4 = (iHashCode3 + (th == null ? 0 : th.hashCode())) * 31;
        androidx.camera.camera2.pipe.core.e eVar2 = this.f;
        int iHashCode5 = (iHashCode4 + (eVar2 == null ? 0 : Long.hashCode(eVar2.a))) * 31;
        androidx.camera.camera2.pipe.core.e eVar3 = this.g;
        int iHashCode6 = (iHashCode5 + (eVar3 == null ? 0 : Long.hashCode(eVar3.a))) * 31;
        androidx.camera.camera2.pipe.core.e eVar4 = this.h;
        int iHashCode7 = (iHashCode6 + (eVar4 == null ? 0 : Long.hashCode(eVar4.a))) * 31;
        androidx.camera.camera2.pipe.j jVar = this.i;
        return iHashCode7 + (jVar != null ? Integer.hashCode(jVar.a) : 0);
    }

    public final String toString() {
        return "CameraStateClosed(cameraId=" + ((Object) androidx.camera.camera2.pipe.r.b(this.a)) + ", cameraClosedReason=" + this.b + ", cameraRetryCount=" + this.c + ", cameraRetryDurationNs=" + this.d + ", cameraException=" + this.e + ", cameraOpenDurationNs=" + this.f + ", cameraActiveDurationNs=" + this.g + ", cameraClosingDurationNs=" + this.h + ", cameraErrorCode=" + this.i + ')';
    }
}
