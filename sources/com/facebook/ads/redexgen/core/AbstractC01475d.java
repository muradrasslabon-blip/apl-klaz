package com.facebook.ads.redexgen.core;

import java.io.IOException;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.5d, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes2.dex */
public abstract class AbstractC01475d {
    public static void A00(InterfaceC1828pF interfaceC1828pF) {
        if (interfaceC1828pF != null) {
            try {
                interfaceC1828pF.close();
            } catch (IOException unused) {
            }
        }
    }
}
