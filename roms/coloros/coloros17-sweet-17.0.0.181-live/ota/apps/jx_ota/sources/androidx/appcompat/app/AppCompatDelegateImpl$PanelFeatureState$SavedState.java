package androidx.appcompat.app;

import android.annotation.SuppressLint;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes.dex */
@SuppressLint({"BanParcelableUsage"})
class AppCompatDelegateImpl$PanelFeatureState$SavedState implements Parcelable {
    public static final Parcelable.Creator<AppCompatDelegateImpl$PanelFeatureState$SavedState> CREATOR = new c0();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f373a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f374b;
    public Bundle c;

    public static AppCompatDelegateImpl$PanelFeatureState$SavedState a(Parcel parcel, ClassLoader classLoader) {
        AppCompatDelegateImpl$PanelFeatureState$SavedState appCompatDelegateImpl$PanelFeatureState$SavedState = new AppCompatDelegateImpl$PanelFeatureState$SavedState();
        appCompatDelegateImpl$PanelFeatureState$SavedState.f373a = parcel.readInt();
        boolean z10 = parcel.readInt() == 1;
        appCompatDelegateImpl$PanelFeatureState$SavedState.f374b = z10;
        if (z10) {
            appCompatDelegateImpl$PanelFeatureState$SavedState.c = parcel.readBundle(classLoader);
        }
        return appCompatDelegateImpl$PanelFeatureState$SavedState;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i9) {
        parcel.writeInt(this.f373a);
        parcel.writeInt(this.f374b ? 1 : 0);
        if (this.f374b) {
            parcel.writeBundle(this.c);
        }
    }
}
