package androidx.camera.camera2.pipe;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class r {
    public final String a;

    public /* synthetic */ r(String str) {
        this.a = str;
    }

    public static void a(String str) {
        str.getClass();
        if (kotlin.text.x.K(str)) {
            com.google.gson.internal.b.n("CameraId cannot be null or blank!");
        }
    }

    public static String b(String str) {
        return androidx.appcompat.app.s.r("CameraId-", str);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof r) {
            return kotlin.jvm.internal.n.d(this.a, ((r) obj).a);
        }
        return false;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return b(this.a);
    }
}
