package com.facebook.ads.redexgen.core;

import com.facebook.ads.VideoAutoplayBehavior;
import com.google.ads.mediation.facebook.FacebookMediationAdapter;
import java.util.Arrays;
import javax.annotation.Nullable;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Vf, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes2.dex */
public final class EnumC0798Vf {
    public static byte[] A00;
    public static String[] A01 = {"t11qfTcdRX3vtzWg9o3D7yzOQIlsgekI", "6i20agDhmSdy9vSyuA65WoFMQBMnYQqu", "rdyvRl0mnrLy9iBwCAplKJJzDaMabc0M", "SOZt7VgRETJYcVg4", "xbstiP5KKiAzncux", "VTcuBCbEWMb14OGNQVtfuGUmCLIRmz1L", "NW0LuK6Vb9eH6jcO6lyYeFn7KSHSxynw", "5brGPIOfpSxIScBaveghLVMlb1271YeU"};
    public static final /* synthetic */ EnumC0798Vf[] A02;
    public static final EnumC0798Vf A03;
    public static final EnumC0798Vf A04;
    public static final EnumC0798Vf A05;

    public static String A01(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A00, i, i + i2);
        for (int i4 = 0; i4 < bArrCopyOfRange.length; i4++) {
            bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] ^ i3) ^ 33);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A02() {
        A00 = new byte[]{88, 89, 90, 93, 73, 80, 72, 98, 107, 107, 2, 3};
    }

    static {
        A02();
        A03 = new EnumC0798Vf(A01(0, 7, 61), 0);
        A05 = new EnumC0798Vf(A01(10, 2, FacebookMediationAdapter.ERROR_MAPPING_NATIVE_ASSETS), 1);
        A04 = new EnumC0798Vf(A01(7, 3, 12), 2);
        A02 = A03();
    }

    public EnumC0798Vf(String str, int i) {
    }

    public static VideoAutoplayBehavior A00(@Nullable EnumC0798Vf enumC0798Vf) {
        if (enumC0798Vf == null) {
            return VideoAutoplayBehavior.DEFAULT;
        }
        switch (enumC0798Vf.ordinal()) {
            case 0:
                VideoAutoplayBehavior videoAutoplayBehavior = VideoAutoplayBehavior.DEFAULT;
                if (A01[1].charAt(31) != 'u') {
                    throw new RuntimeException();
                }
                String[] strArr = A01;
                strArr[2] = "tGhoRPzzdwkU9rBMhrkq51QPgJKMKCG7";
                strArr[7] = "oLzw2E9OShYSASB843fXRAiyIcSfpUGD";
                return videoAutoplayBehavior;
            case 1:
                return VideoAutoplayBehavior.ON;
            case 2:
                return VideoAutoplayBehavior.OFF;
            default:
                return VideoAutoplayBehavior.DEFAULT;
        }
    }

    public static /* synthetic */ EnumC0798Vf[] A03() {
        EnumC0798Vf[] enumC0798VfArr = new EnumC0798Vf[3];
        enumC0798VfArr[0] = A03;
        if (A01[5].charAt(31) != 'L') {
            throw new RuntimeException();
        }
        String[] strArr = A01;
        strArr[3] = "zoiTRupMudK7uDXw";
        strArr[4] = "VFYrxWbIb3tlnjHn";
        enumC0798VfArr[1] = A05;
        enumC0798VfArr[2] = A04;
        return enumC0798VfArr;
    }

    public static EnumC0798Vf valueOf(String str) {
        return (EnumC0798Vf) Enum.valueOf(EnumC0798Vf.class, str);
    }

    public static EnumC0798Vf[] values() {
        return (EnumC0798Vf[]) A02.clone();
    }
}
