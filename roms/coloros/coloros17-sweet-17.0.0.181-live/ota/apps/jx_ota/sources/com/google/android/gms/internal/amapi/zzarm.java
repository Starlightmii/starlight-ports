package com.google.android.gms.internal.amapi;

import androidx.view.e;
import com.allawn.cryptography.util.cbor.CborTagType;
import com.google.android.gms.internal.amapi.zzarh;
import com.google.android.gms.internal.amapi.zzarm;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes.dex */
public abstract class zzarm<MessageType extends zzarm<MessageType, BuilderType>, BuilderType extends zzarh<MessageType, BuilderType>> extends zzaps<MessageType, BuilderType> {
    private static final Map zzb = new ConcurrentHashMap();
    public static final /* synthetic */ int zzd = 0;
    private int zze = -1;
    protected zzatt zzc = zzatt.zzc();

    public static zzart zzaA() {
        return zzatb.zze();
    }

    public static zzart zzaB(zzart zzartVar) {
        int size = zzartVar.size();
        return zzartVar.zzd(size + size);
    }

    public static Object zzaD(Method method, Object obj, Object... objArr) {
        try {
            return method.invoke(obj, objArr);
        } catch (IllegalAccessException e3) {
            throw new RuntimeException("Couldn't use Java reflection to implement protocol message reflection.", e3);
        } catch (InvocationTargetException e10) {
            Throwable cause = e10.getCause();
            if (cause instanceof RuntimeException) {
                throw ((RuntimeException) cause);
            }
            if (cause instanceof Error) {
                throw ((Error) cause);
            }
            throw new RuntimeException("Unexpected exception thrown by generated accessor method.", cause);
        }
    }

    public static Object zzaE(zzasr zzasrVar, String str, Object[] objArr) {
        return new zzatc(zzasrVar, str, objArr);
    }

    public static void zzaH(Class cls, zzarm zzarmVar) {
        zzarmVar.zzaG();
        zzb.put(cls, zzarmVar);
    }

    public static zzarm zzau(Class cls) {
        Map map = zzb;
        zzarm zzarmVar = (zzarm) map.get(cls);
        if (zzarmVar == null) {
            try {
                Class.forName(cls.getName(), true, cls.getClassLoader());
                zzarmVar = (zzarm) map.get(cls);
            } catch (ClassNotFoundException e3) {
                throw new IllegalStateException("Class initialization cannot fail.", e3);
            }
        }
        if (zzarmVar == null) {
            zzarmVar = (zzarm) ((zzarm) zzatz.zze(cls)).zzf(6, null, null);
            if (zzarmVar == null) {
                throw new IllegalStateException();
            }
            map.put(cls, zzarmVar);
        }
        return zzarmVar;
    }

    public static zzarm zzaw(zzarm zzarmVar, zzaqj zzaqjVar) throws zzasa {
        int i9 = zzaqy.zzb;
        int i10 = zzapw.zza;
        zzaqy zzaqyVar = zzaqy.zza;
        zzaqo zzaqoVarZzf = zzaqjVar.zzf();
        zzarm zzarmVarZzav = zzarmVar.zzav();
        try {
            zzate zzateVarZzb = zzata.zza().zzb(zzarmVarZzav.getClass());
            zzateVarZzb.zzh(zzarmVarZzav, zzaqp.zzq(zzaqoVarZzf), zzaqyVar);
            zzateVarZzb.zzf(zzarmVarZzav);
            zzaqoVarZzf.zzB(0);
            zzd(zzarmVarZzav);
            zzd(zzarmVarZzav);
            return zzarmVarZzav;
        } catch (zzasa e3) {
            if (e3.zzb()) {
                throw new zzasa(e3);
            }
            throw e3;
        } catch (zzatr e10) {
            throw e10.zza();
        } catch (IOException e11) {
            if (e11.getCause() instanceof zzasa) {
                throw ((zzasa) e11.getCause());
            }
            throw new zzasa(e11);
        } catch (RuntimeException e12) {
            if (e12.getCause() instanceof zzasa) {
                throw ((zzasa) e12.getCause());
            }
            throw e12;
        }
    }

    public static zzarm zzax(zzarm zzarmVar, byte[] bArr) throws zzasa {
        int length = bArr.length;
        int i9 = zzaqy.zzb;
        int i10 = zzapw.zza;
        zzarm zzarmVarZze = zze(zzarmVar, bArr, 0, length, zzaqy.zza);
        zzd(zzarmVarZze);
        return zzarmVarZze;
    }

    public static zzarq zzay() {
        return zzarn.zzf();
    }

    public static zzarq zzaz(zzarq zzarqVar) {
        int size = zzarqVar.size();
        return zzarqVar.zzd(size + size);
    }

    private final int zzc(zzate zzateVar) {
        return zzata.zza().zzb(getClass()).zza(this);
    }

    private static zzarm zzd(zzarm zzarmVar) throws zzasa {
        if (zzarmVar == null || zzg(zzarmVar, true)) {
            return zzarmVar;
        }
        throw new zzatr(zzarmVar).zza();
    }

