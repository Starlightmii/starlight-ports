package z6;

import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.t0;
import androidx.recyclerview.widget.w1;
import com.allawn.cryptography.util.cbor.CborTagType;

/* JADX INFO: loaded from: classes.dex */
public final class d extends t0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final t0 f13785a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public View f13786b;

    public d(t0 t0Var) {
        c cVar = new c(this);
        this.f13785a = t0Var;
        t0Var.registerAdapterDataObserver(cVar);
        setHasStableIds(t0Var.hasStableIds());
    }

    @Override // androidx.recyclerview.widget.t0
    public final int getItemCount() {
        int itemCount = this.f13785a.getItemCount();
        return this.f13786b != null ? itemCount + 1 : itemCount;
    }

    @Override // androidx.recyclerview.widget.t0
    public final long getItemId(int i9) {
        if (this.f13786b != null) {
            i9--;
        }
        if (i9 < 0) {
            return Long.MAX_VALUE;
        }
        return this.f13785a.getItemId(i9);
    }

    @Override // androidx.recyclerview.widget.t0
    public final int getItemViewType(int i9) {
        if (this.f13786b != null) {
            i9--;
        }
        return i9 < 0 ? CborTagType.MAX_VALUE : this.f13785a.getItemViewType(i9);
    }

    @Override // androidx.recyclerview.widget.t0
    public final void onBindViewHolder(w1 w1Var, int i9) {
        View view = this.f13786b;
        if (view != null) {
            i9--;
        }
        if (!(w1Var instanceof e)) {
            this.f13785a.onBindViewHolder(w1Var, i9);
        } else {
            if (view == null) {
                throw new IllegalStateException("HeaderViewHolder cannot find mHeader");
            }
            if (view.getParent() != null) {
                ((ViewGroup) this.f13786b.getParent()).removeView(this.f13786b);
            }
            ((FrameLayout) w1Var.itemView).addView(this.f13786b);
        }
    }

    @Override // androidx.recyclerview.widget.t0
    public final w1 onCreateViewHolder(ViewGroup viewGroup, int i9) {
        if (i9 != Integer.MAX_VALUE) {
            return this.f13785a.onCreateViewHolder(viewGroup, i9);
        }
        FrameLayout frameLayout = new FrameLayout(viewGroup.getContext());
        frameLayout.setLayoutParams(new FrameLayout.LayoutParams(-1, -2));
        return new e(frameLayout);
    }
}
