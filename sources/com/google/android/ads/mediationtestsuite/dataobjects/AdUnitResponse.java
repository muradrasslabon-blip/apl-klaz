package com.google.android.ads.mediationtestsuite.dataobjects;

import com.google.firebase.datatransport.c;
import com.google.gson.annotations.b;
import com.google.gson.internal.bind.l;
import com.google.gson.m;
import com.google.gson.q;
import com.google.gson.reflect.TypeToken;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes3.dex */
public class AdUnitResponse implements Cloneable {

    @b("ad_unit_id")
    private String adUnitId;

    @b("ad_unit_name")
    private String adUnitName;
    private AdFormat format;

    @b("mediation_config")
    private MediationConfig mediationConfig;

    /* JADX INFO: renamed from: com.google.android.ads.mediationtestsuite.dataobjects.AdUnitResponse$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
    class AnonymousClass1 extends TypeToken<AdUnitResponse> {
    }

    public final String a() {
        return this.adUnitId;
    }

    public final String b() {
        return this.adUnitName;
    }

    public final AdFormat c() {
        return this.format;
    }

    public final Object clone() {
        q qVar;
        m mVarA = com.google.android.ads.mediationtestsuite.utils.m.a();
        Class<?> cls = getClass();
        l lVar = new l();
        mVarA.l(this, cls, lVar);
        ArrayList arrayList = lVar.o;
        if (arrayList.isEmpty()) {
            qVar = lVar.q;
        } else {
            c.b(arrayList, "Expected one JSON element but was ");
            qVar = null;
        }
        return (AdUnitResponse) mVarA.b(qVar, TypeToken.get(new AnonymousClass1().getType()));
    }

    public final MediationConfig d() {
        return this.mediationConfig;
    }
}
