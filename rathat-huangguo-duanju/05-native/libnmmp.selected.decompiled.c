// #### 001a0d64

void FUN_001a0d64(long *param_1,undefined8 param_2,ulong param_3)

{
  ulong uVar1;
  long lVar2;
  uint uVar3;
  ulong uVar4;
  uint uVar5;
  long lVar6;
  undefined1 *__ptr;
  long lVar7;
  undefined8 *puVar8;
  ulong uVar9;
  undefined *puVar10;
  uint uVar11;
  undefined1 auStack_128 [192];
  long lStack_68;
  
  lVar6 = tpidr_el0;
  lStack_68 = *(long *)(lVar6 + 0x28);
  lVar7 = (param_3 & 0xffffffff) * 0xc;
  uVar11 = *(uint *)(&DAT_001085c0 + lVar7);
  uVar3 = *(uint *)(&DAT_001085c4 + lVar7);
  uVar4 = (ulong)uVar3;
  uVar5 = *(uint *)(&DAT_001085bc + lVar7);
  if (uVar3 < 9) {
    __ptr = auStack_128;
  }
  else {
    __ptr = malloc(uVar4 * 0x18);
  }
  lVar7 = (**(code **)(*param_1 + 0x30))
                    (param_1,&DAT_00108a3c +
                             *(uint *)(&DAT_00135fbc +
                                      (ulong)*(uint *)(&DAT_0013d880 + (ulong)uVar5 * 4) * 4));
  if (lVar7 != 0) {
    if (uVar3 != 0) {
      puVar8 = (undefined8 *)(__ptr + 0x10);
      uVar9 = uVar4;
      do {
        uVar1 = (ulong)uVar11;
        lVar2 = uVar1 * 0x10;
        uVar9 = uVar9 - 1;
        uVar11 = uVar11 + 1;
        puVar10 = (&PTR_LAB_001d3bb8)[uVar1 * 2];
        uVar3 = *(uint *)(&DAT_00135fbc + (ulong)*(uint *)(&DAT_001d3bb4 + lVar2) * 4);
        puVar8[-2] = &DAT_00108a3c +
                     *(uint *)(&DAT_00135fbc + (ulong)*(uint *)(&DAT_001d3bb0 + lVar2) * 4);
        puVar8[-1] = &DAT_00108a3c + uVar3;
        *puVar8 = puVar10;
        puVar8 = puVar8 + 3;
      } while (uVar9 != 0);
    }
    (**(code **)(*param_1 + 0x6b8))(param_1,lVar7,__ptr,uVar4);
    (**(code **)(*param_1 + 0xb8))(param_1,lVar7);
    if (__ptr != auStack_128) {
      free(__ptr);
    }
  }
  if (*(long *)(lVar6 + 0x28) != lStack_68) {
                    /* WARNING: Subroutine does not return */
    __stack_chk_fail();
  }
  return;
}


// #### 001a0ec8

void FUN_001a0ec8(undefined8 param_1,undefined8 param_2,undefined8 param_3,undefined8 param_4,
                 undefined8 param_5)

{
  long lVar1;
  void *__ptr;
  undefined *puStack_80;
  undefined4 uStack_78;
  void *pvStack_70;
  long lStack_68;
  undefined8 uStack_60;
  long lStack_58;
  
  lVar1 = tpidr_el0;
  lStack_58 = *(long *)(lVar1 + 0x28);
  __ptr = calloc(10,9);
  *(undefined8 *)((long)__ptr + 0x30) = param_2;
  *(undefined8 *)((long)__ptr + 0x38) = param_3;
  *(undefined4 *)((long)__ptr + 0x56) = 0x1010101;
  puStack_80 = &DAT_0013eb08;
  uStack_78 = 0x2a;
  lStack_68 = (long)__ptr + 0x50;
  *(undefined8 *)((long)__ptr + 0x40) = param_4;
  *(undefined8 *)((long)__ptr + 0x48) = param_5;
  uStack_60 = 0;
  pvStack_70 = __ptr;
  vmInterpret(param_1,&puStack_80,&PTR_LAB_001d8ea0);
  free(__ptr);
  if (*(long *)(lVar1 + 0x28) != lStack_58) {
                    /* WARNING: Subroutine does not return */
    __stack_chk_fail();
  }
  return;
}


// #### 001a0f90

