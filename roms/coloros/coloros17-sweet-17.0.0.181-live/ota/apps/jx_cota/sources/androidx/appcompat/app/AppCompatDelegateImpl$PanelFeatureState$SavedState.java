package androidx.appcompat.app;

import android.annotation.SuppressLint;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes.dex */
@SuppressLint({"BanParcelableUsage"})
class AppCompatDelegateImpl$PanelFeatureState$SavedState implements Parcelable {
    public static final Parcelable.Creator<AppCompatDelegateImpl$PanelFeatureState$SavedState> CREATOR = new i0();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f280a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f281b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Bundle f282c;

    public static AppCompatDelegateImpl$PanelFeatureState$SavedState a(Parcel parcel, ClassLoader classLoader) {
        AppCompatDelegateImpl$PanelFeatureState$SavedState appCompatDelegateImpl$PanelFeatureState$SavedState = new AppCompatDelegateImpl$PanelFeatureState$SavedState();
        appCompatDelegateImpl$PanelFeatureState$SavedState.f280a = parcel.readInt();
        boolean z10 = parcel.readInt() == 1;
        appCompatDelegateImpl$PanelFeatureState$SavedState.f281b = z10;
        if (z10) {
            appCompatDelegateImpl$PanelFeatureState$SavedState.f282c = parcel.readBundle(classLoader);
        }
        return appCompatDelegateImpl$PanelFeatureState$SavedState;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i7) {
        parcel.writeInt(this.f280a);
        parcel.writeInt(this.f281b ? 1 : 0);
        if (this.f281b) {
            parcel.writeBundle(this.f282c);
        }
    }
}
