package com.google.android.setupcompat.logging;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
import java.util.regex.Pattern;
import kotlin.reflect.w;
import o4.a;
import re.c;

/* JADX INFO: loaded from: classes.dex */
public final class MetricKey implements Parcelable {
    public static final Parcelable.Creator<MetricKey> CREATOR = new a(9);
    public static final Pattern c = Pattern.compile("^[a-zA-Z][a-zA-Z0-9_]+");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f5950a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f5951b;

    public MetricKey(String str, String str2) {
        this.f5950a = str;
        this.f5951b = str2;
    }

    public static MetricKey a(String str, String str2) {
        s4.a.d(5, str, 30, "MetricKey.name");
        s4.a.d(5, str2, 50, "MetricKey.screenName");
        Pattern pattern = c;
        c.g("Invalid MetricKey, only alpha numeric characters are allowed.", pattern.matcher(str).matches());
        c.g("Invalid MetricKey, only alpha numeric characters are allowed.", pattern.matcher(str2).matches());
        return new MetricKey(str, str2);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MetricKey)) {
            return false;
        }
        MetricKey metricKey = (MetricKey) obj;
        return w.l(this.f5950a, metricKey.f5950a) && w.l(this.f5951b, metricKey.f5951b);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f5950a, this.f5951b});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i9) {
        parcel.writeString(this.f5950a);
        parcel.writeString(this.f5951b);
    }
}
