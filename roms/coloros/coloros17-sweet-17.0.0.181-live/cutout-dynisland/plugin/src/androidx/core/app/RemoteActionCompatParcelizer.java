package androidx.core.app;

import android.app.PendingIntent;
import android.os.Parcel;
import android.text.TextUtils;
import androidx.core.graphics.drawable.IconCompat;
import com.oplus.systemui.plugins.r8.Hp;
import com.oplus.systemui.plugins.r8.Ip;
import com.oplus.systemui.plugins.r8.Jp;

/* JADX INFO: loaded from: classes2.dex */
public class RemoteActionCompatParcelizer {
    public static RemoteActionCompat read(Hp hp) {
        RemoteActionCompat remoteActionCompat = new RemoteActionCompat();
        Jp jpG = remoteActionCompat.a;
        boolean z = true;
        if (hp.e(1)) {
            jpG = hp.g();
        }
        remoteActionCompat.a = (IconCompat) jpG;
        CharSequence charSequence = remoteActionCompat.b;
        if (hp.e(2)) {
            charSequence = (CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(((Ip) hp).e);
        }
        remoteActionCompat.b = charSequence;
        CharSequence charSequence2 = remoteActionCompat.c;
        if (hp.e(3)) {
            charSequence2 = (CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(((Ip) hp).e);
        }
        remoteActionCompat.c = charSequence2;
        remoteActionCompat.d = (PendingIntent) hp.f(remoteActionCompat.d, 4);
        boolean z2 = remoteActionCompat.e;
        if (hp.e(5)) {
            z2 = ((Ip) hp).e.readInt() != 0;
        }
        remoteActionCompat.e = z2;
        boolean z3 = remoteActionCompat.f;
        if (!hp.e(6)) {
            z = z3;
        } else if (((Ip) hp).e.readInt() == 0) {
            z = false;
        }
        remoteActionCompat.f = z;
        return remoteActionCompat;
    }

    public static void write(RemoteActionCompat remoteActionCompat, Hp hp) {
        hp.getClass();
        IconCompat iconCompat = remoteActionCompat.a;
        hp.h(1);
        hp.i(iconCompat);
        CharSequence charSequence = remoteActionCompat.b;
        hp.h(2);
        Parcel parcel = ((Ip) hp).e;
        TextUtils.writeToParcel(charSequence, parcel, 0);
        CharSequence charSequence2 = remoteActionCompat.c;
        hp.h(3);
        TextUtils.writeToParcel(charSequence2, parcel, 0);
        PendingIntent pendingIntent = remoteActionCompat.d;
        hp.h(4);
        parcel.writeParcelable(pendingIntent, 0);
        boolean z = remoteActionCompat.e;
        hp.h(5);
        parcel.writeInt(z ? 1 : 0);
        boolean z2 = remoteActionCompat.f;
        hp.h(6);
        parcel.writeInt(z2 ? 1 : 0);
    }
}
