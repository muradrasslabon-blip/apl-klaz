package androidx.constraintlayout.widget;

import android.util.Log;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class h {
    public int[] a;
    public int[] b;
    public int c;
    public int[] d;
    public float[] e;
    public int f;
    public int[] g;
    public String[] h;
    public int i;
    public int[] j;
    public boolean[] k;
    public int l;

    public final void a(float f, int i) {
        int i2 = this.f;
        int[] iArr = this.d;
        if (i2 >= iArr.length) {
            this.d = Arrays.copyOf(iArr, iArr.length * 2);
            float[] fArr = this.e;
            this.e = Arrays.copyOf(fArr, fArr.length * 2);
        }
        int[] iArr2 = this.d;
        int i3 = this.f;
        iArr2[i3] = i;
        float[] fArr2 = this.e;
        this.f = i3 + 1;
        fArr2[i3] = f;
    }

    public final void b(int i, int i2) {
        int i3 = this.c;
        int[] iArr = this.a;
        if (i3 >= iArr.length) {
            this.a = Arrays.copyOf(iArr, iArr.length * 2);
            int[] iArr2 = this.b;
            this.b = Arrays.copyOf(iArr2, iArr2.length * 2);
        }
        int[] iArr3 = this.a;
        int i4 = this.c;
        iArr3[i4] = i;
        int[] iArr4 = this.b;
        this.c = i4 + 1;
        iArr4[i4] = i2;
    }

    public final void c(int i, String str) {
        int i2 = this.i;
        int[] iArr = this.g;
        if (i2 >= iArr.length) {
            this.g = Arrays.copyOf(iArr, iArr.length * 2);
            String[] strArr = this.h;
            this.h = (String[]) Arrays.copyOf(strArr, strArr.length * 2);
        }
        int[] iArr2 = this.g;
        int i3 = this.i;
        iArr2[i3] = i;
        String[] strArr2 = this.h;
        this.i = i3 + 1;
        strArr2[i3] = str;
    }

    public final void d(int i, boolean z) {
        int i2 = this.l;
        int[] iArr = this.j;
        if (i2 >= iArr.length) {
            this.j = Arrays.copyOf(iArr, iArr.length * 2);
            boolean[] zArr = this.k;
            this.k = Arrays.copyOf(zArr, zArr.length * 2);
        }
        int[] iArr2 = this.j;
        int i3 = this.l;
        iArr2[i3] = i;
        boolean[] zArr2 = this.k;
        this.l = i3 + 1;
        zArr2[i3] = z;
    }

    public final void e(i iVar) {
        for (int i = 0; i < this.c; i++) {
            int i2 = this.a[i];
            int i3 = this.b[i];
            if (i2 == 6) {
                iVar.e.D = i3;
            } else if (i2 == 7) {
                iVar.e.E = i3;
            } else if (i2 == 8) {
                iVar.e.K = i3;
            } else if (i2 == 27) {
                iVar.e.F = i3;
            } else if (i2 == 28) {
                iVar.e.H = i3;
            } else if (i2 == 41) {
                iVar.e.W = i3;
            } else if (i2 == 42) {
                iVar.e.X = i3;
            } else if (i2 == 61) {
                iVar.e.A = i3;
            } else if (i2 == 62) {
                iVar.e.B = i3;
            } else if (i2 == 72) {
                iVar.e.g0 = i3;
            } else if (i2 == 73) {
                iVar.e.h0 = i3;
            } else if (i2 == 2) {
                iVar.e.J = i3;
            } else if (i2 == 31) {
                iVar.e.L = i3;
            } else if (i2 == 34) {
                iVar.e.I = i3;
            } else if (i2 == 38) {
                iVar.a = i3;
            } else if (i2 == 64) {
                iVar.d.b = i3;
            } else if (i2 == 66) {
                iVar.d.f = i3;
            } else if (i2 == 76) {
                iVar.d.e = i3;
            } else if (i2 == 78) {
                iVar.c.c = i3;
            } else if (i2 == 97) {
                iVar.e.p0 = i3;
            } else if (i2 == 93) {
                iVar.e.M = i3;
            } else if (i2 != 94) {
                switch (i2) {
                    case 11:
                        iVar.e.Q = i3;
                        break;
                    case 12:
                        iVar.e.R = i3;
                        break;
                    case 13:
                        iVar.e.N = i3;
                        break;
                    case 14:
                        iVar.e.P = i3;
                        break;
                    case 15:
                        iVar.e.S = i3;
                        break;
                    case 16:
                        iVar.e.O = i3;
                        break;
                    case 17:
                        iVar.e.e = i3;
                        break;
                    case 18:
                        iVar.e.f = i3;
                        break;
                    default:
                        switch (i2) {
                            case 21:
                                iVar.e.d = i3;
                                break;
                            case 22:
                                iVar.c.b = i3;
                                break;
                            case 23:
                                iVar.e.c = i3;
                                break;
                            case 24:
                                iVar.e.G = i3;
                                break;
                            default:
                                switch (i2) {
                                    case 54:
                                        iVar.e.Y = i3;
                                        break;
                                    case 55:
                                        iVar.e.Z = i3;
                                        break;
                                    case 56:
                                        iVar.e.a0 = i3;
                                        break;
                                    case 57:
                                        iVar.e.b0 = i3;
                                        break;
                                    case 58:
                                        iVar.e.c0 = i3;
                                        break;
                                    case 59:
                                        iVar.e.d0 = i3;
                                        break;
                                    default:
                                        switch (i2) {
                                            case 82:
                                                iVar.d.c = i3;
                                                break;
                                            case 83:
                                                iVar.f.i = i3;
                                                break;
                                            case 84:
                                                iVar.d.j = i3;
                                                break;
                                            default:
                                                switch (i2) {
                                                    case 87:
                                                        break;
                                                    case 88:
                                                        iVar.d.l = i3;
                                                        break;
                                                    case 89:
                                                        iVar.d.m = i3;
                                                        break;
                                                    default:
                                                        Log.w("ConstraintSet", "Unknown attribute 0x");
                                                        break;
                                                }
                                                break;
                                        }
                                        break;
                                }
                                break;
                        }
                        break;
                }
            } else {
                iVar.e.T = i3;
            }
        }
        for (int i4 = 0; i4 < this.f; i4++) {
            int i5 = this.d[i4];
            float f = this.e[i4];
            if (i5 == 19) {
                iVar.e.g = f;
            } else if (i5 == 20) {
                iVar.e.x = f;
            } else if (i5 == 37) {
                iVar.e.y = f;
            } else if (i5 == 60) {
                iVar.f.b = f;
            } else if (i5 == 63) {
                iVar.e.C = f;
            } else if (i5 == 79) {
                iVar.d.g = f;
            } else if (i5 == 85) {
                iVar.d.i = f;
            } else if (i5 != 87) {
                if (i5 == 39) {
                    iVar.e.V = f;
                } else if (i5 != 40) {
                    switch (i5) {
                        case 43:
                            iVar.c.d = f;
                            break;
                        case 44:
                            m mVar = iVar.f;
                            mVar.n = f;
                            mVar.m = true;
                            break;
                        case 45:
                            iVar.f.c = f;
                            break;
                        case DrawRenderEditable_VALUE:
                            iVar.f.d = f;
                            break;
                        case 47:
                            iVar.f.e = f;
                            break;
                        case 48:
                            iVar.f.f = f;
                            break;
                        case 49:
                            iVar.f.g = f;
                            break;
                        case 50:
                            iVar.f.h = f;
                            break;
                        case 51:
                            iVar.f.j = f;
                            break;
                        case 52:
                            iVar.f.k = f;
                            break;
                        case 53:
                            iVar.f.l = f;
                            break;
                        default:
                            switch (i5) {
                                case 67:
                                    iVar.d.h = f;
                                    break;
                                case 68:
                                    iVar.c.e = f;
                                    break;
                                case 69:
                                    iVar.e.e0 = f;
                                    break;
                                case 70:
                                    iVar.e.f0 = f;
                                    break;
                                default:
                                    Log.w("ConstraintSet", "Unknown attribute 0x");
                                    break;
                            }
                            break;
                    }
                } else {
                    iVar.e.U = f;
                }
            }
        }
        for (int i6 = 0; i6 < this.i; i6++) {
            int i7 = this.g[i6];
            String str = this.h[i6];
            if (i7 == 5) {
                iVar.e.z = str;
            } else if (i7 == 65) {
                iVar.d.d = str;
            } else if (i7 == 74) {
                j jVar = iVar.e;
                jVar.k0 = str;
                jVar.j0 = null;
            } else if (i7 == 77) {
                iVar.e.l0 = str;
            } else if (i7 != 87) {
                if (i7 != 90) {
                    Log.w("ConstraintSet", "Unknown attribute 0x");
                } else {
                    iVar.d.k = str;
                }
            }
        }
        for (int i8 = 0; i8 < this.l; i8++) {
            int i9 = this.j[i8];
            boolean z = this.k[i8];
            if (i9 == 44) {
                iVar.f.m = z;
            } else if (i9 == 75) {
                iVar.e.o0 = z;
            } else if (i9 != 87) {
                if (i9 == 80) {
                    iVar.e.m0 = z;
                } else if (i9 != 81) {
                    Log.w("ConstraintSet", "Unknown attribute 0x");
                } else {
                    iVar.e.n0 = z;
                }
            }
        }
    }
}
