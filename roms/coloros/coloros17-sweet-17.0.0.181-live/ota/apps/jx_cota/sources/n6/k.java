package n6;

import android.graphics.Rect;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.ImageView;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.recyclerview.widget.p0;
import androidx.recyclerview.widget.s1;
import com.coui.appcompat.poplist.COUITouchRecyclerView;
import java.lang.ref.WeakReference;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class k implements ViewTreeObserver.OnPreDrawListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f7282a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f7283b;

    public /* synthetic */ k(int i7, Object obj) {
        this.f7282a = i7;
        this.f7283b = obj;
    }

    @Override // android.view.ViewTreeObserver.OnPreDrawListener
    public final boolean onPreDraw() throws Throwable {
        int i7 = 0;
        Object obj = this.f7283b;
        switch (this.f7282a) {
            case 0:
                o oVar = (o) obj;
                float rotation = oVar.f7308v.getRotation();
                if (oVar.f7301o != rotation) {
                    oVar.f7301o = rotation;
                    oVar.q();
                }
                break;
            case 1:
                if (Log.isLoggable("ViewTarget", 2)) {
                    Log.v("ViewTarget", "OnGlobalLayoutListener called attachStateListener=" + this);
                }
                p3.e eVar = (p3.e) ((WeakReference) obj).get();
                if (eVar != null) {
                    ArrayList arrayList = eVar.f8128b;
                    if (!arrayList.isEmpty()) {
                        ImageView imageView = eVar.f8127a;
                        int paddingRight = imageView.getPaddingRight() + imageView.getPaddingLeft();
                        ViewGroup.LayoutParams layoutParams = imageView.getLayoutParams();
                        int iA = eVar.a(imageView.getWidth(), layoutParams != null ? layoutParams.width : 0, paddingRight);
                        int paddingBottom = imageView.getPaddingBottom() + imageView.getPaddingTop();
                        ViewGroup.LayoutParams layoutParams2 = imageView.getLayoutParams();
                        int iA2 = eVar.a(imageView.getHeight(), layoutParams2 != null ? layoutParams2.height : 0, paddingBottom);
                        if ((iA > 0 || iA == Integer.MIN_VALUE) && (iA2 > 0 || iA2 == Integer.MIN_VALUE)) {
                            ArrayList arrayList2 = new ArrayList(arrayList);
                            int size = arrayList2.size();
                            while (i7 < size) {
                                Object obj2 = arrayList2.get(i7);
                                i7++;
                                ((o3.f) ((p3.c) obj2)).m(iA, iA2);
                            }
                            ViewTreeObserver viewTreeObserver = imageView.getViewTreeObserver();
                            if (viewTreeObserver.isAlive()) {
                                viewTreeObserver.removeOnPreDrawListener(eVar.f8129c);
                            }
                            eVar.f8129c = null;
                            arrayList.clear();
                        }
                    }
                }
                break;
            case 2:
                ((CoordinatorLayout) obj).v(0);
                break;
            default:
                COUITouchRecyclerView cOUITouchRecyclerView = (COUITouchRecyclerView) obj;
                if (cOUITouchRecyclerView.isAttachedToWindow()) {
                    int i10 = cOUITouchRecyclerView.J;
                    if (i10 == -1) {
                        cOUITouchRecyclerView.C();
                    } else {
                        p0 adapter = cOUITouchRecyclerView.getAdapter();
                        int itemCount = adapter != null ? adapter.getItemCount() : 0;
                        for (int iMax = Math.max(0, i10); iMax < itemCount; iMax++) {
                            s1 s1VarFindViewHolderForAdapterPosition = cOUITouchRecyclerView.findViewHolderForAdapterPosition(iMax);
                            if (s1VarFindViewHolderForAdapterPosition != null) {
                                View view = s1VarFindViewHolderForAdapterPosition.itemView;
                                if (cOUITouchRecyclerView.v(view, iMax)) {
                                    Rect rect = cOUITouchRecyclerView.f3446m;
                                    float[] fArr = cOUITouchRecyclerView.f3436a;
                                    if (cOUITouchRecyclerView.y(view, iMax, rect, fArr)) {
                                        cOUITouchRecyclerView.f3453t = false;
                                        cOUITouchRecyclerView.f3456w = view;
                                        cOUITouchRecyclerView.f3459z = iMax;
                                        cOUITouchRecyclerView.B(rect, fArr[0]);
                                        cOUITouchRecyclerView.C();
                                        cOUITouchRecyclerView.J = -1;
                                        w7.e eVar2 = cOUITouchRecyclerView.K;
                                        cOUITouchRecyclerView.K = null;
                                        cOUITouchRecyclerView.invalidate();
                                        if (eVar2 != null) {
                                            eVar2.run();
                                        }
                                        break;
                                    }
                                } else {
                                    continue;
                                }
                            }
                        }
                    }
                } else {
                    boolean z10 = COUITouchRecyclerView.L;
                    cOUITouchRecyclerView.C();
                    cOUITouchRecyclerView.J = -1;
                    cOUITouchRecyclerView.K = null;
                }
                break;
        }
        return true;
    }

    public k(p3.e eVar) {
        this.f7282a = 1;
        this.f7283b = new WeakReference(eVar);
    }
}
