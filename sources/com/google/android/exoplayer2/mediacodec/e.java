package com.google.android.exoplayer2.mediacodec;

import com.google.android.exoplayer2.util.v;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class e implements h {
    public static final e b = new e(0);
    public final /* synthetic */ int a;

    public /* synthetic */ e(int i) {
        this.a = i;
    }

    @Override // com.google.android.exoplayer2.mediacodec.h
    public int b(Object obj) {
        c cVar = (c) obj;
        switch (this.a) {
            case 1:
                String str = cVar.a;
                if (str.startsWith("OMX.google") || str.startsWith("c2.android")) {
                    return 1;
                }
                return (v.a >= 26 || !str.equals("OMX.MTK.AUDIO.DECODER.RAW")) ? 0 : -1;
            default:
                return cVar.a.startsWith("OMX.google") ? 1 : 0;
        }
    }
}
