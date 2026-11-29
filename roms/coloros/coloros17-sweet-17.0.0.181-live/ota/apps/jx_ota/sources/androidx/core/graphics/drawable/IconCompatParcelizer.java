package androidx.core.graphics.drawable;

import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.os.Parcel;
import android.os.Parcelable;
import java.nio.charset.Charset;
import o0.a;
import o0.b;

/* JADX INFO: loaded from: classes.dex */
public class IconCompatParcelizer {
    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public static IconCompat read(a aVar) {
        IconCompat iconCompat = new IconCompat();
        int i9 = iconCompat.f1360a;
        if (aVar.e(1)) {
            i9 = ((b) aVar).f11933e.readInt();
        }
        iconCompat.f1360a = i9;
        byte[] bArr = iconCompat.c;
        if (aVar.e(2)) {
            Parcel parcel = ((b) aVar).f11933e;
            int i10 = parcel.readInt();
            if (i10 < 0) {
                bArr = null;
            } else {
                byte[] bArr2 = new byte[i10];
                parcel.readByteArray(bArr2);
                bArr = bArr2;
            }
        }
        iconCompat.c = bArr;
        iconCompat.d = aVar.f(iconCompat.d, 3);
        int i11 = iconCompat.f1362e;
        if (aVar.e(4)) {
            i11 = ((b) aVar).f11933e.readInt();
        }
        iconCompat.f1362e = i11;
        int i12 = iconCompat.f1363f;
        if (aVar.e(5)) {
            i12 = ((b) aVar).f11933e.readInt();
        }
        iconCompat.f1363f = i12;
        iconCompat.f1364g = (ColorStateList) aVar.f(iconCompat.f1364g, 6);
        String string = iconCompat.f1366i;
        if (aVar.e(7)) {
            string = ((b) aVar).f11933e.readString();
        }
        iconCompat.f1366i = string;
        String string2 = iconCompat.f1367j;
        if (aVar.e(8)) {
            string2 = ((b) aVar).f11933e.readString();
        }
        iconCompat.f1367j = string2;
        iconCompat.f1365h = PorterDuff.Mode.valueOf(iconCompat.f1366i);
        switch (iconCompat.f1360a) {
            case -1:
                Parcelable parcelable = iconCompat.d;
                if (parcelable == null) {
                    throw new IllegalArgumentException("Invalid icon");
                }
                iconCompat.f1361b = parcelable;
                return iconCompat;
            case 0:
            default:
                return iconCompat;
            case 1:
            case 5:
                Parcelable parcelable2 = iconCompat.d;
                if (parcelable2 != null) {
                    iconCompat.f1361b = parcelable2;
                } else {
                    byte[] bArr3 = iconCompat.c;
                    iconCompat.f1361b = bArr3;
                    iconCompat.f1360a = 3;
                    iconCompat.f1362e = 0;
                    iconCompat.f1363f = bArr3.length;
                }
                return iconCompat;
            case 2:
            case 4:
            case 6:
                String str = new String(iconCompat.c, Charset.forName("UTF-16"));
                iconCompat.f1361b = str;
                if (iconCompat.f1360a == 2 && iconCompat.f1367j == null) {
                    iconCompat.f1367j = str.split(":", -1)[0];
                }
                return iconCompat;
            case 3:
                iconCompat.f1361b = iconCompat.c;
                return iconCompat;
        }
    }

    public static void write(IconCompat iconCompat, a aVar) {
        aVar.getClass();
        iconCompat.f1366i = iconCompat.f1365h.name();
        switch (iconCompat.f1360a) {
            case -1:
                iconCompat.d = (Parcelable) iconCompat.f1361b;
                break;
            case 1:
            case 5:
                iconCompat.d = (Parcelable) iconCompat.f1361b;
                break;
            case 2:
                iconCompat.c = ((String) iconCompat.f1361b).getBytes(Charset.forName("UTF-16"));
                break;
            case 3:
                iconCompat.c = (byte[]) iconCompat.f1361b;
                break;
            case 4:
            case 6:
                iconCompat.c = iconCompat.f1361b.toString().getBytes(Charset.forName("UTF-16"));
                break;
        }
        int i9 = iconCompat.f1360a;
        if (-1 != i9) {
            aVar.h(1);
            ((b) aVar).f11933e.writeInt(i9);
        }
        byte[] bArr = iconCompat.c;
        if (bArr != null) {
            aVar.h(2);
            int length = bArr.length;
            Parcel parcel = ((b) aVar).f11933e;
            parcel.writeInt(length);
            parcel.writeByteArray(bArr);
        }
        Parcelable parcelable = iconCompat.d;
        if (parcelable != null) {
            aVar.h(3);
            ((b) aVar).f11933e.writeParcelable(parcelable, 0);
        }
        int i10 = iconCompat.f1362e;
        if (i10 != 0) {
            aVar.h(4);
            ((b) aVar).f11933e.writeInt(i10);
        }
        int i11 = iconCompat.f1363f;
        if (i11 != 0) {
            aVar.h(5);
            ((b) aVar).f11933e.writeInt(i11);
        }
        ColorStateList colorStateList = iconCompat.f1364g;
        if (colorStateList != null) {
            aVar.h(6);
            ((b) aVar).f11933e.writeParcelable(colorStateList, 0);
        }
        String str = iconCompat.f1366i;
        if (str != null) {
            aVar.h(7);
            ((b) aVar).f11933e.writeString(str);
        }
        String str2 = iconCompat.f1367j;
        if (str2 != null) {
            aVar.h(8);
            ((b) aVar).f11933e.writeString(str2);
        }
    }
}
