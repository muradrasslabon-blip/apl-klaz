package androidx.camera.video;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class i {
    public final String a;
    public final Object b;
    public final int c;
    public final androidx.camera.video.internal.encoder.v d;

    public i(String str, Object obj, int i, androidx.camera.video.internal.encoder.v vVar) {
        obj.getClass();
        vVar.getClass();
        this.a = str;
        this.b = obj;
        this.c = i;
        this.d = vVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof i)) {
            return false;
        }
        i iVar = (i) obj;
        return this.a.equals(iVar.a) && kotlin.jvm.internal.n.d(this.b, iVar.b) && this.c == iVar.c && kotlin.jvm.internal.n.d(this.d, iVar.d);
    }

    public final int hashCode() {
        return this.d.hashCode() + androidx.appcompat.app.s.c(0, androidx.appcompat.app.s.c(this.c, (this.b.hashCode() + (this.a.hashCode() * 31)) * 31, 31), 31);
    }

    public final String toString() {
        return "CacheKey(cameraId=" + this.a + ", cameraConfig=" + this.b + ", videoRecordingType=" + this.c + ", videoCapabilitiesSource=0, videoEncoderInfoFinder=" + this.d + ')';
    }
}
