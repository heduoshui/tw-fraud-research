// ==== _FINI_1 @ 00100df0 size=16

void _FINI_1(void)

{
  __cxa_finalize(&PTR_LOOP_00105e50);
  return;
}


// ==== FUN_00100e00 @ 00100e00 size=8

void FUN_00100e00(void)

{
  return;
}


// ==== FUN_00100e10 @ 00100e10 size=20

void FUN_00100e10(code *UNRECOVERED_JUMPTABLE)

{
  if (UNRECOVERED_JUMPTABLE == (code *)0x0) {
    return;
  }
                    /* WARNING: Could not recover jumptable at 0x00100e1c. Too many branches */
                    /* WARNING: Treating indirect jump as call */
  (*UNRECOVERED_JUMPTABLE)();
  return;
}


// ==== FUN_00100e24 @ 00100e24 size=28

void FUN_00100e24(undefined8 param_1)

{
  __cxa_atexit(FUN_00100e10,param_1,&PTR_LOOP_00105e50);
  return;
}


// ==== FUN_00100e40 @ 00100e40 size=16

void FUN_00100e40(void)

{
  __register_atfork();
  return;
}


// ==== JNI_OnLoad @ 00100e50 size=376

undefined4 JNI_OnLoad(long *param_1)

{
  long lVar1;
  int iVar2;
  undefined8 uVar3;
  undefined8 uVar4;
  undefined8 uVar5;
  long lVar6;
  long lVar7;
  long lVar8;
  undefined4 uVar9;
  long *local_40;
  long local_38;
  
  lVar1 = tpidr_el0;
  local_38 = *(long *)(lVar1 + 0x28);
  uVar9 = 0x10006;
  local_40 = (long *)0x0;
  iVar2 = (**(code **)(*param_1 + 0x30))(param_1,&local_40,0x10006);
  if (iVar2 == 0) {
    uVar3 = (**(code **)(*local_40 + 0x30))(local_40,"java/lang/System");
    uVar4 = (**(code **)(*local_40 + 0x388))
                      (local_40,uVar3,"getProperty","(Ljava/lang/String;)Ljava/lang/String;");
    uVar5 = (**(code **)(*local_40 + 0x538))(local_40,"nauth.class");
    lVar6 = (**(code **)(*local_40 + 0x390))(local_40,uVar3,uVar4,uVar5);
    if ((lVar6 != 0) && (lVar7 = (**(code **)(*local_40 + 0x548))(local_40,lVar6,0), lVar7 != 0)) {
      lVar8 = (**(code **)(*local_40 + 0x30))(local_40,lVar7);
      if (lVar8 != 0) {
        (**(code **)(*local_40 + 0x6b8))(local_40,lVar8,&PTR_s_getHmacSignature_00105e58,5);
      }
      (**(code **)(*local_40 + 0x550))(local_40,lVar6,lVar7);
    }
  }
  else {
    uVar9 = 0xffffffff;
  }
  if (*(long *)(lVar1 + 0x28) != local_38) {
                    /* WARNING: Subroutine does not return */
    __stack_chk_fail();
  }
  return uVar9;
}


// ==== FUN_00101574 @ 00101574 size=796

/* WARNING: Globals starting with '_' overlap smaller symbols at the same address */

void FUN_00101574(undefined1 *param_1,uint param_2,undefined1 *param_3,uint param_4,
                 undefined8 param_5)

