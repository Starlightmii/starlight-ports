package androidx.preference;

import android.R;
import android.content.Context;
import android.util.AttributeSet;

/* JADX INFO: loaded from: classes.dex */
public final class PreferenceScreen extends PreferenceGroup {

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public final boolean f1916b0;

    public PreferenceScreen(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, t.a.b(context, R$attr.preferenceScreenStyle, R.attr.preferenceScreenStyle));
        this.f1916b0 = true;
    }

    /* JADX WARN: Type inference failed for: r1v2, types: [androidx.preference.x, java.lang.Object] */
    @Override // androidx.preference.Preference
    public final void s() {
        ?? r1;
        if (this.f1896s != null || this.f1897t != null || this.V.size() == 0 || (r1 = this.f1887b.f1976j) == 0) {
            return;
        }
        r1.a();
    }
}
