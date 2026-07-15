package androidx.compose.runtime.snapshots;

import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class x implements Map.Entry, kotlin.jvm.internal.markers.d {
    public final /* synthetic */ int a = 0;
    public Object b;
    public Object c;
    public final /* synthetic */ kotlin.jvm.internal.markers.a d;

    public x(y yVar) {
        this.d = yVar;
        Map.Entry entry = (Map.Entry) yVar.e;
        entry.getClass();
        this.b = entry.getKey();
        Map.Entry entry2 = (Map.Entry) yVar.e;
        entry2.getClass();
        this.c = entry2.getValue();
    }

    @Override // java.util.Map.Entry
    public boolean equals(Object obj) {
        switch (this.a) {
            case 1:
                if (obj instanceof Map.Entry) {
                    Map.Entry entry = (Map.Entry) obj;
                    if (((String) this.c).equals(entry.getKey()) && this.b.equals(entry.getValue())) {
                        return true;
                    }
                }
                return false;
            default:
                return super.equals(obj);
        }
    }

    @Override // java.util.Map.Entry
    public final Object getKey() {
        switch (this.a) {
            case 0:
                return this.b;
            default:
                return (String) this.c;
        }
    }

    @Override // java.util.Map.Entry
    public final Object getValue() {
        switch (this.a) {
            case 0:
                return this.c;
            default:
                return this.b;
        }
    }

    @Override // java.util.Map.Entry
    public int hashCode() {
        switch (this.a) {
            case 1:
                return this.b.hashCode() ^ ((String) this.c).hashCode();
            default:
                return super.hashCode();
        }
    }

    @Override // java.util.Map.Entry
    public final Object setValue(Object obj) {
        int i = this.a;
        kotlin.jvm.internal.markers.a aVar = this.d;
        switch (i) {
            case 0:
                y yVar = (y) aVar;
                s sVar = (s) yVar.c;
                if (sVar.d().d != yVar.b) {
                    androidx.camera.core.internal.c.g();
                    return null;
                }
                Object obj2 = this.c;
                sVar.put(this.b, obj);
                this.c = obj;
                return obj2;
            default:
                obj.getClass();
                Object obj3 = this.b;
                this.b = obj;
                io.ktor.util.i iVar = (io.ktor.util.i) aVar;
                int iA = iVar.a((String) this.c);
                if (iA >= 0) {
                    iVar.b[iA] = obj;
                }
                return obj3;
        }
    }

    public String toString() {
        switch (this.a) {
            case 1:
                return ((String) this.c) + '=' + this.b;
            default:
                return super.toString();
        }
    }

    public x(io.ktor.util.i iVar, String str, Object obj) {
        this.d = iVar;
        this.c = str;
        this.b = obj;
    }
}
