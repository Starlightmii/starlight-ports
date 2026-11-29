package com.google.android.gms.internal.amapi;

import com.allawn.cryptography.util.cbor.CborTagType;
import java.io.IOException;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
final class zzaqp implements zzatd {
    private final zzaqo zza;
    private int zzb;
    private int zzc;
    private int zzd = 0;

    private zzaqp(zzaqo zzaqoVar) {
        this.zza = zzaqoVar;
        zzaqoVar.zze = this;
    }

    private final Object zzQ(zzauf zzaufVar, Class cls, zzaqy zzaqyVar) throws IOException {
        zzauf zzaufVar2 = zzauf.zza;
        switch (zzaufVar.ordinal()) {
            case 0:
                return Double.valueOf(zza());
            case 1:
                return Float.valueOf(zzb());
            case 2:
                return Long.valueOf(zzl());
            case 3:
                return Long.valueOf(zzo());
            case 4:
                return Integer.valueOf(zzg());
            case 5:
                return Long.valueOf(zzk());
            case 6:
                return Integer.valueOf(zzf());
            case 7:
                return Boolean.valueOf(zzO());
            case 8:
                return zzs();
            case 9:
            default:
                throw new IllegalArgumentException("unsupported field type.");
            case 10:
                zzV(2);
                return zzR(zzata.zza().zzb(cls), zzaqyVar);
            case 11:
                return zzp();
            case 12:
                return Integer.valueOf(zzj());
            case 13:
                return Integer.valueOf(zze());
            case 14:
                return Integer.valueOf(zzh());
            case 15:
                return Long.valueOf(zzm());
            case 16:
                return Integer.valueOf(zzi());
            case 17:
                return Long.valueOf(zzn());
        }
    }

    private final Object zzR(zzate zzateVar, zzaqy zzaqyVar) throws IOException {
        Object objZze = zzateVar.zze();
        zzT(objZze, zzateVar, zzaqyVar);
        zzateVar.zzf(objZze);
        return objZze;
    }

    private final void zzS(Object obj, zzate zzateVar, zzaqy zzaqyVar) throws IOException {
        int i9 = this.zzc;
        this.zzc = ((this.zzb >>> 3) << 3) | 4;
        try {
            zzateVar.zzh(obj, this, zzaqyVar);
            if (this.zzb != this.zzc) {
                throw new zzasa("Failed to parse the message.");
            }
            this.zzc = i9;
        } catch (Throwable th) {
            this.zzc = i9;
            throw th;
        }
    }

    private final void zzT(Object obj, zzate zzateVar, zzaqy zzaqyVar) throws IOException {
        zzaqo zzaqoVar = this.zza;
        int iZzp = zzaqoVar.zzp();
        zzaqoVar.zzN();
        int iZze = zzaqoVar.zze(iZzp);
        zzaqoVar.zza++;
        zzateVar.zzh(obj, this, zzaqyVar);
        zzaqoVar.zzB(0);
        zzaqoVar.zza--;
        zzaqoVar.zzC(iZze);
    }

