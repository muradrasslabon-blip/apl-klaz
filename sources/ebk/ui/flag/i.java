package ebk.ui.flag;

import ebk.core.tracking.meridian.tracking_models.MeridianAdTrackingData;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final class i {
    public final ebk.core.tracking.meridian.constants.f a;
    public final ebk.core.tracking.meridian.constants.b b;
    public final ebk.core.tracking.meridian.constants.b c;
    public final ebk.core.tracking.meridian.constants.b d;
    public final ebk.core.tracking.meridian.constants.b e;
    public final ebk.core.tracking.meridian.constants.b f;
    public final MeridianAdTrackingData g;

    public i(ebk.core.tracking.meridian.constants.f fVar, ebk.core.tracking.meridian.constants.b bVar, ebk.core.tracking.meridian.constants.b bVar2, ebk.core.tracking.meridian.constants.b bVar3, ebk.core.tracking.meridian.constants.b bVar4, ebk.core.tracking.meridian.constants.b bVar5, MeridianAdTrackingData meridianAdTrackingData) {
        fVar.getClass();
        bVar.getClass();
        bVar2.getClass();
        bVar3.getClass();
        bVar4.getClass();
        bVar5.getClass();
        this.a = fVar;
        this.b = bVar;
        this.c = bVar2;
        this.d = bVar3;
        this.e = bVar4;
        this.f = bVar5;
        this.g = meridianAdTrackingData;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof i)) {
            return false;
        }
        i iVar = (i) obj;
        return this.a == iVar.a && this.b == iVar.b && this.c == iVar.c && this.d == iVar.d && this.e == iVar.e && this.f == iVar.f && kotlin.jvm.internal.n.d(this.g, iVar.g);
    }

    public final int hashCode() {
        int iHashCode = (((this.f.hashCode() + ((this.e.hashCode() + ((this.d.hashCode() + ((this.c.hashCode() + ((this.b.hashCode() + (this.a.hashCode() * 31)) * 31)) * 31)) * 31)) * 31)) * 31) - 669436514) * 31;
        MeridianAdTrackingData meridianAdTrackingData = this.g;
        return iHashCode + (meridianAdTrackingData == null ? 0 : meridianAdTrackingData.hashCode());
    }

    public final String toString() {
        return "FlagTrackingData(screenViewName=" + this.a + ", eventNameBegin=" + this.b + ", eventNameAttempt=" + this.c + ", eventNameCancel=" + this.d + ", eventNameFail=" + this.e + ", eventNameSuccess=" + this.f + ", labelParamPrefix=reasonId=, adTrackingData=" + this.g + ")";
    }
}
