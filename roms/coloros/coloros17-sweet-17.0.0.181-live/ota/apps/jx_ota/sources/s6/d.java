package s6;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;
import android.view.Window;
import android.widget.LinearLayout;
import com.google.android.setupcompat.PartnerCustomizationLayout;
import com.google.android.setupcompat.R$id;
import com.google.android.setupcompat.R$styleable;
import com.google.android.setupcompat.partnerconfig.PartnerConfig;
import com.google.android.setupcompat.view.StatusBarBackgroundLayout;
import okio.Segment;

/* JADX INFO: loaded from: classes.dex */
public final class d implements c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final PartnerCustomizationLayout f13007a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final StatusBarBackgroundLayout f13008b;
    public final LinearLayout c;

    public d(PartnerCustomizationLayout partnerCustomizationLayout, Window window, AttributeSet attributeSet, int i9) {
        this.f13007a = partnerCustomizationLayout;
        View viewB = partnerCustomizationLayout.b(R$id.suc_layout_status);
        if (viewB == null) {
            throw new NullPointerException("sucLayoutStatus cannot be null in StatusBarMixin");
        }
        if (viewB instanceof StatusBarBackgroundLayout) {
            this.f13008b = (StatusBarBackgroundLayout) viewB;
        } else {
            this.c = (LinearLayout) viewB;
        }
        View decorView = window.getDecorView();
        window.setStatusBarColor(0);
        TypedArray typedArrayObtainStyledAttributes = partnerCustomizationLayout.getContext().obtainStyledAttributes(attributeSet, R$styleable.SucStatusBarMixin, i9, 0);
        boolean zB = typedArrayObtainStyledAttributes.getBoolean(R$styleable.SucStatusBarMixin_sucLightStatusBar, (decorView.getSystemUiVisibility() & Segment.SIZE) == 8192);
        if (partnerCustomizationLayout.l()) {
            Context context = partnerCustomizationLayout.getContext();
            zB = com.google.android.setupcompat.partnerconfig.a.a(context).b(context, PartnerConfig.CONFIG_LIGHT_STATUS_BAR);
        }
        if (zB) {
            decorView.setSystemUiVisibility(decorView.getSystemUiVisibility() | Segment.SIZE);
        } else {
            decorView.setSystemUiVisibility(decorView.getSystemUiVisibility() & (-8193));
        }
        a(typedArrayObtainStyledAttributes.getDrawable(R$styleable.SucStatusBarMixin_sucStatusBarBackground));
        typedArrayObtainStyledAttributes.recycle();
    }

    public final void a(Drawable drawable) {
        PartnerCustomizationLayout partnerCustomizationLayout = this.f13007a;
        if (partnerCustomizationLayout.l()) {
            Context context = partnerCustomizationLayout.getContext();
            drawable = com.google.android.setupcompat.partnerconfig.a.a(context).e(context, PartnerConfig.CONFIG_STATUS_BAR_BACKGROUND);
        }
        StatusBarBackgroundLayout statusBarBackgroundLayout = this.f13008b;
        if (statusBarBackgroundLayout == null) {
            this.c.setBackgroundDrawable(drawable);
        } else {
            statusBarBackgroundLayout.setStatusBarBackground(drawable);
        }
    }
}
