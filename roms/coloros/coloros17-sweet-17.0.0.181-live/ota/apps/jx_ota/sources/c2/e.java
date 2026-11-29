package c2;

import android.graphics.Rect;
import android.util.AttributeSet;
import com.coui.appcompat.animation.touchanimation.COUITouchMotionAnimator$DeformAnchor;
import com.coui.appcompat.input.COUILockScreenPwdInputView;
import com.oplus.graphics.OplusPathAdapter;
import kotlin.jvm.internal.j;
import okhttp3.Protocol;

/* JADX INFO: loaded from: classes.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2713a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f2714b;
    public final Object c;
    public final Object d;

    public /* synthetic */ e(int i9, String str, Object obj, int i10) {
        this.f2713a = i10;
        this.f2714b = i9;
        this.c = str;
        this.d = obj;
    }

    public String toString() {
        switch (this.f2713a) {
            case 2:
                StringBuilder sb2 = new StringBuilder();
                if (((Protocol) this.c) == Protocol.HTTP_1_0) {
                    sb2.append("HTTP/1.0");
                } else {
                    sb2.append("HTTP/1.1");
                }
                sb2.append(' ');
                sb2.append(this.f2714b);
                sb2.append(' ');
                sb2.append((String) this.d);
                String string = sb2.toString();
                j.f(string, "StringBuilder().apply(builderAction).toString()");
                return string;
            default:
                return super.toString();
        }
    }

    public e(Protocol protocol, int i9, String str) {
        this.f2713a = 2;
        j.g(protocol, "protocol");
        this.c = protocol;
        this.f2714b = i9;
        this.d = str;
    }

    public e() {
        this.f2713a = 3;
        this.f2714b = 0;
        this.c = COUITouchMotionAnimator$DeformAnchor.CENTER;
        this.d = new Rect();
    }

    public e(COUILockScreenPwdInputView cOUILockScreenPwdInputView) {
        this.f2713a = 0;
        this.d = cOUILockScreenPwdInputView;
        this.c = null;
        int iT = o9.e.t();
        this.f2714b = iT;
        if (iT == 1) {
            this.c = new OplusPathAdapter(cOUILockScreenPwdInputView.L, iT);
        }
    }

    public e(com.google.android.material.slider.b bVar, AttributeSet attributeSet, int i9) {
        this.f2713a = 1;
        this.d = bVar;
        this.c = attributeSet;
        this.f2714b = i9;
    }
}
