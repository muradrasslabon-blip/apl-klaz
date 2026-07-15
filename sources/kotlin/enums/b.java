package kotlin.enums;

import androidx.camera.camera2.pipe.g1;
import java.io.Serializable;
import java.util.RandomAccess;
import kotlin.collections.f;
import kotlin.collections.t;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class b extends f implements a, RandomAccess, Serializable {
    public final Enum[] a;

    public b(Enum[] enumArr) {
        enumArr.getClass();
        this.a = enumArr;
    }

    @Override // kotlin.collections.a
    public final int b() {
        return this.a.length;
    }

    @Override // kotlin.collections.a, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        if (!(obj instanceof Enum)) {
            return false;
        }
        Enum r3 = (Enum) obj;
        return ((Enum) t.B(r3.ordinal(), this.a)) == r3;
    }

    @Override // java.util.List
    public final Object get(int i) {
        Enum[] enumArr = this.a;
        int length = enumArr.length;
        if (i >= 0 && i < length) {
            return enumArr[i];
        }
        com.google.gson.internal.b.v(g1.m(i, length, "index: ", ", size: "));
        return null;
    }

    @Override // kotlin.collections.f, java.util.List
    public final int indexOf(Object obj) {
        if (!(obj instanceof Enum)) {
            return -1;
        }
        Enum r3 = (Enum) obj;
        int iOrdinal = r3.ordinal();
        if (((Enum) t.B(iOrdinal, this.a)) == r3) {
            return iOrdinal;
        }
        return -1;
    }

    @Override // kotlin.collections.f, java.util.List
    public final int lastIndexOf(Object obj) {
        if (!(obj instanceof Enum)) {
            return -1;
        }
        Enum r3 = (Enum) obj;
        int iOrdinal = r3.ordinal();
        if (((Enum) t.B(iOrdinal, this.a)) == r3) {
            return iOrdinal;
        }
        return -1;
    }
}
