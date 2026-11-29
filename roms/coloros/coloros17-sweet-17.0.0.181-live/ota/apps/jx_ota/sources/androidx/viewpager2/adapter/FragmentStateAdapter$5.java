package androidx.viewpager2.adapter;

import androidx.lifecycle.Lifecycle$Event;
import androidx.lifecycle.w;
import androidx.lifecycle.y;

/* JADX INFO: loaded from: classes.dex */
class FragmentStateAdapter$5 implements w {
    @Override // androidx.lifecycle.w
    public final void onStateChanged(y yVar, Lifecycle$Event lifecycle$Event) {
        if (lifecycle$Event == Lifecycle$Event.ON_DESTROY) {
            throw null;
        }
    }
}
