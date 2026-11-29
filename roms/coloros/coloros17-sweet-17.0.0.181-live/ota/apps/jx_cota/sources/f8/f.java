package f8;

import android.view.View;
import android.widget.AdapterView;
import androidx.recyclerview.widget.p0;
import com.coui.appcompat.button.COUIButton;
import com.coui.appcompat.checkbox.COUICheckBox;
import com.oplus.cota.R;
import com.oplus.cota.main.activity.GuideActivity;
import java.util.ArrayList;
import r8.g0;
import x1.j;
import x4.d0;
import x4.f0;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class f implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f5750a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f5751b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ p0 f5752c;
    public final /* synthetic */ Object d;

    public /* synthetic */ f(g gVar, int i7, i iVar) {
        this.f5752c = gVar;
        this.f5751b = i7;
        this.d = iVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.f5750a) {
            case 0:
                g gVar = (g) this.f5752c;
                ka.i.e(gVar, "this$0");
                i iVar = (i) this.d;
                ka.i.e(iVar, "$holder");
                ArrayList arrayList = gVar.f5754b;
                d dVar = (d) arrayList.get(this.f5751b);
                COUICheckBox cOUICheckBox = iVar.d;
                dVar.f5748s = cOUICheckBox != null && cOUICheckBox.getState() == 2;
                ArrayList arrayList2 = new ArrayList();
                int size = arrayList.size();
                int i7 = 0;
                while (i7 < size) {
                    Object obj = arrayList.get(i7);
                    i7++;
                    if (!((d) obj).f5748s) {
                        arrayList2.add(obj);
                    }
                }
                int size2 = arrayList2.size();
                int size3 = arrayList.size();
                GuideActivity guideActivity = gVar.f5753a;
                if (size2 == size3) {
                    ka.i.c(guideActivity, "null cannot be cast to non-null type com.oplus.cota.main.activity.GuideActivity");
                    COUIButton cOUIButton = (COUIButton) guideActivity.findViewById(R.id.recommended_apps_install_btn);
                    g0.a("RecommendedAppsAdapter", "all recommended apps unselected.");
                    if (cOUIButton != null) {
                        cOUIButton.setEnabled(false);
                    }
                    if (cOUIButton != null) {
                        cOUIButton.setText(R.string.install);
                    }
                } else if (size2 == arrayList.size() - 1) {
                    ka.i.c(guideActivity, "null cannot be cast to non-null type com.oplus.cota.main.activity.GuideActivity");
                    COUIButton cOUIButton2 = (COUIButton) guideActivity.findViewById(R.id.recommended_apps_install_btn);
                    if (cOUIButton2 != null) {
                        cOUIButton2.setDrawableColor(j.e(guideActivity, R.attr.couiColorPrimary, 0));
                    }
                    if (cOUIButton2 != null) {
                        cOUIButton2.setEnabled(true);
                    }
                    if (cOUIButton2 != null) {
                        cOUIButton2.setText(R.string.install);
                    }
                }
                break;
            default:
                AdapterView.OnItemClickListener onItemClickListener = ((d0) this.f5752c).d;
                if (onItemClickListener != null) {
                    f0 f0Var = (f0) this.d;
                    if (f0Var.j) {
                        onItemClickListener.onItemClick(null, view, this.f5751b, f0Var.f10528a);
                    }
                }
                break;
        }
    }

    public /* synthetic */ f(d0 d0Var, f0 f0Var, int i7) {
        this.f5752c = d0Var;
        this.d = f0Var;
        this.f5751b = i7;
    }
}
