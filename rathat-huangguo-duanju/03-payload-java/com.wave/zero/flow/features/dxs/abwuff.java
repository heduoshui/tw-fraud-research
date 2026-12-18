package com.wave.zero.flow.features.dxs;

import android.content.Context;
import android.util.Base64;
import io.github.muntashirakon.crypto.spake2.Spake2Context;
import java.io.ByteArrayInputStream;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.math.BigInteger;
import java.net.InetSocketAddress;
import java.net.Socket;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.charset.Charset;
import java.security.InvalidKeyException;
import java.security.KeyManagementException;
import java.security.KeyPair;
import java.security.KeyPairGenerator;
import java.security.NoSuchAlgorithmException;
import java.security.Principal;
import java.security.PrivateKey;
import java.security.PublicKey;
import java.security.SecureRandom;
import java.security.cert.Certificate;
import java.security.cert.CertificateFactory;
import java.security.cert.X509Certificate;
import java.security.interfaces.RSAPublicKey;
import java.util.Arrays;
import java.util.Date;
import java.util.Locale;
import javax.crypto.Cipher;
import javax.crypto.Mac;
import javax.crypto.spec.GCMParameterSpec;
import javax.crypto.spec.SecretKeySpec;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLEngine;
import javax.net.ssl.SSLSocket;
import javax.net.ssl.X509ExtendedKeyManager;
import javax.net.ssl.X509TrustManager;
import javax.security.auth.Destroyable;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.io.ConstantsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import org.conscrypt.BuildConfig;
import org.conscrypt.Conscrypt;
import z.AbstractC0506ke;
import z.C0609n9;
import z.Hb;
import z.Nj;
import z.Sv;
import z.Uv;
import z.igrigdqlyy;
import z.rdhgeljl;

