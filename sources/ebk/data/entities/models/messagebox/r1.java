package ebk.data.entities.models.messagebox;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
@kotlinx.serialization.g
public final class r1 {
    public static final q1 Companion = new q1();
    public static final kotlin.h[] l = {null, null, null, null, null, null, null, kotlin.j.e(kotlin.k.PUBLICATION, new a(23)), null, null, null};
    public final String a;
    public final String b;
    public final String c;
    public final String d;
    public final String e;
    public final String f;
    public final int g;
    public final List h;
    public final String i;
    public final String j;
    public final String k;

    public /* synthetic */ r1(int i, String str, String str2, String str3, String str4, String str5, String str6, int i2, List list, String str7, String str8, String str9) {
        if (2047 != (i & 2047)) {
            kotlinx.serialization.internal.z0.j(i, 2047, p1.a.getDescriptor());
            throw null;
        }
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = str4;
        this.e = str5;
        this.f = str6;
        this.g = i2;
        this.h = list;
        this.i = str7;
        this.j = str8;
        this.k = str9;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof r1)) {
            return false;
        }
        r1 r1Var = (r1) obj;
        return kotlin.jvm.internal.n.d(this.a, r1Var.a) && kotlin.jvm.internal.n.d(this.b, r1Var.b) && kotlin.jvm.internal.n.d(this.c, r1Var.c) && kotlin.jvm.internal.n.d(this.d, r1Var.d) && kotlin.jvm.internal.n.d(this.e, r1Var.e) && kotlin.jvm.internal.n.d(this.f, r1Var.f) && this.g == r1Var.g && kotlin.jvm.internal.n.d(this.h, r1Var.h) && kotlin.jvm.internal.n.d(this.i, r1Var.i) && kotlin.jvm.internal.n.d(this.j, r1Var.j) && kotlin.jvm.internal.n.d(this.k, r1Var.k);
    }

    public final int hashCode() {
        return this.k.hashCode() + androidx.camera.camera2.pipe.g1.c(androidx.camera.camera2.pipe.g1.c(androidx.appcompat.app.s.d(androidx.appcompat.app.s.c(this.g, androidx.camera.camera2.pipe.g1.c(androidx.camera.camera2.pipe.g1.c(androidx.camera.camera2.pipe.g1.c(androidx.camera.camera2.pipe.g1.c(androidx.camera.camera2.pipe.g1.c(this.a.hashCode() * 31, 31, this.b), 31, this.c), 31, this.d), 31, this.e), 31, this.f), 31), 31, this.h), 31, this.i), 31, this.j);
    }

    public final String toString() {
        StringBuilder sbW = androidx.camera.camera2.pipe.g1.w("UserInteractionRequest(adId=", this.a, ", adUserId=", this.b, ", adCategoryId=");
        androidx.compose.material.c.A(sbW, this.c, ", adTitle=", this.d, ", sourceUserId=");
        androidx.compose.material.c.A(sbW, this.e, ", targetUserId=", this.f, ", rating=");
        sbW.append(this.g);
        sbW.append(", reasons=");
        sbW.append(this.h);
        sbW.append(", conversationPreviewId=");
        androidx.compose.material.c.A(sbW, this.i, ", conversationSourceUserNickname=", this.j, ", conversationTargetUserNickname=");
        return androidx.camera.camera2.adapter.b0.d(this.k, ")", sbW);
    }

    public r1(String str, String str2, String str3, String str4, String str5, String str6, int i, ArrayList arrayList, String str7, String str8, String str9) {
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = str4;
        this.e = str5;
        this.f = str6;
        this.g = i;
        this.h = arrayList;
        this.i = str7;
        this.j = str8;
        this.k = str9;
    }
}