{
  long lVar1;
  long lVar2;
  undefined8 uVar3;
  undefined8 uVar4;
  undefined8 uVar5;
  undefined8 uVar6;
  long lVar7;
  long lVar8;
  ulong uVar9;
  ulong uVar10;
  ulong uVar11;
  ulong local_1c0;
  ulong uStack_1b8;
  ulong uStack_1b0;
  ulong uStack_1a8;
  ulong local_1a0;
  ulong uStack_198;
  ulong uStack_190;
  ulong uStack_188;
  ulong local_180;
  ulong uStack_178;
  ulong uStack_170;
  ulong uStack_168;
  ulong local_160;
  ulong uStack_158;
  ulong uStack_150;
  ulong uStack_148;
  undefined1 local_140 [32];
  undefined8 local_120;
  undefined8 uStack_118;
  undefined8 uStack_110;
  undefined8 uStack_108;
  ulong local_100;
  undefined8 local_f8;
  undefined8 uStack_f0;
  undefined8 local_e8;
  undefined8 uStack_e0;
  undefined8 local_d8;
  undefined8 uStack_d0;
  undefined8 local_c8;
  undefined8 uStack_c0;
  ulong local_b0;
  ulong uStack_a8;
  ulong uStack_a0;
  ulong uStack_98;
  ulong local_90;
  ulong uStack_88;
  ulong uStack_80;
  ulong uStack_78;
  long local_68;
  
  lVar2 = tpidr_el0;
  local_68 = *(long *)(lVar2 + 0x28);
  if (0x40 < (int)param_2) {
    lVar7 = 0;
    uVar11 = (ulong)param_2;
    uStack_118 = _UNK_001007a8;
    local_120 = _DAT_001007a0;
    uStack_108 = _UNK_00100798;
    uStack_110 = _DAT_00100790;
    uStack_f0 = 0;
    local_f8 = 0;
    uStack_e0 = 0;
    local_e8 = 0;
    uStack_d0 = 0;
    local_d8 = 0;
    uStack_c0 = 0;
    local_c8 = 0;
    local_100 = uVar11;
    do {
      lVar8 = lVar7 + 1;
      *(undefined1 *)((long)&local_f8 + lVar7) = *param_1;
      lVar7 = lVar8;
      if (lVar8 == 0x40) {
        FUN_00101a78(&local_120,&local_f8);
        lVar7 = 0;
      }
      uVar11 = uVar11 - 1;
      param_1 = param_1 + 1;
    } while (uVar11 != 0);
    param_1 = local_140;
    FUN_00101890(&local_120,local_140);
    param_2 = 0x20;
  }
  uStack_a8 = 0;
  local_b0 = 0;
  uStack_98 = 0;
  uStack_a0 = 0;
  uStack_88 = 0;
  local_90 = 0;
  uStack_78 = 0;
  uStack_80 = 0;
  __memcpy_chk(&local_b0,param_1,(long)(int)param_2,0x40);
  uVar6 = _UNK_001007a8;
  uVar5 = _DAT_001007a0;
  uVar4 = _UNK_00100798;
  uVar3 = _DAT_00100790;
  lVar7 = 0;
  lVar8 = 0;
  local_100 = 0x40;
  uStack_178 = uStack_a8 ^ 0x3636363636363636;
  local_180 = local_b0 ^ 0x3636363636363636;
  uStack_168 = uStack_98 ^ 0x3636363636363636;
  uStack_170 = uStack_a0 ^ 0x3636363636363636;
  uStack_1b8 = uStack_a8 ^ 0x5c5c5c5c5c5c5c5c;
  local_1c0 = local_b0 ^ 0x5c5c5c5c5c5c5c5c;
  uStack_1a8 = uStack_98 ^ 0x5c5c5c5c5c5c5c5c;
  uStack_1b0 = uStack_a0 ^ 0x5c5c5c5c5c5c5c5c;
  uStack_158 = uStack_88 ^ 0x3636363636363636;
  local_160 = local_90 ^ 0x3636363636363636;
  uStack_148 = uStack_78 ^ 0x3636363636363636;
  uStack_150 = uStack_80 ^ 0x3636363636363636;
  uStack_198 = uStack_88 ^ 0x5c5c5c5c5c5c5c5c;
  local_1a0 = local_90 ^ 0x5c5c5c5c5c5c5c5c;
  uStack_188 = uStack_78 ^ 0x5c5c5c5c5c5c5c5c;
  uStack_190 = uStack_80 ^ 0x5c5c5c5c5c5c5c5c;
  uStack_118 = _UNK_001007a8;
  local_120 = _DAT_001007a0;
  uStack_108 = _UNK_00100798;
  uStack_110 = _DAT_00100790;
  uStack_f0 = 0;
  local_f8 = 0;
  uStack_e0 = 0;
  local_e8 = 0;
  uStack_d0 = 0;
  local_d8 = 0;
  uStack_c0 = 0;
  local_c8 = 0;
  do {
    lVar1 = lVar8 + 1;
    *(undefined1 *)((long)&local_f8 + lVar8) = local_140[lVar7 + -0x40];
    lVar8 = lVar1;
    if (lVar1 == 0x40) {
      FUN_00101a78(&local_120,&local_f8);
      lVar8 = 0;
    }
    lVar7 = lVar7 + 1;
  } while (lVar7 != 0x40);
  uVar11 = local_100 + (long)(int)param_4;
  if (0 < (int)param_4) {
    uVar9 = local_100 & 0x3f;
    uVar10 = (ulong)param_4;
    local_100 = local_100 + (long)(int)param_4;
    do {
      uVar11 = uVar9 + 1;
      *(undefined1 *)((long)&local_f8 + uVar9) = *param_3;
      uVar9 = uVar11;
      if (uVar11 == 0x40) {
        FUN_00101a78(&local_120,&local_f8);
        uVar9 = 0;
      }
      uVar10 = uVar10 - 1;
      param_3 = param_3 + 1;
      uVar11 = local_100;
    } while (uVar10 != 0);
  }
  local_100 = uVar11;
  FUN_00101890(&local_120,local_140);
  lVar7 = 0;
  lVar8 = 0;
  local_100 = 0x40;
  uStack_118 = uVar6;
  local_120 = uVar5;
  uStack_108 = uVar4;
  uStack_110 = uVar3;
  uStack_f0 = 0;
  local_f8 = 0;
  uStack_e0 = 0;
  local_e8 = 0;
  uStack_d0 = 0;
  local_d8 = 0;
  uStack_c0 = 0;
  local_c8 = 0;
  do {
    lVar1 = lVar8 + 1;
    *(undefined1 *)((long)&local_f8 + lVar8) = local_140[lVar7 + -0x80];
    lVar8 = lVar1;
    if (lVar1 == 0x40) {
      FUN_00101a78(&local_120,&local_f8);
      lVar8 = 0;
    }
    lVar7 = lVar7 + 1;
  } while (lVar7 != 0x40);
  lVar7 = 0;
  uVar11 = local_100 & 0x3f;
  local_100 = local_100 + 0x20;
  do {
    uVar10 = uVar11 + 1;
    *(undefined1 *)((long)&local_f8 + uVar11) = local_140[lVar7];
    uVar11 = uVar10;
    if (uVar10 == 0x40) {
      FUN_00101a78(&local_120,&local_f8);
      uVar11 = 0;
    }
    lVar7 = lVar7 + 1;
  } while (lVar7 != 0x20);
  FUN_00101890(&local_120,param_5);
  if (*(long *)(lVar2 + 0x28) != local_68) {
                    /* WARNING: Subroutine does not return */
    __stack_chk_fail();
  }
  return;
}


