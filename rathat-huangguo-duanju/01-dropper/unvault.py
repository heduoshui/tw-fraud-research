import sys,hashlib,base64,io,zipfile,os
key=base64.b64decode("gTXwdIcVdCcuM3tZTj+IevWB5SrBPVL25zuRpfmlPz8=")
d=open(sys.argv[1],"rb").read()
def xor(data,k,iv):
    n=len(data)
    a=(k*(n//len(k)+1))[:n]; b=(iv*(n//len(iv)+1))[:n]
    return (int.from_bytes(data,"big")^int.from_bytes(a,"big")^int.from_bytes(b,"big")).to_bytes(n,"big")
if d[:4]==b"CRLX":
    assert d[4]==1; l=d[5]; iv=d[6:6+l]
    d=xor(d[6+l:],hashlib.sha256(key+b"|crlx-v1").digest(),iv)
assert d[:4]==b"SVLT",d[:8]
assert d[4]==2; l=d[5]; iv=d[6:6+l]
d=xor(d[6+l:],key,iv)
print(d[:4],len(d),hashlib.sha256(d).hexdigest())
out=sys.argv[2]; os.makedirs(out,exist_ok=True)
open(os.path.join(out,"vault.zip"),"wb").write(d)
z=zipfile.ZipFile(io.BytesIO(d))
for i in z.infolist():
    b=z.read(i); print(i.file_size,hashlib.sha256(b).hexdigest(),i.filename)
    p=os.path.join(out,os.path.basename(i.filename)); open(p,"wb").write(b)
