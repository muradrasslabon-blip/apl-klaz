package io.ktor.util;

import androidx.compose.runtime.snapshots.x;
import com.braze.l1;
import java.util.Iterator;
import retrofit2.q0;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
public final class g implements Iterator, kotlin.jvm.internal.markers.a {
    public final /* synthetic */ int a;
    public int b;
    public String c;
    public final /* synthetic */ i d;

    public g(i iVar, int i) {
        this.a = i;
        switch (i) {
            case 1:
                this.d = iVar;
                while (true) {
                    int i2 = this.b;
                    i iVar2 = this.d;
                    if (i2 < iVar2.e) {
                        int i3 = iVar2.d[i2];
                        if (i3 < 0 || iVar2.a[i3] == null) {
                            this.b = i2 + 1;
                        }
                    }
                    break;
                }
                break;
            case 2:
                this.d = iVar;
                while (true) {
                    int i4 = this.b;
                    i iVar3 = this.d;
                    if (i4 < iVar3.e) {
                        int i5 = iVar3.d[i4];
                        if (i5 < 0 || iVar3.a[i5] == null) {
                            this.b = i4 + 1;
                        }
                    }
                    break;
                }
                break;
            default:
                this.d = iVar;
                while (true) {
                    int i6 = this.b;
                    i iVar4 = this.d;
                    if (i6 < iVar4.e) {
                        int i7 = iVar4.d[i6];
                        if (i7 < 0 || iVar4.a[i7] == null) {
                            this.b = i6 + 1;
                        }
                    }
                    break;
                }
                break;
        }
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        int i = this.a;
        i iVar = this.d;
        switch (i) {
            case 0:
                if (this.b < iVar.e) {
                }
                break;
            case 1:
                if (this.b < iVar.e) {
                }
                break;
            default:
                if (this.b < iVar.e) {
                }
                break;
        }
        return true;
    }

    @Override // java.util.Iterator
    public final Object next() {
        int i;
        int i2;
        int i3;
        int i4 = this.a;
        Object obj = null;
        i iVar = this.d;
        switch (i4) {
            case 0:
                if (!hasNext()) {
                    q0.a();
                    return null;
                }
                int i5 = iVar.d[this.b];
                String str = iVar.a[i5];
                str.getClass();
                this.c = str;
                Object obj2 = iVar.b[i5];
                obj2.getClass();
                x xVar = new x(iVar, str, obj2);
                this.b++;
                while (true) {
                    int i6 = this.b;
                    if (i6 < iVar.e && ((i = iVar.d[i6]) < 0 || iVar.a[i] == null)) {
                        this.b = i6 + 1;
                    }
                }
                return xVar;
            case 1:
                if (!hasNext()) {
                    q0.a();
                    return null;
                }
                String str2 = iVar.a[iVar.d[this.b]];
                str2.getClass();
                this.c = str2;
                this.b++;
                while (true) {
                    int i7 = this.b;
                    if (i7 < iVar.e && ((i2 = iVar.d[i7]) < 0 || iVar.a[i2] == null)) {
                        this.b = i7 + 1;
                    }
                }
                String str3 = this.c;
                str3.getClass();
                return str3;
            default:
                if (hasNext()) {
                    int i8 = iVar.d[this.b];
                    String str4 = iVar.a[i8];
                    str4.getClass();
                    this.c = str4;
                    obj = iVar.b[i8];
                    obj.getClass();
                    this.b++;
                    while (true) {
                        int i9 = this.b;
                        if (i9 < iVar.e && ((i3 = iVar.d[i9]) < 0 || iVar.a[i3] == null)) {
                            this.b = i9 + 1;
                        }
                    }
                } else {
                    q0.a();
                }
                return obj;
        }
    }

    @Override // java.util.Iterator
    public final void remove() {
        int i = this.a;
        i iVar = this.d;
        switch (i) {
            case 0:
                String str = this.c;
                if (str == null) {
                    l1.a("next() must be called before remove()");
                } else {
                    iVar.remove(str);
                    this.c = null;
                }
                break;
            case 1:
                String str2 = this.c;
                if (str2 == null) {
                    l1.a("next() must be called before remove()");
                } else {
                    iVar.remove(str2);
                    this.c = null;
                }
                break;
            default:
                String str3 = this.c;
                if (str3 == null) {
                    l1.a("next() must be called before remove()");
                } else {
                    iVar.remove(str3);
                    this.c = null;
                }
                break;
        }
    }
}
