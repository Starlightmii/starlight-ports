package com.oplus.systemui.plugins.shared.template.component.module;

import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.graphics.Color;
import android.os.Handler;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CompoundButton;
import com.oplus.channel.server.factory.AlwaysPuller;
import com.oplus.systemui.plugins.R;
import com.oplus.systemui.plugins.r8.C0057b4;
import com.oplus.systemui.plugins.r8.C0448p5;
import com.oplus.systemui.plugins.r8.InterfaceC0206ge;
import com.oplus.systemui.plugins.r8.RunnableC0337l6;
import com.oplus.systemui.plugins.r8.T7;
import com.oplus.systemui.plugins.shared.template.component.model.ButtonState;
import com.oplus.systemui.plugins.shared.template.component.model.C0853i;
import com.oplus.systemui.plugins.shared.template.component.model.C0854j;
import com.oplus.systemui.plugins.shared.template.component.model.C0855k;
import com.oplus.systemui.plugins.shared.template.component.model.C0858n;
import com.oplus.systemui.plugins.shared.template.component.model.InterfaceC0856l;
import com.oplus.systemui.plugins.shared.template.component.model.S;
import com.oplus.systemui.plugins.shared.template.component.view.IconLabelView;
import com.oplus.wrapper.os.SystemProperties;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.Result;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes.dex */
public final class g extends AbstractC0863a {
    public static final C0057b4 o = new C0057b4(2);
    public static final boolean p = SystemProperties.getBoolean("debug.systemui.live_alert_switch_thumb_tint.enable", false);
    public static final boolean q = SystemProperties.getBoolean("debug.systemui.live_alert_switch_track_off_tint.enable", false);
    public final Context c;
    public final com.oplus.systemui.plugins.shared.template.action.a d;
    public final IconLabelView e;
    public final String f;
    public final com.oplus.systemui.plugins.shared.template.page.entity.t g;
    public final n h;
    public com.oplus.systemui.plugins.shared.template.common.c i;
    public com.oplus.systemui.plugins.shared.template.common.c j;
    public String k;
    public C0858n l;
    public com.oplus.systemui.livealert.classic.source.d m;
    public final Class n;

