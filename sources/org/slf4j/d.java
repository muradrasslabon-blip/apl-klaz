package org.slf4j;

import com.amazon.device.ads.DtbConstants;
import com.braze.l1;
import com.google.android.gms.fido.fido2.api.common.UserVerificationMethods;
import io.ktor.serialization.f;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.net.URL;
import java.security.AccessController;
import java.security.PrivilegedAction;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Enumeration;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.ServiceConfigurationError;
import java.util.ServiceLoader;
import java.util.concurrent.LinkedBlockingQueue;
import org.slf4j.helpers.e;
import org.slf4j.helpers.g;
import org.slf4j.helpers.h;
import org.slf4j.helpers.i;
import org.slf4j.helpers.j;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
public abstract class d {
    public static volatile int a;
    public static final j b = new j();
    public static final org.slf4j.helpers.d c = new org.slf4j.helpers.d();
    public static final boolean d;
    public static volatile org.slf4j.spi.b e;
    public static final String[] f;

    static {
        String property;
        try {
            property = System.getProperty("slf4j.detectLoggerNameMismatch");
        } catch (SecurityException unused) {
            property = null;
        }
        d = property == null ? false : property.equalsIgnoreCase("true");
        f = new String[]{DtbConstants.APS_ADAPTER_VERSION_2};
    }

    public static ArrayList a() {
        ArrayList arrayList = new ArrayList();
        final ClassLoader classLoader = d.class.getClassLoader();
        String property = System.getProperty("slf4j.provider");
        org.slf4j.spi.b bVar = null;
        if (property != null && !property.isEmpty()) {
            try {
                g.d("Attempting to load provider \"" + property + "\" specified via \"slf4j.provider\" system property");
                bVar = (org.slf4j.spi.b) classLoader.loadClass(property).getConstructor(null).newInstance(null);
            } catch (ClassCastException e2) {
                g.b("Specified SLF4JServiceProvider (" + property + ") does not implement SLF4JServiceProvider interface", e2);
            } catch (ClassNotFoundException e3) {
                e = e3;
                g.b("Failed to instantiate the specified SLF4JServiceProvider (" + property + ")", e);
            } catch (IllegalAccessException e4) {
                e = e4;
                g.b("Failed to instantiate the specified SLF4JServiceProvider (" + property + ")", e);
            } catch (InstantiationException e5) {
                e = e5;
                g.b("Failed to instantiate the specified SLF4JServiceProvider (" + property + ")", e);
            } catch (NoSuchMethodException e6) {
                e = e6;
                g.b("Failed to instantiate the specified SLF4JServiceProvider (" + property + ")", e);
            } catch (InvocationTargetException e7) {
                e = e7;
                g.b("Failed to instantiate the specified SLF4JServiceProvider (" + property + ")", e);
            }
        }
        if (bVar != null) {
            arrayList.add(bVar);
            return arrayList;
        }
        Iterator it = (System.getSecurityManager() == null ? ServiceLoader.load(org.slf4j.spi.b.class, classLoader) : (ServiceLoader) AccessController.doPrivileged(new PrivilegedAction() { // from class: org.slf4j.c
            @Override // java.security.PrivilegedAction
            public final Object run() {
                return ServiceLoader.load(org.slf4j.spi.b.class, classLoader);
            }
        })).iterator();
        while (it.hasNext()) {
            try {
                arrayList.add((org.slf4j.spi.b) it.next());
            } catch (ServiceConfigurationError e8) {
                g.a("A service provider failed to instantiate:\n" + e8.getMessage());
            }
        }
        return arrayList;
    }

    public static b b(String str) {
        return c().a().a(str);
    }

    public static org.slf4j.spi.b c() {
        if (a == 0) {
            synchronized (d.class) {
                try {
                    if (a == 0) {
                        a = 1;
                        d();
                    }
                } finally {
                }
            }
        }
        int i = a;
        if (i == 1) {
            return b;
        }
        if (i == 2) {
            l1.a("org.slf4j.LoggerFactory in failed state. Original exception was thrown EARLIER. See also https://www.slf4j.org/codes.html#unsuccessfulInit");
            return null;
        }
        if (i == 3) {
            return e;
        }
        if (i == 4) {
            return c;
        }
        l1.a("Unreachable code");
        return null;
    }

