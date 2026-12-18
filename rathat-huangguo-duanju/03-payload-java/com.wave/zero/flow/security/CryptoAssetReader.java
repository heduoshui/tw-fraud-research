package com.wave.zero.flow.security;

import android.content.Context;
import com.nmmedit.protect.NativeUtil;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import org.conscrypt.BuildConfig;

/* JADX INFO: loaded from: <analysis-host>/samples/s2/child/stage/classes1.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0012\n\u0000\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J+\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000bH\u0007¢\u0006\u0002\u0010\rJ\u001a\u0010\u000e\u001a\u0004\u0018\u00010\t2\u0006\u0010\u000f\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\tH\u0002¨\u0006\u0010"}, d2 = {"Lcom/wave/zero/flow/security/CryptoAssetReader;", BuildConfig.FLAVOR, "<init>", "()V", "initAndDecrypt", BuildConfig.FLAVOR, "context", "Landroid/content/Context;", "xorKey", BuildConfig.FLAVOR, "mappingPairs", BuildConfig.FLAVOR, BuildConfig.FLAVOR, "(Landroid/content/Context;[B[Ljava/lang/String;)V", "decryptZM26", "data", "app_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class CryptoAssetReader {
    public static final CryptoAssetReader INSTANCE;

    static {
        NativeUtil.classesInit0(51);
        INSTANCE = new CryptoAssetReader();
    }

    private CryptoAssetReader() {
    }

    private final native byte[] decryptZM26(byte[] data, byte[] xorKey);

    @JvmStatic
    public static final native void initAndDecrypt(Context context, byte[] xorKey, String[] mappingPairs);
}
