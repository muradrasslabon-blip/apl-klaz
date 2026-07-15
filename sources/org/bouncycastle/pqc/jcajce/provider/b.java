package org.bouncycastle.pqc.jcajce.provider;

import java.security.AccessController;
import java.security.Provider;
import java.util.HashMap;

/* JADX INFO: loaded from: classes5.dex */
public final class b extends Provider {
    public static final String[] a;

    static {
        new HashMap();
        a = new String[]{"SPHINCS", "LMS", "NH", "XMSS", "SPHINCSPlus", "CMCE", "Frodo", "SABER", "Picnic", "NTRU", "Falcon", "Kyber", "Dilithium", "NTRUPrime", "BIKE", "HQC", "Rainbow", "Mayo", "Snova"};
    }

    public b() {
        super("BCPQC", 1.81d, "BouncyCastle Post-Quantum Security Provider v1.81");
        AccessController.doPrivileged(new a(this));
    }
}
