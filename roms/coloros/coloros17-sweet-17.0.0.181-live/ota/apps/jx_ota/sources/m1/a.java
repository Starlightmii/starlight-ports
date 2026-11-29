package m1;

import android.view.View;
import android.view.ViewGroup;
import com.coui.appcompat.behavior.SecondToolbarBehavior;
import com.coui.appcompat.behavior.StatementBehavior;
import p.b;

/* JADX INFO: loaded from: classes.dex */
public final class a implements View.OnScrollChangeListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f11518a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ b f11519b;

    public /* synthetic */ a(b bVar, int i9) {
        this.f11518a = i9;
        this.f11519b = bVar;
    }

    @Override // android.view.View.OnScrollChangeListener
    public final void onScrollChange(View view, int i9, int i10, int i11, int i12) {
        switch (this.f11518a) {
            case 0:
                ((SecondToolbarBehavior) this.f11519b).a();
                break;
            case 1:
                StatementBehavior statementBehavior = (StatementBehavior) this.f11519b;
                statementBehavior.d = null;
                View view2 = statementBehavior.c;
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
                    statementBehavior.d = statementBehavior.c;
                }
                View view3 = statementBehavior.d;
                int[] iArr = statementBehavior.f3331g;
                view3.getLocationOnScreen(iArr);
                int i14 = iArr[1];
                statementBehavior.f3329e = i14;
                statementBehavior.f3330f = 0;
                if (i14 < statementBehavior.f3335k) {
                    statementBehavior.f3330f = statementBehavior.f3336l;
                } else {
                    int i15 = statementBehavior.f3334j;
                    if (i14 > i15) {
                        statementBehavior.f3330f = 0;
                    } else {
                        statementBehavior.f3330f = i15 - i14;
                    }
                }
                int i16 = statementBehavior.f3330f;
                if (statementBehavior.f3340p <= 1.0f) {
                    float fAbs = Math.abs(i16) / statementBehavior.f3336l;
                    statementBehavior.f3340p = fAbs;
                    statementBehavior.f3328b.setAlpha(fAbs);
                }
                int i17 = statementBehavior.f3329e;
                if (i17 < statementBehavior.f3337m) {
                    statementBehavior.f3330f = statementBehavior.f3339o;
                } else {
                    int i18 = statementBehavior.f3338n;
                    if (i17 > i18) {
                        statementBehavior.f3330f = 0;
                    } else {
                        statementBehavior.f3330f = i18 - i17;
                    }
                }
                float fAbs2 = Math.abs(statementBehavior.f3330f) / statementBehavior.f3339o;
                ViewGroup.LayoutParams layoutParams = statementBehavior.f3332h;
                layoutParams.width = (int) (statementBehavior.f3327a - ((1.0f - fAbs2) * statementBehavior.f3333i));
                statementBehavior.f3328b.setLayoutParams(layoutParams);
                break;
            default:
                ((com.oplus.otaui.view.SecondToolbarBehavior) this.f11519b).a();
                break;
        }
    }
}
