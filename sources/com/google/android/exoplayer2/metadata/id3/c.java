package com.google.android.exoplayer2.metadata.id3;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.exoplayer2.metadata.mp4.MdtaMetadataEntry;
import com.google.android.exoplayer2.metadata.mp4.MotionPhotoMetadata;
import com.google.android.exoplayer2.metadata.mp4.SmtaMetadataEntry;
import com.google.android.exoplayer2.metadata.scte35.PrivateCommand;
import com.google.android.exoplayer2.metadata.scte35.SpliceInsertCommand;
import com.google.android.exoplayer2.metadata.scte35.SpliceNullCommand;
import com.google.android.exoplayer2.metadata.scte35.SpliceScheduleCommand;
import com.google.android.exoplayer2.metadata.scte35.TimeSignalCommand;
import com.google.android.exoplayer2.offline.DownloadRequest;
import com.google.android.exoplayer2.offline.StreamKey;
import com.google.android.exoplayer2.scheduler.Requirements;
import com.google.android.exoplayer2.source.TrackGroup;
import com.google.android.exoplayer2.source.TrackGroupArray;
import com.google.android.exoplayer2.trackselection.DefaultTrackSelector$Parameters;
import com.google.android.exoplayer2.trackselection.DefaultTrackSelector$SelectionOverride;
import com.google.android.exoplayer2.trackselection.TrackSelectionParameters;
import com.google.android.exoplayer2.video.ColorInfo;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;
import com.google.android.material.badge.BadgeState$State;
import com.google.android.material.internal.ParcelableSparseBooleanArray;
import com.google.android.material.internal.ParcelableSparseIntArray;
import com.google.firebase.messaging.RemoteMessage;
import com.google.firebase.perf.metrics.Counter;
import com.google.firebase.perf.metrics.Trace;
import com.google.firebase.perf.session.PerfSession;
import com.google.firebase.perf.util.Timer;
import com.yalantis.ucrop.model.AspectRatio;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes3.dex */
public final class c implements Parcelable.Creator {
    public final /* synthetic */ int a;