void FUN_001a0f90(undefined8 param_1,undefined8 param_2,undefined8 param_3)

{
  long lVar1;
  undefined *puStack_70;
  undefined4 uStack_68;
  undefined8 *puStack_60;
  undefined2 *puStack_58;
  undefined8 uStack_50;
  undefined2 uStack_44;
  undefined1 uStack_42;
  undefined8 uStack_40;
  undefined8 uStack_38;
  undefined8 uStack_30;
  long lStack_28;
  
  lVar1 = tpidr_el0;
  puStack_58 = &uStack_44;
  lStack_28 = *(long *)(lVar1 + 0x28);
  uStack_44 = 0x100;
  uStack_42 = 1;
  puStack_70 = &DAT_001550dc;
  uStack_40 = 0;
  uStack_68 = 9;
  puStack_60 = &uStack_40;
  uStack_50 = 0;
  uStack_38 = param_2;
  uStack_30 = param_3;
  vmInterpret(param_1,&puStack_70,&PTR_LAB_001d8ea0);
  if (*(long *)(lVar1 + 0x28) != lStack_28) {
                    /* WARNING: Subroutine does not return */
    __stack_chk_fail();
  }
  return;
}


// #### 001d234c

ushort * FUN_001d234c(long *param_1,ulong param_2,uint param_3)

{
  long lVar1;
  char cVar2;
  long lVar3;
  uint uVar4;
  uint uVar5;
  ushort uVar6;
  ushort uVar7;
  long lVar8;
  undefined8 uVar9;
  code *pcVar10;
  long lVar11;
  ushort *puVar12;
  ulong uVar13;
  
  lVar1 = (param_2 & 0xffffffff) * 0x10;
  puVar12 = (ushort *)(&DAT_001da130 + lVar1);
  if (*(long *)(&DAT_001da138 + lVar1) == 0) {
    lVar8 = (param_2 & 0xffffffff) * 0xc;
    uVar6 = *(ushort *)(&DAT_0013eb5c + lVar8);
    uVar4 = *(uint *)(&DAT_0013eb60 + lVar8);
    uVar7 = *(ushort *)(&DAT_0013eb64 + lVar8);
    uVar13 = (ulong)*(uint *)(&DAT_00135fbc + (ulong)*(uint *)(&DAT_0013d880 + (ulong)uVar6 * 4) * 4
                             );
    lVar8 = (**(code **)(*param_1 + 0x30))(param_1,&DAT_00108a3c + uVar13);
    if (lVar8 == 0) {
      (**(code **)(*param_1 + 0x88))(param_1);
      pcVar10 = *(code **)(*param_1 + 0x70);
      uVar9 = *(undefined8 *)PTR_gVm_001d90a0;
    }
    else {
      lVar11 = *param_1;
      uVar5 = *(uint *)(&DAT_00135fbc + (ulong)*(uint *)(&DAT_00142888 + (ulong)uVar7 * 4) * 4);
      *puVar12 = uVar6;
      cVar2 = 'L';
      if ((&DAT_00108a3c)[uVar5] != '[') {
        cVar2 = (&DAT_00108a3c)[uVar5];
      }
      (&DAT_001da132)[(param_2 & 0xffffffff) * 0x10] = cVar2;
      lVar3 = 0x480;
      if ((param_3 & 1) == 0) {
        lVar3 = 0x2f0;
      }
      uVar13 = (ulong)*(uint *)(&DAT_00135fbc + (ulong)uVar4 * 4);
      lVar11 = (**(code **)(lVar11 + lVar3))
                         (param_1,lVar8,&DAT_00108a3c + uVar13,&DAT_00108a3c + uVar5);
      (**(code **)(*param_1 + 0xb8))(param_1,lVar8);
      if (lVar11 != 0) {
        *(long *)(&DAT_001da138 + lVar1) = lVar11;
        return puVar12;
      }
      (**(code **)(*param_1 + 0x88))(param_1);
      pcVar10 = *(code **)(*param_1 + 0x70);
      uVar9 = *(undefined8 *)(PTR_gVm_001d90a0 + 8);
    }
    (*pcVar10)(param_1,uVar9,&DAT_00108a3c + uVar13);
    puVar12 = (ushort *)0x0;
  }
  return puVar12;
}


// #### 001d2504

ushort * FUN_001d2504(long *param_1,ulong param_2,uint param_3)

