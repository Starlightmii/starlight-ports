package s1;

import java.math.BigDecimal;

/* JADX INFO: loaded from: classes.dex */
public final class p extends v {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long f8824e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f8825f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public BigDecimal f8826g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public Float f8827h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public Double f8828i;

    public p(String str, boolean z10, long j, int i7) {
        super(str, z10);
        this.f8824e = j;
        this.f8825f = i7;
    }

    @Override // s1.i
    public final boolean a(g0 g0Var, Object obj, Object obj2, Object obj3) {
        Object objB = b(g0Var, obj, obj3);
        if (objB == null || !(objB instanceof Number)) {
            return false;
        }
        boolean z10 = objB instanceof BigDecimal;
        int i7 = this.f8825f;
        long j = this.f8824e;
        if (z10) {
            if (this.f8826g == null) {
                this.f8826g = BigDecimal.valueOf(j);
            }
            int iCompareTo = this.f8826g.compareTo((BigDecimal) objB);
            int iC = n.f.c(i7);
            if (iC != 0) {
                if (iC != 1) {
                    if (iC != 2) {
                        if (iC != 3) {
                            if (iC != 4) {
                                if (iC != 5 || iCompareTo < 0) {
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
        } else if (objB instanceof Float) {
            if (this.f8827h == null) {
                this.f8827h = Float.valueOf(j);
            }
            int iCompareTo2 = this.f8827h.compareTo((Float) objB);
            int iC2 = n.f.c(i7);
            if (iC2 != 0) {
                if (iC2 != 1) {
                    if (iC2 != 2) {
                        if (iC2 != 3) {
                            if (iC2 != 4) {
                                if (iC2 != 5 || iCompareTo2 < 0) {
                                    return false;
                                }
                            } else if (iCompareTo2 <= 0) {
                                return false;
                            }
                        } else if (iCompareTo2 > 0) {
                            return false;
                        }
                    } else if (iCompareTo2 >= 0) {
                        return false;
                    }
                } else if (iCompareTo2 == 0) {
                    return false;
                }
            } else if (iCompareTo2 != 0) {
                return false;
            }
        } else if (objB instanceof Double) {
            if (this.f8828i == null) {
                this.f8828i = Double.valueOf(j);
            }
            int iCompareTo3 = this.f8828i.compareTo((Double) objB);
            int iC3 = n.f.c(i7);
            if (iC3 != 0) {
                if (iC3 != 1) {
                    if (iC3 != 2) {
                        if (iC3 != 3) {
                            if (iC3 != 4) {
                                if (iC3 != 5 || iCompareTo3 < 0) {
                                    return false;
                                }
                            } else if (iCompareTo3 <= 0) {
                                return false;
                            }
                        } else if (iCompareTo3 > 0) {
                            return false;
                        }
                    } else if (iCompareTo3 >= 0) {
                        return false;
                    }
                } else if (iCompareTo3 == 0) {
                    return false;
                }
            } else if (iCompareTo3 != 0) {
                return false;
            }
        } else {
            long jZ = b2.q.Z((Number) objB);
            int iC4 = n.f.c(i7);
            if (iC4 != 0) {
                if (iC4 != 1) {
                    if (iC4 != 2) {
                        if (iC4 != 3) {
                            if (iC4 != 4) {
                                if (iC4 != 5 || jZ > j) {
                                    return false;
                                }
                            } else if (jZ >= j) {
                                return false;
                            }
                        } else if (jZ < j) {
                            return false;
                        }
                    } else if (jZ <= j) {
                        return false;
                    }
                } else if (jZ == j) {
                    return false;
                }
            } else if (jZ != j) {
                return false;
            }
        }
        return true;
    }
}
