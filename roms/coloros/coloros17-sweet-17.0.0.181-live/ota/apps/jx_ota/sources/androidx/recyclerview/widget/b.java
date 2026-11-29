package androidx.recyclerview.widget;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class b {
    public final r0 d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final androidx.core.util.e f2038a = new androidx.core.util.e(30);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ArrayList f2039b = new ArrayList();
    public final ArrayList c = new ArrayList();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f2041f = 0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final c1 f2040e = new c1(this, 2);

    public b(r0 r0Var) {
        this.d = r0Var;
    }

    public final boolean a(int i9) {
        ArrayList arrayList = this.c;
        int size = arrayList.size();
        for (int i10 = 0; i10 < size; i10++) {
            a aVar = (a) arrayList.get(i10);
            int i11 = aVar.f2024a;
            if (i11 == 8) {
                if (f(aVar.d, i10 + 1) == i9) {
                    return true;
                }
            } else if (i11 == 1) {
                int i12 = aVar.f2025b;
                int i13 = aVar.d + i12;
                while (i12 < i13) {
                    if (f(i12, i10 + 1) == i9) {
                        return true;
                    }
                    i12++;
                }
            } else {
                continue;
            }
        }
        return false;
    }

    public final void b() {
        ArrayList arrayList = this.c;
        int size = arrayList.size();
        for (int i9 = 0; i9 < size; i9++) {
            this.d.a((a) arrayList.get(i9));
        }
        k(arrayList);
        this.f2041f = 0;
    }

    public final void c() {
        b();
        ArrayList arrayList = this.f2039b;
        int size = arrayList.size();
        for (int i9 = 0; i9 < size; i9++) {
            a aVar = (a) arrayList.get(i9);
            int i10 = aVar.f2024a;
            r0 r0Var = this.d;
            if (i10 == 1) {
                r0Var.a(aVar);
                int i11 = aVar.f2025b;
                int i12 = aVar.d;
                RecyclerView recyclerView = r0Var.f2195a;
                recyclerView.offsetPositionRecordsForInsert(i11, i12);
                recyclerView.mItemsAddedOrRemoved = true;
            } else if (i10 == 2) {
                r0Var.a(aVar);
                int i13 = aVar.f2025b;
                int i14 = aVar.d;
                RecyclerView recyclerView2 = r0Var.f2195a;
                recyclerView2.offsetPositionRecordsForRemove(i13, i14, true);
                recyclerView2.mItemsAddedOrRemoved = true;
                recyclerView2.mState.c += i14;
            } else if (i10 == 4) {
                r0Var.a(aVar);
                int i15 = aVar.f2025b;
                int i16 = aVar.d;
                Object obj = aVar.c;
                RecyclerView recyclerView3 = r0Var.f2195a;
                recyclerView3.viewRangeUpdate(i15, i16, obj);
                recyclerView3.mItemsChanged = true;
            } else if (i10 == 8) {
                r0Var.a(aVar);
                int i17 = aVar.f2025b;
                int i18 = aVar.d;
                RecyclerView recyclerView4 = r0Var.f2195a;
                recyclerView4.offsetPositionRecordsForMove(i17, i18);
                recyclerView4.mItemsAddedOrRemoved = true;
            }
        }
        k(arrayList);
        this.f2041f = 0;
    }

    public final void d(a aVar) {
        int i9;
        int i10 = aVar.f2024a;
        if (i10 == 1 || i10 == 8) {
            throw new IllegalArgumentException("should not dispatch add or move for pre layout");
        }
        int iL = l(aVar.f2025b, i10);
        int i11 = aVar.f2025b;
        int i12 = aVar.f2024a;
        if (i12 == 2) {
            i9 = 0;
        } else {
            if (i12 != 4) {
                throw new IllegalArgumentException("op should be remove or update." + aVar);
            }
            i9 = 1;
        }
        int i13 = 1;
        for (int i14 = 1; i14 < aVar.d; i14++) {
            int iL2 = l((i9 * i14) + aVar.f2025b, aVar.f2024a);
            int i15 = aVar.f2024a;
            if (i15 == 2 ? iL2 != iL : !(i15 == 4 && iL2 == iL + 1)) {
                a aVarH = h(i15, aVar.c, iL, i13);
                e(aVarH, i11);
                aVarH.c = null;
                this.f2038a.a(aVarH);
                if (aVar.f2024a == 4) {
                    i11 += i13;
                }
                i13 = 1;
                iL = iL2;
            } else {
                i13++;
            }
        }
        Object obj = aVar.c;
        aVar.c = null;
        this.f2038a.a(aVar);
        if (i13 > 0) {
            a aVarH2 = h(aVar.f2024a, obj, iL, i13);
            e(aVarH2, i11);
            aVarH2.c = null;
            this.f2038a.a(aVarH2);
        }
    }

    public final void e(a aVar, int i9) {
        r0 r0Var = this.d;
        r0Var.a(aVar);
        int i10 = aVar.f2024a;
        RecyclerView recyclerView = r0Var.f2195a;
        if (i10 != 2) {
            if (i10 != 4) {
                throw new IllegalArgumentException("only remove and update ops can be dispatched in first pass");
            }
            recyclerView.viewRangeUpdate(i9, aVar.d, aVar.c);
            recyclerView.mItemsChanged = true;
            return;
        }
        int i11 = aVar.d;
        recyclerView.offsetPositionRecordsForRemove(i9, i11, true);
        recyclerView.mItemsAddedOrRemoved = true;
        recyclerView.mState.c += i11;
    }

    public final int f(int i9, int i10) {
        ArrayList arrayList = this.c;
        int size = arrayList.size();
        while (i10 < size) {
            a aVar = (a) arrayList.get(i10);
            int i11 = aVar.f2024a;
            if (i11 == 8) {
                int i12 = aVar.f2025b;
                if (i12 == i9) {
                    i9 = aVar.d;
                } else {
                    if (i12 < i9) {
                        i9--;
                    }
                    if (aVar.d <= i9) {
                        i9++;
                    }
                }
            } else {
                int i13 = aVar.f2025b;
                if (i13 > i9) {
                    continue;
                } else if (i11 == 2) {
                    int i14 = aVar.d;
                    if (i9 < i13 + i14) {
                        return -1;
                    }
                    i9 -= i14;
                } else if (i11 == 1) {
                    i9 += aVar.d;
                }
            }
            i10++;
        }
        return i9;
    }

    public final boolean g() {
        return this.f2039b.size() > 0;
    }

    public final a h(int i9, Object obj, int i10, int i11) {
        a aVar = (a) this.f2038a.b();
        if (aVar != null) {
            aVar.f2024a = i9;
            aVar.f2025b = i10;
            aVar.d = i11;
            aVar.c = obj;
            return aVar;
        }
        a aVar2 = new a();
        aVar2.f2024a = i9;
        aVar2.f2025b = i10;
        aVar2.d = i11;
        aVar2.c = obj;
        return aVar2;
    }

    public final void i(a aVar) {
        this.c.add(aVar);
        int i9 = aVar.f2024a;
        r0 r0Var = this.d;
        if (i9 == 1) {
            int i10 = aVar.f2025b;
            int i11 = aVar.d;
            RecyclerView recyclerView = r0Var.f2195a;
            recyclerView.offsetPositionRecordsForInsert(i10, i11);
            recyclerView.mItemsAddedOrRemoved = true;
            return;
        }
        if (i9 == 2) {
            int i12 = aVar.f2025b;
            int i13 = aVar.d;
            RecyclerView recyclerView2 = r0Var.f2195a;
            recyclerView2.offsetPositionRecordsForRemove(i12, i13, false);
            recyclerView2.mItemsAddedOrRemoved = true;
            return;
        }
        if (i9 == 4) {
            int i14 = aVar.f2025b;
            int i15 = aVar.d;
            Object obj = aVar.c;
            RecyclerView recyclerView3 = r0Var.f2195a;
            recyclerView3.viewRangeUpdate(i14, i15, obj);
            recyclerView3.mItemsChanged = true;
            return;
        }
        if (i9 != 8) {
            throw new IllegalArgumentException("Unknown update op type for " + aVar);
        }
        int i16 = aVar.f2025b;
        int i17 = aVar.d;
        RecyclerView recyclerView4 = r0Var.f2195a;
        recyclerView4.offsetPositionRecordsForMove(i16, i17);
        recyclerView4.mItemsAddedOrRemoved = true;
    }

    /* JADX WARN: Code duplicated, block: B:101:0x0185  */
    /* JADX WARN: Code duplicated, block: B:104:0x0193  */
    /* JADX WARN: Code duplicated, block: B:105:0x0197  */
    /* JADX WARN: Code duplicated, block: B:161:0x026a  */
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
        byte b4;
        int i9;
        w1 w1Var;
        int i10;
        int i11;
        boolean z10;
        byte b6;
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
        ArrayList arrayList = this.f2039b;
        c1 c1Var = this.f2040e;
        c1Var.getClass();
        while (true) {
            int size = arrayList.size() - 1;
            boolean z13 = false;
            while (true) {
                b4 = -1;
                i9 = 8;
                if (size < 0) {
                    size = -1;
                    break;
                }
                if (((a) arrayList.get(size)).f2024a != 8) {
                    z13 = true;
                } else if (z13) {
                    break;
                }
                size--;
            }
            w1Var = null;
            i10 = 2;
            if (size == -1) {
                break;
            }
            int i23 = size + 1;
            a aVar = (a) arrayList.get(size);
            a aVar2 = (a) arrayList.get(i23);
            int i24 = aVar2.f2024a;
            if (i24 != 1) {
                b bVar = (b) c1Var.f2049b;
                if (i24 == 2) {
                    int i25 = aVar.f2025b;
                    int i26 = aVar.d;
                    if (i25 < i26) {
                        z12 = aVar2.f2025b == i25 && aVar2.d == i26 - i25;
                        z11 = false;
                    } else if (aVar2.f2025b == i26 + 1 && aVar2.d == i25 - i26) {
                        z12 = true;
                        z11 = true;
                    } else {
                        z11 = true;
                        z12 = false;
                    }
                    int i27 = aVar2.f2025b;
                    if (i26 < i27) {
                        aVar2.f2025b = i27 - 1;
                    } else {
                        int i28 = aVar2.d;
                        if (i26 < i27 + i28) {
                            aVar2.d = i28 - 1;
                            aVar.f2024a = 2;
                            aVar.d = 1;
                            if (aVar2.d == 0) {
                                arrayList.remove(i23);
                                bVar.getClass();
                                aVar2.c = null;
                                bVar.f2038a.a(aVar2);
                            }
                        }
                    }
                    int i29 = aVar.f2025b;
                    int i30 = aVar2.f2025b;
                    if (i29 <= i30) {
                        aVar2.f2025b = i30 + 1;
                    } else {
                        int i31 = i30 + aVar2.d;
                        if (i29 < i31) {
                            aVarH3 = bVar.h(2, null, i29 + 1, i31 - i29);
                            aVar2.d = aVar.f2025b - aVar2.f2025b;
                        }
                        if (z12) {
                            arrayList.set(size, aVar2);
                            arrayList.remove(i23);
                            bVar.getClass();
                            aVar.c = null;
                            bVar.f2038a.a(aVar);
                        } else {
                            if (z11) {
                                if (aVarH3 != null) {
                                    i21 = aVar.f2025b;
                                    if (i21 > aVarH3.f2025b) {
                                        aVar.f2025b = i21 - aVarH3.d;
                                    }
                                    i22 = aVar.d;
                                    if (i22 > aVarH3.f2025b) {
                                        aVar.d = i22 - aVarH3.d;
                                    }
                                }
                                i19 = aVar.f2025b;
                                if (i19 > aVar2.f2025b) {
                                    aVar.f2025b = i19 - aVar2.d;
                                }
                                i20 = aVar.d;
                                if (i20 > aVar2.f2025b) {
                                    aVar.d = i20 - aVar2.d;
                                }
                            } else {
                                if (aVarH3 != null) {
                                    i17 = aVar.f2025b;
                                    if (i17 >= aVarH3.f2025b) {
                                        aVar.f2025b = i17 - aVarH3.d;
                                    }
                                    i18 = aVar.d;
                                    if (i18 >= aVarH3.f2025b) {
                                        aVar.d = i18 - aVarH3.d;
                                    }
                                }
                                i15 = aVar.f2025b;
                                if (i15 >= aVar2.f2025b) {
                                    aVar.f2025b = i15 - aVar2.d;
                                }
                                i16 = aVar.d;
                                if (i16 >= aVar2.f2025b) {
                                    aVar.d = i16 - aVar2.d;
                                }
                            }
                            arrayList.set(size, aVar2);
                            if (aVar.f2025b != aVar.d) {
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
                        aVar.c = null;
                        bVar.f2038a.a(aVar);
                    } else {
                        if (z11) {
                            if (aVarH3 != null) {
                                i21 = aVar.f2025b;
                                if (i21 > aVarH3.f2025b) {
                                    aVar.f2025b = i21 - aVarH3.d;
                                }
                                i22 = aVar.d;
                                if (i22 > aVarH3.f2025b) {
                                    aVar.d = i22 - aVarH3.d;
                                }
                            }
                            i19 = aVar.f2025b;
                            if (i19 > aVar2.f2025b) {
                                aVar.f2025b = i19 - aVar2.d;
                            }
                            i20 = aVar.d;
                            if (i20 > aVar2.f2025b) {
                                aVar.d = i20 - aVar2.d;
                            }
                        } else {
                            if (aVarH3 != null) {
                                i17 = aVar.f2025b;
                                if (i17 >= aVarH3.f2025b) {
                                    aVar.f2025b = i17 - aVarH3.d;
                                }
                                i18 = aVar.d;
                                if (i18 >= aVarH3.f2025b) {
                                    aVar.d = i18 - aVarH3.d;
                                }
                            }
                            i15 = aVar.f2025b;
                            if (i15 >= aVar2.f2025b) {
                                aVar.f2025b = i15 - aVar2.d;
                            }
                            i16 = aVar.d;
                            if (i16 >= aVar2.f2025b) {
                                aVar.d = i16 - aVar2.d;
                            }
                        }
                        arrayList.set(size, aVar2);
                        if (aVar.f2025b != aVar.d) {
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
                    int i33 = aVar2.f2025b;
                    if (i32 < i33) {
                        aVar2.f2025b = i33 - 1;
                    } else {
                        int i34 = aVar2.d;
                        if (i32 < i33 + i34) {
                            aVar2.d = i34 - 1;
                            aVarH = bVar.h(4, aVar2.c, aVar.f2025b, 1);
                        }
                        i12 = aVar.f2025b;
                        i13 = aVar2.f2025b;
                        if (i12 <= i13) {
                            aVar2.f2025b = i13 + 1;
                        } else {
                            i14 = i13 + aVar2.d;
                            if (i12 < i14) {
                                int i35 = i14 - i12;
                                aVarH2 = bVar.h(4, aVar2.c, i12 + 1, i35);
                                aVar2.d -= i35;
                            }
                            arrayList.set(i23, aVar);
                            if (aVar2.d > 0) {
                                arrayList.set(size, aVar2);
                            } else {
                                arrayList.remove(size);
                                bVar.getClass();
                                aVar2.c = null;
                                bVar.f2038a.a(aVar2);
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
                            aVar2.c = null;
                            bVar.f2038a.a(aVar2);
                        }
                        if (aVarH != null) {
                            arrayList.add(size, aVarH);
                        }
                        if (aVarH2 != null) {
                            arrayList.add(size, aVarH2);
                        }
                    }
                    aVarH = null;
                    i12 = aVar.f2025b;
                    i13 = aVar2.f2025b;
                    if (i12 <= i13) {
                        aVar2.f2025b = i13 + 1;
                    } else {
                        i14 = i13 + aVar2.d;
                        if (i12 < i14) {
                            int i36 = i14 - i12;
                            aVarH2 = bVar.h(4, aVar2.c, i12 + 1, i36);
                            aVar2.d -= i36;
                        }
                        arrayList.set(i23, aVar);
                        if (aVar2.d > 0) {
                            arrayList.set(size, aVar2);
                        } else {
                            arrayList.remove(size);
                            bVar.getClass();
                            aVar2.c = null;
                            bVar.f2038a.a(aVar2);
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
                        aVar2.c = null;
                        bVar.f2038a.a(aVar2);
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
                int i38 = aVar2.f2025b;
                int i39 = i37 < i38 ? -1 : 0;
                int i40 = aVar.f2025b;
                if (i40 < i38) {
                    i39++;
                }
                if (i38 <= i40) {
                    aVar.f2025b = i40 + aVar2.d;
                }
                int i41 = aVar2.f2025b;
                if (i41 <= i37) {
                    aVar.d = i37 + aVar2.d;
                }
                aVar2.f2025b = i41 + i39;
                arrayList.set(size, aVar2);
                arrayList.set(i23, aVar);
            }
        }
        int size2 = arrayList.size();
        int i42 = 0;
        while (i42 < size2) {
            a aVarH4 = (a) arrayList.get(i42);
            int i43 = aVarH4.f2024a;
            if (i43 != 1) {
                r0 r0Var = this.d;
                if (i43 == i10) {
                    int i44 = aVarH4.f2025b;
                    int i45 = aVarH4.d + i44;
                    int i46 = i44;
                    int i47 = 0;
                    byte b10 = -1;
                    while (i46 < i45) {
                        RecyclerView recyclerView = r0Var.f2195a;
                        w1 w1VarFindViewHolderForPosition = recyclerView.findViewHolderForPosition(i46, true);
                        if (w1VarFindViewHolderForPosition == null) {
                            w1VarFindViewHolderForPosition = null;
                        } else {
                            if (recyclerView.mChildHelper.c.contains(w1VarFindViewHolderForPosition.itemView)) {
                                w1VarFindViewHolderForPosition = null;
                            }
                        }
                        if (w1VarFindViewHolderForPosition != null || a(i46)) {
                            if (b10 == 0) {
                                d(h(2, null, i44, i47));
                                z10 = true;
                            } else {
                                z10 = false;
                            }
                            b6 = 1;
                        } else {
                            if (b10 == 1) {
                                i(h(2, null, i44, i47));
                                z10 = true;
                            } else {
                                z10 = false;
                            }
                            b6 = 0;
                        }
                        if (z10) {
                            i46 -= i47;
                            i45 -= i47;
                            i47 = 1;
                        } else {
                            i47++;
                        }
                        i46++;
                        b10 = b6;
                    }
                    if (i47 != aVarH4.d) {
                        w1Var = null;
                        aVarH4.c = null;
                        this.f2038a.a(aVarH4);
                        i11 = 2;
                        aVarH4 = h(2, null, i44, i47);
                    } else {
                        w1Var = null;
                        i11 = 2;
                    }
                    if (b10 == 0) {
                        d(aVarH4);
                    } else {
                        i(aVarH4);
                    }
                } else if (i43 != 4) {
                    if (i43 == i9) {
                        i(aVarH4);
                    }
                    i11 = i10;
                } else {
                    int i48 = aVarH4.f2025b;
                    int i49 = aVarH4.d + i48;
                    int i50 = i48;
                    int i51 = 0;
                    while (i48 < i49) {
                        RecyclerView recyclerView2 = r0Var.f2195a;
                        w1 w1VarFindViewHolderForPosition2 = recyclerView2.findViewHolderForPosition(i48, true);
                        if (w1VarFindViewHolderForPosition2 == null) {
                            w1VarFindViewHolderForPosition2 = w1Var;
                        } else {
                            if (recyclerView2.mChildHelper.c.contains(w1VarFindViewHolderForPosition2.itemView)) {
                                w1VarFindViewHolderForPosition2 = null;
                            }
                        }
                        if (w1VarFindViewHolderForPosition2 != null || a(i48)) {
                            if (b4 == 0) {
                                d(h(4, aVarH4.c, i50, i51));
                                i50 = i48;
                                i51 = 0;
                            }
                            b4 = 1;
                        } else {
                            if (b4 == 1) {
                                i(h(4, aVarH4.c, i50, i51));
                                i50 = i48;
                                i51 = 0;
                            }
                            b4 = 0;
                        }
                        i51++;
                        i48++;
                        w1Var = null;
                    }
                    if (i51 != aVarH4.d) {
                        Object obj = aVarH4.c;
                        aVarH4.c = null;
                        this.f2038a.a(aVarH4);
                        aVarH4 = h(4, obj, i50, i51);
                    }
                    if (b4 == 0) {
                        d(aVarH4);
                    } else {
                        i(aVarH4);
                    }
                    w1Var = null;
                    i11 = 2;
                }
            } else {
                i11 = i10;
                i(aVarH4);
            }
            i42++;
            i10 = i11;
            b4 = -1;
            i9 = 8;
        }
        arrayList.clear();
    }

    public final void k(ArrayList arrayList) {
        int size = arrayList.size();
        for (int i9 = 0; i9 < size; i9++) {
            a aVar = (a) arrayList.get(i9);
            aVar.c = null;
            this.f2038a.a(aVar);
        }
        arrayList.clear();
    }

    public final int l(int i9, int i10) {
        int i11;
        int i12;
        ArrayList arrayList = this.c;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            a aVar = (a) arrayList.get(size);
            int i13 = aVar.f2024a;
            if (i13 == 8) {
                int i14 = aVar.f2025b;
                int i15 = aVar.d;
                if (i14 < i15) {
                    i12 = i14;
                    i11 = i15;
                } else {
                    i11 = i14;
                    i12 = i15;
                }
                if (i9 < i12 || i9 > i11) {
                    if (i9 < i14) {
                        if (i10 == 1) {
                            aVar.f2025b = i14 + 1;
                            aVar.d = i15 + 1;
                        } else if (i10 == 2) {
                            aVar.f2025b = i14 - 1;
                            aVar.d = i15 - 1;
                        }
                    }
                } else if (i12 == i14) {
                    if (i10 == 1) {
                        aVar.d = i15 + 1;
                    } else if (i10 == 2) {
                        aVar.d = i15 - 1;
                    }
                    i9++;
                } else {
                    if (i10 == 1) {
                        aVar.f2025b = i14 + 1;
                    } else if (i10 == 2) {
                        aVar.f2025b = i14 - 1;
                    }
                    i9--;
                }
            } else {
                int i16 = aVar.f2025b;
                if (i16 <= i9) {
                    if (i13 == 1) {
                        i9 -= aVar.d;
                    } else if (i13 == 2) {
                        i9 += aVar.d;
                    }
                } else if (i10 == 1) {
                    aVar.f2025b = i16 + 1;
                } else if (i10 == 2) {
                    aVar.f2025b = i16 - 1;
                }
            }
        }
        for (int size2 = arrayList.size() - 1; size2 >= 0; size2--) {
            a aVar2 = (a) arrayList.get(size2);
            if (aVar2.f2024a == 8) {
                int i17 = aVar2.d;
                if (i17 == aVar2.f2025b || i17 < 0) {
                    arrayList.remove(size2);
                    aVar2.c = null;
                    this.f2038a.a(aVar2);
                }
            } else if (aVar2.d <= 0) {
                arrayList.remove(size2);
                aVar2.c = null;
                this.f2038a.a(aVar2);
            }
        }
        return i9;
    }
}
