package i4;

import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import com.google.android.gms.common.internal.IGmsCallbacks;
import com.google.android.gms.common.internal.zzj;

/* JADX INFO: loaded from: classes.dex */
public final class w extends com.google.android.gms.internal.auth.a implements IGmsCallbacks {
    @Override // com.google.android.gms.common.internal.IGmsCallbacks
    public final void onPostInitComplete(int i9, IBinder iBinder, Bundle bundle) {
        Parcel parcelB = b();
        parcelB.writeInt(i9);
        parcelB.writeStrongBinder(iBinder);
        com.google.android.gms.internal.common.e.b(parcelB, bundle);
        Parcel parcelObtain = Parcel.obtain();
        try {
            this.f5205b.transact(1, parcelB, parcelObtain, 0);
            parcelObtain.readException();
        } finally {
            parcelB.recycle();
            parcelObtain.recycle();
        }
    }

    @Override // com.google.android.gms.common.internal.IGmsCallbacks
    public final void zzb(int i9, Bundle bundle) {
        throw null;
    }

    @Override // com.google.android.gms.common.internal.IGmsCallbacks
    public final void zzc(int i9, IBinder iBinder, zzj zzjVar) {
        throw null;
    }
}