{
  uint uVar1;
  uint uVar2;
  uint uVar3;
  ushort uVar4;
  long lVar5;
  long lVar6;
  long lVar7;
  undefined8 uVar8;
  code *pcVar9;
  ushort *puVar10;
  ulong uVar11;
  
  lVar5 = (param_2 & 0xffffffff) * 0x18;
  puVar10 = (ushort *)(&DAT_001df2c0 + lVar5);
  if (*(long *)(&DAT_001df2d0 + lVar5) == 0) {
    lVar6 = (param_2 & 0xffffffff) * 0x10;
    uVar4 = *(ushort *)(&DAT_00143b10 + lVar6);
    uVar1 = *(uint *)(&DAT_00143b14 + lVar6);
    uVar2 = *(uint *)(&DAT_00143b18 + lVar6);
    uVar3 = *(uint *)(&DAT_00143b1c + lVar6);
    uVar11 = (ulong)*(uint *)(&DAT_00135fbc + (ulong)*(uint *)(&DAT_0013d880 + (ulong)uVar4 * 4) * 4
                             );
    lVar6 = (**(code **)(*param_1 + 0x30))(param_1,&DAT_00108a3c + uVar11);
    if (lVar6 == 0) {
      (**(code **)(*param_1 + 0x88))(param_1);
      pcVar9 = *(code **)(*param_1 + 0x70);
      uVar8 = *(undefined8 *)PTR_gVm_001d90a0;
    }
    else {
      uVar2 = *(uint *)(&DAT_00135fbc + (ulong)uVar2 * 4);
      *puVar10 = uVar4;
      *(undefined **)(&DAT_001df2c8 + (param_2 & 0xffffffff) * 0x18) = &DAT_00108a3c + uVar2;
      lVar7 = 0x388;
      if ((param_3 & 1) == 0) {
        lVar7 = 0x108;
      }
      uVar11 = (ulong)*(uint *)(&DAT_00135fbc + (ulong)uVar1 * 4);
      lVar7 = (**(code **)(*param_1 + lVar7))
                        (param_1,lVar6,&DAT_00108a3c + uVar11,
                         &DAT_00108a3c +
                         *(uint *)(&DAT_00135fbc +
                                  (ulong)*(uint *)(&DAT_001512f0 + (ulong)uVar3 * 4) * 4));
      (**(code **)(*param_1 + 0xb8))(param_1,lVar6);
      if (lVar7 != 0) {
        *(long *)(&DAT_001df2d0 + lVar5) = lVar7;
        return puVar10;
      }
      (**(code **)(*param_1 + 0x88))(param_1);
      pcVar9 = *(code **)(*param_1 + 0x70);
      uVar8 = *(undefined8 *)(PTR_gVm_001d90a0 + 0x18);
    }
    (*pcVar9)(param_1,uVar8,&DAT_00108a3c + uVar11);
    puVar10 = (ushort *)0x0;
  }
  return puVar10;
}


// #### 001d26bc

undefined * FUN_001d26bc(undefined8 param_1,uint param_2)

{
  return &DAT_00108a3c +
         *(uint *)(&DAT_00135fbc + (ulong)*(uint *)(&DAT_00142888 + (ulong)param_2 * 4) * 4);
}


// #### 001d26e4

long FUN_001d26e4(long *param_1,uint param_2)

{
  uint uVar1;
  long lVar2;
  
  lVar2 = getCacheClass(param_1,&DAT_00108a3c +
                                *(uint *)(&DAT_00135fbc +
                                         (ulong)*(uint *)(&DAT_00142888 + (ulong)param_2 * 4) * 4));
  if (lVar2 != 0) {
                    /* WARNING: Could not recover jumptable at 0x001d2744. Too many branches */
                    /* WARNING: Treating indirect jump as call */
    lVar2 = (**(code **)(*param_1 + 200))(param_1,lVar2);
    return lVar2;
  }
  uVar1 = *(uint *)(&DAT_00135fbc + (ulong)*(uint *)(&DAT_0013d880 + (ulong)param_2 * 4) * 4);
  lVar2 = (**(code **)(*param_1 + 0x30))(param_1,&DAT_00108a3c + uVar1);
  if (lVar2 == 0) {
    (**(code **)(*param_1 + 0x88))(param_1);
    (**(code **)(*param_1 + 0x70))(param_1,*(undefined8 *)PTR_gVm_001d90a0,&DAT_00108a3c + uVar1);
    return 0;
  }
  return lVar2;
}


