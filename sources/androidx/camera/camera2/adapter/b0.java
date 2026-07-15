package androidx.camera.camera2.adapter;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public abstract /* synthetic */ class b0 implements androidx.concurrent.futures.j {
    public static int A(int i, int i2, int i3, int i4) {
        return ((i + i2) + i3) % i4;
    }

    public static int B(int i, int i2, int i3, int i4) {
        return ((i + i2) % i3) * i4;
    }

    public static int C(int i, int i2, int i3, int i4) {
        return ((i % i2) % i3) % i4;
    }

    public static int a(int i, int i2, int i3, int i4) {
        return ((i + i2) * i3) % i4;
    }

    public static String b(long j, String str, StringBuilder sb) {
        sb.append(j);
        sb.append(str);
        return sb.toString();
    }

    public static String c(String str, String str2) {
        return str + str2;
    }

    public static String d(String str, String str2, StringBuilder sb) {
        sb.append(str);
        sb.append(str2);
        return sb.toString();
    }

    public static String e(StringBuilder sb, long j, char c) {
        sb.append(j);
        sb.append(c);
        return sb.toString();
    }

    public static StringBuilder f(String str) {
        StringBuilder sb = new StringBuilder();
        sb.append(str);
        return sb;
    }

    public static StringBuilder g(String str, String str2, String str3) {
        StringBuilder sb = new StringBuilder(str);
        sb.append(str2);
        sb.append(str3);
        return sb;
    }

    public static void h(String str, String str2, StringBuilder sb) {
        sb.append(str.intern());
        sb.append(str2);
    }

    public static int i(int i, int i2, int i3, int i4) {
        return ((i + i2) % i3) % i4;
    }

    public static int j(int i, int i2, int i3, int i4) {
        return ((i * i2) + i3) % i4;
    }

    public static int k(int i, int i2, int i3, int i4) {
        return (i * i2) + i3 + i4;
    }

    public static int l(int i, int i2, int i3, int i4) {
        return ((i * i2) % i3) + i4;
    }

    public static int m(int i, int i2, int i3, int i4) {
        return ((i * i2) % i3) * i4;
    }

    public static int n(int i, int i2, int i3, int i4) {
        return ((i * i2) % i3) % i4;
    }

    public static int o(int i, int i2, int i3, int i4) {
        return ((i % i2) * i3) % i4;
    }

    public static int p(int i, int i2, int i3, int i4) {
        return (i + i2 + i3) * i4;
    }

    public static int q(int i, int i2, int i3, int i4) {
        return ((i * i2) + i3) * i4;
    }

    public static int r(int i, int i2, int i3, int i4) {
        return i + i2 + i3 + i4;
    }

    public static int s(int i, int i2, int i3, int i4) {
        return ((i + i2) % i3) + i4;
    }

    public static int t(int i, int i2, int i3, int i4) {
        return ((i % i2) % i3) + i4;
    }

    public static int u(int i, int i2, int i3, int i4) {
        return ((i % i2) + i3) % i4;
    }

    public static int v(int i, int i2, int i3, int i4) {
        return ((i % i2) % i3) * i4;
    }

    public static int w(int i, int i2, int i3, int i4) {
        return ((i % i2) + i3) * i4;
    }

    public static int x(int i, int i2, int i3, int i4) {
        return ((i % i2) * i3) + i4;
    }

    public static int y(int i, int i2, int i3, int i4) {
        return ((i + i2) * i3) + i4;
    }

    public static int z(int i, int i2, int i3, int i4) {
        return (i % i2) + i3 + i4;
    }
}
