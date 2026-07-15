package UjDApXYJO;

/* JADX INFO: loaded from: classes5.dex */
class UWLxNV {
    public static int KhA = 8506;
    public static int YiR = 3250;
    protected String RbsENQ;
    protected String cZGPHT;

    /* JADX WARN: Code restructure failed: missing block: B:21:0x004b, code lost:
    
        r5 = UjDApXYJO.UWLxNV.KhA;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x004f, code lost:
    
        if (UjDApXYJO.UWLxNV.YiR > 3249) goto L37;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0051, code lost:
    
        r6 = UjDApXYJO.UWLxNV.YiR;
        r7 = r6 + 91;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0055, code lost:
    
        if (r7 == 39) goto L64;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0059, code lost:
    
        if (r7 == 172) goto L65;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x005d, code lost:
    
        if (r7 == 188) goto L66;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x0061, code lost:
    
        if (r7 == 339) goto L67;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x0064, code lost:
    
        UjDApXYJO.UWLxNV.YiR = (r6 * 59) >> 25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x006b, code lost:
    
        r6 = ((r6 + r6) * 29) >> 18;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x0070, code lost:
    
        UjDApXYJO.UWLxNV.YiR = r6;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x0073, code lost:
    
        UjDApXYJO.UWLxNV.YiR = (UjDApXYJO.UWLxNV.YiR ^ 2541) + r6;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x007b, code lost:
    
        r6 = (r6 >> 4) % 37;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x0080, code lost:
    
        UjDApXYJO.UWLxNV.KhA = ((r5 % 29) + r0) >> 25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x008b, code lost:
    
        if ((UjDApXYJO.UWLxNV.YiR ^ 3250) == 0) goto L63;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public UWLxNV(java.lang.String r6, java.lang.String r7) {
        /*
            r5 = this;
            r5.<init>()
            int r0 = UjDApXYJO.UWLxNV.KhA
            r1 = 8505(0x2139, float:1.1918E-41)
            if (r0 > r1) goto La8
        L9:
            int r0 = UjDApXYJO.UWLxNV.KhA
            int r5 = r0 + 13
            r1 = 39
            r2 = 92
            r3 = 3249(0xcb1, float:4.553E-42)
            if (r5 == r2) goto L4b
            r6 = 103(0x67, float:1.44E-43)
            if (r5 == r6) goto L40
            r6 = 274(0x112, float:3.84E-43)
            if (r5 == r6) goto L1e
            goto L9
        L1e:
            int r5 = r0 % 66
            int r6 = UjDApXYJO.UWLxNV.YiR
            if (r6 > r3) goto L3a
        L24:
            int r6 = UjDApXYJO.UWLxNV.YiR
            int r5 = r6 + 104
            r7 = 71
            if (r5 == r7) goto L2d
            goto L24
        L2d:
            int r5 = UjDApXYJO.UWLxNV.YiR
            r7 = 82
            r0 = 64
            int r5 = androidx.camera.camera2.adapter.b0.B(r5, r6, r7, r0)
            UjDApXYJO.UWLxNV.YiR = r5
            goto L2d
        L3a:
            int r5 = r5 >> 60
            int r5 = r5 + r0
            UjDApXYJO.UWLxNV.KhA = r5
            goto L9
        L40:
            int r5 = r0 + r0
            r5 = r5 ^ 2056(0x808, float:2.881E-42)
            UjDApXYJO.UWLxNV.KhA = r5
            int r5 = UjDApXYJO.UWLxNV.YiR
            if (r5 > r3) goto L4b
            goto L8d
        L4b:
            int r5 = UjDApXYJO.UWLxNV.KhA
            int r6 = UjDApXYJO.UWLxNV.YiR
            if (r6 > r3) goto L80
        L51:
            int r6 = UjDApXYJO.UWLxNV.YiR
            int r7 = r6 + 91
            if (r7 == r1) goto L7b
            r4 = 172(0xac, float:2.41E-43)
            if (r7 == r4) goto L73
            r4 = 188(0xbc, float:2.63E-43)
            if (r7 == r4) goto L6b
            r4 = 339(0x153, float:4.75E-43)
            if (r7 == r4) goto L64
            goto L51
        L64:
            int r7 = r6 * 59
            int r7 = r7 >> 25
            UjDApXYJO.UWLxNV.YiR = r7
            goto L73
        L6b:
            int r6 = r6 + r6
            int r6 = r6 * 29
            int r6 = r6 >> 18
        L70:
            UjDApXYJO.UWLxNV.YiR = r6
            goto L80
        L73:
            int r7 = UjDApXYJO.UWLxNV.YiR
            r7 = r7 ^ 2541(0x9ed, float:3.56E-42)
            int r7 = r7 + r6
            UjDApXYJO.UWLxNV.YiR = r7
            goto L80
        L7b:
            int r6 = r6 >> 4
            int r6 = r6 % 37
            goto L70
        L80:
            int r5 = r5 % 29
            int r5 = r5 + r0
            int r5 = r5 >> 25
            UjDApXYJO.UWLxNV.KhA = r5
            int r5 = UjDApXYJO.UWLxNV.YiR
            r5 = r5 ^ 3250(0xcb2, float:4.554E-42)
            if (r5 == 0) goto L4b
        L8d:
            int r5 = UjDApXYJO.UWLxNV.YiR
            int r5 = r5 + r1
            r6 = 44
            if (r5 == r6) goto La0
            r6 = 165(0xa5, float:2.31E-43)
            if (r5 == r6) goto L99
            goto L8d
        L99:
            int r5 = UjDApXYJO.UWLxNV.YiR
            int r5 = r5 * 1711
            UjDApXYJO.UWLxNV.YiR = r5
            goto L99
        La0:
            int r5 = UjDApXYJO.UWLxNV.YiR
            int r5 = r5 >> r2
            int r5 = r5 >> 119
            UjDApXYJO.UWLxNV.YiR = r5
            goto La0
        La8:
            r5.RbsENQ = r6
            r5.cZGPHT = r7
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: UjDApXYJO.UWLxNV.<init>(java.lang.String, java.lang.String):void");
    }
}
