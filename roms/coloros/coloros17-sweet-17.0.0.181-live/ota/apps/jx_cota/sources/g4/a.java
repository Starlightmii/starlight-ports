package g4;

import android.view.View;
import android.view.ViewGroup;
import com.coui.appcompat.behavior.SecondToolbarBehavior;
import com.coui.appcompat.behavior.StatementBehavior;
import v.b;

/* JADX INFO: loaded from: classes.dex */
public final class a implements View.OnScrollChangeListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f6054a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ b f6055b;

    public /* synthetic */ a(b bVar, int i7) {
        this.f6054a = i7;
        this.f6055b = bVar;
    }

    @Override // android.view.View.OnScrollChangeListener
    public final void onScrollChange(View view, int i7, int i10, int i11, int i12) {
        switch (this.f6054a) {
            case 0:
                ((SecondToolbarBehavior) this.f6055b).a();
                break;
            default:
                StatementBehavior statementBehavior = (StatementBehavior) this.f6055b;
                statementBehavior.d = null;
                View view2 = statementBehavior.f3013c;
                if (view2 instanceof ViewGroup) {
                    ViewGroup viewGroup = (ViewGroup) view2;
                    if (viewGroup.getChildCount() > 0) {
                        for (int i13 = 0; i13 < viewGroup.getChildCount(); i13++) {
                            if (viewGroup.getChildAt(i13).getVisibility() == 0) {
                                statementBehavior.d = viewGroup.getChildAt(i13);
                            }
                        }
                    }
                }
                if (statementBehavior.d == null) {
                    statementBehavior.d = statementBehavior.f3013c;
                }
                View view3 = statementBehavior.d;
                int[] iArr = statementBehavior.f3016g;
                view3.getLocationOnScreen(iArr);
                int i14 = iArr[1];
                statementBehavior.f3014e = i14;
                statementBehavior.f3015f = 0;
                if (i14 < statementBehavior.f3019k) {
                    statementBehavior.f3015f = statementBehavior.f3020l;
                } else {
                    int i15 = statementBehavior.j;
                    if (i14 > i15) {
                        statementBehavior.f3015f = 0;
                    } else {
                        statementBehavior.f3015f = i15 - i14;
                    }
                }
                int i16 = statementBehavior.f3015f;
                if (statementBehavior.f3024p <= 1.0f) {
                    float fAbs = Math.abs(i16) / statementBehavior.f3020l;
                    statementBehavior.f3024p = fAbs;
                    statementBehavior.f3012b.setAlpha(fAbs);
                }
                int i17 = statementBehavior.f3014e;
                if (i17 < statementBehavior.f3021m) {
                    statementBehavior.f3015f = statementBehavior.f3023o;
                } else {
                    int i18 = statementBehavior.f3022n;
                    if (i17 > i18) {
                        statementBehavior.f3015f = 0;
                    } else {
                        statementBehavior.f3015f = i18 - i17;
                    }
                }
                float fAbs2 = Math.abs(statementBehavior.f3015f) / statementBehavior.f3023o;
                ViewGroup.LayoutParams layoutParams = statementBehavior.f3017h;
                layoutParams.width = (int) (statementBehavior.f3011a - ((1.0f - fAbs2) * statementBehavior.f3018i));
                statementBehavior.f3012b.setLayoutParams(layoutParams);
                break;
        }
    }
}
