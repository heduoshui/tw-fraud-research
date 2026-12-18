// #### 0011c590

/* WARNING: Type propagation algorithm not settling */

ulong vmInterpret(long *param_1,long *param_2,undefined8 *param_3)

{
  undefined4 *puVar1;
  undefined8 *puVar2;
  undefined8 *puVar3;
  undefined8 *puVar4;
  uint *puVar5;
  ulong uVar6;
  long lVar7;
  long lVar8;
  byte bVar9;
  byte bVar10;
  ushort uVar11;
  long lVar12;
  char cVar13;
  short sVar14;
  int iVar15;
  undefined4 uVar16;
  uint uVar17;
  undefined8 *puVar18;
  undefined2 *puVar19;
  undefined8 uVar20;
  ulong uVar21;
  long lVar22;
  ushort uVar23;
  int iVar24;
  undefined8 uVar25;
  int iVar26;
  code *pcVar27;
  undefined8 *puVar28;
  long lVar29;
  uint uVar30;
  undefined8 *puVar31;
  ushort *puVar32;
  byte *pbVar33;
  ulong uVar34;
  ulong uVar35;
  long lVar36;
  float fVar37;
  double dVar38;
  float fVar39;
  double dVar40;
  ulong local_e8;
  ulong local_d0;
  uint local_c8;
  undefined4 local_c4;
  undefined2 local_c0 [2];
  undefined2 local_bc [2];
  undefined1 local_b8 [4];
  undefined1 local_b4 [4];
  short local_b0 [2];
  ushort local_ac [2];
  char local_a8 [4];
  byte local_a4 [4];
  undefined8 local_a0 [5];
  ulong local_78;
  
  lVar12 = tpidr_el0;
  local_e8 = 0;
  local_78 = *(ulong *)(lVar12 + 0x28);
  lVar7 = param_2[2];
  lVar8 = param_2[3];
  puVar32 = (ushort *)*param_2;
  local_d0 = local_78;
LAB_0011c618:
  uVar11 = *puVar32;
  switch(uVar11 & 0xff) {
  case 0:
    goto switchD_0011c624_caseD_0;
  case 1:
    uVar34 = (ulong)(uVar11 >> 8);
    uVar11 = puVar32[1];
    if (*(char *)(lVar8 + uVar34) != '\0') {
      (**(code **)(*param_1 + 0xb8))(param_1,*(undefined8 *)(lVar7 + uVar34 * 8));
    }
    *(ulong *)(lVar7 + uVar34 * 8) =
         (ulong)(uint)((int)*(undefined8 *)(lVar7 + (ulong)(uVar11 >> 8) * 8) *
                      (int)*(undefined8 *)(lVar7 + (ulong)(uVar11 & 0xff) * 8));
    goto LAB_00121c14;
  case 2:
    uVar34 = (ulong)(uVar11 >> 8) & 0xf;
    if (*(char *)(lVar8 + uVar34) != '\0') {
      (**(code **)(*param_1 + 0xb8))(param_1,*(undefined8 *)(lVar7 + uVar34 * 8));
    }
    *(float *)(lVar7 + uVar34 * 8) =
         *(float *)(lVar7 + uVar34 * 8) / *(float *)(lVar7 + (ulong)(uVar11 >> 0xc) * 8);
    goto LAB_0011ff60;
  case 3:
    uVar34 = (ulong)(uVar11 >> 8);
    lVar22 = (**(code **)(*param_1 + 200))(param_1,*(undefined8 *)(lVar7 + (ulong)puVar32[1] * 8));
    cVar13 = *(char *)(lVar8 + uVar34);
    goto joined_r0x0011f948;
  case 4:
    lVar22 = *(long *)(lVar7 + ((ulong)puVar32[1] & 0xff) * 8);
    if (lVar22 == 0) goto LAB_001200d0;
    uVar34 = (ulong)(uVar11 >> 8);
    (**(code **)(*param_1 + 0x638))
              (param_1,lVar22,*(undefined8 *)(lVar7 + (ulong)(puVar32[1] >> 8) * 8),1,local_a4);
    if (*(char *)(lVar8 + uVar34) != '\0') {
      (**(code **)(*param_1 + 0xb8))(param_1,*(undefined8 *)(lVar7 + uVar34 * 8));
    }
    *(ulong *)(lVar7 + uVar34 * 8) = (ulong)local_a4[0];
    *(undefined1 *)(lVar8 + uVar34) = 0;
    cVar13 = (**(code **)(*param_1 + 0x720))(param_1);
    if (cVar13 == '\0') {
      puVar32 = puVar32 + 2;
      goto LAB_0011c618;
    }
    break;
  default:
    uVar23 = puVar32[1];
    uVar34 = (ulong)puVar32[2];
    if ((local_c8 & 1) == 0) goto LAB_0011f6c0;
    goto LAB_0011f698;
  case 6:
    iVar15 = (int)*(undefined8 *)(lVar7 + (ulong)(puVar32[1] >> 8) * 8);
    if (iVar15 == 0) goto LAB_00120130;
    iVar24 = (int)*(undefined8 *)(lVar7 + ((ulong)puVar32[1] & 0xff) * 8);
    if ((iVar24 == -0x80000000) && (iVar15 == -1)) {
      uVar17 = 0;
      uVar34 = (ulong)(uVar11 >> 8);
      cVar13 = *(char *)(lVar8 + uVar34);
    }
    else {
      iVar26 = 0;
      if (iVar15 != 0) {
        iVar26 = iVar24 / iVar15;
      }
      uVar17 = iVar24 - iVar26 * iVar15;
      uVar34 = (ulong)(uVar11 >> 8);
      cVar13 = *(char *)(lVar8 + uVar34);
    }
joined_r0x0011ce0c:
    if (cVar13 != '\0') {
      (**(code **)(*param_1 + 0xb8))(param_1,*(undefined8 *)(lVar7 + uVar34 * 8));
    }
    *(ulong *)(lVar7 + uVar34 * 8) = (ulong)uVar17;
    goto LAB_00120cf8;
  case 7:
    iVar15 = *(int *)(lVar7 + ((ulong)(uVar11 >> 9) & 0x78));
    if (iVar15 != 0) {
      uVar34 = (ulong)(uVar11 >> 8) & 0xf;
      iVar24 = (int)*(undefined8 *)(lVar7 + uVar34 * 8);
      if (iVar24 == -0x80000000 && iVar15 == -1) {
        uVar17 = 0;
        cVar13 = *(char *)(lVar8 + uVar34);
      }
      else {
        iVar26 = 0;
        if (iVar15 != 0) {
          iVar26 = iVar24 / iVar15;
        }
        uVar17 = iVar24 - iVar26 * iVar15;
LAB_0011d020:
        cVar13 = *(char *)(lVar8 + uVar34);
      }
joined_r0x0011c7c8:
      if (cVar13 != '\0') {
        (**(code **)(*param_1 + 0xb8))(param_1);
      }
      *(ulong *)(lVar7 + uVar34 * 8) = (ulong)uVar17;
      goto LAB_00120124;
    }
    goto LAB_00120130;
  case 8:
    uVar35 = (ulong)(uVar11 >> 8);
    cVar13 = *(char *)(lVar8 + uVar35);
    dVar38 = *(double *)(lVar7 + ((ulong)puVar32[1] & 0xff) * 8);
    dVar40 = *(double *)(lVar7 + (ulong)(puVar32[1] >> 8) * 8);
    uVar34 = 0xffffffff;
    if (dVar40 < dVar38) {
      uVar34 = 1;
    }
    uVar6 = 0xffffffff;
    if (dVar40 <= dVar38) {
      uVar6 = uVar34;
    }
    uVar21 = 0;
    if (dVar38 != dVar40) {
      uVar21 = uVar6;
    }
    goto joined_r0x0011e474;
  case 9:
    uVar35 = (ulong)(uVar11 >> 9) & 0x78;
    lVar22 = *(long *)(lVar7 + uVar35);
    if (lVar22 == 0) goto LAB_0011fe08;
    lVar36 = (*(code *)*param_3)(param_1,puVar32[1],0);
    if (lVar36 != 0) {
      uVar34 = (ulong)(uVar11 >> 8) & 0xf;
      if (*(char *)(lVar36 + 2) == 'F') {
        (**(code **)(*param_1 + 0x378))
                  (*(undefined4 *)(lVar7 + uVar34 * 8),param_1,lVar22,*(undefined8 *)(lVar36 + 8));
      }
      else if (*(char *)(lVar36 + 2) == 'I') {
        (**(code **)(*param_1 + 0x368))
                  (param_1,lVar22,*(undefined8 *)(lVar36 + 8),*(undefined8 *)(lVar7 + uVar34 * 8));
      }
      goto LAB_00121e34;
    }
    break;
  case 10:
    uVar34 = (ulong)(uVar11 >> 8);
    uVar11 = puVar32[1];
    if (*(char *)(lVar8 + uVar34) != '\0') {
      (**(code **)(*param_1 + 0xb8))(param_1,*(undefined8 *)(lVar7 + uVar34 * 8));
    }
    fVar37 = fmodf(*(float *)(lVar7 + (ulong)(uVar11 & 0xff) * 8),
                   *(float *)(lVar7 + (ulong)(uVar11 >> 8) * 8));
    goto LAB_0011eefc;
  case 0xb:
    lVar22 = *(long *)(lVar7 + ((ulong)puVar32[1] & 0xff) * 8);
    if (lVar22 == 0) goto LAB_001200d0;
    uVar34 = (ulong)(uVar11 >> 8);
    uVar20 = (**(code **)(*param_1 + 0x568))
                       (param_1,lVar22,*(undefined8 *)(lVar7 + (ulong)(puVar32[1] >> 8) * 8));
    if (*(char *)(lVar8 + uVar34) != '\0') {
      (**(code **)(*param_1 + 0xb8))(param_1,*(undefined8 *)(lVar7 + uVar34 * 8));
    }
    *(undefined8 *)(lVar7 + uVar34 * 8) = uVar20;
    *(undefined1 *)(lVar8 + uVar34) = 1;
    cVar13 = (**(code **)(*param_1 + 0x720))(param_1);
joined_r0x0011c98c:
    if (cVar13 == '\0') goto LAB_00121e34;
    break;
  case 0xc:
    dVar38 = *(double *)(lVar7 + ((ulong)(uVar11 >> 9) & 0x78));
    if (2147483647.0 <= dVar38) {
LAB_0011fea4:
      uVar35 = 0x7fffffff;
      uVar34 = (ulong)(uVar11 >> 8) & 0xf;
      cVar13 = *(char *)(lVar8 + uVar34);
    }
    else if (dVar38 <= -2147483648.0) {
LAB_001203c0:
      uVar35 = 0x80000000;
      uVar34 = (ulong)(uVar11 >> 8) & 0xf;
      cVar13 = *(char *)(lVar8 + uVar34);
    }
    else if (NAN(dVar38)) {
LAB_00122b30:
      uVar35 = 0;
      uVar34 = (ulong)(uVar11 >> 8) & 0xf;
      cVar13 = *(char *)(lVar8 + uVar34);
    }
    else {
      uVar35 = (ulong)(uint)(int)dVar38;
      uVar34 = (ulong)(uVar11 >> 8) & 0xf;
      cVar13 = *(char *)(lVar8 + uVar34);
    }
    goto joined_r0x0011de04;
  case 0xd:
    lVar22 = *(long *)(lVar7 + ((ulong)(uVar11 >> 9) & 0x78));
    if (lVar22 != 0) {
      uVar34 = (ulong)(uVar11 >> 8) & 0xf;
      lVar36 = *(long *)(lVar7 + uVar34 * 8);
      if (lVar36 == -0x8000000000000000 && lVar22 == -1) {
        lVar36 = 0;
        cVar13 = *(char *)(lVar8 + uVar34);
      }
      else {
        lVar29 = 0;
        if (lVar22 != 0) {
          lVar29 = lVar36 / lVar22;
        }
        lVar36 = lVar36 - lVar29 * lVar22;
        cVar13 = *(char *)(lVar8 + uVar34);
      }
joined_r0x0012010c:
      if (cVar13 != '\0') {
        (**(code **)(*param_1 + 0xb8))(param_1);
      }
      *(long *)(lVar7 + uVar34 * 8) = lVar36;
      goto LAB_00120124;
    }
    goto LAB_00120130;
  case 0xe:
    puVar19 = (undefined2 *)(*(code *)*param_3)(param_1,puVar32[1],1);
    if ((puVar19 != (undefined2 *)0x0) &&
       (lVar22 = (*(code *)param_3[3])(param_1,*puVar19), lVar22 != 0)) {
      uVar34 = (ulong)(uVar11 >> 8);
      if (*(char *)(lVar8 + uVar34) != '\0') {
                    /* try { // try from 0011eb68 to 0011eb87 has its CatchHandler @ 00122e38 */
        (**(code **)(*param_1 + 0xb8))(param_1,*(undefined8 *)(lVar7 + uVar34 * 8));
      }
      cVar13 = (**(code **)(*param_1 + 0x498))(param_1,lVar22,*(undefined8 *)(puVar19 + 4));
      *(ulong *)(lVar7 + uVar34 * 8) = (long)cVar13 & 0xffffffff;
      *(undefined1 *)(lVar8 + uVar34) = 0;
                    /* try { // try from 0011eba0 to 0011ebab has its CatchHandler @ 00122cf8 */
      (**(code **)(*param_1 + 0xb8))(param_1,lVar22);
      goto LAB_00121e34;
    }
    break;
  case 0xf:
    if ((int)*(undefined8 *)(lVar7 + ((ulong)(uVar11 >> 8) & 0xf) * 8) <
        *(int *)(lVar7 + ((ulong)(uVar11 >> 9) & 0x78))) goto switchD_0011c624_caseD_3c;
    puVar32 = puVar32 + 2;
    goto LAB_0011c618;
  case 0x10:
    lVar22 = *(long *)(lVar7 + ((ulong)(uVar11 >> 9) & 0x78));
    if (lVar22 != 0) {
      uVar34 = (ulong)(uVar11 >> 8) & 0xf;
      lVar36 = -0x8000000000000000;
      lVar29 = *(long *)(lVar7 + uVar34 * 8);
      if ((lVar29 != -0x8000000000000000 || lVar22 != -1) && (lVar36 = 0, lVar22 != 0)) {
        lVar36 = lVar29 / lVar22;
      }
      cVar13 = *(char *)(lVar8 + uVar34);
      goto joined_r0x0012010c;
    }
    goto LAB_00120130;
  case 0x11:
    uVar34 = (ulong)(uVar11 >> 8) & 0xf;
    if (*(char *)(lVar8 + uVar34) != '\0') {
      (**(code **)(*param_1 + 0xb8))(param_1,*(undefined8 *)(lVar7 + uVar34 * 8));
    }
    fVar37 = -*(float *)(lVar7 + (ulong)(uVar11 >> 0xc) * 8);
    goto LAB_0011f250;
  case 0x12:
    uVar34 = (ulong)(uVar11 >> 8);
    uVar11 = puVar32[1];
    if (*(char *)(lVar8 + uVar34) != '\0') {
      (**(code **)(*param_1 + 0xb8))(param_1,*(undefined8 *)(lVar7 + uVar34 * 8));
    }
    *(ulong *)(lVar7 + uVar34 * 8) = (ulong)uVar11 << 0x10;
    goto LAB_00121c14;
  case 0x13:
    lVar22 = *(long *)(lVar7 + ((ulong)puVar32[1] & 0xff) * 8);
    if (lVar22 == 0) goto LAB_001200d0;
    local_b4[0] = (undefined1)*(undefined8 *)(lVar7 + ((ulong)(uVar11 >> 5) & 0x7f8));
    (**(code **)(*param_1 + 0x678))
              (param_1,lVar22,*(undefined8 *)(lVar7 + (ulong)(puVar32[1] >> 8) * 8),1,local_b4);
    cVar13 = (**(code **)(*param_1 + 0x720))(param_1);
    if (cVar13 == '\0') {
      puVar32 = puVar32 + 2;
      goto LAB_0011c618;
    }
    break;
  case 0x15:
    iVar15 = FUN_0011c334(param_1,puVar32 + *(int *)(puVar32 + 1),
                          *(undefined4 *)(lVar7 + ((ulong)(uVar11 >> 5) & 0x7f8)));
    puVar32 = puVar32 + iVar15;
    goto LAB_0011c618;
  case 0x16:
    if (0 < *(int *)(lVar7 + ((ulong)(uVar11 >> 5) & 0x7f8))) goto switchD_0011c624_caseD_3c;
    puVar32 = puVar32 + 2;
    goto LAB_0011c618;
  case 0x17:
    uVar35 = (ulong)puVar32[1];
    lVar22 = *(long *)(lVar7 + (uVar35 & 0xff) * 8);
    if (lVar22 != 0) {
      uVar34 = *(ulong *)(lVar7 + (ulong)(puVar32[1] >> 8) * 8);
      uVar17 = (**(code **)(*param_1 + 0x558))(param_1,lVar22);
      lVar36 = *param_1;
      if (uVar17 <= (uint)uVar34) goto LAB_0011ead0;
      lVar36 = (**(code **)(lVar36 + 0x6f0))(param_1,lVar22,0);
      lVar29 = *param_1;
      *(int *)(lVar36 + (uVar34 & 0xffffffff) * 4) =
           (int)*(undefined8 *)(lVar7 + (ulong)(uVar11 >> 8) * 8);
      (**(code **)(lVar29 + 0x6f8))(param_1,lVar22,lVar36,0);
      cVar13 = (**(code **)(*param_1 + 0x720))(param_1);
      goto joined_r0x0011c98c;
    }
    goto LAB_0011fe08;
  case 0x18:
    fVar37 = *(float *)(lVar7 + ((ulong)(uVar11 >> 9) & 0x78));
    if (9.223372e+18 <= fVar37) {
LAB_0011ffac:
      lVar22 = 0x7fffffffffffffff;
      uVar34 = (ulong)(uVar11 >> 8) & 0xf;
      cVar13 = *(char *)(lVar8 + uVar34);
    }
    else if (fVar37 <= -9.223372e+18) {
LAB_001203d4:
      lVar22 = -0x8000000000000000;
      uVar34 = (ulong)(uVar11 >> 8) & 0xf;
      cVar13 = *(char *)(lVar8 + uVar34);
    }
    else if (NAN(fVar37)) {
LAB_00122b44:
      lVar22 = 0;
      uVar34 = (ulong)(uVar11 >> 8) & 0xf;
      cVar13 = *(char *)(lVar8 + uVar34);
    }
    else {
      lVar22 = (long)fVar37;
      uVar34 = (ulong)(uVar11 >> 8) & 0xf;
      cVar13 = *(char *)(lVar8 + uVar34);
    }
    goto joined_r0x0011ddc4;
  case 0x19:
    uVar35 = (ulong)(uVar11 >> 9) & 0x78;
    lVar22 = *(long *)(lVar7 + uVar35);
    if (lVar22 == 0) goto LAB_0011fe08;
    lVar36 = (*(code *)*param_3)(param_1,puVar32[1],0);
    if (lVar36 != 0) {
      uVar35 = (ulong)(uVar11 >> 8) & 0xf;
      uVar34 = (**(code **)(*param_1 + 0x310))(param_1,lVar22,*(undefined8 *)(lVar36 + 8));
      if (*(char *)(lVar8 + uVar35) != '\0') {
        (**(code **)(*param_1 + 0xb8))(param_1,*(undefined8 *)(lVar7 + uVar35 * 8));
      }
      *(ulong *)(lVar7 + uVar35 * 8) = uVar34 & 0xffff;
      puVar32 = puVar32 + 2;
      goto LAB_0011e85c;
    }
    break;
  case 0x1a:
    uVar34 = (ulong)(uVar11 >> 8);
    uVar11 = puVar32[1];
    if (*(char *)(lVar8 + uVar34) != '\0') {
      (**(code **)(*param_1 + 0xb8))(param_1,*(undefined8 *)(lVar7 + uVar34 * 8));
    }
    *(ulong *)(lVar7 + uVar34 * 8) =
         (ulong)((int)(char)(uVar11 >> 8) ^
                (uint)*(undefined8 *)(lVar7 + (ulong)(uVar11 & 0xff) * 8));
    goto LAB_00121c14;
  case 0x1c:
    dVar38 = *(double *)(lVar7 + ((ulong)puVar32[1] & 0xff) * 8);
    dVar40 = *(double *)(lVar7 + (ulong)(puVar32[1] >> 8) * 8);
    if (dVar38 == dVar40) {
LAB_0011f96c:
      lVar36 = 0;
      uVar34 = (ulong)(uVar11 >> 8);
      cVar13 = *(char *)(lVar8 + uVar34);
    }
    else {
      if (dVar40 <= dVar38) goto LAB_0012064c;
      uVar34 = (ulong)(uVar11 >> 8);
      cVar13 = *(char *)(lVar8 + uVar34);
joined_r0x0011dd1c:
      lVar36 = 0xffffffff;
    }
    goto joined_r0x00120bf0;
  case 0x1d:
    puVar19 = (undefined2 *)(*(code *)*param_3)(param_1,puVar32[1],1);
    if ((puVar19 != (undefined2 *)0x0) &&
       (lVar22 = (*(code *)param_3[3])(param_1,*puVar19), lVar22 != 0)) {
      uVar34 = (ulong)(uVar11 >> 8);
      if (*(char *)(lVar8 + uVar34) != '\0') {
                    /* try { // try from 0011f2a8 to 0011f2c7 has its CatchHandler @ 00122e58 */
        (**(code **)(*param_1 + 0xb8))(param_1,*(undefined8 *)(lVar7 + uVar34 * 8));
      }
      uVar20 = (**(code **)(*param_1 + 0x488))(param_1,lVar22,*(undefined8 *)(puVar19 + 4));
      *(undefined8 *)(lVar7 + uVar34 * 8) = uVar20;
      *(undefined1 *)(lVar8 + uVar34) = 1;
                    /* try { // try from 0011f2dc to 0011f2e7 has its CatchHandler @ 00122cfc */
      (**(code **)(*param_1 + 0xb8))(param_1,lVar22);
      goto LAB_00121e34;
    }
    break;
  case 0x1e:
    uVar34 = (ulong)(uVar11 >> 8) & 0xf;
    if (*(char *)(lVar8 + uVar34) != '\0') {
      (**(code **)(*param_1 + 0xb8))(param_1,*(undefined8 *)(lVar7 + uVar34 * 8));
    }
    *(ulong *)(lVar7 + uVar34 * 8) =
         *(ulong *)(lVar7 + (ulong)(uVar11 >> 0xc) * 8) | *(ulong *)(lVar7 + uVar34 * 8);
    goto LAB_0011ff60;
  case 0x1f:
  case 0x79:
  case 0x7a:
    uVar34 = (ulong)(uVar11 >> 8) & 0xf;
    if (*(char *)(lVar8 + uVar34) != '\0') {
      (**(code **)(*param_1 + 0xb8))(param_1,*(undefined8 *)(lVar7 + uVar34 * 8));
    }
    uVar35 = (ulong)(uint)-(int)*(undefined8 *)(lVar7 + (ulong)(uVar11 >> 0xc) * 8);
    goto LAB_0011ff5c;
  case 0x20:
    uVar35 = (ulong)(uVar11 >> 8);
    uVar11 = puVar32[1];
    if (*(char *)(lVar8 + uVar35) != '\0') {
      (**(code **)(*param_1 + 0xb8))(param_1,*(undefined8 *)(lVar7 + uVar35 * 8));
    }
    dVar38 = fmod(*(double *)(lVar7 + (ulong)(uVar11 & 0xff) * 8),
                  *(double *)(lVar7 + (ulong)(uVar11 >> 8) * 8));
    *(double *)(lVar7 + uVar35 * 8) = dVar38;
    goto LAB_0011ec40;
  case 0x21:
    local_d0 = *(ulong *)(lVar7 + ((ulong)(uVar11 >> 5) & 0x7f8));
    local_e8 = local_d0 >> 0x20;
    goto LAB_00122ba4;
  case 0x22:
    uVar34 = (ulong)(uVar11 >> 8) & 0xf;
    if (*(char *)(lVar8 + uVar34) != '\0') {
      (**(code **)(*param_1 + 0xb8))(param_1,*(undefined8 *)(lVar7 + uVar34 * 8));
    }
    *(ulong *)(lVar7 + uVar34 * 8) =
         (ulong)(uint)((int)*(undefined8 *)(lVar7 + uVar34 * 8) >>
                      ((uint)*(undefined8 *)(lVar7 + (ulong)(uVar11 >> 0xc) * 8) & 0x1f));
    goto LAB_0011ff60;
  case 0x23:
    uVar34 = (ulong)(uVar11 >> 8) & 0xf;
    if (*(char *)(lVar8 + uVar34) == '\0') {
      if ((int)*(undefined8 *)(lVar7 + uVar34 * 8) !=
          (int)*(undefined8 *)(lVar7 + ((ulong)(uVar11 >> 9) & 0x78)))
      goto switchD_0011c624_caseD_3c;
      puVar32 = puVar32 + 2;
      goto LAB_0011c618;
    }
    cVar13 = (**(code **)(*param_1 + 0xc0))(param_1);
    if (cVar13 != '\0') {
      puVar32 = puVar32 + 2;
      goto LAB_0011c618;
    }
  case 0x3c:
switchD_0011c624_caseD_3c:
    puVar32 = puVar32 + (short)puVar32[1];
    goto LAB_0011c618;
  case 0x24:
    uVar34 = (ulong)(uVar11 >> 8);
    uVar11 = puVar32[1];
    if (*(char *)(lVar8 + uVar34) != '\0') {
      (**(code **)(*param_1 + 0xb8))(param_1,*(undefined8 *)(lVar7 + uVar34 * 8));
    }
    *(ulong *)(lVar7 + uVar34 * 8) = (ulong)uVar11 << 0x30;
    goto LAB_00121c14;
  case 0x25:
  case 0x8e:
    uVar34 = (ulong)(uVar11 >> 8) & 0xf;
    if (*(char *)(lVar8 + uVar34) != '\0') {
      (**(code **)(*param_1 + 0xb8))(param_1,*(undefined8 *)(lVar7 + uVar34 * 8));
    }
    uVar35 = (ulong)*(uint *)(lVar7 + (ulong)(uVar11 >> 0xc) * 8);
    goto LAB_0011ff5c;
  case 0x26:
    uVar34 = (ulong)(uVar11 >> 8) & 0xf;
    uVar23 = puVar32[1];
    if (*(char *)(lVar8 + uVar34) != '\0') {
      (**(code **)(*param_1 + 0xb8))(param_1,*(undefined8 *)(lVar7 + uVar34 * 8));
    }
    *(ulong *)(lVar7 + uVar34 * 8) =
         (ulong)((uint)*(undefined8 *)(lVar7 + (ulong)(uVar11 >> 0xc) * 8) | (int)(short)uVar23);
    *(undefined1 *)(lVar8 + uVar34) = 0;
LAB_00121e34:
    puVar32 = puVar32 + 2;
    goto LAB_0011c618;
  case 0x27:
    uVar34 = (ulong)(uVar11 >> 8);
    uVar11 = puVar32[1];
    if (*(char *)(lVar8 + uVar34) != '\0') {
      (**(code **)(*param_1 + 0xb8))(param_1,*(undefined8 *)(lVar7 + uVar34 * 8));
    }
    fVar37 = *(float *)(lVar7 + (ulong)(uVar11 & 0xff) * 8) /
             *(float *)(lVar7 + (ulong)(uVar11 >> 8) * 8);
LAB_0011eefc:
    *(float *)(lVar7 + uVar34 * 8) = fVar37;
    goto LAB_00121c14;
  case 0x29:
    uVar34 = (ulong)(uVar11 >> 8);
    uVar35 = (ulong)*(int *)(puVar32 + 1);
    cVar13 = *(char *)(lVar8 + uVar34);
    goto joined_r0x0011c9a0;
  case 0x2b:
    uVar35 = (ulong)(uVar11 >> 9) & 0x78;
    lVar22 = *(long *)(lVar7 + uVar35);
    if (lVar22 == 0) goto LAB_0011fe08;
    lVar36 = (*(code *)*param_3)(param_1,puVar32[1],0);
    if (lVar36 == 0) break;
    uVar34 = (ulong)(uVar11 >> 8) & 0xf;
    if (*(char *)(lVar36 + 2) == 'I') {
      uVar35 = (**(code **)(*param_1 + 800))(param_1,lVar22);
      if (*(char *)(lVar8 + uVar34) != '\0') {
        (**(code **)(*param_1 + 0xb8))(param_1,*(undefined8 *)(lVar7 + uVar34 * 8));
      }
      *(ulong *)(lVar7 + uVar34 * 8) = uVar35 & 0xffffffff;
    }
    else {
      uVar16 = (**(code **)(*param_1 + 0x330))(param_1,lVar22,*(undefined8 *)(lVar36 + 8));
      if (*(char *)(lVar8 + uVar34) != '\0') {
        (**(code **)(*param_1 + 0xb8))(param_1,*(undefined8 *)(lVar7 + uVar34 * 8));
      }
      *(undefined4 *)(lVar7 + uVar34 * 8) = uVar16;
    }
    goto LAB_00121c14;
  case 0x2c:
    uVar34 = (ulong)(uVar11 >> 8) & 0xf;
    if (*(char *)(lVar8 + uVar34) == '\0') {
      if ((int)*(undefined8 *)(lVar7 + uVar34 * 8) ==
          (int)*(undefined8 *)(lVar7 + ((ulong)(uVar11 >> 9) & 0x78)))
      goto switchD_0011c624_caseD_3c;
      puVar32 = puVar32 + 2;
      goto LAB_0011c618;
    }
    cVar13 = (**(code **)(*param_1 + 0xc0))(param_1);
    if (cVar13 == '\0') {
      puVar32 = puVar32 + 2;
      goto LAB_0011c618;
    }
    goto switchD_0011c624_caseD_3c;
  case 0x2d:
    uVar34 = (ulong)(uVar11 >> 8) & 0xf;
    if (*(char *)(lVar8 + uVar34) != '\0') {
      (**(code **)(*param_1 + 0xb8))(param_1,*(undefined8 *)(lVar7 + uVar34 * 8));
    }
    *(ulong *)(lVar7 + uVar34 * 8) =
         *(ulong *)(lVar7 + (ulong)(uVar11 >> 0xc) * 8) ^ *(ulong *)(lVar7 + uVar34 * 8);
    goto LAB_0011ff60;
  case 0x2e:
    uVar34 = (ulong)(uVar11 >> 8) & 0xf;
    if (*(char *)(lVar8 + uVar34) != '\0') {
      (**(code **)(*param_1 + 0xb8))(param_1,*(undefined8 *)(lVar7 + uVar34 * 8));
    }
    *(long *)(lVar7 + uVar34 * 8) =
         *(long *)(lVar7 + uVar34 * 8) << (*(ulong *)(lVar7 + (ulong)(uVar11 >> 0xc) * 8) & 0x3f);
    goto LAB_0011ff60;
  case 0x2f:
    iVar15 = *(int *)(lVar7 + ((ulong)(uVar11 >> 9) & 0x78));
    if (iVar15 != 0) {
      uVar34 = (ulong)(uVar11 >> 8) & 0xf;
      uVar17 = 0x80000000;
      iVar24 = (int)*(undefined8 *)(lVar7 + uVar34 * 8);
      if (iVar24 == -0x80000000 && iVar15 == -1) goto LAB_0011d020;
      uVar17 = 0;
      if (iVar15 != 0) {
        uVar17 = iVar24 / iVar15;
      }
      cVar13 = *(char *)(lVar8 + uVar34);
      goto joined_r0x0011c7c8;
    }
    goto LAB_00120130;
  case 0x30:
    puVar19 = (undefined2 *)(*(code *)*param_3)(param_1,puVar32[1],1);
    if ((puVar19 != (undefined2 *)0x0) &&
       (lVar22 = (*(code *)param_3[3])(param_1,*puVar19), lVar22 != 0)) {
      if (*(char *)(puVar19 + 1) == 'F') {
                    /* try { // try from 00121dbc to 00121dc7 has its CatchHandler @ 00122c10 */
        (**(code **)(*param_1 + 0x508))
                  (*(undefined4 *)(lVar7 + (ulong)(uVar11 >> 8) * 8),param_1,lVar22,
                   *(undefined8 *)(puVar19 + 4));
      }
      else if (*(char *)(puVar19 + 1) == 'I') {
                    /* try { // try from 0011cc5c to 0011cc67 has its CatchHandler @ 00122c10 */
        (**(code **)(*param_1 + 0x4f8))
                  (param_1,lVar22,*(undefined8 *)(puVar19 + 4),
                   *(undefined8 *)(lVar7 + (ulong)(uVar11 >> 8) * 8));
      }
                    /* try { // try from 00121dd0 to 00121ddb has its CatchHandler @ 00122d04 */
      (**(code **)(*param_1 + 0xb8))(param_1,lVar22);
      goto LAB_00121e34;
    }
    break;
  case 0x32:
    puVar19 = (undefined2 *)(*(code *)*param_3)(param_1,puVar32[1],1);
    if ((puVar19 != (undefined2 *)0x0) &&
       (lVar22 = (*(code *)param_3[3])(param_1,*puVar19), lVar22 != 0)) {
                    /* try { // try from 0011efc0 to 0011efcb has its CatchHandler @ 00122d10 */
      (**(code **)(*param_1 + 0x4e0))
                (param_1,lVar22,*(undefined8 *)(puVar19 + 4),
                 *(undefined8 *)(lVar7 + (ulong)(uVar11 >> 8) * 8));
                    /* try { // try from 0011efd4 to 0011efdf has its CatchHandler @ 00122d0c */
      (**(code **)(*param_1 + 0xb8))(param_1,lVar22);
      goto LAB_00121e34;
    }
    break;
  case 0x33:
    uVar34 = (ulong)(uVar11 >> 8) & 0xf;
    if (*(char *)(lVar8 + uVar34) != '\0') {
      (**(code **)(*param_1 + 0xb8))(param_1,*(undefined8 *)(lVar7 + uVar34 * 8));
    }
    uVar35 = *(ulong *)(lVar7 + (ulong)(uVar11 >> 0xc) * 8);
    goto LAB_0011ff5c;
  case 0x34:
    uVar35 = (ulong)(uVar11 >> 9) & 0x78;
    lVar22 = *(long *)(lVar7 + uVar35);
    if (lVar22 == 0) goto LAB_0011fe08;
    lVar36 = (*(code *)*param_3)(param_1,puVar32[1],0);
    if (lVar36 != 0) {
      (**(code **)(*param_1 + 0x340))
                (param_1,lVar22,*(undefined8 *)(lVar36 + 8),
                 *(undefined8 *)(lVar7 + ((ulong)(uVar11 >> 8) & 0xf) * 8));
      goto LAB_00121e34;
    }
    break;
  case 0x35:
    uVar34 = (ulong)(uVar11 >> 8) & 0xf;
    if (*(char *)(lVar8 + uVar34) != '\0') {
      (**(code **)(*param_1 + 0xb8))(param_1,*(undefined8 *)(lVar7 + uVar34 * 8));
    }
    *(long *)(lVar7 + uVar34 * 8) =
         *(long *)(lVar7 + uVar34 * 8) - *(long *)(lVar7 + (ulong)(uVar11 >> 0xc) * 8);
    goto LAB_0011ff60;
  case 0x36:
    puVar19 = (undefined2 *)(*(code *)*param_3)(param_1,puVar32[1],1);
    if ((puVar19 != (undefined2 *)0x0) &&
       (lVar22 = (*(code *)param_3[3])(param_1,*puVar19), lVar22 != 0)) {
                    /* try { // try from 0011d08c to 0011d097 has its CatchHandler @ 00122d34 */
      (**(code **)(*param_1 + 0x4d0))
                (param_1,lVar22,*(undefined8 *)(puVar19 + 4),
                 *(undefined8 *)(lVar7 + (ulong)(uVar11 >> 8) * 8));
                    /* try { // try from 0011d0a0 to 0011d0ab has its CatchHandler @ 00122d30 */
      (**(code **)(*param_1 + 0xb8))(param_1,lVar22);
      goto LAB_00121e34;
    }
    break;
  case 0x37:
    lVar22 = *(long *)(lVar7 + ((ulong)puVar32[1] & 0xff) * 8);
    if (lVar22 == 0) goto LAB_001200d0;
    local_bc[0] = (undefined2)*(undefined8 *)(lVar7 + ((ulong)(uVar11 >> 5) & 0x7f8));
    (**(code **)(*param_1 + 0x688))
              (param_1,lVar22,*(undefined8 *)(lVar7 + (ulong)(puVar32[1] >> 8) * 8),1,local_bc);
    cVar13 = (**(code **)(*param_1 + 0x720))(param_1);
    if (cVar13 == '\0') {
      puVar32 = puVar32 + 2;
      goto LAB_0011c618;
    }
    break;
  case 0x38:
    uVar34 = (ulong)(uVar11 >> 8);
    uVar11 = puVar32[1];
    if (*(char *)(lVar8 + uVar34) != '\0') {
      (**(code **)(*param_1 + 0xb8))(param_1,*(undefined8 *)(lVar7 + uVar34 * 8));
    }
    *(long *)(lVar7 + uVar34 * 8) =
         *(long *)(lVar7 + (ulong)(uVar11 >> 8) * 8) * *(long *)(lVar7 + (ulong)(uVar11 & 0xff) * 8)
    ;
    goto LAB_00121c14;
  case 0x39:
    uVar34 = (ulong)(uVar11 >> 8) & 0xf;
    if (*(char *)(lVar8 + uVar34) != '\0') {
      (**(code **)(*param_1 + 0xb8))(param_1,*(undefined8 *)(lVar7 + uVar34 * 8));
    }
    *(double *)(lVar7 + uVar34 * 8) = (double)*(float *)(lVar7 + (ulong)(uVar11 >> 0xc) * 8);
    goto LAB_0011ff60;
  case 0x3a:
    uVar34 = (ulong)puVar32[1];
    uVar11 = puVar32[2];
    if (*(char *)(lVar8 + uVar34) != '\0') {
      (**(code **)(*param_1 + 0xb8))(param_1,*(undefined8 *)(lVar7 + uVar34 * 8));
    }
    puVar32 = puVar32 + 3;
    *(undefined8 *)(lVar7 + uVar34 * 8) = *(undefined8 *)(lVar7 + (ulong)uVar11 * 8);
    *(undefined1 *)(lVar8 + uVar34) = 0;
    goto LAB_0011c618;
  case 0x3b:
    if (*(int *)(lVar7 + ((ulong)(uVar11 >> 9) & 0x78)) <=
        (int)*(undefined8 *)(lVar7 + ((ulong)(uVar11 >> 8) & 0xf) * 8))
    goto switchD_0011c624_caseD_3c;
    puVar32 = puVar32 + 2;
    goto LAB_0011c618;
  case 0x3d:
    uVar34 = (ulong)(uVar11 >> 8);
    uVar11 = puVar32[1];
    if (*(char *)(lVar8 + uVar34) != '\0') {
      (**(code **)(*param_1 + 0xb8))(param_1,*(undefined8 *)(lVar7 + uVar34 * 8));
    }
    *(ulong *)(lVar7 + uVar34 * 8) =
         (ulong)(uint)((int)(char)(uVar11 >> 8) -
                      (int)*(undefined8 *)(lVar7 + (ulong)(uVar11 & 0xff) * 8));
LAB_00121c14:
    *(undefined1 *)(lVar8 + uVar34) = 0;
    puVar32 = puVar32 + 2;
    goto LAB_0011c618;
  case 0x3e:
  case 0x3f:
  case 0x40:
  case 0x41:
  case 0x42:
  case 0x43:
  case 0x45:
    uVar35 = (ulong)puVar32[1];
    lVar22 = *(long *)(lVar7 + (uVar35 & 0xff) * 8);
    if (lVar22 != 0) {
      uVar34 = *(ulong *)(lVar7 + (ulong)(puVar32[1] >> 8) * 8);
      uVar17 = (**(code **)(*param_1 + 0x558))(param_1,lVar22);
      lVar36 = *param_1;
      if (uVar17 <= (uint)uVar34) goto LAB_0011ead0;
      uVar35 = (ulong)(uVar11 >> 8);
      lVar36 = (**(code **)(lVar36 + 0x6f0))(param_1,lVar22,0);
      uVar17 = *(uint *)(lVar36 + (uVar34 & 0xffffffff) * 4);
      (**(code **)(*param_1 + 0x6f8))(param_1,lVar22,lVar36,2);
      if (*(char *)(lVar8 + uVar35) != '\0') {
        (**(code **)(*param_1 + 0xb8))(param_1,*(undefined8 *)(lVar7 + uVar35 * 8));
      }
      *(ulong *)(lVar7 + uVar35 * 8) = (ulong)uVar17;
      *(undefined1 *)(lVar8 + uVar35) = 0;
      cVar13 = (**(code **)(*param_1 + 0x720))(param_1);
      goto joined_r0x0011c98c;
    }
    goto LAB_0011fe08;
  case 0x44:
    uVar34 = (ulong)(uVar11 >> 8) & 0xf;
    if (*(char *)(lVar8 + uVar34) != '\0') {
      (**(code **)(*param_1 + 0xb8))(param_1,*(undefined8 *)(lVar7 + uVar34 * 8));
    }
    *(long *)(lVar7 + uVar34 * 8) =
         *(long *)(lVar7 + (ulong)(uVar11 >> 0xc) * 8) * *(long *)(lVar7 + uVar34 * 8);
    goto LAB_0011ff60;
  case 0x46:
    if (*(long *)(lVar7 + ((ulong)(uVar11 >> 5) & 0x7f8)) == 0) goto LAB_001200d0;
    iVar15 = (**(code **)(*param_1 + 0x6d0))(param_1);
    if (iVar15 == 0) {
      puVar32 = puVar32 + 1;
      goto LAB_0011c618;
    }
    break;
  case 0x47:
    iVar15 = FUN_0011c2dc(param_1,puVar32 + *(int *)(puVar32 + 1),
                          *(undefined4 *)(lVar7 + ((ulong)(uVar11 >> 5) & 0x7f8)));
    puVar32 = puVar32 + iVar15;
    goto LAB_0011c618;
  case 0x48:
    if (*(long *)(lVar7 + ((ulong)(uVar11 >> 5) & 0x7f8)) == 0) goto LAB_001200d0;
    (**(code **)(*param_1 + 0x68))(param_1);
    break;
  case 0x49:
    uVar35 = (ulong)(uVar11 >> 8);
    cVar13 = *(char *)(lVar8 + uVar35);
    uVar21 = (long)(short)puVar32[1];
    goto joined_r0x0011e474;
  case 0x4b:
    uVar34 = (ulong)(uVar11 >> 8) & 0xf;
    uVar23 = puVar32[1];
    if (*(char *)(lVar8 + uVar34) != '\0') {
      (**(code **)(*param_1 + 0xb8))(param_1,*(undefined8 *)(lVar7 + uVar34 * 8));
    }
    uVar35 = (ulong)(uint)((int)*(undefined8 *)(lVar7 + (ulong)(uVar11 >> 0xc) * 8) *
                          (int)(short)uVar23);
    goto LAB_0011fc6c;
  case 0x4c:
    uVar35 = (ulong)puVar32[2];
    local_c8 = 1;
    lVar22 = *(long *)(lVar7 + uVar35 * 8);
    uVar34 = uVar35;
    if (lVar22 == 0) goto LAB_0011ee68;
LAB_0011e930:
    lVar36 = (*(code *)param_3[1])(param_1,puVar32[1],0);
    if (lVar36 == 0) break;
    pbVar33 = *(byte **)(lVar36 + 8);
    bVar9 = *pbVar33;
    if (local_c8 == 0) {
      if (uVar11 < 0x1000) {
        puVar18 = local_a0;
      }
      else {
        uVar17 = 0;
        puVar28 = (undefined8 *)(lVar7 + (uVar34 >> 4 & 0xf) * 8);
        puVar3 = (undefined8 *)(lVar7 + (uVar34 >> 8 & 0xf) * 8);
        puVar31 = (undefined8 *)(lVar7 + ((ulong)(uVar11 >> 8) & 0xf) * 8);
        puVar4 = (undefined8 *)(lVar7 + (uVar34 >> 9 & 0x78));
        puVar18 = local_a0;
        do {
          iVar15 = 1;
          if ((int)uVar17 < 3) {
            if (uVar17 == 1) {
              bVar10 = *pbVar33;
              uVar30 = (uint)bVar10;
              if (bVar10 < 0x4a) {
                if (uVar30 == 0x45 || bVar10 < 0x45) {
                  if (uVar30 - 0x42 < 2) {
LAB_00121818:
                    uVar16 = (undefined4)*puVar28;
                    goto LAB_0012160c;
                  }
                  if (uVar30 == 0x44) {
                    uVar20 = *puVar28;
                    goto LAB_00121710;
                  }
                }
                else if (uVar30 == 0x46) {
                  *(undefined4 *)puVar18 = *(undefined4 *)puVar28;
                }
                else if (uVar30 == 0x49) goto LAB_00121818;
              }
              else if (uVar30 == 0x52 || bVar10 < 0x52) {
                if (uVar30 == 0x4a) {
                  uVar20 = *puVar28;
                  goto LAB_00121854;
                }
                if (uVar30 == 0x4c) {
                  uVar20 = *puVar28;
                  goto LAB_00121798;
                }
              }
              else if ((uVar30 == 0x5a) || (uVar30 == 0x53)) goto LAB_00121818;
            }
            else if (uVar17 == 2) {
              bVar10 = *pbVar33;
              uVar30 = (uint)bVar10;
              if (bVar10 < 0x4a) {
                if (uVar30 == 0x45 || bVar10 < 0x45) {
                  if (uVar30 - 0x42 < 2) {
LAB_00121608:
                    uVar16 = (undefined4)*puVar3;
                    goto LAB_0012160c;
                  }
                  if (uVar30 == 0x44) {
                    uVar20 = *puVar3;
                    goto LAB_00121710;
                  }
                }
                else if (bVar10 == 0x46) {
                  *(undefined4 *)puVar18 = *(undefined4 *)puVar3;
                }
                else if (bVar10 == 0x49) goto LAB_00121608;
              }
              else if (bVar10 < 0x53) {
                if (uVar30 == 0x4a) {
                  uVar20 = *puVar3;
                  goto LAB_00121854;
                }
                if (uVar30 == 0x4c) {
                  uVar20 = *puVar3;
                  goto LAB_00121798;
                }
              }
              else if ((uVar30 == 0x5a) || (uVar30 == 0x53)) goto LAB_00121608;
            }
          }
          else if (uVar17 == 3) {
            bVar10 = *pbVar33;
            uVar30 = (uint)bVar10;
            if (bVar10 < 0x4a) {
              if (uVar30 == 0x45 || bVar10 < 0x45) {
                if (uVar30 - 0x42 < 2) {
LAB_00121830:
                  uVar16 = (undefined4)*puVar4;
LAB_0012160c:
                  *(undefined4 *)puVar18 = uVar16;
LAB_00121610:
                  iVar15 = 1;
                }
                else if (uVar30 == 0x44) {
                  uVar20 = *puVar4;
LAB_00121710:
                  *puVar18 = uVar20;
                  iVar15 = 2;
                }
              }
              else if (uVar30 == 0x46) {
                *(undefined4 *)puVar18 = *(undefined4 *)puVar4;
              }
              else if (uVar30 == 0x49) goto LAB_00121830;
            }
            else if (uVar30 == 0x52 || bVar10 < 0x52) {
              if (uVar30 == 0x4a) {
                uVar20 = *puVar4;
LAB_00121854:
                *puVar18 = uVar20;
                iVar15 = 2;
              }
              else if (uVar30 == 0x4c) {
                uVar20 = *puVar4;
LAB_00121798:
                *puVar18 = uVar20;
                goto LAB_00121610;
              }
            }
            else if ((uVar30 == 0x5a) || (uVar30 == 0x53)) goto LAB_00121830;
          }
          else if (uVar17 == 4) {
            bVar10 = *pbVar33;
            uVar30 = (uint)bVar10;
            if (bVar10 < 0x4a) {
              if (uVar30 == 0x45 || bVar10 < 0x45) {
                if (uVar30 - 0x42 < 2) {
LAB_00121800:
                  uVar16 = (undefined4)*puVar31;
                  goto LAB_0012160c;
                }
                if (uVar30 == 0x44) {
                  uVar20 = *puVar31;
                  goto LAB_00121710;
                }
              }
              else if (uVar30 == 0x46) {
                *(undefined4 *)puVar18 = *(undefined4 *)puVar31;
              }
              else if (uVar30 == 0x49) goto LAB_00121800;
            }
            else if (uVar30 == 0x52 || bVar10 < 0x52) {
              if (uVar30 == 0x4a) {
                uVar20 = *puVar31;
                goto LAB_00121854;
              }
              if (uVar30 == 0x4c) {
                uVar20 = *puVar31;
                goto LAB_00121798;
              }
            }
            else if ((uVar30 == 0x5a) || (uVar30 == 0x53)) goto LAB_00121800;
          }
          uVar17 = iVar15 + uVar17;
          puVar18 = puVar18 + 1;
          pbVar33 = pbVar33 + 1;
        } while (uVar17 < uVar11 >> 0xc);
        puVar18 = local_a0;
      }
joined_r0x00121898:
      if (bVar9 < 0x4a) goto LAB_00120584;
LAB_0011e99c:
      if (bVar9 < 0x53) {
        if (bVar9 == 0x4a) {
          local_d0 = (**(code **)(*param_1 + 0x1b0))
                               (param_1,lVar22,*(undefined8 *)(lVar36 + 0x10),puVar18 + 1);
          local_e8 = local_d0 >> 0x20;
        }
        else if (bVar9 == 0x4c) {
          local_d0 = (**(code **)(*param_1 + 0x120))
                               (param_1,lVar22,*(undefined8 *)(lVar36 + 0x10),puVar18 + 1);
          local_e8 = local_d0 >> 0x20;
          if ((local_d0 != 0) && ((char)puVar32[3] != -99)) {
            (**(code **)(*param_1 + 0xb8))(param_1,local_d0);
          }
        }
      }
      else if (bVar9 == 0x53) {
        sVar14 = (**(code **)(*param_1 + 0x180))
                           (param_1,lVar22,*(undefined8 *)(lVar36 + 0x10),puVar18 + 1);
        local_d0 = (ulong)(uint)(int)sVar14;
      }
      else if (bVar9 == 0x56) {
        (**(code **)(*param_1 + 0x1f8))(param_1,lVar22,*(undefined8 *)(lVar36 + 0x10),puVar18 + 1);
      }
      else if (bVar9 == 0x5a) {
        uVar17 = (**(code **)(*param_1 + 0x138))
                           (param_1,lVar22,*(undefined8 *)(lVar36 + 0x10),puVar18 + 1);
        local_d0 = (ulong)(uVar17 & 0xff);
      }
    }
    else {
      puVar18 = malloc((ulong)(uVar11 >> 8) << 3);
      if ((0xff < uVar11) && (0x1ff < uVar11)) {
        uVar17 = 1;
        lVar29 = 8;
        do {
          pbVar33 = pbVar33 + 1;
          bVar10 = *pbVar33;
          iVar15 = 1;
          uVar30 = (uint)bVar10;
          iVar24 = (int)uVar34;
          if (bVar10 < 0x4a) {
            if (uVar30 == 0x45 || bVar10 < 0x45) {
              if (uVar30 - 0x42 < 2) {
LAB_001214fc:
                *(int *)((long)puVar18 + lVar29) =
                     (int)*(undefined8 *)(lVar7 + (ulong)(uVar17 + iVar24) * 8);
LAB_00121508:
                iVar15 = 1;
              }
              else if (uVar30 == 0x44) {
                *(undefined8 *)((long)puVar18 + lVar29) =
                     *(undefined8 *)(lVar7 + (ulong)(uVar17 + iVar24) * 8);
                goto LAB_001215a0;
              }
            }
            else if (bVar10 == 0x46) {
              iVar15 = 1;
              *(undefined4 *)((long)puVar18 + lVar29) =
                   *(undefined4 *)(lVar7 + (ulong)(uVar17 + iVar24) * 8);
            }
            else if (bVar10 == 0x49) goto LAB_001214fc;
          }
          else if (bVar10 < 0x53) {
            if (uVar30 == 0x4a) {
              *(undefined8 *)((long)puVar18 + lVar29) =
                   *(undefined8 *)(lVar7 + (ulong)(uVar17 + iVar24) * 8);
LAB_001215a0:
              iVar15 = 2;
            }
            else if (uVar30 == 0x4c) {
              *(undefined8 *)((long)puVar18 + lVar29) =
                   *(undefined8 *)(lVar7 + (ulong)(uVar17 + iVar24) * 8);
              goto LAB_00121508;
            }
          }
          else if ((uVar30 == 0x5a) || (uVar30 == 0x53)) goto LAB_001214fc;
          uVar17 = iVar15 + uVar17;
          lVar29 = lVar29 + 8;
        } while (uVar17 < uVar11 >> 8);
        goto joined_r0x00121898;
      }
      if (0x49 < bVar9) goto LAB_0011e99c;
LAB_00120584:
      if (bVar9 < 0x44) {
        if (bVar9 == 0x42) {
          cVar13 = (**(code **)(*param_1 + 0x150))
                             (param_1,lVar22,*(undefined8 *)(lVar36 + 0x10),puVar18 + 1);
          local_d0 = (ulong)(uint)(int)cVar13;
        }
        else if (bVar9 == 0x43) {
          uVar17 = (**(code **)(*param_1 + 0x168))
                             (param_1,lVar22,*(undefined8 *)(lVar36 + 0x10),puVar18 + 1);
          local_d0 = (ulong)(uVar17 & 0xffff);
        }
      }
      else if (bVar9 == 0x44) {
        local_d0 = (**(code **)(*param_1 + 0x1e0))
                             (param_1,lVar22,*(undefined8 *)(lVar36 + 0x10),puVar18 + 1);
        local_e8 = local_d0 >> 0x20;
      }
      else if (bVar9 == 0x46) {
        uVar17 = (**(code **)(*param_1 + 0x1c8))
                           (param_1,lVar22,*(undefined8 *)(lVar36 + 0x10),puVar18 + 1);
        local_d0 = (ulong)uVar17;
      }
      else if (bVar9 == 0x49) {
        local_d0 = (**(code **)(*param_1 + 0x198))
                             (param_1,lVar22,*(undefined8 *)(lVar36 + 0x10),puVar18 + 1);
      }
    }
    if (puVar18 != local_a0) {
      free(puVar18);
    }
    cVar13 = (**(code **)(*param_1 + 0x720))(param_1);
    if (cVar13 == '\0') {
      puVar32 = puVar32 + 3;
      goto LAB_0011c618;
    }
    break;
  case 0x4d:
    uVar34 = (ulong)(uVar11 >> 8);
    uVar11 = puVar32[1];
    if (*(char *)(lVar8 + uVar34) != '\0') {
      (**(code **)(*param_1 + 0xb8))(param_1,*(undefined8 *)(lVar7 + uVar34 * 8));
    }
    *(ulong *)(lVar7 + uVar34 * 8) =
         (ulong)(uint)((int)*(undefined8 *)(lVar7 + (ulong)(uVar11 >> 8) * 8) +
                      (int)*(undefined8 *)(lVar7 + (ulong)(uVar11 & 0xff) * 8));
    goto LAB_0011c610;
  case 0x4e:
    uVar34 = (ulong)puVar32[2];
    local_c8 = 0;
    uVar35 = uVar34 & 0xf;
    lVar22 = *(long *)(lVar7 + uVar35 * 8);
    if (lVar22 == 0) goto LAB_0011fe08;
LAB_0011e730:
    puVar19 = (undefined2 *)(*(code *)param_3[1])(param_1,puVar32[1],0);
    if (puVar19 != (undefined2 *)0x0) {
      pbVar33 = *(byte **)(puVar19 + 4);
      bVar9 = *pbVar33;
      if (local_c8 == 0) {
        if (uVar11 < 0x1000) {
          puVar18 = local_a0;
        }
        else {
          puVar28 = (undefined8 *)(lVar7 + (uVar34 >> 4 & 0xf) * 8);
          puVar3 = (undefined8 *)(lVar7 + (uVar34 >> 8 & 0xf) * 8);
          puVar31 = (undefined8 *)(lVar7 + ((ulong)(uVar11 >> 8) & 0xf) * 8);
          uVar17 = 0;
          puVar4 = (undefined8 *)(lVar7 + (uVar34 >> 9 & 0x78));
          puVar18 = local_a0;
          do {
            iVar15 = 1;
            if ((int)uVar17 < 3) {
              if (uVar17 == 1) {
                bVar10 = *pbVar33;
                uVar30 = (uint)bVar10;
                if (bVar10 < 0x4a) {
                  if (uVar30 == 0x45 || bVar10 < 0x45) {
                    if (uVar30 - 0x42 < 2) {
LAB_001213bc:
                      uVar16 = (undefined4)*puVar28;
                      goto LAB_001211b0;
                    }
                    if (uVar30 == 0x44) {
                      uVar20 = *puVar28;
                      goto LAB_001212b4;
                    }
                  }
                  else if (uVar30 == 0x46) {
                    *(undefined4 *)puVar18 = *(undefined4 *)puVar28;
                  }
                  else if (uVar30 == 0x49) goto LAB_001213bc;
                }
                else if (uVar30 == 0x52 || bVar10 < 0x52) {
                  if (uVar30 == 0x4a) {
                    uVar20 = *puVar28;
                    goto LAB_001213f8;
                  }
                  if (uVar30 == 0x4c) {
                    uVar20 = *puVar28;
                    goto LAB_0012133c;
                  }
                }
                else if ((uVar30 == 0x5a) || (uVar30 == 0x53)) goto LAB_001213bc;
              }
              else if (uVar17 == 2) {
                bVar10 = *pbVar33;
                uVar30 = (uint)bVar10;
                if (bVar10 < 0x4a) {
                  if (uVar30 == 0x45 || bVar10 < 0x45) {
                    if (uVar30 - 0x42 < 2) {
LAB_001211ac:
                      uVar16 = (undefined4)*puVar3;
                      goto LAB_001211b0;
                    }
                    if (uVar30 == 0x44) {
                      uVar20 = *puVar3;
                      goto LAB_001212b4;
                    }
                  }
                  else if (bVar10 == 0x46) {
                    *(undefined4 *)puVar18 = *(undefined4 *)puVar3;
                  }
                  else if (bVar10 == 0x49) goto LAB_001211ac;
                }
                else if (bVar10 < 0x53) {
                  if (uVar30 == 0x4a) {
                    uVar20 = *puVar3;
                    goto LAB_001213f8;
                  }
                  if (uVar30 == 0x4c) {
                    uVar20 = *puVar3;
                    goto LAB_0012133c;
                  }
                }
                else if ((uVar30 == 0x5a) || (uVar30 == 0x53)) goto LAB_001211ac;
              }
            }
            else if (uVar17 == 3) {
              bVar10 = *pbVar33;
              uVar30 = (uint)bVar10;
              if (bVar10 < 0x4a) {
                if (uVar30 == 0x45 || bVar10 < 0x45) {
                  if (uVar30 - 0x42 < 2) {
LAB_001213d4:
                    uVar16 = (undefined4)*puVar4;
LAB_001211b0:
                    *(undefined4 *)puVar18 = uVar16;
LAB_001211b4:
                    iVar15 = 1;
                  }
                  else if (uVar30 == 0x44) {
                    uVar20 = *puVar4;
LAB_001212b4:
                    *puVar18 = uVar20;
                    iVar15 = 2;
                  }
                }
                else if (uVar30 == 0x46) {
                  *(undefined4 *)puVar18 = *(undefined4 *)puVar4;
                }
                else if (uVar30 == 0x49) goto LAB_001213d4;
              }
              else if (uVar30 == 0x52 || bVar10 < 0x52) {
                if (uVar30 == 0x4a) {
                  uVar20 = *puVar4;
LAB_001213f8:
                  *puVar18 = uVar20;
                  iVar15 = 2;
                }
                else if (uVar30 == 0x4c) {
                  uVar20 = *puVar4;
LAB_0012133c:
                  *puVar18 = uVar20;
                  goto LAB_001211b4;
                }
              }
              else if ((uVar30 == 0x5a) || (uVar30 == 0x53)) goto LAB_001213d4;
            }
            else if (uVar17 == 4) {
              bVar10 = *pbVar33;
              uVar30 = (uint)bVar10;
              if (bVar10 < 0x4a) {
                if (uVar30 == 0x45 || bVar10 < 0x45) {
                  if (uVar30 - 0x42 < 2) {
LAB_001213a4:
                    uVar16 = (undefined4)*puVar31;
                    goto LAB_001211b0;
                  }
                  if (uVar30 == 0x44) {
                    uVar20 = *puVar31;
                    goto LAB_001212b4;
                  }
                }
                else if (uVar30 == 0x46) {
                  *(undefined4 *)puVar18 = *(undefined4 *)puVar31;
                }
                else if (uVar30 == 0x49) goto LAB_001213a4;
              }
              else if (uVar30 == 0x52 || bVar10 < 0x52) {
                if (uVar30 == 0x4a) {
                  uVar20 = *puVar31;
                  goto LAB_001213f8;
                }
                if (uVar30 == 0x4c) {
                  uVar20 = *puVar31;
                  goto LAB_0012133c;
                }
              }
              else if ((uVar30 == 0x5a) || (uVar30 == 0x53)) goto LAB_001213a4;
            }
            uVar17 = iVar15 + uVar17;
            puVar18 = puVar18 + 1;
            pbVar33 = pbVar33 + 1;
          } while (uVar17 < uVar11 >> 0xc);
          puVar18 = local_a0;
        }
      }
      else {
        puVar18 = malloc((ulong)(uVar11 >> 8) << 3);
        if ((0xff < uVar11) && (0x1ff < uVar11)) {
          uVar17 = 1;
          lVar36 = 8;
          do {
            pbVar33 = pbVar33 + 1;
            bVar10 = *pbVar33;
            iVar15 = 1;
            uVar30 = (uint)bVar10;
            iVar24 = (int)uVar34;
            if (bVar10 < 0x4a) {
              if (uVar30 == 0x45 || bVar10 < 0x45) {
                if (uVar30 - 0x42 < 2) {
LAB_00120180:
                  *(int *)((long)puVar18 + lVar36) =
                       (int)*(undefined8 *)(lVar7 + (ulong)(uVar17 + iVar24) * 8);
LAB_0012018c:
                  iVar15 = 1;
                }
                else if (uVar30 == 0x44) {
                  *(undefined8 *)((long)puVar18 + lVar36) =
                       *(undefined8 *)(lVar7 + (ulong)(uVar17 + iVar24) * 8);
                  goto LAB_00120224;
                }
              }
              else if (bVar10 == 0x46) {
                iVar15 = 1;
                *(undefined4 *)((long)puVar18 + lVar36) =
                     *(undefined4 *)(lVar7 + (ulong)(uVar17 + iVar24) * 8);
              }
              else if (bVar10 == 0x49) goto LAB_00120180;
            }
            else if (bVar10 < 0x53) {
              if (uVar30 == 0x4a) {
                *(undefined8 *)((long)puVar18 + lVar36) =
                     *(undefined8 *)(lVar7 + (ulong)(uVar17 + iVar24) * 8);
LAB_00120224:
                iVar15 = 2;
              }
              else if (uVar30 == 0x4c) {
                *(undefined8 *)((long)puVar18 + lVar36) =
                     *(undefined8 *)(lVar7 + (ulong)(uVar17 + iVar24) * 8);
                goto LAB_0012018c;
              }
            }
            else if ((uVar30 == 0x5a) || (uVar30 == 0x53)) goto LAB_00120180;
            uVar17 = iVar15 + uVar17;
            lVar36 = lVar36 + 8;
          } while (uVar17 < uVar11 >> 8);
        }
      }
      uVar20 = (*(code *)param_3[3])(param_1,*puVar19);
      if (bVar9 < 0x4a) {
        if (bVar9 < 0x44) {
          if (bVar9 == 0x42) {
            cVar13 = (**(code **)(*param_1 + 0x240))
                               (param_1,lVar22,uVar20,*(undefined8 *)(puVar19 + 8),puVar18 + 1);
            local_d0 = (ulong)(uint)(int)cVar13;
          }
          else if (bVar9 == 0x43) {
            uVar17 = (**(code **)(*param_1 + 600))
                               (param_1,lVar22,uVar20,*(undefined8 *)(puVar19 + 8),puVar18 + 1);
            local_d0 = (ulong)(uVar17 & 0xffff);
          }
        }
        else if (bVar9 == 0x44) {
          local_d0 = (**(code **)(*param_1 + 0x2d0))
                               (param_1,lVar22,uVar20,*(undefined8 *)(puVar19 + 8),puVar18 + 1);
          local_e8 = local_d0 >> 0x20;
        }
        else if (bVar9 == 0x46) {
          local_d0 = (**(code **)(*param_1 + 0x2b8))
                               (param_1,lVar22,uVar20,*(undefined8 *)(puVar19 + 8),puVar18 + 1);
          local_d0 = local_d0 & 0xffffffff;
        }
        else if (bVar9 == 0x49) {
          local_d0 = (**(code **)(*param_1 + 0x288))
                               (param_1,lVar22,uVar20,*(undefined8 *)(puVar19 + 8),puVar18 + 1);
        }
      }
      else if (bVar9 < 0x53) {
        if (bVar9 == 0x4a) {
          local_d0 = (**(code **)(*param_1 + 0x2a0))
                               (param_1,lVar22,uVar20,*(undefined8 *)(puVar19 + 8),puVar18 + 1);
          local_e8 = local_d0 >> 0x20;
        }
        else if (bVar9 == 0x4c) {
          local_d0 = (**(code **)(*param_1 + 0x210))
                               (param_1,lVar22,uVar20,*(undefined8 *)(puVar19 + 8),puVar18 + 1);
          local_e8 = local_d0 >> 0x20;
          if ((local_d0 != 0) && ((char)puVar32[3] != -99)) {
            (**(code **)(*param_1 + 0xb8))(param_1,local_d0);
          }
        }
      }
      else if (bVar9 == 0x53) {
        sVar14 = (**(code **)(*param_1 + 0x270))
                           (param_1,lVar22,uVar20,*(undefined8 *)(puVar19 + 8),puVar18 + 1);
        local_d0 = (ulong)(uint)(int)sVar14;
      }
      else if (bVar9 == 0x56) {
        (**(code **)(*param_1 + 0x2e8))
                  (param_1,lVar22,uVar20,*(undefined8 *)(puVar19 + 8),puVar18 + 1);
      }
      else if (bVar9 == 0x5a) {
        uVar17 = (**(code **)(*param_1 + 0x228))
                           (param_1,lVar22,uVar20,*(undefined8 *)(puVar19 + 8),puVar18 + 1);
        local_d0 = (ulong)(uVar17 & 0xff);
      }
      (**(code **)(*param_1 + 0xb8))(param_1,uVar20);
      if (puVar18 != local_a0) {
        free(puVar18);
      }
      cVar13 = (**(code **)(*param_1 + 0x720))(param_1);
      goto joined_r0x0012282c;
    }
    break;
  case 0x50:
    uVar23 = puVar32[1];
    if (*(char *)(lVar8 + (ulong)(uVar11 >> 8)) != '\0') {
      (**(code **)(*param_1 + 0xb8))(param_1,*(undefined8 *)(lVar7 + (ulong)(uVar11 >> 8) * 8));
    }
    fVar37 = *(float *)(lVar7 + (ulong)(uVar23 & 0xff) * 8) +
             *(float *)(lVar7 + (ulong)(uVar23 >> 8) * 8);
    goto LAB_0011c608;
  case 0x51:
    uVar34 = (ulong)(uVar11 >> 8) & 0xf;
    if (*(char *)(lVar8 + uVar34) != '\0') {
      (**(code **)(*param_1 + 0xb8))(param_1,*(undefined8 *)(lVar7 + uVar34 * 8));
    }
    *(ulong *)(lVar7 + uVar34 * 8) =
         (ulong)(uint)((int)*(undefined8 *)(lVar7 + uVar34 * 8) -
                      (int)*(undefined8 *)(lVar7 + (ulong)(uVar11 >> 0xc) * 8));
    goto LAB_0011ff60;
  case 0x52:
    uVar34 = (ulong)(uVar11 >> 8);
    uVar11 = puVar32[1];
    if (*(char *)(lVar8 + uVar34) != '\0') {
      (**(code **)(*param_1 + 0xb8))(param_1,*(undefined8 *)(lVar7 + uVar34 * 8));
    }
    *(ulong *)(lVar7 + uVar34 * 8) =
         (ulong)(uint)((int)*(undefined8 *)(lVar7 + (ulong)(uVar11 & 0xff) * 8) +
                      (int)(char)(uVar11 >> 8));
    goto LAB_0011c610;
  case 0x53:
    puVar5 = (uint *)(lVar7 + ((ulong)(uVar11 >> 5) & 0x7f8));
    local_d0 = (ulong)*puVar5;
    local_e8 = (ulong)puVar5[1];
    goto LAB_00122ba4;
  case 0x54:
    uVar34 = (ulong)(uVar11 >> 8) & 0xf;
    if (*(char *)(lVar8 + uVar34) != '\0') {
      (**(code **)(*param_1 + 0xb8))(param_1,*(undefined8 *)(lVar7 + uVar34 * 8));
    }
    *(double *)(lVar7 + uVar34 * 8) =
         *(double *)(lVar7 + uVar34 * 8) / *(double *)(lVar7 + (ulong)(uVar11 >> 0xc) * 8);
    goto LAB_0011ff60;
  case 0x55:
    uVar34 = (ulong)(uVar11 >> 8) & 0xf;
    if (*(char *)(lVar8 + uVar34) != '\0') {
      (**(code **)(*param_1 + 0xb8))(param_1,*(undefined8 *)(lVar7 + uVar34 * 8));
    }
    *(double *)(lVar7 + uVar34 * 8) = (double)*(long *)(lVar7 + (ulong)(uVar11 >> 0xc) * 8);
    goto LAB_0011ff60;
  case 0x56:
    uVar35 = (ulong)(uVar11 >> 9) & 0x78;
    lVar22 = *(long *)(lVar7 + uVar35);
    if (lVar22 == 0) goto LAB_0011fe08;
    lVar36 = (*(code *)*param_3)(param_1,puVar32[1],0);
    if (lVar36 != 0) {
      uVar34 = (ulong)(uVar11 >> 8) & 0xf;
      if (*(char *)(lVar36 + 2) == 'J') {
        uVar20 = (**(code **)(*param_1 + 0x328))(param_1,lVar22);
        if (*(char *)(lVar8 + uVar34) != '\0') {
          (**(code **)(*param_1 + 0xb8))(param_1,*(undefined8 *)(lVar7 + uVar34 * 8));
        }
        *(undefined8 *)(lVar7 + uVar34 * 8) = uVar20;
      }
      else {
        uVar20 = (**(code **)(*param_1 + 0x338))(param_1,lVar22,*(undefined8 *)(lVar36 + 8));
        if (*(char *)(lVar8 + uVar34) != '\0') {
          (**(code **)(*param_1 + 0xb8))(param_1,*(undefined8 *)(lVar7 + uVar34 * 8));
        }
        *(undefined8 *)(lVar7 + uVar34 * 8) = uVar20;
      }
      goto LAB_0011c610;
    }
    break;
  case 0x57:
    fVar37 = *(float *)(lVar7 + ((ulong)puVar32[1] & 0xff) * 8);
    fVar39 = *(float *)(lVar7 + (ulong)(puVar32[1] >> 8) * 8);
    if (fVar37 == fVar39) goto LAB_0011f96c;
    if (fVar37 < fVar39) {
LAB_0011dd10:
      uVar34 = (ulong)(uVar11 >> 8);
      cVar13 = *(char *)(lVar8 + uVar34);
      goto joined_r0x0011dd1c;
    }
    lVar36 = 0xffffffff;
    if (fVar39 < fVar37) {
      lVar36 = 1;
    }
    uVar34 = (ulong)(uVar11 >> 8);
    cVar13 = *(char *)(lVar8 + uVar34);
    goto joined_r0x00120bf0;
  case 0x59:
    uVar34 = (ulong)(uVar11 >> 8) & 0xf;
    if (*(char *)(lVar8 + uVar34) != '\0') {
      (**(code **)(*param_1 + 0xb8))(param_1,*(undefined8 *)(lVar7 + uVar34 * 8));
    }
    *(ulong *)(lVar7 + uVar34 * 8) =
         (ulong)(uint)((int)*(undefined8 *)(lVar7 + (ulong)(uVar11 >> 0xc) * 8) +
                      (int)*(undefined8 *)(lVar7 + uVar34 * 8));
    goto LAB_0011ff60;
  case 0x5a:
    uVar34 = (ulong)(uVar11 >> 8);
    uVar11 = puVar32[1];
    if (*(char *)(lVar8 + uVar34) != '\0') {
      (**(code **)(*param_1 + 0xb8))(param_1,*(undefined8 *)(lVar7 + uVar34 * 8));
    }
    *(ulong *)(lVar7 + uVar34 * 8) =
         (ulong)(uint)((int)*(undefined8 *)(lVar7 + ((ulong)uVar11 & 0xff) * 8) >>
                      ((byte)(uVar11 >> 8) & 0x1f));
    goto LAB_0011c610;
  case 0x5b:
    lVar22 = (*(code *)param_3[3])(param_1,puVar32[1]);
    if (lVar22 != 0) {
                    /* try { // try from 0011cb64 to 0011cb97 has its CatchHandler @ 00122e78 */
      lVar36 = (**(code **)(*param_1 + 0xd8))(param_1,lVar22);
      if (lVar36 != 0) {
        uVar34 = (ulong)(uVar11 >> 8);
        if (*(char *)(lVar8 + uVar34) != '\0') {
          (**(code **)(*param_1 + 0xb8))(param_1,*(undefined8 *)(lVar7 + uVar34 * 8));
        }
        *(long *)(lVar7 + uVar34 * 8) = lVar36;
        *(undefined1 *)(lVar8 + uVar34) = 1;
      }
                    /* try { // try from 0011cbac to 0011cbb7 has its CatchHandler @ 00122d74 */
      (**(code **)(*param_1 + 0xb8))(param_1,lVar22);
      if (lVar36 != 0) {
        puVar32 = puVar32 + 2;
        goto LAB_0011c618;
      }
    }
    break;
  case 0x5c:
    uVar34 = (ulong)(uVar11 >> 8);
    if (*(char *)(lVar8 + uVar34) != '\0') {
      (**(code **)(*param_1 + 0xb8))(param_1,*(undefined8 *)(lVar7 + uVar34 * 8));
    }
    uVar20 = (**(code **)(*param_1 + 0x78))(param_1);
    *(undefined8 *)(lVar7 + uVar34 * 8) = uVar20;
    *(undefined1 *)(lVar8 + uVar34) = 1;
    (**(code **)(*param_1 + 0x88))(param_1);
    puVar32 = puVar32 + 1;
    goto LAB_0011c618;
  case 0x5d:
    lVar22 = *(long *)(lVar7 + ((ulong)puVar32[1] & 0xff) * 8);
    if (lVar22 == 0) goto LAB_001200d0;
    (**(code **)(*param_1 + 0x570))
              (param_1,lVar22,*(undefined8 *)(lVar7 + (ulong)(puVar32[1] >> 8) * 8),
               *(undefined8 *)(lVar7 + ((ulong)(uVar11 >> 5) & 0x7f8)));
    cVar13 = (**(code **)(*param_1 + 0x720))(param_1);
    if (cVar13 == '\0') {
      puVar32 = puVar32 + 2;
      goto LAB_0011c618;
    }
    break;
  case 0x5e:
    uVar34 = (ulong)(uVar11 >> 8) & 0xf;
    if (*(char *)(lVar8 + uVar34) != '\0') {
      (**(code **)(*param_1 + 0xb8))(param_1,*(undefined8 *)(lVar7 + uVar34 * 8));
    }
    uVar35 = (ulong)(uint)(int)(short)*(undefined8 *)(lVar7 + (ulong)(uVar11 >> 0xc) * 8);
    goto LAB_0011ff5c;
  case 0x5f:
    uVar34 = (ulong)(uVar11 >> 8) & 0xf;
    if (*(char *)(lVar8 + uVar34) != '\0') {
      (**(code **)(*param_1 + 0xb8))(param_1,*(undefined8 *)(lVar7 + uVar34 * 8));
    }
    *(long *)(lVar7 + uVar34 * 8) =
         *(long *)(lVar7 + (ulong)(uVar11 >> 0xc) * 8) + *(long *)(lVar7 + uVar34 * 8);
    goto LAB_0011ff60;
  case 0x60:
    uVar34 = (ulong)(uVar11 >> 8) & 0xf;
    if (*(char *)(lVar8 + uVar34) != '\0') {
      (**(code **)(*param_1 + 0xb8))(param_1,*(undefined8 *)(lVar7 + uVar34 * 8));
    }
    uVar35 = (ulong)*(int *)(lVar7 + (ulong)(uVar11 >> 0xc) * 8);
    goto LAB_0011ff5c;
  case 0x61:
    if ((int)*(undefined8 *)(lVar7 + ((ulong)(uVar11 >> 5) & 0x7f8)) < 0) goto LAB_0011ec08;
    puVar32 = puVar32 + 2;
    goto LAB_0011c618;
  case 99:
    lVar22 = *(long *)(lVar7 + ((ulong)puVar32[1] & 0xff) * 8);
    if (lVar22 == 0) goto LAB_001200d0;
    uVar34 = (ulong)(uVar11 >> 8);
    (**(code **)(*param_1 + 0x640))
              (param_1,lVar22,*(undefined8 *)(lVar7 + (ulong)(puVar32[1] >> 8) * 8),1,local_a8);
    if (*(char *)(lVar8 + uVar34) != '\0') {
      (**(code **)(*param_1 + 0xb8))(param_1,*(undefined8 *)(lVar7 + uVar34 * 8));
    }
    *(ulong *)(lVar7 + uVar34 * 8) = (long)local_a8[0] & 0xffffffff;
    *(undefined1 *)(lVar8 + uVar34) = 0;
    cVar13 = (**(code **)(*param_1 + 0x720))(param_1);
    if (cVar13 == '\0') {
      puVar32 = puVar32 + 2;
      goto LAB_0011c618;
    }
    break;
  case 100:
    uVar34 = (ulong)(uVar11 >> 8) & 0xf;
    if (*(char *)(lVar8 + uVar34) != '\0') {
      (**(code **)(*param_1 + 0xb8))(param_1,*(undefined8 *)(lVar7 + uVar34 * 8));
    }
    *(double *)(lVar7 + uVar34 * 8) = -*(double *)(lVar7 + (ulong)(uVar11 >> 0xc) * 8);
    goto LAB_0011ff60;
  case 0x66:
    uVar34 = (ulong)(uVar11 >> 8) & 0xf;
    if (*(char *)(lVar8 + uVar34) != '\0') {
      (**(code **)(*param_1 + 0xb8))(param_1,*(undefined8 *)(lVar7 + uVar34 * 8));
    }
    fVar37 = (float)*(long *)(lVar7 + (ulong)(uVar11 >> 0xc) * 8);
    goto LAB_0011f250;
  case 0x67:
    uVar35 = (ulong)(uVar11 >> 9) & 0x78;
    lVar22 = *(long *)(lVar7 + uVar35);
    if (lVar22 == 0) goto LAB_0011fe08;
    lVar36 = (*(code *)*param_3)(param_1,puVar32[1],0);
    if (lVar36 != 0) {
      uVar20 = *(undefined8 *)(lVar36 + 8);
      uVar25 = *(undefined8 *)(lVar7 + ((ulong)(uVar11 >> 8) & 0xf) * 8);
      pcVar27 = *(code **)(*param_1 + 0x358);
LAB_0011ed54:
      (*pcVar27)(param_1,lVar22,uVar20,uVar25);
      goto LAB_0011fc74;
    }
    break;
  case 0x68:
    if ((int)*(undefined8 *)(lVar7 + ((ulong)(uVar11 >> 8) & 0xf) * 8) <=
        *(int *)(lVar7 + ((ulong)(uVar11 >> 9) & 0x78))) goto LAB_0011ec08;
    puVar32 = puVar32 + 2;
    goto LAB_0011c618;
  case 0x69:
    uVar34 = (ulong)(uVar11 >> 8) & 0xf;
    if (*(char *)(lVar8 + uVar34) != '\0') {
      (**(code **)(*param_1 + 0xb8))(param_1,*(undefined8 *)(lVar7 + uVar34 * 8));
    }
    *(ulong *)(lVar7 + uVar34 * 8) =
         (ulong)((uint)*(undefined8 *)(lVar7 + (ulong)(uVar11 >> 0xc) * 8) ^
                (uint)*(undefined8 *)(lVar7 + uVar34 * 8));
    goto LAB_0011ff60;
  case 0x6a:
    uVar34 = (ulong)(uVar11 >> 8);
    uVar11 = puVar32[1];
    if (*(char *)(lVar8 + uVar34) != '\0') {
      (**(code **)(*param_1 + 0xb8))(param_1,*(undefined8 *)(lVar7 + uVar34 * 8));
    }
    *(ulong *)(lVar7 + uVar34 * 8) =
         (ulong)((uint)*(undefined8 *)(lVar7 + (ulong)(uVar11 & 0xff) * 8) &
                (uint)*(undefined8 *)(lVar7 + (ulong)(uVar11 >> 8) * 8));
    goto LAB_0011c610;
  case 0x6b:
    lVar22 = *(long *)(lVar7 + ((ulong)puVar32[1] & 0xff) * 8);
    if (lVar22 == 0) goto LAB_001200d0;
    uVar34 = (ulong)(uVar11 >> 8);
    (**(code **)(*param_1 + 0x648))
              (param_1,lVar22,*(undefined8 *)(lVar7 + (ulong)(puVar32[1] >> 8) * 8),1,local_ac);
    if (*(char *)(lVar8 + uVar34) != '\0') {
      (**(code **)(*param_1 + 0xb8))(param_1,*(undefined8 *)(lVar7 + uVar34 * 8));
    }
    *(ulong *)(lVar7 + uVar34 * 8) = (ulong)local_ac[0];
    *(undefined1 *)(lVar8 + uVar34) = 0;
    cVar13 = (**(code **)(*param_1 + 0x720))(param_1);
    if (cVar13 == '\0') {
      puVar32 = puVar32 + 2;
      goto LAB_0011c618;
    }
    break;
  case 0x6c:
    uVar35 = (ulong)(uVar11 >> 9) & 0x78;
    lVar22 = *(long *)(lVar7 + uVar35);
    if (lVar22 == 0) goto LAB_0011fe08;
    lVar36 = (*(code *)*param_3)(param_1,puVar32[1],0);
    if (lVar36 != 0) {
      uVar34 = (ulong)(uVar11 >> 8) & 0xf;
      cVar13 = (**(code **)(*param_1 + 0x308))(param_1,lVar22,*(undefined8 *)(lVar36 + 8));
      if (*(char *)(lVar8 + uVar34) != '\0') {
        (**(code **)(*param_1 + 0xb8))(param_1,*(undefined8 *)(lVar7 + uVar34 * 8));
      }
      uVar35 = (ulong)cVar13;
LAB_0011fbd0:
      uVar35 = uVar35 & 0xffffffff;
      goto LAB_0011fc6c;
    }
    break;
  case 0x6d:
    uVar34 = (ulong)(uVar11 >> 8);
    uVar11 = puVar32[1];
    if (*(char *)(lVar8 + uVar34) != '\0') {
      (**(code **)(*param_1 + 0xb8))(param_1,*(undefined8 *)(lVar7 + uVar34 * 8));
    }
    *(ulong *)(lVar7 + uVar34 * 8) =
         (ulong)(uint)((int)*(undefined8 *)(lVar7 + (ulong)(uVar11 & 0xff) * 8) >>
                      ((uint)*(undefined8 *)(lVar7 + (ulong)(uVar11 >> 8) * 8) & 0x1f));
    goto LAB_0011c610;
  case 0x6e:
    uVar23 = puVar32[1];
    if (0xff < uVar23) {
      iVar15 = (int)*(undefined8 *)(lVar7 + ((ulong)uVar23 & 0xff) * 8);
      if ((uVar23 >> 8 != 0xff) || (uVar17 = 0x80000000, iVar15 != -0x80000000)) {
        iVar24 = (int)((uint)uVar23 << 0x10) >> 0x18;
        uVar17 = 0;
        if (iVar24 != 0) {
          uVar17 = iVar15 / iVar24;
        }
      }
LAB_00120cd0:
      uVar34 = (ulong)(uVar11 >> 8);
LAB_00120cd4:
      cVar13 = *(char *)(lVar8 + uVar34);
      goto joined_r0x0011ce0c;
    }
    goto LAB_00120130;
  case 0x6f:
    uVar35 = (ulong)(uVar11 >> 9) & 0x78;
    lVar22 = *(long *)(lVar7 + uVar35);
    if (lVar22 == 0) goto LAB_0011fe08;
    lVar36 = (*(code *)*param_3)(param_1,puVar32[1],0);
    if (lVar36 != 0) {
      uVar34 = (ulong)(uVar11 >> 8) & 0xf;
      if (*(char *)(lVar36 + 2) == 'D') {
        (**(code **)(*param_1 + 0x380))
                  (*(undefined8 *)(lVar7 + uVar34 * 8),param_1,lVar22,*(undefined8 *)(lVar36 + 8));
      }
      else if (*(char *)(lVar36 + 2) == 'J') {
        (**(code **)(*param_1 + 0x370))
                  (param_1,lVar22,*(undefined8 *)(lVar36 + 8),*(undefined8 *)(lVar7 + uVar34 * 8));
      }
      goto LAB_0011fc74;
    }
    break;
  case 0x70:
    uVar34 = (ulong)(uVar11 >> 8);
    uVar11 = puVar32[1];
    if (*(char *)(lVar8 + uVar34) != '\0') {
      (**(code **)(*param_1 + 0xb8))(param_1,*(undefined8 *)(lVar7 + uVar34 * 8));
    }
    *(ulong *)(lVar7 + uVar34 * 8) =
         (ulong)(*(uint *)(lVar7 + ((ulong)uVar11 & 0xff) * 8) >> ((ulong)(uVar11 >> 8) & 0x1f));
    goto LAB_0011c610;
  case 0x71:
    puVar32 = puVar32 + ((int)((uint)uVar11 << 0x10) >> 0x18);
    goto LAB_0011c618;
  case 0x72:
    uVar34 = (ulong)(uVar11 >> 8);
    uVar11 = puVar32[1];
    if (*(char *)(lVar8 + uVar34) != '\0') {
      (**(code **)(*param_1 + 0xb8))(param_1,*(undefined8 *)(lVar7 + uVar34 * 8));
    }
    *(ulong *)(lVar7 + uVar34 * 8) =
         (ulong)(uint)((int)(char)(uVar11 >> 8) *
                      (int)*(undefined8 *)(lVar7 + (ulong)(uVar11 & 0xff) * 8));
    goto LAB_0011c610;
  case 0x73:
    lVar22 = (*(code *)param_3[5])(param_1,*(undefined4 *)(puVar32 + 1));
    if (lVar22 != 0) {
      uVar34 = (ulong)(uVar11 >> 8);
      cVar13 = *(char *)(lVar8 + uVar34);
      goto joined_r0x0011f008;
    }
    break;
  case 0x74:
    uVar34 = (ulong)(uVar11 >> 8);
    uVar11 = puVar32[1];
    if (*(char *)(lVar8 + uVar34) != '\0') {
      (**(code **)(*param_1 + 0xb8))(param_1,*(undefined8 *)(lVar7 + uVar34 * 8));
    }
    *(long *)(lVar7 + uVar34 * 8) =
         *(long *)(lVar7 + (ulong)(uVar11 & 0xff) * 8) >>
         (*(ulong *)(lVar7 + (ulong)(uVar11 >> 8) * 8) & 0x3f);
    goto LAB_0011c610;
  case 0x75:
    uVar34 = (ulong)(uVar11 >> 8);
    if (*(char *)(lVar8 + uVar34) != '\0') {
      (**(code **)(*param_1 + 0xb8))(param_1,*(undefined8 *)(lVar7 + uVar34 * 8));
    }
    *(ulong *)(lVar7 + uVar34 * 8) = local_d0 & 0xffffffff;
    goto LAB_00120124;
  case 0x76:
    uVar34 = (ulong)(uVar11 >> 8);
    uVar11 = puVar32[1];
    if (*(char *)(lVar8 + uVar34) != '\0') {
      (**(code **)(*param_1 + 0xb8))(param_1,*(undefined8 *)(lVar7 + uVar34 * 8));
    }
    *(double *)(lVar7 + uVar34 * 8) =
         *(double *)(lVar7 + (ulong)(uVar11 & 0xff) * 8) /
         *(double *)(lVar7 + (ulong)(uVar11 >> 8) * 8);
    goto LAB_0011c610;
  case 0x77:
    uVar23 = puVar32[1];
    uVar34 = (ulong)puVar32[2];
LAB_0011f698:
    uVar17 = 0xffffffff;
    lVar36 = 8;
    local_c8 = 1;
    lVar22 = (*(code *)param_3[2])(param_1,uVar23);
    if (lVar22 == 0) {
LAB_001200d0:
      FUN_0011bf6c(param_1);
    }
    else {
LAB_0011f6e0:
      bVar9 = *(byte *)(lVar22 + 1);
      uVar11 = uVar11 >> lVar36;
      uVar35 = (ulong)uVar11;
      if (bVar9 < 0x4a) {
        if (bVar9 != 0x44) {
          if (bVar9 == 0x49) {
            uVar21 = (**(code **)(*param_1 + 0x598))(param_1,uVar35);
            goto LAB_00120364;
          }
          goto LAB_00120bcc;
        }
LAB_00120388:
        FUN_0011bf50(param_1,"bad filled array req");
      }
      else if ((bVar9 == 0x5b) || (bVar9 == 0x4c)) {
        lVar22 = (*(code *)param_3[4])(param_1);
        if (lVar22 != 0) {
                    /* try { // try from 00120334 to 00120347 has its CatchHandler @ 00122cd8 */
          uVar21 = (**(code **)(*param_1 + 0x560))(param_1,uVar35,lVar22,0);
                    /* try { // try from 00120354 to 0012035f has its CatchHandler @ 00122cd4 */
          (**(code **)(*param_1 + 0xb8))(param_1,lVar22);
LAB_00120364:
          if (uVar21 != 0) {
            if (local_c8 == 0) {
              if (uVar11 == 5) {
                uVar35 = 4;
                if (bVar9 < 0x53) {
                  if (bVar9 != 0x49) {
                    if (bVar9 == 0x4c) {
LAB_00122854:
                      uVar35 = 4;
                      (**(code **)(*param_1 + 0x570))
                                (param_1,uVar21,4,*(undefined8 *)(lVar7 + (ulong)uVar17 * 8));
                    }
                    goto LAB_00122a0c;
                  }
                  local_c4 = (undefined4)*(undefined8 *)(lVar7 + (ulong)uVar17 * 8);
                  pcVar27 = *(code **)(*param_1 + 0x698);
                }
                else if (bVar9 == 0x53) {
                  local_c4 = (undefined4)*(undefined8 *)(lVar7 + (ulong)uVar17 * 8);
                  pcVar27 = *(code **)(*param_1 + 0x690);
                }
                else {
                  if (bVar9 != 0x5a) {
                    if (bVar9 == 0x5b) goto LAB_00122854;
                    goto LAB_00122a0c;
                  }
                  local_c4 = (undefined4)*(undefined8 *)(lVar7 + (ulong)uVar17 * 8);
                  pcVar27 = *(code **)(*param_1 + 0x678);
                }
                uVar35 = 4;
                (*pcVar27)(param_1,uVar21,4,1,&local_c4);
              }
              else if (uVar11 == 0) goto LAB_00121f8c;
LAB_00122a0c:
              iVar15 = 0;
              do {
                if (bVar9 < 0x4c) {
                  if (bVar9 < 0x46) {
                    if (bVar9 == 0x42) {
                      local_c4 = (undefined4)*(undefined8 *)(lVar7 + (uVar34 & 0xf) * 8);
                      pcVar27 = *(code **)(*param_1 + 0x680);
                    }
                    else {
                      if (bVar9 != 0x43) goto LAB_00122a40;
                      local_c4 = (undefined4)*(undefined8 *)(lVar7 + (uVar34 & 0xf) * 8);
                      pcVar27 = *(code **)(*param_1 + 0x688);
                    }
                  }
                  else if (bVar9 == 0x46) {
                    local_c4 = (undefined4)*(undefined8 *)(lVar7 + (uVar34 & 0xf) * 8);
                    pcVar27 = *(code **)(*param_1 + 0x6a8);
                  }
                  else {
                    if (bVar9 != 0x49) goto LAB_00122a40;
                    local_c4 = (undefined4)*(undefined8 *)(lVar7 + (uVar34 & 0xf) * 8);
                    pcVar27 = *(code **)(*param_1 + 0x698);
                  }
LAB_00122a24:
                  (*pcVar27)(param_1,uVar21,iVar15,1,&local_c4);
                }
                else {
                  if (bVar9 < 0x5a) {
                    if (bVar9 != 0x4c) {
                      if (bVar9 == 0x53) {
                        local_c4 = (undefined4)*(undefined8 *)(lVar7 + (uVar34 & 0xf) * 8);
                        pcVar27 = *(code **)(*param_1 + 0x690);
                        goto LAB_00122a24;
                      }
                      goto LAB_00122a40;
                    }
                  }
                  else {
                    if (bVar9 == 0x5a) {
                      local_c4 = (undefined4)*(undefined8 *)(lVar7 + (uVar34 & 0xf) * 8);
                      pcVar27 = *(code **)(*param_1 + 0x678);
                      goto LAB_00122a24;
                    }
                    if (bVar9 != 0x5b) goto LAB_00122a40;
                  }
                  (**(code **)(*param_1 + 0x570))
                            (param_1,uVar21,iVar15,*(undefined8 *)(lVar7 + (uVar34 & 0xf) * 8));
                }
LAB_00122a40:
                iVar15 = iVar15 + 1;
                uVar34 = uVar34 >> 4;
              } while ((int)uVar35 != iVar15);
            }
            else if (uVar11 != 0) {
              lVar22 = lVar7 + uVar34 * 8;
              uVar34 = 0;
              do {
                if (bVar9 < 0x4c) {
                  if (bVar9 < 0x46) {
                    if (bVar9 == 0x42) {
                      local_c4 = (undefined4)*(undefined8 *)(lVar22 + uVar34 * 8);
                      pcVar27 = *(code **)(*param_1 + 0x680);
                    }
                    else {
                      if (bVar9 != 0x43) goto LAB_00120410;
                      local_c4 = (undefined4)*(undefined8 *)(lVar22 + uVar34 * 8);
                      pcVar27 = *(code **)(*param_1 + 0x688);
                    }
                  }
                  else if (bVar9 == 0x46) {
                    local_c4 = (undefined4)*(undefined8 *)(lVar22 + uVar34 * 8);
                    pcVar27 = *(code **)(*param_1 + 0x6a8);
                  }
                  else {
                    if (bVar9 != 0x49) goto LAB_00120410;
                    local_c4 = (undefined4)*(undefined8 *)(lVar22 + uVar34 * 8);
                    pcVar27 = *(code **)(*param_1 + 0x698);
                  }
LAB_001203f4:
                  (*pcVar27)(param_1,uVar21,uVar34 & 0xffffffff,1,&local_c4);
                }
                else {
                  if (bVar9 < 0x5a) {
                    if (bVar9 != 0x4c) {
                      if (bVar9 == 0x53) {
                        local_c4 = (undefined4)*(undefined8 *)(lVar22 + uVar34 * 8);
                        pcVar27 = *(code **)(*param_1 + 0x690);
                        goto LAB_001203f4;
                      }
                      goto LAB_00120410;
                    }
                  }
                  else {
                    if (bVar9 == 0x5a) {
                      local_c4 = (undefined4)*(undefined8 *)(lVar22 + uVar34 * 8);
                      pcVar27 = *(code **)(*param_1 + 0x678);
                      goto LAB_001203f4;
                    }
                    if (bVar9 != 0x5b) goto LAB_00120410;
                  }
                  (**(code **)(*param_1 + 0x570))
                            (param_1,uVar21,uVar34 & 0xffffffff,*(undefined8 *)(lVar22 + uVar34 * 8)
                            );
                }
LAB_00120410:
                uVar34 = uVar34 + 1;
              } while (uVar35 != uVar34);
            }
LAB_00121f8c:
            local_e8 = uVar21 >> 0x20;
            puVar32 = puVar32 + 3;
            local_d0 = uVar21;
            goto LAB_0011c618;
          }
        }
      }
      else {
        if (bVar9 == 0x4a) goto LAB_00120388;
LAB_00120bcc:
        FUN_0011bd8c(param_1,"filled-new-array not implemented for anything but \'int\'");
      }
    }
    break;
  case 0x78:
    puVar19 = (undefined2 *)(*(code *)*param_3)(param_1,puVar32[1],1);
    if ((puVar19 == (undefined2 *)0x0) ||
       (lVar22 = (*(code *)param_3[3])(param_1,*puVar19), lVar22 == 0)) break;
    uVar34 = (ulong)(uVar11 >> 8);
    if (*(char *)(lVar8 + uVar34) != '\0') {
                    /* try { // try from 0011fa5c to 0011fa7b has its CatchHandler @ 00122d78 */
      (**(code **)(*param_1 + 0xb8))(param_1,*(undefined8 *)(lVar7 + uVar34 * 8));
    }
    sVar14 = (**(code **)(*param_1 + 0x4a8))(param_1,lVar22,*(undefined8 *)(puVar19 + 4));
    *(ulong *)(lVar7 + uVar34 * 8) = (long)sVar14 & 0xffffffff;
    *(undefined1 *)(lVar8 + uVar34) = 0;
                    /* try { // try from 0011fa94 to 0011fa9f has its CatchHandler @ 00122c50 */
    (**(code **)(*param_1 + 0xb8))(param_1,lVar22);
    goto LAB_0011fc74;
  case 0x7b:
    uVar23 = puVar32[1];
    if (uVar23 != 0) {
      iVar15 = *(int *)(lVar7 + ((ulong)(uVar11 >> 9) & 0x78));
      if ((uVar23 == 0xffff) && (iVar15 == -0x80000000)) {
        uVar17 = 0;
        uVar34 = (ulong)(uVar11 >> 8) & 0xf;
      }
      else {
        iVar24 = 0;
        iVar26 = (int)(short)uVar23;
        if (iVar26 != 0) {
          iVar24 = iVar15 / iVar26;
        }
        uVar34 = (ulong)(uVar11 >> 8) & 0xf;
        uVar17 = iVar15 - iVar24 * iVar26;
      }
      goto LAB_00120cd4;
    }
    goto LAB_00120130;
  case 0x7f:
    uVar35 = (ulong)(uVar11 >> 9) & 0x78;
    lVar22 = *(long *)(lVar7 + uVar35);
    if (lVar22 == 0) goto LAB_0011fe08;
    lVar36 = (*(code *)*param_3)(param_1,puVar32[1],0);
    if (lVar36 != 0) {
      uVar20 = *(undefined8 *)(lVar36 + 8);
      uVar25 = *(undefined8 *)(lVar7 + ((ulong)(uVar11 >> 8) & 0xf) * 8);
      pcVar27 = *(code **)(*param_1 + 0x348);
      goto LAB_0011ed54;
    }
    break;
  case 0x80:
    uVar35 = (ulong)(uVar11 >> 9) & 0x78;
    lVar22 = *(long *)(lVar7 + uVar35);
    if (lVar22 == 0) goto LAB_0011fe08;
    lVar36 = (*(code *)*param_3)(param_1,puVar32[1],0);
    if (lVar36 != 0) {
      uVar34 = (ulong)(uVar11 >> 8) & 0xf;
      sVar14 = (**(code **)(*param_1 + 0x318))(param_1,lVar22,*(undefined8 *)(lVar36 + 8));
      if (*(char *)(lVar8 + uVar34) != '\0') {
        (**(code **)(*param_1 + 0xb8))(param_1,*(undefined8 *)(lVar7 + uVar34 * 8));
      }
      uVar35 = (ulong)sVar14;
      goto LAB_0011fbd0;
    }
    break;
  case 0x81:
    uVar34 = (ulong)puVar32[2];
    local_c8 = 0;
    uVar35 = uVar34 & 0xf;
    lVar22 = *(long *)(lVar7 + uVar35 * 8);
    if (lVar22 == 0) goto LAB_0011fe08;
LAB_0011f890:
    puVar19 = (undefined2 *)(*(code *)param_3[1])(param_1,puVar32[1],0);
    if (puVar19 == (undefined2 *)0x0) break;
    pbVar33 = *(byte **)(puVar19 + 4);
    bVar9 = *pbVar33;
    if (local_c8 == 0) {
      if (uVar11 < 0x1000) {
        puVar18 = local_a0;
      }
      else {
        puVar28 = (undefined8 *)(lVar7 + (uVar34 >> 4 & 0xf) * 8);
        puVar3 = (undefined8 *)(lVar7 + (uVar34 >> 8 & 0xf) * 8);
        puVar31 = (undefined8 *)(lVar7 + ((ulong)(uVar11 >> 8) & 0xf) * 8);
        uVar17 = 0;
        puVar4 = (undefined8 *)(lVar7 + (uVar34 >> 9 & 0x78));
        puVar18 = local_a0;
        do {
          iVar15 = 1;
          if ((int)uVar17 < 3) {
            if (uVar17 == 1) {
              bVar10 = *pbVar33;
              uVar30 = (uint)bVar10;
              if (bVar10 < 0x4a) {
                if (uVar30 == 0x45 || bVar10 < 0x45) {
                  if (uVar30 - 0x42 < 2) {
LAB_00121b00:
                    uVar16 = (undefined4)*puVar28;
                    goto LAB_001218f4;
                  }
                  if (uVar30 == 0x44) {
                    uVar20 = *puVar28;
                    goto LAB_001219f8;
                  }
                }
                else if (uVar30 == 0x46) {
                  *(undefined4 *)puVar18 = *(undefined4 *)puVar28;
                }
                else if (uVar30 == 0x49) goto LAB_00121b00;
              }
              else if (uVar30 == 0x52 || bVar10 < 0x52) {
                if (uVar30 == 0x4a) {
                  uVar20 = *puVar28;
                  goto LAB_00121b3c;
                }
                if (uVar30 == 0x4c) {
                  uVar20 = *puVar28;
                  goto LAB_00121a80;
                }
              }
              else if ((uVar30 == 0x5a) || (uVar30 == 0x53)) goto LAB_00121b00;
            }
            else if (uVar17 == 2) {
              bVar10 = *pbVar33;
              uVar30 = (uint)bVar10;
              if (bVar10 < 0x4a) {
                if (uVar30 == 0x45 || bVar10 < 0x45) {
                  if (uVar30 - 0x42 < 2) {
LAB_001218f0:
                    uVar16 = (undefined4)*puVar3;
                    goto LAB_001218f4;
                  }
                  if (uVar30 == 0x44) {
                    uVar20 = *puVar3;
                    goto LAB_001219f8;
                  }
                }
                else if (bVar10 == 0x46) {
                  *(undefined4 *)puVar18 = *(undefined4 *)puVar3;
                }
                else if (bVar10 == 0x49) goto LAB_001218f0;
              }
              else if (bVar10 < 0x53) {
                if (uVar30 == 0x4a) {
                  uVar20 = *puVar3;
                  goto LAB_00121b3c;
                }
                if (uVar30 == 0x4c) {
                  uVar20 = *puVar3;
                  goto LAB_00121a80;
                }
              }
              else if ((uVar30 == 0x5a) || (uVar30 == 0x53)) goto LAB_001218f0;
            }
          }
          else if (uVar17 == 3) {
            bVar10 = *pbVar33;
            uVar30 = (uint)bVar10;
            if (bVar10 < 0x4a) {
              if (uVar30 == 0x45 || bVar10 < 0x45) {
                if (uVar30 - 0x42 < 2) {
LAB_00121b18:
                  uVar16 = (undefined4)*puVar4;
LAB_001218f4:
                  *(undefined4 *)puVar18 = uVar16;
LAB_001218f8:
                  iVar15 = 1;
                }
                else if (uVar30 == 0x44) {
                  uVar20 = *puVar4;
LAB_001219f8:
                  *puVar18 = uVar20;
                  iVar15 = 2;
                }
              }
              else if (uVar30 == 0x46) {
                *(undefined4 *)puVar18 = *(undefined4 *)puVar4;
              }
              else if (uVar30 == 0x49) goto LAB_00121b18;
            }
            else if (uVar30 == 0x52 || bVar10 < 0x52) {
              if (uVar30 == 0x4a) {
                uVar20 = *puVar4;
LAB_00121b3c:
                *puVar18 = uVar20;
                iVar15 = 2;
              }
              else if (uVar30 == 0x4c) {
                uVar20 = *puVar4;
LAB_00121a80:
                *puVar18 = uVar20;
                goto LAB_001218f8;
              }
            }
            else if ((uVar30 == 0x5a) || (uVar30 == 0x53)) goto LAB_00121b18;
          }
          else if (uVar17 == 4) {
            bVar10 = *pbVar33;
            uVar30 = (uint)bVar10;
            if (bVar10 < 0x4a) {
              if (uVar30 == 0x45 || bVar10 < 0x45) {
                if (uVar30 - 0x42 < 2) {
LAB_00121ae8:
                  uVar16 = (undefined4)*puVar31;
                  goto LAB_001218f4;
                }
                if (uVar30 == 0x44) {
                  uVar20 = *puVar31;
                  goto LAB_001219f8;
                }
              }
              else if (uVar30 == 0x46) {
                *(undefined4 *)puVar18 = *(undefined4 *)puVar31;
              }
              else if (uVar30 == 0x49) goto LAB_00121ae8;
            }
            else if (uVar30 == 0x52 || bVar10 < 0x52) {
              if (uVar30 == 0x4a) {
                uVar20 = *puVar31;
                goto LAB_00121b3c;
              }
              if (uVar30 == 0x4c) {
                uVar20 = *puVar31;
                goto LAB_00121a80;
              }
            }
            else if ((uVar30 == 0x5a) || (uVar30 == 0x53)) goto LAB_00121ae8;
          }
          uVar17 = iVar15 + uVar17;
          puVar18 = puVar18 + 1;
          pbVar33 = pbVar33 + 1;
        } while (uVar17 < uVar11 >> 0xc);
        puVar18 = local_a0;
      }
    }
    else {
      puVar18 = malloc((ulong)(uVar11 >> 8) << 3);
      if ((0xff < uVar11) && (0x1ff < uVar11)) {
        uVar17 = 1;
        lVar36 = 8;
        do {
          pbVar33 = pbVar33 + 1;
          bVar10 = *pbVar33;
          iVar15 = 1;
          uVar30 = (uint)bVar10;
          iVar24 = (int)uVar34;
          if (bVar10 < 0x4a) {
            if (uVar30 == 0x45 || bVar10 < 0x45) {
              if (uVar30 - 0x42 < 2) {
LAB_00120254:
                *(int *)((long)puVar18 + lVar36) =
                     (int)*(undefined8 *)(lVar7 + (ulong)(uVar17 + iVar24) * 8);
LAB_00120260:
                iVar15 = 1;
              }
              else if (uVar30 == 0x44) {
                *(undefined8 *)((long)puVar18 + lVar36) =
                     *(undefined8 *)(lVar7 + (ulong)(uVar17 + iVar24) * 8);
                goto LAB_001202f8;
              }
            }
            else if (bVar10 == 0x46) {
              iVar15 = 1;
              *(undefined4 *)((long)puVar18 + lVar36) =
                   *(undefined4 *)(lVar7 + (ulong)(uVar17 + iVar24) * 8);
            }
            else if (bVar10 == 0x49) goto LAB_00120254;
          }
          else if (bVar10 < 0x53) {
            if (uVar30 == 0x4a) {
              *(undefined8 *)((long)puVar18 + lVar36) =
                   *(undefined8 *)(lVar7 + (ulong)(uVar17 + iVar24) * 8);
LAB_001202f8:
              iVar15 = 2;
            }
            else if (uVar30 == 0x4c) {
              *(undefined8 *)((long)puVar18 + lVar36) =
                   *(undefined8 *)(lVar7 + (ulong)(uVar17 + iVar24) * 8);
              goto LAB_00120260;
            }
          }
          else if ((uVar30 == 0x5a) || (uVar30 == 0x53)) goto LAB_00120254;
          uVar17 = iVar15 + uVar17;
          lVar36 = lVar36 + 8;
        } while (uVar17 < uVar11 >> 8);
      }
    }
    uVar20 = (*(code *)param_3[3])(param_1,*puVar19);
    if (bVar9 < 0x4a) {
      if (bVar9 < 0x44) {
        if (bVar9 == 0x42) {
          cVar13 = (**(code **)(*param_1 + 0x240))
                             (param_1,lVar22,uVar20,*(undefined8 *)(puVar19 + 8),puVar18 + 1);
          local_d0 = (ulong)(uint)(int)cVar13;
        }
        else if (bVar9 == 0x43) {
          uVar17 = (**(code **)(*param_1 + 600))
                             (param_1,lVar22,uVar20,*(undefined8 *)(puVar19 + 8),puVar18 + 1);
          local_d0 = (ulong)(uVar17 & 0xffff);
        }
      }
      else if (bVar9 == 0x44) {
        local_d0 = (**(code **)(*param_1 + 0x2d0))
                             (param_1,lVar22,uVar20,*(undefined8 *)(puVar19 + 8),puVar18 + 1);
        local_e8 = local_d0 >> 0x20;
      }
      else if (bVar9 == 0x46) {
        local_d0 = (**(code **)(*param_1 + 0x2b8))
                             (param_1,lVar22,uVar20,*(undefined8 *)(puVar19 + 8),puVar18 + 1);
        local_d0 = local_d0 & 0xffffffff;
      }
      else if (bVar9 == 0x49) {
        local_d0 = (**(code **)(*param_1 + 0x288))
                             (param_1,lVar22,uVar20,*(undefined8 *)(puVar19 + 8),puVar18 + 1);
      }
    }
    else if (bVar9 < 0x53) {
      if (bVar9 == 0x4a) {
        local_d0 = (**(code **)(*param_1 + 0x2a0))
                             (param_1,lVar22,uVar20,*(undefined8 *)(puVar19 + 8),puVar18 + 1);
        local_e8 = local_d0 >> 0x20;
      }
      else if (bVar9 == 0x4c) {
        local_d0 = (**(code **)(*param_1 + 0x210))
                             (param_1,lVar22,uVar20,*(undefined8 *)(puVar19 + 8),puVar18 + 1);
        local_e8 = local_d0 >> 0x20;
        if ((local_d0 != 0) && ((char)puVar32[3] != -99)) {
          (**(code **)(*param_1 + 0xb8))(param_1,local_d0);
        }
      }
    }
    else if (bVar9 == 0x53) {
      sVar14 = (**(code **)(*param_1 + 0x270))
                         (param_1,lVar22,uVar20,*(undefined8 *)(puVar19 + 8),puVar18 + 1);
      local_d0 = (ulong)(uint)(int)sVar14;
    }
    else if (bVar9 == 0x56) {
      (**(code **)(*param_1 + 0x2e8))
                (param_1,lVar22,uVar20,*(undefined8 *)(puVar19 + 8),puVar18 + 1);
    }
    else if (bVar9 == 0x5a) {
      uVar17 = (**(code **)(*param_1 + 0x228))
                         (param_1,lVar22,uVar20,*(undefined8 *)(puVar19 + 8),puVar18 + 1);
      local_d0 = (ulong)(uVar17 & 0xff);
    }
    (**(code **)(*param_1 + 0xb8))(param_1,uVar20);
    if (puVar18 != local_a0) {
      free(puVar18);
    }
    cVar13 = (**(code **)(*param_1 + 0x720))(param_1);
joined_r0x0012282c:
    if (cVar13 == '\0') {
      puVar32 = puVar32 + 3;
      goto LAB_0011c618;
    }
    break;
  case 0x82:
    local_c8 = 1;
    goto LAB_0011f0dc;
  case 0x83:
    uVar34 = (ulong)(uVar11 >> 8) & 0xf;
    if (*(char *)(lVar8 + uVar34) != '\0') {
      (**(code **)(*param_1 + 0xb8))(param_1,*(undefined8 *)(lVar7 + uVar34 * 8));
    }
    uVar35 = ~*(ulong *)(lVar7 + (ulong)(uVar11 >> 0xc) * 8);
    goto LAB_0011ff5c;
  case 0x84:
    uVar34 = (ulong)(uVar11 >> 8);
    uVar11 = puVar32[1];
    if (*(char *)(lVar8 + uVar34) != '\0') {
      (**(code **)(*param_1 + 0xb8))(param_1,*(undefined8 *)(lVar7 + uVar34 * 8));
    }
    *(ulong *)(lVar7 + uVar34 * 8) =
         (ulong)((int)(char)(uVar11 >> 8) |
                (uint)*(undefined8 *)(lVar7 + (ulong)(uVar11 & 0xff) * 8));
    goto LAB_0011c610;
  case 0x85:
    uVar34 = (ulong)(uVar11 >> 8) & 0xf;
    uVar23 = puVar32[1];
    if (*(char *)(lVar8 + uVar34) != '\0') {
      (**(code **)(*param_1 + 0xb8))(param_1,*(undefined8 *)(lVar7 + uVar34 * 8));
    }
    uVar35 = (ulong)(uint)((int)*(undefined8 *)(lVar7 + (ulong)(uVar11 >> 0xc) * 8) +
                          (int)(short)uVar23);
    goto LAB_0011fc6c;
  case 0x86:
    uVar34 = (ulong)(uVar11 >> 8);
    uVar11 = puVar32[1];
    if (*(char *)(lVar8 + uVar34) != '\0') {
      (**(code **)(*param_1 + 0xb8))(param_1,*(undefined8 *)(lVar7 + uVar34 * 8));
    }
    *(ulong *)(lVar7 + uVar34 * 8) =
         (ulong)((uint)*(undefined8 *)(lVar7 + (ulong)(uVar11 >> 8) * 8) ^
                (uint)*(undefined8 *)(lVar7 + (ulong)(uVar11 & 0xff) * 8));
    goto LAB_0011c610;
  case 0x87:
    uVar34 = (ulong)(uVar11 >> 8);
    uVar11 = puVar32[1];
    if (*(char *)(lVar8 + uVar34) != '\0') {
      (**(code **)(*param_1 + 0xb8))(param_1,*(undefined8 *)(lVar7 + uVar34 * 8));
    }
    *(ulong *)(lVar7 + uVar34 * 8) =
         (ulong)((int)(char)(uVar11 >> 8) &
                (uint)*(undefined8 *)(lVar7 + (ulong)(uVar11 & 0xff) * 8));
    goto LAB_0011c610;
  case 0x88:
    uVar34 = (ulong)(uVar11 >> 8);
    uVar11 = puVar32[1];
    if (*(char *)(lVar8 + uVar34) != '\0') {
      (**(code **)(*param_1 + 0xb8))(param_1,*(undefined8 *)(lVar7 + uVar34 * 8));
    }
    *(ulong *)(lVar7 + uVar34 * 8) =
         *(ulong *)(lVar7 + (ulong)(uVar11 >> 8) * 8) &
         *(ulong *)(lVar7 + (ulong)(uVar11 & 0xff) * 8);
    goto LAB_0011c610;
  case 0x89:
    uVar34 = (ulong)(uVar11 >> 8);
    uVar11 = puVar32[1];
    if (*(char *)(lVar8 + uVar34) != '\0') {
      (**(code **)(*param_1 + 0xb8))(param_1,*(undefined8 *)(lVar7 + uVar34 * 8));
    }
    *(ulong *)(lVar7 + uVar34 * 8) =
         (ulong)(uint)((int)*(undefined8 *)(lVar7 + (ulong)(uVar11 & 0xff) * 8) <<
                      (ulong)((uint)*(undefined8 *)(lVar7 + (ulong)(uVar11 >> 8) * 8) & 0x1f));
    goto LAB_0011c610;
  case 0x8a:
    uVar34 = (ulong)(uVar11 >> 8) & 0xf;
    if (*(char *)(lVar8 + uVar34) != '\0') {
      (**(code **)(*param_1 + 0xb8))(param_1,*(undefined8 *)(lVar7 + uVar34 * 8));
    }
    *(ulong *)(lVar7 + uVar34 * 8) =
         *(ulong *)(lVar7 + uVar34 * 8) >> (*(ulong *)(lVar7 + (ulong)(uVar11 >> 0xc) * 8) & 0x3f);
    goto LAB_0011ff60;
  case 0x8b:
    uVar35 = (ulong)puVar32[2];
    local_c8 = 1;
    lVar22 = *(long *)(lVar7 + uVar35 * 8);
    uVar34 = uVar35;
    if (lVar22 != 0) goto LAB_0011e730;
    goto LAB_0011fe08;
  case 0x8c:
    if (*(int *)(lVar7 + ((ulong)(uVar11 >> 5) & 0x7f8)) == 0) goto LAB_0011ec08;
    puVar32 = puVar32 + 2;
    goto LAB_0011c618;
  case 0x8d:
    lVar22 = *(long *)(lVar7 + ((ulong)puVar32[1] & 0xff) * 8);
    if (lVar22 == 0) goto LAB_001200d0;
    local_c0[0] = (undefined2)*(undefined8 *)(lVar7 + ((ulong)(uVar11 >> 5) & 0x7f8));
    (**(code **)(*param_1 + 0x690))
              (param_1,lVar22,*(undefined8 *)(lVar7 + (ulong)(puVar32[1] >> 8) * 8),1,local_c0);
    cVar13 = (**(code **)(*param_1 + 0x720))(param_1);
    if (cVar13 == '\0') {
      puVar32 = puVar32 + 2;
      goto LAB_0011c618;
    }
    break;
  case 0x8f:
    uVar34 = (ulong)(uVar11 >> 8);
    uVar20 = *(undefined8 *)(puVar32 + 1);
    if (*(char *)(lVar8 + uVar34) != '\0') {
      (**(code **)(*param_1 + 0xb8))(param_1,*(undefined8 *)(lVar7 + uVar34 * 8));
    }
    *(undefined8 *)(lVar7 + uVar34 * 8) = uVar20;
    puVar32 = puVar32 + 5;
    *(undefined1 *)(lVar8 + uVar34) = 0;
    goto LAB_0011c618;
  case 0x90:
    uVar34 = (ulong)(uVar11 >> 8);
    uVar11 = puVar32[1];
    if (*(char *)(lVar8 + uVar34) != '\0') {
      (**(code **)(*param_1 + 0xb8))(param_1,*(undefined8 *)(lVar7 + uVar34 * 8));
    }
    *(ulong *)(lVar7 + uVar34 * 8) =
         *(ulong *)(lVar7 + (ulong)(uVar11 >> 8) * 8) |
         *(ulong *)(lVar7 + (ulong)(uVar11 & 0xff) * 8);
    goto LAB_0011c610;
  case 0x92:
    puVar19 = (undefined2 *)(*(code *)*param_3)(param_1,puVar32[1],1);
    if ((puVar19 != (undefined2 *)0x0) &&
       (lVar22 = (*(code *)param_3[3])(param_1,*puVar19), lVar22 != 0)) {
      uVar34 = (ulong)(uVar11 >> 8);
      if (*(char *)(lVar8 + uVar34) != '\0') {
                    /* try { // try from 0011f564 to 0011f583 has its CatchHandler @ 00122d98 */
        (**(code **)(*param_1 + 0xb8))(param_1,*(undefined8 *)(lVar7 + uVar34 * 8));
      }
      uVar35 = (**(code **)(*param_1 + 0x4a0))(param_1,lVar22,*(undefined8 *)(puVar19 + 4));
      *(ulong *)(lVar7 + uVar34 * 8) = uVar35 & 0xffff;
      *(undefined1 *)(lVar8 + uVar34) = 0;
                    /* try { // try from 0011f598 to 0011f5a3 has its CatchHandler @ 00122c54 */
      (**(code **)(*param_1 + 0xb8))(param_1,lVar22);
      goto LAB_0011fc74;
    }
    break;
  case 0x93:
    puVar19 = (undefined2 *)(*(code *)*param_3)(param_1,puVar32[1],1);
    if ((puVar19 != (undefined2 *)0x0) &&
       (lVar22 = (*(code *)param_3[3])(param_1,*puVar19), lVar22 != 0)) {
                    /* try { // try from 0011d944 to 0011d94f has its CatchHandler @ 00122c5c */
      (**(code **)(*param_1 + 0x4f0))
                (param_1,lVar22,*(undefined8 *)(puVar19 + 4),
                 *(undefined8 *)(lVar7 + (ulong)(uVar11 >> 8) * 8));
                    /* try { // try from 0011d958 to 0011d963 has its CatchHandler @ 00122c58 */
      (**(code **)(*param_1 + 0xb8))(param_1,lVar22);
      goto LAB_0011fc74;
    }
    break;
  case 0x94:
    puVar32 = puVar32 + *(int *)(puVar32 + 1);
    goto LAB_0011c618;
  case 0x95:
    uVar34 = (ulong)(uVar11 >> 8);
    uVar11 = puVar32[1];
    if (*(char *)(lVar8 + uVar34) != '\0') {
      (**(code **)(*param_1 + 0xb8))(param_1,*(undefined8 *)(lVar7 + uVar34 * 8));
    }
    *(double *)(lVar7 + uVar34 * 8) =
         *(double *)(lVar7 + (ulong)(uVar11 & 0xff) * 8) -
         *(double *)(lVar7 + (ulong)(uVar11 >> 8) * 8);
    goto LAB_0011c610;
  case 0x96:
    uVar34 = (ulong)(uVar11 >> 8) & 0xf;
    if (*(char *)(lVar8 + uVar34) != '\0') {
      (**(code **)(*param_1 + 0xb8))(param_1,*(undefined8 *)(lVar7 + uVar34 * 8));
    }
    *(double *)(lVar7 + uVar34 * 8) =
         *(double *)(lVar7 + uVar34 * 8) + *(double *)(lVar7 + (ulong)(uVar11 >> 0xc) * 8);
    goto LAB_0011ff60;
  case 0x97:
    uVar35 = (ulong)puVar32[1];
    lVar22 = *(long *)(lVar7 + (uVar35 & 0xff) * 8);
    if (lVar22 == 0) goto LAB_0011fe08;
    uVar34 = *(ulong *)(lVar7 + (ulong)(puVar32[1] >> 8) * 8);
    uVar17 = (**(code **)(*param_1 + 0x558))(param_1,lVar22);
    lVar36 = *param_1;
    if (uVar17 <= (uint)uVar34) goto LAB_0011ead0;
    lVar36 = (**(code **)(lVar36 + 0x6f0))(param_1,lVar22,0);
    lVar29 = *param_1;
    *(undefined8 *)(lVar36 + (uVar34 & 0xffffffff) * 8) =
         *(undefined8 *)(lVar7 + (ulong)(uVar11 >> 8) * 8);
    (**(code **)(lVar29 + 0x6f8))(param_1,lVar22,lVar36,0);
    cVar13 = (**(code **)(*param_1 + 0x720))(param_1);
joined_r0x0011d3f0:
    if (cVar13 == '\0') goto LAB_0011fc74;
    break;
  case 0x98:
    uVar35 = (ulong)(uVar11 >> 8);
    uVar11 = puVar32[1];
    if (*(char *)(lVar8 + uVar35) != '\0') {
      (**(code **)(*param_1 + 0xb8))(param_1,*(undefined8 *)(lVar7 + uVar35 * 8));
    }
    *(ulong *)(lVar7 + uVar35 * 8) = (long)(short)uVar11 & 0xffffffff;
    goto LAB_0011ec40;
  case 0x99:
    uVar23 = puVar32[1];
    if (*(char *)(lVar8 + (ulong)(uVar11 >> 8)) != '\0') {
      (**(code **)(*param_1 + 0xb8))(param_1,*(undefined8 *)(lVar7 + (ulong)(uVar11 >> 8) * 8));
    }
    fVar37 = *(float *)(lVar7 + (ulong)(uVar23 & 0xff) * 8) *
             *(float *)(lVar7 + (ulong)(uVar23 >> 8) * 8);
    goto LAB_0011c608;
  case 0x9a:
    uVar34 = (ulong)(uVar11 >> 8) & 0xf;
    uVar23 = puVar32[1];
    if (*(char *)(lVar8 + uVar34) != '\0') {
      (**(code **)(*param_1 + 0xb8))(param_1,*(undefined8 *)(lVar7 + uVar34 * 8));
    }
    uVar35 = (ulong)(uint)((int)(short)uVar23 -
                          (int)*(undefined8 *)(lVar7 + (ulong)(uVar11 >> 0xc) * 8));
    goto LAB_0011fc6c;
  case 0x9b:
    uVar23 = puVar32[1];
    if (*(char *)(lVar8 + (ulong)(uVar11 >> 8)) != '\0') {
      (**(code **)(*param_1 + 0xb8))(param_1,*(undefined8 *)(lVar7 + (ulong)(uVar11 >> 8) * 8));
    }
    fVar37 = *(float *)(lVar7 + (ulong)(uVar23 & 0xff) * 8) -
             *(float *)(lVar7 + (ulong)(uVar23 >> 8) * 8);
LAB_0011c608:
    uVar34 = (ulong)(uVar11 >> 8);
    *(float *)(lVar7 + uVar34 * 8) = fVar37;
    goto LAB_0011c610;
  case 0x9d:
    uVar34 = (ulong)(uVar11 >> 8);
    if (*(char *)(lVar8 + uVar34) != '\0') {
      (**(code **)(*param_1 + 0xb8))(param_1,*(undefined8 *)(lVar7 + uVar34 * 8));
    }
    puVar32 = puVar32 + 1;
    *(ulong *)(lVar7 + uVar34 * 8) = local_d0 & 0xffffffff | local_e8 << 0x20;
    *(undefined1 *)(lVar8 + uVar34) = 1;
    goto LAB_0011c618;
  case 0x9e:
    uVar34 = (ulong)(uVar11 >> 8) & 0xf;
    if (*(char *)(lVar8 + uVar34) != '\0') {
      (**(code **)(*param_1 + 0xb8))(param_1,*(undefined8 *)(lVar7 + uVar34 * 8));
    }
    fVar37 = (float)*(double *)(lVar7 + (ulong)(uVar11 >> 0xc) * 8);
    goto LAB_0011f250;
  case 0x9f:
    uVar34 = (ulong)(uVar11 >> 8) & 0xf;
    lVar22 = *(long *)(lVar7 + ((ulong)(uVar11 >> 9) & 0x78));
    if (lVar22 == 0) {
      if (*(char *)(lVar8 + uVar34) != '\0') {
        (**(code **)(*param_1 + 0xb8))(param_1,*(undefined8 *)(lVar7 + uVar34 * 8));
      }
      *(undefined8 *)(lVar7 + uVar34 * 8) = 0;
      puVar32 = puVar32 + 2;
      *(undefined1 *)(lVar8 + uVar34) = 0;
      goto LAB_0011c618;
    }
    lVar36 = (*(code *)param_3[3])(param_1,puVar32[1]);
    if (lVar36 != 0) {
                    /* try { // try from 0011d1a0 to 0011d1cf has its CatchHandler @ 00122db8 */
      uVar35 = (**(code **)(*param_1 + 0x100))(param_1,lVar22,lVar36);
      if (*(char *)(lVar8 + uVar34) != '\0') {
        (**(code **)(*param_1 + 0xb8))(param_1,*(undefined8 *)(lVar7 + uVar34 * 8));
      }
      *(ulong *)(lVar7 + uVar34 * 8) = uVar35 & 0xff;
      *(undefined1 *)(lVar8 + uVar34) = 0;
                    /* try { // try from 0011d1e4 to 0011d1ef has its CatchHandler @ 00122c7c */
      (**(code **)(*param_1 + 0xb8))(param_1,lVar36);
      puVar32 = puVar32 + 2;
      goto LAB_0011c618;
    }
    break;
  case 0xa0:
    if (-1 < (int)*(undefined8 *)(lVar7 + ((ulong)(uVar11 >> 5) & 0x7f8))) goto LAB_0011ec08;
    puVar32 = puVar32 + 2;
    goto LAB_0011c618;
  case 0xa1:
    uVar34 = (ulong)(uVar11 >> 8) & 0xf;
    if (*(char *)(lVar8 + uVar34) != '\0') {
      (**(code **)(*param_1 + 0xb8))(param_1,*(undefined8 *)(lVar7 + uVar34 * 8));
    }
    uVar35 = (ulong)*(ushort *)(lVar7 + (ulong)(uVar11 >> 0xc) * 8);
    goto LAB_0011ff5c;
  case 0xa2:
    if (*(long *)(lVar7 + ((ulong)(uVar11 >> 9) & 0x78)) == 0) goto LAB_001200d0;
    uVar35 = (ulong)(uVar11 >> 8) & 0xf;
    uVar34 = (**(code **)(*param_1 + 0x558))(param_1);
    if (*(char *)(lVar8 + uVar35) != '\0') {
      (**(code **)(*param_1 + 0xb8))(param_1,*(undefined8 *)(lVar7 + uVar35 * 8));
    }
    puVar32 = puVar32 + 1;
    *(ulong *)(lVar7 + uVar35 * 8) = uVar34 & 0xffffffff;
LAB_0011e85c:
    *(undefined1 *)(lVar8 + uVar35) = 0;
    goto LAB_0011c618;
  case 0xa3:
    uVar35 = (ulong)(uVar11 >> 9) & 0x78;
    lVar22 = *(long *)(lVar7 + uVar35);
    if (lVar22 == 0) goto LAB_0011fe08;
    lVar36 = (*(code *)*param_3)(param_1,puVar32[1],0);
    if (lVar36 != 0) {
      uVar20 = *(undefined8 *)(lVar36 + 8);
      uVar25 = *(undefined8 *)(lVar7 + ((ulong)(uVar11 >> 8) & 0xf) * 8);
      pcVar27 = *(code **)(*param_1 + 0x360);
      goto LAB_0011ed54;
    }
    break;
  case 0xa4:
    lVar22 = *(long *)(lVar7 + ((ulong)(uVar11 >> 5) & 0x7f8));
    if (lVar22 == 0) {
LAB_0011d4dc:
      puVar32 = puVar32 + 2;
      goto LAB_0011c618;
    }
    lVar36 = (*(code *)param_3[3])(param_1,puVar32[1]);
    if (lVar36 != 0) {
                    /* try { // try from 0011d488 to 0011d4b3 has its CatchHandler @ 00122d54 */
      cVar13 = (**(code **)(*param_1 + 0x100))(param_1,lVar22,lVar36);
      if (cVar13 == '\0') {
        FUN_0011bf34(param_1,lVar22,lVar36);
      }
                    /* try { // try from 0011d4bc to 0011d4c7 has its CatchHandler @ 00122c80 */
      (**(code **)(*param_1 + 0xb8))(param_1,lVar36);
      if (cVar13 != '\0') goto LAB_0011d4dc;
    }
    break;
  case 0xa6:
    puVar19 = (undefined2 *)(*(code *)*param_3)(param_1,puVar32[1],1);
    if ((puVar19 != (undefined2 *)0x0) &&
       (lVar22 = (*(code *)param_3[3])(param_1,*puVar19), lVar22 != 0)) {
                    /* try { // try from 0011d8d8 to 0011d8e3 has its CatchHandler @ 00122c88 */
      (**(code **)(*param_1 + 0x4d8))
                (param_1,lVar22,*(undefined8 *)(puVar19 + 4),
                 *(undefined8 *)(lVar7 + (ulong)(uVar11 >> 8) * 8));
                    /* try { // try from 0011d8ec to 0011d8f7 has its CatchHandler @ 00122c84 */
      (**(code **)(*param_1 + 0xb8))(param_1,lVar22);
      goto LAB_0011fc74;
    }
    break;
  case 0xa7:
    uVar34 = (ulong)(uVar11 >> 8);
    uVar11 = puVar32[1];
    if (*(char *)(lVar8 + uVar34) != '\0') {
      (**(code **)(*param_1 + 0xb8))(param_1,*(undefined8 *)(lVar7 + uVar34 * 8));
    }
    *(ulong *)(lVar7 + uVar34 * 8) = (ulong)*(uint *)(lVar7 + (ulong)uVar11 * 8);
    goto LAB_0011c610;
  case 0xa8:
    uVar34 = (ulong)(uVar11 >> 8) & 0xf;
    if (*(char *)(lVar8 + uVar34) != '\0') {
      (**(code **)(*param_1 + 0xb8))(param_1,*(undefined8 *)(lVar7 + uVar34 * 8));
    }
    *(long *)(lVar7 + uVar34 * 8) =
         *(long *)(lVar7 + uVar34 * 8) >> (*(ulong *)(lVar7 + (ulong)(uVar11 >> 0xc) * 8) & 0x3f);
    goto LAB_0011ff60;
  case 0xa9:
    lVar22 = *(long *)(lVar7 + ((ulong)puVar32[1] & 0xff) * 8);
    if (lVar22 == 0) goto LAB_001200d0;
    uVar34 = (ulong)(uVar11 >> 8);
    (**(code **)(*param_1 + 0x650))
              (param_1,lVar22,*(undefined8 *)(lVar7 + (ulong)(puVar32[1] >> 8) * 8),1,local_b0);
    if (*(char *)(lVar8 + uVar34) != '\0') {
      (**(code **)(*param_1 + 0xb8))(param_1,*(undefined8 *)(lVar7 + uVar34 * 8));
    }
    *(ulong *)(lVar7 + uVar34 * 8) = (long)local_b0[0] & 0xffffffff;
    *(undefined1 *)(lVar8 + uVar34) = 0;
    cVar13 = (**(code **)(*param_1 + 0x720))(param_1);
    if (cVar13 == '\0') {
      puVar32 = puVar32 + 2;
      goto LAB_0011c618;
    }
    break;
  case 0xaa:
    uVar34 = (ulong)(uVar11 >> 8) & 0xf;
    if (*(char *)(lVar8 + uVar34) != '\0') {
      (**(code **)(*param_1 + 0xb8))(param_1,*(undefined8 *)(lVar7 + uVar34 * 8));
    }
    fVar37 = fmodf(*(float *)(lVar7 + uVar34 * 8),*(float *)(lVar7 + (ulong)(uVar11 >> 0xc) * 8));
    *(float *)(lVar7 + uVar34 * 8) = fVar37;
    goto LAB_00120124;
  case 0xab:
    uVar35 = (ulong)(uVar11 >> 9) & 0x78;
    lVar22 = *(long *)(lVar7 + uVar35);
    if (lVar22 == 0) goto LAB_0011fe08;
    lVar36 = (*(code *)*param_3)(param_1,puVar32[1],0);
    if (lVar36 != 0) {
      uVar20 = *(undefined8 *)(lVar36 + 8);
      uVar25 = *(undefined8 *)(lVar7 + ((ulong)(uVar11 >> 8) & 0xf) * 8);
      pcVar27 = *(code **)(*param_1 + 0x350);
      goto LAB_0011ed54;
    }
    break;
  case 0xac:
    uVar34 = (ulong)(uVar11 >> 8) & 0xf;
    uVar23 = puVar32[1];
    if (*(char *)(lVar8 + uVar34) != '\0') {
      (**(code **)(*param_1 + 0xb8))(param_1,*(undefined8 *)(lVar7 + uVar34 * 8));
    }
    uVar35 = (ulong)((uint)*(undefined8 *)(lVar7 + (ulong)(uVar11 >> 0xc) * 8) ^ (int)(short)uVar23)
    ;
    goto LAB_0011fc6c;
  case 0xad:
    fVar37 = *(float *)(lVar7 + ((ulong)puVar32[1] & 0xff) * 8);
    fVar39 = *(float *)(lVar7 + (ulong)(puVar32[1] >> 8) * 8);
    if (fVar37 == fVar39) goto LAB_0011f96c;
    if (fVar37 < fVar39) goto LAB_0011dd10;
LAB_0012064c:
    lVar36 = 1;
    uVar34 = (ulong)(uVar11 >> 8);
    cVar13 = *(char *)(lVar8 + uVar34);
joined_r0x00120bf0:
    if (cVar13 != '\0') {
      (**(code **)(*param_1 + 0xb8))(param_1,*(undefined8 *)(lVar7 + uVar34 * 8));
    }
    *(long *)(lVar7 + uVar34 * 8) = lVar36;
LAB_00120cf8:
    puVar32 = puVar32 + 2;
    *(undefined1 *)(lVar8 + uVar34) = 0;
    goto LAB_0011c618;
  case 0xae:
    local_c8 = 0;
LAB_0011f0dc:
    uVar23 = puVar32[2];
    uVar34 = (ulong)uVar23;
    puVar19 = (undefined2 *)(*(code *)param_3[1])(param_1,puVar32[1],1);
    if (puVar19 != (undefined2 *)0x0) {
      pbVar33 = *(byte **)(puVar19 + 4) + 1;
      bVar9 = **(byte **)(puVar19 + 4);
      if (local_c8 == 0) {
        if (0xfff < uVar11) {
          puVar4 = (undefined8 *)(lVar7 + (uVar34 & 0xf) * 8);
          puVar18 = (undefined8 *)(lVar7 + (ulong)(uVar23 >> 4 & 0xf) * 8);
          puVar28 = (undefined8 *)(lVar7 + (ulong)(uVar23 >> 8 & 0xf) * 8);
          puVar3 = (undefined8 *)(lVar7 + (ulong)(uVar23 >> 0xc) * 8);
          puVar2 = (undefined8 *)(lVar7 + ((ulong)(uVar11 >> 8) & 0xf) * 8);
          uVar17 = 0;
          puVar31 = local_a0;
          do {
            iVar15 = 1;
            if ((int)uVar17 < 2) {
              if (uVar17 == 0) {
                bVar10 = *pbVar33;
                uVar30 = (uint)bVar10;
                if (bVar10 < 0x4a) {
                  if (uVar30 == 0x45 || bVar10 < 0x45) {
                    if (uVar30 - 0x42 < 2) {
LAB_00120a70:
                      uVar16 = (undefined4)*puVar4;
                      goto LAB_001207fc;
                    }
                    if (uVar30 == 0x44) {
                      uVar20 = *puVar4;
                      goto LAB_00120934;
                    }
                  }
                  else if (uVar30 == 0x46) {
                    *(undefined4 *)puVar31 = *(undefined4 *)puVar4;
                  }
                  else if (uVar30 == 0x49) goto LAB_00120a70;
                }
                else if (uVar30 == 0x52 || bVar10 < 0x52) {
                  if (uVar30 == 0x4a) {
                    uVar20 = *puVar4;
                    goto LAB_00120ae4;
                  }
                  if (uVar30 == 0x4c) {
                    uVar20 = *puVar4;
                    goto LAB_001209dc;
                  }
                }
                else if ((uVar30 == 0x5a) || (uVar30 == 0x53)) goto LAB_00120a70;
              }
              else if (uVar17 == 1) {
                bVar10 = *pbVar33;
                uVar30 = (uint)bVar10;
                if (bVar10 < 0x4a) {
                  if (uVar30 == 0x45 || bVar10 < 0x45) {
                    if (uVar30 - 0x42 < 2) {
LAB_00120aa0:
                      uVar16 = (undefined4)*puVar18;
                      goto LAB_001207fc;
                    }
                    if (uVar30 == 0x44) {
                      uVar20 = *puVar18;
                      goto LAB_00120934;
                    }
                  }
                  else if (uVar30 == 0x46) {
                    *(undefined4 *)puVar31 = *(undefined4 *)puVar18;
                  }
                  else if (uVar30 == 0x49) goto LAB_00120aa0;
                }
                else if (uVar30 == 0x52 || bVar10 < 0x52) {
                  if (uVar30 == 0x4a) {
                    uVar20 = *puVar18;
                    goto LAB_00120ae4;
                  }
                  if (uVar30 == 0x4c) {
                    uVar20 = *puVar18;
                    goto LAB_001209dc;
                  }
                }
                else if ((uVar30 == 0x5a) || (uVar30 == 0x53)) goto LAB_00120aa0;
              }
            }
            else if (uVar17 == 2) {
              bVar10 = *pbVar33;
              uVar30 = (uint)bVar10;
              if (bVar10 < 0x4a) {
                if (uVar30 == 0x45 || bVar10 < 0x45) {
                  if (uVar30 - 0x42 < 2) {
LAB_001207f8:
                    uVar16 = (undefined4)*puVar28;
LAB_001207fc:
                    *(undefined4 *)puVar31 = uVar16;
LAB_00120800:
                    iVar15 = 1;
                  }
                  else if (uVar30 == 0x44) {
                    uVar20 = *puVar28;
LAB_00120934:
                    *puVar31 = uVar20;
                    iVar15 = 2;
                  }
                }
                else if (bVar10 == 0x46) {
                  *(undefined4 *)puVar31 = *(undefined4 *)puVar28;
                }
                else if (bVar10 == 0x49) goto LAB_001207f8;
              }
              else if (bVar10 < 0x53) {
                if (uVar30 == 0x4a) {
                  uVar20 = *puVar28;
LAB_00120ae4:
                  *puVar31 = uVar20;
                  iVar15 = 2;
                }
                else if (uVar30 == 0x4c) {
                  uVar20 = *puVar28;
LAB_001209dc:
                  *puVar31 = uVar20;
                  goto LAB_00120800;
                }
              }
              else if ((uVar30 == 0x5a) || (uVar30 == 0x53)) goto LAB_001207f8;
            }
            else if (uVar17 == 3) {
              bVar10 = *pbVar33;
              uVar30 = (uint)bVar10;
              if (bVar10 < 0x4a) {
                if (uVar30 == 0x45 || bVar10 < 0x45) {
                  if (uVar30 - 0x42 < 2) {
LAB_00120a44:
                    uVar16 = (undefined4)*puVar3;
                    goto LAB_001207fc;
                  }
                  if (uVar30 == 0x44) {
                    uVar20 = *puVar3;
                    goto LAB_00120934;
                  }
                }
                else if (uVar30 == 0x46) {
                  *(undefined4 *)puVar31 = *(undefined4 *)puVar3;
                }
                else if (uVar30 == 0x49) goto LAB_00120a44;
              }
              else if (uVar30 == 0x52 || bVar10 < 0x52) {
                if (uVar30 == 0x4a) {
                  uVar20 = *puVar3;
                  goto LAB_00120ae4;
                }
                if (uVar30 == 0x4c) {
                  uVar20 = *puVar3;
                  goto LAB_001209dc;
                }
              }
              else if ((uVar30 == 0x5a) || (uVar30 == 0x53)) goto LAB_00120a44;
            }
            else if (uVar17 == 4) {
              bVar10 = *pbVar33;
              uVar30 = (uint)bVar10;
              if (bVar10 < 0x4a) {
                if (uVar30 == 0x45 || bVar10 < 0x45) {
                  if (uVar30 - 0x42 < 2) {
LAB_00120a88:
                    uVar16 = (undefined4)*puVar2;
                    goto LAB_001207fc;
                  }
                  if (uVar30 == 0x44) {
                    uVar20 = *puVar2;
                    goto LAB_00120934;
                  }
                }
                else if (uVar30 == 0x46) {
                  *(undefined4 *)puVar31 = *(undefined4 *)puVar2;
                }
                else if (uVar30 == 0x49) goto LAB_00120a88;
              }
              else if (uVar30 == 0x52 || bVar10 < 0x52) {
                if (uVar30 == 0x4a) {
                  uVar20 = *puVar2;
                  goto LAB_00120ae4;
                }
                if (uVar30 == 0x4c) {
                  uVar20 = *puVar2;
                  goto LAB_001209dc;
                }
              }
              else if ((uVar30 == 0x5a) || (uVar30 == 0x53)) goto LAB_00120a88;
            }
            uVar17 = iVar15 + uVar17;
            puVar31 = puVar31 + 1;
            pbVar33 = pbVar33 + 1;
          } while (uVar17 < uVar11 >> 0xc);
        }
        puVar18 = local_a0;
      }
      else {
        puVar18 = malloc((ulong)(uVar11 >> 8) << 3);
        if (0xff < uVar11) {
          uVar35 = 0;
          puVar28 = puVar18;
          do {
            bVar10 = *pbVar33;
            iVar15 = 1;
            uVar17 = (uint)bVar10;
            if (bVar10 < 0x4a) {
              if (uVar17 == 0x45 || bVar10 < 0x45) {
                if (uVar17 - 0x42 < 2) {
LAB_001206e4:
                  *(int *)puVar28 = (int)*(undefined8 *)(lVar7 + (uVar34 + uVar35) * 8);
LAB_001206f0:
                  iVar15 = 1;
                }
                else if (uVar17 == 0x44) {
                  *puVar28 = *(undefined8 *)(lVar7 + (uVar34 + uVar35) * 8);
                  goto LAB_00120788;
                }
              }
              else if (bVar10 == 0x46) {
                iVar15 = 1;
                *(undefined4 *)puVar28 = *(undefined4 *)(lVar7 + (uVar34 + uVar35) * 8);
              }
              else if (bVar10 == 0x49) goto LAB_001206e4;
            }
            else if (bVar10 < 0x53) {
              if (uVar17 == 0x4a) {
                *puVar28 = *(undefined8 *)(lVar7 + (uVar34 + uVar35) * 8);
LAB_00120788:
                iVar15 = 2;
              }
              else if (uVar17 == 0x4c) {
                *puVar28 = *(undefined8 *)(lVar7 + (uVar34 + uVar35) * 8);
                goto LAB_001206f0;
              }
            }
            else if ((uVar17 == 0x5a) || (uVar17 == 0x53)) goto LAB_001206e4;
            uVar17 = iVar15 + (int)uVar35;
            uVar35 = (ulong)uVar17;
            puVar28 = puVar28 + 1;
            pbVar33 = pbVar33 + 1;
          } while (uVar17 < uVar11 >> 8);
        }
      }
      uVar20 = (*(code *)param_3[3])(param_1,*puVar19);
      if (bVar9 < 0x4a) {
        if (bVar9 < 0x44) {
          if (bVar9 == 0x42) {
            cVar13 = (**(code **)(*param_1 + 0x3d0))
                               (param_1,uVar20,*(undefined8 *)(puVar19 + 8),puVar18);
            local_d0 = (ulong)(uint)(int)cVar13;
          }
          else if (bVar9 == 0x43) {
            uVar17 = (**(code **)(*param_1 + 1000))
                               (param_1,uVar20,*(undefined8 *)(puVar19 + 8),puVar18);
            local_d0 = (ulong)(uVar17 & 0xffff);
          }
        }
        else if (bVar9 == 0x44) {
          local_d0 = (**(code **)(*param_1 + 0x460))
                               (param_1,uVar20,*(undefined8 *)(puVar19 + 8),puVar18);
          local_e8 = local_d0 >> 0x20;
        }
        else if (bVar9 == 0x46) {
          local_d0 = (**(code **)(*param_1 + 0x448))
                               (param_1,uVar20,*(undefined8 *)(puVar19 + 8),puVar18);
          local_d0 = local_d0 & 0xffffffff;
        }
        else if (bVar9 == 0x49) {
          local_d0 = (**(code **)(*param_1 + 0x418))
                               (param_1,uVar20,*(undefined8 *)(puVar19 + 8),puVar18);
        }
      }
      else if (bVar9 < 0x53) {
        if (bVar9 == 0x4a) {
          local_d0 = (**(code **)(*param_1 + 0x430))
                               (param_1,uVar20,*(undefined8 *)(puVar19 + 8),puVar18);
          local_e8 = local_d0 >> 0x20;
        }
        else if (bVar9 == 0x4c) {
          local_d0 = (**(code **)(*param_1 + 0x3a0))
                               (param_1,uVar20,*(undefined8 *)(puVar19 + 8),puVar18);
          local_e8 = local_d0 >> 0x20;
          if ((local_d0 != 0) && ((char)puVar32[3] != -99)) {
            (**(code **)(*param_1 + 0xb8))(param_1,local_d0);
          }
        }
      }
      else if (bVar9 == 0x53) {
        sVar14 = (**(code **)(*param_1 + 0x400))
                           (param_1,uVar20,*(undefined8 *)(puVar19 + 8),puVar18);
        local_d0 = (ulong)(uint)(int)sVar14;
      }
      else if (bVar9 == 0x56) {
        (**(code **)(*param_1 + 0x478))(param_1,uVar20,*(undefined8 *)(puVar19 + 8),puVar18);
      }
      else if (bVar9 == 0x5a) {
        uVar17 = (**(code **)(*param_1 + 0x3b8))
                           (param_1,uVar20,*(undefined8 *)(puVar19 + 8),puVar18);
        local_d0 = (ulong)(uVar17 & 0xff);
      }
      (**(code **)(*param_1 + 0xb8))(param_1,uVar20);
      if (puVar18 != local_a0) {
        free(puVar18);
      }
      cVar13 = (**(code **)(*param_1 + 0x720))(param_1);
      if (cVar13 == '\0') {
        puVar32 = puVar32 + 3;
        goto LAB_0011c618;
      }
    }
    break;
  case 0xaf:
    uVar34 = (ulong)(uVar11 >> 8);
    uVar11 = puVar32[1];
    if (*(char *)(lVar8 + uVar34) != '\0') {
      (**(code **)(*param_1 + 0xb8))(param_1,*(undefined8 *)(lVar7 + uVar34 * 8));
    }
    *(long *)(lVar7 + uVar34 * 8) =
         *(long *)(lVar7 + (ulong)(uVar11 >> 8) * 8) + *(long *)(lVar7 + (ulong)(uVar11 & 0xff) * 8)
    ;
    goto LAB_0011c610;
  case 0xb0:
    if (*(int *)(lVar7 + ((ulong)(uVar11 >> 5) & 0x7f8)) < 1) goto LAB_0011ec08;
    puVar32 = puVar32 + 2;
    goto LAB_0011c618;
  case 0xb1:
    puVar19 = (undefined2 *)(*(code *)*param_3)(param_1,puVar32[1],1);
    if ((puVar19 != (undefined2 *)0x0) &&
       (lVar22 = (*(code *)param_3[3])(param_1,*puVar19), lVar22 != 0)) {
      uVar34 = (ulong)(uVar11 >> 8);
      if (*(char *)(puVar19 + 1) == 'I') {
        if (*(char *)(lVar8 + uVar34) != '\0') {
                    /* try { // try from 0011d318 to 0011d337 has its CatchHandler @ 00122dd8 */
          (**(code **)(*param_1 + 0xb8))(param_1,*(undefined8 *)(lVar7 + uVar34 * 8));
        }
        uVar35 = (**(code **)(*param_1 + 0x4b0))(param_1,lVar22,*(undefined8 *)(puVar19 + 4));
        *(ulong *)(lVar7 + uVar34 * 8) = uVar35 & 0xffffffff;
      }
      else {
        if (*(char *)(lVar8 + uVar34) != '\0') {
                    /* try { // try from 00121450 to 0012146f has its CatchHandler @ 00122dd8 */
          (**(code **)(*param_1 + 0xb8))(param_1,*(undefined8 *)(lVar7 + uVar34 * 8));
        }
        uVar16 = (**(code **)(*param_1 + 0x4c0))(param_1,lVar22,*(undefined8 *)(puVar19 + 4));
        *(undefined4 *)(lVar7 + uVar34 * 8) = uVar16;
      }
      *(undefined1 *)(lVar8 + uVar34) = 0;
                    /* try { // try from 00121484 to 0012148f has its CatchHandler @ 00122ca8 */
      (**(code **)(*param_1 + 0xb8))(param_1,lVar22);
      goto LAB_0011fc74;
    }
    break;
  case 0xb2:
    uVar34 = (ulong)(uVar11 >> 8);
    uVar11 = puVar32[1];
    if (*(char *)(lVar8 + uVar34) != '\0') {
      (**(code **)(*param_1 + 0xb8))(param_1,*(undefined8 *)(lVar7 + uVar34 * 8));
    }
    *(ulong *)(lVar7 + uVar34 * 8) =
         (ulong)((uint)*(undefined8 *)(lVar7 + (ulong)(uVar11 & 0xff) * 8) >>
                (ulong)((uint)*(undefined8 *)(lVar7 + (ulong)(uVar11 >> 8) * 8) & 0x1f));
    goto LAB_0011c610;
  case 0xb3:
    uVar34 = (ulong)puVar32[1];
    uVar11 = puVar32[2];
    if (*(char *)(lVar8 + uVar34) != '\0') {
      (**(code **)(*param_1 + 0xb8))(param_1,*(undefined8 *)(lVar7 + uVar34 * 8));
    }
    puVar32 = puVar32 + 3;
    *(ulong *)(lVar7 + uVar34 * 8) = (ulong)*(uint *)(lVar7 + (ulong)uVar11 * 8);
    *(undefined1 *)(lVar8 + uVar34) = 0;
    goto LAB_0011c618;
  case 0xb4:
    uVar34 = (ulong)(uVar11 >> 8) & 0xf;
    if (*(char *)(lVar8 + uVar34) != '\0') {
      (**(code **)(*param_1 + 0xb8))(param_1,*(undefined8 *)(lVar7 + uVar34 * 8));
    }
    *(ulong *)(lVar7 + uVar34 * 8) =
         (ulong)(uint)((int)*(undefined8 *)(lVar7 + (ulong)(uVar11 >> 0xc) * 8) *
                      (int)*(undefined8 *)(lVar7 + uVar34 * 8));
    goto LAB_0011ff60;
  case 0xb5:
    dVar38 = *(double *)(lVar7 + ((ulong)(uVar11 >> 9) & 0x78));
    if (9.223372036854776e+18 <= dVar38) goto LAB_0011ffac;
    if (dVar38 <= -9.223372036854776e+18) goto LAB_001203d4;
    if (NAN(dVar38)) goto LAB_00122b44;
    lVar22 = (long)dVar38;
    uVar34 = (ulong)(uVar11 >> 8) & 0xf;
    cVar13 = *(char *)(lVar8 + uVar34);
joined_r0x0011ddc4:
    if (cVar13 != '\0') {
      (**(code **)(*param_1 + 0xb8))(param_1,*(undefined8 *)(lVar7 + uVar34 * 8));
    }
    *(long *)(lVar7 + uVar34 * 8) = lVar22;
    goto LAB_0011ffd4;
  case 0xb6:
    uVar34 = (ulong)(uVar11 >> 8) & 0xf;
    if (*(char *)(lVar8 + uVar34) != '\0') {
      (**(code **)(*param_1 + 0xb8))(param_1,*(undefined8 *)(lVar7 + uVar34 * 8));
    }
    *(double *)(lVar7 + uVar34 * 8) =
         *(double *)(lVar7 + uVar34 * 8) - *(double *)(lVar7 + (ulong)(uVar11 >> 0xc) * 8);
    goto LAB_0011ff60;
  case 0xb7:
    uVar34 = (ulong)(uVar11 >> 8) & 0xf;
    if (*(char *)(lVar8 + uVar34) != '\0') {
      (**(code **)(*param_1 + 0xb8))(param_1,*(undefined8 *)(lVar7 + uVar34 * 8));
    }
    *(ulong *)(lVar7 + uVar34 * 8) =
         *(ulong *)(lVar7 + (ulong)(uVar11 >> 0xc) * 8) & *(ulong *)(lVar7 + uVar34 * 8);
    goto LAB_0011ff60;
  case 0xb8:
    uVar23 = puVar32[1];
    if (0xff < uVar23) {
      iVar15 = (int)*(undefined8 *)(lVar7 + ((ulong)uVar23 & 0xff) * 8);
      if ((uVar23 >> 8 == 0xff) && (iVar15 == -0x80000000)) {
        uVar17 = 0;
      }
      else {
        iVar24 = (int)((uint)uVar23 << 0x10) >> 0x18;
        iVar26 = 0;
        if (iVar24 != 0) {
          iVar26 = iVar15 / iVar24;
        }
        uVar17 = iVar15 - iVar26 * iVar24;
      }
      goto LAB_00120cd0;
    }
    goto LAB_00120130;
  case 0xb9:
    uVar34 = (ulong)(uVar11 >> 8);
    uVar11 = puVar32[1];
    if (*(char *)(lVar8 + uVar34) != '\0') {
      (**(code **)(*param_1 + 0xb8))(param_1,*(undefined8 *)(lVar7 + uVar34 * 8));
    }
    *(long *)(lVar7 + uVar34 * 8) =
         *(long *)(lVar7 + (ulong)(uVar11 & 0xff) * 8) - *(long *)(lVar7 + (ulong)(uVar11 >> 8) * 8)
    ;
    goto LAB_0011c610;
  case 0xba:
    puVar19 = (undefined2 *)(*(code *)*param_3)(param_1,puVar32[1],1);
    if ((puVar19 != (undefined2 *)0x0) &&
       (lVar22 = (*(code *)param_3[3])(param_1,*puVar19), lVar22 != 0)) {
                    /* try { // try from 0011ec94 to 0011ec9f has its CatchHandler @ 00122cb0 */
      (**(code **)(*param_1 + 0x4e8))
                (param_1,lVar22,*(undefined8 *)(puVar19 + 4),
                 *(undefined8 *)(lVar7 + (ulong)(uVar11 >> 8) * 8));
                    /* try { // try from 0011eca8 to 0011ecb3 has its CatchHandler @ 00122cac */
      (**(code **)(*param_1 + 0xb8))(param_1,lVar22);
      goto LAB_0011fc74;
    }
    break;
  case 0xbb:
    uVar34 = (ulong)puVar32[2];
    local_c8 = 0;
    uVar35 = uVar34 & 0xf;
    lVar22 = *(long *)(lVar7 + uVar35 * 8);
    if (lVar22 == 0) goto LAB_0011ee68;
LAB_0011e2d4:
    lVar36 = (*(code *)param_3[1])(param_1,puVar32[1],0);
    if (lVar36 == 0) break;
    pbVar33 = *(byte **)(lVar36 + 8);
    bVar9 = *pbVar33;
    if (local_c8 == 0) {
      if (uVar11 < 0x1000) {
        puVar18 = local_a0;
      }
      else {
        uVar17 = 0;
        puVar28 = (undefined8 *)(lVar7 + (uVar34 >> 4 & 0xf) * 8);
        puVar3 = (undefined8 *)(lVar7 + (uVar34 >> 8 & 0xf) * 8);
        puVar31 = (undefined8 *)(lVar7 + ((ulong)(uVar11 >> 8) & 0xf) * 8);
        puVar4 = (undefined8 *)(lVar7 + (uVar34 >> 9 & 0x78));
        puVar18 = local_a0;
        do {
          iVar15 = 1;
          if ((int)uVar17 < 3) {
            if (uVar17 == 1) {
              bVar10 = *pbVar33;
              uVar30 = (uint)bVar10;
              if (bVar10 < 0x4a) {
                if (uVar30 == 0x45 || bVar10 < 0x45) {
                  if (uVar30 - 0x42 < 2) {
LAB_001210d4:
                    uVar16 = (undefined4)*puVar28;
                    goto LAB_00120ec8;
                  }
                  if (uVar30 == 0x44) {
                    uVar20 = *puVar28;
                    goto LAB_00120fcc;
                  }
                }
                else if (uVar30 == 0x46) {
                  *(undefined4 *)puVar18 = *(undefined4 *)puVar28;
                }
                else if (uVar30 == 0x49) goto LAB_001210d4;
              }
              else if (uVar30 == 0x52 || bVar10 < 0x52) {
                if (uVar30 == 0x4a) {
                  uVar20 = *puVar28;
                  goto LAB_00121110;
                }
                if (uVar30 == 0x4c) {
                  uVar20 = *puVar28;
                  goto LAB_00121054;
                }
              }
              else if ((uVar30 == 0x5a) || (uVar30 == 0x53)) goto LAB_001210d4;
            }
            else if (uVar17 == 2) {
              bVar10 = *pbVar33;
              uVar30 = (uint)bVar10;
              if (bVar10 < 0x4a) {
                if (uVar30 == 0x45 || bVar10 < 0x45) {
                  if (uVar30 - 0x42 < 2) {
LAB_00120ec4:
                    uVar16 = (undefined4)*puVar3;
                    goto LAB_00120ec8;
                  }
                  if (uVar30 == 0x44) {
                    uVar20 = *puVar3;
                    goto LAB_00120fcc;
                  }
                }
                else if (bVar10 == 0x46) {
                  *(undefined4 *)puVar18 = *(undefined4 *)puVar3;
                }
                else if (bVar10 == 0x49) goto LAB_00120ec4;
              }
              else if (bVar10 < 0x53) {
                if (uVar30 == 0x4a) {
                  uVar20 = *puVar3;
                  goto LAB_00121110;
                }
                if (uVar30 == 0x4c) {
                  uVar20 = *puVar3;
                  goto LAB_00121054;
                }
              }
              else if ((uVar30 == 0x5a) || (uVar30 == 0x53)) goto LAB_00120ec4;
            }
          }
          else if (uVar17 == 3) {
            bVar10 = *pbVar33;
            uVar30 = (uint)bVar10;
            if (bVar10 < 0x4a) {
              if (uVar30 == 0x45 || bVar10 < 0x45) {
                if (uVar30 - 0x42 < 2) {
LAB_001210ec:
                  uVar16 = (undefined4)*puVar4;
LAB_00120ec8:
                  *(undefined4 *)puVar18 = uVar16;
LAB_00120ecc:
                  iVar15 = 1;
                }
                else if (uVar30 == 0x44) {
                  uVar20 = *puVar4;
LAB_00120fcc:
                  *puVar18 = uVar20;
                  iVar15 = 2;
                }
              }
              else if (uVar30 == 0x46) {
                *(undefined4 *)puVar18 = *(undefined4 *)puVar4;
              }
              else if (uVar30 == 0x49) goto LAB_001210ec;
            }
            else if (uVar30 == 0x52 || bVar10 < 0x52) {
              if (uVar30 == 0x4a) {
                uVar20 = *puVar4;
LAB_00121110:
                *puVar18 = uVar20;
                iVar15 = 2;
              }
              else if (uVar30 == 0x4c) {
                uVar20 = *puVar4;
LAB_00121054:
                *puVar18 = uVar20;
                goto LAB_00120ecc;
              }
            }
            else if ((uVar30 == 0x5a) || (uVar30 == 0x53)) goto LAB_001210ec;
          }
          else if (uVar17 == 4) {
            bVar10 = *pbVar33;
            uVar30 = (uint)bVar10;
            if (bVar10 < 0x4a) {
              if (uVar30 == 0x45 || bVar10 < 0x45) {
                if (uVar30 - 0x42 < 2) {
LAB_001210bc:
                  uVar16 = (undefined4)*puVar31;
                  goto LAB_00120ec8;
                }
                if (uVar30 == 0x44) {
                  uVar20 = *puVar31;
                  goto LAB_00120fcc;
                }
              }
              else if (uVar30 == 0x46) {
                *(undefined4 *)puVar18 = *(undefined4 *)puVar31;
              }
              else if (uVar30 == 0x49) goto LAB_001210bc;
            }
            else if (uVar30 == 0x52 || bVar10 < 0x52) {
              if (uVar30 == 0x4a) {
                uVar20 = *puVar31;
                goto LAB_00121110;
              }
              if (uVar30 == 0x4c) {
                uVar20 = *puVar31;
                goto LAB_00121054;
              }
            }
            else if ((uVar30 == 0x5a) || (uVar30 == 0x53)) goto LAB_001210bc;
          }
          uVar17 = iVar15 + uVar17;
          puVar18 = puVar18 + 1;
          pbVar33 = pbVar33 + 1;
        } while (uVar17 < uVar11 >> 0xc);
        puVar18 = local_a0;
      }
joined_r0x00121154:
      if (0x49 < bVar9) goto LAB_0011e340;
LAB_001204fc:
      if (bVar9 < 0x44) {
        if (bVar9 == 0x42) {
          cVar13 = (**(code **)(*param_1 + 0x150))
                             (param_1,lVar22,*(undefined8 *)(lVar36 + 0x10),puVar18 + 1);
          local_d0 = (ulong)(uint)(int)cVar13;
          goto joined_r0x001223e8;
        }
        if (bVar9 == 0x43) {
          uVar17 = (**(code **)(*param_1 + 0x168))
                             (param_1,lVar22,*(undefined8 *)(lVar36 + 0x10),puVar18 + 1);
          uVar17 = uVar17 & 0xffff;
          goto joined_r0x00121ce8;
        }
        goto LAB_0012240c;
      }
      if (bVar9 == 0x44) {
        local_d0 = (**(code **)(*param_1 + 0x1e0))
                             (param_1,lVar22,*(undefined8 *)(lVar36 + 0x10),puVar18 + 1);
        local_e8 = local_d0 >> 0x20;
      }
      else if (bVar9 == 0x46) {
        uVar17 = (**(code **)(*param_1 + 0x1c8))
                           (param_1,lVar22,*(undefined8 *)(lVar36 + 0x10),puVar18 + 1);
joined_r0x00121ce8:
        local_d0 = (ulong)uVar17;
      }
      else {
        if (bVar9 != 0x49) goto LAB_0012240c;
        local_d0 = (**(code **)(*param_1 + 0x198))
                             (param_1,lVar22,*(undefined8 *)(lVar36 + 0x10),puVar18 + 1);
      }
joined_r0x001223e8:
      if (puVar18 != local_a0) goto LAB_00122418;
    }
    else {
      puVar18 = malloc((ulong)(uVar11 >> 8) << 3);
      if ((0xff < uVar11) && (0x1ff < uVar11)) {
        uVar17 = 1;
        lVar29 = 8;
        do {
          pbVar33 = pbVar33 + 1;
          bVar10 = *pbVar33;
          iVar15 = 1;
          uVar30 = (uint)bVar10;
          iVar24 = (int)uVar34;
          if (bVar10 < 0x4a) {
            if (uVar30 == 0x45 || bVar10 < 0x45) {
              if (uVar30 - 0x42 < 2) {
LAB_00120db8:
                *(int *)((long)puVar18 + lVar29) =
                     (int)*(undefined8 *)(lVar7 + (ulong)(uVar17 + iVar24) * 8);
LAB_00120dc4:
                iVar15 = 1;
              }
              else if (uVar30 == 0x44) {
                *(undefined8 *)((long)puVar18 + lVar29) =
                     *(undefined8 *)(lVar7 + (ulong)(uVar17 + iVar24) * 8);
                goto LAB_00120e5c;
              }
            }
            else if (bVar10 == 0x46) {
              iVar15 = 1;
              *(undefined4 *)((long)puVar18 + lVar29) =
                   *(undefined4 *)(lVar7 + (ulong)(uVar17 + iVar24) * 8);
            }
            else if (bVar10 == 0x49) goto LAB_00120db8;
          }
          else if (bVar10 < 0x53) {
            if (uVar30 == 0x4a) {
              *(undefined8 *)((long)puVar18 + lVar29) =
                   *(undefined8 *)(lVar7 + (ulong)(uVar17 + iVar24) * 8);
LAB_00120e5c:
              iVar15 = 2;
            }
            else if (uVar30 == 0x4c) {
              *(undefined8 *)((long)puVar18 + lVar29) =
                   *(undefined8 *)(lVar7 + (ulong)(uVar17 + iVar24) * 8);
              goto LAB_00120dc4;
            }
          }
          else if ((uVar30 == 0x5a) || (uVar30 == 0x53)) goto LAB_00120db8;
          uVar17 = iVar15 + uVar17;
          lVar29 = lVar29 + 8;
        } while (uVar17 < uVar11 >> 8);
        goto joined_r0x00121154;
      }
      if (bVar9 < 0x4a) goto LAB_001204fc;
LAB_0011e340:
      if (bVar9 < 0x53) {
        if (bVar9 == 0x4a) {
          local_d0 = (**(code **)(*param_1 + 0x1b0))
                               (param_1,lVar22,*(undefined8 *)(lVar36 + 0x10),puVar18 + 1);
          local_e8 = local_d0 >> 0x20;
        }
        else {
          if (bVar9 != 0x4c) goto LAB_0012240c;
          local_d0 = (**(code **)(*param_1 + 0x120))
                               (param_1,lVar22,*(undefined8 *)(lVar36 + 0x10),puVar18 + 1);
          local_e8 = local_d0 >> 0x20;
          if ((local_d0 != 0) && ((char)puVar32[3] != -99)) {
            (**(code **)(*param_1 + 0xb8))(param_1,local_d0);
          }
        }
joined_r0x001223ac:
        if (puVar18 == local_a0) goto LAB_00122420;
      }
      else {
        if (bVar9 == 0x53) {
          sVar14 = (**(code **)(*param_1 + 0x180))
                             (param_1,lVar22,*(undefined8 *)(lVar36 + 0x10),puVar18 + 1);
          uVar17 = (uint)sVar14;
joined_r0x001223ac:
          local_d0 = (ulong)uVar17;
          goto joined_r0x001223ac;
        }
        if (bVar9 == 0x56) {
          (**(code **)(*param_1 + 0x1f8))(param_1,lVar22,*(undefined8 *)(lVar36 + 0x10),puVar18 + 1)
          ;
        }
        else if (bVar9 == 0x5a) {
          uVar17 = (**(code **)(*param_1 + 0x138))
                             (param_1,lVar22,*(undefined8 *)(lVar36 + 0x10),puVar18 + 1);
          uVar17 = uVar17 & 0xff;
          goto joined_r0x001223ac;
        }
LAB_0012240c:
        if (puVar18 == local_a0) goto LAB_00122420;
      }
LAB_00122418:
      free(puVar18);
    }
LAB_00122420:
    cVar13 = (**(code **)(*param_1 + 0x720))(param_1);
    if (cVar13 == '\0') {
      puVar32 = puVar32 + 3;
      goto LAB_0011c618;
    }
    break;
  case 0xbc:
    if (*(int *)(lVar7 + ((ulong)(uVar11 >> 5) & 0x7f8)) != 0) goto LAB_0011ec08;
    puVar32 = puVar32 + 2;
    goto LAB_0011c618;
  case 0xbd:
    uVar34 = (ulong)(uVar11 >> 8) & 0xf;
    uVar23 = puVar32[1];
    if (*(char *)(lVar8 + uVar34) != '\0') {
      (**(code **)(*param_1 + 0xb8))(param_1,*(undefined8 *)(lVar7 + uVar34 * 8));
    }
    uVar35 = (ulong)((int)(short)uVar23 & (uint)*(undefined8 *)(lVar7 + (ulong)(uVar11 >> 0xc) * 8))
    ;
LAB_0011fc6c:
    *(ulong *)(lVar7 + uVar34 * 8) = uVar35;
    *(undefined1 *)(lVar8 + uVar34) = 0;
LAB_0011fc74:
    puVar32 = puVar32 + 2;
    goto LAB_0011c618;
  case 0xbe:
    uVar34 = (ulong)(uVar11 >> 8) & 0xf;
    if (*(char *)(lVar8 + uVar34) != '\0') {
      (**(code **)(*param_1 + 0xb8))(param_1,*(undefined8 *)(lVar7 + uVar34 * 8));
    }
    *(ulong *)(lVar7 + uVar34 * 8) =
         (ulong)((uint)*(undefined8 *)(lVar7 + (ulong)(uVar11 >> 0xc) * 8) |
                (uint)*(undefined8 *)(lVar7 + uVar34 * 8));
    goto LAB_0011ff60;
  case 0xc0:
    lVar22 = *(long *)(lVar7 + (ulong)(puVar32[1] >> 8) * 8);
    if (lVar22 != 0) {
      lVar36 = *(long *)(lVar7 + ((ulong)puVar32[1] & 0xff) * 8);
      if ((lVar36 == -0x8000000000000000) && (lVar22 == -1)) goto LAB_0011f96c;
      lVar29 = 0;
      if (lVar22 != 0) {
        lVar29 = lVar36 / lVar22;
      }
      lVar36 = lVar36 - lVar29 * lVar22;
      uVar34 = (ulong)(uVar11 >> 8);
      cVar13 = *(char *)(lVar8 + uVar34);
      goto joined_r0x00120bf0;
    }
    goto LAB_00120130;
  case 0xc1:
    uVar34 = (ulong)(uVar11 >> 8);
    uVar11 = puVar32[1];
    if (*(char *)(lVar8 + uVar34) != '\0') {
      (**(code **)(*param_1 + 0xb8))(param_1,*(undefined8 *)(lVar7 + uVar34 * 8));
    }
    *(ulong *)(lVar7 + uVar34 * 8) =
         (ulong)((uint)*(undefined8 *)(lVar7 + (ulong)(uVar11 >> 8) * 8) |
                (uint)*(undefined8 *)(lVar7 + (ulong)(uVar11 & 0xff) * 8));
    goto LAB_0011c610;
  case 0xc2:
    puVar19 = (undefined2 *)(*(code *)*param_3)(param_1,puVar32[1],1);
    if ((puVar19 != (undefined2 *)0x0) &&
       (lVar22 = (*(code *)param_3[3])(param_1,*puVar19), lVar22 != 0)) {
      uVar34 = (ulong)(uVar11 >> 8);
      if (*(char *)(lVar8 + uVar34) != '\0') {
                    /* try { // try from 0011d704 to 0011d723 has its CatchHandler @ 00122df8 */
        (**(code **)(*param_1 + 0xb8))(param_1,*(undefined8 *)(lVar7 + uVar34 * 8));
      }
      uVar35 = (**(code **)(*param_1 + 0x490))(param_1,lVar22,*(undefined8 *)(puVar19 + 4));
      *(ulong *)(lVar7 + uVar34 * 8) = uVar35 & 0xff;
      *(undefined1 *)(lVar8 + uVar34) = 0;
                    /* try { // try from 0011d738 to 0011d743 has its CatchHandler @ 00122cd0 */
      (**(code **)(*param_1 + 0xb8))(param_1,lVar22);
      goto LAB_0011fc74;
    }
    break;
  case 0xc3:
    iVar15 = (int)*(undefined8 *)(lVar7 + (ulong)(puVar32[1] >> 8) * 8);
    if (iVar15 != 0) {
      uVar17 = 0x80000000;
      iVar24 = (int)*(undefined8 *)(lVar7 + ((ulong)puVar32[1] & 0xff) * 8);
      if (((iVar24 != -0x80000000) || (iVar15 != -1)) && (uVar17 = 0, iVar15 != 0)) {
        uVar17 = iVar24 / iVar15;
      }
      goto LAB_00120cd0;
    }
    goto LAB_00120130;
  case 0xc4:
    fVar37 = *(float *)(lVar7 + ((ulong)(uVar11 >> 9) & 0x78));
    if (2.1474836e+09 <= fVar37) goto LAB_0011fea4;
    if (fVar37 <= -2.1474836e+09) goto LAB_001203c0;
    if (NAN(fVar37)) goto LAB_00122b30;
    uVar35 = (ulong)(uint)(int)fVar37;
    uVar34 = (ulong)(uVar11 >> 8) & 0xf;
    cVar13 = *(char *)(lVar8 + uVar34);
joined_r0x0011de04:
    if (cVar13 != '\0') {
      (**(code **)(*param_1 + 0xb8))(param_1,*(undefined8 *)(lVar7 + uVar34 * 8));
    }
    *(ulong *)(lVar7 + uVar34 * 8) = uVar35;
LAB_0011ffd4:
    puVar32 = puVar32 + 1;
    *(undefined1 *)(lVar8 + uVar34) = 0;
    goto LAB_0011c618;
  case 0xc5:
    uVar34 = (ulong)(uVar11 >> 8) & 0xf;
    if (*(char *)(lVar8 + uVar34) != '\0') {
      (**(code **)(*param_1 + 0xb8))(param_1,*(undefined8 *)(lVar7 + uVar34 * 8));
    }
    uVar35 = -*(long *)(lVar7 + (ulong)(uVar11 >> 0xc) * 8);
    goto LAB_0011ff5c;
  case 0xc6:
    lVar22 = *(long *)(lVar7 + ((ulong)puVar32[1] & 0xff) * 8);
    if (lVar22 == 0) goto LAB_001200d0;
    local_b8[0] = (undefined1)*(undefined8 *)(lVar7 + ((ulong)(uVar11 >> 5) & 0x7f8));
    (**(code **)(*param_1 + 0x680))
              (param_1,lVar22,*(undefined8 *)(lVar7 + (ulong)(puVar32[1] >> 8) * 8),1,local_b8);
    cVar13 = (**(code **)(*param_1 + 0x720))(param_1);
    if (cVar13 == '\0') {
      puVar32 = puVar32 + 2;
      goto LAB_0011c618;
    }
    break;
  case 200:
    uVar34 = (ulong)(uVar11 >> 8);
    uVar11 = puVar32[1];
    if (*(char *)(lVar8 + uVar34) != '\0') {
      (**(code **)(*param_1 + 0xb8))(param_1,*(undefined8 *)(lVar7 + uVar34 * 8));
    }
    *(double *)(lVar7 + uVar34 * 8) =
         *(double *)(lVar7 + (ulong)(uVar11 & 0xff) * 8) *
         *(double *)(lVar7 + (ulong)(uVar11 >> 8) * 8);
    goto LAB_0011c610;
  case 0xc9:
    uVar34 = (ulong)(uVar11 >> 8);
    uVar11 = puVar32[1];
    if (*(char *)(lVar8 + uVar34) != '\0') {
      (**(code **)(*param_1 + 0xb8))(param_1,*(undefined8 *)(lVar7 + uVar34 * 8));
    }
    *(ulong *)(lVar7 + uVar34 * 8) =
         *(ulong *)(lVar7 + (ulong)(uVar11 >> 8) * 8) ^
         *(ulong *)(lVar7 + (ulong)(uVar11 & 0xff) * 8);
    goto LAB_0011c610;
  case 0xca:
    local_c8 = 0;
    uVar35 = (ulong)puVar32[2] & 0xf;
    lVar22 = *(long *)(lVar7 + uVar35 * 8);
    uVar34 = (ulong)puVar32[2];
    if (lVar22 != 0) goto LAB_0011e930;
    goto LAB_0011ee68;
  case 0xcb:
    iVar15 = *(int *)(lVar7 + ((ulong)(uVar11 >> 9) & 0x78));
    if (iVar15 < 0) {
      FUN_0011bebc(param_1,iVar15);
    }
    else {
      lVar22 = (*(code *)param_3[2])(param_1,puVar32[1]);
      if (lVar22 != 0) {
        bVar9 = *(byte *)(lVar22 + 1);
        if (bVar9 < 0x4a) {
          if (bVar9 < 0x44) {
            if (bVar9 == 0x42) {
              puVar18 = (undefined8 *)(*param_1 + 0x580);
            }
            else {
              if (bVar9 != 0x43) goto code_r0x001228f4;
              puVar18 = (undefined8 *)(*param_1 + 0x588);
            }
          }
          else if (bVar9 == 0x44) {
            puVar18 = (undefined8 *)(*param_1 + 0x5b0);
          }
          else if (bVar9 == 0x46) {
            puVar18 = (undefined8 *)(*param_1 + 0x5a8);
          }
          else {
            if (bVar9 != 0x49) goto code_r0x001228f4;
            puVar18 = (undefined8 *)(*param_1 + 0x598);
          }
LAB_001228c8:
          lVar22 = (*(code *)*puVar18)(param_1,iVar15);
        }
        else {
          if (0x52 < bVar9) {
            if (bVar9 == 0x53) {
              puVar18 = (undefined8 *)(*param_1 + 0x590);
            }
            else {
              if (bVar9 == 0x5b) goto LAB_001222c8;
              if (bVar9 != 0x5a) goto code_r0x001228f4;
              puVar18 = (undefined8 *)(*param_1 + 0x578);
            }
            goto LAB_001228c8;
          }
          if (bVar9 == 0x4a) {
            puVar18 = (undefined8 *)(*param_1 + 0x5a0);
            goto LAB_001228c8;
          }
          if (bVar9 != 0x4c) {
code_r0x001228f4:
            FUN_0011bf50(param_1,"Can\'t new array");
            break;
          }
LAB_001222c8:
          lVar36 = (*(code *)param_3[4])(param_1);
          if (lVar36 == 0) break;
                    /* try { // try from 001222e4 to 001222f7 has its CatchHandler @ 00122bf0 */
          lVar22 = (**(code **)(*param_1 + 0x560))(param_1,iVar15,lVar36,0);
                    /* try { // try from 00122304 to 0012230f has its CatchHandler @ 00122bec */
          (**(code **)(*param_1 + 0xb8))(param_1,lVar36);
        }
        if (lVar22 != 0) {
          uVar34 = (ulong)(uVar11 >> 8) & 0xf;
          cVar13 = *(char *)(lVar8 + uVar34);
          goto joined_r0x0011f948;
        }
      }
    }
    break;
  case 0xcc:
    lVar22 = (*(code *)param_3[3])(param_1,puVar32[1]);
    goto joined_r0x0011e638;
  case 0xcd:
    uVar23 = puVar32[1];
    uVar34 = (ulong)puVar32[2];
LAB_0011f6c0:
    uVar17 = uVar11 >> 8 & 0xf;
    lVar36 = 0xc;
    local_c8 = 0;
    lVar22 = (*(code *)param_3[2])(param_1,uVar23);
    if (lVar22 == 0) goto LAB_001200d0;
    goto LAB_0011f6e0;
  case 0xce:
    uVar34 = (ulong)(uVar11 >> 8) & 0xf;
    if (*(char *)(lVar8 + uVar34) != '\0') {
      (**(code **)(*param_1 + 0xb8))(param_1,*(undefined8 *)(lVar7 + uVar34 * 8));
    }
    *(ulong *)(lVar7 + uVar34 * 8) =
         (ulong)((uint)*(undefined8 *)(lVar7 + uVar34 * 8) &
                (uint)*(undefined8 *)(lVar7 + (ulong)(uVar11 >> 0xc) * 8));
    goto LAB_0011ff60;
  case 0xcf:
    uVar34 = (ulong)(uVar11 >> 8);
    uVar11 = puVar32[1];
    if (*(char *)(lVar8 + uVar34) != '\0') {
      (**(code **)(*param_1 + 0xb8))(param_1,*(undefined8 *)(lVar7 + uVar34 * 8));
    }
    *(double *)(lVar7 + uVar34 * 8) =
         *(double *)(lVar7 + (ulong)(uVar11 & 0xff) * 8) +
         *(double *)(lVar7 + (ulong)(uVar11 >> 8) * 8);
    goto LAB_0011c610;
  case 0xd0:
    uVar34 = (ulong)(uVar11 >> 8);
    uVar11 = puVar32[1];
    if (*(char *)(lVar8 + uVar34) != '\0') {
      (**(code **)(*param_1 + 0xb8))(param_1,*(undefined8 *)(lVar7 + uVar34 * 8));
    }
    *(ulong *)(lVar7 + uVar34 * 8) =
         (ulong)(uint)((int)*(undefined8 *)(lVar7 + (ulong)(uVar11 & 0xff) * 8) -
                      (int)*(undefined8 *)(lVar7 + (ulong)(uVar11 >> 8) * 8));
    goto LAB_0011c610;
  case 0xd1:
    uVar34 = (ulong)(uVar11 >> 8) & 0xf;
    if (*(char *)(lVar8 + uVar34) != '\0') {
      (**(code **)(*param_1 + 0xb8))(param_1,*(undefined8 *)(lVar7 + uVar34 * 8));
    }
    *(float *)(lVar7 + uVar34 * 8) =
         *(float *)(lVar7 + uVar34 * 8) - *(float *)(lVar7 + (ulong)(uVar11 >> 0xc) * 8);
    goto LAB_0011ff60;
  case 0xd3:
    local_d0 = (ulong)*(uint *)(lVar7 + ((ulong)(uVar11 >> 5) & 0x7f8));
    goto LAB_00122ba4;
  case 0xd4:
    uVar35 = (ulong)(uVar11 >> 9) & 0x78;
    lVar22 = *(long *)(lVar7 + uVar35);
    if (lVar22 == 0) goto LAB_0011fe08;
    lVar36 = (*(code *)*param_3)(param_1,puVar32[1],0);
    if (lVar36 != 0) {
      uVar35 = (ulong)(uVar11 >> 8) & 0xf;
      uVar34 = (**(code **)(*param_1 + 0x300))(param_1,lVar22,*(undefined8 *)(lVar36 + 8));
      if (*(char *)(lVar8 + uVar35) != '\0') {
        (**(code **)(*param_1 + 0xb8))(param_1,*(undefined8 *)(lVar7 + uVar35 * 8));
      }
      *(ulong *)(lVar7 + uVar35 * 8) = uVar34 & 0xff;
      puVar32 = puVar32 + 2;
      goto LAB_0011e85c;
    }
    break;
  case 0xd5:
    uVar34 = FUN_0011c3c0(param_1,*(undefined8 *)(lVar7 + ((ulong)(uVar11 >> 5) & 0x7f8)),
                          puVar32 + *(int *)(puVar32 + 1));
    if ((uVar34 & 1) != 0) {
      puVar32 = puVar32 + 3;
      goto LAB_0011c618;
    }
    break;
  case 0xd6:
    uVar34 = (ulong)(uVar11 >> 8);
    uVar11 = puVar32[1];
    if (*(char *)(lVar8 + uVar34) != '\0') {
      (**(code **)(*param_1 + 0xb8))(param_1,*(undefined8 *)(lVar7 + uVar34 * 8));
    }
    *(long *)(lVar7 + uVar34 * 8) =
         *(long *)(lVar7 + (ulong)(uVar11 & 0xff) * 8) <<
         (*(ulong *)(lVar7 + (ulong)(uVar11 >> 8) * 8) & 0x3f);
    goto LAB_0011c610;
  case 0xd7:
    goto LAB_00122ba4;
  case 0xd8:
    if (*(long *)(lVar7 + ((ulong)(uVar11 >> 5) & 0x7f8)) == 0) goto LAB_001200d0;
    iVar15 = (**(code **)(*param_1 + 0x6c8))(param_1);
    if (iVar15 == 0) {
      puVar32 = puVar32 + 1;
      goto LAB_0011c618;
    }
    break;
  case 0xd9:
    uVar34 = (ulong)(uVar11 >> 8) & 0xf;
    if (*(char *)(lVar8 + uVar34) != '\0') {
      (**(code **)(*param_1 + 0xb8))(param_1,*(undefined8 *)(lVar7 + uVar34 * 8));
    }
    uVar35 = (ulong)~(uint)*(undefined8 *)(lVar7 + (ulong)(uVar11 >> 0xc) * 8);
    goto LAB_0011ff5c;
  case 0xda:
    uVar34 = (ulong)(uVar11 >> 8);
    if (*(char *)(lVar8 + uVar34) != '\0') {
      (**(code **)(*param_1 + 0xb8))(param_1,*(undefined8 *)(lVar7 + uVar34 * 8));
    }
    puVar1 = (undefined4 *)(lVar7 + uVar34 * 8);
    *puVar1 = (int)local_d0;
    puVar1[1] = (int)local_e8;
    goto LAB_0011ff60;
  case 0xdb:
    uVar35 = (ulong)(uVar11 >> 8);
    cVar13 = *(char *)(lVar8 + uVar35);
    lVar22 = *(long *)(lVar7 + ((ulong)puVar32[1] & 0xff) * 8);
    lVar36 = *(long *)(lVar7 + (ulong)(puVar32[1] >> 8) * 8);
    uVar34 = 0xffffffff;
    if (lVar36 <= lVar22) {
      uVar34 = (ulong)(lVar36 < lVar22);
    }
    uVar21 = 0;
    if (lVar22 != lVar36) {
      uVar21 = uVar34;
    }
joined_r0x0011e474:
    if (cVar13 != '\0') {
      (**(code **)(*param_1 + 0xb8))(param_1,*(undefined8 *)(lVar7 + uVar35 * 8));
    }
    *(ulong *)(lVar7 + uVar35 * 8) = uVar21;
LAB_0011ec40:
    puVar32 = puVar32 + 2;
    *(undefined1 *)(lVar8 + uVar35) = 0;
    goto LAB_0011c618;
  case 0xdd:
    uVar34 = (ulong)(uVar11 >> 8) & 0xf;
    if (*(char *)(lVar8 + uVar34) != '\0') {
      (**(code **)(*param_1 + 0xb8))(param_1,*(undefined8 *)(lVar7 + uVar34 * 8));
    }
    *(float *)(lVar7 + uVar34 * 8) =
         *(float *)(lVar7 + uVar34 * 8) + *(float *)(lVar7 + (ulong)(uVar11 >> 0xc) * 8);
    goto LAB_0011ff60;
  case 0xde:
    if (*(int *)(lVar7 + ((ulong)(uVar11 >> 9) & 0x78)) <
        (int)*(undefined8 *)(lVar7 + ((ulong)(uVar11 >> 8) & 0xf) * 8)) {
LAB_0011ec08:
      puVar32 = puVar32 + (short)puVar32[1];
    }
    else {
      puVar32 = puVar32 + 2;
    }
    goto LAB_0011c618;
  case 0xdf:
    uVar34 = (ulong)(uVar11 >> 8) & 0xf;
    if (*(char *)(lVar8 + uVar34) != '\0') {
      (**(code **)(*param_1 + 0xb8))(param_1,*(undefined8 *)(lVar7 + uVar34 * 8));
    }
    fVar37 = (float)(int)*(undefined8 *)(lVar7 + (ulong)(uVar11 >> 0xc) * 8);
LAB_0011f250:
    *(float *)(lVar7 + uVar34 * 8) = fVar37;
    goto LAB_0011ff60;
  case 0xe2:
    uVar34 = (ulong)(uVar11 >> 8) & 0xf;
    if (*(char *)(lVar8 + uVar34) != '\0') {
      (**(code **)(*param_1 + 0xb8))(param_1,*(undefined8 *)(lVar7 + uVar34 * 8));
    }
    dVar38 = fmod(*(double *)(lVar7 + uVar34 * 8),*(double *)(lVar7 + (ulong)(uVar11 >> 0xc) * 8));
    *(double *)(lVar7 + uVar34 * 8) = dVar38;
LAB_00120124:
    puVar32 = puVar32 + 1;
    *(undefined1 *)(lVar8 + uVar34) = 0;
    goto LAB_0011c618;
  case 0xe3:
    uVar35 = (ulong)puVar32[1];
    lVar22 = *(long *)(lVar7 + (uVar35 & 0xff) * 8);
    if (lVar22 == 0) goto LAB_0011fe08;
    uVar34 = *(ulong *)(lVar7 + (ulong)(puVar32[1] >> 8) * 8);
    uVar17 = (**(code **)(*param_1 + 0x558))(param_1,lVar22);
    lVar36 = *param_1;
    if ((uint)uVar34 < uVar17) {
      uVar35 = (ulong)(uVar11 >> 8);
      lVar36 = (**(code **)(lVar36 + 0x6f0))(param_1,lVar22,0);
      uVar20 = *(undefined8 *)(lVar36 + (uVar34 & 0xffffffff) * 8);
      (**(code **)(*param_1 + 0x6f8))(param_1,lVar22,lVar36,2);
      if (*(char *)(lVar8 + uVar35) != '\0') {
        (**(code **)(*param_1 + 0xb8))(param_1,*(undefined8 *)(lVar7 + uVar35 * 8));
      }
      *(undefined8 *)(lVar7 + uVar35 * 8) = uVar20;
      *(undefined1 *)(lVar8 + uVar35) = 0;
      cVar13 = (**(code **)(*param_1 + 0x720))(param_1);
      goto joined_r0x0011d3f0;
    }
LAB_0011ead0:
    uVar16 = (**(code **)(lVar36 + 0x558))(param_1,lVar22);
    FUN_0011bda8(param_1,uVar16,uVar34 & 0xffffffff);
    break;
  case 0xe4:
    uVar34 = (ulong)(uVar11 >> 8) & 0xf;
    if (*(char *)(lVar8 + uVar34) != '\0') {
      (**(code **)(*param_1 + 0xb8))(param_1,*(undefined8 *)(lVar7 + uVar34 * 8));
    }
    *(ulong *)(lVar7 + uVar34 * 8) =
         (ulong)(uint)((int)*(undefined8 *)(lVar7 + uVar34 * 8) <<
                      (ulong)((uint)*(undefined8 *)(lVar7 + (ulong)(uVar11 >> 0xc) * 8) & 0x1f));
    goto LAB_0011ff60;
  case 0xe5:
    lVar22 = (*(code *)param_3[5])(param_1,puVar32[1]);
joined_r0x0011e638:
    if (lVar22 == 0) break;
    uVar34 = (ulong)(uVar11 >> 8);
    cVar13 = *(char *)(lVar8 + uVar34);
    goto joined_r0x0011f948;
  case 0xe6:
    uVar34 = (ulong)(uVar11 >> 8) & 0xf;
    if (*(char *)(lVar8 + uVar34) != '\0') {
      (**(code **)(*param_1 + 0xb8))(param_1,*(undefined8 *)(lVar7 + uVar34 * 8));
    }
    *(double *)(lVar7 + uVar34 * 8) =
         *(double *)(lVar7 + uVar34 * 8) * *(double *)(lVar7 + (ulong)(uVar11 >> 0xc) * 8);
    goto LAB_0011ff60;
  case 0xe7:
    uVar34 = (ulong)(uVar11 >> 8);
    uVar11 = puVar32[1];
    if (*(char *)(lVar8 + uVar34) != '\0') {
      (**(code **)(*param_1 + 0xb8))(param_1,*(undefined8 *)(lVar7 + uVar34 * 8));
    }
    *(ulong *)(lVar7 + uVar34 * 8) =
         (ulong)(uint)((int)*(undefined8 *)(lVar7 + ((ulong)uVar11 & 0xff) * 8) <<
                      (ulong)((byte)(uVar11 >> 8) & 0x1f));
    goto LAB_0011c610;
  case 0xe8:
    uVar34 = (ulong)(uVar11 >> 8) & 0xf;
    if (*(char *)(lVar8 + uVar34) != '\0') {
      (**(code **)(*param_1 + 0xb8))(param_1,*(undefined8 *)(lVar7 + uVar34 * 8));
    }
    uVar35 = (ulong)(uint)((int)((uint)uVar11 << 0x10) >> 0x1c);
    goto LAB_0011ff5c;
  case 0xe9:
    uVar34 = (ulong)(uVar11 >> 8);
    uVar11 = puVar32[1];
    if (*(char *)(lVar8 + uVar34) != '\0') {
      (**(code **)(*param_1 + 0xb8))(param_1,*(undefined8 *)(lVar7 + uVar34 * 8));
    }
    *(ulong *)(lVar7 + uVar34 * 8) =
         *(ulong *)(lVar7 + (ulong)(uVar11 & 0xff) * 8) >>
         (*(ulong *)(lVar7 + (ulong)(uVar11 >> 8) * 8) & 0x3f);
    goto LAB_0011c610;
  case 0xea:
    uVar34 = (ulong)(uVar11 >> 8);
    uVar11 = puVar32[1];
    if (*(char *)(lVar8 + uVar34) != '\0') {
      (**(code **)(*param_1 + 0xb8))(param_1,*(undefined8 *)(lVar7 + uVar34 * 8));
    }
    *(undefined8 *)(lVar7 + uVar34 * 8) = *(undefined8 *)(lVar7 + (ulong)uVar11 * 8);
LAB_0011c610:
    *(undefined1 *)(lVar8 + uVar34) = 0;
    puVar32 = puVar32 + 2;
    goto LAB_0011c618;
  case 0xeb:
    uVar34 = (ulong)(uVar11 >> 8) & 0xf;
    if (*(char *)(lVar8 + uVar34) != '\0') {
      (**(code **)(*param_1 + 0xb8))(param_1,*(undefined8 *)(lVar7 + uVar34 * 8));
    }
    *(double *)(lVar7 + uVar34 * 8) =
         (double)(int)*(undefined8 *)(lVar7 + (ulong)(uVar11 >> 0xc) * 8);
    goto LAB_0011ff60;
  case 0xec:
    uVar34 = (ulong)(uVar11 >> 8) & 0xf;
    if (*(char *)(lVar8 + uVar34) != '\0') {
      (**(code **)(*param_1 + 0xb8))(param_1,*(undefined8 *)(lVar7 + uVar34 * 8));
    }
    uVar35 = (ulong)(uint)(int)(char)*(undefined8 *)(lVar7 + (ulong)(uVar11 >> 0xc) * 8);
LAB_0011ff5c:
    *(ulong *)(lVar7 + uVar34 * 8) = uVar35;
    goto LAB_0011ff60;
  case 0xed:
    uVar34 = (ulong)(uVar11 >> 8) & 0xf;
    uVar20 = (**(code **)(*param_1 + 200))
                       (param_1,*(undefined8 *)(lVar7 + ((ulong)(uVar11 >> 9) & 0x78)));
    if (*(char *)(lVar8 + uVar34) != '\0') {
      (**(code **)(*param_1 + 0xb8))(param_1,*(undefined8 *)(lVar7 + uVar34 * 8));
    }
    puVar32 = puVar32 + 1;
    *(undefined8 *)(lVar7 + uVar34 * 8) = uVar20;
    goto LAB_0011f02c;
  case 0xee:
    uVar35 = (ulong)(uVar11 >> 9) & 0x78;
    lVar22 = *(long *)(lVar7 + uVar35);
    if (lVar22 == 0) goto LAB_0011fe08;
    lVar36 = (*(code *)*param_3)(param_1,puVar32[1],0);
    if (lVar36 == 0) break;
    uVar34 = (ulong)(uVar11 >> 8) & 0xf;
    lVar22 = (**(code **)(*param_1 + 0x2f8))(param_1,lVar22,*(undefined8 *)(lVar36 + 8));
    cVar13 = *(char *)(lVar8 + uVar34);
joined_r0x0011f948:
    if (cVar13 != '\0') {
      (**(code **)(*param_1 + 0xb8))(param_1,*(undefined8 *)(lVar7 + uVar34 * 8));
    }
    *(long *)(lVar7 + uVar34 * 8) = lVar22;
    puVar32 = puVar32 + 2;
LAB_0011f02c:
    *(undefined1 *)(lVar8 + uVar34) = 1;
    goto LAB_0011c618;
  case 0xef:
    uVar35 = (ulong)puVar32[2];
    local_c8 = 1;
    lVar22 = *(long *)(lVar7 + uVar35 * 8);
    uVar34 = uVar35;
    if (lVar22 != 0) goto LAB_0011f890;
LAB_0011fe08:
    FUN_0011bf6c(uVar35,param_1,0);
    break;
  case 0xf0:
    uVar34 = (ulong)puVar32[1];
    lVar22 = (**(code **)(*param_1 + 200))(param_1,*(undefined8 *)(lVar7 + (ulong)puVar32[2] * 8));
    cVar13 = *(char *)(lVar8 + uVar34);
joined_r0x0011f008:
    if (cVar13 != '\0') {
      (**(code **)(*param_1 + 0xb8))(param_1,*(undefined8 *)(lVar7 + uVar34 * 8));
    }
    *(long *)(lVar7 + uVar34 * 8) = lVar22;
    puVar32 = puVar32 + 3;
    goto LAB_0011f02c;
  case 0xf1:
    lVar22 = *(long *)(lVar7 + (ulong)(puVar32[1] >> 8) * 8);
    if (lVar22 != 0) {
      lVar36 = -0x8000000000000000;
      lVar29 = *(long *)(lVar7 + ((ulong)puVar32[1] & 0xff) * 8);
      if ((lVar29 == -0x8000000000000000) && (lVar22 == -1)) {
        uVar34 = (ulong)(uVar11 >> 8);
        cVar13 = *(char *)(lVar8 + uVar34);
      }
      else {
        lVar36 = 0;
        if (lVar22 != 0) {
          lVar36 = lVar29 / lVar22;
        }
        uVar34 = (ulong)(uVar11 >> 8);
        cVar13 = *(char *)(lVar8 + uVar34);
      }
      goto joined_r0x00120bf0;
    }
    goto LAB_00120130;
  case 0xf2:
    uVar35 = (ulong)puVar32[2];
    local_c8 = 1;
    lVar22 = *(long *)(lVar7 + uVar35 * 8);
    uVar34 = uVar35;
    if (lVar22 != 0) goto LAB_0011e2d4;
LAB_0011ee68:
    FUN_0011bf6c(uVar35,param_1,0);
    break;
  case 0xfa:
    uVar34 = (ulong)(uVar11 >> 8);
    uVar35 = (ulong)*(uint *)(puVar32 + 1);
    cVar13 = *(char *)(lVar8 + uVar34);
joined_r0x0011c9a0:
    if (cVar13 != '\0') {
      (**(code **)(*param_1 + 0xb8))(param_1,*(undefined8 *)(lVar7 + uVar34 * 8));
    }
    *(ulong *)(lVar7 + uVar34 * 8) = uVar35;
    puVar32 = puVar32 + 3;
    *(undefined1 *)(lVar8 + uVar34) = 0;
    goto LAB_0011c618;
  case 0xfb:
    puVar19 = (undefined2 *)(*(code *)*param_3)(param_1,puVar32[1],1);
    if ((puVar19 != (undefined2 *)0x0) &&
       (lVar22 = (*(code *)param_3[3])(param_1,*puVar19), lVar22 != 0)) {
      if (*(char *)(puVar19 + 1) == 'D') {
                    /* try { // try from 00121df0 to 00121dfb has its CatchHandler @ 00122c30 */
        (**(code **)(*param_1 + 0x510))
                  (*(undefined8 *)(lVar7 + (ulong)(uVar11 >> 8) * 8),param_1,lVar22,
                   *(undefined8 *)(puVar19 + 4));
      }
      else if (*(char *)(puVar19 + 1) == 'J') {
                    /* try { // try from 0011f18c to 0011f197 has its CatchHandler @ 00122c30 */
        (**(code **)(*param_1 + 0x500))
                  (param_1,lVar22,*(undefined8 *)(puVar19 + 4),
                   *(undefined8 *)(lVar7 + (ulong)(uVar11 >> 8) * 8));
      }
                    /* try { // try from 00121e04 to 00121e0f has its CatchHandler @ 00122d08 */
      (**(code **)(*param_1 + 0xb8))(param_1,lVar22);
      goto LAB_00121e34;
    }
    break;
  case 0xfc:
    uVar34 = (ulong)(uVar11 >> 8) & 0xf;
    if (*(char *)(lVar8 + uVar34) != '\0') {
      (**(code **)(*param_1 + 0xb8))(param_1,*(undefined8 *)(lVar7 + uVar34 * 8));
    }
    *(ulong *)(lVar7 + uVar34 * 8) =
         (ulong)((uint)*(undefined8 *)(lVar7 + uVar34 * 8) >>
                (ulong)((uint)*(undefined8 *)(lVar7 + (ulong)(uVar11 >> 0xc) * 8) & 0x1f));
    goto LAB_0011ff60;
  case 0xfd:
    puVar19 = (undefined2 *)(*(code *)*param_3)(param_1,puVar32[1],1);
    if ((puVar19 != (undefined2 *)0x0) &&
       (lVar22 = (*(code *)param_3[3])(param_1,*puVar19), lVar22 != 0)) {
      uVar34 = (ulong)(uVar11 >> 8);
      if (*(char *)(puVar19 + 1) == 'J') {
        if (*(char *)(lVar8 + uVar34) != '\0') {
                    /* try { // try from 0011f854 to 0011f873 has its CatchHandler @ 00122e18 */
          (**(code **)(*param_1 + 0xb8))(param_1,*(undefined8 *)(lVar7 + uVar34 * 8));
        }
        uVar20 = (**(code **)(*param_1 + 0x4b8))(param_1,lVar22,*(undefined8 *)(puVar19 + 4));
        *(undefined8 *)(lVar7 + uVar34 * 8) = uVar20;
      }
      else {
        if (*(char *)(lVar8 + uVar34) != '\0') {
                    /* try { // try from 00121b94 to 00121bb3 has its CatchHandler @ 00122e18 */
          (**(code **)(*param_1 + 0xb8))(param_1,*(undefined8 *)(lVar7 + uVar34 * 8));
        }
        uVar20 = (**(code **)(*param_1 + 0x4c8))(param_1,lVar22,*(undefined8 *)(puVar19 + 4));
        *(undefined8 *)(lVar7 + uVar34 * 8) = uVar20;
      }
      *(undefined1 *)(lVar8 + uVar34) = 0;
                    /* try { // try from 00121bc4 to 00121bcf has its CatchHandler @ 00122d00 */
      (**(code **)(*param_1 + 0xb8))(param_1,lVar22);
      goto LAB_00121e34;
    }
    break;
  case 0xfe:
    uVar23 = puVar32[1];
    if (uVar23 != 0) {
      iVar15 = *(int *)(lVar7 + ((ulong)(uVar11 >> 9) & 0x78));
      if ((uVar23 != 0xffff) || (uVar17 = 0x80000000, iVar15 != -0x80000000)) {
        uVar17 = 0;
        if ((short)uVar23 != 0) {
          uVar17 = iVar15 / (int)(short)uVar23;
        }
      }
      uVar34 = (ulong)(uVar11 >> 8) & 0xf;
      cVar13 = *(char *)(lVar8 + uVar34);
      goto joined_r0x0011ce0c;
    }
LAB_00120130:
    FUN_0011bd70(param_1,"divide by zero");
    break;
  case 0xff:
    uVar34 = (ulong)(uVar11 >> 8) & 0xf;
    if (*(char *)(lVar8 + uVar34) != '\0') {
      (**(code **)(*param_1 + 0xb8))(param_1,*(undefined8 *)(lVar7 + uVar34 * 8));
    }
    *(float *)(lVar7 + uVar34 * 8) =
         *(float *)(lVar7 + uVar34 * 8) * *(float *)(lVar7 + (ulong)(uVar11 >> 0xc) * 8);
LAB_0011ff60:
    *(undefined1 *)(lVar8 + uVar34) = 0;
switchD_0011c624_caseD_0:
    puVar32 = puVar32 + 1;
    goto LAB_0011c618;
  }
  lVar22 = (**(code **)(*param_1 + 0x78))(param_1);
                    /* try { // try from 0012291c to 0012298b has its CatchHandler @ 00122e9c */
  (**(code **)(*param_1 + 0x88))(param_1);
  uVar17 = FUN_0011bf88(param_1,param_3,(ulong)((long)puVar32 - *param_2) >> 1,lVar22,param_2[4]);
  if ((int)uVar17 < 0) {
    (**(code **)(*param_1 + 0x68))(param_1,lVar22);
  }
  else {
    puVar32 = (ushort *)(*param_2 + (ulong)uVar17 * 2);
    if ((char)*puVar32 == '\\') {
      (**(code **)(*param_1 + 0x68))(param_1,lVar22);
    }
  }
  if (lVar22 != 0) {
                    /* try { // try from 00122998 to 001229a3 has its CatchHandler @ 00122e98 */
    (**(code **)(*param_1 + 0xb8))(param_1,lVar22);
  }
  if ((int)uVar17 < 0) {
LAB_00122ba4:
    if (*(ulong *)(lVar12 + 0x28) != local_78) {
                    /* WARNING: Subroutine does not return */
      __stack_chk_fail();
    }
    return local_d0 & 0xffffffff | local_e8 << 0x20;
  }
  goto LAB_0011c618;
}


