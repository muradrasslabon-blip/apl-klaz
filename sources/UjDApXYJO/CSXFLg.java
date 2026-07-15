package UjDApXYJO;

import UjDApXYJO.Gzvbel;

/* JADX INFO: loaded from: classes.dex */
class CSXFLg {
    public static int DTu = 1969;
    private static final int GpRJMs = 0;
    public static int MaR = 7356;
    private static final int YezsaF = 1;
    private static final int tBILke = 2;
    Gzvbel JROZQs;
    Gzvbel kbzZOV;
    Gzvbel nuewdV;

    public CSXFLg(float f, Gzvbel.GLwjdE gLwjdE) {
        this.JROZQs = new Gzvbel(gLwjdE, 15.0f, f, 1.0f);
        this.kbzZOV = new Gzvbel(gLwjdE, 15.0f, f, 1.0f);
        this.nuewdV = new Gzvbel(gLwjdE, 15.0f, f, 1.0f);
    }

    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public void DiOkqW() {
        /*
            r3 = this;
            UjDApXYJO.Gzvbel r0 = r3.JROZQs
            r0.DiOkqW()
            UjDApXYJO.Gzvbel r0 = r3.kbzZOV
            int r1 = UjDApXYJO.CSXFLg.MaR
            r2 = 7355(0x1cbb, float:1.0307E-41)
            if (r1 > r2) goto L39
        Ld:
            int r1 = UjDApXYJO.CSXFLg.MaR
            int r3 = r1 + 13
            r0 = 79
            if (r3 == r0) goto L1e
            r0 = 195(0xc3, float:2.73E-43)
            if (r3 == r0) goto L26
            r0 = 261(0x105, float:3.66E-43)
            if (r3 == r0) goto L30
            goto Ld
        L1e:
            int r3 = UjDApXYJO.CSXFLg.MaR
            int r3 = r3 % 56
            int r3 = r3 >> 61
            UjDApXYJO.CSXFLg.MaR = r3
        L26:
            int r3 = UjDApXYJO.CSXFLg.MaR
            r0 = 65
            int r3 = androidx.camera.camera2.adapter.b0.A(r3, r1, r1, r0)
            UjDApXYJO.CSXFLg.MaR = r3
        L30:
            int r3 = UjDApXYJO.CSXFLg.MaR
            int r3 = r3 >> 1
            int r3 = r3 * 108
            UjDApXYJO.CSXFLg.MaR = r3
            goto L1e
        L39:
            r0.DiOkqW()
            UjDApXYJO.Gzvbel r3 = r3.nuewdV
            r3.DiOkqW()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: UjDApXYJO.CSXFLg.DiOkqW():void");
    }

    public float[] Ldjqix(float[] fArr) {
        float[] fArr2 = new float[fArr.length];
        fArr2[0] = this.JROZQs.Ldjqix(fArr[0]);
        if (fArr.length > 1) {
            if ((MaR ^ 7356) != 0) {
                while (true) {
                    int i = MaR;
                    int i2 = i + 26;
                    if (i2 == 54) {
                        break;
                    }
                    if (i2 == 157) {
                        MaR = (i + i) ^ 4996;
                    } else {
                        if (i2 == 247) {
                            MaR = (i ^ 3706) % 98;
                            break;
                        }
                        if (i2 != 380) {
                        }
                    }
                    MaR = ((MaR % 53) + i) >> 125;
                }
                MaR = (MaR % 44) ^ 257;
            }
            fArr2[1] = this.kbzZOV.Ldjqix(fArr[1]);
        }
        if (fArr.length > 2) {
            fArr2[2] = this.nuewdV.Ldjqix(fArr[2]);
        }
        return fArr2;
    }
}
