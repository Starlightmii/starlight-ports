package io.protostuff.runtime;

import java.lang.reflect.Field;

/* JADX INFO: loaded from: classes2.dex */
public final class z1 extends o {
    public final /* synthetic */ int d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Field f10238e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ boolean f10239f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z1(int i9, String str, io.protostuff.t tVar, Field field, boolean z10, int i10) {
        super(i9, str, false, tVar);
        this.d = i10;
        switch (i10) {
            case 1:
                this.f10238e = field;
                this.f10239f = z10;
                super(i9, str, false, tVar);
                field.setAccessible(true);
                break;
            case 2:
                this.f10238e = field;
                this.f10239f = z10;
                super(i9, str, false, tVar);
                field.setAccessible(true);
                break;
            case 3:
                this.f10238e = field;
                this.f10239f = z10;
                super(i9, str, false, tVar);
                field.setAccessible(true);
                break;
            case 4:
                this.f10238e = field;
                this.f10239f = z10;
                super(i9, str, false, tVar);
                field.setAccessible(true);
                break;
            case 5:
                this.f10238e = field;
                this.f10239f = z10;
                super(i9, str, false, tVar);
                field.setAccessible(true);
                break;
            case 6:
                this.f10238e = field;
                this.f10239f = z10;
                super(i9, str, false, tVar);
                field.setAccessible(true);
                break;
            case 7:
                this.f10238e = field;
                this.f10239f = z10;
                super(i9, str, false, tVar);
                field.setAccessible(true);
                break;
            default:
                this.f10238e = field;
                this.f10239f = z10;
                field.setAccessible(true);
                break;
        }
    }

    @Override // io.protostuff.runtime.o
    public final void b(io.protostuff.b bVar, Object obj) {
        switch (this.d) {
            case 0:
                try {
                    boolean z10 = this.f10239f;
                    Field field = this.f10238e;
                    if (z10) {
                        field.setChar(obj, (char) bVar.r());
                        return;
                    } else {
                        field.set(obj, Character.valueOf((char) bVar.r()));
                        return;
                    }
                } catch (Exception e3) {
                    throw new RuntimeException(e3);
                }
            case 1:
                try {
                    boolean z11 = this.f10239f;
                    Field field2 = this.f10238e;
                    if (z11) {
                        field2.setShort(obj, (short) bVar.r());
                        return;
                    } else {
                        field2.set(obj, Short.valueOf((short) bVar.r()));
                        return;
                    }
                } catch (Exception e10) {
                    throw new RuntimeException(e10);
                }
            case 2:
                try {
                    boolean z12 = this.f10239f;
                    Field field3 = this.f10238e;
                    if (z12) {
                        field3.setByte(obj, (byte) bVar.r());
                        return;
                    } else {
                        field3.set(obj, Byte.valueOf((byte) bVar.r()));
                        return;
                    }
                } catch (Exception e11) {
                    throw new RuntimeException(e11);
                }
            case 3:
                try {
                    boolean z13 = this.f10239f;
                    Field field4 = this.f10238e;
                    if (z13) {
                        field4.setInt(obj, bVar.l());
                        return;
                    } else {
                        field4.set(obj, Integer.valueOf(bVar.l()));
                        return;
                    }
                } catch (Exception e12) {
                    throw new RuntimeException(e12);
                }
            case 4:
                try {
                    boolean z14 = this.f10239f;
                    Field field5 = this.f10238e;
                    if (z14) {
                        field5.setLong(obj, bVar.m());
                        return;
                    } else {
                        field5.set(obj, Long.valueOf(bVar.m()));
                        return;
                    }
                } catch (Exception e13) {
                    throw new RuntimeException(e13);
                }
            case 5:
                try {
                    boolean z15 = this.f10239f;
                    Field field6 = this.f10238e;
                    if (z15) {
                        field6.setFloat(obj, bVar.k());
                        return;
                    } else {
                        field6.set(obj, new Float(bVar.k()));
                        return;
                    }
                } catch (Exception e14) {
                    throw new RuntimeException(e14);
                }
            case 6:
                try {
                    boolean z16 = this.f10239f;
                    Field field7 = this.f10238e;
                    if (z16) {
                        field7.setDouble(obj, bVar.h());
                        return;
                    } else {
                        field7.set(obj, new Double(bVar.h()));
                        return;
                    }
                } catch (Exception e15) {
                    throw new RuntimeException(e15);
                }
            default:
                try {
                    boolean z17 = this.f10239f;
                    Field field8 = this.f10238e;
                    if (z17) {
                        field8.setBoolean(obj, bVar.e());
                        return;
                    } else {
                        field8.set(obj, bVar.e() ? Boolean.TRUE : Boolean.FALSE);
                        return;
                    }
                } catch (Exception e16) {
                    throw new RuntimeException(e16);
                }
        }
    }