    private static zzarm zze(zzarm zzarmVar, byte[] bArr, int i9, int i10, zzaqy zzaqyVar) throws zzasa {
        if (i10 == 0) {
            return zzarmVar;
        }
        zzarm zzarmVarZzav = zzarmVar.zzav();
        try {
            zzate zzateVarZzb = zzata.zza().zzb(zzarmVarZzav.getClass());
            zzateVarZzb.zzi(zzarmVarZzav, bArr, 0, i10, new zzapx(zzaqyVar));
            zzateVarZzb.zzf(zzarmVarZzav);
            return zzarmVarZzav;
        } catch (zzasa e3) {
            if (e3.zzb()) {
                throw new zzasa(e3);
            }
            throw e3;
        } catch (zzatr e10) {
            throw e10.zza();
        } catch (IOException e11) {
            if (e11.getCause() instanceof zzasa) {
                throw ((zzasa) e11.getCause());
            }
            throw new zzasa(e11);
        } catch (IndexOutOfBoundsException unused) {
            throw new zzasa("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean zzg(zzarm zzarmVar, boolean z10) {
        byte bByteValue = ((Byte) zzarmVar.zzf(1, null, null)).byteValue();
        if (bByteValue == 1) {
            return true;
        }
        if (bByteValue == 0) {
            return false;
        }
        boolean zZzl = zzata.zza().zzb(zzarmVar.getClass()).zzl(zzarmVar);
        if (z10) {
            zzarmVar.zzf(2, true != zZzl ? null : zzarmVar, null);
        }
        return zZzl;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        return zzata.zza().zzb(getClass()).zzk(this, (zzarm) obj);
    }

    public final int hashCode() {
        if (zzaK()) {
            return zzaq();
        }
        int i9 = this.zza;
        if (i9 != 0) {
            return i9;
        }
        int iZzaq = zzaq();
        this.zza = iZzaq;
        return iZzaq;
    }

    public final String toString() {
        return zzast.zza(this, super.toString());
    }

    @Override // com.google.android.gms.internal.amapi.zzasr
    public final zzasy zzaC() {
        return (zzasy) zzf(7, null, null);
    }

    public final void zzaF() {
        zzata.zza().zzb(getClass()).zzf(this);
        zzaG();
    }

    public final void zzaG() {
        this.zze &= CborTagType.MAX_VALUE;
    }

    public final void zzaI(int i9) {
        this.zze = (this.zze & Integer.MIN_VALUE) | CborTagType.MAX_VALUE;
    }

    public final boolean zzaK() {
        return (this.zze & Integer.MIN_VALUE) != 0;
    }

    @Override // com.google.android.gms.internal.amapi.zzasr
    public final /* synthetic */ zzasq zzaL() {
        return (zzarh) zzf(5, null, null);
    }

    @Override // com.google.android.gms.internal.amapi.zzasr
    public final void zzaM(zzaqt zzaqtVar) throws IOException {
        zzata.zza().zzb(getClass()).zzj(this, zzaqu.zza(zzaqtVar));
    }

    @Override // com.google.android.gms.internal.amapi.zzass
    public final /* synthetic */ zzasr zzaN() {
        return (zzarm) zzf(6, null, null);
    }

    @Override // com.google.android.gms.internal.amapi.zzass
    public final boolean zzaO() {
        return zzg(this, true);
    }

    @Override // com.google.android.gms.internal.amapi.zzaps
    public final int zzam(zzate zzateVar) {
        if (zzaK()) {
            int iZza = zzateVar.zza(this);
            if (iZza >= 0) {
                return iZza;
            }
            throw new IllegalStateException(e.f(iZza, "serialized size must be non-negative, was "));
        }
        int i9 = this.zze & CborTagType.MAX_VALUE;
        if (i9 != Integer.MAX_VALUE) {
            return i9;
        }
        int iZza2 = zzateVar.zza(this);
        if (iZza2 < 0) {
            throw new IllegalStateException(e.f(iZza2, "serialized size must be non-negative, was "));
        }
        this.zze = (this.zze & Integer.MIN_VALUE) | iZza2;
        return iZza2;
    }

    public final int zzaq() {
        return zzata.zza().zzb(getClass()).zzb(this);
    }

    @Override // com.google.android.gms.internal.amapi.zzasr
    public final int zzar() {
        if (zzaK()) {
            int iZzc = zzc(null);
            if (iZzc >= 0) {
                return iZzc;
            }
            throw new IllegalStateException(e.f(iZzc, "serialized size must be non-negative, was "));
        }
        int iZzc2 = this.zze & CborTagType.MAX_VALUE;
        if (iZzc2 == Integer.MAX_VALUE) {
            iZzc2 = zzc(null);
            if (iZzc2 < 0) {
                throw new IllegalStateException(e.f(iZzc2, "serialized size must be non-negative, was "));
            }
            this.zze = (this.zze & Integer.MIN_VALUE) | iZzc2;
        }
        return iZzc2;
    }

    public final zzarh zzas() {
        return (zzarh) zzf(5, null, null);
    }

    public final zzarh zzat() {
        zzarh zzarhVar = (zzarh) zzf(5, null, null);
        zzarhVar.zzz(this);
        return zzarhVar;
    }

    public final zzarm zzav() {
        return (zzarm) zzf(4, null, null);
    }

    public abstract Object zzf(int i9, Object obj, Object obj2);
}
