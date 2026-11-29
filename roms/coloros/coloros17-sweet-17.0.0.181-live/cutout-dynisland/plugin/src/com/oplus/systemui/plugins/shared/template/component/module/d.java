package com.oplus.systemui.plugins.shared.template.component.module;

import com.oplus.systemui.plugins.shared.template.component.model.ButtonState;
import com.oplus.systemui.plugins.shared.template.component.model.C0858n;
import com.oplus.systemui.plugins.shared.template.component.view.IconLabelView;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class d implements Function0 {
    public final /* synthetic */ int b;
    public final /* synthetic */ g c;
    public final /* synthetic */ C0858n d;
    public final /* synthetic */ boolean e;

    public /* synthetic */ d(g gVar, C0858n c0858n, boolean z, int i) {
        this.b = i;
        this.c = gVar;
        this.d = c0858n;
        this.e = z;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.b) {
            case 0:
                g gVar = this.c;
                IconLabelView.State currentState = gVar.e.getCurrentState();
                IconLabelView.State state = IconLabelView.State.b;
                C0858n c0858n = this.d;
                boolean z = this.e;
                if (currentState == state) {
                    gVar.t(c0858n, ButtonState.b, z);
                } else {
                    gVar.t(c0858n, ButtonState.c, z);
                }
                break;
            case 1:
                g gVar2 = this.c;
                if (gVar2.e.getCurrentState() == IconLabelView.State.b) {
                    gVar2.e.setState(IconLabelView.State.c);
                    ButtonState buttonState = ButtonState.c;
                    C0858n c0858n2 = this.d;
                    gVar2.s(c0858n2, buttonState, true);
                    gVar2.q(c0858n2, buttonState, this.e);
                }
                break;
            case 2:
                g gVar3 = this.c;
                if (gVar3.e.getCurrentState() == IconLabelView.State.c) {
                    gVar3.e.setState(IconLabelView.State.b);
                    ButtonState buttonState2 = ButtonState.b;
                    C0858n c0858n3 = this.d;
                    gVar3.s(c0858n3, buttonState2, true);
                    gVar3.q(c0858n3, buttonState2, this.e);
                }
                break;
            case 3:
                this.c.t(this.d, ButtonState.c, this.e);
                break;
            default:
                this.c.t(this.d, ButtonState.b, this.e);
                break;
        }
        return Unit.a;
    }
}
