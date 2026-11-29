package com.oplus.systemui.plugins.r8;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: renamed from: com.oplus.systemui.plugins.r8.h, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C0219h implements Parcelable.ClassLoaderCreator {
    public final /* synthetic */ int a;

    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        switch (this.a) {
            case 0:
                if (parcel.readParcelable(null) == null) {
                    return AbstractC0247i.EMPTY_STATE;
                }
                throw new IllegalStateException("superState must be null");
            case 1:
                return new Ok(parcel, null);
            case 2:
                return new Pn(parcel, null);
            default:
                C0469pq c0469pq = new C0469pq(parcel, null);
                c0469pq.a = parcel.readInt();
                c0469pq.b = parcel.readInt();
                c0469pq.c = parcel.readParcelable(null);
                return c0469pq;
        }
    }

    @Override // android.os.Parcelable.Creator
    public final Object[] newArray(int i) {
        switch (this.a) {
            case 0:
                return new AbstractC0247i[i];
            case 1:
                return new Ok[i];
            case 2:
                return new Pn[i];
            default:
                return new C0469pq[i];
        }
    }

    @Override // android.os.Parcelable.ClassLoaderCreator
    public final Object createFromParcel(Parcel parcel, ClassLoader classLoader) {
        switch (this.a) {
            case 0:
                if (parcel.readParcelable(classLoader) == null) {
                    return AbstractC0247i.EMPTY_STATE;
                }
                throw new IllegalStateException("superState must be null");
            case 1:
                return new Ok(parcel, classLoader);
            case 2:
                return new Pn(parcel, classLoader);
            default:
                C0469pq c0469pq = new C0469pq(parcel, classLoader);
                c0469pq.a = parcel.readInt();
                c0469pq.b = parcel.readInt();
                c0469pq.c = parcel.readParcelable(classLoader);
                return c0469pq;
        }
    }
}
