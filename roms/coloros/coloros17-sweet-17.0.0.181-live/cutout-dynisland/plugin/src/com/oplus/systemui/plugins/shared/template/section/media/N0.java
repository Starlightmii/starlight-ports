package com.oplus.systemui.plugins.shared.template.section.media;

import android.content.Context;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import com.oplus.systemui.plugins.R;
import com.oplus.systemui.plugins.r8.AbstractC0517rj;
import com.oplus.systemui.plugins.r8.C0294jj;
import com.oplus.systemui.plugins.r8.F2;
import com.oplus.systemui.plugins.r8.Nf;
import com.oplus.systemui.plugins.r8.R8;
import com.oplus.systemui.plugins.r8.Y4;
import com.oplus.systemui.plugins.shared.data.media.model.C0844a;
import com.oplus.systemui.plugins.shared.data.model.LACardSectionStyle;
import com.oplus.systemui.plugins.shared.template.component.media.view.LiveAlertTextView;
import com.oplus.systemui.plugins.shared.template.component.media.view.OplusLottieAnimationView;
import com.oplus.systemui.plugins.shared.template.component.model.PositionEnum;
import com.oplus.wrapper.os.SystemProperties;
import java.util.Map;
import kotlin.Pair;
import kotlin.Result;
import kotlin.Unit;
import kotlin.collections.EmptyList;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class N0 implements com.oplus.systemui.plugins.shared.template.section.entity.w {
    public final Context a;
    public final F b;
    public final ViewGroup c;
    public final LACardSectionStyle d;
    public final Map e;
    public com.oplus.systemui.plugins.shared.template.common.a f;
    public final ImageView g;
    public final ImageView h;
    public final LiveAlertTextView i;
    public final LiveAlertTextView j;
    public final OplusLottieAnimationView k;
    public com.heytap.log.util.e l;
    public boolean m;
    public String n;
    public com.oplus.systemui.plugins.shared.template.common.c o;
    public final com.oplus.systemui.plugins.shared.template.component.light.f p;

    public N0(Context context, F vm, ViewGroup targetView) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(vm, "vm");
        Intrinsics.checkNotNullParameter(targetView, "containerView");
        this.a = context;
        this.b = vm;
        this.c = targetView;
        this.d = LACardSectionStyle.o;
        this.e = kotlin.collections.a.E();
        View viewFindViewById = targetView.findViewById(R.id.img_header);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        this.g = (ImageView) viewFindViewById;
        View viewFindViewById2 = targetView.findViewById(R.id.img_app);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
        this.h = (ImageView) viewFindViewById2;
        View viewFindViewById3 = targetView.findViewById(R.id.txt_content);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
        LiveAlertTextView liveAlertTextView = (LiveAlertTextView) viewFindViewById3;
        this.i = liveAlertTextView;
        View viewFindViewById4 = targetView.findViewById(R.id.title);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById4, "findViewById(...)");
        LiveAlertTextView liveAlertTextView2 = (LiveAlertTextView) viewFindViewById4;
        this.j = liveAlertTextView2;
        View viewFindViewById5 = targetView.findViewById(R.id.lottie_btn);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById5, "findViewById(...)");
        OplusLottieAnimationView oplusLottieAnimationView = (OplusLottieAnimationView) viewFindViewById5;
        this.k = oplusLottieAnimationView;
        com.oplus.systemui.plugins.shared.data.media.model.i iVar = (com.oplus.systemui.plugins.shared.data.media.model.i) ((kotlinx.coroutines.flow.p) vm.c.b).getValue();
        j(iVar != null ? iVar.a() : null);
        oplusLottieAnimationView.setBackgroundResource(((Boolean) ((kotlinx.coroutines.flow.p) vm.g.b).getValue()).booleanValue() ? R.drawable.button_oval_shape : R.drawable.button_oval_shape_light);
        liveAlertTextView2.setText((CharSequence) ((kotlinx.coroutines.flow.p) vm.d.b).getValue());
        liveAlertTextView2.a();
        int iIntValue = ((Number) ((kotlinx.coroutines.flow.p) vm.f.b).getValue()).intValue();
        liveAlertTextView2.setTextColor(iIntValue);
        liveAlertTextView.setTextColor(iIntValue);
        i();
        C0294jj c0294jj = vm.i;
        if (((kotlinx.coroutines.flow.p) c0294jj.b).getValue() != null) {
            this.m = Intrinsics.areEqual(((kotlinx.coroutines.flow.p) vm.j.b).getValue(), Boolean.TRUE);
            oplusLottieAnimationView.setVisibility(0);
            d();
            oplusLottieAnimationView.getLottieView().setProgress(1.0f);
            if (!Intrinsics.areEqual(((kotlinx.coroutines.flow.p) vm.m.b).getValue(), "com.spotify.music")) {
                oplusLottieAnimationView.getLottieView().setScaleX(0.9f);
                oplusLottieAnimationView.getLottieView().setScaleY(0.9f);
            }
            com.oplus.systemui.plugins.common.util.o.d("Notification", "MediaMiniPlayerSection", AbstractC0517rj.j("update media button, isPlayingState=", this.m), null, 8);
        } else {
            oplusLottieAnimationView.setVisibility(8);
            com.oplus.systemui.plugins.common.util.o.d("Notification", "MediaMiniPlayerSection", "update call style button, btn=" + ((kotlinx.coroutines.flow.p) c0294jj.b).getValue(), null, 8);
        }
        l();
        if (((com.oplus.systemui.plugins.shared.data.model.h) vm.a.getValue()).n) {
            com.oplus.systemui.plugins.shared.template.component.light.f fVar = new com.oplus.systemui.plugins.shared.template.component.light.f(context, "MP_MiniCard");
            this.p = fVar;
            if (!targetView.isLaidOut() || targetView.isLayoutRequested()) {
                targetView.addOnLayoutChangeListener(new com.oplus.systemui.plugins.seedling.capsule.g(4, this));
            } else {
                fVar.c(targetView);
                fVar.m(2, Float.valueOf(114.0f), Float.valueOf(2.0f));
            }
            m();
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(targetView, "targetView");
            String str = (String) F2.R(com.oplus.systemui.plugins.shared.olivelink.a.a, SystemProperties.getInt("persist.oplus_effect.light_index", -1));
            if (str != null) {
                com.heytap.log.a.s(com.oplus.systemui.plugins.common.util.o.y(str, new Class[]{Context.class, View.class}, context, targetView));
            }
        }
    }

    @Override // com.oplus.systemui.plugins.shared.template.section.entity.w
    public final Object a() {
        return this.d;
    }

    @Override // com.oplus.systemui.plugins.shared.template.section.entity.w
    public final com.oplus.systemui.plugins.shared.template.common.a b() {
        R8 r8 = R8.a;
        com.oplus.systemui.plugins.shared.template.common.a aVarA = com.oplus.systemui.plugins.shared.template.common.b.a(this.c, Nf.a.e, new MediaMiniPlayerSection$bind$1(this, null));
        this.f = aVarA;
        return aVarA;
    }

    public final void d() {
        F f = this.b;
        com.oplus.systemui.plugins.shared.data.media.model.o oVar = (com.oplus.systemui.plugins.shared.data.media.model.o) ((kotlinx.coroutines.flow.p) f.i.b).getValue();
        com.oplus.systemui.plugins.shared.data.media.model.o oVar2 = oVar != null ? oVar.i : null;
        OplusLottieAnimationView oplusLottieAnimationView = this.k;
        oplusLottieAnimationView.setOnClickListener(null);
        if ((oVar2 != null ? oVar2.c : null) == null || oVar.c == null) {
            oplusLottieAnimationView.setClickable(false);
            return;
        }
        if (this.m) {
            oplusLottieAnimationView.setContentDescription(oVar2.g);
        } else {
            oplusLottieAnimationView.setContentDescription(oVar.g);
        }
        oplusLottieAnimationView.setClickable(true);
        final int i = 0;
        Function0 function0 = new Function0(this) { // from class: com.oplus.systemui.plugins.shared.template.section.media.L0
            public final /* synthetic */ N0 c;

            {
                this.c = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                com.oplus.systemui.plugins.shared.data.media.model.o oVar3;
                com.oplus.systemui.plugins.shared.data.media.model.q qVar;
                switch (i) {
                    case 0:
                        return Boolean.valueOf(this.c.m);
                    case 1:
                        N0 n0 = this.c;
                        com.oplus.systemui.plugins.shared.data.media.model.o oVar4 = (com.oplus.systemui.plugins.shared.data.media.model.o) ((kotlinx.coroutines.flow.p) n0.b.i.b).getValue();
                        if (oVar4 != null && (oVar3 = oVar4.i) != null) {
                            com.oplus.systemui.plugins.common.util.o.d("Template", "MediaMiniPlayerSection", "send-playToPause", null, 8);
                            n0.e(oVar3);
                        }
                        return Unit.a;
                    case 2:
                        N0 n1 = this.c;
                        com.oplus.systemui.plugins.shared.data.media.model.o oVar5 = (com.oplus.systemui.plugins.shared.data.media.model.o) ((kotlinx.coroutines.flow.p) n1.b.i.b).getValue();
                        if (oVar5 != null) {
                            com.oplus.systemui.plugins.common.util.o.d("Template", "MediaMiniPlayerSection", "send-pauseToPlay", null, 8);
                            n1.e(oVar5);
                        }
                        return Unit.a;
                    case 3:
                        N0 n2 = this.c;
                        n2.k(n2.k, (com.oplus.systemui.plugins.shared.data.media.model.o) ((kotlinx.coroutines.flow.p) n2.b.i.b).getValue());
                        return Unit.a;
                    case 4:
                        N0 n3 = this.c;
                        OplusLottieAnimationView oplusLottieAnimationView2 = n3.k;
                        com.oplus.systemui.plugins.shared.data.media.model.o oVar6 = (com.oplus.systemui.plugins.shared.data.media.model.o) ((kotlinx.coroutines.flow.p) n3.b.i.b).getValue();
                        n3.k(oplusLottieAnimationView2, oVar6 != null ? oVar6.i : null);
                        return Unit.a;
                    default:
                        N0 n4 = this.c;
                        com.oplus.systemui.plugins.shared.data.media.model.o oVar7 = (com.oplus.systemui.plugins.shared.data.media.model.o) ((kotlinx.coroutines.flow.p) n4.b.i.b).getValue();
                        if (oVar7 != null) {
                            String str = null;
                            com.oplus.systemui.plugins.common.util.o.d("Template", "MediaMiniPlayerSection", AbstractC0517rj.j("uiCheck: playing is ", n4.m), null, 8);
                            if (n4.m) {
                                oVar7 = oVar7.i;
                            }
                            OplusLottieAnimationView oplusLottieAnimationView3 = n4.k;
                            String currentKey = oplusLottieAnimationView3.getCurrentKey();
                            if (oVar7 != null && (qVar = oVar7.b.b) != null) {
                                str = qVar.a;
                            }
                            if (!Intrinsics.areEqual(currentKey, str)) {
                                n4.k(oplusLottieAnimationView3, oVar7);
                            }
                        }
                        return Unit.a;
                }
            }
        };
        final int i2 = 1;
        Function0 function1 = new Function0(this) { // from class: com.oplus.systemui.plugins.shared.template.section.media.L0
            public final /* synthetic */ N0 c;

            {
                this.c = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                com.oplus.systemui.plugins.shared.data.media.model.o oVar3;
                com.oplus.systemui.plugins.shared.data.media.model.q qVar;
                switch (i2) {
                    case 0:
                        return Boolean.valueOf(this.c.m);
                    case 1:
                        N0 n0 = this.c;
                        com.oplus.systemui.plugins.shared.data.media.model.o oVar4 = (com.oplus.systemui.plugins.shared.data.media.model.o) ((kotlinx.coroutines.flow.p) n0.b.i.b).getValue();
                        if (oVar4 != null && (oVar3 = oVar4.i) != null) {
                            com.oplus.systemui.plugins.common.util.o.d("Template", "MediaMiniPlayerSection", "send-playToPause", null, 8);
                            n0.e(oVar3);
                        }
                        return Unit.a;
                    case 2:
                        N0 n1 = this.c;
                        com.oplus.systemui.plugins.shared.data.media.model.o oVar5 = (com.oplus.systemui.plugins.shared.data.media.model.o) ((kotlinx.coroutines.flow.p) n1.b.i.b).getValue();
                        if (oVar5 != null) {
                            com.oplus.systemui.plugins.common.util.o.d("Template", "MediaMiniPlayerSection", "send-pauseToPlay", null, 8);
                            n1.e(oVar5);
                        }
                        return Unit.a;
                    case 3:
                        N0 n2 = this.c;
                        n2.k(n2.k, (com.oplus.systemui.plugins.shared.data.media.model.o) ((kotlinx.coroutines.flow.p) n2.b.i.b).getValue());
                        return Unit.a;
                    case 4:
                        N0 n3 = this.c;
                        OplusLottieAnimationView oplusLottieAnimationView2 = n3.k;
                        com.oplus.systemui.plugins.shared.data.media.model.o oVar6 = (com.oplus.systemui.plugins.shared.data.media.model.o) ((kotlinx.coroutines.flow.p) n3.b.i.b).getValue();
                        n3.k(oplusLottieAnimationView2, oVar6 != null ? oVar6.i : null);
                        return Unit.a;
                    default:
                        N0 n4 = this.c;
                        com.oplus.systemui.plugins.shared.data.media.model.o oVar7 = (com.oplus.systemui.plugins.shared.data.media.model.o) ((kotlinx.coroutines.flow.p) n4.b.i.b).getValue();
                        if (oVar7 != null) {
                            String str = null;
                            com.oplus.systemui.plugins.common.util.o.d("Template", "MediaMiniPlayerSection", AbstractC0517rj.j("uiCheck: playing is ", n4.m), null, 8);
                            if (n4.m) {
                                oVar7 = oVar7.i;
                            }
                            OplusLottieAnimationView oplusLottieAnimationView3 = n4.k;
                            String currentKey = oplusLottieAnimationView3.getCurrentKey();
                            if (oVar7 != null && (qVar = oVar7.b.b) != null) {
                                str = qVar.a;
                            }
                            if (!Intrinsics.areEqual(currentKey, str)) {
                                n4.k(oplusLottieAnimationView3, oVar7);
                            }
                        }
                        return Unit.a;
                }
            }
        };
        final int i3 = 2;
        Function0 function2 = new Function0(this) { // from class: com.oplus.systemui.plugins.shared.template.section.media.L0
            public final /* synthetic */ N0 c;

            {
                this.c = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                com.oplus.systemui.plugins.shared.data.media.model.o oVar3;
                com.oplus.systemui.plugins.shared.data.media.model.q qVar;
                switch (i3) {
                    case 0:
                        return Boolean.valueOf(this.c.m);
                    case 1:
                        N0 n0 = this.c;
                        com.oplus.systemui.plugins.shared.data.media.model.o oVar4 = (com.oplus.systemui.plugins.shared.data.media.model.o) ((kotlinx.coroutines.flow.p) n0.b.i.b).getValue();
                        if (oVar4 != null && (oVar3 = oVar4.i) != null) {
                            com.oplus.systemui.plugins.common.util.o.d("Template", "MediaMiniPlayerSection", "send-playToPause", null, 8);
                            n0.e(oVar3);
                        }
                        return Unit.a;
                    case 2:
                        N0 n1 = this.c;
                        com.oplus.systemui.plugins.shared.data.media.model.o oVar5 = (com.oplus.systemui.plugins.shared.data.media.model.o) ((kotlinx.coroutines.flow.p) n1.b.i.b).getValue();
                        if (oVar5 != null) {
                            com.oplus.systemui.plugins.common.util.o.d("Template", "MediaMiniPlayerSection", "send-pauseToPlay", null, 8);
                            n1.e(oVar5);
                        }
                        return Unit.a;
                    case 3:
                        N0 n2 = this.c;
                        n2.k(n2.k, (com.oplus.systemui.plugins.shared.data.media.model.o) ((kotlinx.coroutines.flow.p) n2.b.i.b).getValue());
                        return Unit.a;
                    case 4:
                        N0 n3 = this.c;
                        OplusLottieAnimationView oplusLottieAnimationView2 = n3.k;
                        com.oplus.systemui.plugins.shared.data.media.model.o oVar6 = (com.oplus.systemui.plugins.shared.data.media.model.o) ((kotlinx.coroutines.flow.p) n3.b.i.b).getValue();
                        n3.k(oplusLottieAnimationView2, oVar6 != null ? oVar6.i : null);
                        return Unit.a;
                    default:
                        N0 n4 = this.c;
                        com.oplus.systemui.plugins.shared.data.media.model.o oVar7 = (com.oplus.systemui.plugins.shared.data.media.model.o) ((kotlinx.coroutines.flow.p) n4.b.i.b).getValue();
                        if (oVar7 != null) {
                            String str = null;
                            com.oplus.systemui.plugins.common.util.o.d("Template", "MediaMiniPlayerSection", AbstractC0517rj.j("uiCheck: playing is ", n4.m), null, 8);
                            if (n4.m) {
                                oVar7 = oVar7.i;
                            }
                            OplusLottieAnimationView oplusLottieAnimationView3 = n4.k;
                            String currentKey = oplusLottieAnimationView3.getCurrentKey();
                            if (oVar7 != null && (qVar = oVar7.b.b) != null) {
                                str = qVar.a;
                            }
                            if (!Intrinsics.areEqual(currentKey, str)) {
                                n4.k(oplusLottieAnimationView3, oVar7);
                            }
                        }
                        return Unit.a;
                }
            }
        };
        final int i4 = 3;
        Function0 function3 = new Function0(this) { // from class: com.oplus.systemui.plugins.shared.template.section.media.L0
            public final /* synthetic */ N0 c;

            {
                this.c = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                com.oplus.systemui.plugins.shared.data.media.model.o oVar3;
                com.oplus.systemui.plugins.shared.data.media.model.q qVar;
                switch (i4) {
                    case 0:
                        return Boolean.valueOf(this.c.m);
                    case 1:
                        N0 n0 = this.c;
                        com.oplus.systemui.plugins.shared.data.media.model.o oVar4 = (com.oplus.systemui.plugins.shared.data.media.model.o) ((kotlinx.coroutines.flow.p) n0.b.i.b).getValue();
                        if (oVar4 != null && (oVar3 = oVar4.i) != null) {
                            com.oplus.systemui.plugins.common.util.o.d("Template", "MediaMiniPlayerSection", "send-playToPause", null, 8);
                            n0.e(oVar3);
                        }
                        return Unit.a;
                    case 2:
                        N0 n1 = this.c;
                        com.oplus.systemui.plugins.shared.data.media.model.o oVar5 = (com.oplus.systemui.plugins.shared.data.media.model.o) ((kotlinx.coroutines.flow.p) n1.b.i.b).getValue();
                        if (oVar5 != null) {
                            com.oplus.systemui.plugins.common.util.o.d("Template", "MediaMiniPlayerSection", "send-pauseToPlay", null, 8);
                            n1.e(oVar5);
                        }
                        return Unit.a;
                    case 3:
                        N0 n2 = this.c;
                        n2.k(n2.k, (com.oplus.systemui.plugins.shared.data.media.model.o) ((kotlinx.coroutines.flow.p) n2.b.i.b).getValue());
                        return Unit.a;
                    case 4:
                        N0 n3 = this.c;
                        OplusLottieAnimationView oplusLottieAnimationView2 = n3.k;
                        com.oplus.systemui.plugins.shared.data.media.model.o oVar6 = (com.oplus.systemui.plugins.shared.data.media.model.o) ((kotlinx.coroutines.flow.p) n3.b.i.b).getValue();
                        n3.k(oplusLottieAnimationView2, oVar6 != null ? oVar6.i : null);
                        return Unit.a;
                    default:
                        N0 n4 = this.c;
                        com.oplus.systemui.plugins.shared.data.media.model.o oVar7 = (com.oplus.systemui.plugins.shared.data.media.model.o) ((kotlinx.coroutines.flow.p) n4.b.i.b).getValue();
                        if (oVar7 != null) {
                            String str = null;
                            com.oplus.systemui.plugins.common.util.o.d("Template", "MediaMiniPlayerSection", AbstractC0517rj.j("uiCheck: playing is ", n4.m), null, 8);
                            if (n4.m) {
                                oVar7 = oVar7.i;
                            }
                            OplusLottieAnimationView oplusLottieAnimationView3 = n4.k;
                            String currentKey = oplusLottieAnimationView3.getCurrentKey();
                            if (oVar7 != null && (qVar = oVar7.b.b) != null) {
                                str = qVar.a;
                            }
                            if (!Intrinsics.areEqual(currentKey, str)) {
                                n4.k(oplusLottieAnimationView3, oVar7);
                            }
                        }
                        return Unit.a;
                }
            }
        };
        final int i5 = 4;
        Function0 function4 = new Function0(this) { // from class: com.oplus.systemui.plugins.shared.template.section.media.L0
            public final /* synthetic */ N0 c;

            {
                this.c = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                com.oplus.systemui.plugins.shared.data.media.model.o oVar3;
                com.oplus.systemui.plugins.shared.data.media.model.q qVar;
                switch (i5) {
                    case 0:
                        return Boolean.valueOf(this.c.m);
                    case 1:
                        N0 n0 = this.c;
                        com.oplus.systemui.plugins.shared.data.media.model.o oVar4 = (com.oplus.systemui.plugins.shared.data.media.model.o) ((kotlinx.coroutines.flow.p) n0.b.i.b).getValue();
                        if (oVar4 != null && (oVar3 = oVar4.i) != null) {
                            com.oplus.systemui.plugins.common.util.o.d("Template", "MediaMiniPlayerSection", "send-playToPause", null, 8);
                            n0.e(oVar3);
                        }
                        return Unit.a;
                    case 2:
                        N0 n1 = this.c;
                        com.oplus.systemui.plugins.shared.data.media.model.o oVar5 = (com.oplus.systemui.plugins.shared.data.media.model.o) ((kotlinx.coroutines.flow.p) n1.b.i.b).getValue();
                        if (oVar5 != null) {
                            com.oplus.systemui.plugins.common.util.o.d("Template", "MediaMiniPlayerSection", "send-pauseToPlay", null, 8);
                            n1.e(oVar5);
                        }
                        return Unit.a;
                    case 3:
                        N0 n2 = this.c;
                        n2.k(n2.k, (com.oplus.systemui.plugins.shared.data.media.model.o) ((kotlinx.coroutines.flow.p) n2.b.i.b).getValue());
                        return Unit.a;
                    case 4:
                        N0 n3 = this.c;
                        OplusLottieAnimationView oplusLottieAnimationView2 = n3.k;
                        com.oplus.systemui.plugins.shared.data.media.model.o oVar6 = (com.oplus.systemui.plugins.shared.data.media.model.o) ((kotlinx.coroutines.flow.p) n3.b.i.b).getValue();
                        n3.k(oplusLottieAnimationView2, oVar6 != null ? oVar6.i : null);
                        return Unit.a;
                    default:
                        N0 n4 = this.c;
                        com.oplus.systemui.plugins.shared.data.media.model.o oVar7 = (com.oplus.systemui.plugins.shared.data.media.model.o) ((kotlinx.coroutines.flow.p) n4.b.i.b).getValue();
                        if (oVar7 != null) {
                            String str = null;
                            com.oplus.systemui.plugins.common.util.o.d("Template", "MediaMiniPlayerSection", AbstractC0517rj.j("uiCheck: playing is ", n4.m), null, 8);
                            if (n4.m) {
                                oVar7 = oVar7.i;
                            }
                            OplusLottieAnimationView oplusLottieAnimationView3 = n4.k;
                            String currentKey = oplusLottieAnimationView3.getCurrentKey();
                            if (oVar7 != null && (qVar = oVar7.b.b) != null) {
                                str = qVar.a;
                            }
                            if (!Intrinsics.areEqual(currentKey, str)) {
                                n4.k(oplusLottieAnimationView3, oVar7);
                            }
                        }
                        return Unit.a;
                }
            }
        };
        final int i6 = 5;
        this.o = com.oplus.systemui.plugins.shared.template.common.l.a(this.k, function0, function1, function2, function3, function4, new Function0(this) { // from class: com.oplus.systemui.plugins.shared.template.section.media.L0
            public final /* synthetic */ N0 c;

            {
                this.c = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                com.oplus.systemui.plugins.shared.data.media.model.o oVar3;
                com.oplus.systemui.plugins.shared.data.media.model.q qVar;
                switch (i6) {
                    case 0:
                        return Boolean.valueOf(this.c.m);
                    case 1:
                        N0 n0 = this.c;
                        com.oplus.systemui.plugins.shared.data.media.model.o oVar4 = (com.oplus.systemui.plugins.shared.data.media.model.o) ((kotlinx.coroutines.flow.p) n0.b.i.b).getValue();
                        if (oVar4 != null && (oVar3 = oVar4.i) != null) {
                            com.oplus.systemui.plugins.common.util.o.d("Template", "MediaMiniPlayerSection", "send-playToPause", null, 8);
                            n0.e(oVar3);
                        }
                        return Unit.a;
                    case 2:
                        N0 n1 = this.c;
                        com.oplus.systemui.plugins.shared.data.media.model.o oVar5 = (com.oplus.systemui.plugins.shared.data.media.model.o) ((kotlinx.coroutines.flow.p) n1.b.i.b).getValue();
                        if (oVar5 != null) {
                            com.oplus.systemui.plugins.common.util.o.d("Template", "MediaMiniPlayerSection", "send-pauseToPlay", null, 8);
                            n1.e(oVar5);
                        }
                        return Unit.a;
                    case 3:
                        N0 n2 = this.c;
                        n2.k(n2.k, (com.oplus.systemui.plugins.shared.data.media.model.o) ((kotlinx.coroutines.flow.p) n2.b.i.b).getValue());
                        return Unit.a;
                    case 4:
                        N0 n3 = this.c;
                        OplusLottieAnimationView oplusLottieAnimationView2 = n3.k;
                        com.oplus.systemui.plugins.shared.data.media.model.o oVar6 = (com.oplus.systemui.plugins.shared.data.media.model.o) ((kotlinx.coroutines.flow.p) n3.b.i.b).getValue();
                        n3.k(oplusLottieAnimationView2, oVar6 != null ? oVar6.i : null);
                        return Unit.a;
                    default:
                        N0 n4 = this.c;
                        com.oplus.systemui.plugins.shared.data.media.model.o oVar7 = (com.oplus.systemui.plugins.shared.data.media.model.o) ((kotlinx.coroutines.flow.p) n4.b.i.b).getValue();
                        if (oVar7 != null) {
                            String str = null;
                            com.oplus.systemui.plugins.common.util.o.d("Template", "MediaMiniPlayerSection", AbstractC0517rj.j("uiCheck: playing is ", n4.m), null, 8);
                            if (n4.m) {
                                oVar7 = oVar7.i;
                            }
                            OplusLottieAnimationView oplusLottieAnimationView3 = n4.k;
                            String currentKey = oplusLottieAnimationView3.getCurrentKey();
                            if (oVar7 != null && (qVar = oVar7.b.b) != null) {
                                str = qVar.a;
                            }
                            if (!Intrinsics.areEqual(currentKey, str)) {
                                n4.k(oplusLottieAnimationView3, oVar7);
                            }
                        }
                        return Unit.a;
                }
            }
        }, ((com.oplus.systemui.plugins.shared.data.model.h) f.a.getValue()).n ? 600L : 1000L);
    }

    @Override // com.oplus.systemui.plugins.shared.template.section.entity.w
    public final void dispose() {
        com.oplus.systemui.plugins.shared.template.common.a aVar = this.f;
        if (aVar != null) {
            aVar.dispose();
        }
        OplusLottieAnimationView oplusLottieAnimationView = this.k;
        oplusLottieAnimationView.setOnClickListener(null);
        oplusLottieAnimationView.setImageDrawable(null);
        this.n = null;
        oplusLottieAnimationView.setAnimatorListener(null);
        com.heytap.log.util.e eVar = this.l;
        if (eVar != null) {
            View view = (View) eVar.b;
            if (view.getForeground() instanceof Y4) {
                view.setForeground(null);
            }
            view.removeOnLayoutChangeListener((com.oplus.systemui.plugins.seedling.capsule.a) eVar.c);
        }
        this.l = null;
        com.oplus.systemui.plugins.shared.template.common.c cVar = this.o;
        if (cVar != null) {
            cVar.dispose();
        }
        this.o = null;
        this.c.setBackground(null);
        com.oplus.systemui.plugins.shared.template.component.light.f fVar = this.p;
        if (fVar != null) {
            fVar.j();
        }
    }

    public final void e(com.oplus.systemui.plugins.shared.data.media.model.o oVar) {
        Object objA;
        try {
            String str = oVar.c;
            Bundle bundle = oVar.d;
            String str2 = oVar.a;
            if (str != null) {
                this.a.getContentResolver().call(str, "buttonClick", str2, bundle);
            }
            com.oplus.systemui.plugins.common.util.o.t("Template", "MediaMiniPlayerSection", "triggerAction " + str2 + " with " + bundle);
            objA = Unit.a;
        } catch (Throwable th) {
            objA = kotlin.b.a(th);
        }
        Throwable thA = Result.a(objA);
        if (thA != null) {
            com.oplus.systemui.plugins.common.util.o.h("Template", "MediaMiniPlayerSection", com.heytap.log.a.C("triggerAction ", oVar.a, " failure"), thA);
        }
    }

    @Override // com.oplus.systemui.plugins.shared.template.section.entity.w
    public final void f() {
    }

    @Override // com.oplus.systemui.plugins.shared.template.section.entity.w
    public final Map g() {
        return this.e;
    }

    @Override // com.oplus.systemui.plugins.shared.template.section.entity.w
    public final ViewGroup h() {
        return this.c;
    }

    public final void i() {
        F f = this.b;
        CharSequence charSequence = (CharSequence) ((kotlinx.coroutines.flow.p) f.e.b).getValue();
        LiveAlertTextView liveAlertTextView = this.i;
        liveAlertTextView.setText(charSequence);
        liveAlertTextView.setVisibility(TextUtils.isEmpty((CharSequence) ((kotlinx.coroutines.flow.p) f.e.b).getValue()) ? 8 : 0);
        liveAlertTextView.a();
    }

    public final void j(Bitmap bitmap) {
        ImageView imageView = this.g;
        if (bitmap == null) {
            imageView.setVisibility(8);
        } else {
            imageView.setVisibility(0);
            imageView.setImageBitmap(bitmap);
            imageView.setContentDescription(((kotlinx.coroutines.flow.p) this.b.d.b).getValue().toString());
        }
        this.h.setVisibility(8);
    }

    public final void k(OplusLottieAnimationView oplusLottieAnimationView, com.oplus.systemui.plugins.shared.data.media.model.o oVar) {
        OplusLottieAnimationView oplusLottieAnimationView2;
        com.oplus.systemui.plugins.shared.data.media.model.A a;
        com.oplus.systemui.plugins.shared.data.media.model.q qVar;
        com.oplus.systemui.plugins.shared.data.media.model.y yVar = oVar != null ? oVar.b : null;
        if (((yVar == null || (qVar = yVar.b) == null) ? null : qVar.b) != null) {
            oplusLottieAnimationView.getLottieView().setRepeatCount(yVar.b.d);
            String str = this.n;
            com.oplus.systemui.plugins.shared.data.media.model.q qVar2 = yVar.b;
            if (Intrinsics.areEqual(str, qVar2.a)) {
                oplusLottieAnimationView2 = oplusLottieAnimationView;
            } else {
                this.n = qVar2.a;
                oplusLottieAnimationView2 = oplusLottieAnimationView;
                OplusLottieAnimationView.setAnimationFromJson$default(oplusLottieAnimationView2, qVar2, true, false, 4, null);
            }
            if (qVar2.c) {
                oplusLottieAnimationView2.playAnimation();
            }
        } else {
            oplusLottieAnimationView2 = oplusLottieAnimationView;
            this.n = null;
            oplusLottieAnimationView2.setImageDrawable((yVar == null || (a = yVar.a) == null) ? null : a.a);
        }
        com.oplus.systemui.plugins.common.util.o.d("Template", "MediaMiniPlayerSection", "oplusLottieView=" + oplusLottieAnimationView2 + " iconRes=" + yVar, null, 8);
        oplusLottieAnimationView2.setContentDescription(oVar != null ? oVar.g : null);
    }

    public final void l() {
        if (((Boolean) ((kotlinx.coroutines.flow.p) this.b.n.b).getValue()).booleanValue()) {
            OplusLottieAnimationView oplusLottieAnimationView = this.k;
            if (oplusLottieAnimationView.getVisibility() == 0) {
                com.heytap.log.util.e eVar = this.l;
                if (eVar == null) {
                    eVar = new com.heytap.log.util.e(oplusLottieAnimationView);
                    this.l = eVar;
                }
                eVar.b(true, true);
                return;
            }
        }
        com.heytap.log.util.e eVar2 = this.l;
        if (eVar2 != null) {
            eVar2.b(false, true);
        }
    }

    public final void m() {
        F f = this.b;
        boolean zBooleanValue = ((Boolean) ((kotlinx.coroutines.flow.p) f.n.b).getValue()).booleanValue();
        com.oplus.systemui.plugins.shared.template.component.light.f fVar = this.p;
        if (zBooleanValue && fVar != null) {
            C0294jj c0294jj = f.l;
            com.oplus.systemui.plugins.shared.template.component.model.F f2 = new com.oplus.systemui.plugins.shared.template.component.model.F(null, 2, ((C0844a) ((kotlinx.coroutines.flow.p) c0294jj.b).getValue()).a, Integer.valueOf(((C0844a) ((kotlinx.coroutines.flow.p) c0294jj.b).getValue()).a), PositionEnum.BOTTOM, false, 0, null, null, 0.0f, 0.0f, 1953);
            com.oplus.systemui.plugins.shared.template.component.model.F f3 = new com.oplus.systemui.plugins.shared.template.component.model.F(null, 1, ((C0844a) ((kotlinx.coroutines.flow.p) c0294jj.b).getValue()).a, Integer.valueOf(((C0844a) ((kotlinx.coroutines.flow.p) c0294jj.b).getValue()).a), PositionEnum.DEFAULT, false, 0, null, null, 0.0f, 0.0f, 1953);
            fVar.n(f2);
            fVar.o(f3);
            com.oplus.systemui.plugins.shared.template.component.light.k shadow = com.oplus.systemui.plugins.shared.template.component.light.k.p;
            Intrinsics.checkNotNullParameter(shadow, "shadow");
            com.oplus.systemui.plugins.shared.template.component.light.g gVar = fVar.e;
            shadow.a(gVar);
            fVar.h = new Pair(null, shadow);
            fVar.f();
            fVar.invalidateSelf();
            com.oplus.systemui.plugins.shared.template.component.light.i outline = com.oplus.systemui.plugins.shared.template.component.light.i.t;
            Intrinsics.checkNotNullParameter(outline, "outline");
            outline.a(gVar);
            fVar.g = null;
            fVar.invalidateSelf();
            fVar.d("MediaMiniPlayerSection");
        } else if (fVar != null) {
            fVar.b(EmptyList.b);
        }
        l();
    }
}
