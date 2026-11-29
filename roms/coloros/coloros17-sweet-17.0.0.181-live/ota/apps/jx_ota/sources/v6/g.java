package v6;

import android.content.res.TypedArray;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.t0;
import androidx.recyclerview.widget.w1;
import com.google.android.setupcompat.partnerconfig.PartnerConfig;
import com.google.android.setupdesign.R$styleable;

/* JADX INFO: loaded from: classes.dex */
public final class g extends t0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f13373a;

    public g(boolean z10) {
        this.f13373a = z10;
        throw null;
    }

    @Override // androidx.recyclerview.widget.t0
    public final int getItemCount() {
        throw null;
    }

    @Override // androidx.recyclerview.widget.t0
    public final long getItemId(int i9) {
        throw null;
    }

    @Override // androidx.recyclerview.widget.t0
    public final int getItemViewType(int i9) {
        throw null;
    }

    @Override // androidx.recyclerview.widget.t0
    public final void onBindViewHolder(w1 w1Var, int i9) {
        throw null;
    }

    @Override // androidx.recyclerview.widget.t0
    public final w1 onCreateViewHolder(ViewGroup viewGroup, int i9) {
        Drawable background;
        View viewInflate = LayoutInflater.from(viewGroup.getContext()).inflate(i9, viewGroup, false);
        d dVar = new d(viewInflate);
        if (!"noBackground".equals(viewInflate.getTag())) {
            TypedArray typedArrayObtainStyledAttributes = viewGroup.getContext().obtainStyledAttributes(R$styleable.SudRecyclerItemAdapter);
            Drawable drawable = typedArrayObtainStyledAttributes.getDrawable(R$styleable.SudRecyclerItemAdapter_android_selectableItemBackground);
            if (drawable == null) {
                drawable = typedArrayObtainStyledAttributes.getDrawable(R$styleable.SudRecyclerItemAdapter_selectableItemBackground);
                background = null;
            } else {
                background = viewInflate.getBackground();
                if (background == null) {
                    background = this.f13373a ? new ColorDrawable(com.google.android.setupcompat.partnerconfig.a.a(viewInflate.getContext()).c(viewInflate.getContext(), PartnerConfig.CONFIG_LAYOUT_BACKGROUND_COLOR)) : typedArrayObtainStyledAttributes.getDrawable(R$styleable.SudRecyclerItemAdapter_android_colorBackground);
                }
            }
            if (drawable == null || background == null) {
                Log.e("RecyclerItemAdapter", "Cannot resolve required attributes. selectableItemBackground=" + drawable + " background=" + background);
            } else {
                viewInflate.setBackgroundDrawable(new f(new Drawable[]{background, drawable}));
            }
            typedArrayObtainStyledAttributes.recycle();
        }
        viewInflate.setOnClickListener(new e(this, dVar));
        return dVar;
    }
}
