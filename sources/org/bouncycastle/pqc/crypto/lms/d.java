package org.bouncycastle.pqc.crypto.lms;

import androidx.camera.core.processing.s;
import com.google.ads.mediation.facebook.FacebookMediationAdapter;
import com.lexisnexisrisk.threatmetrix.TMXProfilingConnectionsInterface;
import org.bouncycastle.asn1.n;

/* JADX INFO: loaded from: classes5.dex */
public final class d {
    public static final s g;
    public final int a;
    public final int b;
    public final int c;
    public final int d;
    public final int e;
    public final n f;

    static {
        n nVar = org.bouncycastle.asn1.nist.a.a;
        d dVar = new d(1, 32, 1, 265, 7, nVar);
        d dVar2 = new d(2, 32, 2, 133, 6, nVar);
        d dVar3 = new d(3, 32, 4, 67, 4, nVar);
        d dVar4 = new d(4, 32, 8, 34, 0, nVar);
        d dVar5 = new d(5, 24, 1, TMXProfilingConnectionsInterface.TMXHttpResponseCode.HttpResponseOK, 8, nVar);
        d dVar6 = new d(6, 24, 2, FacebookMediationAdapter.ERROR_INVALID_SERVER_PARAMETERS, 6, nVar);
        d dVar7 = new d(7, 24, 4, 51, 4, nVar);
        d dVar8 = new d(8, 24, 8, 26, 0, nVar);
        n nVar2 = org.bouncycastle.asn1.nist.a.m;
        d dVar9 = new d(9, 32, 1, 265, 7, nVar2);
        d dVar10 = new d(10, 32, 2, 133, 6, nVar2);
        d dVar11 = new d(11, 32, 4, 67, 4, nVar2);
        d dVar12 = new d(12, 32, 8, 34, 0, nVar2);
        d dVar13 = new d(13, 24, 1, TMXProfilingConnectionsInterface.TMXHttpResponseCode.HttpResponseOK, 8, nVar2);
        d dVar14 = new d(14, 24, 2, FacebookMediationAdapter.ERROR_INVALID_SERVER_PARAMETERS, 6, nVar2);
        d dVar15 = new d(15, 24, 4, 51, 4, nVar2);
        d dVar16 = new d(16, 24, 8, 26, 0, nVar2);
        s sVar = new s();
        sVar.put(1, dVar);
        sVar.put(2, dVar2);
        sVar.put(3, dVar3);
        sVar.put(4, dVar4);
        sVar.put(5, dVar5);
        sVar.put(6, dVar6);
        sVar.put(7, dVar7);
        sVar.put(8, dVar8);
        sVar.put(9, dVar9);
        sVar.put(10, dVar10);
        sVar.put(11, dVar11);
        sVar.put(12, dVar12);
        sVar.put(13, dVar13);
        sVar.put(14, dVar14);
        sVar.put(15, dVar15);
        sVar.put(16, dVar16);
        g = sVar;
    }

    public d(int i, int i2, int i3, int i4, int i5, n nVar) {
        this.a = i;
        this.b = i2;
        this.c = i3;
        this.d = i4;
        this.e = i5;
        this.f = nVar;
    }
}
