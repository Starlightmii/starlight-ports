package f0;

import android.text.Editable;
import android.text.method.KeyListener;
import android.text.method.MetaKeyKeyListener;
import android.view.KeyEvent;
import android.view.View;

/* JADX INFO: loaded from: classes.dex */
public final class e implements KeyListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final KeyListener f8778a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final te.a f8779b;

    public e(KeyListener keyListener) {
        te.a aVar = new te.a(15);
        this.f8778a = keyListener;
        this.f8779b = aVar;
    }

    @Override // android.text.method.KeyListener
    public final void clearMetaKeyState(View view, Editable editable, int i9) {
        this.f8778a.clearMetaKeyState(view, editable, i9);
    }

    @Override // android.text.method.KeyListener
    public final int getInputType() {
        return this.f8778a.getInputType();
    }

    @Override // android.text.method.KeyListener
    public final boolean onKeyDown(View view, Editable editable, int i9, KeyEvent keyEvent) {
        boolean zK;
        boolean z10;
        this.f8779b.getClass();
        if (i9 != 67) {
            zK = i9 != 112 ? false : a8.d.k(editable, keyEvent, true);
        } else {
            zK = a8.d.k(editable, keyEvent, false);
        }
        if (zK) {
            MetaKeyKeyListener.adjustMetaAfterKeypress(editable);
            z10 = true;
        } else {
            z10 = false;
        }
        return z10 || this.f8778a.onKeyDown(view, editable, i9, keyEvent);
    }

    @Override // android.text.method.KeyListener
    public final boolean onKeyOther(View view, Editable editable, KeyEvent keyEvent) {
        return this.f8778a.onKeyOther(view, editable, keyEvent);
    }

    @Override // android.text.method.KeyListener
    public final boolean onKeyUp(View view, Editable editable, int i9, KeyEvent keyEvent) {
        return this.f8778a.onKeyUp(view, editable, i9, keyEvent);
    }
}
