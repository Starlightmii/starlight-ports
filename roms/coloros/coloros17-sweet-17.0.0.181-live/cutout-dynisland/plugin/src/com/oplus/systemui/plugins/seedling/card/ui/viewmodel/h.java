package com.oplus.systemui.plugins.seedling.card.ui.viewmodel;

import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.view.ViewParent;
import com.android.systemui.plugins.custom.CustomRowEntry;
import com.android.systemui.plugins.statusbar.SeedlingPlugin;
import com.oplus.systemui.livealert.seedling.origin.x;
import com.oplus.systemui.plugins.livealert.lib.SourceType;
import com.oplus.systemui.plugins.r8.H6;
import com.oplus.systemui.plugins.r8.I6;
import com.oplus.systemui.plugins.seedling.animatorscenes.AnimatorSceneType;
import com.oplus.systemui.plugins.seedling.card.animation.y;
import com.oplus.systemui.plugins.seedling.card.ui.view.CardContainer;
import com.oplus.systemui.plugins.seedling.card.ui.view.CardView;
import com.oplus.systemui.plugins.seedling.plugin.process.CallHandler;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.EmptyList;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class h extends com.oplus.systemui.plugins.seedling.base.b {
    public static final e r = new e(0);
    public static volatile h s;
    public final Context c;
    public List d;
    public Object e;
    public com.oplus.systemui.plugins.seedling.card.ui.model.k f;
    public String g;
    public boolean h;
    public final com.heytap.log.collect.auto.d i;
    public final ArrayList j;
    public HashSet k;
    public com.oplus.systemui.plugins.seedling.card.ui.view.c l;
    public l m;
    public final com.oplus.systemui.plugins.seedling.capsule.ui.viewmodel.m n;
    public final com.oplus.systemui.plugins.seedling.capsule.data.repo.g o;
    public final g p;
    public final d q;

    public h(Context context) {
        super(context);
        this.c = context;
        EmptyList emptyList = EmptyList.b;
        this.d = emptyList;
        this.e = emptyList;
        this.f = new com.oplus.systemui.plugins.seedling.card.ui.model.k(emptyList, false);
        this.g = "";
        this.i = new com.heytap.log.collect.auto.d();
        this.j = new ArrayList();
        this.n = new com.oplus.systemui.plugins.seedling.capsule.ui.viewmodel.m(2, this);
        com.oplus.systemui.plugins.seedling.capsule.data.repo.g gVar = new com.oplus.systemui.plugins.seedling.capsule.data.repo.g(1, this);
        this.o = gVar;
        g gVar2 = new g();
        this.p = gVar2;
        this.q = new d(this);
        com.oplus.systemui.plugins.seedling.statemachine.i.i(gVar);
        com.oplus.systemui.plugins.seedling.statemachine.i.g(gVar2);
        this.b = new d(this);
    }

    public static f j(h hVar, boolean z, com.oplus.systemui.plugins.seedling.card.ui.model.o oVar, int i) {
        if ((i & 1) != 0) {
            z = false;
        }
        if ((i & 8) != 0) {
            oVar = null;
        }
        hVar.getClass();
        return new f(z, hVar, oVar);
    }

    @Override // com.oplus.systemui.plugins.seedling.base.b
    public final com.oplus.systemui.plugins.seedling.common.transition.e b(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        ViewParent parent = view.getParent();
        CardView cardView = parent instanceof CardView ? (CardView) parent : null;
        if (cardView != null) {
            return new y(this.a, cardView);
        }
        return null;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Iterable, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r11v2, types: [java.lang.Object, java.util.Collection] */
    /* JADX WARN: Type inference failed for: r11v6, types: [java.lang.Object, java.util.List] */
    /* JADX WARN: Type inference failed for: r1v4, types: [java.lang.Iterable, java.lang.Object] */
    public final boolean e(String str, f fVar) {
        Object next;
        Integer numW;
        Iterator it = this.e.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            numW = ((com.oplus.systemui.plugins.seedling.card.data.model.a) next).k.a.w(101);
            if ((numW != null && numW.intValue() == 2) || numW == null) {
                break;
            }
        } while (numW.intValue() == 3);
        if (((com.oplus.systemui.plugins.seedling.card.data.model.a) next) == null) {
            com.oplus.systemui.plugins.common.util.o.B("CapsuleCard", "CardContainerViewModel", "touch out no response", 8);
            return false;
        }
        ?? r1 = this.e;
        ArrayList arrayList = new ArrayList();
        for (Object obj : r1) {
            Integer numW2 = ((com.oplus.systemui.plugins.seedling.card.data.model.a) obj).k.a.w(101);
            if (numW2 != null && numW2.intValue() == 2) {
                arrayList.add(obj);
            } else if (numW2 != null) {
                numW2.intValue();
            }
        }
        int size = arrayList.size();
        int i = 0;
        int i2 = 0;
        while (true) {
            boolean z = true;
            if (i2 >= size) {
                com.heytap.log.strategy.f.P(new com.oplus.systemui.plugins.seedling.statemachine.event.c(str, fVar, this.n));
                int size2 = arrayList.size();
                int i3 = 0;
                while (i3 < size2) {
                    Object obj2 = arrayList.get(i3);
                    i3++;
                    com.oplus.systemui.plugins.seedling.card.data.model.a aVar = (com.oplus.systemui.plugins.seedling.card.data.model.a) obj2;
                    aVar.k.c();
                    q(6, aVar.a, null);
                }
                if (arrayList.isEmpty() && !Intrinsics.areEqual(str, "EVENT_WINDOW_STATE")) {
                    q(5, !this.e.isEmpty() ? ((com.oplus.systemui.plugins.seedling.card.data.model.a) this.e.get(0)).a : "", null);
                }
                return true;
            }
            Object obj3 = arrayList.get(i2);
            i2++;
            int i4 = i + 1;
            if (i < 0) {
                H6.V();
                throw null;
            }
            com.oplus.systemui.plugins.seedling.capsule.data.repo.c cVar = ((com.oplus.systemui.plugins.seedling.card.data.model.a) obj3).k;
            if (i != arrayList.size() - 1) {
                z = false;
            }
            cVar.g(z);
            i = i4;
        }
    }

    public final void f(com.heytap.log.strategy.f action) {
        Intrinsics.checkNotNullParameter(action, "action");
        if (action instanceof com.oplus.systemui.plugins.seedling.card.ui.model.j) {
            h(action);
            return;
        }
        if (!Intrinsics.areEqual(this.g, "CARD_STATE_AUTO") && !Intrinsics.areEqual(this.g, "CARD_STATE_MANUAL")) {
            com.oplus.systemui.plugins.common.util.o.B("CapsuleCard", "CardContainerViewModel", "no dispatch: " + action + ", state: " + this.g, 8);
            return;
        }
        if (action instanceof com.oplus.systemui.plugins.seedling.card.ui.model.c) {
            com.oplus.systemui.plugins.seedling.engine.statemachineengine.q qVar = com.oplus.systemui.plugins.seedling.statemachine.i.a;
            AnimatorSceneType animatorSceneType = AnimatorSceneType.CAPSULE_TO_CARD;
            com.oplus.systemui.plugins.seedling.engine.statemachineengine.q qVar2 = com.oplus.systemui.plugins.seedling.statemachine.i.a;
            Boolean boolValueOf = Boolean.valueOf(qVar2.a.l);
            if (qVar2.a.j == animatorSceneType && Intrinsics.areEqual(boolValueOf, Boolean.TRUE)) {
                h(action);
                return;
            }
        }
        com.oplus.systemui.plugins.seedling.statemachine.i.m(new a(this, action), new com.oplus.systemui.plugins.seedling.capsule.ui.viewmodel.f(1, action));
    }

    public final void g(com.heytap.log.strategy.f action) {
        Intrinsics.checkNotNullParameter(action, "action");
        if (Intrinsics.areEqual(this.g, "CARD_STATE_AUTO") || Intrinsics.areEqual(this.g, "CARD_STATE_MANUAL")) {
            com.oplus.systemui.plugins.seedling.statemachine.i.m(new a(action, this), new com.oplus.systemui.plugins.seedling.capsule.ui.viewmodel.r(3));
        }
    }

    /* JADX WARN: Code duplicated, block: B:34:0x00ae  */
    /* JADX WARN: Code duplicated, block: B:45:0x00e5  */
    /* JADX WARN: Code duplicated, block: B:47:0x00f2  */
    /* JADX WARN: Code duplicated, block: B:52:0x0112  */
    /* JADX WARN: Code duplicated, block: B:54:0x0127 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:55:0x0129  */
    /* JADX WARN: Code duplicated, block: B:57:0x012f  */
    /* JADX WARN: Code duplicated, block: B:59:0x013b  */
    /* JADX WARN: Code duplicated, block: B:61:0x013f  */
    /* JADX WARN: Code duplicated, block: B:63:0x0147  */
    /* JADX WARN: Code duplicated, block: B:66:0x014f  */
    /* JADX WARN: Code duplicated, block: B:68:0x0152  */
    /* JADX WARN: Code duplicated, block: B:69:0x0156  */
    /* JADX WARN: Code duplicated, block: B:72:0x0163  */
    /* JADX WARN: Code duplicated, block: B:74:0x018c  */
    /* JADX WARN: Code duplicated, block: B:78:0x0192  */
    /* JADX WARN: Code duplicated, block: B:81:0x01b2  */
    /* JADX WARN: Code duplicated, block: B:82:0x01b5  */
    /* JADX WARN: Code duplicated, block: B:85:0x01c0  */
    /* JADX WARN: Code duplicated, block: B:86:0x01c3  */
    /* JADX WARN: Code duplicated, block: B:88:0x01e2  */
    /* JADX WARN: Code duplicated, block: B:90:0x01e5  */
    /* JADX WARN: Code duplicated, block: B:92:0x01e9  */
    /* JADX WARN: Type inference failed for: r0v19, types: [java.lang.Iterable, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r0v24, types: [java.lang.Object, java.util.Collection] */
    /* JADX WARN: Type inference failed for: r0v27, types: [java.lang.Object, java.util.List] */
    /* JADX WARN: Type inference failed for: r0v41, types: [java.lang.Object, java.util.Collection, java.util.List] */
    /* JADX WARN: Type inference failed for: r2v16, types: [java.lang.Iterable, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r5v15, types: [java.lang.Iterable, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r9v13, types: [java.lang.Object, java.util.Collection, java.util.List] */
    public final void h(com.heytap.log.strategy.f fVar) {
        h hVar;
        com.oplus.systemui.plugins.common.util.d dVar;
        int i;
        boolean zK;
        Object next;
        String str;
        Object next2;
        String str2;
        boolean z;
        com.oplus.systemui.plugins.seedling.card.window.d dVar2;
        d iSettingMenuClickListener;
        com.oplus.systemui.plugins.seedling.notification.m mVar;
        CustomRowEntry customRowEntry;
        SeedlingPlugin.IStub iStub;
        ArrayList arrayList;
        int i2;
        String str3;
        String str4;
        String str5;
        boolean z2;
        boolean zD;
        String str6;
        boolean z3;
        String str7;
        ?? r0;
        boolean z4;
        String str8;
        CardContainer cardContainer;
        boolean z5;
        com.oplus.systemui.plugins.common.util.o.d("CapsuleCard", "CardContainerViewModel", "dispatch: " + fVar, null, 8);
        l lVar = this.m;
        if (lVar != null) {
            lVar.b();
        }
        if (fVar instanceof com.oplus.systemui.plugins.seedling.card.ui.model.e) {
            com.oplus.systemui.plugins.seedling.card.ui.model.o oVar = ((com.oplus.systemui.plugins.seedling.card.ui.model.e) fVar).g;
            com.oplus.systemui.plugins.common.util.o.d("CapsuleCard", "CardContainerViewModel", "handleLongClick: pop menu window", null, 8);
            CallHandler.Companion.getInstance().schedForEventTriggered("CardLongClick", true);
            ViewParent parent = oVar.c.getParent();
            CardView view = parent instanceof CardView ? (CardView) parent : null;
            Iterator it = this.e.iterator();
            do {
                boolean zHasNext = it.hasNext();
                str = oVar.a;
                if (!zHasNext) {
                    next2 = null;
                    break;
                }
                next2 = it.next();
            } while (!Intrinsics.areEqual(((com.oplus.systemui.plugins.seedling.card.data.model.a) next2).a, str));
            com.oplus.systemui.plugins.seedling.card.data.model.a model = (com.oplus.systemui.plugins.seedling.card.data.model.a) next2;
            if (view != null && model != null) {
                e eVar = com.oplus.systemui.plugins.seedling.notification.j.w;
                Context context = this.a;
                com.oplus.systemui.plugins.seedling.notification.j jVarY = eVar.y(context);
                Intrinsics.checkNotNullParameter(model, "model");
                String str9 = model.z;
                int i3 = model.y;
                SourceType sourceType = model.E;
                com.oplus.systemui.plugins.seedling.data.config.e eVar2 = model.s;
                boolean z6 = model.F;
                if (z6) {
                    str2 = "";
                } else {
                    if (jVarY.i != null) {
                        if (eVar2 != null) {
                            ?? r9 = eVar2.u;
                            if ((r9.isEmpty() || r9.contains("2")) ? false : true) {
                                z5 = true;
                            } else {
                                z5 = false;
                            }
                        } else {
                            z5 = false;
                        }
                        str2 = "";
                        if (com.oplus.systemui.plugins.seedling.notification.m.d(sourceType, i3, str9, !z5)) {
                        }
                        com.oplus.systemui.plugins.common.util.o.d("CapsuleCard", "CardContainerViewModel", "startPopupMenu: serviceKey = " + str + " canShowPopupMenu = " + z, null, 8);
                        if (z) {
                            view.i();
                            dVar2 = com.oplus.systemui.plugins.seedling.card.window.i.o.s(context, null).l;
                            if (dVar2 != null && (cardContainer = dVar2.s) != null) {
                                cardContainer.setInterceptTouchEventEnable(true);
                            }
                            iSettingMenuClickListener = new d(this);
                            Intrinsics.checkNotNullParameter(model, "cardinfo");
                            Intrinsics.checkNotNullParameter(view, "view");
                            Intrinsics.checkNotNullParameter(iSettingMenuClickListener, "iSettingMenuClickListener");
                            mVar = jVarY.i;
                            if (mVar != null) {
                                Intrinsics.checkNotNullParameter(model, "model");
                                Intrinsics.checkNotNullParameter(view, "view");
                                arrayList = new ArrayList();
                                i2 = model.w;
                                str3 = model.a;
                                CardView cardView = view;
                                str4 = model.v;
                                if (z6) {
                                    if (str4 == null) {
                                        str5 = str4;
                                        str8 = str2;
                                    } else {
                                        str8 = str4;
                                        str5 = str8;
                                    }
                                    arrayList.add(mVar.a(i2, 1, str8, str3));
                                } else {
                                    str5 = str4;
                                }
                                if (eVar2 != null) {
                                    r0 = eVar2.u;
                                    if (!r0.isEmpty() || r0.contains("2")) {
                                        z4 = false;
                                    } else {
                                        z4 = true;
                                    }
                                    if (z4) {
                                        z2 = true;
                                    } else {
                                        z2 = false;
                                    }
                                } else {
                                    z2 = false;
                                }
                                zD = com.oplus.systemui.plugins.seedling.notification.m.d(sourceType, i3, str9, !z2);
                                if (zD) {
                                    Intent intent = new Intent("oppo.intent.action.NOTIFICATION_CUSTOM_ACTION_SETTING_CLICK");
                                    intent.putExtra("service_key", str3);
                                    intent.putExtra("service_id", model.x);
                                    intent.putExtra("user_id", i2);
                                    intent.putExtra("sourceType", sourceType.a());
                                    intent.putExtra("entrance_type", 1);
                                    if (i3 != 1 || i3 == 2) {
                                        z3 = true;
                                    } else {
                                        z3 = false;
                                    }
                                    intent.putExtra("isSystemService", z3);
                                    intent.putExtra("brandCode", str9);
                                    PendingIntent broadcast = PendingIntent.getBroadcast(mVar.b, mVar.c.getAndIncrement(), intent, 201326592);
                                    Intrinsics.checkNotNullExpressionValue(broadcast, "getBroadcast(...)");
                                    if (str5 == null) {
                                        str7 = str2;
                                    } else {
                                        str7 = str5;
                                    }
                                    arrayList.add(mVar.b(str7, broadcast));
                                }
                                if (str5 == null) {
                                    str6 = str2;
                                } else {
                                    str6 = str5;
                                }
                                customRowEntry = new CustomRowEntry(model.a, cardView, arrayList, model.w, str6, model.x, zD, model.F, model.D, false);
                            } else {
                                customRowEntry = null;
                            }
                            if (customRowEntry != null) {
                                iStub = jVarY.c;
                                if (iStub != null) {
                                    iStub.startPopupMenu(customRowEntry);
                                }
                                com.oplus.systemui.plugins.seedling.notification.d dVarX = com.oplus.systemui.plugins.seedling.notification.d.e.x(jVarY.a);
                                Intrinsics.checkNotNullParameter(iSettingMenuClickListener, "iSettingMenuClickListener");
                                dVarX.b = iSettingMenuClickListener;
                            }
                        }
                    } else {
                        str2 = "";
                    }
                    z = false;
                    com.oplus.systemui.plugins.common.util.o.d("CapsuleCard", "CardContainerViewModel", "startPopupMenu: serviceKey = " + str + " canShowPopupMenu = " + z, null, 8);
                    if (z) {
                        view.i();
                        dVar2 = com.oplus.systemui.plugins.seedling.card.window.i.o.s(context, null).l;
                        if (dVar2 != null) {
                            cardContainer.setInterceptTouchEventEnable(true);
                        }
                        iSettingMenuClickListener = new d(this);
                        Intrinsics.checkNotNullParameter(model, "cardinfo");
                        Intrinsics.checkNotNullParameter(view, "view");
                        Intrinsics.checkNotNullParameter(iSettingMenuClickListener, "iSettingMenuClickListener");
                        mVar = jVarY.i;
                        if (mVar != null) {
                            Intrinsics.checkNotNullParameter(model, "model");
                            Intrinsics.checkNotNullParameter(view, "view");
                            arrayList = new ArrayList();
                            i2 = model.w;
                            str3 = model.a;
                            CardView cardView2 = view;
                            str4 = model.v;
                            if (z6) {
                                if (str4 == null) {
                                    str5 = str4;
                                    str8 = str2;
                                } else {
                                    str8 = str4;
                                    str5 = str8;
                                }
                                arrayList.add(mVar.a(i2, 1, str8, str3));
                            } else {
                                str5 = str4;
                            }
                            if (eVar2 != null) {
                                r0 = eVar2.u;
                                if (r0.isEmpty()) {
                                    z4 = false;
                                } else {
                                    z4 = false;
                                }
                                if (z4) {
                                    z2 = true;
                                } else {
                                    z2 = false;
                                }
                            } else {
                                z2 = false;
                            }
                            zD = com.oplus.systemui.plugins.seedling.notification.m.d(sourceType, i3, str9, !z2);
                            if (zD) {
                                Intent intent2 = new Intent("oppo.intent.action.NOTIFICATION_CUSTOM_ACTION_SETTING_CLICK");
                                intent2.putExtra("service_key", str3);
                                intent2.putExtra("service_id", model.x);
                                intent2.putExtra("user_id", i2);
                                intent2.putExtra("sourceType", sourceType.a());
                                intent2.putExtra("entrance_type", 1);
                                if (i3 != 1) {
                                    z3 = true;
                                } else {
                                    z3 = true;
                                }
                                intent2.putExtra("isSystemService", z3);
                                intent2.putExtra("brandCode", str9);
                                PendingIntent broadcast2 = PendingIntent.getBroadcast(mVar.b, mVar.c.getAndIncrement(), intent2, 201326592);
                                Intrinsics.checkNotNullExpressionValue(broadcast2, "getBroadcast(...)");
                                if (str5 == null) {
                                    str7 = str2;
                                } else {
                                    str7 = str5;
                                }
                                arrayList.add(mVar.b(str7, broadcast2));
                            }
                            if (str5 == null) {
                                str6 = str2;
                            } else {
                                str6 = str5;
                            }
                            customRowEntry = new CustomRowEntry(model.a, cardView2, arrayList, model.w, str6, model.x, zD, model.F, model.D, false);
                        } else {
                            customRowEntry = null;
                        }
                        if (customRowEntry != null) {
                            iStub = jVarY.c;
                            if (iStub != null) {
                                iStub.startPopupMenu(customRowEntry);
                            }
                            com.oplus.systemui.plugins.seedling.notification.d dVarX2 = com.oplus.systemui.plugins.seedling.notification.d.e.x(jVarY.a);
                            Intrinsics.checkNotNullParameter(iSettingMenuClickListener, "iSettingMenuClickListener");
                            dVarX2.b = iSettingMenuClickListener;
                        }
                    }
                }
                z = true;
                com.oplus.systemui.plugins.common.util.o.d("CapsuleCard", "CardContainerViewModel", "startPopupMenu: serviceKey = " + str + " canShowPopupMenu = " + z, null, 8);
                if (z) {
                    view.i();
                    dVar2 = com.oplus.systemui.plugins.seedling.card.window.i.o.s(context, null).l;
                    if (dVar2 != null) {
                        cardContainer.setInterceptTouchEventEnable(true);
                    }
                    iSettingMenuClickListener = new d(this);
                    Intrinsics.checkNotNullParameter(model, "cardinfo");
                    Intrinsics.checkNotNullParameter(view, "view");
                    Intrinsics.checkNotNullParameter(iSettingMenuClickListener, "iSettingMenuClickListener");
                    mVar = jVarY.i;
                    if (mVar != null) {
                        Intrinsics.checkNotNullParameter(model, "model");
                        Intrinsics.checkNotNullParameter(view, "view");
                        arrayList = new ArrayList();
                        i2 = model.w;
                        str3 = model.a;
                        CardView cardView3 = view;
                        str4 = model.v;
                        if (z6) {
                            if (str4 == null) {
                                str5 = str4;
                                str8 = str2;
                            } else {
                                str8 = str4;
                                str5 = str8;
                            }
                            arrayList.add(mVar.a(i2, 1, str8, str3));
                        } else {
                            str5 = str4;
                        }
                        if (eVar2 != null) {
                            r0 = eVar2.u;
                            if (r0.isEmpty()) {
                                z4 = false;
                            } else {
                                z4 = false;
                            }
                            if (z4) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                        } else {
                            z2 = false;
                        }
                        zD = com.oplus.systemui.plugins.seedling.notification.m.d(sourceType, i3, str9, !z2);
                        if (zD) {
                            Intent intent3 = new Intent("oppo.intent.action.NOTIFICATION_CUSTOM_ACTION_SETTING_CLICK");
                            intent3.putExtra("service_key", str3);
                            intent3.putExtra("service_id", model.x);
                            intent3.putExtra("user_id", i2);
                            intent3.putExtra("sourceType", sourceType.a());
                            intent3.putExtra("entrance_type", 1);
                            if (i3 != 1) {
                                z3 = true;
                            } else {
                                z3 = true;
                            }
                            intent3.putExtra("isSystemService", z3);
                            intent3.putExtra("brandCode", str9);
                            PendingIntent broadcast3 = PendingIntent.getBroadcast(mVar.b, mVar.c.getAndIncrement(), intent3, 201326592);
                            Intrinsics.checkNotNullExpressionValue(broadcast3, "getBroadcast(...)");
                            if (str5 == null) {
                                str7 = str2;
                            } else {
                                str7 = str5;
                            }
                            arrayList.add(mVar.b(str7, broadcast3));
                        }
                        if (str5 == null) {
                            str6 = str2;
                        } else {
                            str6 = str5;
                        }
                        customRowEntry = new CustomRowEntry(model.a, cardView3, arrayList, model.w, str6, model.x, zD, model.F, model.D, false);
                    } else {
                        customRowEntry = null;
                    }
                    if (customRowEntry != null) {
                        iStub = jVarY.c;
                        if (iStub != null) {
                            iStub.startPopupMenu(customRowEntry);
                        }
                        com.oplus.systemui.plugins.seedling.notification.d dVarX3 = com.oplus.systemui.plugins.seedling.notification.d.e.x(jVarY.a);
                        Intrinsics.checkNotNullParameter(iSettingMenuClickListener, "iSettingMenuClickListener");
                        dVarX3.b = iSettingMenuClickListener;
                    }
                }
            }
            zK = false;
            dVar = null;
            i = 8;
            hVar = this;
        } else {
            if (fVar instanceof com.oplus.systemui.plugins.seedling.card.ui.model.c) {
                com.oplus.systemui.plugins.seedling.card.ui.model.o oVar2 = ((com.oplus.systemui.plugins.seedling.card.ui.model.c) fVar).g;
                com.oplus.systemui.plugins.common.util.o.d("CapsuleCard", "CardContainerViewModel", "handleClick: item " + oVar2, null, 8);
                CallHandler.Companion.getInstance().schedForEventTriggered("CardClick", true);
                String str10 = oVar2.a;
                hVar = this;
                hVar.q(3, str10, null);
                Iterator it2 = hVar.e.iterator();
                do {
                    if (!it2.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it2.next();
                } while (!Intrinsics.areEqual(str10, ((com.oplus.systemui.plugins.seedling.card.data.model.a) next).a));
                com.oplus.systemui.plugins.seedling.card.data.model.a aVar = (com.oplus.systemui.plugins.seedling.card.data.model.a) next;
                if (!(aVar != null ? aVar.k.b(kotlin.collections.a.E()) : false)) {
                    hVar.q(3, str10, null);
                }
                zK = false;
            } else {
                hVar = this;
                if (fVar instanceof com.oplus.systemui.plugins.seedling.card.ui.model.g) {
                    CallHandler.Companion.getInstance().schedForEventTriggered("CardSlideUp", true);
                    ?? r1 = hVar.e;
                    ArrayList arrayList2 = new ArrayList();
                    for (Object obj : r1) {
                        if (((com.oplus.systemui.plugins.seedling.card.data.model.a) obj).k.h() == 2) {
                            arrayList2.add(obj);
                        }
                    }
                    int size = arrayList2.size();
                    int i4 = 0;
                    int i5 = 0;
                    while (i5 < size) {
                        Object obj2 = arrayList2.get(i5);
                        i5++;
                        int i6 = i4 + 1;
                        if (i4 < 0) {
                            H6.V();
                            throw null;
                        }
                        ((com.oplus.systemui.plugins.seedling.card.data.model.a) obj2).k.g(i4 == arrayList2.size() + (-1));
                        i4 = i6;
                    }
                    com.heytap.log.strategy.f.P(new com.oplus.systemui.plugins.seedling.statemachine.event.c("EVENT_CARD_TOP_SWIPE", j(hVar, false, null, 15), hVar.n));
                    int size2 = arrayList2.size();
                    int i7 = 0;
                    while (i7 < size2) {
                        Object obj3 = arrayList2.get(i7);
                        i7++;
                        ((com.oplus.systemui.plugins.seedling.card.data.model.a) obj3).k.c();
                    }
                    hVar.q(7, !hVar.e.isEmpty() ? ((com.oplus.systemui.plugins.seedling.card.data.model.a) hVar.e.get(0)).a : "", null);
                    zK = true;
                } else if (fVar instanceof com.oplus.systemui.plugins.seedling.card.ui.model.d) {
                    zK = hVar.k("EVENT_CARD_TOUCH_OUT");
                } else if (fVar instanceof com.oplus.systemui.plugins.seedling.card.ui.model.f) {
                    zK = hVar.k("EVENT_CARD_NAVIGATION_BAR");
                } else if (fVar instanceof com.oplus.systemui.plugins.seedling.card.ui.model.h) {
                    com.oplus.systemui.plugins.seedling.card.ui.model.o oVar3 = ((com.oplus.systemui.plugins.seedling.card.ui.model.h) fVar).g;
                    dVar = null;
                    com.oplus.systemui.plugins.common.util.o.d("CapsuleCard", "CardContainerViewModel", "swipeLeftOrRightResponse", null, 8);
                    hVar.q(11, oVar3.a, null);
                    zK = false;
                    i = 8;
                } else {
                    dVar = null;
                    if (fVar instanceof com.oplus.systemui.plugins.seedling.card.ui.model.i) {
                        com.oplus.systemui.plugins.seedling.card.ui.model.o oVar4 = ((com.oplus.systemui.plugins.seedling.card.ui.model.i) fVar).g;
                        i = 8;
                        com.oplus.systemui.plugins.common.util.o.d("CapsuleCard", "CardContainerViewModel", "swipeLeftOrRightResponse", null, 8);
                        hVar.q(11, oVar4.a, null);
                    } else {
                        i = 8;
                    }
                    zK = false;
                }
            }
            dVar = null;
            i = 8;
        }
        if (zK) {
            return;
        }
        com.oplus.systemui.plugins.common.util.o.d("CapsuleCard", "CardContainerViewModel", "no event dispatch, continue list apply", dVar, i);
        l lVar2 = hVar.m;
        if (lVar2 != null) {
            lVar2.a(true);
        }
    }

    /* JADX WARN: Type inference failed for: r1v13, types: [java.lang.Iterable, java.lang.Object, java.util.Collection] */
    public final ArrayList i(List list) {
        boolean z;
        Object obj;
        ?? r1;
        ArrayList arrayList = new ArrayList();
        boolean zN = n();
        com.oplus.systemui.plugins.seedling.data.interactor.r rVar = com.oplus.systemui.plugins.seedling.data.interactor.r.e;
        int i = 0;
        if (zN) {
            int i2 = 0;
            for (Object obj2 : list) {
                int i3 = i + 1;
                if (i < 0) {
                    H6.V();
                    throw null;
                }
                com.oplus.systemui.plugins.seedling.card.data.model.a aVar = (com.oplus.systemui.plugins.seedling.card.data.model.a) obj2;
                if (i2 < 4 && !Intrinsics.areEqual(aVar.u.a(rVar), rVar)) {
                    arrayList.add(aVar);
                    i2++;
                }
                i = i3;
            }
        } else {
            int i4 = 0;
            int i5 = 0;
            for (Object obj3 : list) {
                int i6 = i4 + 1;
                if (i4 < 0) {
                    H6.V();
                    throw null;
                }
                com.oplus.systemui.plugins.seedling.card.data.model.a aVar2 = (com.oplus.systemui.plugins.seedling.card.data.model.a) obj3;
                if (!Intrinsics.areEqual(this.g, "CARD_STATE_AUTO") || ((r1 = this.e) != 0 && r1.isEmpty())) {
                    z = false;
                    break;
                }
                Iterator it = r1.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        z = false;
                        break;
                    }
                    com.oplus.systemui.plugins.seedling.card.data.model.a aVar3 = (com.oplus.systemui.plugins.seedling.card.data.model.a) it.next();
                    if (Intrinsics.areEqual(aVar3.a, aVar2.a) && !aVar3.c) {
                        z = true;
                        break;
                    }
                }
                if (i5 < 4 && ((aVar2.c || z) && !Intrinsics.areEqual(aVar2.u.a(rVar), rVar))) {
                    arrayList.add(aVar2);
                    i5++;
                }
                if (arrayList.isEmpty()) {
                    arrayList.clear();
                    break;
                }
                int size = arrayList.size();
                int i7 = 0;
                do {
                    if (i7 >= size) {
                        arrayList.clear();
                        break;
                        break;
                    }
                    obj = arrayList.get(i7);
                    i7++;
                } while (!((com.oplus.systemui.plugins.seedling.card.data.model.a) obj).c);
                i4 = i6;
            }
        }
        return arrayList;
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0031  */
    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Iterable, java.lang.Object, java.util.Collection] */
    public final boolean k(String str) {
        ?? r0 = this.e;
        if (r0 == 0 || !r0.isEmpty()) {
            Iterator it = r0.iterator();
            while (it.hasNext()) {
                if (((com.oplus.systemui.plugins.seedling.card.data.model.a) it.next()).d) {
                }
            }
            if (n()) {
                CallHandler.Companion.getInstance().schedForEventTriggered("CardClickBlankAndNavigationKey", true);
                return e(str, j(this, false, null, 15));
            }
        } else if (n()) {
            CallHandler.Companion.getInstance().schedForEventTriggered("CardClickBlankAndNavigationKey", true);
            return e(str, j(this, false, null, 15));
        }
        com.oplus.systemui.plugins.common.util.o.t("CapsuleCard", "CardContainerViewModel", "has alwaysReminder or autoCardState, no event post");
        return false;
    }

    public final void l(String str) {
        Object next;
        com.oplus.systemui.plugins.common.util.o.d("CapsuleCard", "CardContainerViewModel", "handleDataTimeout", null, 8);
        Iterator it = this.d.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!Intrinsics.areEqual(((com.oplus.systemui.plugins.seedling.card.data.model.a) next).a, str));
        com.oplus.systemui.plugins.seedling.card.data.model.a aVar = (com.oplus.systemui.plugins.seedling.card.data.model.a) next;
        if (aVar == null) {
            return;
        }
        if (this.d.size() == 1) {
            com.heytap.log.strategy.f.P(new com.oplus.systemui.plugins.seedling.statemachine.event.c("EVENT_CARD_TIME_OUT", j(this, false, null, 15), null));
        } else {
            aVar.b();
        }
    }

    public final boolean m() {
        return Intrinsics.areEqual(this.g, "CARD_STATE_MANUAL") || Intrinsics.areEqual(this.g, "CARD_STATE") || Intrinsics.areEqual(this.g, "CARD_STATE_AUTO");
    }

    public final boolean n() {
        return Intrinsics.areEqual(this.g, "CARD_STATE_MANUAL");
    }

    /* JADX WARN: Type inference failed for: r4v2, types: [java.lang.Iterable, java.lang.Object] */
    public final void o(boolean z) {
        this.h = z;
        for (com.oplus.systemui.plugins.seedling.card.ui.model.o oVar : this.f.a) {
            oVar.d.d(oVar.c, this.h);
        }
    }

    /* JADX WARN: Type inference failed for: r10v1, types: [java.lang.Iterable, java.lang.Object, java.util.Collection] */
    /* JADX WARN: Type inference failed for: r5v5, types: [java.lang.Iterable, java.lang.Object, java.util.Collection] */
    public final void p(int i, boolean z) {
        ArrayList arrayListI;
        ?? r10;
        boolean z2;
        if (i == 0) {
            arrayListI = i(this.d);
        } else if (i != 1) {
            arrayListI = i != 2 ? i(this.d) : i(this.d);
        } else {
            ArrayList arrayList = new ArrayList();
            int i2 = 0;
            for (Object obj : this.d) {
                int i3 = i2 + 1;
                if (i2 < 0) {
                    H6.V();
                    throw null;
                }
                com.oplus.systemui.plugins.seedling.card.data.model.a aVar = (com.oplus.systemui.plugins.seedling.card.data.model.a) obj;
                ?? r5 = this.e;
                if (r5 != 0 && r5.isEmpty()) {
                    z2 = false;
                    break;
                }
                Iterator it = r5.iterator();
                while (true) {
                    if (it.hasNext()) {
                        if (Intrinsics.areEqual(((com.oplus.systemui.plugins.seedling.card.data.model.a) it.next()).a, aVar.a)) {
                            z2 = true;
                            break;
                        }
                    } else {
                        z2 = false;
                        break;
                    }
                }
                if (aVar.c() || z2) {
                    arrayList.add(aVar);
                }
                i2 = i3;
            }
            arrayListI = i(arrayList);
        }
        int size = arrayListI.size();
        List list = this.d;
        StringBuilder sbN = com.heytap.log.a.n("onHandleSpecialScene: handle scene ", i, size, "：tmpList size ", "+cacheList:");
        sbN.append(list);
        com.oplus.systemui.plugins.common.util.o.d("CapsuleCard", "CardContainerViewModel", sbN.toString(), null, 8);
        if (r(arrayListI) == 4 && z) {
            com.heytap.log.strategy.f.P(new com.oplus.systemui.plugins.seedling.statemachine.event.c("EVENT_DATA_CARDS", j(this, false, null, 15), null));
        }
        if (Intrinsics.areEqual(this.g, "CARD_STATE_AUTO")) {
            com.oplus.systemui.plugins.common.util.o.d("CapsuleCard", "CardContainerViewModel", "startAllTimer", null, 8);
            this.i.u();
        }
        boolean z3 = com.oplus.systemui.plugins.seedling.state.q.i.D().c.c;
        ArrayList arrayList2 = this.j;
        if (z3 && ((r10 = this.e) == 0 || !r10.isEmpty())) {
            for (com.oplus.systemui.plugins.seedling.card.data.model.a cardModel : r10) {
                if (arrayList2 == null || !arrayList2.isEmpty()) {
                    int size2 = arrayList2.size();
                    int i4 = 0;
                    while (i4 < size2) {
                        Object obj2 = arrayList2.get(i4);
                        i4++;
                        if (Intrinsics.areEqual(((com.oplus.systemui.plugins.seedling.card.data.model.a) obj2).a, cardModel.a)) {
                            Intrinsics.checkNotNullParameter(cardModel, "cardModel");
                            if (cardModel.m != 0) {
                                break;
                            }
                            Object obj3 = com.oplus.systemui.plugins.seedling.state.h.j;
                            if (!com.heytap.log.core.bean.b.p().b(cardModel.x)) {
                                break;
                            }
                            CallHandler.Companion.getInstance().hideNotificationCenter();
                            break;
                        }
                    }
                }
            }
        }
        arrayList2.clear();
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Iterable, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r0v3, types: [java.lang.Iterable, java.lang.Object] */
    public final void q(int i, String str, String str2) {
        Object next;
        Iterator it = this.e.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!Intrinsics.areEqual(((com.oplus.systemui.plugins.seedling.card.data.model.a) next).a, str));
        com.oplus.systemui.plugins.seedling.card.data.model.a aVar = (com.oplus.systemui.plugins.seedling.card.data.model.a) next;
        com.oplus.systemui.plugins.common.track.k kVarR = com.oplus.systemui.plugins.common.track.k.g.r();
        ?? r0 = this.e;
        ArrayList arrayList = new ArrayList(I6.W(r0));
        Iterator it2 = r0.iterator();
        while (it2.hasNext()) {
            arrayList.add(((com.oplus.systemui.plugins.seedling.card.data.model.a) it2.next()).x);
        }
        boolean z = com.oplus.systemui.plugins.seedling.state.q.i.D().c.b;
        if (str2 == null) {
            str2 = com.heytap.log.core.bean.b.c(str, aVar != null ? aVar.G : null, aVar != null ? Integer.valueOf(aVar.C) : null);
        }
        kVarR.g(this.a, str, arrayList, z, i, str2, com.oplus.systemui.plugins.seedling.notification.c.g.w(this.a).b());
    }

    /* JADX WARN: Code duplicated, block: B:41:0x00b1 A[EDGE_INSN: B:41:0x00b1->B:42:0x00b2 BREAK  A[LOOP:1: B:31:0x008a->B:37:0x00a9]] */
    /* JADX WARN: Type inference failed for: r2v3, types: [java.lang.Iterable, java.lang.Object, java.util.Collection] */
    /* JADX WARN: Type inference failed for: r3v16, types: [java.lang.Object, java.util.List] */
    /* JADX WARN: Type inference failed for: r6v5, types: [java.lang.Iterable, java.lang.Object, java.util.Collection] */
    public final int r(List list) {
        boolean z;
        boolean z2;
        boolean z3;
        View viewE;
        com.oplus.systemui.plugins.seedling.data.config.e eVar;
        ArrayList arrayList = new ArrayList();
        ArrayList newCardList = new ArrayList();
        boolean z4 = false;
        int i = 0;
        int i2 = 0;
        for (Object obj : list) {
            int i3 = i + 1;
            if (i < 0) {
                H6.V();
                throw null;
            }
            com.oplus.systemui.plugins.seedling.card.data.model.a aVar = (com.oplus.systemui.plugins.seedling.card.data.model.a) obj;
            if (i2 < 4 && (viewE = aVar.i.e()) != null) {
                arrayList.add(new com.oplus.systemui.plugins.seedling.card.ui.model.o(aVar.a, aVar.x, viewE, aVar.j, aVar.l, aVar.C == 3 || !((eVar = aVar.s) == null || eVar.n == 0)));
                i2++;
                newCardList.add(aVar);
            }
            i = i3;
        }
        if (!m()) {
            z = true;
            break;
        }
        ?? oldCardList = this.e;
        Intrinsics.checkNotNullParameter(oldCardList, "oldCardList");
        Intrinsics.checkNotNullParameter(newCardList, "newCardList");
        if (oldCardList.size() != newCardList.size()) {
            z = true;
            break;
        }
        Iterator it = oldCardList.iterator();
        int size = newCardList.size();
        int i4 = 0;
        int i5 = 0;
        while (true) {
            if (i5 >= size) {
                z = false;
                break;
            }
            Object obj2 = newCardList.get(i5);
            i5++;
            int i6 = i4 + 1;
            if (i4 < 0) {
                H6.V();
                throw null;
            }
            if (!Intrinsics.areEqual(((com.oplus.systemui.plugins.seedling.card.data.model.a) it.next()).a, ((com.oplus.systemui.plugins.seedling.card.data.model.a) obj2).a)) {
                z = true;
                break;
            }
            i4 = i6;
        }
        if (newCardList.isEmpty()) {
            z2 = false;
            break;
        }
        int size2 = newCardList.size();
        int i7 = 0;
        while (true) {
            if (i7 >= size2) {
                z2 = false;
                break;
            }
            Object obj3 = newCardList.get(i7);
            i7++;
            if (((com.oplus.systemui.plugins.seedling.card.data.model.a) obj3).d) {
                z2 = true;
                break;
            }
        }
        ?? r6 = this.e;
        if (r6 != 0 && r6.isEmpty()) {
            z3 = false;
            break;
        }
        Iterator it2 = r6.iterator();
        while (true) {
            if (!it2.hasNext()) {
                z3 = false;
                break;
            }
            if (((com.oplus.systemui.plugins.seedling.card.data.model.a) it2.next()).d) {
                z3 = true;
                break;
            }
        }
        boolean z5 = z3 != z2;
        this.e = newCardList;
        if (z) {
            if (!newCardList.isEmpty()) {
                int size3 = newCardList.size();
                int i8 = 0;
                while (i8 < size3) {
                    Object obj4 = newCardList.get(i8);
                    i8++;
                    if (((com.oplus.systemui.plugins.seedling.card.data.model.a) obj4).d) {
                        z4 = true;
                        break;
                    }
                }
            }
            this.f = new com.oplus.systemui.plugins.seedling.card.ui.model.k(arrayList, z4);
            com.oplus.systemui.plugins.common.util.o.d("CapsuleCard", "CardContainerViewModel", "card list changed, updateUiState:" + newCardList + ", " + this.h, null, 8);
            o(this.h);
            com.oplus.systemui.plugins.seedling.card.ui.view.c cVar = this.l;
            if (cVar != null) {
                cVar.a(this.f);
            }
            return 4;
        }
        if (!z5) {
            return 3;
        }
        com.oplus.systemui.plugins.common.util.o.d("CapsuleCard", "CardContainerViewModel", "card state changed, updateUiState:" + newCardList + ",alwaysReminder:" + z2, null, 8);
        ?? r2 = this.e;
        if (r2 == 0 || !r2.isEmpty()) {
            Iterator it3 = r2.iterator();
            while (it3.hasNext()) {
                if (((com.oplus.systemui.plugins.seedling.card.data.model.a) it3.next()).d) {
                    z4 = true;
                    break;
                }
            }
        }
        com.oplus.systemui.plugins.seedling.card.ui.model.k kVar = new com.oplus.systemui.plugins.seedling.card.ui.model.k(arrayList, z4);
        this.f = kVar;
        com.oplus.systemui.plugins.seedling.card.ui.view.c cVar2 = this.l;
        if (cVar2 != null) {
            cVar2.a(kVar);
        }
        if (!m()) {
            return 5;
        }
        Handler handler = new Handler(Looper.getMainLooper());
        com.oplus.systemui.livealert.classic.origin.a aVar2 = new com.oplus.systemui.livealert.classic.origin.a(7, this);
        if (Intrinsics.areEqual(handler.getLooper(), Looper.myLooper())) {
            aVar2.invoke();
            return 5;
        }
        handler.post(new x(24, aVar2));
        return 5;
    }
}
