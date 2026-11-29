package androidx.fragment.app;

import android.os.Bundle;
import android.os.Parcelable;
import androidx.lifecycle.Lifecycle$Event;
import androidx.lifecycle.Lifecycle$State;

/* JADX INFO: loaded from: classes.dex */
public final class v implements androidx.p001savedstate.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ FragmentActivity f1774a;

    public v(FragmentActivity fragmentActivity) {
        this.f1774a = fragmentActivity;
    }

    @Override // androidx.p001savedstate.b
    public final Bundle a() {
        FragmentActivity fragmentActivity;
        Bundle bundle = new Bundle();
        do {
            fragmentActivity = this.f1774a;
        } while (FragmentActivity.i0(fragmentActivity.h0(), Lifecycle$State.CREATED));
        fragmentActivity.f1606y.e(Lifecycle$Event.ON_STOP);
        Parcelable parcelableP = ((x) fragmentActivity.x.f1667b).f1787r.P();
        if (parcelableP != null) {
            bundle.putParcelable("android:support:fragments", parcelableP);
        }
        return bundle;
    }
}