// ==== FUN_00101890 @ 00101890 size=488

void FUN_00101890(undefined4 *param_1,undefined1 *param_2)

{
  undefined4 *puVar1;
  uint uVar2;
  ulong uVar3;
  
  uVar3 = *(ulong *)(param_1 + 8);
  puVar1 = param_1 + 10;
  uVar2 = (uint)uVar3 & 0x3f;
  *(undefined1 *)((long)puVar1 + (uVar3 & 0x3f)) = 0x80;
  if (uVar2 < 0x38) {
    if (uVar2 == 0x37) goto LAB_0010192c;
    uVar2 = uVar2 + 1;
  }
  else {
    if (uVar2 != 0x3f) {
      memset((void *)((long)param_1 + (uVar3 & 0x3f) + 0x29),0,(ulong)(0x3e - uVar2) + 1);
    }
    FUN_00101a78(param_1,puVar1);
    uVar2 = 0;
  }
  memset((void *)((long)param_1 + (ulong)uVar2 + 0x28),0,(ulong)(0x37 - uVar2) + 1);
LAB_0010192c:
  uVar3 = (*(long *)(param_1 + 8) << 3 & 0xff00ff00ff00ff00U) >> 8 |
          (*(long *)(param_1 + 8) << 3 & 0xff00ff00ff00ffU) << 8;
  uVar3 = (uVar3 & 0xffff0000ffff0000) >> 0x10 | (uVar3 & 0xffff0000ffff) << 0x10;
  *(ulong *)(param_1 + 0x18) = uVar3 >> 0x20 | uVar3 << 0x20;
  FUN_00101a78(param_1,puVar1);
  *param_2 = *(undefined1 *)((long)param_1 + 3);
  param_2[1] = (char)*(undefined2 *)((long)param_1 + 2);
  param_2[2] = (char)((uint)*param_1 >> 8);
  param_2[3] = (char)*param_1;
  param_2[4] = *(undefined1 *)((long)param_1 + 7);
  param_2[5] = (char)*(undefined2 *)((long)param_1 + 6);
  param_2[6] = (char)((uint)param_1[1] >> 8);
  param_2[7] = (char)param_1[1];
  param_2[8] = *(undefined1 *)((long)param_1 + 0xb);
  param_2[9] = (char)*(undefined2 *)((long)param_1 + 10);
  param_2[10] = (char)((uint)param_1[2] >> 8);
  param_2[0xb] = (char)param_1[2];
  param_2[0xc] = *(undefined1 *)((long)param_1 + 0xf);
  param_2[0xd] = (char)*(undefined2 *)((long)param_1 + 0xe);
  param_2[0xe] = (char)((uint)param_1[3] >> 8);
  param_2[0xf] = (char)param_1[3];
  param_2[0x10] = *(undefined1 *)((long)param_1 + 0x13);
  param_2[0x11] = (char)*(undefined2 *)((long)param_1 + 0x12);
  param_2[0x12] = (char)((uint)param_1[4] >> 8);
  param_2[0x13] = (char)param_1[4];
  param_2[0x14] = *(undefined1 *)((long)param_1 + 0x17);
  param_2[0x15] = (char)*(undefined2 *)((long)param_1 + 0x16);
  param_2[0x16] = (char)((uint)param_1[5] >> 8);
  param_2[0x17] = (char)param_1[5];
  param_2[0x18] = *(undefined1 *)((long)param_1 + 0x1b);
  param_2[0x19] = (char)*(undefined2 *)((long)param_1 + 0x1a);
  param_2[0x1a] = (char)((uint)param_1[6] >> 8);
  param_2[0x1b] = (char)param_1[6];
  param_2[0x1c] = *(undefined1 *)((long)param_1 + 0x1f);
  param_2[0x1d] = (char)*(undefined2 *)((long)param_1 + 0x1e);
  param_2[0x1e] = (char)((uint)param_1[7] >> 8);
  param_2[0x1f] = (char)param_1[7];
  return;
}


