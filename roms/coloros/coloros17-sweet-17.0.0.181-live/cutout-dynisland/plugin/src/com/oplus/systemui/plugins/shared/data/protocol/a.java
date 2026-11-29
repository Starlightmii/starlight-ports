package com.oplus.systemui.plugins.shared.data.protocol;

import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.graphics.drawable.Icon;
import android.os.Bundle;
import android.service.notification.StatusBarNotification;
import android.util.LruCache;
import android.view.animation.AnimationUtils;
import android.widget.RemoteViews;
import com.oplus.systemui.plugins.shared.template.component.model.InterfaceC0849e;
import com.oplus.utrace.lib.HLogConst;
import java.net.URISyntaxException;
import java.util.List;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class a {
    public static final com.oplus.systemui.plugins.seedling.card.ui.viewmodel.e c = new com.oplus.systemui.plugins.seedling.card.ui.viewmodel.e(19);
    public static volatile a d;
    public final com.oplus.systemui.plugins.seedling.common.transition.k a;
    public final LruCache b;

    public a() {
        com.oplus.systemui.plugins.seedling.common.transition.k kVar = new com.oplus.systemui.plugins.seedling.common.transition.k();
        kVar.a = kotlin.collections.a.E();
        this.a = kVar;
        this.b = new LruCache(HLogConst.DEFAULT_MAX_LOG_FILES_MB);
    }

    /* JADX WARN: Code duplicated, block: B:38:0x00e5  */
    /* JADX WARN: Type inference failed for: r11v6, types: [java.lang.Object, java.util.Map] */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public static com.heytap.log.strategy.f a(a aVar, Context context, String uri, StatusBarNotification data) {
        com.heytap.log.strategy.f cVar;
        Object obj;
        Object drawable;
        InterfaceC0849e interfaceC0849eB;
        String strC;
        aVar.getClass();
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(uri, "uri");
        Intrinsics.checkNotNullParameter(data, "data");
        Bundle bundle = data.getNotification().extras;
        String pkgName = data.getPackageName();
        b bVarF = com.heytap.log.core.bean.b.F(uri, pkgName);
        if (bVarF == null) {
            return new c(null, "Invalid resource URI: ".concat(uri), null, 13);
        }
        String strG = com.heytap.log.a.g(pkgName, "/", uri);
        LruCache lruCache = aVar.b;
        r rVar = bVarF.a;
        if (rVar.b) {
            Object obj2 = lruCache.get(strG);
            if (obj2 == null) {
                obj2 = null;
            }
            if (obj2 != null && rVar.a(obj2)) {
                return new d(obj2, rVar);
            }
        }
        Intrinsics.checkNotNull(pkgName);
        com.oplus.systemui.plugins.seedling.common.transition.k kVar = aVar.a;
        kVar.getClass();
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(uri, "uri");
        Intrinsics.checkNotNullParameter(pkgName, "pkgName");
        try {
            b bVarF2 = com.heytap.log.core.bean.b.F(uri, pkgName);
            if (bVarF2 == null) {
                cVar = new c(null, "Invalid resource URI: ".concat(uri), null, 13);
            } else {
                r rVar2 = bVarF2.a;
                String str = bVarF2.c;
                String str2 = bVarF2.b;
                List list = (List) kVar.a.get(pkgName);
                if (list == null || !list.contains(rVar2)) {
                    try {
                        if (Intrinsics.areEqual(rVar2, j.e) || Intrinsics.areEqual(rVar2, e.e)) {
                            if (str != null) {
                                Resources resourcesForApplication = context.getPackageManager().getResourcesForApplication(str);
                                Intrinsics.checkNotNullExpressionValue(resourcesForApplication, "getResourcesForApplication(...)");
                                drawable = resourcesForApplication.getDrawable(resourcesForApplication.getIdentifier(str2, "drawable", str), null);
                                obj = drawable;
                            } else {
                                obj = null;
                            }
                        } else if (!Intrinsics.areEqual(rVar2, g.e)) {
                            if (Intrinsics.areEqual(rVar2, f.e)) {
                                int identifier = context.getResources().getIdentifier(str2, "anim", "android");
                                if (identifier != 0) {
                                    drawable = AnimationUtils.loadAnimation(context, identifier);
                                    obj = drawable;
                                }
                            } else {
                                if (Intrinsics.areEqual(rVar2, h.e)) {
                                    drawable = Integer.valueOf(com.oplus.systemui.plugins.seedling.common.transition.k.f(str2));
                                } else if (Intrinsics.areEqual(rVar2, k.e)) {
                                    if (bundle != null) {
                                        drawable = (Icon) bundle.getParcelable(str2, Icon.class);
                                    }
                                } else if (Intrinsics.areEqual(rVar2, l.e)) {
                                    drawable = Intent.parseUri(str2, 0);
                                } else if (!Intrinsics.areEqual(rVar2, m.e)) {
                                    if (Intrinsics.areEqual(rVar2, n.e)) {
                                        if (bundle != null) {
                                            drawable = (RemoteViews) bundle.getParcelable(str2, RemoteViews.class);
                                        }
                                    } else if (Intrinsics.areEqual(rVar2, o.e)) {
                                        if (bundle != null) {
                                            drawable = (PendingIntent) bundle.getParcelable(str2, PendingIntent.class);
                                        }
                                    } else if (Intrinsics.areEqual(rVar2, p.e)) {
                                        strC = com.oplus.systemui.plugins.seedling.common.transition.k.c(context, bVarF2);
                                    } else if (Intrinsics.areEqual(rVar2, i.e)) {
                                        if (bundle != null) {
                                            drawable = bundle.getString(str2);
                                        }
                                    } else {
                                        if (!Intrinsics.areEqual(rVar2, q.e)) {
                                            throw new NoWhenBranchMatchedException();
                                        }
                                        interfaceC0849eB = com.oplus.systemui.plugins.seedling.common.transition.k.b(context, bVarF2);
                                    }
                                }
                                obj = drawable;
                            }
                            obj = null;
                        } else if (str != null) {
                            Resources resourcesForApplication2 = context.getPackageManager().getResourcesForApplication(str);
                            Intrinsics.checkNotNullExpressionValue(resourcesForApplication2, "getResourcesForApplication(...)");
                            drawable = Integer.valueOf(resourcesForApplication2.getColor(resourcesForApplication2.getIdentifier(str2, "color", str), null));
                            obj = drawable;
                        } else {
                            obj = null;
                        }
                    } catch (Resources.NotFoundException | IllegalArgumentException | URISyntaxException unused) {
                    }
                    if (obj == null) {
                        obj = interfaceC0849eB;
                        obj = strC;
                        obj = str2;
                        obj = null;
                    }
                    if (obj == null || !bVarF2.a.a(obj)) {
                        r rVar3 = bVarF2.a;
                        cVar = new c(rVar3, "Unsupported resource type: " + rVar3, null, 12);
                    } else {
                        cVar = new d(obj, bVarF2.a);
                    }
                } else {
                    cVar = new c(rVar2, "Disabled resource type: " + rVar2, null, 12);
                }
            }
        } catch (Exception e) {
            cVar = new c(null, com.heytap.log.a.B("Failed to resolve resource: ", e.getMessage()), e, 1);
        }
        if (cVar instanceof d) {
            if (rVar.b) {
                lruCache.put(strG, ((d) cVar).g);
            }
        } else if (!(cVar instanceof c)) {
            throw new NoWhenBranchMatchedException();
        }
        return cVar;
    }
}
