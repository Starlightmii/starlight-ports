package com.oplus.systemui.plugins.shared.data.media.parse;

import android.app.Notification;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.Icon;
import android.os.Build;
import android.os.Bundle;
import android.service.notification.StatusBarNotification;
import android.widget.RemoteViews;
import com.oplus.systemui.plugins.R;
import com.oplus.systemui.plugins.r8.AbstractC0324kl;
import com.oplus.systemui.plugins.r8.I6;
import com.oplus.systemui.plugins.shared.data.model.LACardSectionStyle;
import com.oplus.systemui.plugins.shared.data.model.LayoutAlign;
import com.oplus.systemui.plugins.shared.data.model.LiveAlertCardStyle;
import com.oplus.systemui.plugins.shared.data.parse.g;
import com.oplus.systemui.plugins.shared.data.parse.q;
import com.oplus.systemui.plugins.shared.data.parse.s;
import com.oplus.systemui.plugins.shared.data.parse.t;
import com.oplus.systemui.plugins.shared.data.parse.u;
import com.oplus.systemui.plugins.shared.template.component.model.C0854j;
import com.oplus.systemui.plugins.shared.template.component.model.C0857m;
import com.oplus.systemui.plugins.shared.template.component.model.C0862s;
import com.oplus.systemui.plugins.shared.template.component.model.G;
import com.oplus.systemui.plugins.shared.template.component.model.InterfaceC0856l;
import com.oplus.systemui.plugins.shared.template.component.model.L;
import com.oplus.systemui.plugins.shared.template.component.model.LabelType;
import com.oplus.systemui.plugins.shared.template.component.model.P;
import com.oplus.systemui.plugins.shared.template.component.model.r;
import com.oplus.systemui.plugins.shared.template.component.model.w;
import com.oplus.systemui.plugins.shared.template.component.view.IconLabelView;
import com.oplus.utrace.db.UTraceSQLiteHelperKt;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class c implements com.oplus.systemui.plugins.shared.data.model.c {
    public final /* synthetic */ int a;
    public final LiveAlertCardStyle b;
    public final C0854j c;
    public final List d;

    public c(boolean z, int i, g gVar, StatusBarNotification statusBarNotification, LinkedHashMap linkedHashMap) {
        this.a = 3;
        this.b = LiveAlertCardStyle.f;
        this.c = z ? new C0854j(i) : new C0854j(0);
        C0854j c0854j = new C0854j(0);
        gVar.getClass();
        String packageName = statusBarNotification.getPackageName();
        RemoteViews remoteViews = statusBarNotification.getNotification().contentView;
        Intrinsics.checkNotNull(remoteViews);
        Intrinsics.checkNotNull(packageName);
        Pair pair = new Pair(UTraceSQLiteHelperKt.COL_INFO, new com.oplus.systemui.plugins.shared.data.model.e(null, LACardSectionStyle.e, kotlin.collections.a.K(new Pair("customModule", new C0862s(remoteViews, packageName))), null, null, 25));
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        linkedHashMap2.put("buttonList", gVar.h(statusBarNotification, linkedHashMap));
        this.d = AbstractC0324kl.B(new com.oplus.systemui.plugins.shared.data.model.b(c0854j, 0, 0, null, kotlin.collections.a.J(pair, new Pair("extension", new com.oplus.systemui.plugins.shared.data.model.e(LayoutAlign.c, LACardSectionStyle.f, linkedHashMap2, null, null, 24))), null, null, 478));
    }

    @Override // com.oplus.systemui.plugins.shared.data.model.c
    public final int a() {
        switch (this.a) {
        }
        return 0;
    }

    @Override // com.oplus.systemui.plugins.shared.data.model.c
    public final List b() {
        switch (this.a) {
            case 0:
                break;
            case 1:
                break;
            case 2:
                break;
            case 3:
                break;
            case 4:
                break;
            case 5:
                break;
        }
        return this.d;
    }

    @Override // com.oplus.systemui.plugins.shared.data.model.c
    public final Object c() {
        switch (this.a) {
            case 0:
                break;
            case 1:
                break;
            case 2:
                break;
            case 3:
                break;
            case 4:
                break;
            case 5:
                break;
        }
        return this.b;
    }

    @Override // com.oplus.systemui.plugins.shared.data.model.c
    public final InterfaceC0856l d() {
        switch (this.a) {
            case 0:
                break;
            case 1:
                break;
            case 2:
                break;
            case 3:
                break;
            case 4:
                break;
            case 5:
                break;
        }
        return this.c;
    }

    public final String toString() {
        switch (this.a) {
            case 0:
                List list = this.d;
                int size = list.size();
                ArrayList arrayList = new ArrayList(I6.W(list));
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    arrayList.add(((com.oplus.systemui.plugins.shared.data.model.b) it.next()).f.keySet());
                }
                return "card templateStyle: " + this.b + ", pageCount: " + size + ", items: " + arrayList;
            case 1:
                return "card templateStyle: " + this.b + ", item: " + ((com.oplus.systemui.plugins.shared.data.model.b) this.d.get(0)).f;
            case 2:
                return "card templateStyle: " + this.b + ", item: " + ((com.oplus.systemui.plugins.shared.data.model.b) this.d.get(0)).f;
            case 3:
                return "card templateStyle: " + this.b + ", item: " + ((com.oplus.systemui.plugins.shared.data.model.b) this.d.get(0)).f;
            case 4:
                return "card templateStyle: " + this.b + ", item: " + ((com.oplus.systemui.plugins.shared.data.model.b) this.d.get(0)).f;
            case 5:
                return "card templateStyle: " + this.b + ", item: " + ((com.oplus.systemui.plugins.shared.data.model.b) this.d.get(0)).f;
            default:
                return "card templateStyle: " + this.b + ", item: " + ((com.oplus.systemui.plugins.shared.data.model.b) this.d.get(0)).f;
        }
    }

    public c(StatusBarNotification statusBarNotification, q qVar, LinkedHashMap linkedHashMap) {
        C0854j c0854j;
        Bundle bundle;
        this.a = 4;
        this.b = LiveAlertCardStyle.j;
        Notification notification = statusBarNotification.getNotification();
        if (notification != null && (bundle = notification.extras) != null && bundle.getBoolean("android.colorized")) {
            Notification notification2 = statusBarNotification.getNotification();
            c0854j = new C0854j(notification2 != null ? notification2.color : 0);
        } else {
            c0854j = new C0854j(0);
        }
        this.c = c0854j;
        this.d = AbstractC0324kl.B(new com.oplus.systemui.plugins.shared.data.model.b(new C0854j(0), qVar.c.getResources().getDimensionPixelSize(R.dimen.notification_page_normal_padding), 0, null, linkedHashMap, null, null, 476));
    }

    public c(boolean z, int i, u uVar, LinkedHashMap linkedHashMap) {
        C0854j c0854j;
        this.a = 6;
        this.b = LiveAlertCardStyle.d;
        if (z) {
            c0854j = new C0854j(i);
        } else {
            c0854j = new C0854j(0);
        }
        this.c = c0854j;
        this.d = AbstractC0324kl.B(new com.oplus.systemui.plugins.shared.data.model.b(new C0854j(0), uVar.c.getResources().getDimensionPixelSize(R.dimen.notification_page_normal_padding), 0, null, linkedHashMap, null, null, 476));
    }

    public c(boolean z, int i, t tVar, StatusBarNotification statusBarNotification, LinkedHashMap linkedHashMap) {
        C0854j c0854j;
        Icon icon;
        this.a = 5;
        this.b = LiveAlertCardStyle.g;
        if (z) {
            c0854j = new C0854j(i);
        } else {
            c0854j = new C0854j(0);
        }
        this.c = c0854j;
        C0854j c0854j2 = new C0854j(0);
        Pair pair = new Pair(UTraceSQLiteHelperKt.COL_INFO, s.k(tVar, statusBarNotification, linkedHashMap, false, null, null, null, null, null, null, null, 2044));
        Object obj = linkedHashMap.get("oplus.smallIcon");
        Pair pairB = obj instanceof Pair ? (Pair) obj : null;
        Context context = tVar.c;
        if (pairB == null) {
            Bundle bundle = statusBarNotification.getNotification().extras;
            Drawable drawableLoadDrawable = ((bundle == null || (icon = (Icon) bundle.getParcelable("oplus_small_icon", Icon.class)) == null) ? statusBarNotification.getNotification().getSmallIcon() : icon).loadDrawable(context);
            pairB = drawableLoadDrawable != null ? com.heytap.log.core.bean.b.b(context, drawableLoadDrawable, context.getResources().getDimensionPixelSize(R.dimen.card_template_app_icon_size)) : null;
        }
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        if (pairB != null) {
            linkedHashMap2.put("labelModule", new w((r) null, (L) new G((Bitmap) pairB.c(), null, null, null, null, null, ((Boolean) pairB.d()).booleanValue() ? -1 : 0, 2, context.getResources().getDimensionPixelSize(R.dimen.card_template_app_icon_size), context.getResources().getDimensionPixelSize(R.dimen.card_template_app_icon_size), context.getResources().getDimensionPixelSize(R.dimen.card_template_app_icon_radius), null, null, null, null, 30750), (InterfaceC0856l) null, LabelType.c, false, 0.0f, (IconLabelView.IconPosition) null, (IconLabelView.Shape) null, (Integer) null, (Pair) null, 0, (Intent) null, (PendingIntent) null, "", 16364));
        }
        Pair pair2 = new Pair("assist", new com.oplus.systemui.plugins.shared.data.model.e(LayoutAlign.d, LACardSectionStyle.d, linkedHashMap2, null, null, 24));
        Notification.Style style = Notification.Builder.recoverBuilder(context, statusBarNotification.getNotification()).getStyle();
        LinkedHashMap linkedHashMap3 = new LinkedHashMap();
        if (Build.VERSION.SDK_INT >= 36) {
            Notification.ProgressStyle progressStyleH = com.oplus.systemui.livealert.notification.origin.a.r(style) ? com.oplus.systemui.livealert.notification.origin.a.h(style) : null;
            if (progressStyleH != null) {
                int progress = progressStyleH.getProgress();
                Icon progressStartIcon = progressStyleH.getProgressStartIcon();
                Drawable drawableLoadDrawable2 = progressStartIcon != null ? progressStartIcon.loadDrawable(context) : null;
                Icon progressEndIcon = progressStyleH.getProgressEndIcon();
                Drawable drawableLoadDrawable3 = progressEndIcon != null ? progressEndIcon.loadDrawable(context) : null;
                List progressSegments = progressStyleH.getProgressSegments();
                Intrinsics.checkNotNullExpressionValue(progressSegments, "getProgressSegments(...)");
                List progressPoints = progressStyleH.getProgressPoints();
                Intrinsics.checkNotNullExpressionValue(progressPoints, "getProgressPoints(...)");
                Icon progressTrackerIcon = progressStyleH.getProgressTrackerIcon();
                linkedHashMap3.put("progress", new P(progress, drawableLoadDrawable2, drawableLoadDrawable3, progressSegments, progressPoints, progressTrackerIcon != null ? progressTrackerIcon.loadDrawable(context) : null, progressStyleH.isStyledByProgress(), progressStyleH.isProgressIndeterminate()));
            }
        }
        C0857m c0857mH = tVar.h(statusBarNotification, linkedHashMap);
        if (!c0857mH.a.isEmpty()) {
            linkedHashMap3.put("progressButtonList", c0857mH);
        }
        this.d = AbstractC0324kl.B(new com.oplus.systemui.plugins.shared.data.model.b(c0854j2, 0, 0, null, kotlin.collections.a.J(pair, pair2, new Pair("extension", new com.oplus.systemui.plugins.shared.data.model.e(null, LACardSectionStyle.k, linkedHashMap3, null, null, 25))), null, null, 478));
    }

    public c(boolean z, int i, com.oplus.systemui.plugins.shared.data.parse.a aVar, LinkedHashMap linkedHashMap) {
        C0854j c0854j;
        this.a = 1;
        this.b = LiveAlertCardStyle.e;
        if (z) {
            c0854j = new C0854j(i);
        } else {
            c0854j = new C0854j(0);
        }
        this.c = c0854j;
        this.d = AbstractC0324kl.B(new com.oplus.systemui.plugins.shared.data.model.b(new C0854j(0), aVar.c.getResources().getDimensionPixelSize(R.dimen.notification_page_normal_padding), 0, null, linkedHashMap, null, null, 476));
    }

    public c(List list) {
        this.a = 0;
        this.b = LiveAlertCardStyle.i;
        this.c = new C0854j(0);
        this.d = list;
    }

    public c(boolean z, int i, com.oplus.systemui.plugins.shared.data.parse.c cVar, LinkedHashMap linkedHashMap) {
        C0854j c0854j;
        this.a = 2;
        this.b = LiveAlertCardStyle.c;
        if (z) {
            c0854j = new C0854j(i);
        } else {
            c0854j = new C0854j(0);
        }
        this.c = c0854j;
        this.d = AbstractC0324kl.B(new com.oplus.systemui.plugins.shared.data.model.b(new C0854j(0), cVar.c.getResources().getDimensionPixelSize(R.dimen.notification_page_normal_padding), 0, null, linkedHashMap, null, null, 476));
    }
}
