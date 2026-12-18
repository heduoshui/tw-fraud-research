import struct
class Elf:
    def __init__(s,path):
        s.d=d=open(path,"rb").read()
        shoff,=struct.unpack_from("<Q",d,0x28); shentsize,shnum,shstrndx=struct.unpack_from("<HHH",d,0x3a)
        secs=[]
        for i in range(shnum):
            n,t,f,a,o,sz,l,inf,al,es=struct.unpack_from("<IIQQQQIIQQ",d,shoff+i*shentsize); secs.append([n,t,a,o,sz])
        st=secs[shstrndx]; s.secs={}
        for n,t,a,o,sz in secs:
            name=d[st[3]+n:d.index(b"\0",st[3]+n)].decode(); s.secs[name]=(a,o,sz,t)
        s.rel={}
        a,o,sz,_=s.secs[".rela.dyn"]
        for i in range(sz//24):
            off,info,add=struct.unpack_from("<QQq",d,o+i*24)
            if info&0xffffffff==0x403: s.rel[off]=add
    def off(s,va):
        for name,(a,o,sz,t) in s.secs.items():
            if a and a<=va<a+sz and t!=8: return o+(va-a)
        raise KeyError(hex(va))
    def sec(s,va):
        for name,(a,o,sz,t) in s.secs.items():
            if a and a<=va<a+sz: return name
        return None
    def cstr(s,va):
        o=s.off(va); return s.d[o:s.d.index(b"\0",o)]
    def q(s,va): return s.rel.get(va, struct.unpack_from("<Q",s.d,s.off(va))[0])
    def u32(s,va): return struct.unpack_from("<I",s.d,s.off(va))[0]
    def u16(s,va): return struct.unpack_from("<H",s.d,s.off(va))[0]
