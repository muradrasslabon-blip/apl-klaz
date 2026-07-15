package com.microsoft.clarity.models.observers;

import androidx.appcompat.app.s;
import androidx.camera.camera2.pipe.g1;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final class f {
    public final String a;
    public final String b;
    public final int c;

    public f(String str, String str2, int i) {
        this.a = str;
        this.b = str2;
        this.c = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f)) {
            return false;
        }
        f fVar = (f) obj;
        return this.a.equals(fVar.a) && this.b.equals(fVar.b) && this.c == fVar.c;
    }

    public final int hashCode() {
        return Integer.hashCode(this.c) + g1.c(this.a.hashCode() * 31, 31, this.b);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("(name: ");
        sb.append(this.a);
        sb.append(", activity name: ");
        sb.append(this.b);
        sb.append(", activity hash code: ");
        return s.u(sb, this.c, ')');
    }
}
