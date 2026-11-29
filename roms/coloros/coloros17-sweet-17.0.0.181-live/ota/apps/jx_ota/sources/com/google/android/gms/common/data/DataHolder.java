package com.google.android.gms.common.data;

import android.database.CursorWindow;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.Log;
import com.google.android.gms.common.annotation.KeepName;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import e4.b;
import java.io.Closeable;
import java.util.ArrayList;
import java.util.HashMap;
import s4.a;

/* JADX INFO: loaded from: classes.dex */
@KeepName
public final class DataHolder extends AbstractSafeParcelable implements Closeable {
    public static final Parcelable.Creator<DataHolder> CREATOR = new b(9);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f5062a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String[] f5063b;
    public Bundle c;
    public final CursorWindow[] d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f5064e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Bundle f5065f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int[] f5066g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f5067h = false;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final boolean f5068i = true;

    static {
        new ArrayList();
        new HashMap();
    }

    public DataHolder(int i9, String[] strArr, CursorWindow[] cursorWindowArr, int i10, Bundle bundle) {
        this.f5062a = i9;
        this.f5063b = strArr;
        this.d = cursorWindowArr;
        this.f5064e = i10;
        this.f5065f = bundle;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        synchronized (this) {
            try {
                if (!this.f5067h) {
                    this.f5067h = true;
                    int i9 = 0;
                    while (true) {
                        CursorWindow[] cursorWindowArr = this.d;
                        if (i9 >= cursorWindowArr.length) {
                            break;
                        }
                        cursorWindowArr[i9].close();
                        i9++;
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void finalize() throws Throwable {
        boolean z10;
        try {
            if (this.f5068i && this.d.length > 0) {
                synchronized (this) {
                    z10 = this.f5067h;
                }
                if (!z10) {
                    close();
                    Log.e("DataBuffer", "Internal data leak within a DataBuffer object detected!  Be sure to explicitly call release() on all DataBuffer extending objects when you are done with them. (internal object: " + toString() + ")");
                }
            }
            super.finalize();
        } catch (Throwable th) {
            super.finalize();
            throw th;
        }
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i9) {
        int iI0 = a.i0(20293, parcel);
        String[] strArr = this.f5063b;
        if (strArr != null) {
            int iI1 = a.i0(1, parcel);
            parcel.writeStringArray(strArr);
            a.j0(parcel, iI1);
        }
        a.f0(parcel, 2, this.d, i9);
        a.h0(parcel, 3, 4);
        parcel.writeInt(this.f5064e);
        a.Y(parcel, 4, this.f5065f);
        a.h0(parcel, 1000, 4);
        parcel.writeInt(this.f5062a);
        a.j0(parcel, iI0);
        if ((i9 & 1) != 0) {
            close();
        }
    }
}
