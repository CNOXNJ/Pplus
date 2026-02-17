000100*& DOS 01
000200*01  SUPERIOR-MASS-CHG-TRANS.
000300*================================================================*
000400*                  COPYBOOK MODIFICATIONS                        *
000500*================================================================*
000600*  ENH #   NAME  YEAR          ENHANCEMENT DESCRIPTION           *
000700* -------- ----- ----  ------------------------------------------*
000800* SPR667 CT07962 6/04  PUT COMP-3 FIELDS UNDER GROUP ITEMS FOR   * REL2.4
000900*                      MID-TIER FUNCTIONALITY                    * REL2.4
000910* PP0810 Z001923 02/08 MODIFIED TO INCLUDE THE ACTION-IND TO BE  * PP0810
000920*                      USED AT THE FRONT END                     * PP0810
001000*================================================================*
001200     05  COMMON-DATA-AREA.
001300         10  RDW-LENGTH                        PIC S9(04) COMP.
001400         10  FILLER                            PIC  X(02).
001500         10  TRX-COMMON-AREA-KEY.
001600             15  COMPANY-CODE                  PIC  X(03).
001700             15  POLICY-NUMBER                 PIC  X(15).
001800             15  AGENT-ID                      PIC  X(10).
001900             15  AGENT-PROFILE                 PIC  X(03).
002000             15  TRX-CODE                      PIC  X(04).
002100                 88  MASS-AGENT-CHGS         VALUE 'CSA '  'CSM '.
002200                 88  MASS-AGENT-CHG          VALUE 'CSA '.
002300                 88  MASS-SUP-CHG            VALUE 'CSM '.
002400             15  EFFECTIVE-DATE.
002500                 20  EFFECTIVE-YYYY            PIC  9(04).
002600                 20  EFFECTIVE-MM              PIC  9(02).
002700                 20  EFFECTIVE-DD              PIC  9(02).
002800             15  ONLINE-DATE-TIME-STAMP.
002900                 20  DATE-PROCESSED            PIC  9(07) COMP-3.
003000                 20  TIME-PROCESSED            PIC  9(07) COMP-3.
003100         10  GROUP-PROCESS-INDICATOR       PIC  X(01).
003110             88  CLIENT-LEVEL              VALUE 'C' 'G'.
003111             88  GROUP-PLAN-LEVEL          VALUE 'G'.
003120             88  POLICY-LEVEL              VALUE 'P'.
003130         10  FILLER                        PIC  X(10).
003200         10  HEADER-INFO.
003300             15  ORIGINATOR-INFO.
003400                 20  OPER-ID                   PIC  X(04).
003500                 20  TERM-ID                   PIC  X(04).
003600                 20  ORIGINATOR-CODE           PIC  X(08).
003700             15  ONLINE-DELETED-REVISED-IND    PIC  X(01).
003800                 88  DELETED-TRANSACTION  VALUE 'D'.
003900                 88  REVISED-TRANSACTION  VALUE 'R'.
004000             15  SORT-CLASS-CODE               PIC  9(01).
004100             15  SORT-SEQUENCE                 PIC  9(03).
004200             15  SORT-DATE.
004300                 20  SORT-YYYY                 PIC  9(04).
004400                 20  SORT-MM                   PIC  9(02).
004500                 20  SORT-DD                   PIC  9(02).
004600             15  FILE-CODE-X.
004610                 20  FILE-CODE                 PIC S9(5) COMP-3.
004700             15  PROCESS-DATE.
004800                 20  PROCESS-YYYY              PIC  9(04).
004900                 20  PROCESS-MM                PIC  9(02).
005000                 20  PROCESS-DD                PIC  9(02).
005100             15  SYSTEM-SOURCE-CODE            PIC  X(02).
005200                 88  ONLINE-TRX           VALUE 'OL'.
005300             15  REVERSAL-CODE                 PIC X(01).
005400                 88  REVERSAL-TRX         VALUE 'R'.
005500             15  REVERSAL-DATE.
005600                 20  REVERSAL-YYYY             PIC  9(04).
005700                 20  REVERSAL-MM               PIC  9(02).
005800                 20  REVERSAL-DD               PIC  9(02).
005900             15  REVERSAL-FILE-CODE-X.
005910                 20  REVERSAL-FILE-CODE        PIC S9(5) COMP-3.
006000             15  SOURCE-OF-TRX-CODE            PIC  X.
006100                 88  INTERNAL-REVERSAL    VALUE '1'.
006200                 88  EXTERNAL-TRX         VALUE '2'.
006300                 88  INTERNAL-TRX         VALUE '3'.
006400                 88  REAPPLY-TRX          VALUE '4'.
006500             15  TRX-AMOUNT-X.
006510                 20  TRX-AMOUNT               PIC S9(9)V99 COMP-3.
006600             15  ADMIN-SEQUENCE-NO-X.
006610                 20  ADMIN-SEQUENCE-NO         PIC S9(11) COMP-3.
006700             15  COVERAGE-SEQUENCE-NO          PIC XX.
006800             15  EXPLODE-INDICATOR             PIC X.
006900             15  FILLER                        PIC X(7).
006910         10  CLIENT-CONTROL-NUMBER.
006920             15  SYSTEM-DATE.
006930                 20  SYSTEM-YEAR           PIC 9(2).
006940                 20  SYSTEM-MONTH          PIC 9(2).
006950                 20  SYSTEM-DAY            PIC 9(2).
006960             15  HOUR-AND-MINUTE           PIC 9(4).
006970             15  INTERN-EXTERN-IND         PIC X.
006980                 88  EXTERNAL-EXPL-TRX     VALUE 'E'.
006990                 88  INTERNAL-EXPL-TRX     VALUE 'I'.
006991             15  BATCH-CODE                PIC XX.
006992                 88  BASE-SYSTEM-BATCH    VALUE '01' THRU '99'.
006993             15  SEQUENCE-NO               PIC 9(5).
006994         10  CLIENT-ID-NUMBER              PIC X(15).
006995         10  ADMN-POST-NUMBER              PIC X(12).
006996*        10  FILLER                        PIC X(55).              PP0810
006997         10  PPLUS-TRX-COMMON-FETCH-DATA.                          PP0810
006998             15 ORIG-EFFECTIVE-DATE        PIC 9(08).              PP0810
006999             15 RECORD-TYPE                PIC X(01).              PP0810
007000             15 ACTION-IND                 PIC X(01).              PP0810
007001             15 HISTORY-PROCESS-DATE       PIC 9(08).              PP0810
007002             15 PPLUS-FUTURE-USE           PIC X(37).              PP0810
007010          10  ERROR-AREA.
007100              15  ERROR-CODE                PIC  X(04)
007200                                            OCCURS 10 TIMES.
007210
007211
007212         10  FUND-NUMBER                    PIC X(03).
007213         10  FILLER                         PIC X(38).
007214
007215
007220     05  BROKER-DEALER-INFO.
007230         10  TRADE-PARTNER-ID-NUM           PIC X(20).
007240         10  CLEARINGHOUSE-NAME             PIC X(30).
007250         10  TRADE-PARTNER-CTL-NUM          PIC X(30).
007260         10  CLEARINGHOUSE-CTL-NUM          PIC X(30).
007270         10  DISTRIB-CUST-ACCT-NUM          PIC X(30).
007280         10  DISTRIB-TRX-ID-NUM             PIC X(30).
007290         10  APPLICATION-CTL-NUM            PIC X(20).
007291         10  FILLER-FUTURE-USE              PIC X(68).
007300     05  TRANSACTION-INFORMATION.
007400         10  SELECTION-INFORMATION.
007500             15  AGENCY-NUMBER                 PIC X(06).
007600             15  REGION-CODE                   PIC X(02).
007700             15  CONTRACT-TYPE                 PIC X(06).
007800             15  PROFILE-SELECT                PIC X(03).
007900         10  OLD-SUPERIOR-NUMBER.
008000             15  OLD-SUPERIOR-ID               PIC X(10).
008100             15  OLD-SUPERIOR-PROFILE          PIC X(03).
008200         10  NEW-SUPERIOR-NUMBER.
008300             15  NEW-SUPERIOR-ID               PIC X(10).
008400             15  NEW-SUPERIOR-PROFILE          PIC X(03).
008500         10  REPLACEMENT-IND                   PIC X(01).
008600             88  INSERT-VALUE                  VALUE 'I'.
008700             88  REPLACE-VALUE                 VALUE 'R'.
008800         10  PROCESS-DATE.
008900             15  PROCESS-YYYY                  PIC  9(04).
009000             15  PROCESS-MM                    PIC  9(02).
009100             15  PROCESS-DD                    PIC  9(02).
009200         10  COMMENT                           PIC X(50).
009300         10  SUBORDINATE-NUMBER.
009400             15  SUBORDINATE-ID                PIC X(10).
009500             15  SUBORDINATE-PROFILE           PIC X(03).
009600         10  FILLER                            PIC X(50).
