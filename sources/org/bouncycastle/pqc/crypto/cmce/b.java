package org.bouncycastle.pqc.crypto.cmce;

import com.google.android.gms.fido.fido2.api.common.UserVerificationMethods;

/* JADX INFO: loaded from: classes5.dex */
public final class b implements org.bouncycastle.crypto.a {
    public static final b d = new b(12, 3488, 64, "mceliece348864", false);
    public static final b e = new b(12, 3488, 64, "mceliece348864f", true);
    public static final b f = new b(13, 4608, 96, "mceliece460896", false);
    public static final b g = new b(13, 4608, 96, "mceliece460896f", true);
    public static final b h = new b(13, 6688, UserVerificationMethods.USER_VERIFY_PATTERN, "mceliece6688128", false);
    public static final b i = new b(13, 6688, UserVerificationMethods.USER_VERIFY_PATTERN, "mceliece6688128f", true);
    public static final b j = new b(13, 6960, 119, "mceliece6960119", false);
    public static final b k = new b(13, 6960, 119, "mceliece6960119f", true);
    public static final b l = new b(13, 8192, UserVerificationMethods.USER_VERIFY_PATTERN, "mceliece8192128", false);
    public static final b m = new b(13, 8192, UserVerificationMethods.USER_VERIFY_PATTERN, "mceliece8192128f", true);
    public final String a;
    public final int b;
    public final a c;

    public b(int i2, int i3, int i4, String str, boolean z) {
        this.a = str;
        this.b = i4;
        a aVar = new a();
        aVar.j = z;
        aVar.a = i3;
        aVar.b = i4;
        aVar.c = i2;
        aVar.d = i4 * 2;
        int i5 = i4 * i2;
        aVar.e = i5;
        aVar.f = i3 - i5;
        char c = 1;
        aVar.g = (1 << i2) - 1;
        aVar.h = i2 == 12 ? new e(0) : new e(c == true ? 1 : 0);
        aVar.i = i4 % 8 != 0;
        this.c = aVar;
    }
}
