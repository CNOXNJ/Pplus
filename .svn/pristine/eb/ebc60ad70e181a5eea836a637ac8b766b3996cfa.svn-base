000100*& DOS 01
000200*01 APR-INQ-RETURN-AREA.
000300*================================================================*
000400*                  COPYBOOK MODIFICATIONS                        *
000500*================================================================*
000600*  ENH #   NAME  YEAR          ENHANCEMENT DESCRIPTION           *
000700* -------- ----- ----  ------------------------------------------*
000800* ENH669  CT04962  02/03  INHERITANCE/DEFAULTING OF              * ENH669
000900*                       DISTRIBUTOR ATTRIBUTES                   * ENH669
001000* SPR801    06/23/2005 Z000955 INCREASED LENGHT OF PAY-INFO-CTR  * SPR801
001100*================================================================*
001200   03 AGENT-PERSONAL-RECORD.   COPY CIUAOAP1.                      ENH669
001300   03 AGENT-PLANS.                                                 ENH669
001400     05 AGENT-PLAN OCCURS 100 TIMES.                               ENH669
001500        10 PLAN-CODE               PIC X(6).                       ENH669
001600        10 LAST-CHANGE-OPERATOR    PIC X(8).                       ENH669
001700        10 LAST-CHANGE-DATE        PIC 9(8).                       ENH669
001800        10 COMMISSION-OPTIONS.                                     ENH669
001900           15  COMMISSION-OPT-IND1 PIC X.                          ENH669
002000           15  COMMISSION-OPT-IND2 PIC X.                          ENH669
002100           15  COMMISSION-OPT-IND3 PIC X.                          ENH669
002200           15  COMMISSION-OPT-IND4 PIC X.                          ENH669
002300           15  COMMISSION-OPT-IND5 PIC X.                          ENH669
002400           15  COMMISSION-OPT-IND6 PIC X.                          ENH669
002500   03 CTR-IND-INFO.                                                ENH669
002600     05 TRX-PENDING-IND            PIC X(1).
002700     05 DEDUCTION-CTR              PIC S9(2).
002800     05 ACHIEVEMENT-CTR            PIC S9(2).
002900     05 SEC-ACCT-CTR               PIC S9(2).
003000     05 CLT-CENT-CTR               PIC S9(2).
003100     05 ECOMMERCE-CTR              PIC S9(2).
003200*    05 PAY-INFO-CTR               PIC S9(2).                      SPR801
003300     05 PAY-INFO-CTR               PIC S9(3).                      SPR801
003400     05 AGENT-PLAN-REC-CTR         PIC 9(02).                      ENH669
