// ==== _FINI_1 @ 001013b0 size=16

void _FINI_1(void)

{
  __cxa_finalize(&PTR_LOOP_00107200);
  return;
}


// ==== FUN_001013c0 @ 001013c0 size=8

void FUN_001013c0(void)

{
  return;
}


// ==== FUN_001013d0 @ 001013d0 size=20

void FUN_001013d0(code *UNRECOVERED_JUMPTABLE)

{
  if (UNRECOVERED_JUMPTABLE == (code *)0x0) {
    return;
  }
                    /* WARNING: Could not recover jumptable at 0x001013dc. Too many branches */
                    /* WARNING: Treating indirect jump as call */
  (*UNRECOVERED_JUMPTABLE)();
  return;
}


// ==== FUN_001013e4 @ 001013e4 size=28

void FUN_001013e4(undefined8 param_1)

{
  __cxa_atexit(FUN_001013d0,param_1,&PTR_LOOP_00107200);
  return;
}


// ==== FUN_00101400 @ 00101400 size=16

void FUN_00101400(void)

{
  __register_atfork();
  return;
}


// ==== JNI_OnLoad @ 00101410 size=876

undefined4 JNI_OnLoad(long *param_1)

{
  long lVar1;
  char cVar2;
  int iVar3;
  int iVar4;
  undefined8 uVar5;
  undefined8 uVar6;
  undefined8 uVar7;
  char *__s;
  size_t sVar8;
  undefined4 uVar9;
  int iVar10;
  long lVar11;
  undefined **ppuVar12;
  long *local_178;
  undefined *local_170;
  undefined *puStack_168;
  undefined *local_160;
  undefined1 local_71;
  long local_70;
  
  lVar1 = tpidr_el0;
  local_70 = *(long *)(lVar1 + 0x28);
  uVar9 = 0x10006;
  iVar3 = (**(code **)(*param_1 + 0x30))(param_1,&local_178,0x10006);
  if (iVar3 == 0) {
    ptrace(PTRACE_TRACEME,0,0,0);
    iVar3 = pthread_create((pthread_t *)&local_170,(pthread_attr_t *)0x0,
                           (__start_routine *)&LAB_0010177c,(void *)0x0);
    if (iVar3 == 0) {
      pthread_detach((pthread_t)local_170);
    }
    uVar5 = (**(code **)(*local_178 + 0x30))(local_178,"java/lang/Thread");
    uVar6 = (**(code **)(*local_178 + 0x388))
                      (local_178,uVar5,"currentThread","()Ljava/lang/Thread;");
    uVar6 = (**(code **)(*local_178 + 0x390))(local_178,uVar5,uVar6);
    uVar5 = (**(code **)(*local_178 + 0x108))
                      (local_178,uVar5,"getStackTrace","()[Ljava/lang/StackTraceElement;");
    uVar5 = (**(code **)(*local_178 + 0x110))(local_178,uVar6,uVar5);
    uVar6 = (**(code **)(*local_178 + 0x30))(local_178,"java/lang/StackTraceElement");
    uVar6 = (**(code **)(*local_178 + 0x108))(local_178,uVar6,"getClassName","()Ljava/lang/String;")
    ;
    iVar3 = (**(code **)(*local_178 + 0x558))(local_178,uVar5);
    if (0 < iVar3) {
      iVar10 = 0;
LAB_001015f4:
      uVar7 = (**(code **)(*local_178 + 0x568))(local_178,uVar5,iVar10);
      uVar7 = (**(code **)(*local_178 + 0x110))(local_178,uVar7,uVar6);
      __s = (char *)(**(code **)(*local_178 + 0x548))(local_178,uVar7,0);
      sVar8 = strlen(__s);
      lVar11 = 0;
      if (2 < (int)sVar8) {
        iVar4 = strcmp(__s + ((sVar8 & 0xffffffff) - 3),".Sa");
        if (iVar4 == 0) {
          ppuVar12 = &local_170;
          strncpy((char *)&local_170,__s,0xff);
          local_71 = 0;
          do {
            if (*(char *)ppuVar12 == '.') {
              *(char *)ppuVar12 = '/';
            }
            else if (*(char *)ppuVar12 == '\0') goto code_r0x001016a4;
            ppuVar12 = (undefined **)((long)ppuVar12 + 1);
          } while( true );
        }
        goto LAB_001016e8;
      }
      goto LAB_001016ec;
    }
  }
  else {
    uVar9 = 0xffffffff;
  }
LAB_00101464:
  if (*(long *)(lVar1 + 0x28) != local_70) {
                    /* WARNING: Subroutine does not return */
    __stack_chk_fail();
  }
  return uVar9;
code_r0x001016a4:
  lVar11 = (**(code **)(*local_178 + 0x30))(local_178,&local_170);
  cVar2 = (**(code **)(*local_178 + 0x720))(local_178);
  if (cVar2 != '\0') {
    (**(code **)(*local_178 + 0x88))();
LAB_001016e8:
    lVar11 = 0;
  }
LAB_001016ec:
  (**(code **)(*local_178 + 0x550))(local_178,uVar7,__s);
  iVar10 = iVar10 + 1;
  if ((iVar3 <= iVar10) || (lVar11 != 0)) goto LAB_00101714;
  goto LAB_001015f4;
LAB_00101714:
  if (lVar11 == 0) {
    uVar9 = 0x10006;
  }
  else {
    puStack_168 = PTR_s__Landroid_content_Context__V_00107210;
    local_170 = PTR_s_nativeInit_00107208;
    local_160 = PTR_LAB_00107218;
    iVar3 = (**(code **)(*local_178 + 0x6b8))(local_178,lVar11,&local_170,1);
    uVar9 = 0x10006;
    if (iVar3 < 0) {
      (**(code **)(*local_178 + 0x88))();
    }
  }
  goto LAB_00101464;
}


// ==== FUN_00102f58 @ 00102f58 size=156

void FUN_00102f58(char *param_1)

{
  long lVar1;
  int iVar2;
  undefined8 in_x4;
  undefined8 in_x5;
  undefined8 in_x6;
  undefined8 in_x7;
  long lVar3;
  undefined8 local_90;
  undefined8 uStack_88;
  undefined8 local_80;
  undefined8 uStack_78;
  undefined1 *local_70;
  undefined1 **ppuStack_68;
  undefined8 *puStack_60;
  undefined8 uStack_58;
  
  puStack_60 = &local_90;
  lVar1 = tpidr_el0;
  lVar3 = *(long *)(lVar1 + 0x28);
  ppuStack_68 = &local_70;
  uStack_58 = 0xffffff80ffffffe0;
  local_90 = in_x4;
  uStack_88 = in_x5;
  local_80 = in_x6;
  uStack_78 = in_x7;
  local_70 = (undefined1 *)register0x00000008;
  iVar2 = vsnprintf(param_1,0x200,"%s/.payload_%d_%u.dex",&local_70);
  if (*(long *)(lVar1 + 0x28) != lVar3) {
                    /* WARNING: Subroutine does not return */
    __stack_chk_fail(iVar2);
  }
  return;
}


// ==== FUN_00103000 @ 00103000 size=20

void FUN_00103000(void)

{
  (*(code *)PTR_001073e0)();
  return;
}


