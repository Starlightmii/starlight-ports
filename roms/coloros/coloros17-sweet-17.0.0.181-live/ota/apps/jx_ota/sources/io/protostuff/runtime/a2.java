package io.protostuff.runtime;

import java.lang.reflect.Field;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.Date;

/* JADX INFO: loaded from: classes2.dex */
public final class a2 extends o {
    public final /* synthetic */ int d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Field f10022e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a2(int i9, String str, io.protostuff.t tVar, Field field, int i10) {
        super(i9, str, false, tVar);
        this.d = i10;
        switch (i10) {
            case 1:
                this.f10022e = field;
                super(i9, str, false, tVar);
                field.setAccessible(true);
                break;
            case 2:
                this.f10022e = field;
                super(i9, str, false, tVar);
                field.setAccessible(true);
                break;
            case 3:
                this.f10022e = field;
                super(i9, str, false, tVar);
                field.setAccessible(true);
                break;
            case 4:
                this.f10022e = field;
                super(i9, str, false, tVar);
                field.setAccessible(true);
                break;
            case 5:
                this.f10022e = field;
                super(i9, str, false, tVar);
                field.setAccessible(true);
                break;
            case 6:
                this.f10022e = field;
                super(i9, str, false, tVar);
                field.setAccessible(true);
                break;
            default:
                this.f10022e = field;
                field.setAccessible(true);
                break;
        }
    }

    @Override // io.protostuff.runtime.o
    public final void b(io.protostuff.b bVar, Object obj) {
        switch (this.d) {
            case 0:
                try {
                    this.f10022e.set(obj, bVar.g());
                    return;
                } catch (Exception e3) {
                    throw new RuntimeException(e3);
                }
            case 1:
                try {
                    this.f10022e.set(obj, bVar.f());
                    return;
                } catch (Exception e10) {
                    throw new RuntimeException(e10);
                }
            case 2:
                try {
                    this.f10022e.set(obj, new BigDecimal(bVar.q()));
                    return;
                } catch (Exception e11) {
                    throw new RuntimeException(e11);
                }
            case 3:
                try {
                    this.f10022e.set(obj, new BigInteger(bVar.f()));
                    return;
                } catch (Exception e12) {
                    throw new RuntimeException(e12);
                }
            case 4:
                try {
                    this.f10022e.set(obj, new Date(bVar.j()));
                    return;
                } catch (Exception e13) {
                    throw new RuntimeException(e13);
                }
            case 5:
                throw null;
            default:
                try {
                    this.f10022e.set(obj, bVar.q());
                    return;
                } catch (Exception e14) {
                    throw new RuntimeException(e14);
                }
        }
    }

    @Override // io.protostuff.runtime.o
    public final void c(io.protostuff.p pVar, Object obj) {
        switch (this.d) {
            case 0:
                try {
                    io.protostuff.c cVar = (io.protostuff.c) this.f10022e.get(obj);
                    if (cVar != null) {
                        int i9 = this.f10140a;
                        pVar.getClass();
                        pVar.b(i9, cVar.f9994a);
                        return;
                    }
                    return;
                } catch (Exception e3) {
                    throw new RuntimeException(e3);
                }
            case 1:
                try {
                    byte[] bArr = (byte[]) this.f10022e.get(obj);
                    if (bArr != null) {
                        pVar.b(this.f10140a, bArr);
                        return;
                    }
                    return;
                } catch (Exception e10) {
                    throw new RuntimeException(e10);
                }
            case 2:
                try {
                    BigDecimal bigDecimal = (BigDecimal) this.f10022e.get(obj);
                    if (bigDecimal != null) {
                        pVar.j(this.f10140a, bigDecimal.toString());
                        return;
                    }
                    return;
                } catch (Exception e11) {
                    throw new RuntimeException(e11);
                }
            case 3:
                try {
                    BigInteger bigInteger = (BigInteger) this.f10022e.get(obj);
                    if (bigInteger != null) {
                        pVar.b(this.f10140a, bigInteger.toByteArray());
                        return;
                    }
                    return;
                } catch (Exception e12) {
                    throw new RuntimeException(e12);
                }
            case 4:
                try {
                    Date date = (Date) this.f10022e.get(obj);
                    if (date != null) {
                        pVar.e(this.f10140a, date.getTime());
                        return;
                    }
                    return;
                } catch (Exception e13) {
                    throw new RuntimeException(e13);
                }
            case 5:
                try {
                    if (this.f10022e.get(obj) != null) {
                        throw null;
                    }
                    return;
                } catch (Exception e14) {
                    throw new RuntimeException(e14);
                }
            default:
                try {
                    CharSequence charSequence = (CharSequence) this.f10022e.get(obj);
                    if (charSequence != null) {
                        pVar.j(this.f10140a, charSequence);
                        return;
                    }
                    return;
                } catch (Exception e15) {
                    throw new RuntimeException(e15);
                }
        }
    }
}
