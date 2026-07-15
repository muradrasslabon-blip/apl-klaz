package androidx.appcompat.app;

import android.net.Uri;
import androidx.camera.core.CameraControl$OperationCanceledException;
import androidx.camera.core.impl.m2;
import androidx.camera.core.impl.n2;
import androidx.camera.core.impl.o2;
import androidx.camera.core.impl.q2;
import androidx.camera.core.impl.s2;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public abstract /* synthetic */ class s {
    public static kotlin.jvm.internal.j0 A(Object obj) {
        kotlin.p.n(obj);
        return new kotlin.jvm.internal.j0();
    }

    public static void B(n2 n2Var, s2 s2Var, q2 q2Var, o2 o2Var, m2 m2Var) {
        n2Var.a(s2Var);
        n2Var.a(com.google.android.material.shape.f.b(q2Var, o2Var, m2Var));
    }

    public static void C(q2 q2Var, o2 o2Var, n2 n2Var, q2 q2Var2, o2 o2Var2) {
        m2 m2Var = s2.e;
        n2Var.a(com.google.android.material.shape.f.b(q2Var, o2Var, m2Var));
        n2Var.a(com.google.android.material.shape.f.b(q2Var2, o2Var2, m2Var));
    }

    public static void D(String str, kotlinx.coroutines.q qVar) {
        qVar.s0(new CameraControl$OperationCanceledException(str));
    }

    public static float a(float f, float f2, float f3, float f4) {
        return ((f - f2) * f3) + f4;
    }

    public static int b(float f, int i, int i2) {
        return (Float.hashCode(f) + i) * i2;
    }

    public static int c(int i, int i2, int i3) {
        return (Integer.hashCode(i) + i2) * i3;
    }

    public static int d(int i, int i2, List list) {
        return (list.hashCode() + i) * i2;
    }

    public static int e(int i, int i2, boolean z) {
        return (Boolean.hashCode(z) + i) * i2;
    }

    public static int f(int i, Map map, int i2) {
        return (map.hashCode() + i) * i2;
    }

    public static int g(Set set, int i, int i2) {
        return (set.hashCode() + i) * i2;
    }

    public static n2 h(ArrayList arrayList, n2 n2Var) {
        arrayList.add(n2Var);
        return new n2();
    }

    public static dagger.internal.b i(androidx.camera.camera2.config.b bVar, androidx.camera.camera2.config.c cVar, int i) {
        return dagger.internal.a.a(new androidx.appcompat.widget.a0(bVar, cVar, i, 1));
    }

    public static Object j(int i, ArrayList arrayList) {
        return arrayList.get(arrayList.size() - i);
    }

    public static String k(char c, String str, String str2) {
        return str + str2 + c;
    }

    public static String l(int i, String str) {
        return str + i;
    }

    public static String m(int i, String str, String str2) {
        return str + i + str2;
    }

    public static String n(int i, String str, StringBuilder sb) {
        sb.append(i);
        sb.append(str);
        return sb.toString();
    }

    public static String o(long j, String str) {
        return str + j;
    }

    public static String p(Uri uri, String str) {
        return str + uri;
    }

    public static String q(String str, int i, char c) {
        return str + i + c;
    }

    public static String r(String str, String str2) {
        return str + str2;
    }

    public static String s(String str, String str2, String str3) {
        return str + str2 + str3;
    }

    public static String t(StringBuilder sb, float f, char c) {
        sb.append(f);
        sb.append(c);
        return sb.toString();
    }

    public static String u(StringBuilder sb, int i, char c) {
        sb.append(i);
        sb.append(c);
        return sb.toString();
    }

    public static String v(StringBuilder sb, String str, char c) {
        sb.append(str);
        sb.append(c);
        return sb.toString();
    }

    public static String w(StringBuilder sb, List list, String str) {
        sb.append(list);
        sb.append(str);
        return sb.toString();
    }

    public static String x(StringBuilder sb, boolean z, char c) {
        sb.append(z);
        sb.append(c);
        return sb.toString();
    }

    public static String y(StringBuilder sb, boolean z, String str) {
        sb.append(z);
        sb.append(str);
        return sb.toString();
    }

    public static StringBuilder z(int i, String str, String str2) {
        StringBuilder sb = new StringBuilder(str);
        sb.append(i);
        sb.append(str2);
        return sb;
    }
}