// ==== FUN_00101a78 @ 00101a78 size=616

void FUN_00101a78(uint *param_1,undefined1 *param_2)

{
  long lVar1;
  int iVar2;
  uint uVar3;
  uint uVar4;
  long lVar5;
  uint uVar6;
  uint uVar7;
  uint uVar8;
  uint uVar9;
  uint uVar10;
  long lVar11;
  uint uVar12;
  uint uVar13;
  uint uVar14;
  uint uVar15;
  uint uVar16;
  uint uVar17;
  undefined8 local_168;
  undefined8 uStack_160;
  undefined8 local_158;
  undefined8 uStack_150;
  undefined8 local_148;
  undefined8 uStack_140;
  undefined8 local_138;
  undefined8 uStack_130;
  int local_128 [48];
  long local_68;
  
  lVar5 = tpidr_el0;
  local_68 = *(long *)(lVar5 + 0x28);
  uStack_160 = CONCAT17(param_2[0xc],
                        CONCAT16(param_2[0xd],
                                 CONCAT15(param_2[0xe],
                                          CONCAT14(param_2[0xf],
                                                   CONCAT13(param_2[8],
                                                            CONCAT12(param_2[9],
                                                                     CONCAT11(param_2[10],
                                                                              param_2[0xb])))))));
  uVar10 = CONCAT13(*param_2,CONCAT12(param_2[1],CONCAT11(param_2[2],param_2[3])));
  local_168 = CONCAT17(param_2[4],
                       CONCAT16(param_2[5],CONCAT15(param_2[6],CONCAT14(param_2[7],uVar10))));
  uStack_130 = CONCAT17(param_2[0x3c],
                        CONCAT16(param_2[0x3d],
                                 CONCAT15(param_2[0x3e],
                                          CONCAT14(param_2[0x3f],
                                                   CONCAT13(param_2[0x38],
                                                            CONCAT12(param_2[0x39],
                                                                     CONCAT11(param_2[0x3a],
                                                                              param_2[0x3b])))))));
  local_138 = CONCAT17(param_2[0x34],
                       CONCAT16(param_2[0x35],
                                CONCAT15(param_2[0x36],
                                         CONCAT14(param_2[0x37],
                                                  CONCAT13(param_2[0x30],
                                                           CONCAT12(param_2[0x31],
                                                                    CONCAT11(param_2[0x32],
                                                                             param_2[0x33])))))));
  uStack_140 = CONCAT17(param_2[0x2c],
                        CONCAT16(param_2[0x2d],
                                 CONCAT15(param_2[0x2e],
                                          CONCAT14(param_2[0x2f],
                                                   CONCAT13(param_2[0x28],
                                                            CONCAT12(param_2[0x29],
                                                                     CONCAT11(param_2[0x2a],
                                                                              param_2[0x2b])))))));
  local_148 = CONCAT17(param_2[0x24],
                       CONCAT16(param_2[0x25],
                                CONCAT15(param_2[0x26],
                                         CONCAT14(param_2[0x27],
                                                  CONCAT13(param_2[0x20],
                                                           CONCAT12(param_2[0x21],
                                                                    CONCAT11(param_2[0x22],
                                                                             param_2[0x23])))))));
  uStack_150 = CONCAT17(param_2[0x1c],
                        CONCAT16(param_2[0x1d],
                                 CONCAT15(param_2[0x1e],
                                          CONCAT14(param_2[0x1f],
                                                   CONCAT13(param_2[0x18],
                                                            CONCAT12(param_2[0x19],
                                                                     CONCAT11(param_2[0x1a],
                                                                              param_2[0x1b])))))));
  local_158 = CONCAT17(param_2[0x14],
                       CONCAT16(param_2[0x15],
                                CONCAT15(param_2[0x16],
                                         CONCAT14(param_2[0x17],
                                                  CONCAT13(param_2[0x10],
                                                           CONCAT12(param_2[0x11],
                                                                    CONCAT11(param_2[0x12],
                                                                             param_2[0x13])))))));
  lVar11 = 0;
  do {
    lVar1 = lVar11 + 4;
    uVar3 = *(uint *)((long)local_128 + lVar11 + -8);
    uVar4 = *(uint *)((long)local_128 + lVar11 + -0x3c);
    *(uint *)((long)local_128 + lVar11) =
         ((uVar3 >> 0x11 | uVar3 << 0xf) ^ (uVar3 >> 0x13 | uVar3 << 0xd) ^ uVar3 >> 10) +
         *(int *)((long)local_128 + lVar11 + -0x1c) + uVar10 +
         ((uVar4 >> 7 | uVar4 << 0x19) ^ (uVar4 >> 0x12 | uVar4 << 0xe) ^ uVar4 >> 3);
    lVar11 = lVar1;
    uVar10 = uVar4;
  } while (lVar1 != 0xc0);
  lVar11 = 0;
  uVar4 = param_1[2];
  uVar3 = *param_1;
  uVar15 = param_1[7];
  uVar6 = param_1[6];
  uVar7 = param_1[5];
  uVar10 = param_1[4];
  uVar14 = param_1[1];
  uVar9 = param_1[3];
  do {
    uVar8 = uVar14;
    uVar13 = uVar10;
    uVar17 = uVar7;
    uVar16 = uVar6;
    uVar14 = uVar3;
    uVar12 = uVar4;
    iVar2 = ((uVar13 >> 6 | uVar13 << 0x1a) ^ (uVar13 >> 0xb | uVar13 << 0x15) ^
            (uVar13 >> 0x19 | uVar13 << 7)) +
            (uVar17 & uVar13) + uVar15 + (uVar16 & (uVar13 ^ 0xffffffff)) +
            *(int *)((long)&DAT_001008cc + lVar11) + *(int *)((long)local_128 + lVar11 + -0x40);
    lVar11 = lVar11 + 4;
    uVar10 = iVar2 + uVar9;
    uVar3 = ((uVar12 ^ uVar8) & uVar14 ^ uVar12 & uVar8) +
            ((uVar14 >> 2 | uVar14 << 0x1e) ^ (uVar14 >> 0xd | uVar14 << 0x13) ^
            (uVar14 >> 0x16 | uVar14 << 10)) + iVar2;
    uVar4 = uVar8;
    uVar15 = uVar16;
    uVar6 = uVar17;
    uVar7 = uVar13;
    uVar9 = uVar12;
  } while (lVar11 != 0x100);
  param_1[2] = uVar8 + param_1[2];
  param_1[3] = uVar12 + param_1[3];
  param_1[4] = uVar10 + param_1[4];
  param_1[5] = uVar13 + param_1[5];
  *param_1 = uVar3 + *param_1;
  param_1[1] = uVar14 + param_1[1];
  param_1[6] = uVar17 + param_1[6];
  param_1[7] = uVar16 + param_1[7];
  if (*(long *)(lVar5 + 0x28) != local_68) {
                    /* WARNING: Subroutine does not return */
    __stack_chk_fail();
  }
  return;
}


// ==== FUN_00101ce0 @ 00101ce0 size=164

void FUN_00101ce0(undefined8 param_1,undefined8 param_2,undefined8 param_3,undefined8 param_4,
                 undefined8 param_5,undefined8 param_6,undefined8 param_7,undefined8 param_8,
                 undefined8 param_9)

{
  long lVar1;
  long lVar2;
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
  lVar2 = *(long *)(lVar1 + 0x28);
  ppuStack_68 = &local_70;
  uStack_58 = 0xffffff80ffffffe0;
  local_90 = param_6;
  uStack_88 = param_7;
  local_80 = param_8;
  uStack_78 = param_9;
  local_70 = (undefined1 *)register0x00000008;
  __vsnprintf_chk(param_2,param_4,0,param_3,param_5,&local_70,param_8,param_9,param_1);
  if (*(long *)(lVar1 + 0x28) != lVar2) {
                    /* WARNING: Subroutine does not return */
    __stack_chk_fail();
  }
  return;
}


// ==== FUN_00101d90 @ 00101d90 size=20

void FUN_00101d90(void)

{
  (*(code *)PTR_00106080)();
  return;
}