// #### 001d27c0

void FUN_001d27c0(long *param_1,char *param_2)

{
  long lVar1;
  long lVar2;
  size_t sVar3;
  undefined1 auStack_8a [82];
  long lStack_38;
  
  lVar1 = tpidr_el0;
  lStack_38 = *(long *)(lVar1 + 0x28);
  lVar2 = getCacheClass();
  if (lVar2 == 0) {
    if (*param_2 == 'L') {
      sVar3 = strlen(param_2);
      __strncpy_chk(auStack_8a + 2,param_2 + 1,sVar3 - 2,0x50);
      lVar2 = *param_1;
      auStack_8a[sVar3] = 0;
      lVar2 = (**(code **)(lVar2 + 0x30))(param_1,auStack_8a + 2);
      if (lVar2 == 0) {
        (**(code **)(*param_1 + 0x88))(param_1);
        (**(code **)(*param_1 + 0x70))(param_1,*(undefined8 *)PTR_gVm_001d90a0,auStack_8a + 2);
      }
    }
    else {
      lVar2 = (**(code **)(*param_1 + 0x30))(param_1,param_2);
      if (lVar2 == 0) {
        (**(code **)(*param_1 + 0x88))(param_1);
        (**(code **)(*param_1 + 0x70))(param_1,*(undefined8 *)PTR_gVm_001d90a0,param_2);
        lVar2 = 0;
      }
    }
    if (*(long *)(lVar1 + 0x28) == lStack_38) {
      return;
    }
  }
  else if (*(long *)(lVar1 + 0x28) == lStack_38) {
                    /* WARNING: Could not recover jumptable at 0x001d2820. Too many branches */
                    /* WARNING: Treating indirect jump as call */
    (**(code **)(*param_1 + 200))(param_1,lVar2);
    return;
  }
                    /* WARNING: Subroutine does not return */
  __stack_chk_fail(lVar2);
}


// #### 001d2920

undefined8 FUN_001d2920(long *param_1,uint param_2)

{
  undefined8 uVar1;
  undefined8 uVar2;
  
  if (*(long *)(&DAT_001f3690 + (ulong)param_2 * 8) != 0) {
                    /* WARNING: Could not recover jumptable at 0x001d2958. Too many branches */
                    /* WARNING: Treating indirect jump as call */
    uVar1 = (**(code **)(*param_1 + 200))();
    return uVar1;
  }
  pthread_mutex_lock((pthread_mutex_t *)&DAT_001f8ad8);
  if (*(long *)(&DAT_001f3690 + (ulong)param_2 * 8) == 0) {
    uVar1 = (**(code **)(*param_1 + 0x538))
                      (param_1,&DAT_00108a3c +
                               *(uint *)(&DAT_00135fbc +
                                        (ulong)*(uint *)(&DAT_001526b8 + (ulong)param_2 * 4) * 4));
    uVar2 = (**(code **)(*param_1 + 0xa8))(param_1,uVar1);
    *(undefined8 *)(&DAT_001f3690 + (ulong)param_2 * 8) = uVar2;
  }
  else {
    uVar1 = (**(code **)(*param_1 + 200))();
  }
  pthread_mutex_unlock((pthread_mutex_t *)&DAT_001f8ad8);
  return uVar1;
}


// #### 001d29fc

undefined4 JNI_OnLoad(long *param_1)

{
  long lVar1;
  int iVar2;
  undefined4 uVar3;
  undefined8 local_30;
  long local_28;
  
  lVar1 = tpidr_el0;
  local_28 = *(long *)(lVar1 + 0x28);
  uVar3 = 0x10006;
  iVar2 = (**(code **)(*param_1 + 0x30))(param_1,&local_30,0x10006);
  if (iVar2 == 0) {
    cacheInitial(local_30);
    FUN_001a0cbc(local_30);
    if (*(long *)(lVar1 + 0x28) != local_28) goto LAB_001d2a84;
  }
  else {
    uVar3 = 0xffffffff;
    if (*(long *)(lVar1 + 0x28) != local_28) {
LAB_001d2a84:
                    /* WARNING: Subroutine does not return */
      __stack_chk_fail();
    }
  }
  return uVar3;
}


