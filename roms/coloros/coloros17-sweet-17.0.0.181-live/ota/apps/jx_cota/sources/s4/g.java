package s4;

import android.view.KeyEvent;
import android.view.View;
import com.coui.appcompat.edittext.COUICodeInputView;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class g implements View.OnKeyListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ COUICodeInputView f8904a;

    public g(COUICodeInputView cOUICodeInputView) {
        this.f8904a = cOUICodeInputView;
    }

    @Override // android.view.View.OnKeyListener
    public final boolean onKey(View view, int i7, KeyEvent keyEvent) {
        COUICodeInputView cOUICodeInputView = this.f8904a;
        if (cOUICodeInputView.f3221c.isEmpty() || i7 != 67 || keyEvent.getAction() != 0 || cOUICodeInputView.f3221c.size() <= 0) {
            return false;
        }
        ArrayList arrayList = cOUICodeInputView.f3221c;
        arrayList.remove(arrayList.size() - 1);
        COUICodeInputView.a(cOUICodeInputView);
        return true;
    }
}
