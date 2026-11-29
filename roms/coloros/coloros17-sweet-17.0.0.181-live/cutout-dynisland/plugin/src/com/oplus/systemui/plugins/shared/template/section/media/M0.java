package com.oplus.systemui.plugins.shared.template.section.media;

import com.oplus.systemui.plugins.R;
import com.oplus.systemui.plugins.r8.Ra;
import com.oplus.systemui.plugins.shared.template.component.media.view.LiveAlertTextView;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: loaded from: classes.dex */
public final class M0 implements Ra {
    public final /* synthetic */ int b;
    public final /* synthetic */ N0 c;

    public /* synthetic */ M0(N0 n0, int i) {
        this.b = i;
        this.c = n0;
    }

    @Override // com.oplus.systemui.plugins.r8.Ra
    public final Object a(Object obj, Continuation continuation) {
        switch (this.b) {
            case 0:
                boolean zBooleanValue = ((Boolean) obj).booleanValue();
                com.heytap.log.a.u("canStartAnimation: ", "Template", "MediaMiniPlayerSection", zBooleanValue);
                N0 n0 = this.c;
                if (zBooleanValue) {
                    n0.j.a();
                    n0.i.a();
                } else {
                    LiveAlertTextView liveAlertTextView = n0.j;
                    if (liveAlertTextView.isSelected()) {
                        liveAlertTextView.setSelected(false);
                    }
                    LiveAlertTextView liveAlertTextView2 = n0.i;
                    if (liveAlertTextView2.isSelected()) {
                        liveAlertTextView2.setSelected(false);
                    }
                }
                break;
            case 1:
                LiveAlertTextView liveAlertTextView3 = this.c.j;
                liveAlertTextView3.setText((CharSequence) obj);
                liveAlertTextView3.a();
                break;
            case 2:
                int iIntValue = ((Number) obj).intValue();
                N0 n1 = this.c;
                n1.j.setTextColor(iIntValue);
                n1.i.setTextColor(iIntValue);
                break;
            case 3:
                boolean zBooleanValue2 = ((Boolean) obj).booleanValue();
                N0 n2 = this.c;
                n2.getClass();
                n2.k.setBackgroundResource(zBooleanValue2 ? R.drawable.button_oval_shape : R.drawable.button_oval_shape_light);
                break;
            case 4:
                ((Boolean) obj).booleanValue();
                this.c.getClass();
                break;
            case 5:
                ((Boolean) obj).booleanValue();
                this.c.m();
                break;
            default:
                this.c.m();
                break;
        }
        return Unit.a;
    }
}
