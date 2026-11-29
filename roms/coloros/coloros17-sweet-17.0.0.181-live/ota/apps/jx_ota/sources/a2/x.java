package a2;

import android.view.View;
import com.coui.appcompat.edittext.COUIInputView;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class x implements View.OnLayoutChangeListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f133a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f134b;

    public /* synthetic */ x(Object obj, int i9) {
        this.f133a = i9;
        this.f134b = obj;
    }

    @Override // android.view.View.OnLayoutChangeListener
    public final void onLayoutChange(View view, int i9, int i10, int i11, int i12, int i13, int i14, int i15, int i16) {
        Object obj = this.f134b;
        switch (this.f133a) {
            case 0:
                int i17 = COUIInputView.J;
                COUIInputView cOUIInputView = (COUIInputView) obj;
                if (i15 - i13 == i11 - i9) {
                    cOUIInputView.getClass();
                } else {
                    cOUIInputView.s(true);
                }
                break;
            default:
                ((j1.p) obj).m(i11 - i9, i12 - i10);
                break;
        }
    }
}
