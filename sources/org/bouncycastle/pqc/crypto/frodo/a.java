package org.bouncycastle.pqc.crypto.frodo;

import com.google.android.gms.fido.fido2.api.common.UserVerificationMethods;
import org.bouncycastle.crypto.digests.j;

/* JADX INFO: loaded from: classes5.dex */
public final class a implements org.bouncycastle.crypto.a {
    public static final a a;
    public static final a b;
    public static final a c;
    public static final a d;
    public static final a e;
    public static final a f;

    static {
        new j(UserVerificationMethods.USER_VERIFY_PATTERN);
        a = new a();
        new j(UserVerificationMethods.USER_VERIFY_PATTERN);
        b = new a();
        new j(UserVerificationMethods.USER_VERIFY_HANDPRINT);
        c = new a();
        new j(UserVerificationMethods.USER_VERIFY_HANDPRINT);
        d = new a();
        new j(UserVerificationMethods.USER_VERIFY_HANDPRINT);
        e = new a();
        new j(UserVerificationMethods.USER_VERIFY_HANDPRINT);
        f = new a();
    }
}
