package org.bouncycastle.jce.provider;

import java.security.PrivilegedAction;
import java.security.Provider;

/* JADX INFO: loaded from: classes5.dex */
public final class a implements PrivilegedAction {
    public final /* synthetic */ String a;
    public final /* synthetic */ String b;
    public final /* synthetic */ String c;
    public final /* synthetic */ b d;

    public a(b bVar, String str, String str2, String str3) {
        this.d = bVar;
        this.a = str;
        this.b = str2;
        this.c = str3;
    }

    @Override // java.security.PrivilegedAction
    public final Object run() {
        String str = this.a;
        String str2 = this.b;
        b bVar = this.d;
        Provider.Service service = super/*java.security.Provider*/.getService(str, str2);
        if (service == null || service.getClassName() == null) {
            return null;
        }
        bVar.a.put(this.c, service);
        bVar.remove(service.getType() + "." + service.getAlgorithm());
        bVar.putService(service);
        return service;
    }
}
