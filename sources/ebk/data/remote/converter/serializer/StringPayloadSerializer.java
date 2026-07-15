package ebk.data.remote.converter.serializer;

import ebk.data.remote.converter.a;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final class StringPayloadSerializer implements a {
    @Override // ebk.data.remote.converter.a
    public final String a() {
        return "text/plain";
    }

    @Override // ebk.data.remote.converter.a
    public final String b(Object obj) {
        String str = (String) obj;
        str.getClass();
        return str;
    }
}
