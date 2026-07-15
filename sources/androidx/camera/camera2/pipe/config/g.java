package androidx.camera.camera2.pipe.config;

import android.view.View;
import androidx.appcompat.app.s;
import androidx.camera.camera2.pipe.g1;
import androidx.camera.camera2.pipe.z;
import androidx.compose.foundation.text.input.internal.v;
import androidx.compose.ui.text.h;
import androidx.compose.ui.text.t;
import androidx.compose.ui.text.z0;
import androidx.core.view.WindowInsetsCompat;
import androidx.core.view.i2;
import androidx.core.view.w;
import ebk.data.repository.messagebox.j;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class g implements com.google.android.exoplayer2.extractor.mp4.d, w {
    public final /* synthetic */ int a = 3;
    public int b;
    public int c;
    public int d;
    public int e;
    public final Object f;

    public g(h hVar, long j) {
        String str = hVar.b;
        androidx.compose.ui.text.android.selection.e eVar = new androidx.compose.ui.text.android.selection.e(1, false);
        eVar.d = str;
        eVar.b = -1;
        eVar.c = -1;
        this.f = eVar;
        this.b = z0.g(j);
        this.c = z0.f(j);
        this.d = -1;
        this.e = -1;
        int iG = z0.g(j);
        int iF = z0.f(j);
        if (iG < 0 || iG > str.length()) {
            com.google.gson.internal.b.i(str.length(), s.z(iG, "start (", ") offset is outside of text region "));
            throw null;
        }
        if (iF < 0 || iF > str.length()) {
            com.google.gson.internal.b.i(str.length(), s.z(iF, "end (", ") offset is outside of text region "));
            throw null;
        }
        if (iG <= iF) {
            return;
        }
        com.google.gson.internal.b.n(g1.m(iG, iF, "Do not set reversed range: ", " > "));
        throw null;
    }

    public void a(int i, int i2) {
        long jB = t.b(i, i2);
        ((androidx.compose.ui.text.android.selection.e) this.f).O(i, i2, "");
        long jU0 = j.u0(t.b(this.b, this.c), jB);
        j(z0.g(jU0));
        i(z0.f(jU0));
        int i3 = this.d;
        if (i3 != -1) {
            long jU02 = j.u0(t.b(i3, this.e), jB);
            if (z0.d(jU02)) {
                this.d = -1;
                this.e = -1;
            } else {
                this.d = z0.g(jU02);
                this.e = z0.f(jU02);
            }
        }
    }

    public char b(int i) {
        androidx.compose.ui.text.android.selection.e eVar = (androidx.compose.ui.text.android.selection.e) this.f;
        v vVar = (v) eVar.e;
        if (vVar == null) {
            return ((String) eVar.d).charAt(i);
        }
        if (i < eVar.b) {
            return ((String) eVar.d).charAt(i);
        }
        int iA = vVar.b - vVar.a();
        int i2 = eVar.b;
        if (i >= iA + i2) {
            return ((String) eVar.d).charAt(i - ((iA - eVar.c) + i2));
        }
        int i3 = i - i2;
        int i4 = vVar.d;
        char[] cArr = vVar.c;
        return i3 < i4 ? cArr[i3] : cArr[(i3 - i4) + vVar.e];
    }

    @Override // com.google.android.exoplayer2.extractor.mp4.d
    public int c() {
        com.google.android.exoplayer2.text.cea.f fVar = (com.google.android.exoplayer2.text.cea.f) this.f;
        int i = this.c;
        if (i == 8) {
            return fVar.o();
        }
        if (i == 16) {
            return fVar.t();
        }
        int i2 = this.d;
        this.d = i2 + 1;
        if (i2 % 2 != 0) {
            return this.e & 15;
        }
        int iO = fVar.o();
        this.e = iO;
        return (iO & 240) >> 4;
    }

    public z0 d() {
        int i = this.d;
        if (i != -1) {
            return new z0(t.b(i, this.e));
        }
        return null;
    }

    public void e(int i, int i2, String str) {
        androidx.compose.ui.text.android.selection.e eVar = (androidx.compose.ui.text.android.selection.e) this.f;
        if (i < 0 || i > eVar.u()) {
            com.google.gson.internal.b.i(eVar.u(), s.z(i, "start (", ") offset is outside of text region "));
            return;
        }
        if (i2 < 0 || i2 > eVar.u()) {
            com.google.gson.internal.b.i(eVar.u(), s.z(i2, "end (", ") offset is outside of text region "));
        } else {
            if (i > i2) {
                com.google.gson.internal.b.n(g1.m(i, i2, "Do not set reversed range: ", " > "));
                return;
            }
            eVar.O(i, i2, str);
            j(str.length() + i);
            i(str.length() + i);
            this.d = -1;
            this.e = -1;
        }
    }

    @Override // com.google.android.exoplayer2.extractor.mp4.d
    public int f() {
        return -1;
    }

    public void g(int i, int i2) {
        androidx.compose.ui.text.android.selection.e eVar = (androidx.compose.ui.text.android.selection.e) this.f;
        if (i < 0 || i > eVar.u()) {
            com.google.gson.internal.b.i(eVar.u(), s.z(i, "start (", ") offset is outside of text region "));
        } else if (i2 < 0 || i2 > eVar.u()) {
            com.google.gson.internal.b.i(eVar.u(), s.z(i2, "end (", ") offset is outside of text region "));
        } else if (i >= i2) {
            com.google.gson.internal.b.n(g1.m(i, i2, "Do not set reversed or empty range: ", " > "));
        } else {
            this.d = i;
            this.e = i2;
        }
    }

    public void h(int i, int i2) {
        androidx.compose.ui.text.android.selection.e eVar = (androidx.compose.ui.text.android.selection.e) this.f;
        if (i < 0 || i > eVar.u()) {
            com.google.gson.internal.b.i(eVar.u(), s.z(i, "start (", ") offset is outside of text region "));
        } else if (i2 < 0 || i2 > eVar.u()) {
            com.google.gson.internal.b.i(eVar.u(), s.z(i2, "end (", ") offset is outside of text region "));
        } else if (i > i2) {
            com.google.gson.internal.b.n(g1.m(i, i2, "Do not set reversed range: ", " > "));
        } else {
            j(i);
            i(i2);
        }
    }

    public void i(int i) {
        if (!(i >= 0)) {
            androidx.compose.ui.text.internal.a.a("Cannot set selectionEnd to a negative value: " + i);
        }
        this.c = i;
    }

    public void j(int i) {
        if (!(i >= 0)) {
            androidx.compose.ui.text.internal.a.a("Cannot set selectionStart to a negative value: " + i);
        }
        this.b = i;
    }

    @Override // androidx.core.view.w
    public WindowInsetsCompat onApplyWindowInsets(View view, WindowInsetsCompat windowInsetsCompat) {
        View view2 = (View) this.f;
        androidx.core.graphics.d dVarE = windowInsetsCompat.e(i2.h());
        int i = this.b;
        if (i >= 0) {
            view2.getLayoutParams().height = i + dVarE.b;
            view2.setLayoutParams(view2.getLayoutParams());
        }
        view2.setPadding(this.c + dVarE.a, this.d + dVarE.b, this.e + dVarE.c, view2.getPaddingBottom());
        return windowInsetsCompat;
    }

    @Override // com.google.android.exoplayer2.extractor.mp4.d
    public int t() {
        return this.b;
    }

    public String toString() {
        switch (this.a) {
            case 1:
                return ((androidx.compose.ui.text.android.selection.e) this.f).toString();
            default:
                return super.toString();
        }
    }

    public g(z zVar) {
        zVar.getClass();
        this.f = zVar;
        this.b = Math.max(4, Runtime.getRuntime().availableProcessors() - 2);
        this.c = 4;
        this.d = -3;
        this.e = -1;
    }

    public g(View view, int i, int i2, int i3, int i4) {
        this.b = i;
        this.f = view;
        this.c = i2;
        this.d = i3;
        this.e = i4;
    }

    public g(com.google.android.exoplayer2.extractor.mp4.b bVar) {
        com.google.android.exoplayer2.text.cea.f fVar = bVar.c;
        this.f = fVar;
        fVar.y(12);
        this.c = fVar.r() & 255;
        this.b = fVar.r();
    }
}
