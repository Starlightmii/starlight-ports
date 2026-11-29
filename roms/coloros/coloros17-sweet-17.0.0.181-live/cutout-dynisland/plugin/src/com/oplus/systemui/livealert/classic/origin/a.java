package com.oplus.systemui.livealert.classic.origin;

import android.app.PendingIntent;
import android.content.Context;
import android.graphics.Insets;
import android.graphics.drawable.Drawable;
import com.coui.appcompat.vibrateutil.VibrateUtils;
import com.oplus.seedling.sdk.seedling.SeedlingUIData;
import com.oplus.systemui.plugins.livealert.lib.EntryType;
import com.oplus.systemui.plugins.r8.L6;
import com.oplus.systemui.plugins.seedling.capsule.animation.C0807p;
import com.oplus.systemui.plugins.seedling.card.ui.view.CardContainer;
import com.oplus.systemui.plugins.seedling.common.transition.AnimRunningState;
import com.oplus.systemui.plugins.seedling.common.transition.r;
import com.oplus.systemui.plugins.seedling.engine.statemachineengine.B;
import com.oplus.systemui.plugins.seedling.engine.statemachineengine.C0822a;
import com.oplus.systemui.plugins.seedling.engine.statemachineengine.q;
import com.oplus.systemui.plugins.seedling.plugin.SeedlingPluginService;
import com.oplus.systemui.plugins.shared.data.media.model.s;
import com.oplus.systemui.plugins.shared.data.media.model.t;
import com.oplus.systemui.plugins.shared.data.media.model.y;
import com.oplus.wrapper.content.ContentResolver;
import com.oplus.wrapper.view.SurfaceControl;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ArrayIteratorKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import pantanal.annotaions.EntranceTypeKt;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class a implements Function0 {
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;

    public /* synthetic */ a(int i, Object obj) {
        this.b = i;
        this.c = obj;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        Insets opticalInsets;
        CardContainer cardContainer;
        com.oplus.systemui.plugins.seedling.card.ui.model.k cardUiState;
        String str;
        switch (this.b) {
            case 0:
                com.oplus.systemui.plugins.livealert.lib.l lVar = com.oplus.systemui.livealert.classic.common.c.b.i().a;
                boolean z = false;
                if (lVar != null) {
                    Context context = lVar.a;
                    String pkg = ((e) this.c).a.getPackageName();
                    Intrinsics.checkNotNullExpressionValue(pkg, "getPackageName(...)");
                    Intrinsics.checkNotNullParameter(context, "context");
                    Intrinsics.checkNotNullParameter(pkg, "pkg");
                    if (context.getPackageManager().checkPermission("oppo.permission.OPPO_COMPONENT_SAFE", pkg) == 0) {
                        z = true;
                    }
                }
                return Boolean.valueOf(z);
            case 1:
                com.oplus.systemui.plugins.livealert.lib.l lVar2 = com.oplus.systemui.livealert.notification.common.b.b.k().a;
                boolean z2 = false;
                if (lVar2 != null) {
                    Context context2 = lVar2.a;
                    String pkg2 = ((com.oplus.systemui.livealert.notification.origin.d) this.c).a.getPackageName();
                    Intrinsics.checkNotNullExpressionValue(pkg2, "getPackageName(...)");
                    Intrinsics.checkNotNullParameter(context2, "context");
                    Intrinsics.checkNotNullParameter(pkg2, "pkg");
                    if (context2.getPackageManager().checkPermission("oppo.permission.OPPO_COMPONENT_SAFE", pkg2) == 0) {
                        z2 = true;
                    }
                }
                return Boolean.valueOf(z2);
            case 2:
                return new ContentResolver(((com.oplus.systemui.plugins.baseservice.i) this.c).a.getContentResolver());
            case 3:
                return ArrayIteratorKt.iterator((Object[]) this.c);
            case 4:
                return ((List) this.c).iterator();
            case 5:
                Drawable drawable = ((C0807p) this.c).f;
                if (drawable != null && (opticalInsets = drawable.getOpticalInsets()) != null) {
                    return opticalInsets;
                }
                Insets NONE = Insets.NONE;
                Intrinsics.checkNotNullExpressionValue(NONE, "NONE");
                return NONE;
            case 6:
                return new com.oplus.systemui.plugins.seedling.card.ui.decoration.a(((CardContainer) this.c).h);
            case 7:
                com.oplus.systemui.plugins.seedling.card.window.i.o.s(((com.oplus.systemui.plugins.seedling.card.ui.viewmodel.h) this.c).c, null).d();
                return Unit.a;
            case 8:
                return com.oplus.systemui.plugins.seedling.card.window.i.o.s(((com.oplus.systemui.plugins.seedling.card.ui.viewmodel.o) this.c).a, null);
            case 9:
                com.oplus.systemui.plugins.seedling.card.window.i iVar = (com.oplus.systemui.plugins.seedling.card.window.i) this.c;
                com.oplus.systemui.plugins.seedling.card.ui.view.e eVar = iVar.g;
                if ((eVar == null || (cardContainer = eVar.getCardContainer()) == null || (cardUiState = cardContainer.getCardUiState()) == null || !cardUiState.b) && com.oplus.systemui.plugins.seedling.card.ui.viewmodel.h.r.p(iVar.a).n()) {
                    iVar.i(true);
                } else {
                    iVar.i(false);
                }
                return Unit.a;
            case 10:
                return new SurfaceControl.Transaction((android.view.SurfaceControl.Transaction) ((com.heytap.log.log.h) this.c).e);
            case SeedlingUIData.REMIND_LEVEL_STRONG_SHORT /* 11 */:
                AnimRunningState animRunningState = AnimRunningState.d;
                ((r) this.c).getClass();
                r.e(animRunningState);
                return Unit.a;
            case SeedlingUIData.REMIND_LEVEL_STRONG_LONG /* 12 */:
                return new ContentResolver(((com.oplus.systemui.plugins.seedling.data.config.l) this.c).a.getContentResolver());
            case SeedlingUIData.REMIND_LEVEL_STRONG_ALWAYS /* 13 */:
                EntryType entryType = EntryType.ENTRY_STATUS_BAR;
                com.oplus.systemui.plugins.seedling.data.interactor.m mVar = (com.oplus.systemui.plugins.seedling.data.interactor.m) this.c;
                return L6.l0(mVar.a(entryType), mVar.a(EntryType.ENTRY_NOTIFICATION));
            case 14:
                return com.heytap.log.a.C("AnimationScene '", ((com.oplus.systemui.plugins.seedling.engine.animatorengine.h) this.c).i, "' interrupted before run");
            case 15:
                return com.heytap.log.a.B("raise event ", ((C0822a) this.c).d);
            case 16:
                return com.heytap.log.a.B("try transfer ", ((com.oplus.systemui.plugins.seedling.engine.statemachineengine.n) this.c).c.e);
            case 17:
                return com.heytap.log.a.B("try doo ", ((q) this.c).f().i);
            case 18:
                return "emptyEvent: emptyListeners:" + ((B) this.c).h;
            case 19:
                com.oplus.systemui.plugins.seedling.engine.taskengine.a aVar = (com.oplus.systemui.plugins.seedling.engine.taskengine.a) this.c;
                return "action " + aVar.i + " status changed to " + aVar.k() + " before start";
            case EntranceTypeKt.ENTRANCE_HOST_ID_STATUS_BAR /* 20 */:
                return "ignore post when task is completed " + ((com.oplus.systemui.plugins.seedling.engine.taskengine.o) this.c);
            case 21:
                return com.heytap.log.a.C("action '", ((com.oplus.systemui.plugins.seedling.engine.taskengine.c) ((com.oplus.systemui.plugins.seedling.engine.taskengine.h) this.c)).i, "' skipped");
            case 22:
                com.oplus.systemui.plugins.seedling.engine.taskengine.h hVar = (com.oplus.systemui.plugins.seedling.engine.taskengine.h) ((Ref.ObjectRef) this.c).element;
                if (hVar == null || (str = ((com.oplus.systemui.plugins.seedling.engine.taskengine.c) hVar).i) == null) {
                    str = "null";
                }
                return "SequenceTask.interruptImpl curAction=" + str + ", supportInterrupt=" + (hVar != null ? Boolean.valueOf(com.heytap.log.strategy.f.S(hVar)) : null);
            case 23:
                com.oplus.systemui.plugins.seedling.notification.surface.e handler = (com.oplus.systemui.plugins.seedling.notification.surface.e) this.c;
                com.oplus.systemui.plugins.seedling.notification.surface.b bVar = new com.oplus.systemui.plugins.seedling.notification.surface.b(handler.a, handler.b, handler.c);
                Intrinsics.checkNotNullParameter(handler, "handler");
                bVar.e.add(handler);
                return bVar;
            case 24:
                com.oplus.systemui.plugins.seedling.notification.surface.viewholder.i iVar2 = (com.oplus.systemui.plugins.seedling.notification.surface.viewholder.i) this.c;
                if (iVar2.c.isAttachedToWindow()) {
                    return com.oplus.systemui.plugins.common.util.o.x(iVar2.c, "getViewRootImpl", null, new Object[0]);
                }
                throw new IllegalStateException("view is not attached to window");
            case VibrateUtils.MIN_VIBRATOR_TIME /* 25 */:
                return SeedlingPluginService.onDestroy$lambda$8((SeedlingPluginService) this.c);
            case 26:
                com.oplus.systemui.plugins.shared.data.media.model.m mVar2 = (com.oplus.systemui.plugins.shared.data.media.model.m) this.c;
                return Integer.valueOf(mVar2.b.hashCode() + (mVar2.a.hashCode() * 31));
            case 27:
                com.oplus.systemui.plugins.shared.data.media.model.o oVar = (com.oplus.systemui.plugins.shared.data.media.model.o) this.c;
                String str2 = oVar.a;
                int iHashCode = (oVar.b.hashCode() + ((str2 != null ? str2.hashCode() : 0) * 31)) * 31;
                String str3 = oVar.c;
                int iB = (((com.oplus.systemui.plugins.common.util.o.b(oVar.d) + ((iHashCode + (str3 != null ? str3.hashCode() : 0)) * 31)) * 31) + oVar.e) * 31;
                String str4 = oVar.f;
                int iHashCode2 = (iB + (str4 != null ? str4.hashCode() : 0)) * 31;
                String str5 = oVar.g;
                int iD = com.heytap.log.a.d((iHashCode2 + (str5 != null ? str5.hashCode() : 0)) * 31, 31, oVar.h);
                com.oplus.systemui.plugins.shared.data.media.model.o oVar2 = oVar.i;
                return Integer.valueOf(iD + (oVar2 != null ? oVar2.hashCode() : 0));
            case 28:
                List list = ((s) this.c).a;
                return Integer.valueOf(list != null ? list.hashCode() : 0);
            default:
                t tVar = (t) this.c;
                String str6 = tVar.a;
                int iHashCode3 = (str6 != null ? str6.hashCode() : 0) * 31;
                String str7 = tVar.b;
                int iHashCode4 = (iHashCode3 + (str7 != null ? str7.hashCode() : 0)) * 31;
                PendingIntent pendingIntent = tVar.c;
                int iHashCode5 = (iHashCode4 + (pendingIntent != null ? pendingIntent.hashCode() : 0)) * 31;
                y yVar = tVar.d;
                int iHashCode6 = (iHashCode5 + (yVar != null ? yVar.hashCode() : 0)) * 31;
                String str8 = tVar.e;
                int iHashCode7 = (iHashCode6 + (str8 != null ? str8.hashCode() : 0)) * 31;
                y yVar2 = tVar.f;
                int iHashCode8 = (tVar.g.hashCode() + ((iHashCode7 + (yVar2 != null ? yVar2.hashCode() : 0)) * 31)) * 31;
                String str9 = tVar.h;
                int iHashCode9 = (iHashCode8 + (str9 != null ? str9.hashCode() : 0)) * 31;
                String str10 = tVar.i;
                int iHashCode10 = (iHashCode9 + (str10 != null ? str10.hashCode() : 0)) * 31;
                y yVar3 = tVar.j;
                int iHashCode11 = (iHashCode10 + (yVar3 != null ? yVar3.hashCode() : 0)) * 31;
                String str11 = tVar.k;
                int iHashCode12 = (iHashCode11 + (str11 != null ? str11.hashCode() : 0)) * 31;
                String str12 = tVar.l;
                int iHashCode13 = (iHashCode12 + (str12 != null ? str12.hashCode() : 0)) * 31;
                String str13 = tVar.m;
                int iHashCode14 = (iHashCode13 + (str13 != null ? str13.hashCode() : 0)) * 31;
                List list2 = tVar.n;
                int iHashCode15 = (iHashCode14 + (list2 != null ? list2.hashCode() : 0)) * 31;
                List list3 = tVar.o;
                int iHashCode16 = (iHashCode15 + (list3 != null ? list3.hashCode() : 0)) * 31;
                s sVar = tVar.p;
                return Integer.valueOf(Boolean.hashCode(tVar.s) + ((tVar.r.hashCode() + com.heytap.log.a.d((iHashCode16 + (sVar != null ? sVar.hashCode() : 0)) * 31, 31, tVar.q)) * 31));
        }
    }
}
