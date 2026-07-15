package androidx.vectordrawable.graphics.drawable;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public abstract class l extends k {
    public androidx.core.graphics.e[] a;
    public String b;
    public int c;

    public l(l lVar) {
        this.a = null;
        this.c = 0;
        this.b = lVar.b;
        androidx.core.graphics.e[] eVarArr = lVar.a;
        androidx.core.graphics.e[] eVarArr2 = new androidx.core.graphics.e[eVarArr.length];
        for (int i = 0; i < eVarArr.length; i++) {
            eVarArr2[i] = new androidx.core.graphics.e(eVarArr[i]);
        }
        this.a = eVarArr2;
    }

    public androidx.core.graphics.e[] getPathData() {
        return this.a;
    }

    public String getPathName() {
        return this.b;
    }

    public void setPathData(androidx.core.graphics.e[] eVarArr) {
        androidx.core.graphics.e[] eVarArr2 = this.a;
        if (eVarArr2 != null && eVarArr != null && eVarArr2.length == eVarArr.length) {
            for (int i = 0; i < eVarArr2.length; i++) {
                androidx.core.graphics.e eVar = eVarArr2[i];
                char c = eVar.a;
                androidx.core.graphics.e eVar2 = eVarArr[i];
                if (c == eVar2.a && eVar.b.length == eVar2.b.length) {
                }
            }
            androidx.core.graphics.e[] eVarArr3 = this.a;
            for (int i2 = 0; i2 < eVarArr.length; i2++) {
                eVarArr3[i2].a = eVarArr[i2].a;
                int i3 = 0;
                while (true) {
                    float[] fArr = eVarArr[i2].b;
                    if (i3 < fArr.length) {
                        eVarArr3[i2].b[i3] = fArr[i3];
                        i3++;
                    }
                }
            }
            return;
        }
        androidx.core.graphics.e[] eVarArr4 = new androidx.core.graphics.e[eVarArr.length];
        for (int i4 = 0; i4 < eVarArr.length; i4++) {
            eVarArr4[i4] = new androidx.core.graphics.e(eVarArr[i4]);
        }
        this.a = eVarArr4;
    }

    public l() {
        this.a = null;
        this.c = 0;
    }
}
