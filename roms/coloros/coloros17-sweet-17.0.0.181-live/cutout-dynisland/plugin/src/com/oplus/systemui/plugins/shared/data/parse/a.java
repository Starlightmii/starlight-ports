package com.oplus.systemui.plugins.shared.data.parse;

import android.app.Notification;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.Icon;
import android.os.Bundle;
import android.service.notification.StatusBarNotification;
import com.oplus.systemui.plugins.R;
import com.oplus.systemui.plugins.shared.data.model.LACardSectionStyle;
import com.oplus.systemui.plugins.shared.data.model.LayoutAlign;
import com.oplus.systemui.plugins.shared.template.component.model.C0857m;
import com.oplus.systemui.plugins.shared.template.component.model.G;
import com.oplus.systemui.plugins.shared.template.component.model.InterfaceC0856l;
import com.oplus.systemui.plugins.shared.template.component.model.L;
import com.oplus.systemui.plugins.shared.template.component.model.LabelType;
import com.oplus.systemui.plugins.shared.template.component.view.IconLabelView;
import com.oplus.utrace.db.UTraceSQLiteHelperKt;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class a extends s {
    public final Context c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(Context context, Context hostContext) {
        super(context, hostContext);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(hostContext, "hostContext");
        this.c = context;
    }

    /* JADX WARN: Code duplicated, block: B:9:0x0025  */
    @Override // com.oplus.systemui.plugins.shared.data.parse.v
    public final com.oplus.systemui.plugins.shared.data.model.c c(StatusBarNotification data, LinkedHashMap dataRepo) {
        boolean z;
        Icon smallIcon;
        Bundle bundle;
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(dataRepo, "dataRepo");
        Notification notification = data.getNotification();
        if (notification != null && (bundle = notification.extras) != null) {
            z = bundle.getBoolean("android.colorized");
        }
        Notification notification2 = data.getNotification();
        int i = notification2 != null ? notification2.color : 0;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put(UTraceSQLiteHelperKt.COL_INFO, q(data, dataRepo, false));
        Object obj = dataRepo.get("oplus.smallIcon");
        com.oplus.systemui.plugins.shared.data.model.e eVar = null;
        Pair pairB = obj instanceof Pair ? (Pair) obj : null;
        Context context = this.c;
        if (pairB == null) {
            Bundle bundle2 = data.getNotification().extras;
            if (bundle2 == null || (smallIcon = (Icon) bundle2.getParcelable("oplus_small_icon", Icon.class)) == null) {
                smallIcon = data.getNotification().getSmallIcon();
            }
            Drawable drawableLoadDrawable = smallIcon.loadDrawable(context);
            pairB = drawableLoadDrawable != null ? com.heytap.log.core.bean.b.b(context, drawableLoadDrawable, context.getResources().getDimensionPixelSize(R.dimen.card_template_app_icon_size)) : null;
        }
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        if (pairB != null) {
            linkedHashMap2.put("labelModule", new com.oplus.systemui.plugins.shared.template.component.model.w((com.oplus.systemui.plugins.shared.template.component.model.r) null, (L) new G((Bitmap) pairB.c(), null, null, null, null, null, ((Boolean) pairB.d()).booleanValue() ? -1 : 0, 2, context.getResources().getDimensionPixelSize(R.dimen.card_template_app_icon_size), context.getResources().getDimensionPixelSize(R.dimen.card_template_app_icon_size), context.getResources().getDimensionPixelSize(R.dimen.card_template_app_icon_radius), null, null, null, null, 30750), (InterfaceC0856l) null, LabelType.c, false, 0.0f, (IconLabelView.IconPosition) null, (IconLabelView.Shape) null, (Integer) null, (Pair) null, 0, (Intent) null, (PendingIntent) null, "", 16364));
        }
        linkedHashMap.put("assist", new com.oplus.systemui.plugins.shared.data.model.e(LayoutAlign.d, LACardSectionStyle.d, linkedHashMap2, null, null, 24));
        C0857m c0857mH = h(data, dataRepo);
        List list = c0857mH.a;
        if (list != null && !list.isEmpty()) {
            LinkedHashMap linkedHashMap3 = new LinkedHashMap();
            linkedHashMap3.put("buttonList", c0857mH);
            eVar = new com.oplus.systemui.plugins.shared.data.model.e(LayoutAlign.c, LACardSectionStyle.f, linkedHashMap3, null, null, 24);
        }
        if (eVar != null) {
        }
        return new com.oplus.systemui.plugins.shared.data.media.parse.c(z, i, this, linkedHashMap);
    }

    @Override // com.oplus.systemui.plugins.shared.data.parse.v
    public final com.oplus.systemui.plugins.shared.data.model.c e(StatusBarNotification data, LinkedHashMap dataRepo) {
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(dataRepo, "dataRepo");
        return null;
    }

    @Override // com.oplus.systemui.plugins.shared.data.parse.v
    public final com.oplus.systemui.plugins.shared.data.model.c f(StatusBarNotification data, LinkedHashMap dataRepo) {
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(dataRepo, "dataRepo");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put(UTraceSQLiteHelperKt.COL_INFO, q(data, dataRepo, true));
        com.oplus.systemui.plugins.shared.data.model.e eVarJ = j(data, dataRepo);
        if (eVarJ != null) {
        }
        return new com.oplus.systemui.plugins.shared.data.media.parse.e(dataRepo, linkedHashMap, 1);
    }

    public final com.oplus.systemui.plugins.shared.data.model.e q(StatusBarNotification statusBarNotification, LinkedHashMap linkedHashMap, boolean z) {
        Bundle bundle = statusBarNotification.getNotification().extras;
        CharSequence charSequence = bundle != null ? bundle.getCharSequence("android.title") : null;
        Bundle bundle2 = statusBarNotification.getNotification().extras;
        CharSequence charSequence2 = bundle2 != null ? bundle2.getCharSequence("android.text") : null;
        Bundle bundle3 = statusBarNotification.getNotification().extras;
        CharSequence charSequence3 = bundle3 != null ? bundle3.getCharSequence("android.title.big") : null;
        CharSequence charSequence4 = (charSequence3 == null || charSequence3.length() == 0) ? charSequence : charSequence3;
        Bundle bundle4 = statusBarNotification.getNotification().extras;
        CharSequence charSequence5 = bundle4 != null ? bundle4.getCharSequence("android.bigText") : null;
        return s.k(this, statusBarNotification, linkedHashMap, z, charSequence4, (charSequence5 == null || charSequence5.length() == 0) ? charSequence2 : charSequence5, null, null, null, null, null, 2016);
    }
}
