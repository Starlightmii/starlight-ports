package s1;

import java.math.BigDecimal;

/* JADX INFO: loaded from: classes.dex */
public final class y extends v {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final b0 f8849e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f8850f;

    public y(String str, boolean z10, b0 b0Var, int i7) {
        super(str, z10);
        this.f8849e = b0Var;
        this.f8850f = i7;
    }

    @Override // s1.i
    public final boolean a(g0 g0Var, Object obj, Object obj2, Object obj3) {
        Object objB = b(g0Var, obj, obj3);
        if (objB == null || !(objB instanceof Number)) {
            return false;
        }
        Object objA = this.f8849e.a(g0Var, obj, obj);
        if ((objA instanceof Integer) || (objA instanceof Long) || (objA instanceof Short) || (objA instanceof Byte)) {
            long jZ = b2.q.Z((Number) objA);
            boolean z10 = objB instanceof Integer;
            int i7 = this.f8850f;
            if (z10 || (objB instanceof Long) || (objB instanceof Short) || (objB instanceof Byte)) {
                long jZ2 = b2.q.Z((Number) objB);
                int iC = n.f.c(i7);
                if (iC != 0) {
                    if (iC != 1) {
                        if (iC != 2) {
                            if (iC != 3) {
                                if (iC != 4) {
                                    if (iC == 5) {
                                        if (jZ2 > jZ) {
                                            return false;
                                        }
                                    }
                                } else if (jZ2 >= jZ) {
                                    return false;
                                }
                            } else if (jZ2 < jZ) {
                                return false;
                            }
                        } else if (jZ2 <= jZ) {
                            return false;
                        }
                    } else if (jZ2 == jZ) {
                        return false;
                    }
                } else if (jZ2 != jZ) {
                    return false;
                }
                return true;
            }
            if (objB instanceof BigDecimal) {
                int iCompareTo = BigDecimal.valueOf(jZ).compareTo((BigDecimal) objB);
                int iC2 = n.f.c(i7);
                if (iC2 != 0) {
                    if (iC2 != 1) {
                        if (iC2 != 2) {
                            if (iC2 != 3) {
                                if (iC2 != 4) {
                                    if (iC2 != 5 || iCompareTo < 0) {
                                        return false;
                                    }
                                } else if (iCompareTo <= 0) {
                                    return false;
                                }
                            } else if (iCompareTo > 0) {
                                return false;
                            }
                        } else if (iCompareTo >= 0) {
                            return false;
                        }
                    } else if (iCompareTo == 0) {
                        return false;
                    }
                } else if (iCompareTo != 0) {
                    return false;
                }
                return true;
            }
        }
        throw new UnsupportedOperationException();
    }
}
