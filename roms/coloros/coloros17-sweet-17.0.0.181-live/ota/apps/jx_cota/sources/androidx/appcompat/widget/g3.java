package androidx.appcompat.widget;

import android.widget.EditText;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes.dex */
public final class g3 extends androidx.emoji2.text.g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f747a = 1;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final WeakReference f748b;

    public g3(EditText editText) {
        this.f748b = new WeakReference(editText);
    }

    @Override // androidx.emoji2.text.g
    public void a() {
        switch (this.f747a) {
            case 0:
                SwitchCompat switchCompat = (SwitchCompat) this.f748b.get();
                if (switchCompat != null) {
                    switchCompat.c();
                }
                break;
        }
    }

    @Override // androidx.emoji2.text.g
    public final void b() {
        switch (this.f747a) {
            case 0:
                SwitchCompat switchCompat = (SwitchCompat) this.f748b.get();
                if (switchCompat != null) {
                    switchCompat.c();
                }
                break;
            default:
                s0.h.a((EditText) this.f748b.get(), 1);
                break;
        }
    }

    public g3(SwitchCompat switchCompat) {
        this.f748b = new WeakReference(switchCompat);
    }
}