    public g(Context context, com.oplus.systemui.plugins.shared.template.action.a aVar, ViewGroup root, IconLabelView iconLabelView, String name, com.oplus.systemui.plugins.shared.template.page.entity.t tVar) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(root, "root");
        Intrinsics.checkNotNullParameter(iconLabelView, "iconLabelView");
        Intrinsics.checkNotNullParameter(name, "name");
        this.c = context;
        this.d = aVar;
        this.e = iconLabelView;
        this.f = name;
        this.g = tVar;
        InterfaceC0206ge interfaceC0206geB = kotlin.a.b(new e(this, 0));
        this.h = new n(context, root, iconLabelView, aVar, com.heytap.log.a.B("label_", name));
        ((com.oplus.systemui.plugins.shared.template.animator.transition.c) interfaceC0206geB.getValue()).a();
        this.n = C0858n.class;
    }

    @Override // com.oplus.systemui.plugins.shared.template.component.module.AbstractC0863a
    public final void f(boolean z) {
        this.a = z;
        this.h.f(z);
    }

    @Override // com.oplus.systemui.plugins.shared.template.component.module.AbstractC0863a
    public final void h(boolean z) {
        this.h.h(z);
    }

    @Override // com.oplus.systemui.plugins.shared.template.component.module.AbstractC0863a
    public final Class j() {
        return this.n;
    }

    @Override // com.oplus.systemui.plugins.shared.template.component.module.AbstractC0863a
    public final String k() {
        return this.f;
    }

    @Override // com.oplus.systemui.plugins.shared.template.component.module.AbstractC0863a
    public final void l() {
        this.h.l();
        com.oplus.systemui.plugins.shared.template.common.c cVar = this.i;
        if (cVar != null) {
            cVar.dispose();
        }
        this.i = null;
        com.oplus.systemui.plugins.shared.template.common.c cVar2 = this.j;
        if (cVar2 != null) {
            cVar2.dispose();
        }
        this.j = null;
        p(true);
        com.oplus.systemui.livealert.classic.source.d dVar = this.m;
        if (dVar != null) {
            this.e.removeCallbacks(dVar);
        }
        this.m = null;
    }

    @Override // com.oplus.systemui.plugins.shared.template.component.module.AbstractC0863a
    public final void m(boolean z) {
        this.e.setDimEnabled(z);
    }

    @Override // com.oplus.systemui.plugins.shared.template.component.module.AbstractC0863a
    public final void n() {
        this.h.n();
    }

    /* JADX WARN: Code duplicated, block: B:100:0x031a  */
    /* JADX WARN: Code duplicated, block: B:95:0x030b  */
    /* JADX WARN: Type inference failed for: r8v17, types: [com.oplus.systemui.plugins.shared.template.component.module.f, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r9v3, types: [com.oplus.systemui.plugins.shared.template.component.module.f, java.lang.Object] */
    @Override // com.oplus.systemui.plugins.shared.template.component.module.AbstractC0863a
    /* JADX INFO: renamed from: o, reason: merged with bridge method [inline-methods] */
    public final void b(final C0858n data) {
        boolean z;
        com.oplus.systemui.plugins.shared.template.component.model.w wVar;
        boolean z2;
        com.oplus.systemui.plugins.shared.template.common.c iVar;
        String str;
        com.oplus.systemui.plugins.shared.template.common.c gVar;
        String str2;
        String str3;
        Integer num;
        LinkedHashMap linkedHashMap;
        Intrinsics.checkNotNullParameter(data, "data");
        this.l = data;
        com.oplus.systemui.livealert.classic.source.d dVar = this.m;
        final IconLabelView iconLabelView = this.e;
        if (dVar != null) {
            iconLabelView.removeCallbacks(dVar);
        }
        this.m = null;
        boolean z3 = data.j != null;
        n nVar = this.h;
        if (z3) {
            nVar.D.l();
        }
        nVar.d.setViewMode(z3);
        iconLabelView.setIsButton(true);
        S s = data.j;
        ButtonState buttonState = data.a;
        if (s == null) {
            r(data);
            iconLabelView.setIconLabelViewClickable(true);
            s(data, buttonState, false);
            ButtonState buttonState2 = ButtonState.f;
            Map map = data.g;
            if (buttonState != buttonState2 && buttonState != ButtonState.d) {
                if (buttonState == ButtonState.e) {
                    z = false;
                } else {
                    nVar.F = true;
                    boolean z4 = map != null && (map.isEmpty() ^ true);
                    e playing = new e(this, 1);
                    final d playToPause = new d(this, data, z4, 1);
                    final d pauseToPlay = new d(this, data, z4, 2);
                    final d playToPauseUi = new d(this, data, z4, 3);
                    map = map;
                    final d pauseToPlayUi = new d(this, data, z4, 4);
                    d uiCheck = new d(this, data, z4, 0);
                    Intrinsics.checkNotNullParameter(iconLabelView, "<this>");
                    Intrinsics.checkNotNullParameter(playing, "playing");
                    Intrinsics.checkNotNullParameter(playToPause, "playToPause");
                    Intrinsics.checkNotNullParameter(pauseToPlay, "pauseToPlay");
                    Intrinsics.checkNotNullParameter(playToPauseUi, "playToPauseUi");
                    Intrinsics.checkNotNullParameter(pauseToPlayUi, "pauseToPlayUi");
                    Intrinsics.checkNotNullParameter(uiCheck, "uiCheck");
                    if (iconLabelView.isClickable()) {
                        final Ref.BooleanRef booleanRef = new Ref.BooleanRef();
                        booleanRef.element = true;
                        final Ref.BooleanRef booleanRef2 = new Ref.BooleanRef();
                        booleanRef2.element = ((Boolean) playing.invoke()).booleanValue();
                        final RunnableC0337l6 runnableC0337l6 = new RunnableC0337l6(booleanRef, uiCheck, booleanRef2, playing, 4);
                        final com.oplus.systemui.plugins.shared.template.common.j jVar = new com.oplus.systemui.plugins.shared.template.common.j(booleanRef2, playToPause, pauseToPlay, iconLabelView, runnableC0337l6);
                        iconLabelView.setOnClickListener(new View.OnClickListener() { // from class: com.oplus.systemui.plugins.shared.template.common.f
                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view) {
                                Handler handler;
                                booleanRef.element = false;
                                Ref.BooleanRef booleanRef3 = booleanRef2;
                                boolean z5 = booleanRef3.element;
                                View view2 = iconLabelView;
                                j jVar2 = jVar;
                                boolean z6 = !z5 && ((handler = view2.getHandler()) == null || !handler.hasCallbacks(jVar2));
                                boolean z7 = booleanRef3.element;
                                RunnableC0337l6 runnableC0337l7 = runnableC0337l6;
                                if (z7) {
                                    view2.removeCallbacks(jVar2);
                                    view2.removeCallbacks(runnableC0337l7);
                                    com.oplus.systemui.plugins.shared.template.component.module.d dVar2 = playToPause;
                                    Intrinsics.checkNotNullParameter(dVar2, "<set-?>");
                                    jVar2.b = dVar2;
                                    view2.postDelayed(jVar2, 300L);
                                    playToPauseUi.invoke();
                                    booleanRef3.element = false;
                                    return;
                                }
                                view2.removeCallbacks(jVar2);
                                view2.removeCallbacks(runnableC0337l7);
                                com.oplus.systemui.plugins.shared.template.component.module.d dVar3 = pauseToPlay;
                                Intrinsics.checkNotNullParameter(dVar3, "<set-?>");
                                jVar2.b = dVar3;
                                view2.postDelayed(jVar2, z6 ? 0L : 300L);
                                pauseToPlayUi.invoke();
                                booleanRef3.element = true;
                            }
                        });
                        iVar = new com.oplus.systemui.plugins.shared.template.common.i(booleanRef, iconLabelView, jVar, runnableC0337l6, booleanRef2);
                    } else {
                        iconLabelView.setOnClickListener(null);
                        iVar = new com.oplus.systemui.plugins.seedling.card.ui.viewmodel.e(26);
                    }
                    this.j = iVar;
                    z = false;
                }
                wVar = data.b;
                if (wVar != null) {
                    nVar.b(wVar);
                }
                if (map == null && (!map.isEmpty())) {
                    z2 = true;
                } else {
                    z2 = z;
                }
                t(data, buttonState, z2);
                return;
            }
            z = false;
            nVar.F = z;
            com.oplus.systemui.plugins.shared.template.common.c cVar = this.j;
            if (cVar != null) {
                cVar.dispose();
            }
            this.j = null;
            wVar = data.b;
            if (wVar != null) {
                nVar.b(wVar);
            }
            if (map == null) {
                z2 = z;
            } else {
                z2 = z;
            }
            t(data, buttonState, z2);
            return;
        }
        com.oplus.systemui.plugins.shared.template.common.c cVar2 = this.i;
        if (cVar2 != null) {
            cVar2.dispose();
        }
        this.i = null;
        final C0448p5 orCreateSwitch = iconLabelView.getOrCreateSwitch();
        Context context = this.c;
        int iA = T7.a(context, R.color.switch_track_checked_color);
        orCreateSwitch.setBarCheckedColor(iA);
        int i = (int) (255 * 0.3f);
        orCreateSwitch.setBarCheckedDisabledColor(Color.argb(i, Color.red(iA), Color.green(iA), Color.blue(iA)));
        orCreateSwitch.setBarUnCheckedColor(T7.a(context, R.color.switch_track_uncheck_color));
        orCreateSwitch.setBarUncheckedDisabledColor(T7.a(context, R.color.switch_track_uncheck_disable_color));
        int iA2 = T7.a(context, R.color.switch_thumb_color);
        orCreateSwitch.setOuterCircleColor(iA2);
        orCreateSwitch.setOuterCircleUncheckedColor(iA2);
        if (p && (linkedHashMap = s.a) != null) {
            Integer num2 = (Integer) linkedHashMap.get(ButtonState.c);
            if (num2 != null) {
                orCreateSwitch.setOuterCircleUncheckedColor(num2.intValue());
            }
            Integer num3 = (Integer) linkedHashMap.get(ButtonState.b);
            if (num3 != null) {
                orCreateSwitch.setOuterCircleColor(num3.intValue());
            }
        }
        LinkedHashMap linkedHashMap2 = s.b;
        if (linkedHashMap2 != null) {
            if (q && (num = (Integer) linkedHashMap2.get(ButtonState.c)) != null) {
                orCreateSwitch.setBarUnCheckedColor(num.intValue());
            }
            Integer num4 = (Integer) linkedHashMap2.get(ButtonState.b);
            if (num4 != null) {
                int iIntValue = num4.intValue();
                orCreateSwitch.setBarCheckedColor(iIntValue);
                orCreateSwitch.setBarCheckedDisabledColor(Color.argb(i, Color.red(iIntValue), Color.green(iIntValue), Color.blue(iIntValue)));
            }
        }
        int iOrdinal = buttonState.ordinal();
        Map map2 = data.f;
        if (iOrdinal == 0) {
            orCreateSwitch.setChecked(true);
            orCreateSwitch.setEnabled(true);
            if (map2 != null && (str = (String) map2.get(ButtonState.b)) != null) {
                orCreateSwitch.setTextOn(str);
            }
        } else if (iOrdinal == 1) {
            orCreateSwitch.setChecked(false);
            orCreateSwitch.setEnabled(true);
            if (map2 != null && (str2 = (String) map2.get(ButtonState.c)) != null) {
                orCreateSwitch.setTextOff(str2);
            }
        } else if (iOrdinal == 2 || iOrdinal == 3) {
            orCreateSwitch.setChecked(buttonState == ButtonState.e);
            orCreateSwitch.setEnabled(false);
            if (map2 != null && (str3 = (String) map2.get(buttonState)) != null) {
                orCreateSwitch.setTextOn(str3);
                orCreateSwitch.setTextOff(str3);
            }
        }
        orCreateSwitch.setClickable(true);
        com.oplus.systemui.plugins.shared.data.media.model.w checked = new com.oplus.systemui.plugins.shared.data.media.model.w(7, orCreateSwitch);
        final int i2 = 0;
        final ?? checkedToUnchecked = new Function0() { // from class: com.oplus.systemui.plugins.shared.template.component.module.f
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                String str4;
                String str5;
                switch (i2) {
                    case 0:
                        C0858n c0858n = data;
                        Map map3 = c0858n.f;
                        if (map3 != null && (str4 = (String) map3.get(ButtonState.c)) != null) {
                            orCreateSwitch.setTextOff(str4);
                        }
                        ButtonState buttonState3 = ButtonState.c;
                        g gVar2 = this;
                        gVar2.getClass();
                        Map map4 = c0858n.g;
                        boolean z5 = false;
                        if (map4 != null && (!map4.isEmpty())) {
                            z5 = true;
                        }
                        gVar2.q(c0858n, buttonState3, z5);
                        break;
                    default:
                        C0858n c0858n2 = data;
                        Map map5 = c0858n2.f;
                        if (map5 != null && (str5 = (String) map5.get(ButtonState.b)) != null) {
                            orCreateSwitch.setTextOn(str5);
                        }
                        ButtonState buttonState4 = ButtonState.b;
                        g gVar3 = this;
                        gVar3.getClass();
                        Map map6 = c0858n2.g;
                        boolean z6 = false;
                        if (map6 != null && (!map6.isEmpty())) {
                            z6 = true;
                        }
                        gVar3.q(c0858n2, buttonState4, z6);
                        break;
                }
                return Unit.a;
            }
        };
        final int i3 = 1;
        final ?? uncheckedToChecked = new Function0() { // from class: com.oplus.systemui.plugins.shared.template.component.module.f
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                String str4;
                String str5;
                switch (i3) {
                    case 0:
                        C0858n c0858n = data;
                        Map map3 = c0858n.f;
                        if (map3 != null && (str4 = (String) map3.get(ButtonState.c)) != null) {
                            orCreateSwitch.setTextOff(str4);
                        }
                        ButtonState buttonState3 = ButtonState.c;
                        g gVar2 = this;
                        gVar2.getClass();
                        Map map4 = c0858n.g;
                        boolean z5 = false;
                        if (map4 != null && (!map4.isEmpty())) {
                            z5 = true;
                        }
                        gVar2.q(c0858n, buttonState3, z5);
                        break;
                    default:
                        C0858n c0858n2 = data;
                        Map map5 = c0858n2.f;
                        if (map5 != null && (str5 = (String) map5.get(ButtonState.b)) != null) {
                            orCreateSwitch.setTextOn(str5);
                        }
                        ButtonState buttonState4 = ButtonState.b;
                        g gVar3 = this;
                        gVar3.getClass();
                        Map map6 = c0858n2.g;
                        boolean z6 = false;
                        if (map6 != null && (!map6.isEmpty())) {
                            z6 = true;
                        }
                        gVar3.q(c0858n2, buttonState4, z6);
                        break;
                }
                return Unit.a;
            }
        };
        final com.oplus.systemui.plugins.seedling.notification.rule.c checkedToUncheckedUi = new com.oplus.systemui.plugins.seedling.notification.rule.c(13);
        final com.oplus.systemui.plugins.seedling.notification.rule.c uncheckedToCheckedUi = new com.oplus.systemui.plugins.seedling.notification.rule.c(14);
        com.oplus.systemui.plugins.seedling.notification.rule.c uiCheck2 = new com.oplus.systemui.plugins.seedling.notification.rule.c(15);
        Intrinsics.checkNotNullParameter(orCreateSwitch, "<this>");
        Intrinsics.checkNotNullParameter(checked, "checked");
        Intrinsics.checkNotNullParameter(checkedToUnchecked, "checkedToUnchecked");
        Intrinsics.checkNotNullParameter(uncheckedToChecked, "uncheckedToChecked");
        Intrinsics.checkNotNullParameter(checkedToUncheckedUi, "checkedToUncheckedUi");
        Intrinsics.checkNotNullParameter(uncheckedToCheckedUi, "uncheckedToCheckedUi");
        Intrinsics.checkNotNullParameter(uiCheck2, "uiCheck");
        if (orCreateSwitch.isEnabled()) {
            final Ref.BooleanRef booleanRef3 = new Ref.BooleanRef();
            booleanRef3.element = true;
            final Ref.BooleanRef booleanRef4 = new Ref.BooleanRef();
            final Ref.BooleanRef booleanRef5 = new Ref.BooleanRef();
            booleanRef5.element = ((Boolean) checked.invoke()).booleanValue();
            final com.oplus.systemui.livealert.classic.origin.d dVar2 = new com.oplus.systemui.livealert.classic.origin.d(booleanRef3, uiCheck2, booleanRef5, checked);
            final com.oplus.systemui.plugins.shared.template.common.h hVar = new com.oplus.systemui.plugins.shared.template.common.h(booleanRef5, checkedToUnchecked, uncheckedToChecked, orCreateSwitch, dVar2);
            orCreateSwitch.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener(booleanRef4, booleanRef5, orCreateSwitch, hVar, dVar2, uncheckedToChecked, uncheckedToCheckedUi, checkedToUnchecked, checkedToUncheckedUi) { // from class: com.oplus.systemui.plugins.shared.template.common.d
                public final /* synthetic */ Ref.BooleanRef b;
                public final /* synthetic */ Ref.BooleanRef c;
                public final /* synthetic */ C0448p5 d;
                public final /* synthetic */ h e;
                public final /* synthetic */ com.oplus.systemui.livealert.classic.origin.d f;
                public final /* synthetic */ com.oplus.systemui.plugins.shared.template.component.module.f g;
                public final /* synthetic */ com.oplus.systemui.plugins.shared.template.component.module.f h;

                {
                    this.h = checkedToUnchecked;
                }

                /* JADX WARN: Type inference fix 'apply assigned field type' failed
                java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
                	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
                	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
                	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
                	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
                	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
                	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
                	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
                 */
                @Override // android.widget.CompoundButton.OnCheckedChangeListener
                public final void onCheckedChanged(CompoundButton compoundButton, boolean z5) {
                    Handler handler;
                    Intrinsics.checkNotNullParameter(compoundButton, "<unused var>");
                    if (!this.a.element || this.b.element) {
                        return;
                    }
                    Ref.BooleanRef booleanRef6 = this.c;
                    boolean z6 = booleanRef6.element;
                    C0448p5 c0448p5 = this.d;
                    h hVar2 = this.e;
                    boolean z7 = !z6 && ((handler = c0448p5.getHandler()) == null || !handler.hasCallbacks(hVar2));
                    com.oplus.systemui.livealert.classic.origin.d dVar3 = this.f;
                    if (z5) {
                        c0448p5.removeCallbacks(hVar2);
                        c0448p5.removeCallbacks(dVar3);
                        com.oplus.systemui.plugins.shared.template.component.module.f fVar = this.g;
                        Intrinsics.checkNotNullParameter(fVar, "<set-?>");
                        hVar2.b = fVar;
                        c0448p5.postDelayed(hVar2, z7 ? 0L : 300L);
                        Unit unit = Unit.a;
                        booleanRef6.element = true;
                        return;
                    }
                    c0448p5.removeCallbacks(hVar2);
                    c0448p5.removeCallbacks(dVar3);
                    com.oplus.systemui.plugins.shared.template.component.module.f fVar2 = this.h;
                    Intrinsics.checkNotNullParameter(fVar2, "<set-?>");
                    hVar2.b = fVar2;
                    c0448p5.postDelayed(hVar2, 300L);
                    Unit unit2 = Unit.a;
                    booleanRef6.element = false;
                }
            });
            gVar = new com.oplus.systemui.plugins.shared.template.common.g(booleanRef3, orCreateSwitch, hVar, dVar2, booleanRef5, booleanRef4);
        } else {
            orCreateSwitch.setOnCheckedChangeListener(null);
            gVar = new com.oplus.systemui.plugins.seedling.card.ui.viewmodel.e(25);
        }
        this.i = gVar;
        iconLabelView.setViewShape(IconLabelView.Shape.b);
        iconLabelView.setContentDescription("");
    }

    public final void p(boolean z) {
        com.oplus.systemui.plugins.shared.template.page.entity.t tVar;
        String str = this.k;
        if (str != null) {
            if (z && (tVar = this.g) != null) {
                tVar.p(kotlin.collections.a.I(new Pair(str, Boolean.FALSE)));
            }
            this.k = null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:39:0x0077  */
    /* JADX WARN: Code duplicated, block: B:41:0x007a A[Catch: all -> 0x006f, TryCatch #0 {all -> 0x006f, blocks: (B:29:0x0048, B:31:0x004c, B:33:0x0067, B:64:0x00e6, B:38:0x0072, B:41:0x007a, B:45:0x00ab, B:48:0x00b2, B:52:0x00bc, B:55:0x00c1, B:58:0x00c7, B:59:0x00ca, B:62:0x00d1, B:51:0x00b9, B:63:0x00e0), top: B:75:0x0048 }] */
    /* JADX WARN: Code duplicated, block: B:43:0x00a8  */
    /* JADX WARN: Code duplicated, block: B:44:0x00aa  */
    /* JADX WARN: Code duplicated, block: B:51:0x00b9 A[Catch: all -> 0x006f, TryCatch #0 {all -> 0x006f, blocks: (B:29:0x0048, B:31:0x004c, B:33:0x0067, B:64:0x00e6, B:38:0x0072, B:41:0x007a, B:45:0x00ab, B:48:0x00b2, B:52:0x00bc, B:55:0x00c1, B:58:0x00c7, B:59:0x00ca, B:62:0x00d1, B:51:0x00b9, B:63:0x00e0), top: B:75:0x0048 }] */
    /* JADX WARN: Code duplicated, block: B:54:0x00c0  */
    /* JADX WARN: Code duplicated, block: B:55:0x00c1 A[Catch: all -> 0x006f, TRY_LEAVE, TryCatch #0 {all -> 0x006f, blocks: (B:29:0x0048, B:31:0x004c, B:33:0x0067, B:64:0x00e6, B:38:0x0072, B:41:0x007a, B:45:0x00ab, B:48:0x00b2, B:52:0x00bc, B:55:0x00c1, B:58:0x00c7, B:59:0x00ca, B:62:0x00d1, B:51:0x00b9, B:63:0x00e0), top: B:75:0x0048 }] */
    /* JADX WARN: Code duplicated, block: B:58:0x00c7 A[Catch: all -> 0x006f, TRY_ENTER, TryCatch #0 {all -> 0x006f, blocks: (B:29:0x0048, B:31:0x004c, B:33:0x0067, B:64:0x00e6, B:38:0x0072, B:41:0x007a, B:45:0x00ab, B:48:0x00b2, B:52:0x00bc, B:55:0x00c1, B:58:0x00c7, B:59:0x00ca, B:62:0x00d1, B:51:0x00b9, B:63:0x00e0), top: B:75:0x0048 }] */
    /* JADX WARN: Code duplicated, block: B:61:0x00d0  */
    /* JADX WARN: Code duplicated, block: B:62:0x00d1 A[Catch: all -> 0x006f, TryCatch #0 {all -> 0x006f, blocks: (B:29:0x0048, B:31:0x004c, B:33:0x0067, B:64:0x00e6, B:38:0x0072, B:41:0x007a, B:45:0x00ab, B:48:0x00b2, B:52:0x00bc, B:55:0x00c1, B:58:0x00c7, B:59:0x00ca, B:62:0x00d1, B:51:0x00b9, B:63:0x00e0), top: B:75:0x0048 }] */
    /* JADX WARN: Code duplicated, block: B:63:0x00e0 A[Catch: all -> 0x006f, TryCatch #0 {all -> 0x006f, blocks: (B:29:0x0048, B:31:0x004c, B:33:0x0067, B:64:0x00e6, B:38:0x0072, B:41:0x007a, B:45:0x00ab, B:48:0x00b2, B:52:0x00bc, B:55:0x00c1, B:58:0x00c7, B:59:0x00ca, B:62:0x00d1, B:51:0x00b9, B:63:0x00e0), top: B:75:0x0048 }] */
    /* JADX WARN: Instruction removed from duplicated block: B:41:0x007a, please report this as an issue */
    public final boolean q(C0858n c0858n, ButtonState buttonState, boolean z) {
        com.oplus.systemui.plugins.shared.template.component.model.w wVar;
        com.oplus.systemui.plugins.shared.template.component.model.w wVar2;
        Object objA;
        boolean zIsActivity;
        Intent intent;
        int i;
        C0858n c0858n2;
        com.oplus.systemui.livealert.classic.source.d dVar;
        IconLabelView iconLabelView;
        Map map;
        C0858n c0858n3;
        Map map2;
        C0858n c0858n4;
        Intent intent2 = (!z ? (wVar = c0858n.b) != null : !((map2 = c0858n.g) == null || (c0858n4 = (C0858n) map2.get(buttonState)) == null || (wVar = c0858n4.b) == null)) ? null : wVar.m;
        PendingIntent pendingIntent = (!z ? (wVar2 = c0858n.b) != null : !((map = c0858n.g) == null || (c0858n3 = (C0858n) map.get(buttonState)) == null || (wVar2 = c0858n3.b) == null)) ? null : wVar2.n;
        Context context = this.c;
        com.oplus.systemui.plugins.shared.template.action.a aVar = this.d;
        boolean z2 = true;
        if (intent2 != null) {
            try {
                if (c0858n.j == null) {
                    com.oplus.systemui.plugins.common.util.o.t("Template", "ButtonModule", "click: intent=" + intent2);
                    intent2.setFlags(intent2.getFlags() | 268435456);
                    if (aVar == null || !aVar.u(intent2)) {
                        context.startActivity(intent2);
                    }
                } else if (pendingIntent != null) {
                    zIsActivity = pendingIntent.isActivity();
                    com.oplus.systemui.plugins.common.util.o.t("Template", "ButtonModule", "click: pi=" + pendingIntent + ", state=" + buttonState + ", isActivity=" + zIsActivity);
                    intent = new Intent();
                    if (buttonState == ButtonState.b) {
                        i = 1;
                    } else {
                        i = 0;
                    }
                    intent.putExtra("la_state_eum", i);
                    if (zIsActivity || aVar == null || !aVar.f(pendingIntent)) {
                        pendingIntent.send(context, 0, intent);
                    }
                    c0858n2 = this.l;
                    if (c0858n2 == null) {
                        dVar = this.m;
                        iconLabelView = this.e;
                        if (dVar != null) {
                            iconLabelView.removeCallbacks(dVar);
                        }
                        this.m = null;
                        if (buttonState == c0858n2.a) {
                            com.oplus.systemui.livealert.classic.source.d dVar2 = new com.oplus.systemui.livealert.classic.source.d(25, this, c0858n2);
                            iconLabelView.postDelayed(dVar2, AlwaysPuller.INTERVAL_REBIND);
                            this.m = dVar2;
                        }
                    }
                } else {
                    com.oplus.systemui.plugins.common.util.o.t("Template", "ButtonModule", "click: do nothing");
                    z2 = false;
                }
                objA = Boolean.valueOf(z2);
            } catch (Throwable th) {
                objA = kotlin.b.a(th);
            }
        } else {
            if (pendingIntent != null) {
                zIsActivity = pendingIntent.isActivity();
                com.oplus.systemui.plugins.common.util.o.t("Template", "ButtonModule", "click: pi=" + pendingIntent + ", state=" + buttonState + ", isActivity=" + zIsActivity);
                intent = new Intent();
                if (buttonState == ButtonState.b) {
                    i = 1;
                } else {
                    i = 0;
                }
                intent.putExtra("la_state_eum", i);
                if (zIsActivity) {
                    pendingIntent.send(context, 0, intent);
                } else {
                    pendingIntent.send(context, 0, intent);
                }
                c0858n2 = this.l;
                if (c0858n2 == null) {
                    dVar = this.m;
                    iconLabelView = this.e;
                    if (dVar != null) {
                        iconLabelView.removeCallbacks(dVar);
                    }
                    this.m = null;
                    if (buttonState == c0858n2.a) {
                        com.oplus.systemui.livealert.classic.source.d dVar3 = new com.oplus.systemui.livealert.classic.source.d(25, this, c0858n2);
                        iconLabelView.postDelayed(dVar3, AlwaysPuller.INTERVAL_REBIND);
                        this.m = dVar3;
                    }
                }
            } else {
                com.oplus.systemui.plugins.common.util.o.t("Template", "ButtonModule", "click: do nothing");
                z2 = false;
            }
            objA = Boolean.valueOf(z2);
        }
        Throwable thA = Result.a(objA);
        if (thA != null) {
            com.oplus.systemui.plugins.common.util.o.j("Template", "ButtonModule", "click: onFailure--e=" + thA + ", intent=" + intent2 + ", pi=" + pendingIntent, 8);
        }
        Boolean bool = Boolean.FALSE;
        if (objA instanceof Result.Failure) {
            objA = bool;
        }
        return ((Boolean) objA).booleanValue();
    }

    public final void r(C0858n c0858n) {
        IconLabelView.State state;
        int iOrdinal = c0858n.a.ordinal();
        if (iOrdinal == 0) {
            state = IconLabelView.State.b;
        } else if (iOrdinal != 1) {
            state = (iOrdinal == 2 || iOrdinal == 3) ? IconLabelView.State.d : IconLabelView.State.e;
        } else {
            state = IconLabelView.State.c;
        }
        this.e.setState(state);
    }

    public final void s(C0858n c0858n, ButtonState buttonState, boolean z) {
        com.oplus.systemui.plugins.shared.template.page.entity.t tVar;
        String str = c0858n.i;
        if (str != null) {
            if (StringsKt.isBlank(str)) {
                str = null;
            }
            if (str != null) {
                if (!Intrinsics.areEqual(this.k, str)) {
                    p(z);
                    this.k = str;
                }
                if (!z || (tVar = this.g) == null) {
                    return;
                }
                tVar.p(kotlin.collections.a.I(new Pair(str, Boolean.valueOf(buttonState == ButtonState.b))));
                return;
            }
        }
        p(z);
    }

    public final void t(C0858n data, ButtonState state, boolean z) {
        InterfaceC0856l iconSrc;
        InterfaceC0856l interfaceC0856l;
        String str;
        String str2;
        C0858n c0858n;
        com.oplus.systemui.plugins.shared.template.component.model.w wVar;
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(state, "state");
        n nVar = this.h;
        if (z) {
            Map map = data.g;
            if (map == null || (c0858n = (C0858n) map.get(state)) == null || (wVar = c0858n.b) == null) {
                return;
            }
            nVar.b(wVar);
            return;
        }
        Map map2 = data.f;
        IconLabelView iconLabelView = this.e;
        if (map2 != null && (str2 = (String) map2.get(state)) != null) {
            iconLabelView.setContentDescription(str2);
        }
        Map map3 = data.e;
        if (map3 != null && (str = (String) map3.get(state)) != null) {
            com.oplus.systemui.plugins.shared.template.component.view.r currentView = iconLabelView.getTextView().getCurrentView();
            int i = com.oplus.systemui.plugins.shared.template.component.view.r.u;
            currentView.a(str, 1, 0);
        }
        Map map4 = data.d;
        if (map4 != null && (interfaceC0856l = (InterfaceC0856l) map4.get(state)) != null) {
            nVar.q(interfaceC0856l);
        }
        Map map5 = data.c;
        if (map5 == null || (iconSrc = (InterfaceC0856l) map5.get(state)) == null) {
            return;
        }
        p pVar = nVar.C;
        pVar.getClass();
        Intrinsics.checkNotNullParameter(iconSrc, "iconSrc");
        com.oplus.systemui.plugins.shared.template.component.module.animator.k kVar = pVar.g;
        kVar.b();
        kVar.b = null;
        kVar.c = null;
        if (iconSrc instanceof C0854j) {
            return;
        }
        if (iconSrc instanceof C0855k) {
            pVar.d.setImageDrawable(((C0855k) iconSrc).a.mutate());
        } else {
            if (!(iconSrc instanceof C0853i)) {
                throw new NoWhenBranchMatchedException();
            }
            pVar.h.a(((C0853i) iconSrc).a);
        }
    }
}
