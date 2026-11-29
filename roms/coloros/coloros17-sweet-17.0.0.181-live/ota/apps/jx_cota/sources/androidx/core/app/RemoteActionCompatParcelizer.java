package androidx.core.app;

import android.app.PendingIntent;
import android.os.Parcel;
import android.text.TextUtils;
import androidx.core.graphics.drawable.IconCompat;
import d1.a;
import d1.b;
import d1.c;

/* JADX INFO: loaded from: classes.dex */
public class RemoteActionCompatParcelizer {
    public static RemoteActionCompat read(a aVar) {
        RemoteActionCompat remoteActionCompat = new RemoteActionCompat();
        c cVarG = remoteActionCompat.f1259a;
        boolean z10 = true;
        if (aVar.e(1)) {
            cVarG = aVar.g();
        }
        remoteActionCompat.f1259a = (IconCompat) cVarG;
        CharSequence charSequence = remoteActionCompat.f1260b;
        if (aVar.e(2)) {
            charSequence = (CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(((b) aVar).f5348e);
        }
        remoteActionCompat.f1260b = charSequence;
        CharSequence charSequence2 = remoteActionCompat.f1261c;
        if (aVar.e(3)) {
            charSequence2 = (CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(((b) aVar).f5348e);
        }
        remoteActionCompat.f1261c = charSequence2;
        remoteActionCompat.d = (PendingIntent) aVar.f(remoteActionCompat.d, 4);
        boolean z11 = remoteActionCompat.f1262e;
        if (aVar.e(5)) {
            z11 = ((b) aVar).f5348e.readInt() != 0;
        }
        remoteActionCompat.f1262e = z11;
        boolean z12 = remoteActionCompat.f1263f;
        if (!aVar.e(6)) {
            z10 = z12;
        } else if (((b) aVar).f5348e.readInt() == 0) {
            z10 = false;
        }
        remoteActionCompat.f1263f = z10;
        return remoteActionCompat;
    }

    public static void write(RemoteActionCompat remoteActionCompat, a aVar) {
        aVar.getClass();
        IconCompat iconCompat = remoteActionCompat.f1259a;
        aVar.h(1);
        aVar.i(iconCompat);
        CharSequence charSequence = remoteActionCompat.f1260b;
        aVar.h(2);
        Parcel parcel = ((b) aVar).f5348e;
        TextUtils.writeToParcel(charSequence, parcel, 0);
        CharSequence charSequence2 = remoteActionCompat.f1261c;
        aVar.h(3);
        TextUtils.writeToParcel(charSequence2, parcel, 0);
        PendingIntent pendingIntent = remoteActionCompat.d;
        aVar.h(4);
        parcel.writeParcelable(pendingIntent, 0);
        boolean z10 = remoteActionCompat.f1262e;
        aVar.h(5);
        parcel.writeInt(z10 ? 1 : 0);
        boolean z11 = remoteActionCompat.f1263f;
        aVar.h(6);
        parcel.writeInt(z11 ? 1 : 0);
    }
}
