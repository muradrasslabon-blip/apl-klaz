package com.google.android.gms.internal.ads;

import com.braze.l1;
import com.google.android.exoplayer2.extractor.mp3.c;
import com.google.android.exoplayer2.metadata.icy.b;
import java.security.GeneralSecurityException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes3.dex */
public final class zzhdi {
    private final List zza = new ArrayList();
    private final Map zzb = new HashMap();
    private boolean zzc = false;

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: zzd, reason: merged with bridge method [inline-methods] */
    public final void zzc() {
        Iterator it = this.zza.iterator();
        while (it.hasNext()) {
            ((zzhdg) it.next()).zzd(false);
        }
    }

    public final zzhdi zza(zzhdg zzhdgVar) {
        if (zzhdgVar.zzh() != null) {
            l1.a("Entry has already been added to a KeysetHandle.Builder");
            return null;
        }
        if (zzhdgVar.zzc()) {
            zzc();
        }
        zzhdgVar.zzi(this);
        this.zza.add(zzhdgVar);
        return this;
    }

    public final zzhdn zzb() throws GeneralSecurityException {
        int i;
        byte[] bArr = null;
        if (this.zzc) {
            c.m("KeysetHandle.Builder#build must only be called once");
            return null;
        }
        this.zzc = true;
        List<zzhdg> list = this.zza;
        ArrayList arrayList = new ArrayList(list.size());
        int i2 = 0;
        while (i2 < list.size() - 1) {
            int i3 = i2 + 1;
            if (((zzhdg) list.get(i2)).zzg() == zzhdh.zza && ((zzhdg) list.get(i3)).zzg() != zzhdh.zza) {
                c.m("Entries with 'withRandomId()' may only be followed by other entries with 'withRandomId()'.");
                return null;
            }
            i2 = i3;
        }
        HashSet hashSet = new HashSet();
        Integer num = null;
        for (zzhdg zzhdgVar : list) {
            zzhdgVar.zze();
            if (zzhdgVar.zzg() == null) {
                c.m("No ID was set (with withFixedId or withRandomId)");
                return null;
            }
            int i4 = 3;
            if (zzhdgVar.zzg() == zzhdh.zza) {
                int i5 = 0;
                while (true) {
                    if (i5 != 0 && !hashSet.contains(Integer.valueOf(i5))) {
                        break;
                    }
                    int i6 = zzhnq.zza;
                    i5 = 0;
                    while (i5 == 0) {
                        byte[] bArrZza = zzhnh.zza(4);
                        i5 = (bArrZza[3] & 255) | ((bArrZza[0] & 255) << 24) | ((bArrZza[1] & 255) << 16) | ((bArrZza[2] & 255) << 8);
                    }
                }
                i = i5;
            } else {
                zzhdgVar.zzg();
                i = 0;
            }
            Integer numValueOf = Integer.valueOf(i);
            if (hashSet.contains(numValueOf)) {
                int i7 = i;
                throw new GeneralSecurityException(b.o(new StringBuilder(String.valueOf(i7).length() + 31), "Id ", i7, " is used twice in the keyset"));
            }
            hashSet.add(numValueOf);
            zzhdc zzhdcVarZzc = zzhma.zza().zzc(zzhdgVar.zzf(), true != zzhdgVar.zzf().zza() ? null : numValueOf);
            zzhde zzhdeVarZze = zzhdgVar.zze();
            zzhde zzhdeVar = zzhde.zza;
            if (!zzhdeVar.equals(zzhdeVarZze)) {
                if (zzhde.zzb.equals(zzhdeVarZze)) {
                    i4 = 4;
                } else {
                    if (!zzhde.zzc.equals(zzhdeVarZze)) {
                        l1.a("Unknown key status");
                        return null;
                    }
                    i4 = 5;
                }
            }
            zzhdl zzhdlVar = new zzhdl(zzhdcVarZzc, i4, i, zzhdgVar.zzc(), false, zzhdl.zza, null);
            if (zzhdgVar.zzc()) {
                if (num != null) {
                    c.m("Two primaries were set");
                    return null;
                }
                if (zzhdgVar.zze() != zzhdeVar) {
                    c.m("Primary key is not enabled");
                    return null;
                }
                num = numValueOf;
            }
            arrayList.add(zzhdlVar);
        }
        if (num != null) {
            return zzhdn.zzi(new zzhdn(arrayList, this.zzb, bArr));
        }
        c.m("No primary was set");
        return null;
    }
}
