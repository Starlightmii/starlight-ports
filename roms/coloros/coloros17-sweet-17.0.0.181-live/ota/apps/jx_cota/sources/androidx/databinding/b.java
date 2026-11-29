package androidx.databinding;

import android.content.Intent;
import android.content.IntentSender;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.activity.result.ActivityResult;
import androidx.activity.result.IntentSenderRequest;
import androidx.versionedparcelable.ParcelImpl;
import com.google.android.material.badge.BadgeState$State;
import com.oplus.epona.Response;
import com.oplusx.sysapi.app.TaskSnapshotNative;
import com.oplusx.sysapi.media.MediaRouterInfo;
import java.util.Locale;
import ka.i;

/* JADX INFO: loaded from: classes.dex */
public final class b implements Parcelable.Creator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1343a;

    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        switch (this.f1343a) {
            case 0:
                Parcelable parcelable = parcel.readParcelable(b.class.getClassLoader());
                ObservableParcelable observableParcelable = new ObservableParcelable();
                observableParcelable.f1342a = parcelable;
                return observableParcelable;
            case 1:
                return new ActivityResult(parcel);
            case 2:
                i.e(parcel, "inParcel");
                Parcelable parcelable2 = parcel.readParcelable(IntentSender.class.getClassLoader());
                i.b(parcelable2);
                return new IntentSenderRequest((IntentSender) parcelable2, (Intent) parcel.readParcelable(Intent.class.getClassLoader()), parcel.readInt(), parcel.readInt());
            case 3:
                boolean z10 = parcel.readInt() == 1;
                ObservableBoolean observableBoolean = new ObservableBoolean();
                observableBoolean.f1334a = z10;
                return observableBoolean;
            case 4:
                byte b10 = parcel.readByte();
                ObservableByte observableByte = new ObservableByte();
                observableByte.f1335a = b10;
                return observableByte;
            case 5:
                char c5 = (char) parcel.readInt();
                ObservableChar observableChar = new ObservableChar();
                observableChar.f1336a = c5;
                return observableChar;
            case 6:
                double d = parcel.readDouble();
                ObservableDouble observableDouble = new ObservableDouble();
                observableDouble.f1337a = d;
                return observableDouble;
            case 7:
                float f2 = parcel.readFloat();
                ObservableFloat observableFloat = new ObservableFloat();
                observableFloat.f1338a = f2;
                return observableFloat;
            case 8:
                int i7 = parcel.readInt();
                ObservableInt observableInt = new ObservableInt();
                observableInt.f1339a = i7;
                return observableInt;
            case 9:
                long j = parcel.readLong();
                ObservableLong observableLong = new ObservableLong();
                observableLong.f1340a = j;
                return observableLong;
            case 10:
                short s9 = (short) parcel.readInt();
                ObservableShort observableShort = new ObservableShort();
                observableShort.f1341a = s9;
                return observableShort;
            case 11:
                return new Response(parcel);
            case 12:
                return new ParcelImpl(parcel);
            case 13:
                BadgeState$State badgeState$State = new BadgeState$State();
                badgeState$State.d = 255;
                badgeState$State.f4216e = -2;
                badgeState$State.f4217f = -2;
                badgeState$State.f4222l = Boolean.TRUE;
                badgeState$State.f4213a = parcel.readInt();
                badgeState$State.f4214b = (Integer) parcel.readSerializable();
                badgeState$State.f4215c = (Integer) parcel.readSerializable();
                badgeState$State.d = parcel.readInt();
                badgeState$State.f4216e = parcel.readInt();
                badgeState$State.f4217f = parcel.readInt();
                badgeState$State.f4219h = parcel.readString();
                badgeState$State.f4220i = parcel.readInt();
                badgeState$State.f4221k = (Integer) parcel.readSerializable();
                badgeState$State.f4223m = (Integer) parcel.readSerializable();
                badgeState$State.f4224n = (Integer) parcel.readSerializable();
                badgeState$State.f4225o = (Integer) parcel.readSerializable();
                badgeState$State.f4226p = (Integer) parcel.readSerializable();
                badgeState$State.f4227q = (Integer) parcel.readSerializable();
                badgeState$State.f4228r = (Integer) parcel.readSerializable();
                badgeState$State.f4222l = (Boolean) parcel.readSerializable();
                badgeState$State.f4218g = (Locale) parcel.readSerializable();
                return badgeState$State;
            case 14:
                return new TaskSnapshotNative(parcel);
            case 15:
                com.appaac.haptic.sync.b bVar = new com.appaac.haptic.sync.b();
                bVar.f2890a = parcel.readString();
                bVar.f2891b = parcel.readInt();
                bVar.f2892c = parcel.readInt();
                return bVar;
            default:
                MediaRouterInfo mediaRouterInfo = new MediaRouterInfo();
                mediaRouterInfo.f5341f = -1;
                mediaRouterInfo.f5337a = parcel.readString();
                mediaRouterInfo.f5338b = parcel.readInt();
                mediaRouterInfo.f5339c = parcel.readString();
                mediaRouterInfo.d = parcel.readInt();
                mediaRouterInfo.f5340e = parcel.readInt();
                mediaRouterInfo.f5341f = parcel.readInt();
                mediaRouterInfo.f5342g = parcel.readString();
                mediaRouterInfo.f5343h = parcel.readString();
                mediaRouterInfo.f5344i = parcel.readInt();
                return mediaRouterInfo;
        }
    }

    @Override // android.os.Parcelable.Creator
    public final Object[] newArray(int i7) {
        switch (this.f1343a) {
            case 0:
                return new ObservableParcelable[i7];
            case 1:
                return new ActivityResult[i7];
            case 2:
                return new IntentSenderRequest[i7];
            case 3:
                return new ObservableBoolean[i7];
            case 4:
                return new ObservableByte[i7];
            case 5:
                return new ObservableChar[i7];
            case 6:
                return new ObservableDouble[i7];
            case 7:
                return new ObservableFloat[i7];
            case 8:
                return new ObservableInt[i7];
            case 9:
                return new ObservableLong[i7];
            case 10:
                return new ObservableShort[i7];
            case 11:
                return new Response[i7];
            case 12:
                return new ParcelImpl[i7];
            case 13:
                return new BadgeState$State[i7];
            case 14:
                return new TaskSnapshotNative[i7];
            case 15:
                return new com.appaac.haptic.sync.b[i7];
            default:
                return new MediaRouterInfo[i7];
        }
    }
}
