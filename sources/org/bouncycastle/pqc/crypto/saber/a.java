package org.bouncycastle.pqc.crypto.saber;

import com.google.android.gms.fido.fido2.api.common.UserVerificationMethods;
import org.bouncycastle.crypto.digests.f;
import org.bouncycastle.crypto.digests.g;
import org.bouncycastle.crypto.digests.h;
import org.bouncycastle.crypto.digests.j;
import org.bouncycastle.crypto.e;

/* JADX INFO: loaded from: classes5.dex */
public final class a implements org.bouncycastle.crypto.a {
    public static final a a = new a(false);
    public static final a b = new a(false);
    public static final a c = new a(false);
    public static final a d = new a(false);
    public static final a e = new a(false);
    public static final a f = new a(false);
    public static final a g = new a(false);
    public static final a h = new a(false);
    public static final a i = new a(false);
    public static final a j = new a(true);
    public static final a k = new a(true);
    public static final a l = new a(true);
    public static final a m = new a(false);
    public static final a n = new a(false);
    public static final a o = new a(false);
    public static final a p = new a(true);
    public static final a q = new a(true);
    public static final a r = new a(true);

    public a(boolean z) {
        if (z) {
            new f();
            new g(1);
            ((e) org.bouncycastle.crypto.g.c.get()).getClass();
        } else {
            new j(UserVerificationMethods.USER_VERIFY_PATTERN);
            new h(UserVerificationMethods.USER_VERIFY_HANDPRINT);
            new h(512);
        }
    }
}
