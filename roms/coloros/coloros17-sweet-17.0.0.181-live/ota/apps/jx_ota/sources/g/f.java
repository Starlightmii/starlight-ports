package g;

import android.content.Context;
import android.view.ActionMode;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.View;
import androidx.appcompat.view.menu.MenuWrapperICS;

/* JADX INFO: loaded from: classes.dex */
public final class f extends ActionMode {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f8981a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final a f8982b;

    public f(Context context, a aVar) {
        this.f8981a = context;
        this.f8982b = aVar;
    }

    @Override // android.view.ActionMode
    public final void finish() {
        this.f8982b.a();
    }

    @Override // android.view.ActionMode
    public final View getCustomView() {
        return this.f8982b.b();
    }

    @Override // android.view.ActionMode
    public final Menu getMenu() {
        return new MenuWrapperICS(this.f8981a, this.f8982b.c());
    }

    @Override // android.view.ActionMode
    public final MenuInflater getMenuInflater() {
        return this.f8982b.d();
    }

    @Override // android.view.ActionMode
    public final CharSequence getSubtitle() {
        return this.f8982b.e();
    }

    @Override // android.view.ActionMode
    public final Object getTag() {
        return this.f8982b.f8971a;
    }

    @Override // android.view.ActionMode
    public final CharSequence getTitle() {
        return this.f8982b.f();
    }

    @Override // android.view.ActionMode
    public final boolean getTitleOptionalHint() {
        return this.f8982b.f8972b;
    }

    @Override // android.view.ActionMode
    public final void invalidate() {
        this.f8982b.g();
    }

    @Override // android.view.ActionMode
    public final boolean isTitleOptional() {
        return this.f8982b.h();
    }

    @Override // android.view.ActionMode
    public final void setCustomView(View view) {
        this.f8982b.i(view);
    }

    @Override // android.view.ActionMode
    public final void setSubtitle(CharSequence charSequence) {
        this.f8982b.k(charSequence);
    }

    @Override // android.view.ActionMode
    public final void setTag(Object obj) {
        this.f8982b.f8971a = obj;
    }

    @Override // android.view.ActionMode
    public final void setTitle(CharSequence charSequence) {
        this.f8982b.m(charSequence);
    }

    @Override // android.view.ActionMode
    public final void setTitleOptionalHint(boolean z10) {
        this.f8982b.n(z10);
    }

    @Override // android.view.ActionMode
    public final void setSubtitle(int i9) {
        this.f8982b.j(i9);
    }

    @Override // android.view.ActionMode
    public final void setTitle(int i9) {
        this.f8982b.l(i9);
    }
}