    public /* synthetic */ c(int i) {
        this.a = i;
    }

    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        int i = 0;
        switch (this.a) {
            case 0:
                return new MlltFrame(parcel);
            case 1:
                return new PrivFrame(parcel);
            case 2:
                return new TextInformationFrame(parcel);
            case 3:
                return new UrlLinkFrame(parcel);
            case 4:
                return new MdtaMetadataEntry(parcel);
            case 5:
                return new MotionPhotoMetadata(parcel);
            case 6:
                return new SmtaMetadataEntry(parcel);
            case 7:
                return new PrivateCommand(parcel);
            case 8:
                return new SpliceInsertCommand(parcel);
            case 9:
                return new SpliceNullCommand();
            case 10:
                return new SpliceScheduleCommand(parcel);
            case 11:
                return new TimeSignalCommand(parcel.readLong(), parcel.readLong());
            case 12:
                return new DownloadRequest(parcel);
            case 13:
                return new StreamKey(parcel);
            case 14:
                return new Requirements(parcel.readInt());
            case 15:
                return new TrackGroup(parcel);
            case 16:
                return new TrackGroupArray(parcel);
            case 17:
                return new DefaultTrackSelector$Parameters(parcel);
            case 18:
                return new DefaultTrackSelector$SelectionOverride(parcel);
            case 19:
                return new TrackSelectionParameters(parcel);
            case 20:
                return new ColorInfo(parcel);
            case 21:
                BadgeState$State badgeState$State = new BadgeState$State();
                badgeState$State.i = 255;
                badgeState$State.k = -2;
                badgeState$State.l = -2;
                badgeState$State.m = -2;
                badgeState$State.t = Boolean.TRUE;
                badgeState$State.a = parcel.readInt();
                badgeState$State.b = (Integer) parcel.readSerializable();
                badgeState$State.c = (Integer) parcel.readSerializable();
                badgeState$State.d = (Integer) parcel.readSerializable();
                badgeState$State.e = (Integer) parcel.readSerializable();
                badgeState$State.f = (Integer) parcel.readSerializable();
                badgeState$State.g = (Integer) parcel.readSerializable();
                badgeState$State.h = (Integer) parcel.readSerializable();
                badgeState$State.i = parcel.readInt();
                badgeState$State.j = parcel.readString();
                badgeState$State.k = parcel.readInt();
                badgeState$State.l = parcel.readInt();
                badgeState$State.m = parcel.readInt();
                badgeState$State.o = parcel.readString();
                badgeState$State.p = parcel.readString();
                badgeState$State.q = parcel.readInt();
                badgeState$State.s = (Integer) parcel.readSerializable();
                badgeState$State.u = (Integer) parcel.readSerializable();
                badgeState$State.v = (Integer) parcel.readSerializable();
                badgeState$State.w = (Integer) parcel.readSerializable();
                badgeState$State.x = (Integer) parcel.readSerializable();
                badgeState$State.y = (Integer) parcel.readSerializable();
                badgeState$State.z = (Integer) parcel.readSerializable();
                badgeState$State.C = (Integer) parcel.readSerializable();
                badgeState$State.A = (Integer) parcel.readSerializable();
                badgeState$State.B = (Integer) parcel.readSerializable();
                badgeState$State.t = (Boolean) parcel.readSerializable();
                badgeState$State.n = (Locale) parcel.readSerializable();
                badgeState$State.D = (Boolean) parcel.readSerializable();
                badgeState$State.E = (Integer) parcel.readSerializable();
                return badgeState$State;
            case 22:
                int i2 = parcel.readInt();
                ParcelableSparseBooleanArray parcelableSparseBooleanArray = new ParcelableSparseBooleanArray(i2);
                int[] iArr = new int[i2];
                boolean[] zArr = new boolean[i2];
                parcel.readIntArray(iArr);
                parcel.readBooleanArray(zArr);
                while (i < i2) {
                    parcelableSparseBooleanArray.put(iArr[i], zArr[i]);
                    i++;
                }
                return parcelableSparseBooleanArray;
            case 23:
                int i3 = parcel.readInt();
                ParcelableSparseIntArray parcelableSparseIntArray = new ParcelableSparseIntArray(i3);
                int[] iArr2 = new int[i3];
                int[] iArr3 = new int[i3];
                parcel.readIntArray(iArr2);
                parcel.readIntArray(iArr3);
                while (i < i3) {
                    parcelableSparseIntArray.put(iArr2[i], iArr3[i]);
                    i++;
                }
                return parcelableSparseIntArray;
            case 24:
                int iValidateObjectHeader = SafeParcelReader.validateObjectHeader(parcel);
                Bundle bundleCreateBundle = null;
                while (parcel.dataPosition() < iValidateObjectHeader) {
                    int header = SafeParcelReader.readHeader(parcel);
                    if (SafeParcelReader.getFieldId(header) != 2) {
                        SafeParcelReader.skipUnknownField(parcel, header);
                    } else {
                        bundleCreateBundle = SafeParcelReader.createBundle(parcel, header);
                    }
                }
                SafeParcelReader.ensureAtEnd(parcel, iValidateObjectHeader);
                return new RemoteMessage(bundleCreateBundle);
            case 25:
                return new Counter(parcel);
            case 26:
                return new Trace(parcel, false);
            case 27:
                return new PerfSession(parcel);
            case 28:
                return new Timer(parcel.readLong(), parcel.readLong());
            default:
                return new AspectRatio(parcel);
        }
    }

    @Override // android.os.Parcelable.Creator
    public final Object[] newArray(int i) {
        switch (this.a) {
            case 0:
                return new MlltFrame[i];
            case 1:
                return new PrivFrame[i];
            case 2:
                return new TextInformationFrame[i];
            case 3:
                return new UrlLinkFrame[i];
            case 4:
                return new MdtaMetadataEntry[i];
            case 5:
                return new MotionPhotoMetadata[i];
            case 6:
                return new SmtaMetadataEntry[i];
            case 7:
                return new PrivateCommand[i];
            case 8:
                return new SpliceInsertCommand[i];
            case 9:
                return new SpliceNullCommand[i];
            case 10:
                return new SpliceScheduleCommand[i];
            case 11:
                return new TimeSignalCommand[i];
            case 12:
                return new DownloadRequest[i];
            case 13:
                return new StreamKey[i];
            case 14:
                return new Requirements[i];
            case 15:
                return new TrackGroup[i];
            case 16:
                return new TrackGroupArray[i];
            case 17:
                return new DefaultTrackSelector$Parameters[i];
            case 18:
                return new DefaultTrackSelector$SelectionOverride[i];
            case 19:
                return new TrackSelectionParameters[i];
            case 20:
                return new ColorInfo[i];
            case 21:
                return new BadgeState$State[i];
            case 22:
                return new ParcelableSparseBooleanArray[i];
            case 23:
                return new ParcelableSparseIntArray[i];
            case 24:
                return new RemoteMessage[i];
            case 25:
                return new Counter[i];
            case 26:
                return new Trace[i];
            case 27:
                return new PerfSession[i];
            case 28:
                return new Timer[i];
            default:
                return new AspectRatio[i];
        }
    }
}
