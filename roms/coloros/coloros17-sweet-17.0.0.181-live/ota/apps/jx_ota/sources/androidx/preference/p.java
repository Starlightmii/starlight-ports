package androidx.preference;

import android.R;
import android.app.Dialog;
import android.content.DialogInterface;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.z0;

/* JADX INFO: loaded from: classes.dex */
public abstract class p extends androidx.fragment.app.q implements DialogInterface.OnClickListener {

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    public DialogPreference f1947o0;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    public CharSequence f1948p0;

    /* JADX INFO: renamed from: q0, reason: collision with root package name */
    public CharSequence f1949q0;
    public CharSequence r0;
    public CharSequence s0;
    public int t0;

    /* JADX INFO: renamed from: u0, reason: collision with root package name */
    public BitmapDrawable f1950u0;
    public int v0;

    @Override // androidx.fragment.app.q, androidx.fragment.app.u
    public void J(Bundle bundle) {
        super.J(bundle);
        bundle.putCharSequence("PreferenceDialogFragment.title", this.f1948p0);
        bundle.putCharSequence("PreferenceDialogFragment.positiveText", this.f1949q0);
        bundle.putCharSequence("PreferenceDialogFragment.negativeText", this.r0);
        bundle.putCharSequence("PreferenceDialogFragment.message", this.s0);
        bundle.putInt("PreferenceDialogFragment.layout", this.t0);
        BitmapDrawable bitmapDrawable = this.f1950u0;
        if (bitmapDrawable != null) {
            bundle.putParcelable("PreferenceDialogFragment.icon", bitmapDrawable.getBitmap());
        }
    }

    @Override // androidx.fragment.app.q
    public Dialog b0() {
        FragmentActivity fragmentActivityI = i();
        this.v0 = -2;
        androidx.appcompat.app.i iVar = new androidx.appcompat.app.i(fragmentActivityI);
        CharSequence charSequence = this.f1948p0;
        androidx.appcompat.app.e eVar = (androidx.appcompat.app.e) iVar.f477b;
        eVar.f401e = charSequence;
        eVar.d = this.f1950u0;
        iVar.h(this.f1949q0, this);
        iVar.f(this.r0, this);
        int i9 = this.t0;
        View viewInflate = i9 != 0 ? LayoutInflater.from(fragmentActivityI).inflate(i9, (ViewGroup) null) : null;
        if (viewInflate != null) {
            f0(viewInflate);
            iVar.i(viewInflate);
        } else {
            eVar.f403g = this.s0;
        }
        h0(iVar);
        androidx.appcompat.app.j jVarA = iVar.a();
        if (e0()) {
            jVarA.getWindow().setSoftInputMode(5);
        }
        return jVarA;
    }

    public final DialogPreference d0() {
        if (this.f1947o0 == null) {
            this.f1947o0 = (DialogPreference) ((a) q()).c(this.f1758f.getString("key"));
        }
        return this.f1947o0;
    }

    public boolean e0() {
        return false;
    }

    public void f0(View view) {
        int i9;
        View viewFindViewById = view.findViewById(R.id.message);
        if (viewFindViewById != null) {
            CharSequence charSequence = this.s0;
            if (TextUtils.isEmpty(charSequence)) {
                i9 = 8;
            } else {
                if (viewFindViewById instanceof TextView) {
                    ((TextView) viewFindViewById).setText(charSequence);
                }
                i9 = 0;
            }
            if (viewFindViewById.getVisibility() != i9) {
                viewFindViewById.setVisibility(i9);
            }
        }
    }

    public abstract void g0(boolean z10);

    public void h0(androidx.appcompat.app.i iVar) {
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i9) {
        this.v0 = i9;
    }

    @Override // androidx.fragment.app.q, android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        super.onDismiss(dialogInterface);
        g0(this.v0 == -1);
    }

    @Override // androidx.fragment.app.q, androidx.fragment.app.u
    public void z(Bundle bundle) {
        super.z(bundle);
        z0 z0VarQ = q();
        if (!(z0VarQ instanceof a)) {
            throw new IllegalStateException("Target fragment must implement TargetFragment interface");
        }
        a aVar = (a) z0VarQ;
        String string = this.f1758f.getString("key");
        if (bundle != null) {
            this.f1948p0 = bundle.getCharSequence("PreferenceDialogFragment.title");
            this.f1949q0 = bundle.getCharSequence("PreferenceDialogFragment.positiveText");
            this.r0 = bundle.getCharSequence("PreferenceDialogFragment.negativeText");
            this.s0 = bundle.getCharSequence("PreferenceDialogFragment.message");
            this.t0 = bundle.getInt("PreferenceDialogFragment.layout", 0);
            Bitmap bitmap = (Bitmap) bundle.getParcelable("PreferenceDialogFragment.icon");
            if (bitmap != null) {
                this.f1950u0 = new BitmapDrawable(n(), bitmap);
                return;
            }
            return;
        }
        DialogPreference dialogPreference = (DialogPreference) aVar.c(string);
        this.f1947o0 = dialogPreference;
        this.f1948p0 = dialogPreference.T;
        this.f1949q0 = dialogPreference.W;
        this.r0 = dialogPreference.X;
        this.s0 = dialogPreference.U;
        this.t0 = dialogPreference.Y;
        Drawable drawable = dialogPreference.V;
        if (drawable == null || (drawable instanceof BitmapDrawable)) {
            this.f1950u0 = (BitmapDrawable) drawable;
            return;
        }
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight(), Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        drawable.setBounds(0, 0, canvas.getWidth(), canvas.getHeight());
        drawable.draw(canvas);
        this.f1950u0 = new BitmapDrawable(n(), bitmapCreateBitmap);
    }
}
