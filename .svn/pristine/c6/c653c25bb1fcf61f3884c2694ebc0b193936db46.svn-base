000100*&DOS 01
000200*01  ROLE-INFORMATION-RECORD.
000300*================================================================*
000400*                  COPYBOOK MODIFICATIONS                        *
000500*================================================================*
000600*  ENH #   NAME  YEAR          ENHANCEMENT DESCRIPTION           *
000700* -------- ----- ----  ------------------------------------------*
000800*  ENH1.5  KLP  10/02  DATA INTEGRITY                            *
000900*          2135 05/2008  NEW EVENT ID 'E0165'                    * PP0810
001000*                          USED FOR FETCHING ROLE INFORMATION    * PP0810
001100*================================================================*
001200     05 NUMBER-OF-OCCURRENCES             PIC 999.
001300     05 ROLE-INFO OCCURS 200 TIMES.
001400        07 ROLE-INFO-KEY.
001500         10  COMPANY-CODE                  PIC X(03).
001600         10  PLAN-ID                       PIC X(15).
001700         10  SIGNING-AGENT                 PIC X(10).
001800         10  ROLE-CODE                     PIC X(02).
001900         10  ROLE-TERM-DTE                 PIC 9(8).
002000        07 REST-OF-ROLE-INFO.
002100         10  ROLE-EFF-DTE                      PIC 9(08).
002200         10  ROLE-LAST-CHG-DTE                 PIC 9(8).
002300         10  ROLE-LAST-CHG-OPERATOR            PIC X(8).
002400         10  NUMBER-OF-AGENT-SPLITS            PIC 99.
002500         10  TERM-REASON-CODE                  PIC X(2).
002600         10  ROLE-USED-BY-PCR                  PIC X(1).
002700         10  ROLE-TERM-NEXT-IND                PIC X(1).
002800         10  ROLE-DEL-PREV-IND                 PIC X(1).
002900         10  AGENT-INFO OCCURS 10 TIMES.
003000             15  AGENT-ID                  PIC X(10).
003100             15  AGENT-PROFILE             PIC X(03).
003200             15  AGENT-NAME                PIC X(60).
003300             15  COMMISSION-PERCENT-SPLIT-1ST  PIC 999V99.
003400             15  COMMISSION-PERCENT-SPLIT-RNL  PIC 999V99.
003500             15  PRODUCTION-PERCENT-SPLIT-1ST  PIC 999V99.
003600             15  PRODUCTION-PERCENT-SPLIT-RNL  PIC 999V99.
003700         10  TIME-STAMP                    PIC X(26).             ENH1.5
