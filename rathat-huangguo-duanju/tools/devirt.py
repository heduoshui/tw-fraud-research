import struct,sys,re,collections
sys.path.insert(0,".")  # run from the folder that contains elfu.py and opmap.json
from elfu import Elf
from androguard.core.dex import DALVIK_OPCODES_FORMAT as OPF
e=Elf(sys.argv[1] if len(sys.argv)>1 else "libnmmp.so"); d=e.d  # argv[1] = path to the arm64-v8a libnmmp.so of the payload APK
STR=0x8a3c; SOFF=0x35fbc; CLSN=0x3d880; TDESC=0x42888; FLD=0x3eb5c; MTH=0x43b10; PROTO=0x512f0; CLST=0x85bc; NAT=0xd3bb0
def u16(va): return struct.unpack_from("<H",d,va)[0]   # rodata: va==file off
def u32(va): return struct.unpack_from("<I",d,va)[0]
def S(i):
    o=STR+u32(SOFF+4*i); return d[o:d.index(b"\0",o)].decode("utf8","replace")
def T(i): return S(u32(TDESC+4*i))
def C(i): return S(u32(CLSN+4*i))
def F(i):
    b=FLD+12*i; return "%s->%s:%s"%(C(u16(b)),S(u32(b+4)),T(u16(b+8)))
def M(i):
    b=MTH+16*i; return "%s->%s%s"%(C(u16(b)),S(u32(b+4)),S(u32(PROTO+4*u32(b+12))))
def stub_info(fn):
    reg={}; movs=[]; ptrs=[]
    for i in range(80):
        pc=fn+i*4; w=struct.unpack_from("<I",d,e.off(pc))[0]
        if w&0x1f000000==0x10000000:
            rd=w&31; imm=((w>>5)&0x7ffff)<<2|((w>>29)&3)
            if imm&(1<<20): imm-=1<<21
            if w>>31: reg[rd]=(pc&~0xfff)+(imm<<12)
            else: ptrs.append(pc+imm)
        elif w&0xff800000==0x91000000:
            rn=(w>>5)&31
            if rn in reg: ptrs.append(reg[rn]+((w>>10)&0xfff))
        elif w&0x7f800000==0x52800000: movs.append(((w>>5)&0xffff)<<(16*((w>>21)&3)))
        elif w&0xfc000000==0x94000000 and i>3 and ptrs: 
            pass
        elif w==0xd65f03c0: break
    ins=[p for p in ptrs if 0x8578<=p<0x8578+0x85b30]
    return ins,movs
# class + native tables
methods=[]
ncls=(STR-CLST)//12
for ci in range(ncls):
    cidx,first,cnt=struct.unpack_from("<III",d,CLST+12*ci)
    for k in range(first,first+cnt):
        o=e.off(NAT+16*k); nm,sg=struct.unpack_from("<II",d,o); fn=e.q(NAT+16*k+8)
        methods.append((ci,C(cidx),S(nm),S(sg),fn))
infos=[]
for m in methods:
    ins,movs=stub_info(m[4]); infos.append((m,ins,movs))
starts=sorted(set(i[1][0] for i in infos if i[1]))
nxt={s:(starts[k+1] if k+1<len(starts) else s+0x4000) for k,s in enumerate(starts)}
import json,os
NAME2STD={v[1][0]:k for k,v in OPF.items()}
OPMAP=None
if os.path.exists("opmap.json"):
    OPMAP={int(k,0):v for k,v in json.load(open("opmap.json")).items()}
def xl(op):
    if OPMAP is None: return op
    n=OPMAP.get(op)
    return NAME2STD.get(n,-1) if n else -1
def fmtname(op): return OPF[op][0].__name__.replace("Instruction","").lower()
def kind(op):
    x=OPF[op][1]; return getattr(x[1],"name",str(x[1])) if len(x)>1 else ""
def ref(op,idx):
    k=kind(op)
    try:
        if "STRING" in k: return repr(S(u32(0x526b8+4*idx)))
        if "TYPE" in k: return T(idx)
        if "FIELD" in k: return F(idx)
        if "METH" in k: return M(idx)
    except Exception as ex: return "?%s#%d"%(k,idx)
    return "#%d"%idx
