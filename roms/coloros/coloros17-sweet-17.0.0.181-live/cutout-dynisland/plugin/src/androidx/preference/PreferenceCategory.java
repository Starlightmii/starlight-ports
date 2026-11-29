package androidx.preference;

import android.content.Context;
import android.util.AttributeSet;
import com.oplus.systemui.plugins.R;
import com.oplus.systemui.plugins.r8.AbstractC0510rc;

/* JADX INFO: loaded from: classes2.dex */
public class PreferenceCategory extends PreferenceGroup {
    public PreferenceCategory(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, AbstractC0510rc.j(context, R.attr.preferenceCategoryStyle, android.R.attr.preferenceCategoryStyle));
    }
}
