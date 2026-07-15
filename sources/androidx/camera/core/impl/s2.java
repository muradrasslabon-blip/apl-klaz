package androidx.camera.core.impl;

import com.google.android.gms.fido.fido2.api.common.UserVerificationMethods;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class s2 {
    public static final m2 e = m2.DEFAULT;
    public static final o2[] f = {o2.S720P_16_9, o2.S1080P_4_3, o2.S1080P_16_9, o2.S1440P_16_9, o2.UHD, o2.X_VGA};
    public static final Map g;
    public static final LinkedHashMap h;
    public final q2 a;
    public final o2 b;
    public final m2 c;
    public final int d;

    static {
        Map mapD = kotlin.collections.p0.d(new kotlin.m(q2.YUV, 35), new kotlin.m(q2.JPEG, Integer.valueOf(UserVerificationMethods.USER_VERIFY_HANDPRINT)), new kotlin.m(q2.JPEG_R, 4101), new kotlin.m(q2.RAW, 32), new kotlin.m(q2.PRIV, 34));
        g = mapD;
        Set<Map.Entry> setEntrySet = mapD.entrySet();
        int iA = kotlin.collections.o0.a(kotlin.collections.x.o(setEntrySet, 10));
        if (iA < 16) {
            iA = 16;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(iA);
        for (Map.Entry entry : setEntrySet) {
            linkedHashMap.put(Integer.valueOf(((Number) entry.getValue()).intValue()), (q2) entry.getKey());
        }
        h = linkedHashMap;
    }

    public s2(q2 q2Var, o2 o2Var, m2 m2Var) {
        q2Var.getClass();
        o2Var.getClass();
        m2Var.getClass();
        this.a = q2Var;
        this.b = o2Var;
        this.c = m2Var;
        Integer num = (Integer) g.get(q2Var);
        this.d = num != null ? num.intValue() : 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof s2)) {
            return false;
        }
        s2 s2Var = (s2) obj;
        return this.a == s2Var.a && this.b == s2Var.b && this.c == s2Var.c;
    }

    public final int hashCode() {
        return this.c.hashCode() + ((this.b.hashCode() + (this.a.hashCode() * 31)) * 31);
    }

    public final String toString() {
        return "SurfaceConfig(configType=" + this.a + ", configSize=" + this.b + ", streamUseCase=" + this.c + ')';
    }
}
