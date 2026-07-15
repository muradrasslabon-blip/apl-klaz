package androidx.camera.video.internal.utils;

import androidx.camera.core.a0;
import androidx.camera.core.impl.j;
import com.google.android.gms.fido.fido2.api.common.UserVerificationMethods;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public abstract class b {
    public static final HashMap a;
    public static final HashMap b;
    public static final HashMap c;
    public static final HashMap d;
    public static final HashMap e;

    static {
        HashMap map = new HashMap();
        a = map;
        HashMap map2 = new HashMap();
        b = map2;
        HashMap map3 = new HashMap();
        c = map3;
        HashMap map4 = new HashMap();
        d = map4;
        HashMap map5 = new HashMap();
        e = map5;
        map.put(8, new HashSet(Collections.singletonList(8)));
        map.put(10, new HashSet(Collections.singletonList(10)));
        map.put(0, new HashSet(Arrays.asList(8, 10)));
        map2.put(0, new HashSet(Arrays.asList(0, 1, 2, 3, 4)));
        map2.put(1, new HashSet(Collections.singletonList(0)));
        map2.put(2, new HashSet(Arrays.asList(1, 2, 3, 4)));
        map2.put(3, new HashSet(Collections.singletonList(1)));
        map2.put(4, new HashSet(Collections.singletonList(2)));
        map2.put(5, new HashSet(Collections.singletonList(3)));
        map2.put(6, new HashSet(Collections.singletonList(4)));
        map3.put(8, 8);
        map3.put(10, 10);
        map4.put(0, 1);
        map4.put(1, 3);
        map4.put(2, 4);
        map4.put(3, 5);
        map4.put(4, 6);
        HashMap map6 = new HashMap();
        a0 a0Var = a0.d;
        map6.put(a0Var, 1);
        a0 a0Var2 = a0.e;
        map6.put(a0Var2, 2);
        a0 a0Var3 = a0.f;
        map6.put(a0Var3, 4096);
        a0 a0Var4 = a0.g;
        map6.put(a0Var4, 8192);
        HashMap map7 = new HashMap();
        map7.put(a0Var, 1);
        map7.put(a0Var2, 2);
        map7.put(a0Var3, 4096);
        map7.put(a0Var4, 8192);
        HashMap map8 = new HashMap();
        map8.put(a0Var, 1);
        map8.put(a0Var2, 4);
        map8.put(a0Var3, 4096);
        map8.put(a0Var4, 16384);
        HashMap map9 = new HashMap();
        map9.put(a0.h, Integer.valueOf(UserVerificationMethods.USER_VERIFY_HANDPRINT));
        map9.put(a0.i, 512);
        map5.put("video/hevc", map6);
        map5.put("video/av01", map7);
        map5.put("video/x-vnd.on2.vp9", map8);
        map5.put("video/dolby-vision", map9);
    }

    public static boolean a(j jVar, a0 a0Var) {
        int i = jVar.h;
        Set set = (Set) a.get(Integer.valueOf(a0Var.b));
        if (set == null || !set.contains(Integer.valueOf(i))) {
            return false;
        }
        int i2 = jVar.j;
        Set set2 = (Set) b.get(Integer.valueOf(a0Var.a));
        return set2 != null && set2.contains(Integer.valueOf(i2));
    }
}
