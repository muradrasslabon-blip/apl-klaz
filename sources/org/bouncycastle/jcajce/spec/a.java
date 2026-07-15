package org.bouncycastle.jcajce.spec;

import com.braze.models.r;
import java.security.spec.AlgorithmParameterSpec;
import java.util.HashMap;
import org.bouncycastle.util.f;

/* JADX INFO: loaded from: classes5.dex */
public final class a implements AlgorithmParameterSpec {
    public static final HashMap b;
    public final String a;

    static {
        a aVar = new a("ML-KEM-512");
        a aVar2 = new a("ML-KEM-768");
        a aVar3 = new a("ML-KEM-1024");
        HashMap map = new HashMap();
        b = map;
        map.put("ml-kem-512", aVar);
        map.put("ml-kem-768", aVar2);
        map.put("ml-kem-1024", aVar3);
        map.put("kyber512", aVar);
        map.put("kyber768", aVar2);
        map.put("kyber1024", aVar3);
    }

    public a(String str) {
        this.a = str;
    }

    public static a a(String str) {
        if (str == null) {
            r.c("name cannot be null");
            return null;
        }
        a aVar = (a) b.get(f.b(str));
        if (aVar != null) {
            return aVar;
        }
        com.google.gson.internal.b.n("unknown parameter name: ".concat(str));
        return null;
    }
}
