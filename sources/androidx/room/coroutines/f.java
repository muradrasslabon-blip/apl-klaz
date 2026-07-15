package androidx.room.coroutines;

import android.content.Context;
import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import android.widget.EditText;
import com.adyen.threeds2.internal.deviceinfo.parameter.DeviceParameterResult;
import com.google.android.material.textfield.TextInputLayout;
import com.google.common.util.concurrent.f0;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Random;
import java.util.UUID;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public abstract /* synthetic */ class f {
    public static void A(String str, String str2, StringBuilder sb, char c) {
        sb.append(str + str2);
        sb.append(c);
    }

    public static void B(StringBuilder sb, String str, String str2, Integer num, String str3) {
        sb.append(str);
        sb.append(str2);
        sb.append(num);
        sb.append(str3);
    }

    public static void C(StringBuilder sb, List list, String str, List list2, String str2) {
        sb.append(list);
        sb.append(str);
        sb.append(list2);
        sb.append(str2);
    }

    public static int D(int i, int i2, int i3, int i4, int i5) {
        return (i * i2) + i3 + i4 + i5;
    }

    public static int a() {
        return new Random().nextInt();
    }

    public static int b(int i) {
        return new Random().nextInt(i);
    }

    public static int c(int i, int i2, int i3) {
        int i4 = (i * i2) + i3;
        return i4 * i4;
    }

    public static int d(int i, int i2, int i3, int i4) {
        return ((i - i2) - i3) % i4;
    }

    public static int e(int i, int i2, int i3, int i4, int i5) {
        int i6 = (i * i2) + i3;
        return (i6 * i6 * i4) + i5;
    }

    public static int f(Parcelable.Creator creator, Parcel parcel, ArrayList arrayList, int i, int i2) {
        arrayList.add(creator.createFromParcel(parcel));
        return i + i2;
    }

    public static int g(Class cls, Parcel parcel, ArrayList arrayList, int i, int i2) {
        arrayList.add(parcel.readParcelable(cls.getClassLoader()));
        return i + i2;
    }

    public static long h(long j, long j2, long j3, long j4) {
        return (j * j2) + j3 + j4;
    }

    public static DeviceParameterResult.Success.BooleanValue i(Boolean bool) {
        return DeviceParameterResult.Success.BooleanValue.m15boximpl(DeviceParameterResult.Success.BooleanValue.m16constructorimpl(bool.booleanValue()));
    }

    public static Object j(String str, String str2, Class[] clsArr, Object obj, Object[] objArr) {
        return Class.forName(str).getDeclaredMethod(str2, clsArr).invoke(obj, objArr);
    }

    public static String k() {
        String string = UUID.randomUUID().toString();
        string.getClass();
        return string;
    }

    public static String l(Uri uri, String str, String str2) {
        return str + uri + str2;
    }

    public static String m(String str, String str2, String str3, String str4) {
        return str + str2 + str3 + str4;
    }

    public static String n(String str, String str2, String str3, boolean z, String str4) {
        return str + str2 + str3 + z + str4;
    }

    public static String o(String str, String str2, List list) {
        return str + list + str2;
    }

    public static StringBuilder p(String str, String str2, String str3, String str4, int i) {
        StringBuilder sb = new StringBuilder(str);
        sb.append(i);
        sb.append(str2);
        sb.append(str3);
        sb.append(str4);
        return sb;
    }

    public static StringBuilder q(String str, String str2, String str3, String str4, List list) {
        StringBuilder sb = new StringBuilder(str);
        sb.append(str2);
        sb.append(str3);
        sb.append(list);
        sb.append(str4);
        return sb;
    }

    public static Iterator r(Parcel parcel, int i, List list) {
        parcel.writeInt(i);
        parcel.writeInt(list.size());
        return list.iterator();
    }

    public static void s(int i, Context context, TextInputLayout textInputLayout) {
        String string = context.getString(i);
        string.getClass();
        f0.N(textInputLayout, string);
    }

    public static void t(Parcel parcel, int i, Boolean bool) {
        parcel.writeInt(i);
        parcel.writeInt(bool.booleanValue() ? 1 : 0);
    }

    public static void u(Parcel parcel, int i, Integer num) {
        parcel.writeInt(i);
        parcel.writeInt(num.intValue());
    }

    public static void v(EditText editText, int i, boolean z, boolean z2) {
        editText.setVisibility(i);
        editText.setFocusable(z);
        editText.setFocusableInTouchMode(z2);
    }

    public static void w(Object obj, String str, String str2) throws IllegalAccessException, NoSuchFieldException, ClassNotFoundException {
        Class.forName(str).getField(str2).get(obj);
    }

    public static void x(String str, String str2, String str3) {
        str.getClass();
        str2.getClass();
        str3.getClass();
    }

    public static void y(String str, String str2, String str3, StringBuilder sb, List list) {
        sb.append(str);
        sb.append(str2);
        sb.append(list);
        sb.append(str3);
    }

    public static void z(String str, String str2, String str3, StringBuilder sb, boolean z) {
        sb.append(str);
        sb.append(str2);
        sb.append(z);
        sb.append(str3);
    }
}
