package org.bouncycastle.jcajce.provider.symmetric.util;

import de.kleinanzeigen.imagepicker.editor.composables.i;
import java.io.Serializable;
import java.security.PrivilegedAction;
import java.security.Security;
import java.util.logging.Level;
import java.util.logging.Logger;
import org.bouncycastle.asn1.n;
import org.bouncycastle.crypto.CryptoServiceConstraintsException;
import org.bouncycastle.crypto.g;
import org.bouncycastle.jce.provider.b;
import org.bouncycastle.pqc.jcajce.provider.bike.c;

/* JADX INFO: loaded from: classes5.dex */
public final class a implements PrivilegedAction {
    public final /* synthetic */ int a;
    public final /* synthetic */ Serializable b;

    public /* synthetic */ a(int i, Serializable serializable) {
        this.a = i;
        this.b = serializable;
    }

    @Override // java.security.PrivilegedAction
    public final Object run() {
        String str;
        String str2;
        int i = this.a;
        Serializable serializable = this.b;
        switch (i) {
            case 0:
                try {
                    return ClassLoader.getSystemClassLoader().loadClass((String) serializable);
                } catch (Exception unused) {
                    return null;
                }
            case 1:
                try {
                    return Class.forName((String) serializable);
                } catch (Exception unused2) {
                    return null;
                }
            case 2:
                return Security.getProperty((String) serializable);
            case 3:
                return System.getProperty((String) serializable);
            default:
                b bVar = (b) serializable;
                b.d("org.bouncycastle.jcajce.provider.digest.", b.k);
                b.d("org.bouncycastle.jcajce.provider.symmetric.", b.f);
                b.d("org.bouncycastle.jcajce.provider.symmetric.", b.g);
                org.bouncycastle.crypto.b[] bVarArr = b.h;
                int i2 = 0;
                for (int i3 = 0; i3 != bVarArr.length; i3++) {
                    org.bouncycastle.crypto.b bVar2 = bVarArr[i3];
                    try {
                        g.a();
                        b.e("org.bouncycastle.jcajce.provider.symmetric.", bVar2.a());
                    } catch (CryptoServiceConstraintsException unused3) {
                        Logger logger = b.b;
                        if (logger.isLoggable(Level.FINE)) {
                            logger.fine("service for " + bVar2.a() + " ignored due to constraints");
                        }
                    }
                }
                b.d("org.bouncycastle.jcajce.provider.asymmetric.", b.i);
                b.d("org.bouncycastle.jcajce.provider.asymmetric.", b.j);
                b.d("org.bouncycastle.jcajce.provider.keystore.", b.l);
                b.d("org.bouncycastle.jcajce.provider.drbg.", b.m);
                i.D(org.bouncycastle.asn1.bc.a.g);
                i.D(org.bouncycastle.asn1.bc.a.h);
                i.D(org.bouncycastle.asn1.bc.a.i);
                i.D(org.bouncycastle.asn1.bc.a.j);
                i.D(org.bouncycastle.asn1.bc.a.k);
                i.D(org.bouncycastle.asn1.bc.a.l);
                i.D(org.bouncycastle.asn1.bc.a.m);
                i.D(org.bouncycastle.asn1.bc.a.n);
                i.D(org.bouncycastle.asn1.bc.a.o);
                i.D(org.bouncycastle.asn1.bc.a.p);
                i.D(org.bouncycastle.asn1.bc.a.q);
                i.D(org.bouncycastle.asn1.bc.a.r);
                i.D(org.bouncycastle.asn1.bc.a.s);
                i.D(org.bouncycastle.asn1.bc.a.t);
                i.D(org.bouncycastle.asn1.bc.a.u);
                i.D(org.bouncycastle.asn1.bc.a.v);
                i.D(org.bouncycastle.asn1.bc.a.w);
                i.D(org.bouncycastle.asn1.bc.a.x);
                i.D(org.bouncycastle.asn1.bc.a.y);
                i.D(org.bouncycastle.asn1.bc.a.z);
                i.D(org.bouncycastle.asn1.bc.a.A);
                i.D(org.bouncycastle.asn1.bc.a.B);
                i.D(org.bouncycastle.asn1.bc.a.C);
                i.D(org.bouncycastle.asn1.bc.a.D);
                i.D(org.bouncycastle.asn1.bc.a.E);
                i.D(org.bouncycastle.asn1.bc.a.F);
                i.D(org.bouncycastle.asn1.bc.a.G);
                i.D(org.bouncycastle.asn1.bc.a.H);
                i.D(org.bouncycastle.asn1.bc.a.I);
                i.D(org.bouncycastle.asn1.bc.a.J);
                i.D(org.bouncycastle.asn1.bc.a.K);
                i.D(org.bouncycastle.asn1.bc.a.L);
                i.D(org.bouncycastle.asn1.bc.a.M);
                i.D(org.bouncycastle.asn1.bc.a.N);
                i.D(org.bouncycastle.asn1.bc.a.O);
                i.D(org.bouncycastle.asn1.bc.a.P);
                i.D(org.bouncycastle.asn1.bc.a.Q);
                i.D(org.bouncycastle.asn1.bc.a.T);
                i.D(org.bouncycastle.asn1.bc.a.V);
                b.c(org.bouncycastle.asn1.bc.a.X, new c(7));
                i.D(new n("1.3.9999.6.4.10"));
                i.D(org.bouncycastle.asn1.bc.a.Y);
                i.D(org.bouncycastle.asn1.bc.a.a0);
                i.D(org.bouncycastle.asn1.bc.a.c0);
                b.c(org.bouncycastle.pqc.asn1.g.b, new c(6));
                b.c(org.bouncycastle.pqc.asn1.g.c, new c(3));
                int i4 = 8;
                b.c(org.bouncycastle.pqc.asn1.g.d, new c(i4));
                b.c(org.bouncycastle.internal.asn1.isara.a.a, new c(i4));
                int i5 = 9;
                b.c(org.bouncycastle.pqc.asn1.g.e, new c(i5));
                b.c(org.bouncycastle.internal.asn1.isara.a.b, new c(i5));
                b.c(org.bouncycastle.asn1.pkcs.a.c, new c(2));
                b.c(org.bouncycastle.asn1.bc.a.f0, new c(5));
                b.c(org.bouncycastle.asn1.bc.a.s0, new org.bouncycastle.pqc.jcajce.provider.falcon.c());
                b.c(org.bouncycastle.asn1.bc.a.t0, new org.bouncycastle.pqc.jcajce.provider.falcon.c());
                b.c(org.bouncycastle.asn1.nist.a.R, new org.bouncycastle.jcajce.provider.asymmetric.mlkem.c());
                b.c(org.bouncycastle.asn1.nist.a.S, new org.bouncycastle.jcajce.provider.asymmetric.mlkem.c());
                b.c(org.bouncycastle.asn1.nist.a.T, new org.bouncycastle.jcajce.provider.asymmetric.mlkem.c());
                b.c(org.bouncycastle.asn1.bc.a.u0, new org.bouncycastle.pqc.jcajce.provider.dilithium.c());
                b.c(org.bouncycastle.asn1.bc.a.v0, new org.bouncycastle.pqc.jcajce.provider.dilithium.c());
                b.c(org.bouncycastle.asn1.bc.a.w0, new org.bouncycastle.pqc.jcajce.provider.dilithium.c());
                b.c(org.bouncycastle.asn1.bc.a.x0, new org.bouncycastle.pqc.jcajce.provider.dilithium.c());
                b.c(org.bouncycastle.asn1.bc.a.y0, new org.bouncycastle.pqc.jcajce.provider.dilithium.c());
                b.c(org.bouncycastle.asn1.bc.a.z0, new org.bouncycastle.pqc.jcajce.provider.dilithium.c());
                int i6 = 1;
                b.c(org.bouncycastle.asn1.bc.a.J0, new c(i6));
                b.c(org.bouncycastle.asn1.bc.a.L0, new c(i6));
                b.c(org.bouncycastle.asn1.bc.a.N0, new c(i6));
                b.c(org.bouncycastle.asn1.bc.a.P0, new c(i6));
                b.c(org.bouncycastle.asn1.bc.a.R0, new c(i6));
                b.c(org.bouncycastle.asn1.bc.a.S1, new c(i2));
                b.c(org.bouncycastle.asn1.bc.a.T1, new c(i2));
                b.c(org.bouncycastle.asn1.bc.a.U1, new c(i2));
                b.c(org.bouncycastle.asn1.bc.a.W1, new org.bouncycastle.pqc.jcajce.provider.hqc.c());
                b.c(org.bouncycastle.asn1.bc.a.X1, new org.bouncycastle.pqc.jcajce.provider.hqc.c());
                b.c(org.bouncycastle.asn1.bc.a.Y1, new org.bouncycastle.pqc.jcajce.provider.hqc.c());
                b.c(org.bouncycastle.asn1.bc.a.A1, new org.bouncycastle.pqc.jcajce.provider.kyber.c());
                b.c(org.bouncycastle.asn1.bc.a.B1, new org.bouncycastle.pqc.jcajce.provider.kyber.c());
                b.c(org.bouncycastle.asn1.bc.a.C1, new org.bouncycastle.pqc.jcajce.provider.kyber.c());
                int i7 = 4;
                b.c(org.bouncycastle.asn1.bc.a.u1, new c(i7));
                b.c(org.bouncycastle.asn1.bc.a.v1, new c(i7));
                b.c(org.bouncycastle.asn1.bc.a.w1, new c(i7));
                b.c(org.bouncycastle.asn1.bc.a.x1, new c(i7));
                b.c(org.bouncycastle.asn1.bc.a.a2, new org.bouncycastle.pqc.jcajce.provider.mayo.c());
                b.c(org.bouncycastle.asn1.bc.a.b2, new org.bouncycastle.pqc.jcajce.provider.mayo.c());
                b.c(org.bouncycastle.asn1.bc.a.c2, new org.bouncycastle.pqc.jcajce.provider.mayo.c());
                b.c(org.bouncycastle.asn1.bc.a.d2, new org.bouncycastle.pqc.jcajce.provider.mayo.c());
                i.B(org.bouncycastle.asn1.bc.a.f2);
                i.B(org.bouncycastle.asn1.bc.a.g2);
                i.B(org.bouncycastle.asn1.bc.a.h2);
                i.B(org.bouncycastle.asn1.bc.a.i2);
                i.B(org.bouncycastle.asn1.bc.a.j2);
                i.B(org.bouncycastle.asn1.bc.a.k2);
                i.B(org.bouncycastle.asn1.bc.a.l2);
                i.B(org.bouncycastle.asn1.bc.a.m2);
                i.B(org.bouncycastle.asn1.bc.a.n2);
                i.B(org.bouncycastle.asn1.bc.a.o2);
                i.B(org.bouncycastle.asn1.bc.a.p2);
                i.B(org.bouncycastle.asn1.bc.a.q2);
                i.B(org.bouncycastle.asn1.bc.a.v2);
                i.B(org.bouncycastle.asn1.bc.a.w2);
                i.B(org.bouncycastle.asn1.bc.a.x2);
                i.B(org.bouncycastle.asn1.bc.a.y2);
                i.B(org.bouncycastle.asn1.bc.a.z2);
                i.B(org.bouncycastle.asn1.bc.a.A2);
                i.B(org.bouncycastle.asn1.bc.a.B2);
                i.B(org.bouncycastle.asn1.bc.a.C2);
                i.B(org.bouncycastle.asn1.bc.a.D2);
                i.B(org.bouncycastle.asn1.bc.a.E2);
                i.B(org.bouncycastle.asn1.bc.a.F2);
                i.B(org.bouncycastle.asn1.bc.a.G2);
                i.B(org.bouncycastle.asn1.bc.a.H2);
                i.B(org.bouncycastle.asn1.bc.a.I2);
                i.B(org.bouncycastle.asn1.bc.a.J2);
                i.B(org.bouncycastle.asn1.bc.a.K2);
                i.B(org.bouncycastle.asn1.bc.a.L2);
                i.B(org.bouncycastle.asn1.bc.a.M2);
                i.B(org.bouncycastle.asn1.bc.a.N2);
                i.B(org.bouncycastle.asn1.bc.a.O2);
                i.B(org.bouncycastle.asn1.bc.a.P2);
                i.B(org.bouncycastle.asn1.bc.a.Q2);
                i.B(org.bouncycastle.asn1.bc.a.R2);
                i.B(org.bouncycastle.asn1.bc.a.S2);
                i.B(org.bouncycastle.asn1.bc.a.T2);
                i.B(org.bouncycastle.asn1.bc.a.U2);
                i.B(org.bouncycastle.asn1.bc.a.V2);
                b.c(org.bouncycastle.asn1.bc.a.W2, new org.bouncycastle.pqc.jcajce.provider.snova.c());
                bVar.put("X509Store.CERTIFICATE/COLLECTION", "org.bouncycastle.jce.provider.X509StoreCertCollection");
                bVar.put("X509Store.ATTRIBUTECERTIFICATE/COLLECTION", "org.bouncycastle.jce.provider.X509StoreAttrCertCollection");
                bVar.put("X509Store.CRL/COLLECTION", "org.bouncycastle.jce.provider.X509StoreCRLCollection");
                bVar.put("X509Store.CERTIFICATEPAIR/COLLECTION", "org.bouncycastle.jce.provider.X509StoreCertPairCollection");
                bVar.put("X509Store.CERTIFICATE/LDAP", "org.bouncycastle.jce.provider.X509StoreLDAPCerts");
                bVar.put("X509Store.CRL/LDAP", "org.bouncycastle.jce.provider.X509StoreLDAPCRLs");
                bVar.put("X509Store.ATTRIBUTECERTIFICATE/LDAP", "org.bouncycastle.jce.provider.X509StoreLDAPAttrCerts");
                bVar.put("X509Store.CERTIFICATEPAIR/LDAP", "org.bouncycastle.jce.provider.X509StoreLDAPCertPairs");
                bVar.put("X509StreamParser.CERTIFICATE", "org.bouncycastle.jce.provider.X509CertParser");
                bVar.put("X509StreamParser.ATTRIBUTECERTIFICATE", "org.bouncycastle.jce.provider.X509AttrCertParser");
                bVar.put("X509StreamParser.CRL", "org.bouncycastle.jce.provider.X509CRLParser");
                bVar.put("X509StreamParser.CERTIFICATEPAIR", "org.bouncycastle.jce.provider.X509CertPairParser");
                bVar.put("Cipher.BROKENPBEWITHMD5ANDDES", "org.bouncycastle.jce.provider.BrokenJCEBlockCipher$BrokePBEWithMD5AndDES");
                bVar.put("Cipher.BROKENPBEWITHSHA1ANDDES", "org.bouncycastle.jce.provider.BrokenJCEBlockCipher$BrokePBEWithSHA1AndDES");
                bVar.put("Cipher.OLDPBEWITHSHAANDTWOFISH-CBC", "org.bouncycastle.jce.provider.BrokenJCEBlockCipher$OldPBEWithSHAAndTwofish");
                Class cls = b.e;
                bVar.put("CertPathValidator.RFC3281", "org.bouncycastle.jce.provider.PKIXAttrCertPathValidatorSpi");
                bVar.put("CertPathBuilder.RFC3281", "org.bouncycastle.jce.provider.PKIXAttrCertPathBuilderSpi");
                if (cls != null) {
                    str = "org.bouncycastle.jce.provider.PKIXCertPathValidatorSpi_8";
                    bVar.put("CertPathValidator.RFC3280", "org.bouncycastle.jce.provider.PKIXCertPathValidatorSpi_8");
                    str2 = "org.bouncycastle.jce.provider.PKIXCertPathBuilderSpi_8";
                } else {
                    str = "org.bouncycastle.jce.provider.PKIXCertPathValidatorSpi";
                    bVar.put("CertPathValidator.RFC3280", "org.bouncycastle.jce.provider.PKIXCertPathValidatorSpi");
                    str2 = "org.bouncycastle.jce.provider.PKIXCertPathBuilderSpi";
                }
                bVar.put("CertPathBuilder.RFC3280", str2);
                bVar.put("CertPathValidator.PKIX", str);
                bVar.put("CertPathBuilder.PKIX", str2);
                bVar.put("CertStore.Collection", "org.bouncycastle.jce.provider.CertStoreCollectionSpi");
                bVar.put("CertStore.LDAP", "org.bouncycastle.jce.provider.X509LDAPCertStoreSpi");
                bVar.put("CertStore.Multi", "org.bouncycastle.jce.provider.MultiCertStoreSpi");
                bVar.put("Alg.Alias.CertStore.X509LDAP", "LDAP");
                return null;
        }
    }
}
