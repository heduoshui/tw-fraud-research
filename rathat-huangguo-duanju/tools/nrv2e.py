import struct,sys
def nrv2e(src,unc):
    dst=bytearray(); ilen=0; bb=0; bc=0; last=1
    def gb():
        nonlocal bb,bc,ilen
        if bc==0:
            bb=struct.unpack_from("<I",src,ilen)[0]; ilen+=4; bc=32
        b=(bb>>31)&1; bb=(bb<<1)&0xffffffff; bc-=1; return b
    while True:
        while gb():
            dst.append(src[ilen]); ilen+=1
        m_off=1
        while True:
            m_off=m_off*2+gb()
            if gb(): break
            m_off=(m_off-1)*2+gb()
        if m_off==2:
            m_off=last; m_len=gb()
        else:
            m_off=(m_off-3)*256+src[ilen]; ilen+=1
            if m_off==0xffffffff: break
            m_len=(m_off^0xffffffff)&1; m_off>>=1; m_off+=1; last=m_off
        if m_len: m_len=1+gb()
        elif gb(): m_len=3+gb()
        else:
            m_len+=1
            while True:
                m_len=m_len*2+gb()
                if gb(): break
            m_len+=3
        if m_off>0x500: m_len+=1
        p=len(dst)-m_off
        for _ in range(m_len+1):
            dst.append(dst[p]); p+=1
    return bytes(dst)
d=open("mc.bin","rb").read(); o=0x19c; i=0; out=open("mc.unpacked.raw","wb")
while True:
    unc,cpr,m,f,cto,x=struct.unpack_from("<IIBBBB",d,o)
    if m!=8 or cpr==0 or o+12+cpr>len(d): break
    blk=d[o+12:o+12+cpr]
    r=blk if unc==cpr else nrv2e(blk,unc)
    print("block",i,hex(o),"unc",hex(unc),"got",hex(len(r)),"filter",hex(f)); out.write(r); o+=12+cpr; i+=1
