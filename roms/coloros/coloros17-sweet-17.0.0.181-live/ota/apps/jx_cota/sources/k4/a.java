package k4;

import android.widget.TextView;
import com.coui.appcompat.completeview.COUICompleteStateView;
import com.oplus.anim.EffectiveAnimationView;
import com.support.component.R$id;
import ka.j;

/* JADX INFO: loaded from: classes.dex */
public final class a extends j implements ja.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f6534a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ COUICompleteStateView f6535b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ a(COUICompleteStateView cOUICompleteStateView, int i7) {
        super(0);
        this.f6534a = i7;
        this.f6535b = cOUICompleteStateView;
    }

    @Override // ja.a
    public final Object invoke() {
        switch (this.f6534a) {
            case 0:
                return (EffectiveAnimationView) this.f6535b.findViewById(R$id.complete_anim);
            case 1:
                return (TextView) this.f6535b.findViewById(R$id.complete_subtitle);
            default:
                return (TextView) this.f6535b.findViewById(R$id.complete_title);
        }
    }
}
