package androidx.camera.video.internal;

import androidx.camera.core.impl.e1;
import androidx.camera.core.impl.h;
import androidx.camera.core.impl.j;
import com.braze.models.r;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class a implements e1 {
    public final int a;
    public final int b;
    public final List c;
    public final List d;
    public final h e;
    public final j f;

    public a(int i, int i2, List list, List list2, h hVar, j jVar) {
        this.a = i;
        this.b = i2;
        if (list == null) {
            r.c("Null audioProfiles");
            throw null;
        }
        this.c = list;
        if (list2 == null) {
            r.c("Null videoProfiles");
            throw null;
        }
        this.d = list2;
        this.e = hVar;
        if (jVar != null) {
            this.f = jVar;
        } else {
            r.c("Null defaultVideoProfile");
            throw null;
        }
    }

    @Override // androidx.camera.core.impl.e1
    public final int a() {
        return this.a;
    }

    @Override // androidx.camera.core.impl.e1
    public final List b() {
        return this.d;
    }

    @Override // androidx.camera.core.impl.e1
    public final int c() {
        return this.b;
    }

    @Override // androidx.camera.core.impl.e1
    public final List d() {
        return this.c;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof a) {
            a aVar = (a) obj;
            if (this.a == aVar.a && this.b == aVar.b && this.c.equals(aVar.c) && this.d.equals(aVar.d)) {
                h hVar = aVar.e;
                h hVar2 = this.e;
                if (hVar2 != null ? hVar2.equals(hVar) : hVar == null) {
                    if (this.f.equals(aVar.f)) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public final int hashCode() {
        int iHashCode = (((((((this.a ^ 1000003) * 1000003) ^ this.b) * 1000003) ^ this.c.hashCode()) * 1000003) ^ this.d.hashCode()) * 1000003;
        h hVar = this.e;
        return this.f.hashCode() ^ ((iHashCode ^ (hVar == null ? 0 : hVar.hashCode())) * 1000003);
    }

    public final String toString() {
        return "VideoValidatedEncoderProfilesProxy{defaultDurationSeconds=" + this.a + ", recommendedFileFormat=" + this.b + ", audioProfiles=" + this.c + ", videoProfiles=" + this.d + ", defaultAudioProfile=" + this.e + ", defaultVideoProfile=" + this.f + "}";
    }
}