    private final void zzU(int i9) throws IOException {
        if (this.zza.zzd() != i9) {
            throw new zzasa("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
        }
    }

    private final void zzV(int i9) throws IOException {
        if ((this.zzb & 7) != i9) {
            throw new zzarz("Protocol message tag had invalid wire type.");
        }
    }

    private static final void zzW(int i9) throws IOException {
        if ((i9 & 3) != 0) {
            throw new zzasa("Failed to parse the message.");
        }
    }

    private static final void zzX(int i9) throws IOException {
        if ((i9 & 7) != 0) {
            throw new zzasa("Failed to parse the message.");
        }
    }

    public static zzaqp zzq(zzaqo zzaqoVar) {
        Object obj = zzaqoVar.zze;
        return obj != null ? (zzaqp) obj : new zzaqp(zzaqoVar);
    }

    @Override // com.google.android.gms.internal.amapi.zzatd
    public final void zzA(List list) throws IOException {
        int iZzo;
        int iZzo2;
        if (list instanceof zzasf) {
            zzasf zzasfVar = (zzasf) list;
            int i9 = this.zzb & 7;
            if (i9 != 1) {
                if (i9 != 2) {
                    throw new zzarz("Protocol message tag had invalid wire type.");
                }
                zzaqo zzaqoVar = this.zza;
                int iZzp = zzaqoVar.zzp();
                zzX(iZzp);
                int iZzd = iZzp + zzaqoVar.zzd();
                do {
                    zzasfVar.zzf(zzaqoVar.zzq());
                } while (zzaqoVar.zzd() < iZzd);
                return;
            }
            do {
                zzaqo zzaqoVar2 = this.zza;
                zzasfVar.zzf(zzaqoVar2.zzq());
                if (zzaqoVar2.zzE()) {
                    return;
                } else {
                    iZzo2 = zzaqoVar2.zzo();
                }
            } while (iZzo2 == this.zzb);
        } else {
            int i10 = this.zzb & 7;
            if (i10 != 1) {
                if (i10 != 2) {
                    throw new zzarz("Protocol message tag had invalid wire type.");
                }
                zzaqo zzaqoVar3 = this.zza;
                int iZzp2 = zzaqoVar3.zzp();
                zzX(iZzp2);
                int iZzd2 = iZzp2 + zzaqoVar3.zzd();
                do {
                    list.add(Long.valueOf(zzaqoVar3.zzq()));
                } while (zzaqoVar3.zzd() < iZzd2);
                return;
            }
            do {
                zzaqo zzaqoVar4 = this.zza;
                list.add(Long.valueOf(zzaqoVar4.zzq()));
                if (zzaqoVar4.zzE()) {
                    return;
                } else {
                    iZzo = zzaqoVar4.zzo();
                }
            } while (iZzo == this.zzb);
            iZzo2 = iZzo;
        }
        this.zzd = iZzo2;
    }

    @Override // com.google.android.gms.internal.amapi.zzatd
    public final void zzB(List list) throws IOException {
        int iZzo;
        int iZzo2;
        if (list instanceof zzarf) {
            zzarf zzarfVar = (zzarf) list;
            int i9 = this.zzb & 7;
            if (i9 == 2) {
                zzaqo zzaqoVar = this.zza;
                int iZzp = zzaqoVar.zzp();
                zzW(iZzp);
                int iZzd = zzaqoVar.zzd() + iZzp;
                do {
                    zzarfVar.zzf(zzaqoVar.zzc());
                } while (zzaqoVar.zzd() < iZzd);
                return;
            }
            if (i9 != 5) {
                throw new zzarz("Protocol message tag had invalid wire type.");
            }
            do {
                zzaqo zzaqoVar2 = this.zza;
                zzarfVar.zzf(zzaqoVar2.zzc());
                if (zzaqoVar2.zzE()) {
                    return;
                } else {
                    iZzo2 = zzaqoVar2.zzo();
                }
            } while (iZzo2 == this.zzb);
        } else {
            int i10 = this.zzb & 7;
            if (i10 == 2) {
                zzaqo zzaqoVar3 = this.zza;
                int iZzp2 = zzaqoVar3.zzp();
                zzW(iZzp2);
                int iZzd2 = zzaqoVar3.zzd() + iZzp2;
                do {
                    list.add(Float.valueOf(zzaqoVar3.zzc()));
                } while (zzaqoVar3.zzd() < iZzd2);
                return;
            }
            if (i10 != 5) {
                throw new zzarz("Protocol message tag had invalid wire type.");
            }
            do {
                zzaqo zzaqoVar4 = this.zza;
                list.add(Float.valueOf(zzaqoVar4.zzc()));
                if (zzaqoVar4.zzE()) {
                    return;
                } else {
                    iZzo = zzaqoVar4.zzo();
                }
            } while (iZzo == this.zzb);
            iZzo2 = iZzo;
        }
        this.zzd = iZzo2;
    }

    @Override // com.google.android.gms.internal.amapi.zzatd
    @Deprecated
    public final void zzC(List list, zzate zzateVar, zzaqy zzaqyVar) throws IOException {
        int iZzo;
        int i9 = this.zzb;
        if ((i9 & 7) != 3) {
            throw new zzarz("Protocol message tag had invalid wire type.");
        }
        do {
            Object objZze = zzateVar.zze();
            zzS(objZze, zzateVar, zzaqyVar);
            zzateVar.zzf(objZze);
            list.add(objZze);
            zzaqo zzaqoVar = this.zza;
            if (zzaqoVar.zzE() || this.zzd != 0) {
                return;
            } else {
                iZzo = zzaqoVar.zzo();
            }
        } while (iZzo == i9);
        this.zzd = iZzo;
    }

    @Override // com.google.android.gms.internal.amapi.zzatd
    public final void zzD(List list) throws IOException {
        int iZzo;
        int iZzo2;
        if (list instanceof zzarn) {
            zzarn zzarnVar = (zzarn) list;
            int i9 = this.zzb & 7;
            if (i9 != 0) {
                if (i9 != 2) {
                    throw new zzarz("Protocol message tag had invalid wire type.");
                }
                zzaqo zzaqoVar = this.zza;
                int iZzd = zzaqoVar.zzd() + zzaqoVar.zzp();
                do {
                    zzarnVar.zzh(zzaqoVar.zzh());
                } while (zzaqoVar.zzd() < iZzd);
                zzU(iZzd);
                return;
            }
            do {
                zzaqo zzaqoVar2 = this.zza;
                zzarnVar.zzh(zzaqoVar2.zzh());
                if (zzaqoVar2.zzE()) {
                    return;
                } else {
                    iZzo2 = zzaqoVar2.zzo();
                }
            } while (iZzo2 == this.zzb);
        } else {
            int i10 = this.zzb & 7;
            if (i10 != 0) {
                if (i10 != 2) {
                    throw new zzarz("Protocol message tag had invalid wire type.");
                }
                zzaqo zzaqoVar3 = this.zza;
                int iZzd2 = zzaqoVar3.zzd() + zzaqoVar3.zzp();
                do {
                    list.add(Integer.valueOf(zzaqoVar3.zzh()));
                } while (zzaqoVar3.zzd() < iZzd2);
                zzU(iZzd2);
                return;
            }
            do {
                zzaqo zzaqoVar4 = this.zza;
                list.add(Integer.valueOf(zzaqoVar4.zzh()));
                if (zzaqoVar4.zzE()) {
                    return;
                } else {
                    iZzo = zzaqoVar4.zzo();
                }
            } while (iZzo == this.zzb);
            iZzo2 = iZzo;
        }
        this.zzd = iZzo2;
    }

    @Override // com.google.android.gms.internal.amapi.zzatd
    public final void zzE(List list) throws IOException {
        int iZzo;
        int iZzo2;
        if (list instanceof zzasf) {
            zzasf zzasfVar = (zzasf) list;
            int i9 = this.zzb & 7;
            if (i9 != 0) {
                if (i9 != 2) {
                    throw new zzarz("Protocol message tag had invalid wire type.");
                }
                zzaqo zzaqoVar = this.zza;
                int iZzd = zzaqoVar.zzd() + zzaqoVar.zzp();
                do {
                    zzasfVar.zzf(zzaqoVar.zzr());
                } while (zzaqoVar.zzd() < iZzd);
                zzU(iZzd);
                return;
            }
            do {
                zzaqo zzaqoVar2 = this.zza;
                zzasfVar.zzf(zzaqoVar2.zzr());
                if (zzaqoVar2.zzE()) {
                    return;
                } else {
                    iZzo2 = zzaqoVar2.zzo();
                }
            } while (iZzo2 == this.zzb);
        } else {
            int i10 = this.zzb & 7;
            if (i10 != 0) {
                if (i10 != 2) {
                    throw new zzarz("Protocol message tag had invalid wire type.");
                }
                zzaqo zzaqoVar3 = this.zza;
                int iZzd2 = zzaqoVar3.zzd() + zzaqoVar3.zzp();
                do {
                    list.add(Long.valueOf(zzaqoVar3.zzr()));
                } while (zzaqoVar3.zzd() < iZzd2);
                zzU(iZzd2);
                return;
            }
            do {
                zzaqo zzaqoVar4 = this.zza;
                list.add(Long.valueOf(zzaqoVar4.zzr()));
                if (zzaqoVar4.zzE()) {
                    return;
                } else {
                    iZzo = zzaqoVar4.zzo();
                }
            } while (iZzo == this.zzb);
            iZzo2 = iZzo;
        }
        this.zzd = iZzo2;
    }

    @Override // com.google.android.gms.internal.amapi.zzatd
    public final void zzF(Map map, zzasj zzasjVar, zzaqy zzaqyVar) throws IOException {
        zzV(2);
        zzaqo zzaqoVar = this.zza;
        int iZze = zzaqoVar.zze(zzaqoVar.zzp());
        Object obj = zzasjVar.zzd;
        Object objZzQ = zzasjVar.zzb;
        Object objZzQ2 = obj;
        while (true) {
            try {
                int iZzc = zzc();
                if (iZzc == Integer.MAX_VALUE || zzaqoVar.zzE()) {
                    break;
                }
                if (iZzc == 1) {
                    objZzQ = zzQ(zzasjVar.zza, null, null);
                } else if (iZzc != 2) {
                    try {
                        if (!zzP()) {
                            throw new zzasa("Unable to parse map entry.");
                        }
                    } catch (zzarz e3) {
                        if (!zzP()) {
                            throw new zzasa("Unable to parse map entry.", e3);
                        }
                    }
                } else {
                    objZzQ2 = zzQ(zzasjVar.zzc, obj.getClass(), zzaqyVar);
                }
            } catch (Throwable th) {
                this.zza.zzC(iZze);
                throw th;
            }
        }
        map.put(objZzQ, objZzQ2);
        this.zza.zzC(iZze);
    }

    @Override // com.google.android.gms.internal.amapi.zzatd
    public final void zzG(List list, zzate zzateVar, zzaqy zzaqyVar) throws IOException {
        int iZzo;
        int i9 = this.zzb;
        if ((i9 & 7) != 2) {
            throw new zzarz("Protocol message tag had invalid wire type.");
        }
        do {
            list.add(zzR(zzateVar, zzaqyVar));
            zzaqo zzaqoVar = this.zza;
            if (zzaqoVar.zzE() || this.zzd != 0) {
                return;
            } else {
                iZzo = zzaqoVar.zzo();
            }
        } while (iZzo == i9);
        this.zzd = iZzo;
    }

    @Override // com.google.android.gms.internal.amapi.zzatd
    public final void zzH(List list) throws IOException {
        int iZzo;
        int iZzo2;
        if (list instanceof zzarn) {
            zzarn zzarnVar = (zzarn) list;
            int i9 = this.zzb & 7;
            if (i9 == 2) {
                zzaqo zzaqoVar = this.zza;
                int iZzp = zzaqoVar.zzp();
                zzW(iZzp);
                int iZzd = zzaqoVar.zzd() + iZzp;
                do {
                    zzarnVar.zzh(zzaqoVar.zzm());
                } while (zzaqoVar.zzd() < iZzd);
                return;
            }
            if (i9 != 5) {
                throw new zzarz("Protocol message tag had invalid wire type.");
            }
            do {
                zzaqo zzaqoVar2 = this.zza;
                zzarnVar.zzh(zzaqoVar2.zzm());
                if (zzaqoVar2.zzE()) {
                    return;
                } else {
                    iZzo2 = zzaqoVar2.zzo();
                }
            } while (iZzo2 == this.zzb);
        } else {
            int i10 = this.zzb & 7;
            if (i10 == 2) {
                zzaqo zzaqoVar3 = this.zza;
                int iZzp2 = zzaqoVar3.zzp();
                zzW(iZzp2);
                int iZzd2 = zzaqoVar3.zzd() + iZzp2;
                do {
                    list.add(Integer.valueOf(zzaqoVar3.zzm()));
                } while (zzaqoVar3.zzd() < iZzd2);
                return;
            }
            if (i10 != 5) {
                throw new zzarz("Protocol message tag had invalid wire type.");
            }
            do {
                zzaqo zzaqoVar4 = this.zza;
                list.add(Integer.valueOf(zzaqoVar4.zzm()));
                if (zzaqoVar4.zzE()) {
                    return;
                } else {
                    iZzo = zzaqoVar4.zzo();
                }
            } while (iZzo == this.zzb);
            iZzo2 = iZzo;
        }
        this.zzd = iZzo2;
    }

    @Override // com.google.android.gms.internal.amapi.zzatd
    public final void zzI(List list) throws IOException {
        int iZzo;
        int iZzo2;
        if (list instanceof zzasf) {
            zzasf zzasfVar = (zzasf) list;
            int i9 = this.zzb & 7;
            if (i9 != 1) {
                if (i9 != 2) {
                    throw new zzarz("Protocol message tag had invalid wire type.");
                }
                zzaqo zzaqoVar = this.zza;
                int iZzp = zzaqoVar.zzp();
                zzX(iZzp);
                int iZzd = iZzp + zzaqoVar.zzd();
                do {
                    zzasfVar.zzf(zzaqoVar.zzv());
                } while (zzaqoVar.zzd() < iZzd);
                return;
            }
            do {
                zzaqo zzaqoVar2 = this.zza;
                zzasfVar.zzf(zzaqoVar2.zzv());
                if (zzaqoVar2.zzE()) {
                    return;
                } else {
                    iZzo2 = zzaqoVar2.zzo();
                }
            } while (iZzo2 == this.zzb);
        } else {
            int i10 = this.zzb & 7;
            if (i10 != 1) {
                if (i10 != 2) {
                    throw new zzarz("Protocol message tag had invalid wire type.");
                }
                zzaqo zzaqoVar3 = this.zza;
                int iZzp2 = zzaqoVar3.zzp();
                zzX(iZzp2);
                int iZzd2 = iZzp2 + zzaqoVar3.zzd();
                do {
                    list.add(Long.valueOf(zzaqoVar3.zzv()));
                } while (zzaqoVar3.zzd() < iZzd2);
                return;
            }
            do {
                zzaqo zzaqoVar4 = this.zza;
                list.add(Long.valueOf(zzaqoVar4.zzv()));
                if (zzaqoVar4.zzE()) {
                    return;
                } else {
                    iZzo = zzaqoVar4.zzo();
                }
            } while (iZzo == this.zzb);
            iZzo2 = iZzo;
        }
        this.zzd = iZzo2;
    }

    @Override // com.google.android.gms.internal.amapi.zzatd
    public final void zzJ(List list) throws IOException {
        int iZzo;
        int iZzo2;
        if (list instanceof zzarn) {
            zzarn zzarnVar = (zzarn) list;
            int i9 = this.zzb & 7;
            if (i9 != 0) {
                if (i9 != 2) {
                    throw new zzarz("Protocol message tag had invalid wire type.");
                }
                zzaqo zzaqoVar = this.zza;
                int iZzd = zzaqoVar.zzd() + zzaqoVar.zzp();
                do {
                    zzarnVar.zzh(zzaqoVar.zzn());
                } while (zzaqoVar.zzd() < iZzd);
                zzU(iZzd);
                return;
            }
            do {
                zzaqo zzaqoVar2 = this.zza;
                zzarnVar.zzh(zzaqoVar2.zzn());
                if (zzaqoVar2.zzE()) {
                    return;
                } else {
                    iZzo2 = zzaqoVar2.zzo();
                }
            } while (iZzo2 == this.zzb);
        } else {
            int i10 = this.zzb & 7;
            if (i10 != 0) {
                if (i10 != 2) {
                    throw new zzarz("Protocol message tag had invalid wire type.");
                }
                zzaqo zzaqoVar3 = this.zza;
                int iZzd2 = zzaqoVar3.zzd() + zzaqoVar3.zzp();
                do {
                    list.add(Integer.valueOf(zzaqoVar3.zzn()));
                } while (zzaqoVar3.zzd() < iZzd2);
                zzU(iZzd2);
                return;
            }
            do {
                zzaqo zzaqoVar4 = this.zza;
                list.add(Integer.valueOf(zzaqoVar4.zzn()));
                if (zzaqoVar4.zzE()) {
                    return;
                } else {
                    iZzo = zzaqoVar4.zzo();
                }
            } while (iZzo == this.zzb);
            iZzo2 = iZzo;
        }
        this.zzd = iZzo2;
    }

    @Override // com.google.android.gms.internal.amapi.zzatd
    public final void zzK(List list) throws IOException {
        int iZzo;
        int iZzo2;
        if (list instanceof zzasf) {
            zzasf zzasfVar = (zzasf) list;
            int i9 = this.zzb & 7;
            if (i9 != 0) {
                if (i9 != 2) {
                    throw new zzarz("Protocol message tag had invalid wire type.");
                }
                zzaqo zzaqoVar = this.zza;
                int iZzd = zzaqoVar.zzd() + zzaqoVar.zzp();
                do {
                    zzasfVar.zzf(zzaqoVar.zzw());
                } while (zzaqoVar.zzd() < iZzd);
                zzU(iZzd);
                return;
            }
            do {
                zzaqo zzaqoVar2 = this.zza;
                zzasfVar.zzf(zzaqoVar2.zzw());
                if (zzaqoVar2.zzE()) {
                    return;
                } else {
                    iZzo2 = zzaqoVar2.zzo();
                }
            } while (iZzo2 == this.zzb);
        } else {
            int i10 = this.zzb & 7;
            if (i10 != 0) {
                if (i10 != 2) {
                    throw new zzarz("Protocol message tag had invalid wire type.");
                }
                zzaqo zzaqoVar3 = this.zza;
                int iZzd2 = zzaqoVar3.zzd() + zzaqoVar3.zzp();
                do {
                    list.add(Long.valueOf(zzaqoVar3.zzw()));
                } while (zzaqoVar3.zzd() < iZzd2);
                zzU(iZzd2);
                return;
            }
            do {
                zzaqo zzaqoVar4 = this.zza;
                list.add(Long.valueOf(zzaqoVar4.zzw()));
                if (zzaqoVar4.zzE()) {
                    return;
                } else {
                    iZzo = zzaqoVar4.zzo();
                }
            } while (iZzo == this.zzb);
            iZzo2 = iZzo;
        }
        this.zzd = iZzo2;
    }

    public final void zzL(List list, boolean z10) throws IOException {
        int iZzo;
        int iZzo2;
        if ((this.zzb & 7) != 2) {
            throw new zzarz("Protocol message tag had invalid wire type.");
        }
        if ((list instanceof zzasc) && !z10) {
            zzasc zzascVar = (zzasc) list;
            do {
                zzp();
                zzascVar.zzb();
                zzaqo zzaqoVar = this.zza;
                if (zzaqoVar.zzE()) {
                    return;
                } else {
                    iZzo2 = zzaqoVar.zzo();
                }
            } while (iZzo2 == this.zzb);
        } else {
            do {
                list.add(z10 ? zzs() : zzr());
                zzaqo zzaqoVar2 = this.zza;
                if (zzaqoVar2.zzE()) {
                    return;
                } else {
                    iZzo = zzaqoVar2.zzo();
                }
            } while (iZzo == this.zzb);
            iZzo2 = iZzo;
        }
        this.zzd = iZzo2;
    }

    @Override // com.google.android.gms.internal.amapi.zzatd
    public final void zzM(List list) throws IOException {
        int iZzo;
        int iZzo2;
        if (list instanceof zzarn) {
            zzarn zzarnVar = (zzarn) list;
            int i9 = this.zzb & 7;
            if (i9 != 0) {
                if (i9 != 2) {
                    throw new zzarz("Protocol message tag had invalid wire type.");
                }
                zzaqo zzaqoVar = this.zza;
                int iZzd = zzaqoVar.zzd() + zzaqoVar.zzp();
                do {
                    zzarnVar.zzh(zzaqoVar.zzp());
                } while (zzaqoVar.zzd() < iZzd);
                zzU(iZzd);
                return;
            }
            do {
                zzaqo zzaqoVar2 = this.zza;
                zzarnVar.zzh(zzaqoVar2.zzp());
                if (zzaqoVar2.zzE()) {
                    return;
                } else {
                    iZzo2 = zzaqoVar2.zzo();
                }
            } while (iZzo2 == this.zzb);
        } else {
            int i10 = this.zzb & 7;
            if (i10 != 0) {
                if (i10 != 2) {
                    throw new zzarz("Protocol message tag had invalid wire type.");
                }
                zzaqo zzaqoVar3 = this.zza;
                int iZzd2 = zzaqoVar3.zzd() + zzaqoVar3.zzp();
                do {
                    list.add(Integer.valueOf(zzaqoVar3.zzp()));
                } while (zzaqoVar3.zzd() < iZzd2);
                zzU(iZzd2);
                return;
            }
            do {
                zzaqo zzaqoVar4 = this.zza;
                list.add(Integer.valueOf(zzaqoVar4.zzp()));
                if (zzaqoVar4.zzE()) {
                    return;
                } else {
                    iZzo = zzaqoVar4.zzo();
                }
            } while (iZzo == this.zzb);
            iZzo2 = iZzo;
        }
        this.zzd = iZzo2;
    }

    @Override // com.google.android.gms.internal.amapi.zzatd
    public final void zzN(List list) throws IOException {
        int iZzo;
        int iZzo2;
        if (list instanceof zzasf) {
            zzasf zzasfVar = (zzasf) list;
            int i9 = this.zzb & 7;
            if (i9 != 0) {
                if (i9 != 2) {
                    throw new zzarz("Protocol message tag had invalid wire type.");
                }
                zzaqo zzaqoVar = this.zza;
                int iZzd = zzaqoVar.zzd() + zzaqoVar.zzp();
                do {
                    zzasfVar.zzf(zzaqoVar.zzx());
                } while (zzaqoVar.zzd() < iZzd);
                zzU(iZzd);
                return;
            }
            do {
                zzaqo zzaqoVar2 = this.zza;
                zzasfVar.zzf(zzaqoVar2.zzx());
                if (zzaqoVar2.zzE()) {
                    return;
                } else {
                    iZzo2 = zzaqoVar2.zzo();
                }
            } while (iZzo2 == this.zzb);
        } else {
            int i10 = this.zzb & 7;
            if (i10 != 0) {
                if (i10 != 2) {
                    throw new zzarz("Protocol message tag had invalid wire type.");
                }
                zzaqo zzaqoVar3 = this.zza;
                int iZzd2 = zzaqoVar3.zzd() + zzaqoVar3.zzp();
                do {
                    list.add(Long.valueOf(zzaqoVar3.zzx()));
                } while (zzaqoVar3.zzd() < iZzd2);
                zzU(iZzd2);
                return;
            }
            do {
                zzaqo zzaqoVar4 = this.zza;
                list.add(Long.valueOf(zzaqoVar4.zzx()));
                if (zzaqoVar4.zzE()) {
                    return;
                } else {
                    iZzo = zzaqoVar4.zzo();
                }
            } while (iZzo == this.zzb);
            iZzo2 = iZzo;
        }
        this.zzd = iZzo2;
    }

    @Override // com.google.android.gms.internal.amapi.zzatd
    public final boolean zzO() throws IOException {
        zzV(0);
        return this.zza.zzF();
    }

    public final boolean zzP() throws IOException {
        int i9;
        zzaqo zzaqoVar = this.zza;
        if (zzaqoVar.zzE() || (i9 = this.zzb) == this.zzc) {
            return false;
        }
        return zzaqoVar.zzG(i9);
    }

    @Override // com.google.android.gms.internal.amapi.zzatd
    public final double zza() throws IOException {
        zzV(1);
        return this.zza.zzb();
    }

    @Override // com.google.android.gms.internal.amapi.zzatd
    public final float zzb() throws IOException {
        zzV(5);
        return this.zza.zzc();
    }

    @Override // com.google.android.gms.internal.amapi.zzatd
    public final int zzc() throws IOException {
        int iZzo = this.zzd;
        if (iZzo != 0) {
            this.zzb = iZzo;
            this.zzd = 0;
        } else {
            iZzo = this.zza.zzo();
            this.zzb = iZzo;
        }
        return (iZzo == 0 || iZzo == this.zzc) ? CborTagType.MAX_VALUE : iZzo >>> 3;
    }

    @Override // com.google.android.gms.internal.amapi.zzatd
    public final int zzd() {
        return this.zzb;
    }

    @Override // com.google.android.gms.internal.amapi.zzatd
    public final int zze() throws IOException {
        zzV(0);
        return this.zza.zzf();
    }

    @Override // com.google.android.gms.internal.amapi.zzatd
    public final int zzf() throws IOException {
        zzV(5);
        return this.zza.zzg();
    }

    @Override // com.google.android.gms.internal.amapi.zzatd
    public final int zzg() throws IOException {
        zzV(0);
        return this.zza.zzh();
    }

    @Override // com.google.android.gms.internal.amapi.zzatd
    public final int zzh() throws IOException {
        zzV(5);
        return this.zza.zzm();
    }

    @Override // com.google.android.gms.internal.amapi.zzatd
    public final int zzi() throws IOException {
        zzV(0);
        return this.zza.zzn();
    }

    @Override // com.google.android.gms.internal.amapi.zzatd
    public final int zzj() throws IOException {
        zzV(0);
        return this.zza.zzp();
    }

    @Override // com.google.android.gms.internal.amapi.zzatd
    public final long zzk() throws IOException {
        zzV(1);
        return this.zza.zzq();
    }

    @Override // com.google.android.gms.internal.amapi.zzatd
    public final long zzl() throws IOException {
        zzV(0);
        return this.zza.zzr();
    }

    @Override // com.google.android.gms.internal.amapi.zzatd
    public final long zzm() throws IOException {
        zzV(1);
        return this.zza.zzv();
    }

    @Override // com.google.android.gms.internal.amapi.zzatd
    public final long zzn() throws IOException {
        zzV(0);
        return this.zza.zzw();
    }

    @Override // com.google.android.gms.internal.amapi.zzatd
    public final long zzo() throws IOException {
        zzV(0);
        return this.zza.zzx();
    }

    @Override // com.google.android.gms.internal.amapi.zzatd
    public final zzaqj zzp() throws IOException {
        zzV(2);
        return this.zza.zzy();
    }

    @Override // com.google.android.gms.internal.amapi.zzatd
    public final String zzr() throws IOException {
        zzV(2);
        return this.zza.zzz();
    }

    @Override // com.google.android.gms.internal.amapi.zzatd
    public final String zzs() throws IOException {
        zzV(2);
        return this.zza.zzA();
    }

    @Override // com.google.android.gms.internal.amapi.zzatd
    public final void zzt(Object obj, zzate zzateVar, zzaqy zzaqyVar) throws IOException {
        zzV(3);
        zzS(obj, zzateVar, zzaqyVar);
    }

    @Override // com.google.android.gms.internal.amapi.zzatd
    public final void zzu(Object obj, zzate zzateVar, zzaqy zzaqyVar) throws IOException {
        zzV(2);
        zzT(obj, zzateVar, zzaqyVar);
    }

    @Override // com.google.android.gms.internal.amapi.zzatd
    public final void zzv(List list) throws IOException {
        int iZzo;
        int iZzo2;
        if (list instanceof zzapz) {
            zzapz zzapzVar = (zzapz) list;
            int i9 = this.zzb & 7;
            if (i9 != 0) {
                if (i9 != 2) {
                    throw new zzarz("Protocol message tag had invalid wire type.");
                }
                zzaqo zzaqoVar = this.zza;
                int iZzd = zzaqoVar.zzd() + zzaqoVar.zzp();
                do {
                    zzapzVar.zze(zzaqoVar.zzF());
                } while (zzaqoVar.zzd() < iZzd);
                zzU(iZzd);
                return;
            }
            do {
                zzaqo zzaqoVar2 = this.zza;
                zzapzVar.zze(zzaqoVar2.zzF());
                if (zzaqoVar2.zzE()) {
                    return;
                } else {
                    iZzo2 = zzaqoVar2.zzo();
                }
            } while (iZzo2 == this.zzb);
        } else {
            int i10 = this.zzb & 7;
            if (i10 != 0) {
                if (i10 != 2) {
                    throw new zzarz("Protocol message tag had invalid wire type.");
                }
                zzaqo zzaqoVar3 = this.zza;
                int iZzd2 = zzaqoVar3.zzd() + zzaqoVar3.zzp();
                do {
                    list.add(Boolean.valueOf(zzaqoVar3.zzF()));
                } while (zzaqoVar3.zzd() < iZzd2);
                zzU(iZzd2);
                return;
            }
            do {
                zzaqo zzaqoVar4 = this.zza;
                list.add(Boolean.valueOf(zzaqoVar4.zzF()));
                if (zzaqoVar4.zzE()) {
                    return;
                } else {
                    iZzo = zzaqoVar4.zzo();
                }
            } while (iZzo == this.zzb);
            iZzo2 = iZzo;
        }
        this.zzd = iZzo2;
    }

    @Override // com.google.android.gms.internal.amapi.zzatd
    public final void zzw(List list) throws IOException {
        int iZzo;
        if ((this.zzb & 7) != 2) {
            throw new zzarz("Protocol message tag had invalid wire type.");
        }
        do {
            list.add(zzp());
            zzaqo zzaqoVar = this.zza;
            if (zzaqoVar.zzE()) {
                return;
            } else {
                iZzo = zzaqoVar.zzo();
            }
        } while (iZzo == this.zzb);
        this.zzd = iZzo;
    }

    @Override // com.google.android.gms.internal.amapi.zzatd
    public final void zzx(List list) throws IOException {
        int iZzo;
        int iZzo2;
        if (list instanceof zzaqv) {
            zzaqv zzaqvVar = (zzaqv) list;
            int i9 = this.zzb & 7;
            if (i9 != 1) {
                if (i9 != 2) {
                    throw new zzarz("Protocol message tag had invalid wire type.");
                }
                zzaqo zzaqoVar = this.zza;
                int iZzp = zzaqoVar.zzp();
                zzX(iZzp);
                int iZzd = iZzp + zzaqoVar.zzd();
                do {
                    zzaqvVar.zzf(zzaqoVar.zzb());
                } while (zzaqoVar.zzd() < iZzd);
                return;
            }
            do {
                zzaqo zzaqoVar2 = this.zza;
                zzaqvVar.zzf(zzaqoVar2.zzb());
                if (zzaqoVar2.zzE()) {
                    return;
                } else {
                    iZzo2 = zzaqoVar2.zzo();
                }
            } while (iZzo2 == this.zzb);
        } else {
            int i10 = this.zzb & 7;
            if (i10 != 1) {
                if (i10 != 2) {
                    throw new zzarz("Protocol message tag had invalid wire type.");
                }
                zzaqo zzaqoVar3 = this.zza;
                int iZzp2 = zzaqoVar3.zzp();
                zzX(iZzp2);
                int iZzd2 = iZzp2 + zzaqoVar3.zzd();
                do {
                    list.add(Double.valueOf(zzaqoVar3.zzb()));
                } while (zzaqoVar3.zzd() < iZzd2);
                return;
            }
            do {
                zzaqo zzaqoVar4 = this.zza;
                list.add(Double.valueOf(zzaqoVar4.zzb()));
                if (zzaqoVar4.zzE()) {
                    return;
                } else {
                    iZzo = zzaqoVar4.zzo();
                }
            } while (iZzo == this.zzb);
            iZzo2 = iZzo;
        }
        this.zzd = iZzo2;
    }

    @Override // com.google.android.gms.internal.amapi.zzatd
    public final void zzy(List list) throws IOException {
        int iZzo;
        int iZzo2;
        if (list instanceof zzarn) {
            zzarn zzarnVar = (zzarn) list;
            int i9 = this.zzb & 7;
            if (i9 != 0) {
                if (i9 != 2) {
                    throw new zzarz("Protocol message tag had invalid wire type.");
                }
                zzaqo zzaqoVar = this.zza;
                int iZzd = zzaqoVar.zzd() + zzaqoVar.zzp();
                do {
                    zzarnVar.zzh(zzaqoVar.zzf());
                } while (zzaqoVar.zzd() < iZzd);
                zzU(iZzd);
                return;
            }
            do {
                zzaqo zzaqoVar2 = this.zza;
                zzarnVar.zzh(zzaqoVar2.zzf());
                if (zzaqoVar2.zzE()) {
                    return;
                } else {
                    iZzo2 = zzaqoVar2.zzo();
                }
            } while (iZzo2 == this.zzb);
        } else {
            int i10 = this.zzb & 7;
            if (i10 != 0) {
                if (i10 != 2) {
                    throw new zzarz("Protocol message tag had invalid wire type.");
                }
                zzaqo zzaqoVar3 = this.zza;
                int iZzd2 = zzaqoVar3.zzd() + zzaqoVar3.zzp();
                do {
                    list.add(Integer.valueOf(zzaqoVar3.zzf()));
                } while (zzaqoVar3.zzd() < iZzd2);
                zzU(iZzd2);
                return;
            }
            do {
                zzaqo zzaqoVar4 = this.zza;
                list.add(Integer.valueOf(zzaqoVar4.zzf()));
                if (zzaqoVar4.zzE()) {
                    return;
                } else {
                    iZzo = zzaqoVar4.zzo();
                }
            } while (iZzo == this.zzb);
            iZzo2 = iZzo;
        }
        this.zzd = iZzo2;
    }

    @Override // com.google.android.gms.internal.amapi.zzatd
    public final void zzz(List list) throws IOException {
        int iZzo;
        int iZzo2;
        if (list instanceof zzarn) {
            zzarn zzarnVar = (zzarn) list;
            int i9 = this.zzb & 7;
            if (i9 == 2) {
                zzaqo zzaqoVar = this.zza;
                int iZzp = zzaqoVar.zzp();
                zzW(iZzp);
                int iZzd = zzaqoVar.zzd() + iZzp;
                do {
                    zzarnVar.zzh(zzaqoVar.zzg());
                } while (zzaqoVar.zzd() < iZzd);
                return;
            }
            if (i9 != 5) {
                throw new zzarz("Protocol message tag had invalid wire type.");
            }
            do {
                zzaqo zzaqoVar2 = this.zza;
                zzarnVar.zzh(zzaqoVar2.zzg());
                if (zzaqoVar2.zzE()) {
                    return;
                } else {
                    iZzo2 = zzaqoVar2.zzo();
                }
            } while (iZzo2 == this.zzb);
        } else {
            int i10 = this.zzb & 7;
            if (i10 == 2) {
                zzaqo zzaqoVar3 = this.zza;
                int iZzp2 = zzaqoVar3.zzp();
                zzW(iZzp2);
                int iZzd2 = zzaqoVar3.zzd() + iZzp2;
                do {
                    list.add(Integer.valueOf(zzaqoVar3.zzg()));
                } while (zzaqoVar3.zzd() < iZzd2);
                return;
            }
            if (i10 != 5) {
                throw new zzarz("Protocol message tag had invalid wire type.");
            }
            do {
                zzaqo zzaqoVar4 = this.zza;
                list.add(Integer.valueOf(zzaqoVar4.zzg()));
                if (zzaqoVar4.zzE()) {
                    return;
                } else {
                    iZzo = zzaqoVar4.zzo();
                }
            } while (iZzo == this.zzb);
            iZzo2 = iZzo;
        }
        this.zzd = iZzo2;
    }
}
