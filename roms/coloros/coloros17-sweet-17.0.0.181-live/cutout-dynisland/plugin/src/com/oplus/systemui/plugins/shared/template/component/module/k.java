package com.oplus.systemui.plugins.shared.template.component.module;

import android.content.Context;
import android.content.pm.PackageManager;
import android.content.res.Configuration;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.RemoteViews;
import com.android.systemui.plugins.OplusPluginDependency;
import com.android.systemui.plugins.Plugin;
import com.android.systemui.plugins.remoteViews.RemoteViewsWrapper;
import com.oplus.systemui.plugins.shared.template.component.model.C0862s;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
public final class k extends AbstractC0863a {
    public final Context c;
    public final FrameLayout d;
    public final com.oplus.systemui.plugins.shared.template.action.a e;

    public k(Context context, FrameLayout remoteViewParent, com.oplus.systemui.plugins.shared.template.action.a aVar) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(remoteViewParent, "remoteViewParent");
        Intrinsics.checkNotNullParameter("customModule", "name");
        this.c = context;
        this.d = remoteViewParent;
        this.e = aVar;
    }

    @Override // com.oplus.systemui.plugins.shared.template.component.module.AbstractC0863a
    public final void b(com.oplus.systemui.plugins.shared.template.component.model.v vVar) throws PackageManager.NameNotFoundException {
        String str;
        View viewApply;
        C0862s data = (C0862s) vVar;
        Intrinsics.checkNotNullParameter(data, "data");
        RemoteViews remoteViews = data.a;
        FrameLayout frameLayout = this.d;
        frameLayout.removeAllViews();
        if (remoteViews == null || (str = data.b) == null || str.length() == 0) {
            return;
        }
        Context context = this.c;
        Context contextCreatePackageContext = context.createPackageContext(str, 3);
        if (contextCreatePackageContext != null) {
            Configuration configuration = new Configuration(contextCreatePackageContext.getResources().getConfiguration());
            configuration.uiMode = 32;
            Context contextCreateConfigurationContext = contextCreatePackageContext.createConfigurationContext(configuration);
            if (contextCreateConfigurationContext != null) {
                context = contextCreateConfigurationContext;
            }
        }
        View viewApply2 = null;
        try {
            j jVar = new j(this);
            RemoteViewsWrapper remoteViewsWrapper = (RemoteViewsWrapper) OplusPluginDependency.get((Plugin) null, RemoteViewsWrapper.class);
            viewApply2 = (remoteViewsWrapper == null || (viewApply = remoteViewsWrapper.apply(remoteViews, context, frameLayout, jVar)) == null) ? remoteViews.apply(context, frameLayout) : viewApply;
        } catch (Exception | NoClassDefFoundError unused) {
        }
        if (viewApply2 != null) {
            frameLayout.addView(viewApply2);
        }
    }

    @Override // com.oplus.systemui.plugins.shared.template.component.module.AbstractC0863a
    public final Class j() {
        return C0862s.class;
    }

    @Override // com.oplus.systemui.plugins.shared.template.component.module.AbstractC0863a
    public final String k() {
        return "customModule";
    }

    @Override // com.oplus.systemui.plugins.shared.template.component.module.AbstractC0863a
    public final void l() {
        this.d.setVisibility(8);
    }

    @Override // com.oplus.systemui.plugins.shared.template.component.module.AbstractC0863a
    public final void n() {
        this.d.setVisibility(0);
    }
}
