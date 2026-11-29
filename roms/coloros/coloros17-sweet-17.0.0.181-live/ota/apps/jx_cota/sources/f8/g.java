package f8;

import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.recyclerview.widget.b1;
import androidx.recyclerview.widget.p0;
import androidx.recyclerview.widget.s1;
import com.bumptech.glide.j;
import com.bumptech.glide.l;
import com.coui.appcompat.checkbox.COUICheckBox;
import com.coui.appcompat.textview.COUITextView;
import com.oplus.cota.R;
import com.oplus.cota.main.activity.GuideActivity;
import g3.m;
import g3.t;
import g3.x;
import java.io.File;
import java.util.ArrayList;
import java.util.Locale;
import s3.o;

/* JADX INFO: loaded from: classes.dex */
public final class g extends p0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final GuideActivity f5753a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ArrayList f5754b;

    public g(GuideActivity guideActivity, ArrayList arrayList) {
        ka.i.e(arrayList, "data");
        this.f5753a = guideActivity;
        this.f5754b = arrayList;
    }

    @Override // androidx.recyclerview.widget.p0
    public final int getItemCount() {
        return this.f5754b.size();
    }

    @Override // androidx.recyclerview.widget.p0
    public final void onBindViewHolder(s1 s1Var, int i7) {
        o3.a aVarG;
        p3.d bVar;
        i iVar = (i) s1Var;
        ka.i.e(iVar, "holder");
        iVar.itemView.getLayoutParams().height = -2;
        ArrayList arrayList = this.f5754b;
        COUITextView cOUITextView = iVar.f5765c;
        GuideActivity guideActivity = this.f5753a;
        if (cOUITextView != null) {
            d dVar = (d) arrayList.get(i7);
            Locale locale = guideActivity.getResources().getConfiguration().getLocales().get(0);
            ka.i.d(locale, "get(...)");
            cOUITextView.setText(dVar.c(locale));
        }
        ImageView imageView = iVar.f5763a;
        if (imageView != null) {
            s3.g.c(guideActivity, "You cannot start a load on a not yet attached View or a Fragment where getActivity() returns null (which usually occurs when getActivity() is called before the Fragment is attached or after the Fragment is destroyed).");
            l lVarB = com.bumptech.glide.b.a(guideActivity).f2899e.b(guideActivity);
            lVarB.getClass();
            j jVar = (j) new j(lVarB.f2940a, lVarB, lVarB.f2941b).a(l.f2939k).v(new File(a0.c.q(new StringBuilder("/data/cota/"), ((d) arrayList.get(i7)).f5736f, ".png"))).o(new x(guideActivity.getResources().getDimensionPixelSize(R.dimen.dimen_8dp)), true);
            jVar.getClass();
            o.a();
            if (!o3.a.f(jVar.f7533a, 2048) && imageView.getScaleType() != null) {
                switch (com.bumptech.glide.i.f2924a[imageView.getScaleType().ordinal()]) {
                    case 1:
                        aVarG = jVar.clone().g(m.d, new g3.h());
                        break;
                    case 2:
                        aVarG = jVar.clone().g(m.f6022c, new g3.i());
                        aVarG.f7544n = true;
                        break;
                    case 3:
                    case 4:
                    case 5:
                        aVarG = jVar.clone().g(m.f6021b, new t());
                        aVarG.f7544n = true;
                        break;
                    case 6:
                        aVarG = jVar.clone().g(m.f6022c, new g3.i());
                        aVarG.f7544n = true;
                        break;
                    default:
                        aVarG = jVar;
                        break;
                }
            } else {
                aVarG = jVar;
            }
            jVar.f2929s.f2906c.getClass();
            Class cls = jVar.f2928r;
            if (Bitmap.class.equals(cls)) {
                bVar = new p3.b(imageView, 0);
            } else {
                if (!Drawable.class.isAssignableFrom(cls)) {
                    throw new IllegalArgumentException("Unhandled class: " + cls + ", try .as*(Class).transcode(ResourceTranscoder)");
                }
                bVar = new p3.b(imageView, 1);
            }
            jVar.u(bVar, aVarG);
        }
        COUICheckBox cOUICheckBox = iVar.d;
        if (cOUICheckBox != null) {
            cOUICheckBox.setState(((d) arrayList.get(i7)).f5748s ? 2 : 0);
        }
        if (cOUICheckBox != null) {
            cOUICheckBox.setOnClickListener(new f(this, i7, iVar));
        }
        int size = arrayList.size() - 1;
        ImageView imageView2 = iVar.f5764b;
        if (i7 == size) {
            if (imageView2 != null) {
                imageView2.setVisibility(8);
            }
            ViewGroup.LayoutParams layoutParams = iVar.itemView.getLayoutParams();
            ka.i.c(layoutParams, "null cannot be cast to non-null type androidx.recyclerview.widget.RecyclerView.LayoutParams");
            ((ViewGroup.MarginLayoutParams) ((b1) layoutParams)).bottomMargin = guideActivity.getResources().getDimensionPixelSize(R.dimen.dimen_16dp);
            return;
        }
        if (imageView2 != null) {
            imageView2.setVisibility(0);
        }
        ViewGroup.LayoutParams layoutParams2 = iVar.itemView.getLayoutParams();
        ka.i.c(layoutParams2, "null cannot be cast to non-null type androidx.recyclerview.widget.RecyclerView.LayoutParams");
        ((ViewGroup.MarginLayoutParams) ((b1) layoutParams2)).bottomMargin = 0;
    }

    @Override // androidx.recyclerview.widget.p0
    public final s1 onCreateViewHolder(ViewGroup viewGroup, int i7) {
        ka.i.e(viewGroup, "parent");
        View viewInflate = LayoutInflater.from(this.f5753a).inflate(R.layout.recommended_item, viewGroup, false);
        ka.i.b(viewInflate);
        i iVar = new i(viewInflate);
        iVar.f5763a = (ImageView) viewInflate.findViewById(R.id.recommended_item_icon);
        iVar.f5765c = (COUITextView) viewInflate.findViewById(R.id.recommended_item_name);
        iVar.d = (COUICheckBox) viewInflate.findViewById(R.id.recommended_item_choose);
        iVar.f5764b = (ImageView) viewInflate.findViewById(R.id.recommended_item_driver);
        return iVar;
    }
}