    @Override // io.protostuff.runtime.o
    public final void c(io.protostuff.p pVar, Object obj) {
        switch (this.d) {
            case 0:
                try {
                    boolean z10 = this.f10239f;
                    Field field = this.f10238e;
                    int i9 = this.f10140a;
                    if (z10) {
                        pVar.k(i9, field.getChar(obj));
                        return;
                    }
                    Character ch2 = (Character) field.get(obj);
                    if (ch2 != null) {
                        pVar.k(i9, ch2.charValue());
                        return;
                    }
                    return;
                } catch (Exception e3) {
                    throw new RuntimeException(e3);
                }
            case 1:
                try {
                    boolean z11 = this.f10239f;
                    Field field2 = this.f10238e;
                    int i10 = this.f10140a;
                    if (z11) {
                        pVar.k(i10, field2.getShort(obj));
                        return;
                    }
                    Short sh = (Short) field2.get(obj);
                    if (sh != null) {
                        pVar.k(i10, sh.shortValue());
                        return;
                    }
                    return;
                } catch (Exception e10) {
                    throw new RuntimeException(e10);
                }
            case 2:
                try {
                    boolean z12 = this.f10239f;
                    Field field3 = this.f10238e;
                    int i11 = this.f10140a;
                    if (z12) {
                        pVar.k(i11, field3.getByte(obj));
                        return;
                    }
                    Byte b4 = (Byte) field3.get(obj);
                    if (b4 != null) {
                        pVar.k(i11, b4.byteValue());
                        return;
                    }
                    return;
                } catch (Exception e11) {
                    throw new RuntimeException(e11);
                }
            case 3:
                try {
                    boolean z13 = this.f10239f;
                    Field field4 = this.f10238e;
                    int i12 = this.f10140a;
                    if (z13) {
                        pVar.g(i12, field4.getInt(obj));
                        return;
                    }
                    Integer num = (Integer) field4.get(obj);
                    if (num != null) {
                        pVar.g(i12, num.intValue());
                        return;
                    }
                    return;
                } catch (Exception e12) {
                    throw new RuntimeException(e12);
                }
            case 4:
                try {
                    boolean z14 = this.f10239f;
                    Field field5 = this.f10238e;
                    int i13 = this.f10140a;
                    if (z14) {
                        pVar.h(i13, field5.getLong(obj));
                        return;
                    }
                    Long l4 = (Long) field5.get(obj);
                    if (l4 != null) {
                        pVar.h(i13, l4.longValue());
                        return;
                    }
                    return;
                } catch (Exception e13) {
                    throw new RuntimeException(e13);
                }
            case 5:
                try {
                    boolean z15 = this.f10239f;
                    Field field6 = this.f10238e;
                    int i14 = this.f10140a;
                    if (z15) {
                        pVar.f(field6.getFloat(obj), i14);
                        return;
                    }
                    Float f3 = (Float) field6.get(obj);
                    if (f3 != null) {
                        pVar.f(f3.floatValue(), i14);
                        return;
                    }
                    return;
                } catch (Exception e14) {
                    throw new RuntimeException(e14);
                }
            case 6:
                try {
                    boolean z16 = this.f10239f;
                    Field field7 = this.f10238e;
                    int i15 = this.f10140a;
                    if (z16) {
                        pVar.d(i15, field7.getDouble(obj));
                        return;
                    }
                    Double d = (Double) field7.get(obj);
                    if (d != null) {
                        pVar.d(i15, d.doubleValue());
                        return;
                    }
                    return;
                } catch (Exception e15) {
                    throw new RuntimeException(e15);
                }
            default:
                try {
                    boolean z17 = this.f10239f;
                    Field field8 = this.f10238e;
                    int i16 = this.f10140a;
                    if (z17) {
                        pVar.a(i16, field8.getBoolean(obj));
                        return;
                    }
                    Boolean bool = (Boolean) field8.get(obj);
                    if (bool != null) {
                        pVar.a(i16, bool.booleanValue());
                        return;
                    }
                    return;
                } catch (Exception e16) {
                    throw new RuntimeException(e16);
                }
        }
    }
}
