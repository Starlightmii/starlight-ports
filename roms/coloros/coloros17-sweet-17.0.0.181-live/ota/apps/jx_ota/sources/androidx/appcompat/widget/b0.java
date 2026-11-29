package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.util.AttributeSet;
import android.widget.CompoundButton;
import android.widget.TextView;
import androidx.appcompat.R$styleable;
import com.oplus.drs.core.upload.executor.FailureScenarioClassifier$FailureScenario;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes.dex */
public final class b0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Object f698a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Object f699b;
    public boolean c;
    public boolean d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f700e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Object f701f;

    public /* synthetic */ b0(TextView textView) {
        this.f698a = null;
        this.f699b = null;
        this.c = false;
        this.d = false;
        this.f701f = textView;
    }

    public void a() {
        CompoundButton compoundButton = (CompoundButton) this.f701f;
        Drawable drawableA = androidx.core.widget.c.a(compoundButton);
        if (drawableA != null) {
            if (this.c || this.d) {
                Drawable drawableMutate = drawableA.mutate();
                if (this.c) {
                    v.b.h(drawableMutate, (ColorStateList) this.f698a);
                }
                if (this.d) {
                    v.b.i(drawableMutate, (PorterDuff.Mode) this.f699b);
                }
                if (drawableMutate.isStateful()) {
                    drawableMutate.setState(compoundButton.getDrawableState());
                }
                compoundButton.setButtonDrawable(drawableMutate);
            }
        }
    }

    public void b() {
        AppCompatCheckedTextView appCompatCheckedTextView = (AppCompatCheckedTextView) this.f701f;
        Drawable checkMarkDrawable = appCompatCheckedTextView.getCheckMarkDrawable();
        if (checkMarkDrawable != null) {
            if (this.c || this.d) {
                Drawable drawableMutate = checkMarkDrawable.mutate();
                if (this.c) {
                    v.b.h(drawableMutate, (ColorStateList) this.f698a);
                }
                if (this.d) {
                    v.b.i(drawableMutate, (PorterDuff.Mode) this.f699b);
                }
                if (drawableMutate.isStateful()) {
                    drawableMutate.setState(appCompatCheckedTextView.getDrawableState());
                }
                appCompatCheckedTextView.setCheckMarkDrawable(drawableMutate);
            }
        }
    }

    public Bundle c(String str) {
        if (!this.d) {
            throw new IllegalStateException("You can consumeRestoredStateForKey only after super.onCreate of corresponding component");
        }
        Bundle bundle = (Bundle) this.f698a;
        if (bundle == null) {
            return null;
        }
        Bundle bundle2 = bundle.getBundle(str);
        Bundle bundle3 = (Bundle) this.f698a;
        if (bundle3 != null) {
            bundle3.remove(str);
        }
        Bundle bundle4 = (Bundle) this.f698a;
        if (bundle4 == null || bundle4.isEmpty()) {
            this.f698a = null;
        }
        return bundle2;
    }

    public void d(AttributeSet attributeSet, int i9) {
        int i10;
        int resourceId;
        int resourceId2;
        Object obj = this.f701f;
        CompoundButton compoundButton = (CompoundButton) obj;
        Context context = compoundButton.getContext();
        int[] iArr = R$styleable.CompoundButton;
        n3 n3VarF = n3.f(context, attributeSet, iArr, i9, 0);
        TypedArray typedArray = n3VarF.f820b;
        CompoundButton compoundButton2 = (CompoundButton) obj;
        Context context2 = compoundButton2.getContext();
        WeakHashMap weakHashMap = androidx.core.view.t0.f1408a;
        androidx.core.view.q0.c(compoundButton2, context2, iArr, attributeSet, n3VarF.f820b, i9, 0);
        try {
            int i11 = R$styleable.CompoundButton_buttonCompat;
            if (!typedArray.hasValue(i11) || (resourceId2 = typedArray.getResourceId(i11, 0)) == 0) {
                i10 = R$styleable.CompoundButton_android_button;
                if (typedArray.hasValue(i10) && (resourceId = typedArray.getResourceId(i10, 0)) != 0) {
                    compoundButton.setButtonDrawable(hg.c.s(compoundButton.getContext(), resourceId));
                }
            } else {
                try {
                    compoundButton.setButtonDrawable(hg.c.s(compoundButton.getContext(), resourceId2));
                } catch (Resources.NotFoundException unused) {
                    i10 = R$styleable.CompoundButton_android_button;
                    if (typedArray.hasValue(i10)) {
                        compoundButton.setButtonDrawable(hg.c.s(compoundButton.getContext(), resourceId));
                    }
                }
            }
            int i12 = R$styleable.CompoundButton_buttonTint;
            if (typedArray.hasValue(i12)) {
                androidx.core.widget.b.c(compoundButton, n3VarF.a(i12));
            }
            int i13 = R$styleable.CompoundButton_buttonTintMode;
            if (typedArray.hasValue(i13)) {
                androidx.core.widget.b.d(compoundButton, l1.b(typedArray.getInt(i13, -1), null));
            }
        } finally {
            n3VarF.g();
        }
    }

    public void e(String str, androidx.p001savedstate.b bVar) {
        if (((androidx.p001savedstate.b) ((i.f) this.f701f).b(str, bVar)) != null) {
            throw new IllegalArgumentException("SavedStateProvider with the given key is already registered");
        }
    }

    public b0() {
        this.f701f = new i.f();
        this.f700e = true;
    }

    public b0(String str, boolean z10, FailureScenarioClassifier$FailureScenario failureScenarioClassifier$FailureScenario, boolean z11, boolean z12, String str2, la.d dVar) {
        this.f701f = str;
        this.c = z10;
        this.f698a = failureScenarioClassifier$FailureScenario;
        this.d = z11;
        this.f700e = z12;
        this.f699b = str2;
    }
}
