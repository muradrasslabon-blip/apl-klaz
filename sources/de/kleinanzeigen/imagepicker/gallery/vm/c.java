package de.kleinanzeigen.imagepicker.gallery.vm;

import androidx.appcompat.app.s;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final class c {
    public final List a;
    public final List b;
    public final boolean c;
    public final String d;
    public final Set e;
    public final boolean f;
    public final boolean g;

    public c(List list, List list2, boolean z, String str, Set set, boolean z2, boolean z3) {
        list.getClass();
        list2.getClass();
        set.getClass();
        this.a = list;
        this.b = list2;
        this.c = z;
        this.d = str;
        this.e = set;
        this.f = z2;
        this.g = z3;
    }

    public static c a(c cVar, ArrayList arrayList, ArrayList arrayList2, boolean z, String str, Set set, boolean z2, boolean z3, int i) {
        List list = arrayList;
        if ((i & 1) != 0) {
            list = cVar.a;
        }
        List list2 = list;
        List list3 = arrayList2;
        if ((i & 2) != 0) {
            list3 = cVar.b;
        }
        List list4 = list3;
        if ((i & 4) != 0) {
            z = cVar.c;
        }
        boolean z4 = z;
        if ((i & 8) != 0) {
            str = cVar.d;
        }
        String str2 = str;
        if ((i & 16) != 0) {
            set = cVar.e;
        }
        Set set2 = set;
        if ((i & 32) != 0) {
            z2 = cVar.f;
        }
        boolean z5 = z2;
        if ((i & 64) != 0) {
            z3 = cVar.g;
        }
        cVar.getClass();
        list2.getClass();
        list4.getClass();
        set2.getClass();
        return new c(list2, list4, z4, str2, set2, z5, z3);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return kotlin.jvm.internal.n.d(this.a, cVar.a) && kotlin.jvm.internal.n.d(this.b, cVar.b) && this.c == cVar.c && kotlin.jvm.internal.n.d(this.d, cVar.d) && kotlin.jvm.internal.n.d(this.e, cVar.e) && this.f == cVar.f && this.g == cVar.g;
    }

    public final int hashCode() {
        int iE = s.e(s.d(this.a.hashCode() * 31, 31, this.b), 31, this.c);
        String str = this.d;
        return Boolean.hashCode(this.g) + s.e(s.g(this.e, (iE + (str == null ? 0 : str.hashCode())) * 31, 31), 31, this.f);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("GalleryState(galleryImages=");
        sb.append(this.a);
        sb.append(", selectedImages=");
        sb.append(this.b);
        sb.append(", isFoldersShown=");
        com.adyen.checkout.components.core.internal.data.model.i.v(", selectedFolder=", this.d, ", grantedPermissions=", sb, this.c);
        sb.append(this.e);
        sb.append(", isCameraActivity=");
        sb.append(this.f);
        sb.append(", isForcedPermissionRequest=");
        return s.y(sb, this.g, ")");
    }
}
