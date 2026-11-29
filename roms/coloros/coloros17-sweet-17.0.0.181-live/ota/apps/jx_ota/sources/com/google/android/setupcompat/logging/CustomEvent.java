package com.google.android.setupcompat.logging;

import android.annotation.TargetApi;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.PersistableBundle;
import com.allawn.cryptography.entity.ExceptionCode;
import java.util.Arrays;
import kotlin.reflect.w;
import o4.a;
import re.c;

/* JADX INFO: loaded from: classes.dex */
@TargetApi(ExceptionCode.ACCESS_ID_INCONSISTENT_ERROR)
public final class CustomEvent implements Parcelable {
    public static final Parcelable.Creator<CustomEvent> CREATOR = new a(8);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final Class[] f5947e = {Integer.class, Long.class, Double.class, String.class, Boolean.class};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f5948a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final MetricKey f5949b;
    public final PersistableBundle c;
    public final PersistableBundle d;

    public CustomEvent(long j2, MetricKey metricKey, PersistableBundle persistableBundle, PersistableBundle persistableBundle2) {
        boolean z10;
        c.g("Timestamp cannot be negative.", j2 >= 0);
        c.h(metricKey, "MetricKey cannot be null.");
        c.h(persistableBundle, "Bundle cannot be null.");
        c.g("Bundle cannot be empty.", !persistableBundle.isEmpty());
        c.h(persistableBundle2, "piiValues cannot be null.");
        for (String str : persistableBundle.keySet()) {
            s4.a.d(3, str, 50, "bundle key");
            Object obj = persistableBundle.get(str);
            Class[] clsArr = f5947e;
            int i9 = 0;
            while (true) {
                if (i9 >= 5) {
                    z10 = false;
                    break;
                } else {
                    if (clsArr[i9].isInstance(obj)) {
                        z10 = true;
                        break;
                    }
                    i9++;
                }
            }
            c.g(String.format("Invalid data type for key='%s'. Expected values of type %s, but found [%s].", str, clsArr, obj), z10);
            if (obj instanceof String) {
                c.g("Maximum length of string value for key='" + str + "' cannot exceed 50.", ((String) obj).length() <= 50);
            }
        }
        this.f5948a = j2;
        this.f5949b = metricKey;
        this.c = new PersistableBundle(persistableBundle);
        this.d = new PersistableBundle(persistableBundle2);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CustomEvent)) {
            return false;
        }
        CustomEvent customEvent = (CustomEvent) obj;
        return this.f5948a == customEvent.f5948a && w.l(this.f5949b, customEvent.f5949b) && w.l(this.c, customEvent.c) && w.l(this.d, customEvent.d);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Long.valueOf(this.f5948a), this.f5949b, this.c, this.d});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i9) {
        parcel.writeLong(this.f5948a);
        parcel.writeParcelable(this.f5949b, i9);
        parcel.writePersistableBundle(this.c);
        parcel.writePersistableBundle(this.d);
    }
}
