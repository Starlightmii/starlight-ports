package com.oplus.systemui.plugins.seedling.animatorscenes;

import com.oplus.systemui.plugins.shared.template.component.view.CustomLottieView;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class x0 implements com.oplus.systemui.plugins.common.util.d {
    public final /* synthetic */ int a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ Object c;

    public /* synthetic */ x0(Object obj, boolean z, int i) {
        this.a = i;
        this.c = obj;
        this.b = z;
    }

    @Override // com.oplus.systemui.plugins.common.util.d
    public final String b() {
        switch (this.a) {
            case 0:
                com.oplus.systemui.plugins.baseservice.g gVar = (com.oplus.systemui.plugins.baseservice.g) this.c;
                return "resolveIsRealAnimation: qsExpanded=" + gVar.c + ", fullyExpanded=" + this.b + ", fraction=" + gVar.d;
            case 1:
                return "updateImage animate: " + this.b + ", cur: " + ((com.oplus.systemui.plugins.shared.template.component.media.view.q) this.c).f;
            default:
                com.oplus.systemui.plugins.shared.template.component.module.animator.c cVar = (com.oplus.systemui.plugins.shared.template.component.module.animator.c) this.c;
                com.oplus.systemui.plugins.shared.template.component.module.animator.a aVar = cVar.c;
                boolean z = aVar.d;
                int i = aVar.e;
                boolean z2 = cVar.d;
                CustomLottieView customLottieView = cVar.a;
                boolean zI = customLottieView.i.i();
                int repeatCount = customLottieView.getRepeatCount();
                StringBuilder sb = new StringBuilder("playLottie, lottieLoaded: ");
                sb.append(z);
                sb.append(" shouldPlayCount: ");
                sb.append(i);
                sb.append(" playbackBlocked: ");
                com.heytap.log.a.A(sb, z2, " isAnimating: ", zI, " repeatCount: ");
                sb.append(repeatCount);
                sb.append(" shouldPlay: ");
                sb.append(this.b);
                return sb.toString();
        }
    }

    public /* synthetic */ x0(boolean z, com.oplus.systemui.plugins.shared.template.component.media.view.q qVar) {
        this.a = 1;
        this.b = z;
        this.c = qVar;
    }
}
