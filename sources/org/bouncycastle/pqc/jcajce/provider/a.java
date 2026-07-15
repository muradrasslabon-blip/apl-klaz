package org.bouncycastle.pqc.jcajce.provider;

import androidx.camera.camera2.adapter.b0;
import java.security.AccessController;
import java.security.PrivilegedAction;

/* JADX INFO: loaded from: classes5.dex */
public final class a implements PrivilegedAction {
    public final /* synthetic */ int a = 1;

    public /* synthetic */ a() {
    }

    @Override // java.security.PrivilegedAction
    public final Object run() {
        Class<?> clsLoadClass;
        switch (this.a) {
            case 0:
                String[] strArr = b.a;
                for (int i = 0; i != strArr.length; i++) {
                    String strD = b0.d(strArr[i], "$Mappings", new StringBuilder("org.bouncycastle.pqc.jcajce.provider."));
                    try {
                        ClassLoader classLoader = b.class.getClassLoader();
                        clsLoadClass = classLoader != null ? classLoader.loadClass(strD) : (Class) AccessController.doPrivileged(new org.bouncycastle.jcajce.provider.symmetric.util.a(1, strD));
                    } catch (ClassNotFoundException unused) {
                        clsLoadClass = null;
                    }
                    if (clsLoadClass != null) {
                        try {
                            if (clsLoadClass.newInstance() == null) {
                                throw null;
                            }
                            throw new ClassCastException();
                        } catch (Exception e) {
                            throw new InternalError("cannot create instance of org.bouncycastle.pqc.jcajce.provider." + strArr[i] + "$Mappings : " + e);
                        }
                    }
                }
                return null;
            default:
                return System.getProperty("line.separator");
        }
    }

    public a(b bVar) {
    }
}
