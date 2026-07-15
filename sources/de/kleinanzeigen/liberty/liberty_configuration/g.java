package de.kleinanzeigen.liberty.liberty_configuration;

import androidx.appcompat.app.s;
import androidx.camera.camera2.pipe.g1;
import java.util.List;
import kotlin.jvm.internal.n;
import kotlinx.serialization.internal.z0;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
@kotlinx.serialization.g
public final class g {
    public static final f Companion = new f();
    public static final kotlin.h[] i;
    public final String a;
    public final String b;
    public final String c;
    public final String d;
    public final String e;
    public final List f;
    public final List g;
    public final List h;

    static {
        kotlin.k kVar = kotlin.k.PUBLICATION;
        i = new kotlin.h[]{null, null, null, null, null, kotlin.j.e(kVar, new a(1)), null, kotlin.j.e(kVar, new a(2))};
    }

    public /* synthetic */ g(int i2, String str, String str2, String str3, String str4, String str5, List list, List list2, List list3) {
        if (255 != (i2 & 255)) {
            z0.j(i2, 255, e.a.getDescriptor());
            throw null;
        }
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = str4;
        this.e = str5;
        this.f = list;
        this.g = list2;
        this.h = list3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof g)) {
            return false;
        }
        g gVar = (g) obj;
        return n.d(this.a, gVar.a) && n.d(this.b, gVar.b) && n.d(this.c, gVar.c) && n.d(this.d, gVar.d) && n.d(this.e, gVar.e) && n.d(this.f, gVar.f) && n.d(this.g, gVar.g) && n.d(this.h, gVar.h);
    }

    public final int hashCode() {
        return this.h.hashCode() + s.d(s.d(g1.c(g1.c(g1.c(g1.c(this.a.hashCode() * 31, 31, this.b), 31, this.c), 31, this.d), 31, this.e), 31, this.f), 31, this.g);
    }

    public final String toString() {
        StringBuilder sbW = g1.w("LibertyRemoteConfiguration(uuid=", this.a, ", versionUuid=", this.b, ", dynamicConditionExpression=");
        androidx.compose.material.c.A(sbW, this.c, ", platform=", this.d, ", groupName=");
        androidx.room.coroutines.f.y(this.e, ", categorySettings=", ", sponsoredAdSettings=", sbW, this.f);
        sbW.append(this.g);
        sbW.append(", pageSettings=");
        sbW.append(this.h);
        sbW.append(")");
        return sbW.toString();
    }
}
