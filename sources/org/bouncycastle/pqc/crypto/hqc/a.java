package org.bouncycastle.pqc.crypto.hqc;

import com.google.android.gms.fido.fido2.api.common.UserVerificationMethods;

/* JADX INFO: loaded from: classes5.dex */
public final class a implements org.bouncycastle.crypto.a {
    public static final a b = new a("hqc-128", 384);
    public static final a c = new a("hqc-192", 640);
    public static final a d = new a("hqc-256", 640);
    public final String a;

    public a(String str, int i) {
        this.a = str;
        Math.ceil(i / UserVerificationMethods.USER_VERIFY_PATTERN);
    }
}
