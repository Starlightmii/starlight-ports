package androidx.appcompat.widget;

import android.widget.EditText;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes.dex */
public final class i3 extends androidx.emoji2.text.g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f781a = 1;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final WeakReference f782b;

    public i3(EditText editText) {
        this.f782b = new WeakReference(editText);
    }

    @Override // androidx.emoji2.text.g
    public void a() {
        switch (this.f781a) {
            case 0:
                SwitchCompat switchCompat = (SwitchCompat) this.f782b.get();
                if (switchCompat != null) {
                    switchCompat.c();
                }
                break;
        }
    }

    @Override // androidx.emoji2.text.g
    public final void b() {
        switch (this.f781a) {
            case 0:
                SwitchCompat switchCompat = (SwitchCompat) this.f782b.get();
                if (switchCompat != null) {
                    switchCompat.c();
                }
                break;
            default:
                f0.h.a((EditText) this.f782b.get(), 1);
                break;
        }
    }

    public i3(SwitchCompat switchCompat) {
        this.f782b = new WeakReference(switchCompat);
    }
}
