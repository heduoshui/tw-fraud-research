package com.wave.zero.flow.security;

import android.content.Context;
import com.nmmedit.protect.NativeUtil;
import java.util.Map;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.JvmStatic;
import org.conscrypt.BuildConfig;

/* JADX INFO: loaded from: <analysis-host>/samples/s2/child/stage/classes1.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0012\n\u0002\b\u0004\n\u0002\u0010\u0011\n\u0002\b\u0007\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003JC\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\f2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00060\u0011H\u0007¢\u0006\u0002\u0010\u0012J*\u0010\u0013\u001a\u0004\u0018\u00010\f2\u0006\u0010\u0014\u001a\u00020\f2\u0006\u0010\u0015\u001a\u00020\f2\u0006\u0010\u0016\u001a\u00020\f2\u0006\u0010\u0017\u001a\u00020\u0006H\u0002R\u001a\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0018"}, d2 = {"Lcom/wave/zero/flow/security/AssetKeyDeriver;", BuildConfig.FLAVOR, "<init>", "()V", "REVERSE_MAP", BuildConfig.FLAVOR, BuildConfig.FLAVOR, "bootstrap", BuildConfig.FLAVOR, "context", "Landroid/content/Context;", "seed1", BuildConfig.FLAVOR, "seed2", "seed3", "seed4", "encNames", BuildConfig.FLAVOR, "(Landroid/content/Context;[B[B[B[B[Ljava/lang/String;)V", "decryptZM27", "data", "masterSeed", "pkgBytes", "logicalName", "app_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class AssetKeyDeriver {
    public static final AssetKeyDeriver INSTANCE;
    private static final Map<String, String> REVERSE_MAP;

    static {
        NativeUtil.classesInit0(57);
        INSTANCE = new AssetKeyDeriver();
        REVERSE_MAP = MapsKt.mapOf(TuplesKt.to("0.bt", "server_config.json"), TuplesKt.to("1.bt", "app_config.json"), TuplesKt.to("2.bt", "locateValues.json"), TuplesKt.to("3.bt", "monitor_config.json"));
    }

    private AssetKeyDeriver() {
    }

    @JvmStatic
    public static final native void bootstrap(Context context, byte[] seed1, byte[] seed2, byte[] seed3, byte[] seed4, String[] encNames);

    private final native byte[] decryptZM27(byte[] data, byte[] masterSeed, byte[] pkgBytes, String logicalName);
}
