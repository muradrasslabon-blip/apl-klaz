package com.google.android.gms.internal.ads;

import androidx.compose.material.c;
import androidx.transition.l0;
import com.google.android.gms.internal.ads.zzibv;
import com.google.android.gms.internal.ads.zzibw;
import com.google.gson.internal.b;
import java.io.IOException;
import java.io.OutputStream;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class zzibw<MessageType extends zzibw<MessageType, BuilderType>, BuilderType extends zzibv<MessageType, BuilderType>> implements zzifc {
    protected transient int zzq = 0;

    public static void zzaV(zzicn zzicnVar) {
        if (zzicnVar.zzi()) {
            return;
        }
        b.n("Byte string is not UTF-8.");
    }

    public static <T> void zzaW(Iterable<T> iterable, List<? super T> list) {
        zzibv.zzaT(iterable, list);
    }

    private String zzdV(String str) {
        String name = getClass().getName();
        StringBuilder sb = new StringBuilder(name.length() + 18 + String.valueOf(str).length() + 44);
        c.A(sb, "Serializing ", name, " to a ", str);
        sb.append(" threw an IOException (should never happen).");
        return sb.toString();
    }

    @Override // com.google.android.gms.internal.ads.zzifc
    public zzicn zzaM() {
        try {
            int iZzbr = zzbr();
            zzicn zzicnVar = zzicn.zza;
            byte[] bArr = new byte[iZzbr];
            int i = zzicw.zzb;
            zzict zzictVar = new zzict(bArr, 0, iZzbr);
            zzcX(zzictVar);
            return zzicj.zza(zzictVar, bArr);
        } catch (IOException e) {
            l0.n(this.zzdV("ByteString"), e);
            return null;
        }
    }

    public byte[] zzaN() {
        try {
            int iZzbr = zzbr();
            byte[] bArr = new byte[iZzbr];
            int i = zzicw.zzb;
            zzict zzictVar = new zzict(bArr, 0, iZzbr);
            zzcX(zzictVar);
            zzictVar.zzI();
            return bArr;
        } catch (IOException e) {
            l0.n(zzdV("byte array"), e);
            return null;
        }
    }

    @Override // com.google.android.gms.internal.ads.zzifc
    public void zzaO(OutputStream outputStream) {
        zzicv zzicvVar = new zzicv(outputStream, zzicw.zzE(zzbr()));
        zzcX(zzicvVar);
        zzicvVar.zzx();
    }

    public void zzaP(OutputStream outputStream) {
        int iZzbr = zzbr();
        zzicv zzicvVar = new zzicv(outputStream, zzicw.zzE(zzicw.zzF(iZzbr) + iZzbr));
        zzicvVar.zzr(iZzbr);
        zzcX(zzicvVar);
        zzicvVar.zzx();
    }

    public int zzaQ() {
        throw new UnsupportedOperationException();
    }

    public void zzaR(int i) {
        throw new UnsupportedOperationException();
    }

    public zzifh zzaS() {
        throw new UnsupportedOperationException("mutableCopy() is not implemented.");
    }

    public int zzaT(zzifu zzifuVar) {
        return zzaQ();
    }

    public zzigg zzaU() {
        return new zzigg(this);
    }
}