LEN={"10x":1,"12x":1,"11n":1,"11x":1,"10t":1,"20t":2,"22x":2,"21t":2,"21s":2,"21h":2,"21c":2,"23x":2,"22b":2,"22t":2,"22s":2,"22c":2,"22cs":2,"30t":3,"32x":3,"31i":3,"31t":3,"31c":3,"35c":3,"3rc":3,"51l":5,"45cc":4,"4rcc":4,"35mi":3,"35ms":3,"3rmi":3,"3rms":3,"20bc":2,"00x":1}
def s8(x): return x-256 if x>127 else x
def s16(x): return x-65536 if x>32767 else x
def s32(x): return x-(1<<32) if x>=1<<31 else x
UNK=collections.Counter(); PAYL=set(); STATS=collections.Counter()
def dis(start,nunits):
    global PAYL
    out=[]; pc=0; bad=0; PAYL=set(); bounds=set(); targets=set(); last=None
    W=lambda k: u16(start+2*(pc+k))
    while pc<nunits:
        w=W(0); rawop=w&0xff; op=xl(rawop)
        if w in (0x0100,0x0200,0x0300) and pc in PAYL:   # payloads
            t=w>>8
            if t==1: n=W(1); ln=4+2*n
            elif t==2: n=W(1); ln=2+4*n
            else: ew=W(1); n=W(2)|(W(3)<<16); ln=4+(n*ew+1)//2
            out.append("%04x: .payload type=%d len=%d"%(pc,t,ln)); pc+=ln; continue
        if op not in OPF: out.append("%04x: ??? raw=0x%02x %04x"%(pc,rawop,w)); bad+=1; UNK[rawop]+=1; pc+=1; continue
        f=fmtname(op); name=OPF[op][1][0]; A=w>>8
        ln=LEN.get(f)
        if ln is None: out.append("%04x: %s <fmt %s>"%(pc,name,f)); bad+=1; pc+=1; continue
        if   f=="10x": a=""
        elif f=="12x": a="v%d, v%d"%(A&15,A>>4)
        elif f=="11n": a="v%d, #%d"%(A&15,(A>>4)-16 if A>>4>7 else A>>4)
        elif f=="11x": a="v%d"%A
        elif f=="10t": a="->%04x"%(pc+s8(A))
        elif f=="20t": a="->%04x"%(pc+s16(W(1)))
        elif f=="22x": a="v%d, v%d"%(A,W(1))
        elif f=="21t": a="v%d, ->%04x"%(A,pc+s16(W(1)))
        elif f=="21s": a="v%d, #%d"%(A,s16(W(1)))
        elif f=="21h": a="v%d, #0x%x0000"%(A,W(1))
        elif f=="21c": a="v%d, %s"%(A,ref(op,W(1)))
        elif f=="23x": a="v%d, v%d, v%d"%(A,W(1)&255,W(1)>>8)
        elif f=="22b": a="v%d, v%d, #%d"%(A,W(1)&255,s8(W(1)>>8))
        elif f=="22t": a="v%d, v%d, ->%04x"%(A&15,A>>4,pc+s16(W(1)))
        elif f=="22s": a="v%d, v%d, #%d"%(A&15,A>>4,s16(W(1)))
        elif f in("22c","22cs"): a="v%d, v%d, %s"%(A&15,A>>4,ref(op,W(1)))
        elif f=="30t": a="->%04x"%(pc+s32(W(1)|W(2)<<16))
        elif f=="32x": a="v%d, v%d"%(W(1),W(2))
        elif f=="31i": a="v%d, #%d"%(A,s32(W(1)|W(2)<<16))
        elif f=="31t": a="v%d, ->%04x"%(A,pc+s32(W(1)|W(2)<<16))
        elif f=="31c": a="v%d, %s"%(A,ref(op,W(1)|W(2)<<16))
        elif f in("35c","35mi","35ms"):
            n=A>>4; g=A&15; r=W(2); regs=[r&15,(r>>4)&15,(r>>8)&15,(r>>12)&15,g][:n]
            a="{%s}, %s"%(",".join("v%d"%x for x in regs),ref(op,W(1)))
        elif f in("3rc","3rmi","3rms"): a="{v%d..v%d}, %s"%(W(2),W(2)+A-1,ref(op,W(1)))
        elif f=="51l": a="v%d, #%d"%(A,struct.unpack_from("<q",d,start+2*(pc+1))[0])
        else: a="<%s>"%f
        bounds.add(pc); last=name
        for t in (re.findall(r"->([0-9a-f]{4})",a) if f in ("10t","20t","30t","21t","22t","31t") else []):
            t=int(t,16); targets.add(t)
            if f=="31t": PAYL.add(t)
        out.append("%04x: %s %s"%(pc,name,a)); pc+=ln
    if pc!=nunits: STATS["overrun"]+=1; bad+=1
    if any(t not in bounds and t not in PAYL for t in targets): STATS["badtarget"]+=1; bad+=1
    if not bad: STATS["clean"]+=1
    return out,bad
if __name__=="__main__":
    tot=0;badm=0; res=collections.Counter()
    with open("devirt.smali.txt","w") as w:
        for (ci,cls,nm,sg,fn),ins,movs in infos:
            if not ins: w.write("### %s->%s%s  [no insns found fn=%x]\n\n"%(cls,nm,sg,fn)); badm+=1; continue
            st=ins[0]; gap=(nxt[st]-st)//2
            c=[m for m in movs if 0<m<=gap]
            size=max(c) if c else gap
            lines,bad=dis(st,size); tot+=1; res["bad" if bad else "ok"]+=1
            w.write("### %s->%s%s  [insns=0x%x units=%d gap=%d bad=%d]\n"%(cls,nm,sg,st,size,gap,bad)); w.write("\n".join(lines)+"\n\n")
    print("STATS",dict(STATS)); print("unknown raw opcodes by frequency:",[(hex(k),v) for k,v in UNK.most_common(40)])
    print("methods",len(methods),"classes",ncls,"decoded",tot,"noinsns",badm,res)
