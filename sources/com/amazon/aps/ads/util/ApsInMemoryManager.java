package com.amazon.aps.ads.util;

import com.google.android.gms.maps.model.BitmapDescriptorFactory;
import java.util.HashMap;
import java.util.Set;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.b;
import kotlin.jvm.internal.g;
import kotlin.jvm.internal.l;
import kotlin.jvm.internal.m0;
import kotlin.jvm.internal.n;
import kotlin.jvm.internal.q;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class ApsInMemoryManager {
    public static final Companion Companion = new Companion(null);
    public static final ApsInMemoryManager INSTANCE = new ApsInMemoryManager();
    private final HashMap<String, Object> map = new HashMap<>();

    private ApsInMemoryManager() {
    }

    public final synchronized boolean contains(String str) {
        str.getClass();
        return this.map.containsKey(str);
    }

    public final synchronized Object get(String str, Class<?> cls) {
        Object obj;
        try {
            str.getClass();
            cls.getClass();
            if (!this.map.containsKey(str) || (obj = this.map.get(str)) == null) {
                return null;
            }
            if (!(obj instanceof Long) || !n.d(Long.TYPE, cls)) {
                if ((!(obj instanceof Float) || !n.d(Float.TYPE, cls)) && ((!(obj instanceof Boolean) || !n.d(Boolean.TYPE, cls)) && ((!(obj instanceof Integer) || !n.d(Integer.TYPE, cls)) && ((!(obj instanceof String) || !String.class.equals(cls)) && !obj.getClass().equals(cls))))) {
                    throw new IllegalArgumentException("Default and storage type are not same");
                }
            }
            return obj;
        } catch (Throwable th) {
            throw th;
        }
    }

    public final <T> Object getOrDefault(String str, Class<T> cls, T t) {
        str.getClass();
        cls.getClass();
        Object obj = get(str, cls);
        return obj == null ? t : obj;
    }

    public final synchronized <T> T getPrefWithDefault(String str, Class<T> cls) {
        str.getClass();
        cls.getClass();
        if (this.map.containsKey(str)) {
            return (T) get(str, cls);
        }
        T t = (T) null;
        if (!cls.isAssignableFrom(String.class) && !cls.isAssignableFrom(Set.class) && !cls.isAssignableFrom(m0.class) && !cls.equals(String.class)) {
            if (cls.isAssignableFrom(Boolean.TYPE) || cls.isAssignableFrom(b.class) || cls.equals(Boolean.class)) {
                t = (T) Boolean.FALSE;
            } else if (cls.isAssignableFrom(Long.TYPE) || cls.isAssignableFrom(q.class) || cls.equals(Long.class)) {
                t = (T) 0L;
            } else if (cls.isAssignableFrom(Integer.TYPE) || cls.isAssignableFrom(l.class) || cls.equals(Integer.class)) {
                t = (T) 0;
            } else if (cls.isAssignableFrom(Float.TYPE) || cls.isAssignableFrom(g.class) || cls.equals(Float.class)) {
                t = (T) Float.valueOf(BitmapDescriptorFactory.HUE_RED);
            }
        }
        return t;
    }

    public final synchronized void putPref(String str, Object obj) {
        str.getClass();
        if (obj != null) {
            this.map.put(str, obj);
        }
    }

    public final synchronized void removePref(String str) {
        str.getClass();
        if (this.map.containsKey(str)) {
            this.map.remove(str);
        }
    }

    public final synchronized void reset() {
        this.map.clear();
    }

    /* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }
}
