package org.apache.commons.io;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes3.dex */
public class IOExceptionList extends IOException implements Iterable<Throwable> {
    @Override // java.lang.Iterable
    public final Iterator<Throwable> iterator() {
        return new ArrayList((Collection) null).iterator();
    }
}
