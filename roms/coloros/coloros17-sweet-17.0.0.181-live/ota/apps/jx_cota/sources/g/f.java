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
    public final Context f5800a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final b f5801b;

    public f(Context context, b bVar) {
        this.f5800a = context;
        this.f5801b = bVar;
    }

    @Override // android.view.ActionMode
    public final void finish() {
        this.f5801b.a();
    }

    @Override // android.view.ActionMode
    public final View getCustomView() {
        return this.f5801b.b();
    }

    @Override // android.view.ActionMode
    public final Menu getMenu() {
        return new MenuWrapperICS(this.f5800a, this.f5801b.c());
    }

    @Override // android.view.ActionMode
    public final MenuInflater getMenuInflater() {
        return this.f5801b.d();
    }

    @Override // android.view.ActionMode
    public final CharSequence getSubtitle() {
        return this.f5801b.e();
    }

    @Override // android.view.ActionMode
    public final Object getTag() {
        return this.f5801b.f5788a;
    }

    @Override // android.view.ActionMode
    public final CharSequence getTitle() {
        return this.f5801b.f();
    }

    @Override // android.view.ActionMode
    public final boolean getTitleOptionalHint() {
        return this.f5801b.f5789b;
    }

    @Override // android.view.ActionMode
    public final void invalidate() {
        this.f5801b.g();
    }

    @Override // android.view.ActionMode
    public final boolean isTitleOptional() {
        return this.f5801b.h();
    }

    @Override // android.view.ActionMode
    public final void setCustomView(View view) {
        this.f5801b.i(view);
    }

    @Override // android.view.ActionMode
    public final void setSubtitle(CharSequence charSequence) {
        this.f5801b.k(charSequence);
    }

    @Override // android.view.ActionMode
    public final void setTag(Object obj) {
        this.f5801b.f5788a = obj;
    }

    @Override // android.view.ActionMode
    public final void setTitle(CharSequence charSequence) {
        this.f5801b.m(charSequence);
    }

    @Override // android.view.ActionMode
    public final void setTitleOptionalHint(boolean z10) {
        this.f5801b.n(z10);
    }

    @Override // android.view.ActionMode
    public final void setSubtitle(int i7) {
        this.f5801b.j(i7);
    }

    @Override // android.view.ActionMode
    public final void setTitle(int i7) {
        this.f5801b.l(i7);
    }
}
