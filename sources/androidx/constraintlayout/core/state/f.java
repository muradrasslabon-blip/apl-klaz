package androidx.constraintlayout.core.state;

import com.google.android.gms.common.api.Api;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class f {
    public static final String h = new String("FIXED_DIMENSION");
    public static final String i = new String("WRAP_DIMENSION");
    public static final String j = new String("SPREAD_DIMENSION");
    public static final String k = new String("PARENT_DIMENSION");
    public static final String l = new String("PERCENT_DIMENSION");
    public static final String m = new String("RATIO_DIMENSION");
    public String f;
    public int a = 0;
    public int b = Api.BaseClientBuilder.API_PRIORITY_OTHER;
    public float c = 1.0f;
    public int d = 0;
    public String e = null;
    public boolean g = false;

    public f(String str) {
        this.f = str;
    }

    public static f b(int i2) {
        f fVar = new f(h);
        fVar.f = null;
        fVar.d = i2;
        return fVar;
    }

    public static f c(String str) {
        f fVar = new f();
        fVar.a = 0;
        fVar.b = Api.BaseClientBuilder.API_PRIORITY_OTHER;
        fVar.c = 1.0f;
        fVar.d = 0;
        fVar.e = null;
        fVar.f = str;
        fVar.g = true;
        return fVar;
    }

    public final void a(androidx.constraintlayout.core.widgets.g gVar, int i2) {
        String str = this.e;
        if (str != null) {
            gVar.L(str);
        }
        boolean z = this.g;
        String str2 = k;
        int i3 = 2;
        String str3 = l;
        String str4 = i;
        if (i2 == 0) {
            if (z) {
                gVar.P(androidx.constraintlayout.core.widgets.f.MATCH_CONSTRAINT);
                String str5 = this.f;
                if (str5 == str4) {
                    i3 = 1;
                } else if (str5 != str3) {
                    i3 = 0;
                }
                gVar.Q(this.c, i3, this.a, this.b);
                return;
            }
            int i4 = this.a;
            if (i4 > 0) {
                if (i4 < 0) {
                    gVar.e0 = 0;
                } else {
                    gVar.e0 = i4;
                }
            }
            int i5 = this.b;
            if (i5 < Integer.MAX_VALUE) {
                gVar.D[0] = i5;
            }
            String str6 = this.f;
            if (str6 == str4) {
                gVar.P(androidx.constraintlayout.core.widgets.f.WRAP_CONTENT);
                return;
            }
            if (str6 == str2) {
                gVar.P(androidx.constraintlayout.core.widgets.f.MATCH_PARENT);
                return;
            } else {
                if (str6 == null) {
                    gVar.P(androidx.constraintlayout.core.widgets.f.FIXED);
                    gVar.T(this.d);
                    return;
                }
                return;
            }
        }
        if (z) {
            gVar.R(androidx.constraintlayout.core.widgets.f.MATCH_CONSTRAINT);
            String str7 = this.f;
            if (str7 == str4) {
                i3 = 1;
            } else if (str7 != str3) {
                i3 = 0;
            }
            gVar.S(this.c, i3, this.a, this.b);
            return;
        }
        int i6 = this.a;
        if (i6 > 0) {
            if (i6 < 0) {
                gVar.f0 = 0;
            } else {
                gVar.f0 = i6;
            }
        }
        int i7 = this.b;
        if (i7 < Integer.MAX_VALUE) {
            gVar.D[1] = i7;
        }
        String str8 = this.f;
        if (str8 == str4) {
            gVar.R(androidx.constraintlayout.core.widgets.f.WRAP_CONTENT);
            return;
        }
        if (str8 == str2) {
            gVar.R(androidx.constraintlayout.core.widgets.f.MATCH_PARENT);
        } else if (str8 == null) {
            gVar.R(androidx.constraintlayout.core.widgets.f.FIXED);
            gVar.O(this.d);
        }
    }
}
