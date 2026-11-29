package com.google.android.gms.internal.amapi;

import com.google.android.gms.internal.amapi.zzarh;
import com.google.android.gms.internal.amapi.zzarm;

/* JADX INFO: loaded from: classes.dex */
public class zzarh<MessageType extends zzarm<MessageType, BuilderType>, BuilderType extends zzarh<MessageType, BuilderType>> extends zzapr<MessageType, BuilderType> {
    protected zzarm zza;
    private final zzarm zzb;

    public zzarh(MessageType messagetype) {
        this.zzb = messagetype;
        if (messagetype.zzaK()) {
            throw new IllegalArgumentException("Default instance must be immutable.");
        }
        this.zza = messagetype.zzav();
    }

    private static void zza(Object obj, Object obj2) {
        zzata.zza().zzb(obj.getClass()).zzg(obj, obj2);
    }

    public final MessageType zzA() {
        MessageType messagetype = (MessageType) zzC();
        if (messagetype.zzaO()) {
            return messagetype;
        }
        throw new zzatr(messagetype);
    }

    @Override // com.google.android.gms.internal.amapi.zzasq
    /* JADX INFO: renamed from: zzB, reason: merged with bridge method [inline-methods] */
    public MessageType zzC() {
        if (!this.zza.zzaK()) {
            return (MessageType) this.zza;
        }
        this.zza.zzaF();
        return (MessageType) this.zza;
    }

    public final void zzE() {
        if (this.zza.zzaK()) {
            return;
        }
        zzF();
    }

    public void zzF() {
        zzarm zzarmVarZzav = this.zzb.zzav();
        zza(zzarmVarZzav, this.zza);
        this.zza = zzarmVarZzav;
    }

    @Override // com.google.android.gms.internal.amapi.zzass
    public final /* synthetic */ zzasr zzaN() {
        throw null;
    }

    @Override // com.google.android.gms.internal.amapi.zzass
    public final boolean zzaO() {
        return zzarm.zzg(this.zza, false);
    }

    @Override // com.google.android.gms.internal.amapi.zzapr
    /* JADX INFO: renamed from: zzy, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
    public final zzarh zzw() {
        zzarh zzarhVar = (zzarh) this.zzb.zzf(5, null, null);
        zzarhVar.zza = zzC();
        return zzarhVar;
    }

    public final zzarh zzz(zzarm zzarmVar) {
        if (!this.zzb.equals(zzarmVar)) {
            if (!this.zza.zzaK()) {
                zzF();
            }
            zza(this.zza, zzarmVar);
        }
        return this;
    }
}
