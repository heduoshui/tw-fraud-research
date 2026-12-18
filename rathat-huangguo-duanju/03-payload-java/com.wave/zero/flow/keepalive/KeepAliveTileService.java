package com.wave.zero.flow.keepalive;

import android.service.quicksettings.TileService;
import com.nmmedit.protect.NativeUtil;
import kotlin.Metadata;
import org.conscrypt.BuildConfig;

/* JADX INFO: loaded from: <analysis-host>/samples/s2/child/stage/classes1.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\u0018\u0000 \t2\u00020\u0001:\u0001\u0005B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0003J\u000f\u0010\u0006\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0006\u0010\u0003J\u000f\u0010\u0007\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\u0003J\u000f\u0010\b\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\b\u0010\u0003¨\u0006\n"}, d2 = {"Lcom/wave/zero/flow/keepalive/KeepAliveTileService;", "Landroid/service/quicksettings/TileService;", "<init>", "()V", BuildConfig.FLAVOR, "aatfw", "onTileAdded", "onStartListening", "onClick", "ffxhxfettt", "app_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class KeepAliveTileService extends TileService {
    private static final String fgxivodr = "TileKeepAlive";

    static {
        NativeUtil.classesInit0(34);
        INSTANCE = new Companion(null);
    }

    private final native void aatfw();

    @Override // android.service.quicksettings.TileService
    public native void onClick();

    @Override // android.service.quicksettings.TileService
    public native void onStartListening();

    @Override // android.service.quicksettings.TileService
    public native void onTileAdded();
}
