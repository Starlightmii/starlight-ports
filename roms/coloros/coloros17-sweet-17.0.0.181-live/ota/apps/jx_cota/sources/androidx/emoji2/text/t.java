package androidx.emoji2.text;

import android.R;
import android.content.Context;
import android.graphics.Typeface;
import android.view.ActionMode;
import android.view.Menu;
import android.view.MenuItem;
import androidx.appcompat.view.menu.MenuBuilder;
import androidx.appcompat.view.menu.MenuItemWrapperICS;
import androidx.appcompat.view.menu.MenuWrapperICS;
import androidx.viewpager2.widget.ViewPager2;
import com.coui.appcompat.viewpager.COUIViewPager2;
import i0.o0;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.HashSet;

/* JADX INFO: loaded from: classes.dex */
public final class t implements g.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1412a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Object f1413b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Object f1414c;
    public Object d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Object f1415e;

    public /* synthetic */ t(Object obj, Object obj2, Object obj3, Object obj4, int i7) {
        this.f1412a = i7;
        this.f1413b = obj;
        this.f1414c = obj2;
        this.d = obj3;
        this.f1415e = obj4;
    }

    public void a(Object obj, ArrayList arrayList, HashSet hashSet) {
        if (arrayList.contains(obj)) {
            return;
        }
        if (hashSet.contains(obj)) {
            throw new RuntimeException("This graph contains cyclic dependencies");
        }
        hashSet.add(obj);
        ArrayList arrayList2 = (ArrayList) ((l.l) this.f1414c).getOrDefault(obj, null);
        if (arrayList2 != null) {
            int size = arrayList2.size();
            for (int i7 = 0; i7 < size; i7++) {
                a(arrayList2.get(i7), arrayList, hashSet);
            }
        }
        hashSet.remove(obj);
        arrayList.add(obj);
    }

    public g.f b(g.b bVar) {
        ArrayList arrayList = (ArrayList) this.d;
        int size = arrayList.size();
        for (int i7 = 0; i7 < size; i7++) {
            g.f fVar = (g.f) arrayList.get(i7);
            if (fVar != null && fVar.f5801b == bVar) {
                return fVar;
            }
        }
        g.f fVar2 = new g.f((Context) this.f1414c, bVar);
        arrayList.add(fVar2);
        return fVar2;
    }

    public boolean c(g.b bVar, MenuItem menuItem) {
        return ((ActionMode.Callback) this.f1413b).onActionItemClicked(b(bVar), new MenuItemWrapperICS((Context) this.f1414c, (c0.b) menuItem));
    }

    public boolean d(g.b bVar, MenuBuilder menuBuilder) {
        g.f fVarB = b(bVar);
        l.l lVar = (l.l) this.f1415e;
        Menu menuWrapperICS = (Menu) lVar.getOrDefault(menuBuilder, null);
        if (menuWrapperICS == null) {
            menuWrapperICS = new MenuWrapperICS((Context) this.f1414c, menuBuilder);
            lVar.put(menuBuilder, menuWrapperICS);
        }
        return ((ActionMode.Callback) this.f1413b).onCreateActionMode(fVarB, menuWrapperICS);
    }

    public void e() {
        int itemCount;
        int itemCount2;
        switch (this.f1412a) {
            case 1:
                ViewPager2 viewPager2 = (ViewPager2) this.f1415e;
                int i7 = R.id.accessibilityActionPageLeft;
                o0.g(viewPager2, R.id.accessibilityActionPageLeft);
                o0.h(viewPager2, R.id.accessibilityActionPageRight);
                o0.e(viewPager2, 0);
                o0.h(viewPager2, R.id.accessibilityActionPageUp);
                o0.e(viewPager2, 0);
                o0.h(viewPager2, R.id.accessibilityActionPageDown);
                o0.e(viewPager2, 0);
                if (viewPager2.getAdapter() != null && (itemCount = viewPager2.getAdapter().getItemCount()) != 0 && viewPager2.f2281r) {
                    int orientation = viewPager2.getOrientation();
                    com.coui.appcompat.progressbar.q qVar = (com.coui.appcompat.progressbar.q) this.f1414c;
                    y8.c cVar = (y8.c) this.f1413b;
                    if (orientation != 0) {
                        if (viewPager2.d < itemCount - 1) {
                            o0.i(viewPager2, new j0.b(R.id.accessibilityActionPageDown), cVar);
                        }
                        if (viewPager2.d > 0) {
                            o0.i(viewPager2, new j0.b(R.id.accessibilityActionPageUp), qVar);
                        }
                    } else {
                        boolean z10 = viewPager2.f2271g.E() == 1;
                        int i10 = z10 ? 16908360 : 16908361;
                        if (z10) {
                            i7 = 16908361;
                        }
                        if (viewPager2.d < itemCount - 1) {
                            o0.i(viewPager2, new j0.b(i10), cVar);
                        }
                        if (viewPager2.d > 0) {
                            o0.i(viewPager2, new j0.b(i7), qVar);
                        }
                    }
                }
                break;
            default:
                COUIViewPager2 cOUIViewPager2 = (COUIViewPager2) this.f1415e;
                int i11 = R.id.accessibilityActionPageLeft;
                o0.g(cOUIViewPager2, R.id.accessibilityActionPageLeft);
                o0.h(cOUIViewPager2, R.id.accessibilityActionPageRight);
                boolean z11 = false;
                o0.e(cOUIViewPager2, 0);
                o0.h(cOUIViewPager2, R.id.accessibilityActionPageUp);
                o0.e(cOUIViewPager2, 0);
                o0.h(cOUIViewPager2, R.id.accessibilityActionPageDown);
                o0.e(cOUIViewPager2, 0);
                if (cOUIViewPager2.getAdapter() != null && (itemCount2 = cOUIViewPager2.getAdapter().getItemCount()) != 0 && cOUIViewPager2.f4101s) {
                    int orientation2 = cOUIViewPager2.getOrientation();
                    n1.d dVar = (n1.d) this.f1414c;
                    n1.c cVar2 = (n1.c) this.f1413b;
                    if (orientation2 != 0) {
                        if (cOUIViewPager2.f4087c < itemCount2 - 1) {
                            o0.i(cOUIViewPager2, new j0.b(R.id.accessibilityActionPageDown), cVar2);
                        }
                        if (cOUIViewPager2.f4087c > 0) {
                            o0.i(cOUIViewPager2, new j0.b(R.id.accessibilityActionPageUp), dVar);
                        }
                    } else {
                        androidx.viewpager2.widget.k kVar = cOUIViewPager2.f4093k;
                        if (kVar != null && kVar.E() == 1) {
                            z11 = true;
                        }
                        int i12 = z11 ? 16908360 : 16908361;
                        if (z11) {
                            i11 = 16908361;
                        }
                        if (cOUIViewPager2.f4087c < itemCount2 - 1) {
                            o0.i(cOUIViewPager2, new j0.b(i12), cVar2);
                        }
                        if (cOUIViewPager2.f4087c > 0) {
                            o0.i(cOUIViewPager2, new j0.b(i11), dVar);
                        }
                    }
                }
                break;
        }
    }

    public t(int i7) {
        this.f1412a = i7;
        switch (i7) {
            case 7:
                this.f1413b = new h0.c(10);
                this.f1414c = new l.l();
                this.d = new ArrayList();
                this.f1415e = new HashSet();
                break;
            default:
                this.f1413b = null;
                this.f1414c = null;
                this.d = null;
                this.f1415e = null;
                break;
        }
    }

    public t(Typeface typeface, r0.b bVar) {
        int i7;
        int i10;
        int i11;
        int i12;
        this.f1412a = 0;
        this.f1415e = typeface;
        this.f1413b = bVar;
        this.d = new s(1024);
        int iA = bVar.a(6);
        if (iA != 0) {
            int i13 = iA + bVar.f6300a;
            i7 = ((ByteBuffer) bVar.d).getInt(((ByteBuffer) bVar.d).getInt(i13) + i13);
        } else {
            i7 = 0;
        }
        this.f1414c = new char[i7 * 2];
        int iA2 = bVar.a(6);
        if (iA2 != 0) {
            int i14 = iA2 + bVar.f6300a;
            i10 = ((ByteBuffer) bVar.d).getInt(((ByteBuffer) bVar.d).getInt(i14) + i14);
        } else {
            i10 = 0;
        }
        for (int i15 = 0; i15 < i10; i15++) {
            w wVar = new w(this, i15);
            r0.a aVarB = wVar.b();
            int iA3 = aVarB.a(4);
            Character.toChars(iA3 != 0 ? ((ByteBuffer) aVarB.d).getInt(iA3 + aVarB.f6300a) : 0, (char[]) this.f1414c, i15 * 2);
            r0.a aVarB2 = wVar.b();
            int iA4 = aVarB2.a(16);
            if (iA4 != 0) {
                int i16 = iA4 + aVarB2.f6300a;
                i11 = ((ByteBuffer) aVarB2.d).getInt(((ByteBuffer) aVarB2.d).getInt(i16) + i16);
            } else {
                i11 = 0;
            }
            x1.d.c("invalid metadata codepoint length", i11 > 0);
            r0.a aVarB3 = wVar.b();
            int iA5 = aVarB3.a(16);
            if (iA5 != 0) {
                int i17 = iA5 + aVarB3.f6300a;
                i12 = ((ByteBuffer) aVarB3.d).getInt(((ByteBuffer) aVarB3.d).getInt(i17) + i17);
            } else {
                i12 = 0;
            }
            ((s) this.d).a(wVar, 0, i12 - 1);
        }
    }

    public t(Context context, ActionMode.Callback callback) {
        this.f1412a = 4;
        this.f1414c = context;
        this.f1413b = callback;
        this.d = new ArrayList();
        this.f1415e = new l.l();
    }

    public t(ViewPager2 viewPager2) {
        this.f1412a = 1;
        this.f1415e = viewPager2;
        this.f1413b = new y8.c(2, this);
        this.f1414c = new com.coui.appcompat.progressbar.q(3, this);
    }

    public t(COUIViewPager2 cOUIViewPager2) {
        this.f1412a = 2;
        this.f1415e = cOUIViewPager2;
        this.f1413b = new n1.c(4, this);
        this.f1414c = new n1.d(5, this);
    }
}
