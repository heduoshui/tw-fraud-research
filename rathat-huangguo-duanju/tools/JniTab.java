import ghidra.app.script.GhidraScript;
import ghidra.app.decompiler.*;
import ghidra.program.model.listing.*;
import ghidra.program.model.address.*;
import java.io.*;
public class JniTab extends GhidraScript {
  String cstr(Address a) throws Exception { StringBuilder s=new StringBuilder(); for(int i=0;i<200;i++){byte b=getByte(a.add(i)); if(b==0)break; s.append((char)b);} return s.toString(); }
  public void run() throws Exception {
    String[] a = getScriptArgs();
    PrintWriter w = new PrintWriter(new FileWriter(a[0]));
    Address t = toAddr(Long.decode(a[1])); int n=Integer.parseInt(a[2]);
    DecompInterface d = new DecompInterface(); d.openProgram(currentProgram);
    for (int i=0;i<n;i++){ Address np=toAddr(getLong(t.add(24L*i))), sp=toAddr(getLong(t.add(24L*i+8))), fp=toAddr(getLong(t.add(24L*i+16)));
      String nm=cstr(np); w.println("// #### "+nm+" "+cstr(sp)+" @ "+fp);
      disassemble(fp); Function f=getFunctionAt(fp); if(f==null) f=createFunction(fp,"jni_"+nm);
      analyzeChanges(currentProgram);
      if(f!=null){ DecompileResults r=d.decompileFunction(f,120,monitor); if(r.getDecompiledFunction()!=null) w.println(r.getDecompiledFunction().getC()); } }
    w.close(); }
}
