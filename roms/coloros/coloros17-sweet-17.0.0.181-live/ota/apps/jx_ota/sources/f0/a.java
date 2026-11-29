package f0;

import android.text.Editable;
import androidx.emoji2.text.u;

/* JADX INFO: loaded from: classes.dex */
public final class a extends Editable.Factory {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Object f8770a = new Object();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static volatile a f8771b;
    public static Class c;

    @Override // android.text.Editable.Factory
    public final Editable newEditable(CharSequence charSequence) {
        Class cls = c;
        return cls != null ? new u(cls, charSequence) : super.newEditable(charSequence);
    }
}
