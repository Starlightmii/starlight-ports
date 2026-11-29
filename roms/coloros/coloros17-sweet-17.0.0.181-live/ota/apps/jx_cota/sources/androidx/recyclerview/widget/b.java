package androidx.recyclerview.widget;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class b {
    public final n0 d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final h0.c f1855a = new h0.c(30);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ArrayList f1856b = new ArrayList();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ArrayList f1857c = new ArrayList();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f1859f = 0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final y0 f1858e = new y0(2, this);

    public b(n0 n0Var) {
        this.d = n0Var;
    }

    public final boolean a(int i7) {
        ArrayList arrayList = this.f1857c;
        int size = arrayList.size();
        for (int i10 = 0; i10 < size; i10++) {
            a aVar = (a) arrayList.get(i10);
            int i11 = aVar.f1836a;
            if (i11 != 8) {
                if (i11 == 1) {
                    int i12 = aVar.f1837b;
                    int i13 = aVar.d + i12;
                    while (i12 < i13) {
                        if (f(i12, i10 + 1) == i7) {
                            return true;
                        }
                        i12++;
                    }
                } else {
                    continue;
                }
            } else {
                if (f(aVar.d, i10 + 1) == i7) {
                    return true;
                }
            }
        }
        return false;
    }

    public final void b() {
        ArrayList arrayList = this.f1857c;
        int size = arrayList.size();
        for (int i7 = 0; i7 < size; i7++) {
            this.d.a((a) arrayList.get(i7));
        }
        k(arrayList);
        this.f1859f = 0;
    }

    public final void c() {
        b();
        ArrayList arrayList = this.f1856b;
        int size = arrayList.size();
        for (int i7 = 0; i7 < size; i7++) {
            a aVar = (a) arrayList.get(i7);
            int i10 = aVar.f1836a;
            n0 n0Var = this.d;
            if (i10 == 1) {
                n0Var.a(aVar);
                int i11 = aVar.f1837b;
                int i12 = aVar.d;
                RecyclerView recyclerView = n0Var.f1993a;
                recyclerView.offsetPositionRecordsForInsert(i11, i12);
                recyclerView.mItemsAddedOrRemoved = true;
            } else if (i10 == 2) {
                n0Var.a(aVar);
                int i13 = aVar.f1837b;
                int i14 = aVar.d;
                RecyclerView recyclerView2 = n0Var.f1993a;
                recyclerView2.offsetPositionRecordsForRemove(i13, i14, true);
                recyclerView2.mItemsAddedOrRemoved = true;
                recyclerView2.mState.f2021c += i14;
            } else if (i10 == 4) {
                n0Var.a(aVar);
                int i15 = aVar.f1837b;
                int i16 = aVar.d;
                Object obj = aVar.f1838c;
                RecyclerView recyclerView3 = n0Var.f1993a;
                recyclerView3.viewRangeUpdate(i15, i16, obj);
                recyclerView3.mItemsChanged = true;
            } else if (i10 == 8) {
                n0Var.a(aVar);
                int i17 = aVar.f1837b;
                int i18 = aVar.d;
                RecyclerView recyclerView4 = n0Var.f1993a;
                recyclerView4.offsetPositionRecordsForMove(i17, i18);
                recyclerView4.mItemsAddedOrRemoved = true;
            }
        }
        k(arrayList);
        this.f1859f = 0;
    }

    public final void d(a aVar) {
        int i7;
        int i10 = aVar.f1836a;
        if (i10 == 1 || i10 == 8) {
            throw new IllegalArgumentException("should not dispatch add or move for pre layout");
        }
        int iL = l(aVar.f1837b, i10);
        int i11 = aVar.f1837b;
        int i12 = aVar.f1836a;
        if (i12 == 2) {
            i7 = 0;
        } else {
            if (i12 != 4) {
                throw new IllegalArgumentException("op should be remove or update." + aVar);
            }
            i7 = 1;
        }
        int i13 = 1;
        for (int i14 = 1; i14 < aVar.d; i14++) {
            int iL2 = l((i7 * i14) + aVar.f1837b, aVar.f1836a);
            int i15 = aVar.f1836a;
            if (i15 == 2 ? iL2 != iL : !(i15 == 4 && iL2 == iL + 1)) {
                a aVarH = h(aVar.f1838c, i15, iL, i13);
                e(aVarH, i11);
                aVarH.f1838c = null;
                this.f1855a.c(aVarH);
                if (aVar.f1836a == 4) {
                    i11 += i13;
                }
                i13 = 1;
                iL = iL2;
            } else {
                i13++;
            }
        }
        Object obj = aVar.f1838c;
        aVar.f1838c = null;
        this.f1855a.c(aVar);
        if (i13 > 0) {
            a aVarH2 = h(obj, aVar.f1836a, iL, i13);
            e(aVarH2, i11);
            aVarH2.f1838c = null;
            this.f1855a.c(aVarH2);
        }
    }

    public final void e(a aVar, int i7) {
        n0 n0Var = this.d;
        n0Var.a(aVar);
        int i10 = aVar.f1836a;
        RecyclerView recyclerView = n0Var.f1993a;
        if (i10 != 2) {
            if (i10 != 4) {
                throw new IllegalArgumentException("only remove and update ops can be dispatched in first pass");
            }
            recyclerView.viewRangeUpdate(i7, aVar.d, aVar.f1838c);
            recyclerView.mItemsChanged = true;
            return;
        }
        int i11 = aVar.d;
        recyclerView.offsetPositionRecordsForRemove(i7, i11, true);
        recyclerView.mItemsAddedOrRemoved = true;
        recyclerView.mState.f2021c += i11;
    }

    public final int f(int i7, int i10) {
        ArrayList arrayList = this.f1857c;
        int size = arrayList.size();
        while (i10 < size) {
            a aVar = (a) arrayList.get(i10);
            int i11 = aVar.f1836a;
            if (i11 == 8) {
                int i12 = aVar.f1837b;
                if (i12 == i7) {
                    i7 = aVar.d;
                } else {
                    if (i12 < i7) {
                        i7--;
                    }
                    if (aVar.d <= i7) {
                        i7++;
                    }
                }
            } else {
                int i13 = aVar.f1837b;
                if (i13 > i7) {
                    continue;
                } else if (i11 == 2) {
                    int i14 = aVar.d;
                    if (i7 < i13 + i14) {
                        return -1;
                    }
                    i7 -= i14;
                } else if (i11 == 1) {
                    i7 += aVar.d;
                }
            }
            i10++;
        }
        return i7;
    }

    public final boolean g() {
        return this.f1856b.size() > 0;
    }

    public final a h(Object obj, int i7, int i10, int i11) {
        a aVar = (a) this.f1855a.a();
        if (aVar != null) {
            aVar.f1836a = i7;
            aVar.f1837b = i10;
            aVar.d = i11;
            aVar.f1838c = obj;
            return aVar;
        }
        a aVar2 = new a();
        aVar2.f1836a = i7;
        aVar2.f1837b = i10;
        aVar2.d = i11;
        aVar2.f1838c = obj;
        return aVar2;
    }

    public final void i(a aVar) {
        this.f1857c.add(aVar);
        int i7 = aVar.f1836a;
        n0 n0Var = this.d;
        if (i7 == 1) {
            int i10 = aVar.f1837b;
            int i11 = aVar.d;
            RecyclerView recyclerView = n0Var.f1993a;
            recyclerView.offsetPositionRecordsForInsert(i10, i11);
            recyclerView.mItemsAddedOrRemoved = true;
            return;
        }
        if (i7 == 2) {
            int i12 = aVar.f1837b;
            int i13 = aVar.d;
            RecyclerView recyclerView2 = n0Var.f1993a;
            recyclerView2.offsetPositionRecordsForRemove(i12, i13, false);
            recyclerView2.mItemsAddedOrRemoved = true;
            return;
        }
        if (i7 == 4) {
            int i14 = aVar.f1837b;
            int i15 = aVar.d;
            Object obj = aVar.f1838c;
            RecyclerView recyclerView3 = n0Var.f1993a;
            recyclerView3.viewRangeUpdate(i14, i15, obj);
            recyclerView3.mItemsChanged = true;
            return;
        }
        if (i7 != 8) {
            throw new IllegalArgumentException("Unknown update op type for " + aVar);
        }
        int i16 = aVar.f1837b;
        int i17 = aVar.d;
        RecyclerView recyclerView4 = n0Var.f1993a;
        recyclerView4.offsetPositionRecordsForMove(i16, i17);
        recyclerView4.mItemsAddedOrRemoved = true;
    }

    /* JADX WARN: Code duplicated, block: B:101:0x0185  */
    /* JADX WARN: Code duplicated, block: B:104:0x0193  */
    /* JADX WARN: Code duplicated, block: B:105:0x0197  */
    /* JADX WARN: Code duplicated, block: B:138:0x020a  */
    /* JADX WARN: Code duplicated, block: B:164:0x0277  */
    /* JADX WARN: Code duplicated, block: B:197:0x00a4 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:198:0x012b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:201:0x0119 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:202:0x019c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:211:0x0009 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:215:0x0009 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:30:0x006b  */
    /* JADX WARN: Code duplicated, block: B:31:0x0070  */
    /* JADX WARN: Code duplicated, block: B:33:0x0075  */
    /* JADX WARN: Code duplicated, block: B:37:0x008c  */
    /* JADX WARN: Code duplicated, block: B:38:0x0090  */
    /* JADX WARN: Code duplicated, block: B:40:0x009f  */
    /* JADX WARN: Code duplicated, block: B:76:0x012d  */
    /* JADX WARN: Code duplicated, block: B:77:0x012f  */
    /* JADX WARN: Code duplicated, block: B:79:0x0135  */
    /* JADX WARN: Code duplicated, block: B:82:0x0140  */
    /* JADX WARN: Code duplicated, block: B:85:0x014b  */
    /* JADX WARN: Code duplicated, block: B:88:0x0156  */
    /* JADX WARN: Code duplicated, block: B:89:0x015c  */
    /* JADX WARN: Code duplicated, block: B:90:0x015e  */
    /* JADX WARN: Code duplicated, block: B:92:0x0164  */
    /* JADX WARN: Code duplicated, block: B:95:0x016f  */
    /* JADX WARN: Code duplicated, block: B:98:0x017a  */
    public final void j() {
        byte b10;
        int i7;
        Object obj;
        int i10;
        Object obj2;
        int i11;
        boolean z10;
        byte b11;
        a aVarH;
        int i12;
        int i13;
        int i14;
        a aVarH2;
        boolean z11;
        boolean z12;
        a aVarH3;
        int i15;
        int i16;
        int i17;
        int i18;
        int i19;
        int i20;
        int i21;
        int i22;
        ArrayList arrayList = this.f1856b;
        y0 y0Var = this.f1858e;
        y0Var.getClass();
        while (true) {
            int size = arrayList.size() - 1;
            boolean z13 = false;
            while (true) {
                b10 = -1;
                i7 = 8;
                if (size < 0) {
                    size = -1;
                    break;
                }
                if (((a) arrayList.get(size)).f1836a != 8) {
                    z13 = true;
                } else if (z13) {
                    break;
                }
                size--;
            }
            obj = null;
            i10 = 2;
            if (size == -1) {
                break;
            }
            int i23 = size + 1;
            a aVar = (a) arrayList.get(size);
            a aVar2 = (a) arrayList.get(i23);
            int i24 = aVar2.f1836a;
            if (i24 != 1) {
                b bVar = (b) y0Var.f2097b;
                if (i24 == 2) {
                    int i25 = aVar.f1837b;
                    int i26 = aVar.d;
                    if (i25 < i26) {
                        z12 = aVar2.f1837b == i25 && aVar2.d == i26 - i25;
                        z11 = false;
                    } else if (aVar2.f1837b == i26 + 1 && aVar2.d == i25 - i26) {
                        z12 = true;
                        z11 = true;
                    } else {
                        z11 = true;
                        z12 = false;
                    }
                    int i27 = aVar2.f1837b;
                    if (i26 < i27) {
                        aVar2.f1837b = i27 - 1;
                    } else {
                        int i28 = aVar2.d;
                        if (i26 < i27 + i28) {
                            aVar2.d = i28 - 1;
                            aVar.f1836a = 2;
                            aVar.d = 1;
                            if (aVar2.d == 0) {
                                arrayList.remove(i23);
                                bVar.getClass();
                                aVar2.f1838c = null;
                                bVar.f1855a.c(aVar2);
                            }
                        }
                    }
                    int i29 = aVar.f1837b;
                    int i30 = aVar2.f1837b;
                    if (i29 <= i30) {
                        aVar2.f1837b = i30 + 1;
                    } else {
                        int i31 = i30 + aVar2.d;
                        if (i29 < i31) {
                            aVarH3 = bVar.h(null, 2, i29 + 1, i31 - i29);
                            aVar2.d = aVar.f1837b - aVar2.f1837b;
                        }
                        if (z12) {
                            arrayList.set(size, aVar2);
                            arrayList.remove(i23);
                            bVar.getClass();
                            aVar.f1838c = null;
                            bVar.f1855a.c(aVar);
                        } else {
                            if (z11) {
                                if (aVarH3 != null) {
                                    i21 = aVar.f1837b;
                                    if (i21 > aVarH3.f1837b) {
                                        aVar.f1837b = i21 - aVarH3.d;
                                    }
                                    i22 = aVar.d;
                                    if (i22 > aVarH3.f1837b) {
                                        aVar.d = i22 - aVarH3.d;
                                    }
                                }
                                i19 = aVar.f1837b;
                                if (i19 > aVar2.f1837b) {
                                    aVar.f1837b = i19 - aVar2.d;
                                }
                                i20 = aVar.d;
                                if (i20 > aVar2.f1837b) {
                                    aVar.d = i20 - aVar2.d;
                                }
                            } else {
                                if (aVarH3 != null) {
                                    i17 = aVar.f1837b;
                                    if (i17 >= aVarH3.f1837b) {
                                        aVar.f1837b = i17 - aVarH3.d;
                                    }
                                    i18 = aVar.d;
                                    if (i18 >= aVarH3.f1837b) {
                                        aVar.d = i18 - aVarH3.d;
                                    }
                                }
                                i15 = aVar.f1837b;
                                if (i15 >= aVar2.f1837b) {
                                    aVar.f1837b = i15 - aVar2.d;
                                }
                                i16 = aVar.d;
                                if (i16 >= aVar2.f1837b) {
                                    aVar.d = i16 - aVar2.d;
                                }
                            }
                            arrayList.set(size, aVar2);
                            if (aVar.f1837b != aVar.d) {
                                arrayList.set(i23, aVar);
                            } else {
                                arrayList.remove(i23);
                            }
                            if (aVarH3 != null) {
                                arrayList.add(size, aVarH3);
                            }
                        }
                    }
                    aVarH3 = null;
                    if (z12) {
                        arrayList.set(size, aVar2);
                        arrayList.remove(i23);
                        bVar.getClass();
                        aVar.f1838c = null;
                        bVar.f1855a.c(aVar);
                    } else {
                        if (z11) {
                            if (aVarH3 != null) {
                                i21 = aVar.f1837b;
                                if (i21 > aVarH3.f1837b) {
                                    aVar.f1837b = i21 - aVarH3.d;
                                }
                                i22 = aVar.d;
                                if (i22 > aVarH3.f1837b) {
                                    aVar.d = i22 - aVarH3.d;
                                }
                            }
                            i19 = aVar.f1837b;
                            if (i19 > aVar2.f1837b) {
                                aVar.f1837b = i19 - aVar2.d;
                            }
                            i20 = aVar.d;
                            if (i20 > aVar2.f1837b) {
                                aVar.d = i20 - aVar2.d;
                            }
                        } else {
                            if (aVarH3 != null) {
                                i17 = aVar.f1837b;
                                if (i17 >= aVarH3.f1837b) {
                                    aVar.f1837b = i17 - aVarH3.d;
                                }
                                i18 = aVar.d;
                                if (i18 >= aVarH3.f1837b) {
                                    aVar.d = i18 - aVarH3.d;
                                }
                            }
                            i15 = aVar.f1837b;
                            if (i15 >= aVar2.f1837b) {
                                aVar.f1837b = i15 - aVar2.d;
                            }
                            i16 = aVar.d;
                            if (i16 >= aVar2.f1837b) {
                                aVar.d = i16 - aVar2.d;
                            }
                        }
                        arrayList.set(size, aVar2);
                        if (aVar.f1837b != aVar.d) {
                            arrayList.set(i23, aVar);
                        } else {
                            arrayList.remove(i23);
                        }
                        if (aVarH3 != null) {
                            arrayList.add(size, aVarH3);
                        }
                    }
                } else if (i24 == 4) {
                    int i32 = aVar.d;
                    int i33 = aVar2.f1837b;
                    if (i32 < i33) {
                        aVar2.f1837b = i33 - 1;
                    } else {
                        int i34 = aVar2.d;
                        if (i32 < i33 + i34) {
                            aVar2.d = i34 - 1;
                            aVarH = bVar.h(aVar2.f1838c, 4, aVar.f1837b, 1);
                        }
                        i12 = aVar.f1837b;
                        i13 = aVar2.f1837b;
                        if (i12 <= i13) {
                            aVar2.f1837b = i13 + 1;
                        } else {
                            i14 = i13 + aVar2.d;
                            if (i12 < i14) {
                                int i35 = i14 - i12;
                                aVarH2 = bVar.h(aVar2.f1838c, 4, i12 + 1, i35);
                                aVar2.d -= i35;
                            }
                            arrayList.set(i23, aVar);
                            if (aVar2.d > 0) {
                                arrayList.set(size, aVar2);
                            } else {
                                arrayList.remove(size);
                                bVar.getClass();
                                aVar2.f1838c = null;
                                bVar.f1855a.c(aVar2);
                            }
                            if (aVarH != null) {
                                arrayList.add(size, aVarH);
                            }
                            if (aVarH2 != null) {
                                arrayList.add(size, aVarH2);
                            }
                        }
                        aVarH2 = null;
                        arrayList.set(i23, aVar);
                        if (aVar2.d > 0) {
                            arrayList.set(size, aVar2);
                        } else {
                            arrayList.remove(size);
                            bVar.getClass();
                            aVar2.f1838c = null;
                            bVar.f1855a.c(aVar2);
                        }
                        if (aVarH != null) {
                            arrayList.add(size, aVarH);
                        }
                        if (aVarH2 != null) {
                            arrayList.add(size, aVarH2);
                        }
                    }
                    aVarH = null;
                    i12 = aVar.f1837b;
                    i13 = aVar2.f1837b;
                    if (i12 <= i13) {
                        aVar2.f1837b = i13 + 1;
                    } else {
                        i14 = i13 + aVar2.d;
                        if (i12 < i14) {
                            int i36 = i14 - i12;
                            aVarH2 = bVar.h(aVar2.f1838c, 4, i12 + 1, i36);
                            aVar2.d -= i36;
                        }
                        arrayList.set(i23, aVar);
                        if (aVar2.d > 0) {
                            arrayList.set(size, aVar2);
                        } else {
                            arrayList.remove(size);
                            bVar.getClass();
                            aVar2.f1838c = null;
                            bVar.f1855a.c(aVar2);
                        }
                        if (aVarH != null) {
                            arrayList.add(size, aVarH);
                        }
                        if (aVarH2 != null) {
                            arrayList.add(size, aVarH2);
                        }
                    }
                    aVarH2 = null;
                    arrayList.set(i23, aVar);
                    if (aVar2.d > 0) {
                        arrayList.set(size, aVar2);
                    } else {
                        arrayList.remove(size);
                        bVar.getClass();
                        aVar2.f1838c = null;
                        bVar.f1855a.c(aVar2);
                    }
                    if (aVarH != null) {
                        arrayList.add(size, aVarH);
                    }
                    if (aVarH2 != null) {
                        arrayList.add(size, aVarH2);
                    }
                }
            } else {
                int i37 = aVar.d;
                int i38 = aVar2.f1837b;
                int i39 = i37 < i38 ? -1 : 0;
                int i40 = aVar.f1837b;
                if (i40 < i38) {
                    i39++;
                }
                if (i38 <= i40) {
                    aVar.f1837b = i40 + aVar2.d;
                }
                int i41 = aVar2.f1837b;
                if (i41 <= i37) {
                    aVar.d = i37 + aVar2.d;
                }
                aVar2.f1837b = i41 + i39;
                arrayList.set(size, aVar2);
                arrayList.set(i23, aVar);
            }
        }
        int size2 = arrayList.size();
        int i42 = 0;
        while (i42 < size2) {
            a aVarH4 = (a) arrayList.get(i42);
            int i43 = aVarH4.f1836a;
            if (i43 != 1) {
                n0 n0Var = this.d;
                if (i43 == i10) {
                    int i44 = aVarH4.f1837b;
                    int i45 = aVarH4.d + i44;
                    int i46 = i44;
                    int i47 = 0;
                    byte b12 = -1;
                    while (i46 < i45) {
                        RecyclerView recyclerView = n0Var.f1993a;
                        s1 s1VarFindViewHolderForPosition = recyclerView.findViewHolderForPosition(i46, true);
                        if (s1VarFindViewHolderForPosition == null) {
                            s1VarFindViewHolderForPosition = null;
                        } else {
                            if (recyclerView.mChildHelper.f1951c.contains(s1VarFindViewHolderForPosition.itemView)) {
                                s1VarFindViewHolderForPosition = null;
                            }
                        }
                        if (s1VarFindViewHolderForPosition != null || a(i46)) {
                            if (b12 == 0) {
                                d(h(null, 2, i44, i47));
                                z10 = true;
                            } else {
                                z10 = false;
                            }
                            b11 = 1;
                        } else {
                            if (b12 == 1) {
                                i(h(null, 2, i44, i47));
                                z10 = true;
                            } else {
                                z10 = false;
                            }
                            b11 = 0;
                        }
                        if (z10) {
                            i46 -= i47;
                            i45 -= i47;
                            i47 = 1;
                        } else {
                            i47++;
                        }
                        i46++;
                        b12 = b11;
                    }
                    obj2 = null;
                    if (i47 != aVarH4.d) {
                        aVarH4.f1838c = null;
                        this.f1855a.c(aVarH4);
                        i11 = 2;
                        aVarH4 = h(null, 2, i44, i47);
                    } else {
                        i11 = 2;
                    }
                    if (b12 == 0) {
                        d(aVarH4);
                    } else {
                        i(aVarH4);
                    }
                } else if (i43 != 4) {
                    if (i43 == i7) {
                        i(aVarH4);
                    }
                    obj2 = obj;
                    i11 = i10;
                } else {
                    int i48 = aVarH4.f1837b;
                    int i49 = aVarH4.d + i48;
                    int i50 = i48;
                    int i51 = 0;
                    while (i48 < i49) {
                        RecyclerView recyclerView2 = n0Var.f1993a;
                        s1 s1VarFindViewHolderForPosition2 = recyclerView2.findViewHolderForPosition(i48, true);
                        if (s1VarFindViewHolderForPosition2 == null) {
                            s1VarFindViewHolderForPosition2 = null;
                        } else {
                            if (recyclerView2.mChildHelper.f1951c.contains(s1VarFindViewHolderForPosition2.itemView)) {
                                s1VarFindViewHolderForPosition2 = null;
                            }
                        }
                        if (s1VarFindViewHolderForPosition2 != null || a(i48)) {
                            if (b10 == 0) {
                                d(h(aVarH4.f1838c, 4, i50, i51));
                                i50 = i48;
                                i51 = 0;
                            }
                            b10 = 1;
                        } else {
                            if (b10 == 1) {
                                i(h(aVarH4.f1838c, 4, i50, i51));
                                i50 = i48;
                                i51 = 0;
                            }
                            b10 = 0;
                        }
                        i51++;
                        i48++;
                    }
                    if (i51 != aVarH4.d) {
                        Object obj3 = aVarH4.f1838c;
                        aVarH4.f1838c = null;
                        this.f1855a.c(aVarH4);
                        aVarH4 = h(obj3, 4, i50, i51);
                    }
                    if (b10 == 0) {
                        d(aVarH4);
                    } else {
                        i(aVarH4);
                    }
                    obj2 = null;
                    i11 = 2;
                }
            } else {
                obj2 = obj;
                i11 = i10;
                i(aVarH4);
            }
            i42++;
            obj = obj2;
            i10 = i11;
            b10 = -1;
            i7 = 8;
        }
        arrayList.clear();
    }

    public final void k(ArrayList arrayList) {
        int size = arrayList.size();
        for (int i7 = 0; i7 < size; i7++) {
            a aVar = (a) arrayList.get(i7);
            aVar.f1838c = null;
            this.f1855a.c(aVar);
        }
        arrayList.clear();
    }

    public final int l(int i7, int i10) {
        int i11;
        int i12;
        ArrayList arrayList = this.f1857c;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            a aVar = (a) arrayList.get(size);
            int i13 = aVar.f1836a;
            if (i13 == 8) {
                int i14 = aVar.f1837b;
                int i15 = aVar.d;
                if (i14 < i15) {
                    i12 = i14;
                    i11 = i15;
                } else {
                    i11 = i14;
                    i12 = i15;
                }
                if (i7 < i12 || i7 > i11) {
                    if (i7 < i14) {
                        if (i10 == 1) {
                            aVar.f1837b = i14 + 1;
                            aVar.d = i15 + 1;
                        } else if (i10 == 2) {
                            aVar.f1837b = i14 - 1;
                            aVar.d = i15 - 1;
                        }
                    }
                } else if (i12 == i14) {
                    if (i10 == 1) {
                        aVar.d = i15 + 1;
                    } else if (i10 == 2) {
                        aVar.d = i15 - 1;
                    }
                    i7++;
                } else {
                    if (i10 == 1) {
                        aVar.f1837b = i14 + 1;
                    } else if (i10 == 2) {
                        aVar.f1837b = i14 - 1;
                    }
                    i7--;
                }
            } else {
                int i16 = aVar.f1837b;
                if (i16 <= i7) {
                    if (i13 == 1) {
                        i7 -= aVar.d;
                    } else if (i13 == 2) {
                        i7 += aVar.d;
                    }
                } else if (i10 == 1) {
                    aVar.f1837b = i16 + 1;
                } else if (i10 == 2) {
                    aVar.f1837b = i16 - 1;
                }
            }
        }
        for (int size2 = arrayList.size() - 1; size2 >= 0; size2--) {
            a aVar2 = (a) arrayList.get(size2);
            if (aVar2.f1836a == 8) {
                int i17 = aVar2.d;
                if (i17 == aVar2.f1837b || i17 < 0) {
                    arrayList.remove(size2);
                    aVar2.f1838c = null;
                    this.f1855a.c(aVar2);
                }
            } else if (aVar2.d <= 0) {
                arrayList.remove(size2);
                aVar2.f1838c = null;
                this.f1855a.c(aVar2);
            }
        }
        return i7;
    }
}
