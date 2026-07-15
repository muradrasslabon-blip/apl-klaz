package androidx.camera.video;

import android.util.Size;
import com.amazon.device.ads.DtbConstants;
import com.facebook.ads.AdError;
import ebk.data.entities.models.search.SavedSearch;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class d {
    public static final d e;
    public static final d f;
    public static final d g;
    public static final d h;
    public static final d i;
    public static final d j;
    public static final d k;
    public static final HashSet l;
    public static final List m;
    public final int a;
    public final int b;
    public final String c;
    public final List d;

    static {
        d dVar = new d(Collections.unmodifiableList(Arrays.asList(new Size(720, DtbConstants.DEFAULT_PLAYER_HEIGHT), new Size(640, DtbConstants.DEFAULT_PLAYER_HEIGHT))), 4, "SD", AdError.CACHE_ERROR_CODE);
        e = dVar;
        d dVar2 = new d(Collections.singletonList(new Size(1280, 720)), 5, "HD", AdError.INTERNAL_ERROR_2003);
        f = dVar2;
        d dVar3 = new d(Collections.singletonList(new Size(1920, 1080)), 6, "FHD", AdError.INTERNAL_ERROR_2004);
        g = dVar3;
        d dVar4 = new d(Collections.singletonList(new Size(3840, 2160)), 8, "UHD", 2005);
        h = dVar4;
        List list = Collections.EMPTY_LIST;
        d dVar5 = new d(list, 0, "LOWEST", AdError.SERVER_ERROR_CODE);
        i = dVar5;
        d dVar6 = new d(list, 1, "HIGHEST", AdError.INTERNAL_ERROR_CODE);
        j = dVar6;
        k = new d(list, -1, SavedSearch.PUSH_TARGET_NONE, -1);
        l = new HashSet(Arrays.asList(dVar5, dVar6, dVar, dVar2, dVar3, dVar4));
        m = Arrays.asList(dVar4, dVar3, dVar2, dVar);
    }

    public d(List list, int i2, String str, int i3) {
        this.a = i2;
        this.b = i3;
        this.c = str;
        if (list != null) {
            this.d = list;
        } else {
            com.braze.models.r.c("Null typicalSizes");
            throw null;
        }
    }

    public final int a(int i2) {
        if (i2 == 1) {
            return this.a;
        }
        if (i2 == 2) {
            return this.b;
        }
        okhttp3.internal.f.f(androidx.appcompat.app.s.l(i2, "Unknown quality source: "));
        return 0;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        return this.a == dVar.a && this.b == dVar.b && this.c.equals(dVar.c) && this.d.equals(dVar.d);
    }

    public final int hashCode() {
        return this.d.hashCode() ^ ((((((this.a ^ 1000003) * 1000003) ^ this.b) * 1000003) ^ this.c.hashCode()) * 1000003);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ConstantQuality{value=");
        sb.append(this.a);
        sb.append(", highSpeedValue=");
        sb.append(this.b);
        sb.append(", name=");
        sb.append(this.c);
        sb.append(", typicalSizes=");
        return androidx.appcompat.app.s.w(sb, this.d, "}");
    }
}
