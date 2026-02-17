000100*&DOS 01
000200*01  PLAN-INFORMATION-RECORD.
000300*================================================================*
000400*                  COPYBOOK MODIFICATIONS                        *
000500*================================================================*
000600*  ENH #   NAME  YEAR          ENHANCEMENT DESCRIPTION           *
000700* -------- ----- ----  ------------------------------------------*
000800*  ENH1.5  KLP  10/02  DATA INTEGRITY                            *
000900*          2135 05/2008  NEW EVENT ID 'E0165'                    * PP0810
001000*                        USED FOR FETCHING ROLE INFORMATION      * PP0810
001100*================================================================*
001200  02 PLAN-INFORMATION-INDEX.
001300     05  NUMBER-OF-OCCURRENCES             PIC 999.
001400     05  PLAN-INFORMATION OCCURS 100 TIMES.
001500         10  COMPANY-CODE                  PIC X(3).
001600         10  PLAN-ID                       PIC X(15).
001700         10  PLAN-FIRST-DEPOSIT-DTE         PIC 9(8).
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
003300         10  TIME-STAMP                    PIC X(26).             ENH1.5
