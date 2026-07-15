package ebk.data.entities.models.ad;

import com.google.android.gms.fido.fido2.api.common.UserVerificationMethods;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
@kotlinx.serialization.g
public final class j7 {
    public static final i7 Companion = new i7();
    public final String a;
    public final String b;
    public final String c;
    public final boolean d;
    public final AdViewport e;
    public final String f;
    public final String g;

    public /* synthetic */ j7(int i, String str, String str2, String str3, boolean z, AdViewport adViewport, String str4, String str5) {
        if ((i & 1) == 0) {
            this.a = "";
        } else {
            this.a = str;
        }
        if ((i & 2) == 0) {
            this.b = "";
        } else {
            this.b = str2;
        }
        if ((i & 4) == 0) {
            this.c = "";
        } else {
            this.c = str3;
        }
        if ((i & 8) == 0) {
            this.d = false;
        } else {
            this.d = z;
        }
        if ((i & 16) == 0) {
            this.e = null;
        } else {
            this.e = adViewport;
        }
        if ((i & 32) == 0) {
            this.f = null;
        } else {
            this.f = str4;
        }
        if ((i & 64) == 0) {
            this.g = androidx.room.coroutines.f.k();
        } else {
            this.g = str5;
        }
    }

    public static j7 a(j7 j7Var, String str, String str2, String str3, String str4, int i) {
        if ((i & 1) != 0) {
            str = j7Var.a;
        }
        String str5 = str;
        if ((i & 2) != 0) {
            str2 = j7Var.b;
        }
        String str6 = str2;
        if ((i & 4) != 0) {
            str3 = j7Var.c;
        }
        String str7 = str3;
        boolean z = j7Var.d;
        AdViewport adViewport = j7Var.e;
        String str8 = j7Var.f;
        j7Var.getClass();
        if ((i & UserVerificationMethods.USER_VERIFY_PATTERN) != 0) {
            str4 = j7Var.g;
        }
        String str9 = str4;
        j7Var.getClass();
        str5.getClass();
        str6.getClass();
        str7.getClass();
        str9.getClass();
        return new j7(str5, str6, str7, z, adViewport, str8, str9);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof j7)) {
            return false;
        }
        j7 j7Var = (j7) obj;
        return kotlin.jvm.internal.n.d(this.a, j7Var.a) && kotlin.jvm.internal.n.d(this.b, j7Var.b) && kotlin.jvm.internal.n.d(this.c, j7Var.c) && this.d == j7Var.d && kotlin.jvm.internal.n.d(this.e, j7Var.e) && kotlin.jvm.internal.n.d(this.f, j7Var.f) && kotlin.jvm.internal.n.d(this.g, j7Var.g);
    }

    public final int hashCode() {
        int iE = androidx.appcompat.app.s.e(androidx.camera.camera2.pipe.g1.c(androidx.camera.camera2.pipe.g1.c(this.a.hashCode() * 31, 31, this.b), 31, this.c), 31, this.d);
        AdViewport adViewport = this.e;
        int iHashCode = (iE + (adViewport == null ? 0 : adViewport.hashCode())) * 31;
        String str = this.f;
        return this.g.hashCode() + androidx.appcompat.app.s.e((iHashCode + (str == null ? 0 : str.hashCode())) * 31, 31, false);
    }

    public final String toString() {
        StringBuilder sbW = androidx.camera.camera2.pipe.g1.w("PostAdImage(storagePath=", this.a, ", originalPath=", this.b, ", url=");
        androidx.room.coroutines.f.z(this.c, ", isLibraryImage=", ", viewport=", sbW, this.d);
        sbW.append(this.e);
        sbW.append(", title=");
        sbW.append(this.f);
        sbW.append(", userReOrderedImages=false, id=");
        return androidx.camera.camera2.adapter.b0.d(this.g, ")", sbW);
    }

    public j7(String str, String str2, String str3, boolean z, AdViewport adViewport, String str4, String str5) {
        androidx.room.coroutines.f.x(str, str2, str3);
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = z;
        this.e = adViewport;
        this.f = str4;
        this.g = str5;
    }

    public /* synthetic */ j7(String str, String str2, String str3, boolean z, AdViewport adViewport, String str4, int i) {
        this((i & 1) != 0 ? "" : str, (i & 2) != 0 ? "" : str2, (i & 4) != 0 ? "" : str3, (i & 8) != 0 ? false : z, (i & 16) != 0 ? null : adViewport, (i & 32) != 0 ? null : str4, androidx.room.coroutines.f.k());
    }
}
