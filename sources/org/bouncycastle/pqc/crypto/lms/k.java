package org.bouncycastle.pqc.crypto.lms;

import androidx.camera.core.processing.s;
import org.bouncycastle.asn1.n;

/* JADX INFO: loaded from: classes5.dex */
public final class k {
    public static final s e;
    public final int a;
    public final int b;
    public final int c;
    public final n d;

    static {
        n nVar = org.bouncycastle.asn1.nist.a.a;
        k kVar = new k(5, 32, 5, nVar);
        k kVar2 = new k(6, 32, 10, nVar);
        k kVar3 = new k(7, 32, 15, nVar);
        k kVar4 = new k(8, 32, 20, nVar);
        k kVar5 = new k(9, 32, 25, nVar);
        k kVar6 = new k(10, 24, 5, nVar);
        k kVar7 = new k(11, 24, 10, nVar);
        k kVar8 = new k(12, 24, 15, nVar);
        k kVar9 = new k(13, 24, 20, nVar);
        k kVar10 = new k(14, 24, 25, nVar);
        n nVar2 = org.bouncycastle.asn1.nist.a.m;
        k kVar11 = new k(15, 32, 5, nVar2);
        k kVar12 = new k(16, 32, 10, nVar2);
        k kVar13 = new k(17, 32, 15, nVar2);
        k kVar14 = new k(18, 32, 20, nVar2);
        k kVar15 = new k(19, 32, 25, nVar2);
        k kVar16 = new k(20, 24, 5, nVar2);
        k kVar17 = new k(21, 24, 10, nVar2);
        k kVar18 = new k(22, 24, 15, nVar2);
        k kVar19 = new k(23, 24, 20, nVar2);
        k kVar20 = new k(24, 24, 25, nVar2);
        s sVar = new s();
        sVar.put(5, kVar);
        sVar.put(6, kVar2);
        sVar.put(7, kVar3);
        sVar.put(8, kVar4);
        sVar.put(9, kVar5);
        sVar.put(10, kVar6);
        sVar.put(11, kVar7);
        sVar.put(12, kVar8);
        sVar.put(13, kVar9);
        sVar.put(14, kVar10);
        sVar.put(15, kVar11);
        sVar.put(16, kVar12);
        sVar.put(17, kVar13);
        sVar.put(18, kVar14);
        sVar.put(19, kVar15);
        sVar.put(20, kVar16);
        sVar.put(21, kVar17);
        sVar.put(22, kVar18);
        sVar.put(23, kVar19);
        sVar.put(24, kVar20);
        e = sVar;
    }

    public k(int i, int i2, int i3, n nVar) {
        this.a = i;
        this.b = i2;
        this.c = i3;
        this.d = nVar;
    }
}
