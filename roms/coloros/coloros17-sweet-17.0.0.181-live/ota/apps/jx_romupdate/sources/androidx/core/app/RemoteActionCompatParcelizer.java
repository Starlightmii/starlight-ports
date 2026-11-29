package androidx.core.app;

import android.app.PendingIntent;
import android.os.Parcel;
import android.text.TextUtils;
import androidx.annotation.RestrictTo;
import androidx.core.graphics.drawable.IconCompat;
import defpackage.gg;
import defpackage.hg;
import defpackage.ig;

/* JADX INFO: compiled from: r8-map-id-b565cb26f39f3c231e5f1151eb1cd89d1c12d6915f88cf936615615b1226768a */
/* JADX INFO: loaded from: classes.dex */
@RestrictTo
public class RemoteActionCompatParcelizer {
    public static RemoteActionCompat read(gg ggVar) {
        RemoteActionCompat remoteActionCompat = new RemoteActionCompat();
        ig igVarG = remoteActionCompat.a;
        boolean z = true;
        if (ggVar.e(1)) {
            igVarG = ggVar.g();
        }
        remoteActionCompat.a = (IconCompat) igVarG;
        CharSequence charSequence = remoteActionCompat.b;
        if (ggVar.e(2)) {
            charSequence = (CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(((hg) ggVar).e);
        }
        remoteActionCompat.b = charSequence;
        CharSequence charSequence2 = remoteActionCompat.c;
        if (ggVar.e(3)) {
            charSequence2 = (CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(((hg) ggVar).e);
        }
        remoteActionCompat.c = charSequence2;
        remoteActionCompat.d = (PendingIntent) ggVar.f(remoteActionCompat.d, 4);
        boolean z2 = remoteActionCompat.e;
        if (ggVar.e(5)) {
            z2 = ((hg) ggVar).e.readInt() != 0;
        }
        remoteActionCompat.e = z2;
        boolean z3 = remoteActionCompat.f;
        if (!ggVar.e(6)) {
            z = z3;
        } else if (((hg) ggVar).e.readInt() == 0) {
            z = false;
        }
        remoteActionCompat.f = z;
        return remoteActionCompat;
    }

    public static void write(RemoteActionCompat remoteActionCompat, gg ggVar) {
        ggVar.getClass();
        IconCompat iconCompat = remoteActionCompat.a;
        ggVar.h(1);
        ggVar.i(iconCompat);
        CharSequence charSequence = remoteActionCompat.b;
        ggVar.h(2);
        Parcel parcel = ((hg) ggVar).e;
        TextUtils.writeToParcel(charSequence, parcel, 0);
        CharSequence charSequence2 = remoteActionCompat.c;
        ggVar.h(3);
        TextUtils.writeToParcel(charSequence2, parcel, 0);
        PendingIntent pendingIntent = remoteActionCompat.d;
        ggVar.h(4);
        parcel.writeParcelable(pendingIntent, 0);
        boolean z = remoteActionCompat.e;
        ggVar.h(5);
        parcel.writeInt(z ? 1 : 0);
        boolean z2 = remoteActionCompat.f;
        ggVar.h(6);
        parcel.writeInt(z2 ? 1 : 0);
    }
}
