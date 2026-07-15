package com.facebook.ads.redexgen.core;

import android.net.Uri;
import java.io.IOException;
import java.util.List;
import java.util.Map;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.pF, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes2.dex */
public interface InterfaceC1828pF extends InterfaceC00722c {
    void A43(InterfaceC01635t interfaceC01635t);

    Map<String, List<String>> A8t();

    Uri A9P();

    long AGi(C01525i c01525i) throws IOException;

    void close() throws IOException;
}
