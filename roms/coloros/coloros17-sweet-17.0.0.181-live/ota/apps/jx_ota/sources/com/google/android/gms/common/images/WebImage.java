package com.google.android.gms.common.images;

import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import i4.l;
import java.util.Arrays;
import java.util.Locale;

/* JADX INFO: loaded from: classes.dex */
public final class WebImage extends AbstractSafeParcelable {
    public static final Parcelable.Creator<WebImage> CREATOR = new a4.a(15);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f5069a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Uri f5070b;
    public final int c;
    public final int d;

    public WebImage(int i9, Uri uri, int i10, int i11) {
        this.f5069a = i9;
        this.f5070b = uri;
        this.c = i10;
        this.d = i11;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && (obj instanceof WebImage)) {
            WebImage webImage = (WebImage) obj;
            if (l.g(this.f5070b, webImage.f5070b) && this.c == webImage.c && this.d == webImage.d) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f5070b, Integer.valueOf(this.c), Integer.valueOf(this.d)});
    }

    public final String toString() {
        Locale locale = Locale.US;
        return "Image " + this.c + "x" + this.d + " " + this.f5070b.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i9) {
        int iI0 = s4.a.i0(20293, parcel);
        s4.a.h0(parcel, 1, 4);
        parcel.writeInt(this.f5069a);
        s4.a.c0(parcel, 2, this.f5070b, i9, false);
        s4.a.h0(parcel, 3, 4);
        parcel.writeInt(this.c);
        s4.a.h0(parcel, 4, 4);
        parcel.writeInt(this.d);
        s4.a.j0(parcel, iI0);
    }
}
