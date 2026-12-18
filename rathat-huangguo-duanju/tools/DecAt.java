import ghidra.app.script.GhidraScript;
import ghidra.app.decompiler.*;
import ghidra.program.model.listing.*;
import ghidra.program.model.address.*;
import java.io.*;
public class DecAt extends GhidraScript {
  public void run() throws Exception {
    String[] a = getScriptArgs();
    PrintWriter w = new PrintWriter(new FileWriter(a[0]));
    DecompInterface d = new DecompInterface(); d.openProgram(currentProgram);
    for (int i=1;i<a.length;i++){ Address fp=toAddr(Long.decode(a[i]));
      Function f=getFunctionAt(fp); if(f==null){ disassemble(fp); f=createFunction(fp,null);} 
      w.println("// #### "+fp);
      if(f!=null){ DecompileResults r=d.decompileFunction(f,120,monitor); if(r.getDecompiledFunction()!=null) w.println(r.getDecompiledFunction().getC()); } }
    w.close(); }
}