/* JADX INFO: compiled from: r8-map-id-77e5bad6e3581fc0db1f4314f7796430aed23b208090fe7f572af3a6af6aad65 */
/* JADX INFO: loaded from: <analysis-host>/samples/s2/child/stage/classes1.dex */
@Metadata(d1 = {"\u0000x\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0012\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000 (2\u00020\u0001:\u0003+4(B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0019\u0010\t\u001a\u0004\u0018\u00010\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\nJ'\u0010\u0012\u001a\u00020\u00112\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0015\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u0017\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u001f\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u0017\u001a\u00020\u00142\u0006\u0010\u001b\u001a\u00020\u0018H\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ'\u0010\"\u001a\u00020\u000f2\u0006\u0010\u001f\u001a\u00020\u000f2\u0006\u0010 \u001a\u00020\u000f2\u0006\u0010!\u001a\u00020\rH\u0002¢\u0006\u0004\b\"\u0010#J)\u0010(\u001a\u0004\u0018\u00010\u000f2\u0006\u0010$\u001a\u00020\u000f2\u0006\u0010%\u001a\u00020\u000f2\u0006\u0010'\u001a\u00020&H\u0002¢\u0006\u0004\b(\u0010)J)\u0010+\u001a\u0004\u0018\u00010\u000f2\u0006\u0010$\u001a\u00020\u000f2\u0006\u0010*\u001a\u00020\u000f2\u0006\u0010'\u001a\u00020&H\u0002¢\u0006\u0004\b+\u0010)J\u0017\u0010.\u001a\u00020\u000f2\u0006\u0010-\u001a\u00020,H\u0002¢\u0006\u0004\b.\u0010/J\u0017\u00100\u001a\u00020\u000f2\u0006\u0010-\u001a\u00020,H\u0002¢\u0006\u0004\b0\u0010/J\u0017\u00101\u001a\u00020\u000f2\u0006\u0010-\u001a\u00020,H\u0002¢\u0006\u0004\b1\u0010/J\u0017\u00104\u001a\u00020\u000f2\u0006\u00103\u001a\u000202H\u0002¢\u0006\u0004\b4\u00105J%\u0010;\u001a\u00020:2\u0006\u00107\u001a\u0002062\u0006\u00108\u001a\u00020\r2\u0006\u00109\u001a\u000206¢\u0006\u0004\b;\u0010<R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b+\u0010=¨\u0006>"}, d2 = {"Lcom/wave/zero/flow/features/dxs/abwuff;", BuildConfig.FLAVOR, "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Ljava/io/DataInputStream;", "input", "Lcom/wave/zero/flow/features/dxs/abwuff$abwuff;", "ajdxikfuw", "(Ljava/io/DataInputStream;)Lcom/wave/zero/flow/features/dxs/abwuff$abwuff;", "Ljava/io/DataOutputStream;", "output", BuildConfig.FLAVOR, Nj.KEY_TYPE, BuildConfig.FLAVOR, "payload", BuildConfig.FLAVOR, "ajlywc", "(Ljava/io/DataOutputStream;I[B)V", "Ljava/security/KeyPair;", "agdkcbl", "()Ljava/security/KeyPair;", "keyPair", "Ljava/security/cert/X509Certificate;", "ahdpsbxig", "(Ljava/security/KeyPair;)Ljava/security/cert/X509Certificate;", "cert", "Ljavax/net/ssl/SSLContext;", "afiwz", "(Ljava/security/KeyPair;Ljava/security/cert/X509Certificate;)Ljavax/net/ssl/SSLContext;", "ikm", "info", "length", "ahf", "([B[BI)[B", "key", "plaintext", BuildConfig.FLAVOR, "counter", "abwuff", "([B[BJ)[B", "ciphertext", "aatfw", "Ljava/security/interfaces/RSAPublicKey;", "publicKey", "adwzbugqk", "(Ljava/security/interfaces/RSAPublicKey;)[B", "afsjusblk", "afx", "Ljava/math/BigInteger;", "value", "acgpossk", "(Ljava/math/BigInteger;)[B", BuildConfig.FLAVOR, "host", "port", "pairCode", "Lcom/wave/zero/flow/features/dxs/abwuff$acgpossk;", "aitdjevuve", "(Ljava/lang/String;ILjava/lang/String;)Lcom/wave/zero/flow/features/dxs/abwuff$acgpossk;", "Landroid/content/Context;", "app_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class abwuff {
    private static final String acgpossk = "Spake2Client";
    private static final int adwzbugqk = 10000;
    private static final int afiwz = 10000;
    private static final String afsjusblk = "adb-label\u0000";
    private static final int afx = 64;

    /* JADX INFO: renamed from: aatfw, reason: from kotlin metadata */
    private final Context context;

    /* JADX INFO: renamed from: com.wave.zero.flow.features.dxs.abwuff$abwuff, reason: collision with other inner class name */
    /* JADX INFO: compiled from: r8-map-id-77e5bad6e3581fc0db1f4314f7796430aed23b208090fe7f572af3a6af6aad65 */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0005\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\b\b\u0082\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000b\u0010\nJ\u0010\u0010\f\u001a\u00020\u0005HÆ\u0003¢\u0006\u0004\b\f\u0010\rJ.\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u0005HÆ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0013\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0013\u0010\rJ\u001a\u0010\u0016\u001a\u00020\u00152\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\t\u0010\u0018\u001a\u0004\b\u0019\u0010\nR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000b\u0010\u0018\u001a\u0004\b\u001a\u0010\nR\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\f\u0010\u001b\u001a\u0004\b\u001c\u0010\r¨\u0006\u001d"}, d2 = {"Lcom/wave/zero/flow/features/dxs/abwuff$abwuff;", BuildConfig.FLAVOR, BuildConfig.FLAVOR, "version", Nj.KEY_TYPE, BuildConfig.FLAVOR, "payloadSize", "<init>", "(BBI)V", "aatfw", "()B", "abwuff", "acgpossk", "()I", "adwzbugqk", "(BBI)Lcom/wave/zero/flow/features/dxs/abwuff$abwuff;", BuildConfig.FLAVOR, "toString", "()Ljava/lang/String;", "hashCode", "other", BuildConfig.FLAVOR, "equals", "(Ljava/lang/Object;)Z", "B", "agdkcbl", "afx", "I", "afsjusblk", "app_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class C0010abwuff {

        /* JADX INFO: renamed from: aatfw, reason: from kotlin metadata */
        private final byte version;

        /* JADX INFO: renamed from: abwuff, reason: from kotlin metadata */
        private final byte type;

        /* JADX INFO: renamed from: acgpossk, reason: from kotlin metadata */
        private final int payloadSize;

        public C0010abwuff(byte b, byte b2, int i) {
            this.version = b;
            this.type = b2;
            this.payloadSize = i;
        }

        public static /* synthetic */ C0010abwuff afiwz(C0010abwuff c0010abwuff, byte b, byte b2, int i, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                b = c0010abwuff.version;
            }
            if ((i2 & 2) != 0) {
                b2 = c0010abwuff.type;
            }
            if ((i2 & 4) != 0) {
                i = c0010abwuff.payloadSize;
            }
            return c0010abwuff.adwzbugqk(b, b2, i);
        }

        /* JADX INFO: renamed from: aatfw, reason: from getter */
        public final byte getVersion() {
            return this.version;
        }

        /* JADX INFO: renamed from: abwuff, reason: from getter */
        public final byte getType() {
            return this.type;
        }

        /* JADX INFO: renamed from: acgpossk, reason: from getter */
        public final int getPayloadSize() {
            return this.payloadSize;
        }

        public final C0010abwuff adwzbugqk(byte version, byte type, int payloadSize) {
            return new C0010abwuff(version, type, payloadSize);
        }

        public final int afsjusblk() {
            return this.payloadSize;
        }

        public final byte afx() {
            return this.type;
        }

        public final byte agdkcbl() {
            return this.version;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof C0010abwuff)) {
                return false;
            }
            C0010abwuff c0010abwuff = (C0010abwuff) other;
            return this.version == c0010abwuff.version && this.type == c0010abwuff.type && this.payloadSize == c0010abwuff.payloadSize;
        }

        public int hashCode() {
            return Integer.hashCode(this.payloadSize) + ((Byte.hashCode(this.type) + (Byte.hashCode(this.version) * 31)) * 31);
        }

        public String toString() {
            byte b = this.version;
            byte b2 = this.type;
            return AbstractC0506ke.ajlywc(rdhgeljl.aitdjevuve("PacketHeader(version=", b, b2, ", type=", ", payloadSize="), this.payloadSize, ")");
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77e5bad6e3581fc0db1f4314f7796430aed23b208090fe7f572af3a6af6aad65 */
    @Metadata(d1 = {"\u00009\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J=\u0010\t\u001a\u00020\u00032\u0010\u0010\u0004\u001a\f\u0012\u0006\b\u0001\u0012\u00020\u0003\u0018\u00010\u00022\u0010\u0010\u0006\u001a\f\u0012\u0006\b\u0001\u0012\u00020\u0005\u0018\u00010\u00022\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ7\u0010\u000b\u001a\u0004\u0018\u00010\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00032\u0010\u0010\u0006\u001a\f\u0012\u0006\b\u0001\u0012\u00020\u0005\u0018\u00010\u00022\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u001f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\u00022\b\u0010\r\u001a\u0004\u0018\u00010\u0003H\u0016¢\u0006\u0004\b\u000f\u0010\u0010J3\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00022\b\u0010\u0004\u001a\u0004\u0018\u00010\u00032\u0010\u0010\u0006\u001a\f\u0012\u0006\b\u0001\u0012\u00020\u0005\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0011\u0010\u0012J!\u0010\u0015\u001a\n \u0014*\u0004\u0018\u00010\u00130\u00132\b\u0010\r\u001a\u0004\u0018\u00010\u0003H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J3\u0010\u0017\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00022\b\u0010\u0004\u001a\u0004\u0018\u00010\u00032\u0010\u0010\u0006\u001a\f\u0012\u0006\b\u0001\u0012\u00020\u0005\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0017\u0010\u0012J=\u0010\u001a\u001a\u00020\u00032\u0010\u0010\u0004\u001a\f\u0012\u0006\b\u0001\u0012\u00020\u0003\u0018\u00010\u00022\u0010\u0010\u0006\u001a\f\u0012\u0006\b\u0001\u0012\u00020\u0005\u0018\u00010\u00022\b\u0010\u0019\u001a\u0004\u0018\u00010\u0018H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ7\u0010\u001c\u001a\u0004\u0018\u00010\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00032\u0010\u0010\u0006\u001a\f\u0012\u0006\b\u0001\u0012\u00020\u0005\u0018\u00010\u00022\b\u0010\u0019\u001a\u0004\u0018\u00010\u0018H\u0016¢\u0006\u0004\b\u001c\u0010\u001d¨\u0006\u001e"}, d2 = {"com/wave/zero/flow/features/dxs/abwuff$adwzbugqk", "Ljavax/net/ssl/X509ExtendedKeyManager;", BuildConfig.FLAVOR, BuildConfig.FLAVOR, "keyType", "Ljava/security/Principal;", "issuers", "Ljava/net/Socket;", "socket", "chooseClientAlias", "([Ljava/lang/String;[Ljava/security/Principal;Ljava/net/Socket;)Ljava/lang/String;", "chooseServerAlias", "(Ljava/lang/String;[Ljava/security/Principal;Ljava/net/Socket;)Ljava/lang/String;", "alias", "Ljava/security/cert/X509Certificate;", "getCertificateChain", "(Ljava/lang/String;)[Ljava/security/cert/X509Certificate;", "getClientAliases", "(Ljava/lang/String;[Ljava/security/Principal;)[Ljava/lang/String;", "Ljava/security/PrivateKey;", "kotlin.jvm.PlatformType", "getPrivateKey", "(Ljava/lang/String;)Ljava/security/PrivateKey;", "getServerAliases", "Ljavax/net/ssl/SSLEngine;", "engine", "chooseEngineClientAlias", "([Ljava/lang/String;[Ljava/security/Principal;Ljavax/net/ssl/SSLEngine;)Ljava/lang/String;", "chooseEngineServerAlias", "(Ljava/lang/String;[Ljava/security/Principal;Ljavax/net/ssl/SSLEngine;)Ljava/lang/String;", "app_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class adwzbugqk extends X509ExtendedKeyManager {
        final /* synthetic */ X509Certificate aatfw;
        final /* synthetic */ KeyPair abwuff;

        public adwzbugqk(X509Certificate x509Certificate, KeyPair keyPair) {
            this.aatfw = x509Certificate;
            this.abwuff = keyPair;
        }

        @Override // javax.net.ssl.X509KeyManager
        public String chooseClientAlias(String[] keyType, Principal[] issuers, Socket socket) {
            return "k";
        }

        @Override // javax.net.ssl.X509ExtendedKeyManager
        public String chooseEngineClientAlias(String[] keyType, Principal[] issuers, SSLEngine engine) {
            return "k";
        }

        @Override // javax.net.ssl.X509ExtendedKeyManager
        public String chooseEngineServerAlias(String keyType, Principal[] issuers, SSLEngine engine) {
            return null;
        }

        @Override // javax.net.ssl.X509KeyManager
        public String chooseServerAlias(String keyType, Principal[] issuers, Socket socket) {
            return null;
        }

        @Override // javax.net.ssl.X509KeyManager
        public X509Certificate[] getCertificateChain(String alias) {
            return new X509Certificate[]{this.aatfw};
        }

        @Override // javax.net.ssl.X509KeyManager
        public String[] getClientAliases(String keyType, Principal[] issuers) {
            return null;
        }

        @Override // javax.net.ssl.X509KeyManager
        public PrivateKey getPrivateKey(String alias) {
            return this.abwuff.getPrivate();
        }

        @Override // javax.net.ssl.X509KeyManager
        public String[] getServerAliases(String keyType, Principal[] issuers) {
            return null;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77e5bad6e3581fc0db1f4314f7796430aed23b208090fe7f572af3a6af6aad65 */
    @Metadata(d1 = {"\u0000!\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J)\u0010\b\u001a\u00020\u00072\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00022\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0016¢\u0006\u0004\b\b\u0010\tJ)\u0010\n\u001a\u00020\u00072\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00022\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0016¢\u0006\u0004\b\n\u0010\tJ\u0015\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0016¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"com/wave/zero/flow/features/dxs/abwuff$afiwz", "Ljavax/net/ssl/X509TrustManager;", BuildConfig.FLAVOR, "Ljava/security/cert/X509Certificate;", "chain", BuildConfig.FLAVOR, "authType", BuildConfig.FLAVOR, "checkClientTrusted", "([Ljava/security/cert/X509Certificate;Ljava/lang/String;)V", "checkServerTrusted", "getAcceptedIssuers", "()[Ljava/security/cert/X509Certificate;", "app_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class afiwz implements X509TrustManager {
        @Override // javax.net.ssl.X509TrustManager
        public void checkClientTrusted(X509Certificate[] chain, String authType) {
        }

        @Override // javax.net.ssl.X509TrustManager
        public void checkServerTrusted(X509Certificate[] chain, String authType) {
        }

        @Override // javax.net.ssl.X509TrustManager
        public X509Certificate[] getAcceptedIssuers() {
            return new X509Certificate[0];
        }
    }

    public abwuff(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.context = context;
    }

    private final byte[] aatfw(byte[] key, byte[] ciphertext, long counter) {
        try {
            Cipher cipher = Cipher.getInstance("AES/GCM/NoPadding");
            cipher.init(2, new SecretKeySpec(key, "AES"), new GCMParameterSpec(128, ByteBuffer.allocate(12).order(ByteOrder.LITTLE_ENDIAN).putLong(counter).array()));
            return cipher.doFinal(ciphertext);
        } catch (Exception e) {
            rdhgeljl.awabjxeyau("AES解密错误: ", e.getMessage(), Hb.aatfw, acgpossk);
            return null;
        }
    }

    private final byte[] abwuff(byte[] key, byte[] plaintext, long counter) {
        try {
            Cipher cipher = Cipher.getInstance("AES/GCM/NoPadding");
            cipher.init(1, new SecretKeySpec(key, "AES"), new GCMParameterSpec(128, ByteBuffer.allocate(12).order(ByteOrder.LITTLE_ENDIAN).putLong(counter).array()));
            return cipher.doFinal(plaintext);
        } catch (Exception e) {
            rdhgeljl.awabjxeyau("AES加密错误: ", e.getMessage(), Hb.aatfw, acgpossk);
            return null;
        }
    }

    private final byte[] acgpossk(BigInteger value) {
        byte[] bArr = new byte[256];
        byte[] byteArray = value.toByteArray();
        int length = byteArray.length;
        for (int i = 0; i < length; i++) {
            if ((byteArray.length - 1) - i < 256) {
                bArr[(byteArray.length - 1) - i] = byteArray[i];
            }
        }
        return bArr;
    }

    private final byte[] adwzbugqk(RSAPublicKey publicKey) {
        byte[] bArr = new byte[ConstantsKt.DEFAULT_BUFFER_SIZE];
        bArr[0] = 0;
        byte[] bArrAfsjusblk = afsjusblk(publicKey);
        byte[] bytes = rdhgeljl.adwzbugqk(" ", this.context.getPackageName(), "\u0000").getBytes(Charsets.UTF_8);
        Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
        byte[] bArrPlus = ArraysKt.plus(bArrAfsjusblk, bytes);
        System.arraycopy(bArrPlus, 0, bArr, 1, Math.min(bArrPlus.length, 8191));
        return bArr;
    }

    private final SSLContext afiwz(KeyPair keyPair, X509Certificate cert) throws NoSuchAlgorithmException, KeyManagementException {
        SSLContext sSLContext = SSLContext.getInstance("TLSv1.3", Conscrypt.newProvider());
        sSLContext.init(new adwzbugqk[]{new adwzbugqk(cert, keyPair)}, new afiwz[]{new afiwz()}, new SecureRandom());
        Intrinsics.checkNotNull(sSLContext);
        return sSLContext;
    }

    private final byte[] afsjusblk(RSAPublicKey publicKey) {
        byte[] bArrEncode = Base64.encode(afx(publicKey), 2);
        Intrinsics.checkNotNullExpressionValue(bArrEncode, "encode(...)");
        return bArrEncode;
    }

    private final byte[] afx(RSAPublicKey publicKey) {
        BigInteger modulus = publicKey.getModulus();
        BigInteger publicExponent = publicKey.getPublicExponent();
        ByteBuffer byteBufferOrder = ByteBuffer.allocate(524).order(ByteOrder.LITTLE_ENDIAN);
        byteBufferOrder.putInt(64);
        BigInteger bigInteger = BigInteger.ZERO;
        BigInteger bit = bigInteger.setBit(32);
        byteBufferOrder.putInt(bit.subtract(modulus.mod(bit).modInverse(bit)).intValue());
        Intrinsics.checkNotNull(modulus);
        byteBufferOrder.put(acgpossk(modulus));
        BigInteger bigIntegerModPow = bigInteger.setBit(2048).mod(modulus).modPow(BigInteger.valueOf(2L), modulus);
        Intrinsics.checkNotNull(bigIntegerModPow);
        byteBufferOrder.put(acgpossk(bigIntegerModPow));
        byteBufferOrder.putInt(publicExponent.intValue());
        byte[] bArrArray = byteBufferOrder.array();
        Intrinsics.checkNotNullExpressionValue(bArrArray, "array(...)");
        return bArrArray;
    }

    private final KeyPair agdkcbl() throws NoSuchAlgorithmException {
        KeyPairGenerator keyPairGenerator = KeyPairGenerator.getInstance("RSA");
        keyPairGenerator.initialize(2048, new SecureRandom());
        KeyPair keyPairGenerateKeyPair = keyPairGenerator.generateKeyPair();
        Intrinsics.checkNotNullExpressionValue(keyPairGenerateKeyPair, "generateKeyPair(...)");
        return keyPairGenerateKeyPair;
    }

    private final X509Certificate ahdpsbxig(KeyPair keyPair) {
        Locale locale = Locale.getDefault();
        try {
            Locale.setDefault(Locale.ENGLISH);
            long jCurrentTimeMillis = System.currentTimeMillis();
            String str = "CN=" + this.context.getPackageName();
            Uv uvAdwzbugqk = new igrigdqlyy(new Sv(str), BigInteger.valueOf(jCurrentTimeMillis), new Date(jCurrentTimeMillis), new Date(jCurrentTimeMillis + 315360000000L), new Sv(str), keyPair.getPublic()).adwzbugqk(new C0609n9().aatfw(keyPair.getPrivate()));
            CertificateFactory certificateFactory = CertificateFactory.getInstance("X.509");
            byte[] encoded = uvAdwzbugqk.ffxhxfettt.getEncoded();
            Intrinsics.checkNotNullExpressionValue(encoded, "getEncoded(...)");
            Certificate certificateGenerateCertificate = certificateFactory.generateCertificate(new ByteArrayInputStream(encoded));
            Intrinsics.checkNotNull(certificateGenerateCertificate, "null cannot be cast to non-null type java.security.cert.X509Certificate");
            return (X509Certificate) certificateGenerateCertificate;
        } finally {
            Locale.setDefault(locale);
        }
    }

    private final byte[] ahf(byte[] ikm, byte[] info, int length) throws NoSuchAlgorithmException, InvalidKeyException {
        Mac mac = Mac.getInstance("HmacSHA256");
        mac.init(new SecretKeySpec(new byte[32], "HmacSHA256"));
        mac.init(new SecretKeySpec(mac.doFinal(ikm), "HmacSHA256"));
        mac.update(info);
        mac.update((byte) 1);
        byte[] bArrDoFinal = mac.doFinal();
        Intrinsics.checkNotNullExpressionValue(bArrDoFinal, "doFinal(...)");
        byte[] bArrCopyOf = Arrays.copyOf(bArrDoFinal, length);
        Intrinsics.checkNotNullExpressionValue(bArrCopyOf, "copyOf(...)");
        return bArrCopyOf;
    }

    private final C0010abwuff ajdxikfuw(DataInputStream input) throws IOException {
        byte[] bArr = new byte[6];
        input.readFully(bArr);
        ByteBuffer byteBufferOrder = ByteBuffer.wrap(bArr).order(ByteOrder.BIG_ENDIAN);
        byte b = byteBufferOrder.get();
        byte b2 = byteBufferOrder.get();
        int i = byteBufferOrder.getInt();
        if (b < 1 || i <= 0 || i > 65536) {
            return null;
        }
        return new C0010abwuff(b, b2, i);
    }

    private final void ajlywc(DataOutputStream output, int type, byte[] payload) throws IOException {
        ByteBuffer byteBufferOrder = ByteBuffer.allocate(6).order(ByteOrder.BIG_ENDIAN);
        byteBufferOrder.put((byte) 1);
        byteBufferOrder.put((byte) type);
        byteBufferOrder.putInt(payload.length);
        output.write(byteBufferOrder.array());
        output.write(payload);
        output.flush();
    }

    public final acgpossk aitdjevuve(String host, int port, String pairCode) {
        Socket socket;
        Spake2Context spake2Context;
        Intrinsics.checkNotNullParameter(host, "host");
        Intrinsics.checkNotNullParameter(pairCode, "pairCode");
        Destroyable destroyable = null;
        try {
            try {
                socket = new Socket();
                try {
                    socket.setTcpNoDelay(true);
                    socket.connect(new InetSocketAddress(host, port), 10000);
                    socket.setSoTimeout(10000);
                    KeyPair keyPairAgdkcbl = agdkcbl();
                    X509Certificate x509CertificateAhdpsbxig = ahdpsbxig(keyPairAgdkcbl);
                    Socket socketCreateSocket = afiwz(keyPairAgdkcbl, x509CertificateAhdpsbxig).getSocketFactory().createSocket(socket, host, port, true);
                    Intrinsics.checkNotNull(socketCreateSocket, "null cannot be cast to non-null type javax.net.ssl.SSLSocket");
                    SSLSocket sSLSocket = (SSLSocket) socketCreateSocket;
                    sSLSocket.setEnabledProtocols(new String[]{"TLSv1.3"});
                    sSLSocket.setSoTimeout(10000);
                    sSLSocket.startHandshake();
                    byte[] bArrExportKeyingMaterial = Conscrypt.exportKeyingMaterial(sSLSocket, afsjusblk, (byte[]) null, 64);
                    if (bArrExportKeyingMaterial != null && bArrExportKeyingMaterial.length == 64) {
                        Charset charset = Charsets.UTF_8;
                        byte[] bytes = pairCode.getBytes(charset);
                        Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
                        byte[] bArrPlus = ArraysKt.plus(bytes, bArrExportKeyingMaterial);
                        byte[] bytes2 = "adb pair client\u0000".getBytes(charset);
                        Intrinsics.checkNotNullExpressionValue(bytes2, "getBytes(...)");
                        byte[] bytes3 = "adb pair server\u0000".getBytes(charset);
                        Intrinsics.checkNotNullExpressionValue(bytes3, "getBytes(...)");
                        spake2Context = new Spake2Context(bytes2, bytes3);
                        try {
                            DataInputStream dataInputStream = new DataInputStream(sSLSocket.getInputStream());
                            DataOutputStream dataOutputStream = new DataOutputStream(sSLSocket.getOutputStream());
                            ajlywc(dataOutputStream, 0, spake2Context.generateMsg(bArrPlus));
                            C0010abwuff c0010abwuffAjdxikfuw = ajdxikfuw(dataInputStream);
                            if (c0010abwuffAjdxikfuw == null) {
                                acgpossk acgposskVar = new acgpossk(false, "Invalid SPAKE2 response header", null, null, 12, null);
                                spake2Context.destroy();
                                try {
                                    socket.close();
                                } catch (Exception unused) {
                                }
                                return acgposskVar;
                            }
                            if (c0010abwuffAjdxikfuw.afx() != 0) {
                                acgpossk acgposskVar2 = new acgpossk(false, "Unexpected SPAKE2 response type=" + ((int) c0010abwuffAjdxikfuw.afx()), null, null, 12, null);
                                spake2Context.destroy();
                                try {
                                    socket.close();
                                } catch (Exception unused2) {
                                }
                                return acgposskVar2;
                            }
                            byte[] bArr = new byte[c0010abwuffAjdxikfuw.afsjusblk()];
                            dataInputStream.readFully(bArr);
                            byte[] bArrProcessMsg = spake2Context.processMsg(bArr);
                            byte[] bytes4 = "adb pairing_auth aes-128-gcm key".getBytes(charset);
                            Intrinsics.checkNotNullExpressionValue(bytes4, "getBytes(...)");
                            byte[] bArrAhf = ahf(bArrProcessMsg, bytes4, 16);
                            PublicKey publicKey = keyPairAgdkcbl.getPublic();
                            Intrinsics.checkNotNull(publicKey, "null cannot be cast to non-null type java.security.interfaces.RSAPublicKey");
                            byte[] bArrAbwuff = abwuff(bArrAhf, adwzbugqk((RSAPublicKey) publicKey), 0L);
                            if (bArrAbwuff == null) {
                                acgpossk acgposskVar3 = new acgpossk(false, "AES-GCM encrypt failed", null, null, 12, null);
                                spake2Context.destroy();
                                try {
                                    socket.close();
                                } catch (Exception unused3) {
                                }
                                return acgposskVar3;
                            }
                            ajlywc(dataOutputStream, 1, bArrAbwuff);
                            C0010abwuff c0010abwuffAjdxikfuw2 = ajdxikfuw(dataInputStream);
                            if (c0010abwuffAjdxikfuw2 == null) {
                                acgpossk acgposskVar4 = new acgpossk(false, "Invalid PeerInfo response header", null, null, 12, null);
                                spake2Context.destroy();
                                try {
                                    socket.close();
                                } catch (Exception unused4) {
                                }
                                return acgposskVar4;
                            }
                            if (c0010abwuffAjdxikfuw2.afx() != 1) {
                                acgpossk acgposskVar5 = new acgpossk(false, "Unexpected PeerInfo response type=" + ((int) c0010abwuffAjdxikfuw2.afx()), null, null, 12, null);
                                spake2Context.destroy();
                                try {
                                    socket.close();
                                } catch (Exception unused5) {
                                }
                                return acgposskVar5;
                            }
                            byte[] bArr2 = new byte[c0010abwuffAjdxikfuw2.afsjusblk()];
                            dataInputStream.readFully(bArr2);
                            if (aatfw(bArrAhf, bArr2, 0L) == null) {
                                acgpossk acgposskVar6 = new acgpossk(false, "AES-GCM decrypt failed", null, null, 12, null);
                                spake2Context.destroy();
                                try {
                                    socket.close();
                                } catch (Exception unused6) {
                                }
                                return acgposskVar6;
                            }
                            Hb.aatfw.adwzbugqk(acgpossk, "SPAKE2配对成功");
                            acgpossk acgposskVar7 = new acgpossk(true, null, keyPairAgdkcbl, x509CertificateAhdpsbxig, 2, null);
                            spake2Context.destroy();
                            try {
                                socket.close();
                            } catch (Exception unused7) {
                            }
                            return acgposskVar7;
                        } catch (Exception e) {
                            e = e;
                            Hb.aatfw.afsjusblk(acgpossk, "配对失败: " + e.getMessage());
                            acgpossk acgposskVar8 = new acgpossk(false, e.getMessage(), null, null, 12, null);
                            if (spake2Context != null) {
                                spake2Context.destroy();
                            }
                            if (socket != null) {
                                try {
                                    socket.close();
                                } catch (Exception unused8) {
                                }
                            }
                            return acgposskVar8;
                        }
                    }
                    acgpossk acgposskVar9 = new acgpossk(false, "TLS keying material export failed", null, null, 12, null);
                    try {
                        socket.close();
                    } catch (Exception unused9) {
                    }
                    return acgposskVar9;
                } catch (Exception e2) {
                    e = e2;
                    spake2Context = null;
                } catch (Throwable th) {
                    th = th;
                    destroyable = null;
                    if (destroyable != null) {
                        destroyable.destroy();
                    }
                    if (socket != null) {
                        try {
                            socket.close();
                        } catch (Exception unused10) {
                        }
                    }
                    throw th;
                }
            } catch (Throwable th2) {
                th = th2;
            }
        } catch (Exception e3) {
            e = e3;
            spake2Context = null;
            socket = null;
        } catch (Throwable th3) {
            th = th3;
            destroyable = null;
            socket = null;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77e5bad6e3581fc0db1f4314f7796430aed23b208090fe7f572af3a6af6aad65 */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\b\n\u0002\b\u000e\b\u0086\b\u0018\u00002\u00020\u0001B3\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\f\u0010\rJ\u0012\u0010\u000e\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ\u0012\u0010\u0010\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0004\b\u0010\u0010\u0011J\u0012\u0010\u0012\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0004\b\u0012\u0010\u0013J>\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\bHÆ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0016\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0016\u0010\u000fJ\u0010\u0010\u0018\u001a\u00020\u0017HÖ\u0001¢\u0006\u0004\b\u0018\u0010\u0019J\u001a\u0010\u001b\u001a\u00020\u00022\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001b\u0010\u001cR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\f\u0010\u001d\u001a\u0004\b\u001e\u0010\rR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u001f\u001a\u0004\b \u0010\u000fR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0010\u0010!\u001a\u0004\b\"\u0010\u0011R\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b\u0012\u0010#\u001a\u0004\b$\u0010\u0013¨\u0006%"}, d2 = {"Lcom/wave/zero/flow/features/dxs/abwuff$acgpossk;", BuildConfig.FLAVOR, BuildConfig.FLAVOR, Nj.KEY_SUCCESS, BuildConfig.FLAVOR, "error", "Ljava/security/KeyPair;", "keyPair", "Ljava/security/cert/X509Certificate;", "certificate", "<init>", "(ZLjava/lang/String;Ljava/security/KeyPair;Ljava/security/cert/X509Certificate;)V", "aatfw", "()Z", "abwuff", "()Ljava/lang/String;", "acgpossk", "()Ljava/security/KeyPair;", "adwzbugqk", "()Ljava/security/cert/X509Certificate;", "afiwz", "(ZLjava/lang/String;Ljava/security/KeyPair;Ljava/security/cert/X509Certificate;)Lcom/wave/zero/flow/features/dxs/abwuff$acgpossk;", "toString", BuildConfig.FLAVOR, "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "Z", "ahf", "Ljava/lang/String;", "agdkcbl", "Ljava/security/KeyPair;", "ahdpsbxig", "Ljava/security/cert/X509Certificate;", "afx", "app_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class acgpossk {

        /* JADX INFO: renamed from: aatfw, reason: from kotlin metadata */
        private final boolean success;

        /* JADX INFO: renamed from: abwuff, reason: from kotlin metadata */
        private final String error;

        /* JADX INFO: renamed from: acgpossk, reason: from kotlin metadata */
        private final KeyPair keyPair;

        /* JADX INFO: renamed from: adwzbugqk, reason: from kotlin metadata */
        private final X509Certificate certificate;

        public acgpossk(boolean z2, String str, KeyPair keyPair, X509Certificate x509Certificate) {
            this.success = z2;
            this.error = str;
            this.keyPair = keyPair;
            this.certificate = x509Certificate;
        }

        public static /* synthetic */ acgpossk afsjusblk(acgpossk acgposskVar, boolean z2, String str, KeyPair keyPair, X509Certificate x509Certificate, int i, Object obj) {
            if ((i & 1) != 0) {
                z2 = acgposskVar.success;
            }
            if ((i & 2) != 0) {
                str = acgposskVar.error;
            }
            if ((i & 4) != 0) {
                keyPair = acgposskVar.keyPair;
            }
            if ((i & 8) != 0) {
                x509Certificate = acgposskVar.certificate;
            }
            return acgposskVar.afiwz(z2, str, keyPair, x509Certificate);
        }

        /* JADX INFO: renamed from: aatfw, reason: from getter */
        public final boolean getSuccess() {
            return this.success;
        }

        /* JADX INFO: renamed from: abwuff, reason: from getter */
        public final String getError() {
            return this.error;
        }

        /* JADX INFO: renamed from: acgpossk, reason: from getter */
        public final KeyPair getKeyPair() {
            return this.keyPair;
        }

        /* JADX INFO: renamed from: adwzbugqk, reason: from getter */
        public final X509Certificate getCertificate() {
            return this.certificate;
        }

        public final acgpossk afiwz(boolean success, String error, KeyPair keyPair, X509Certificate certificate) {
            return new acgpossk(success, error, keyPair, certificate);
        }

        public final X509Certificate afx() {
            return this.certificate;
        }

        public final String agdkcbl() {
            return this.error;
        }

        public final KeyPair ahdpsbxig() {
            return this.keyPair;
        }

        public final boolean ahf() {
            return this.success;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof acgpossk)) {
                return false;
            }
            acgpossk acgposskVar = (acgpossk) other;
            return this.success == acgposskVar.success && Intrinsics.areEqual(this.error, acgposskVar.error) && Intrinsics.areEqual(this.keyPair, acgposskVar.keyPair) && Intrinsics.areEqual(this.certificate, acgposskVar.certificate);
        }

        public int hashCode() {
            int iHashCode = Boolean.hashCode(this.success) * 31;
            String str = this.error;
            int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
            KeyPair keyPair = this.keyPair;
            int iHashCode3 = (iHashCode2 + (keyPair == null ? 0 : keyPair.hashCode())) * 31;
            X509Certificate x509Certificate = this.certificate;
            return iHashCode3 + (x509Certificate != null ? x509Certificate.hashCode() : 0);
        }

        public String toString() {
            return "PairResult(success=" + this.success + ", error=" + this.error + ", keyPair=" + this.keyPair + ", certificate=" + this.certificate + ")";
        }

        public /* synthetic */ acgpossk(boolean z2, String str, KeyPair keyPair, X509Certificate x509Certificate, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(z2, (i & 2) != 0 ? null : str, (i & 4) != 0 ? null : keyPair, (i & 8) != 0 ? null : x509Certificate);
        }
    }
}
