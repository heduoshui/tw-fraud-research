package com.wave.zero.flow.security;

import android.content.Context;
import com.nmmedit.protect.NativeUtil;
import java.security.SecureRandom;
import kotlin.Metadata;
import org.bouncycastle.crypto.params.Ed25519PrivateKeyParameters;
import org.bouncycastle.crypto.params.Ed25519PublicKeyParameters;
import org.conscrypt.BuildConfig;

/* JADX INFO: loaded from: <analysis-host>/samples/s2/child/stage/classes1.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0012\n\u0002\b\u0007\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\u0011\u001a\u00020\u000eJ\u000e\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u0015J\u0006\u0010\u0016\u001a\u00020\u0005J\u000e\u0010\u0017\u001a\u00020\u00052\u0006\u0010\u0018\u001a\u00020\u0019J\u0006\u0010\u001a\u001a\u00020\u0019J\b\u0010\u001b\u001a\u00020\u0013H\u0002J\u0010\u0010\u001c\u001a\u00020\u00052\u0006\u0010\u001d\u001a\u00020\u0019H\u0002J\u0010\u0010\u001e\u001a\u00020\u00192\u0006\u0010\u001f\u001a\u00020\u0005H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006 "}, d2 = {"Lcom/wave/zero/flow/security/Ed25519Auth;", BuildConfig.FLAVOR, "<init>", "()V", "TAG", BuildConfig.FLAVOR, "PREFS_NAME", "KEY_PRIV", "KEY_PUB", "privateKey", "Lorg/bouncycastle/crypto/params/Ed25519PrivateKeyParameters;", "publicKey", "Lorg/bouncycastle/crypto/params/Ed25519PublicKeyParameters;", "initialized", BuildConfig.FLAVOR, "secureRandom", "Ljava/security/SecureRandom;", "isInitialized", "init", BuildConfig.FLAVOR, "context", "Landroid/content/Context;", "getPublicKeyHex", "sign", "data", BuildConfig.FLAVOR, "generateNonce", "requireInitialized", "bytesToHex", "bytes", "hexToBytes", "hex", "app_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class Ed25519Auth {
    public static final Ed25519Auth INSTANCE;
    private static final String KEY_PRIV = "k_priv";
    private static final String KEY_PUB = "k_pub";
    private static final String PREFS_NAME = "rt_kp";
    private static final String TAG = "Ed25519Auth";
    private static volatile boolean initialized;
    private static volatile Ed25519PrivateKeyParameters privateKey;
    private static volatile Ed25519PublicKeyParameters publicKey;
    private static final SecureRandom secureRandom;

    static {
        NativeUtil.classesInit0(70);
        INSTANCE = new Ed25519Auth();
        secureRandom = new SecureRandom();
    }

    private Ed25519Auth() {
    }

    private final native String bytesToHex(byte[] bytes);

    private final native byte[] hexToBytes(String hex);

    private final native void requireInitialized();

    public final native byte[] generateNonce();

    public final native String getPublicKeyHex();

    public final native synchronized void init(Context context);

    public final native boolean isInitialized();

    public final native String sign(byte[] data);
}
