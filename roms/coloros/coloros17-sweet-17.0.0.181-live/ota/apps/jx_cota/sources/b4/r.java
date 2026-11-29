package b4;

import android.view.View;
import com.coui.appcompat.edittext.COUIInputView;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class r implements View.OnLayoutChangeListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2603a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f2604b;

    public /* synthetic */ r(int i7, Object obj) {
        this.f2603a = i7;
        this.f2604b = obj;
    }

    @Override // android.view.View.OnLayoutChangeListener
    public final void onLayoutChange(View view, int i7, int i10, int i11, int i12, int i13, int i14, int i15, int i16) {
        Object obj = this.f2604b;
        switch (this.f2603a) {
            case 0:
                ((u) obj).n(i11 - i7, i12 - i10);
                break;
            default:
                int i17 = COUIInputView.D;
                COUIInputView cOUIInputView = (COUIInputView) obj;
                if (i15 - i13 == i11 - i7) {
                    cOUIInputView.getClass();
                } else {
                    cOUIInputView.t(true);
                }
                break;
        }
    }
}
