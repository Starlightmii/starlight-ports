package s6;

import android.view.Window;
import com.google.android.setupcompat.PartnerCustomizationLayout;
import com.google.android.setupcompat.internal.TemplateLayout;

/* JADX INFO: loaded from: classes.dex */
public final class e implements c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final TemplateLayout f13009a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Window f13010b;
    public final boolean c;

    public e(TemplateLayout templateLayout, Window window) {
        this.f13009a = templateLayout;
        this.f13010b = window;
        this.c = (templateLayout instanceof PartnerCustomizationLayout) && ((PartnerCustomizationLayout) templateLayout).l();
    }
}
