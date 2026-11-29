package androidx.core.graphics.drawable;

import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.RestrictTo;
import defpackage.gg;
import defpackage.hg;
import defpackage.k3;
import java.nio.charset.Charset;

/* JADX INFO: compiled from: r8-map-id-b565cb26f39f3c231e5f1151eb1cd89d1c12d6915f88cf936615615b1226768a */
/* JADX INFO: loaded from: classes.dex */
@RestrictTo
public class IconCompatParcelizer {
    public static IconCompat read(gg ggVar) {
        IconCompat iconCompat = new IconCompat();
        iconCompat.a = -1;
        iconCompat.c = null;
        iconCompat.d = null;
        iconCompat.e = 0;
        iconCompat.f = 0;
        iconCompat.g = null;
        iconCompat.h = IconCompat.j;
        iconCompat.i = null;
        iconCompat.a = ggVar.e(1) ? ((hg) ggVar).e.readInt() : -1;
        byte[] bArr = iconCompat.c;
        if (ggVar.e(2)) {
            Parcel parcel = ((hg) ggVar).e;
            int i = parcel.readInt();
            if (i < 0) {
                bArr = null;
            } else {
                byte[] bArr2 = new byte[i];
                parcel.readByteArray(bArr2);
                bArr = bArr2;
            }
        }
        iconCompat.c = bArr;
        iconCompat.d = ggVar.f(iconCompat.d, 3);
        int i2 = iconCompat.e;
        if (ggVar.e(4)) {
            i2 = ((hg) ggVar).e.readInt();
        }
        iconCompat.e = i2;
        int i3 = iconCompat.f;
        if (ggVar.e(5)) {
            i3 = ((hg) ggVar).e.readInt();
        }
        iconCompat.f = i3;
        iconCompat.g = (ColorStateList) ggVar.f(iconCompat.g, 6);
        String string = iconCompat.i;
        if (ggVar.e(7)) {
            string = ((hg) ggVar).e.readString();
        }
        iconCompat.i = string;
        iconCompat.h = PorterDuff.Mode.valueOf(string);
        switch (iconCompat.a) {
            case -1:
                Parcelable parcelable = iconCompat.d;
                if (parcelable != null) {
                    iconCompat.b = parcelable;
                    return iconCompat;
                }
                k3.w("Invalid icon");
                return null;
            case 0:
            default:
                return iconCompat;
            case 1:
            case 5:
                Parcelable parcelable2 = iconCompat.d;
                if (parcelable2 != null) {
                    iconCompat.b = parcelable2;
                    return iconCompat;
                }
                byte[] bArr3 = iconCompat.c;
                iconCompat.b = bArr3;
                iconCompat.a = 3;
                iconCompat.e = 0;
                iconCompat.f = bArr3.length;
                return iconCompat;
            case 2:
            case 4:
            case 6:
                iconCompat.b = new String(iconCompat.c, Charset.forName("UTF-16"));
                return iconCompat;
            case 3:
                iconCompat.b = iconCompat.c;
                return iconCompat;
        }
    }

    public static void write(IconCompat iconCompat, gg ggVar) {
        ggVar.getClass();
        iconCompat.i = iconCompat.h.name();
        switch (iconCompat.a) {
            case -1:
                iconCompat.d = (Parcelable) iconCompat.b;
                break;
            case 1:
            case 5:
                iconCompat.d = (Parcelable) iconCompat.b;
                break;
            case 2:
                iconCompat.c = ((String) iconCompat.b).getBytes(Charset.forName("UTF-16"));
                break;
            case 3:
                iconCompat.c = (byte[]) iconCompat.b;
                break;
            case 4:
            case 6:
                iconCompat.c = iconCompat.b.toString().getBytes(Charset.forName("UTF-16"));
                break;
        }
        int i = iconCompat.a;
        if (-1 != i) {
            ggVar.h(1);
            ((hg) ggVar).e.writeInt(i);
        }
        byte[] bArr = iconCompat.c;
        if (bArr != null) {
            ggVar.h(2);
            Parcel parcel = ((hg) ggVar).e;
            parcel.writeInt(bArr.length);
            parcel.writeByteArray(bArr);
        }
        Parcelable parcelable = iconCompat.d;
        if (parcelable != null) {
            ggVar.h(3);
            ((hg) ggVar).e.writeParcelable(parcelable, 0);
        }
        int i2 = iconCompat.e;
        if (i2 != 0) {
            ggVar.h(4);
            ((hg) ggVar).e.writeInt(i2);
        }
        int i3 = iconCompat.f;
        if (i3 != 0) {
            ggVar.h(5);
            ((hg) ggVar).e.writeInt(i3);
        }
        ColorStateList colorStateList = iconCompat.g;
        if (colorStateList != null) {
            ggVar.h(6);
            ((hg) ggVar).e.writeParcelable(colorStateList, 0);
        }
        String str = iconCompat.i;
        if (str != null) {
            ggVar.h(7);
            ((hg) ggVar).e.writeString(str);
        }
    }
}
