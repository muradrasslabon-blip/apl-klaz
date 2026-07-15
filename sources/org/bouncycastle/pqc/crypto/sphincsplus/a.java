package org.bouncycastle.pqc.crypto.sphincsplus;

import androidx.camera.featurecombinationquery.d;
import java.util.HashMap;

/* JADX INFO: loaded from: classes5.dex */
public final class a {
    public static final a A;
    public static final a B;
    public static final a C;
    public static final a D;
    public static final a E;
    public static final a F;
    public static final a G;
    public static final a H;
    public static final a I;
    public static final a J;
    public static final a K;
    public static final a L;
    public static final a M;
    public static final HashMap N;
    public static final a d;
    public static final a e;
    public static final a f;
    public static final a g;
    public static final a h;
    public static final a i;
    public static final a j;
    public static final a k;
    public static final a l;
    public static final a m;
    public static final a n;
    public static final a o;
    public static final a p;
    public static final a q;
    public static final a r;
    public static final a s;
    public static final a t;
    public static final a u;
    public static final a v;
    public static final a w;
    public static final a x;
    public static final a y;
    public static final a z;
    public final Integer a;
    public final String b;
    public final d c;

    static {
        a aVar = new a(65793, "sha2-128f-robust", new d(16, 12));
        d = aVar;
        a aVar2 = new a(65794, "sha2-128s-robust", new d(16, 12));
        e = aVar2;
        a aVar3 = new a(65795, "sha2-192f-robust", new d(24, 12));
        f = aVar3;
        a aVar4 = new a(65796, "sha2-192s-robust", new d(24, 12));
        g = aVar4;
        a aVar5 = new a(65797, "sha2-256f-robust", new d(32, 12));
        h = aVar5;
        a aVar6 = new a(65798, "sha2-256s-robust", new d(32, 12));
        i = aVar6;
        a aVar7 = new a(66049, "sha2-128f", new d(16, 12));
        j = aVar7;
        a aVar8 = new a(66050, "sha2-128s", new d(16, 12));
        k = aVar8;
        a aVar9 = new a(66051, "sha2-192f", new d(24, 12));
        l = aVar9;
        a aVar10 = new a(66052, "sha2-192s", new d(24, 12));
        m = aVar10;
        a aVar11 = new a(66053, "sha2-256f", new d(32, 12));
        n = aVar11;
        a aVar12 = new a(66054, "sha2-256s", new d(32, 12));
        o = aVar12;
        a aVar13 = new a(131329, "shake-128f-robust", new d(16, 13));
        p = aVar13;
        a aVar14 = new a(131330, "shake-128s-robust", new d(16, 13));
        q = aVar14;
        a aVar15 = new a(131331, "shake-192f-robust", new d(24, 13));
        r = aVar15;
        a aVar16 = new a(131332, "shake-192s-robust", new d(24, 13));
        s = aVar16;
        a aVar17 = new a(131333, "shake-256f-robust", new d(32, 13));
        t = aVar17;
        a aVar18 = new a(131334, "shake-256s-robust", new d(32, 13));
        u = aVar18;
        a aVar19 = new a(131585, "shake-128f", new d(16, 13));
        v = aVar19;
        a aVar20 = new a(131586, "shake-128s", new d(16, 13));
        w = aVar20;
        a aVar21 = new a(131587, "shake-192f", new d(24, 13));
        x = aVar21;
        a aVar22 = new a(131588, "shake-192s", new d(24, 13));
        y = aVar22;
        a aVar23 = new a(131589, "shake-256f", new d(32, 13));
        z = aVar23;
        a aVar24 = new a(131590, "shake-256s", new d(32, 13));
        A = aVar24;
        a aVar25 = new a(196865, "haraka-128f-robust", new d(16, 11));
        B = aVar25;
        a aVar26 = new a(196866, "haraka-128s-robust", new d(16, 11));
        C = aVar26;
        a aVar27 = new a(196867, "haraka-192f-robust", new d(24, 11));
        D = aVar27;
        a aVar28 = new a(196868, "haraka-192s-robust", new d(24, 11));
        E = aVar28;
        a aVar29 = new a(196869, "haraka-256f-robust", new d(32, 11));
        F = aVar29;
        a aVar30 = new a(196870, "haraka-256s-robust", new d(32, 11));
        G = aVar30;
        a aVar31 = new a(197121, "haraka-128f-simple", new d(16, 11));
        H = aVar31;
        a aVar32 = new a(197122, "haraka-128s-simple", new d(16, 11));
        I = aVar32;
        a aVar33 = new a(197123, "haraka-192f-simple", new d(24, 11));
        J = aVar33;
        a aVar34 = new a(197124, "haraka-192s-simple", new d(24, 11));
        K = aVar34;
        a aVar35 = new a(197125, "haraka-256f-simple", new d(32, 11));
        L = aVar35;
        a aVar36 = new a(197126, "haraka-256s-simple", new d(32, 11));
        M = aVar36;
        N = new HashMap();
        a[] aVarArr = {aVar, aVar2, aVar3, aVar4, aVar5, aVar6, aVar7, aVar8, aVar9, aVar10, aVar11, aVar12, aVar13, aVar14, aVar15, aVar16, aVar17, aVar18, aVar19, aVar20, aVar21, aVar22, aVar23, aVar24, aVar25, aVar26, aVar27, aVar28, aVar29, aVar30, aVar31, aVar32, aVar33, aVar34, aVar35, aVar36};
        for (int i2 = 0; i2 < 36; i2++) {
            a aVar37 = aVarArr[i2];
            N.put(aVar37.a, aVar37);
        }
    }

    public a(Integer num, String str, d dVar) {
        this.a = num;
        this.b = str;
        this.c = dVar;
    }
}
