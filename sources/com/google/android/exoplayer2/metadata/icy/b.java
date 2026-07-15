package com.google.android.exoplayer2.metadata.icy;

import android.graphics.Color;
import android.os.Bundle;
import android.os.Parcel;
import androidx.compose.foundation.layout.t1;
import androidx.compose.runtime.r;
import androidx.compose.ui.Modifier;
import androidx.room.u;
import com.google.android.gms.ads.internal.zzt;
import com.google.android.gms.dynamic.IObjectWrapper;
import com.google.android.gms.internal.ads.zzdyu;
import com.google.android.gms.internal.ads.zzef;
import com.google.android.gms.internal.ads.zzicw;
import com.google.android.gms.internal.consent_sdk.zzpv;
import com.google.android.gms.internal.measurement.zzada;
import com.google.android.gms.internal.measurement.zzbk;
import com.google.android.gms.internal.measurement.zzh;
import com.google.android.gms.measurement.internal.zzic;
import com.google.firebase.perf.metrics.e;
import com.google.firebase.perf.network.g;
import com.google.firebase.perf.util.Timer;
import com.google.protobuf.h;
import com.microsoft.clarity.protomodels.mutationpayload.s;
import java.util.HashMap;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public abstract /* synthetic */ class b {
    public static void A(zzic zzicVar, String str) {
        zzicVar.zzaW().zze().zza(str);
    }

    public static int B(int i, int i2, int i3) {
        return zzpv.zzC(i) + i2 + i3;
    }

    public static int C(int i, int i2, int i3, int i4) {
        return h.d(i) + i2 + i3 + i4;
    }

    public static int D(int i, int i2, int i3) {
        return zzada.zzE(i) + i2 + i3;
    }

    public static int a(int i, int i2) {
        return String.valueOf(i).length() + i2;
    }

    public static int b(int i, int i2, int i3) {
        return zzicw.zzF(i) + i2 + i3;
    }

    public static int c(int i, int i2, int i3, int i4) {
        return zzicw.zzF(i) + i2 + i3 + i4;
    }

    public static int d(int i, int i2, int i3, int i4, int i5) {
        return i + i2 + i3 + i4 + i5;
    }

    public static int e(int i, int i2, String str) {
        return str.length() + i + i2;
    }

    public static int f(kotlinx.collections.immutable.b bVar, int i, int i2) {
        return (bVar.hashCode() + i) * i2;
    }

    public static Bundle g(String str, String str2) {
        Bundle bundle = new Bundle();
        bundle.putString(str, str2);
        return bundle;
    }

    public static Modifier h(float f, Modifier modifier, boolean z) {
        return modifier.j0(new t1(f, z));
    }

    public static IObjectWrapper i(Parcel parcel) {
        IObjectWrapper iObjectWrapperAsInterface = IObjectWrapper.Stub.asInterface(parcel.readStrongBinder());
        parcel.recycle();
        return iObjectWrapperAsInterface;
    }

    public static Object j(zzbk zzbkVar, int i, List list, int i2) {
        zzh.zza(zzbkVar.name(), i, list);
        return list.get(i2);
    }

    public static String k(r rVar, int i, int i2, r rVar2, boolean z) {
        rVar.f0(i);
        String strM0 = u.m0(rVar2, i2);
        rVar.r(z);
        return strM0;
    }

    public static String l(String str, String str2) {
        return (str + str2).toString();
    }

    public static String m(String str, StringBuilder sb) {
        return str + ((Object) sb);
    }

    public static String n(StringBuilder sb, int i, String str, int i2, String str2) {
        sb.append(str);
        sb.append(i);
        sb.append(str2);
        sb.append(i2);
        return sb.toString();
    }

    public static String o(StringBuilder sb, String str, int i, String str2) {
        sb.append(str);
        sb.append(i);
        sb.append(str2);
        return sb.toString();
    }

    public static String p(StringBuilder sb, boolean z, String str, boolean z2, String str2) {
        sb.append(z);
        sb.append(str);
        sb.append(z2);
        sb.append(str2);
        return sb.toString();
    }

    public static void q(int i, int i2, int i3, HashMap map, String str) {
        map.put(str, Integer.valueOf(Color.rgb(i, i2, i3)));
    }

    public static void r(int i, HashMap map, String str, int i2, String str2) {
        map.put(str, Integer.valueOf(i));
        map.put(str2, Integer.valueOf(i2));
    }

    public static void s(zzic zzicVar, String str) {
        zzicVar.zzaW().zzb().zza(str);
    }

    public static void t(Timer timer, e eVar, e eVar2) {
        eVar.k(timer.a());
        g.c(eVar2);
    }

    public static void u(com.microsoft.clarity.models.display.commands.g gVar, s sVar) {
        sVar.i(gVar.a());
        sVar.h();
    }

    public static void v(String str, zzdyu zzdyuVar) {
        zzdyuVar.zzf(str, zzt.zzk().currentTimeMillis());
    }

    public static void w(String str, String str2, String str3) {
        zzef.zzc(str3, str2.concat(String.valueOf(str)));
    }

    public static void x(StringBuilder sb, String str, int i, String str2) {
        sb.append(str);
        sb.append(i);
        zzef.zzc(str2, sb.toString());
    }

    public static int y(int i, int i2, int i3) {
        int i4 = i / i2;
        return i4 + i4 + i3;
    }

    public static int z(int i, int i2, int i3, int i4) {
        return zzada.zzE(i) + i2 + i3 + i4;
    }
}
