package sa;

import ja.p;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import kotlinx.coroutines.internal.r;
import ta.m0;

/* JADX INFO: loaded from: classes.dex */
public final class n extends ka.j implements p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f9111a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f9112b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ n(int i7, Object obj) {
        super(2);
        this.f9111a = i7;
        this.f9112b = obj;
    }

    /* JADX WARN: Code duplicated, block: B:102:0x014b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:103:0x0159 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:82:0x0155 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:83:0x0157 A[LOOP:3: B:72:0x0128->B:83:0x0157, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:84:0x0159  */
    @Override // ja.p
    public final Object invoke(Object obj, Object obj2) {
        Object next;
        String str;
        w9.f fVar;
        String str2;
        boolean z10;
        Object next2;
        switch (this.f9111a) {
            case 0:
                CharSequence charSequence = (CharSequence) obj;
                int iIntValue = ((Number) obj2).intValue();
                ka.i.e(charSequence, "$this$$receiver");
                int iQ = e.Q(charSequence, (char[]) this.f9112b, iIntValue, false);
                if (iQ < 0) {
                    return null;
                }
                return new w9.f(Integer.valueOf(iQ), 1);
            case 1:
                CharSequence charSequence2 = (CharSequence) obj;
                int iIntValue2 = ((Number) obj2).intValue();
                ka.i.e(charSequence2, "$this$$receiver");
                List list = (List) this.f9112b;
                if (list.size() == 1) {
                    int size = list.size();
                    if (size == 0) {
                        throw new NoSuchElementException("List is empty.");
                    }
                    if (size != 1) {
                        throw new IllegalArgumentException("List has more than one element.");
                    }
                    String str3 = (String) list.get(0);
                    int iP = e.P(charSequence2, str3, iIntValue2, 4);
                    if (iP < 0) {
                        fVar = null;
                    } else {
                        fVar = new w9.f(Integer.valueOf(iP), str3);
                    }
                } else {
                    if (iIntValue2 < 0) {
                        iIntValue2 = 0;
                    }
                    pa.h hVar = new pa.h(iIntValue2, charSequence2.length(), 1);
                    boolean z11 = charSequence2 instanceof String;
                    boolean z12 = false;
                    int i7 = hVar.f8307c;
                    int i10 = hVar.f8306b;
                    if (z11) {
                        if ((i7 <= 0 || iIntValue2 > i10) && (i7 >= 0 || i10 > iIntValue2)) {
                            fVar = null;
                        } else {
                            int i11 = iIntValue2;
                            while (true) {
                                Iterator it = list.iterator();
                                while (true) {
                                    if (it.hasNext()) {
                                        next2 = it.next();
                                        String str4 = (String) next2;
                                        z10 = z12;
                                        if (!m.F(0, i11, str4.length(), str4, (String) charSequence2, z10)) {
                                            z12 = z10;
                                        }
                                    } else {
                                        z10 = z12;
                                        next2 = null;
                                    }
                                }
                                String str5 = (String) next2;
                                if (str5 != null) {
                                    fVar = new w9.f(Integer.valueOf(i11), str5);
                                } else if (i11 != i10) {
                                    i11 += i7;
                                    z12 = z10;
                                } else {
                                    fVar = null;
                                }
                            }
                        }
                    } else if ((i7 <= 0 || iIntValue2 > i10) && (i7 >= 0 || i10 > iIntValue2)) {
                        fVar = null;
                    } else {
                        int i12 = iIntValue2;
                        while (true) {
                            Iterator it2 = list.iterator();
                            do {
                                if (it2.hasNext()) {
                                    next = it2.next();
                                    str2 = (String) next;
                                } else {
                                    next = null;
                                }
                                str = (String) next;
                                if (str != null) {
                                    fVar = new w9.f(Integer.valueOf(i12), str);
                                } else if (i12 != i10) {
                                    i12 += i7;
                                } else {
                                    fVar = null;
                                }
                            } while (!e.U(str2, 0, charSequence2, i12, str2.length(), false));
                            str = (String) next;
                            if (str != null) {
                                fVar = new w9.f(Integer.valueOf(i12), str);
                            } else if (i12 != i10) {
                                i12 += i7;
                            } else {
                                fVar = null;
                            }
                        }
                    }
                }
                if (fVar != null) {
                    return new w9.f(fVar.f10207a, Integer.valueOf(((String) fVar.f10208b).length()));
                }
                return null;
            default:
                int iIntValue3 = ((Number) obj).intValue();
                aa.i iVar = (aa.i) obj2;
                aa.j key = iVar.getKey();
                aa.i iVarO = ((xa.e) this.f9112b).f10724b.o(key);
                if (key != ta.p.f9465b) {
                    return Integer.valueOf(iVar != iVarO ? Integer.MIN_VALUE : iIntValue3 + 1);
                }
                m0 m0Var = (m0) iVarO;
                m0 m0Var2 = (m0) iVar;
                while (true) {
                    m0 parent = null;
                    if (m0Var2 == null) {
                        m0Var2 = null;
                    } else if (m0Var2 != m0Var && (m0Var2 instanceof r)) {
                        ta.g gVarT = ((r) m0Var2).t();
                        if (gVarT != null) {
                            parent = gVarT.getParent();
                        }
                        m0Var2 = parent;
                    }
                }
                if (m0Var2 == m0Var) {
                    if (m0Var != null) {
                        iIntValue3++;
                    }
                    return Integer.valueOf(iIntValue3);
                }
                throw new IllegalStateException(("Flow invariant is violated:\n\t\tEmission from another coroutine is detected.\n\t\tChild of " + m0Var2 + ", expected child of " + m0Var + ".\n\t\tFlowCollector is not thread-safe and concurrent emissions are prohibited.\n\t\tTo mitigate this restriction please use 'channelFlow' builder instead of 'flow'").toString());
        }
    }
}
