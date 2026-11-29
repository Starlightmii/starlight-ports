package androidx.core.graphics.drawable;

import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.os.Parcel;
import android.os.Parcelable;
import d1.a;
import d1.b;
import java.nio.charset.Charset;

/* JADX INFO: loaded from: classes.dex */
public class IconCompatParcelizer {
    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public static IconCompat read(a aVar) {
        IconCompat iconCompat = new IconCompat();
        int i7 = iconCompat.f1271a;
        if (aVar.e(1)) {
            i7 = ((b) aVar).f5348e.readInt();
        }
        iconCompat.f1271a = i7;
        byte[] bArr = iconCompat.f1273c;
        if (aVar.e(2)) {
            Parcel parcel = ((b) aVar).f5348e;
            int i10 = parcel.readInt();
            if (i10 < 0) {
                bArr = null;
            } else {
                byte[] bArr2 = new byte[i10];
                parcel.readByteArray(bArr2);
                bArr = bArr2;
            }
        }
        iconCompat.f1273c = bArr;
        iconCompat.d = aVar.f(iconCompat.d, 3);
        int i11 = iconCompat.f1274e;
        if (aVar.e(4)) {
            i11 = ((b) aVar).f5348e.readInt();
        }
        iconCompat.f1274e = i11;
        int i12 = iconCompat.f1275f;
        if (aVar.e(5)) {
            i12 = ((b) aVar).f5348e.readInt();
        }
        iconCompat.f1275f = i12;
        iconCompat.f1276g = (ColorStateList) aVar.f(iconCompat.f1276g, 6);
        String string = iconCompat.f1278i;
        if (aVar.e(7)) {
            string = ((b) aVar).f5348e.readString();
        }
        iconCompat.f1278i = string;
        String string2 = iconCompat.j;
        if (aVar.e(8)) {
            string2 = ((b) aVar).f5348e.readString();
        }
        iconCompat.j = string2;
        iconCompat.f1277h = PorterDuff.Mode.valueOf(iconCompat.f1278i);
        switch (iconCompat.f1271a) {
            case -1:
                Parcelable parcelable = iconCompat.d;
                if (parcelable == null) {
                    throw new IllegalArgumentException("Invalid icon");
                }
                iconCompat.f1272b = parcelable;
                return iconCompat;
            case 0:
            default:
                return iconCompat;
            case 1:
            case 5:
                Parcelable parcelable2 = iconCompat.d;
                if (parcelable2 != null) {
                    iconCompat.f1272b = parcelable2;
                    return iconCompat;
                }
                byte[] bArr3 = iconCompat.f1273c;
                iconCompat.f1272b = bArr3;
                iconCompat.f1271a = 3;
                iconCompat.f1274e = 0;
                iconCompat.f1275f = bArr3.length;
                return iconCompat;
            case 2:
            case 4:
            case 6:
                String str = new String(iconCompat.f1273c, Charset.forName("UTF-16"));
                iconCompat.f1272b = str;
                if (iconCompat.f1271a == 2 && iconCompat.j == null) {
                    iconCompat.j = str.split(":", -1)[0];
                }
                return iconCompat;
            case 3:
                iconCompat.f1272b = iconCompat.f1273c;
                return iconCompat;
        }
    }

    public static void write(IconCompat iconCompat, a aVar) {
        aVar.getClass();
        iconCompat.f1278i = iconCompat.f1277h.name();
        switch (iconCompat.f1271a) {
            case -1:
                iconCompat.d = (Parcelable) iconCompat.f1272b;
                break;
            case 1:
            case 5:
                iconCompat.d = (Parcelable) iconCompat.f1272b;
                break;
            case 2:
                iconCompat.f1273c = ((String) iconCompat.f1272b).getBytes(Charset.forName("UTF-16"));
                break;
            case 3:
                iconCompat.f1273c = (byte[]) iconCompat.f1272b;
                break;
            case 4:
            case 6:
                iconCompat.f1273c = iconCompat.f1272b.toString().getBytes(Charset.forName("UTF-16"));
                break;
        }
        int i7 = iconCompat.f1271a;
        if (-1 != i7) {
            aVar.h(1);
            ((b) aVar).f5348e.writeInt(i7);
        }
        byte[] bArr = iconCompat.f1273c;
        if (bArr != null) {
            aVar.h(2);
            int length = bArr.length;
            Parcel parcel = ((b) aVar).f5348e;
            parcel.writeInt(length);
            parcel.writeByteArray(bArr);
        }
        Parcelable parcelable = iconCompat.d;
        if (parcelable != null) {
            aVar.h(3);
            ((b) aVar).f5348e.writeParcelable(parcelable, 0);
        }
        int i10 = iconCompat.f1274e;
        if (i10 != 0) {
            aVar.h(4);
            ((b) aVar).f5348e.writeInt(i10);
        }
        int i11 = iconCompat.f1275f;
        if (i11 != 0) {
            aVar.h(5);
            ((b) aVar).f5348e.writeInt(i11);
        }
        ColorStateList colorStateList = iconCompat.f1276g;
        if (colorStateList != null) {
            aVar.h(6);
            ((b) aVar).f5348e.writeParcelable(colorStateList, 0);
        }
        String str = iconCompat.f1278i;
        if (str != null) {
            aVar.h(7);
            ((b) aVar).f5348e.writeString(str);
        }
        String str2 = iconCompat.j;
        if (str2 != null) {
            aVar.h(8);
            ((b) aVar).f5348e.writeString(str2);
        }
    }
}