    public static final void d() {
        try {
            ArrayList arrayListA = a();
            h(arrayListA);
            if (arrayListA.isEmpty()) {
                a = 4;
                g.f("No SLF4J providers were found.");
                g.f("Defaulting to no-operation (NOP) logger implementation");
                g.f("See https://www.slf4j.org/codes.html#noProviders for further details.");
                LinkedHashSet linkedHashSet = new LinkedHashSet();
                try {
                    ClassLoader classLoader = d.class.getClassLoader();
                    Enumeration<URL> systemResources = classLoader == null ? ClassLoader.getSystemResources("org/slf4j/impl/StaticLoggerBinder.class") : classLoader.getResources("org/slf4j/impl/StaticLoggerBinder.class");
                    while (systemResources.hasMoreElements()) {
                        linkedHashSet.add(systemResources.nextElement());
                    }
                } catch (IOException e2) {
                    g.b("Error getting resources from path", e2);
                }
                g(linkedHashSet);
            } else {
                e = (org.slf4j.spi.b) arrayListA.get(0);
                org.slf4j.spi.a aVarC = e.c();
                if (aVarC != null) {
                    f.a = aVarC;
                }
                e.getClass();
                a = 3;
                f(arrayListA);
            }
            e();
            if (a == 3) {
                try {
                    String strB = e.b();
                    boolean z = false;
                    for (String str : f) {
                        if (strB.startsWith(str)) {
                            z = true;
                        }
                    }
                    if (z) {
                        return;
                    }
                    g.f("The requested version " + strB + " by your slf4j provider is not compatible with " + Arrays.asList(f).toString());
                    g.f("See https://www.slf4j.org/codes.html#version_mismatch for further details.");
                } catch (Throwable th) {
                    g.b("Unexpected problem occurred during version sanity check", th);
                }
            }
        } catch (Exception e3) {
            a = 2;
            g.b("Failed to instantiate SLF4J LoggerFactory", e3);
            okhttp3.internal.f.l("Unexpected initialization failure", e3);
        }
    }

    public static void e() {
        j jVar = b;
        synchronized (jVar) {
            try {
                jVar.a.a = true;
                i iVar = jVar.a;
                iVar.getClass();
                for (h hVar : new ArrayList(iVar.b.values())) {
                    hVar.b = b(hVar.a);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        LinkedBlockingQueue linkedBlockingQueue = b.a.c;
        int size = linkedBlockingQueue.size();
        ArrayList<org.slf4j.event.c> arrayList = new ArrayList(UserVerificationMethods.USER_VERIFY_PATTERN);
        int i = 0;
        while (linkedBlockingQueue.drainTo(arrayList, UserVerificationMethods.USER_VERIFY_PATTERN) != 0) {
            for (org.slf4j.event.c cVar : arrayList) {
                if (cVar != null) {
                    h hVar2 = cVar.b;
                    String str = hVar2.a;
                    if (hVar2.b == null) {
                        l1.a("Delegate logger cannot be null at this state.");
                        return;
                    } else if (!(hVar2.b instanceof org.slf4j.helpers.b)) {
                        if (!hVar2.l()) {
                            g.f(str);
                        } else if (hVar2.e(cVar.a) && hVar2.l()) {
                            try {
                                hVar2.d.invoke(hVar2.b, cVar);
                            } catch (IllegalAccessException | IllegalArgumentException | InvocationTargetException unused) {
                            }
                        }
                    }
                }
                int i2 = i + 1;
                if (i == 0) {
                    if (cVar.b.l()) {
                        g.f("A number (" + size + ") of logging calls during the initialization phase have been intercepted and are");
                        g.f("now being replayed. These are subject to the filtering rules of the underlying logging system.");
                        g.f("See also https://www.slf4j.org/codes.html#replay");
                    } else if (!(cVar.b.b instanceof org.slf4j.helpers.b)) {
                        g.f("The following set of substitute loggers may have been accessed");
                        g.f("during the initialization phase. Logging calls during this");
                        g.f("phase were not honored. However, subsequent logging calls to these");
                        g.f("loggers will work as normally expected.");
                        g.f("See also https://www.slf4j.org/codes.html#substituteLogger");
                    }
                }
                i = i2;
            }
            arrayList.clear();
        }
        i iVar2 = b.a;
        iVar2.b.clear();
        iVar2.c.clear();
    }

    public static void f(ArrayList arrayList) {
        if (arrayList.isEmpty()) {
            l1.a("No providers were found which is impossible after successful initialization.");
            return;
        }
        if (arrayList.size() > 1) {
            g.d("Actual provider is of type [" + arrayList.get(0) + "]");
            return;
        }
        String str = "Connected with provider of type [" + ((org.slf4j.spi.b) arrayList.get(0)).getClass().getName() + "]";
        if (g.e(e.DEBUG)) {
            g.c().println("SLF4J(D): ".concat(str));
        }
    }

    public static void g(LinkedHashSet linkedHashSet) {
        if (linkedHashSet.isEmpty()) {
            return;
        }
        g.f("Class path contains SLF4J bindings targeting slf4j-api versions 1.7.x or earlier.");
        Iterator it = linkedHashSet.iterator();
        while (it.hasNext()) {
            g.f("Ignoring binding found at [" + ((URL) it.next()) + "]");
        }
        g.f("See https://www.slf4j.org/codes.html#ignoredBindings for an explanation.");
    }

    public static void h(ArrayList arrayList) {
        if (arrayList.size() > 1) {
            g.f("Class path contains multiple SLF4J providers.");
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                g.f("Found provider [" + ((org.slf4j.spi.b) it.next()) + "]");
            }
            g.f("See https://www.slf4j.org/codes.html#multiple_bindings for an explanation.");
        }
    }
}
