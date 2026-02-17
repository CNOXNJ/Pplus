000100*& DOS 01
000200*01  PLAN-RETURN-AREA.
000300*================================================================*
000400*               E + S   M O D I F I C A T I O N S                *
000500*=================================================================
000600*  ENH #   NAME  YEAR          ENHANCEMENT DESCRIPTION           *
000700* -------- ----- ----  -------------------------------------------
000800* XXXXXX    XXXXXXXXXX  XXXX  XXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXX   *
000900* ENH1.5    11/07/02    8422  DATA INTEGRITY                     *
001000* PP0810  Z002047 12/07 THIS COPYBOOK IS CREATED USING THE       * PP0810
001100*                       LINKAGE SECTION OF SERVICE LAYER         * PP0810
001200*                       MODULE OTXOPIF                           * PP0810
001300*=================================================================
001400     05  PLAN-INFORMATION.
001500         10  COMPANY-CODE                  PIC X(3).
001600         10  PLAN-ID                       PIC X(15).
001700         10  PLAN-FIRST-DEPOSIT-DTE        PIC 9(8).
001800         10  PLAN-TERM-DTE                 PIC 9(8).
001900         10  PLAN-EFF-DTE                  PIC 9(8).
002000         10  PLAN-LAST-CHANGE-DTE          PIC 9(8).
002100         10  PLAN-LAST-CHANGE-OPERATOR     PIC X(8).
002200         10  TERM-REASON-CODE              PIC X(2).
002300         10  PLAN-DUR-DEF                  PIC X(1).
002400         10  COMMISSION-OPTION-CODE        PIC X(4).
002500         10  BILLING-INDICATOR             PIC X(1).
002600         10  ADVANCE-INDICATOR             PIC X(1).
002700         10  SPECIAL-CASE-INDICATOR        PIC X(1).
002800         10  PREFERRED-PRODUCER            PIC X(1).
002900         10  PLAN-USED-BY-PCR              PIC X(1).
003000         10  PLAN-TERM-NEXT-IND            PIC X(1).
003100         10  PLAN-DEL-PREV-IND             PIC X(1).
003200         10  GROUP-PARTICIPANT-IND         PIC X(1).
003300         10  ACTION-CODE                   PIC X(1).
003400         10  TIME-STAMP                    PIC X(26).             ENH1.5
