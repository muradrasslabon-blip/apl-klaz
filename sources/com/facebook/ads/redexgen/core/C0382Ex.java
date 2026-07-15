package com.facebook.ads.redexgen.core;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Ex, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes2.dex */
public final class C0382Ex {
    public static String[] A05 = {"LpJTwMN2G", "VgMO4aUKUhad1vQS8qeWccWG6TZwybQB", "ACcLkDhyx", "Vz4L8Yk2qa8xi00BpA99exXw347yn2OW", "M93qmyVYUpuFuHp", "Ixo", "WCFkueysi57ip8GEP7BFiSRGMX4T5ofH", "LFY6A3GYQmBEHARGrOHSwwc2jPi1aXj0"};
    public final int A00;
    public final C1847pY A01;
    public final Object A02;
    public final C02147s[] A03;
    public final InterfaceC1704nE[] A04;

    public C0382Ex(C02147s[] c02147sArr, InterfaceC1704nE[] interfaceC1704nEArr, C1847pY c1847pY, Object obj) {
        this.A03 = c02147sArr;
        this.A04 = (InterfaceC1704nE[]) interfaceC1704nEArr.clone();
        this.A01 = c1847pY;
        this.A02 = obj;
        this.A00 = c02147sArr.length;
    }

    public final boolean A00(int i) {
        return this.A03[i] != null;
    }

    public final boolean A01(C0382Ex c0382Ex, int i) {
        if (c0382Ex == null) {
            return false;
        }
        C02147s[] c02147sArr = this.A03;
        if (A05[5].length() == 3) {
            A05[1] = "2a41zxf8OUQisEdMYeAN8aC4JNcLEgEy";
            if (!C5C.A1E(c02147sArr[i], c0382Ex.A03[i])) {
                return false;
            }
            InterfaceC1704nE interfaceC1704nE = this.A04[i];
            InterfaceC1704nE interfaceC1704nE2 = c0382Ex.A04[i];
            String[] strArr = A05;
            if (strArr[2].length() == strArr[0].length()) {
                A05[4] = "ShAZgc6gkhlm9OR";
                return C5C.A1E(interfaceC1704nE, interfaceC1704nE2);
            }
        }
        throw new RuntimeException();
    }
}
